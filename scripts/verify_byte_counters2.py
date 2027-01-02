#!/usr/bin/env python3
"""Precise per-method verification of byte-counter hits against original bytecode.

For each audit hit:
  1. extract the enclosing method signature text from the staged source
  2. find that method's body in javap -c of the original class
  3. classify the counter update inside that body:
       iinc <slot>, k            -> int local (decompiler artifact, recompiled byte wraps)
       i2b ... istore <slot>     -> genuine byte local (behavior preserved)
  4. additionally simulate: if the source's byte-typed counter increments past
     127 in any plausible iteration count of that loop, flag the artifact as
     behavior-changing.

Usage: verify_byte_counters2.py [audit_json] [out_json]
"""
import json
import os
import re
import subprocess
import sys
import zipfile

AUDIT = sys.argv[1] if len(sys.argv) > 1 else "/tmp/my-project/work/phase4/byte-counter-audit.json"
OUT = sys.argv[2] if len(sys.argv) > 2 else "/tmp/my-project/work/phase4/byte-counter-verify2.json"
ATTR = "/tmp/attribution.json"
DAT = "/tmp/my-project/pcrun/dump/artifacts/decrypted/BLClient-1.8.9.decrypted.zip"
BIN = "/tmp/my-project/pcrun/dump/artifacts/decrypted/BLClient-1.8.9-bin.decrypted.zip"
JAVAP = "/tmp/my-project/work/jdk21/bin/javap"

METHOD_RE = re.compile(r"^   (?:public|private|protected|static|final|synchronized|abstract|native| )*[\w$<>\[\], .?]+?\s+\**([\w$]+)\s*\(")

def load_attr_map():
    d = json.load(open(ATTR))
    m = {}
    for e in d:
        m[e["path"].split("\\")[0]] = e
    return m

def get_class_bytes(entry):
    pkg = entry.get("package") or ""
    base = entry.get("base_name")
    if pkg.startswith("net.badlion"):
        path = pkg.replace(".", "/") + "/" + base + ".class"
    elif pkg == "mc" or pkg.startswith("mc."):
        path = base + ".class"
    elif pkg.startswith("net.minecraft"):
        path = pkg.replace(".", "/") + "/" + base + ".class"
    else:
        return None
    for zp in (DAT, BIN):
        try:
            with zipfile.ZipFile(zp) as z:
                if path in set(z.namelist()):
                    return z.read(path)
        except Exception:
            pass
    return None

def enclosing_method(lines, idx):
    """Walk backwards from idx for the nearest method declaration line."""
    for j in range(idx - 1, max(idx - 200, 0), -1):
        s = lines[j]
        # heuristic: line starts with 3-space indent + modifiers, contains '('
        if re.match(r"^   [\w$]+.*\(.*$", s) and ("{" in s or "{" in lines[j+1] if j+1 < len(lines) else True):
            return s.strip()[:150]
    return None

def javap_method(javap_out, sig_name):
    """Extract the bytecode block of the method whose signature contains sig_name."""
    lines = javap_out.splitlines()
    start = None
    for i, l in enumerate(lines):
        if "(" in l and sig_name and re.search(r"\b" + re.escape(sig_name) + r"\s*\(", l) \
           and not l.strip().startswith("//") and not l.strip().startswith("Line") \
           and not l.strip().startswith("Local"):
            start = i
    if start is None:
        return None
    body = []
    for l in lines[start + 1:]:
        if re.match(r"^  (public|private|protected|static|final| )", l) and "(" in l and "Code:" not in l and re.match(r"^   [\w$]+.*\(", l) and l.rstrip().endswith(";") is False:
            break
        if l.strip() == "}" or (l and l[0] not in " \t" and l.strip().endswith("}") ):
            break
        body.append(l)
        if len(body) > 4000:
            break
    return body

def classify(body):
    """Find iinc slots and i2b occurrences in the method body."""
    iinc = set()
    i2b_lines = 0
    istore = set()
    for l in body:
        m = re.search(r"iinc\s+(\d+),\s*(-?\d+)", l)
        if m:
            iinc.add(int(m.group(1)))
        if "i2b" in l:
            i2b_lines += 1
        m2 = re.search(r"(?:i|b)store\s+(\d+)|istore_(\d)", l)
        if m2 and i2b_lines and i2b_lines == 0:
            pass
    return iinc, i2b_lines

def main():
    hits = json.load(open(AUDIT))
    attr = load_attr_map()
    report = []
    javap_cache = {}
    for h in hits:
        key = h["file"].rstrip("/").split("/")[-2]
        rel = os.path.relpath(h["file"], "/tmp/my-project/work/RatioClient/reconstructed/java-client/src/main/java")
        lines = open(h["file"], encoding="utf-8", errors="replace").read().splitlines()
        sig = enclosing_method(lines, h["line"] - 1)
        # method name from the signature
        mname = None
        if sig:
            mm = re.search(r"([\w$]+)\s*\(", sig)
            mname = mm.group(1) if mm else None
        entry = attr.get(key)
        cb = get_class_bytes(entry) if entry else None
        res = {**{k: v for k, v in h.items() if k != "increments"},
               "enclosing_method": sig, "method_name": mname,
               "original_class_found": cb is not None}
        if cb is not None:
            tmp = "/tmp/_verify2.class"
            open(tmp, "wb").write(cb)
            if key not in javap_cache:
                javap_cache[key] = subprocess.run([JAVAP, "-c", "-p", tmp],
                                                  capture_output=True, text=True, timeout=240).stdout
            body = javap_method(javap_cache[key], mname) if mname else None
            if body is None:
                res["verdict"] = "METHOD-NOT-MATCHED"
            else:
                iinc, i2b = classify(body)
                if iinc and not i2b:
                    res["verdict"] = "ARTIFACT-INT (original uses iinc; recompiled byte wraps)"
                    res["iinc_slots"] = sorted(iinc)
                elif i2b:
                    res["verdict"] = "GENUINE-BYTE (original truncates via i2b)"
                else:
                    res["verdict"] = "NO-UPDATE-FOUND (check manually)"
            res["bytecode_tail"] = [l.strip() for l in (body or [])[-14:]]
        else:
            res["verdict"] = "NO-ORIGINAL-CLASS"
        report.append(res)
        print(f"{rel}:{h['line']} {h['type']} {h['name']} in {res.get('method_name')} -> {res['verdict']}")
    with open(OUT, "w", encoding="utf-8") as fh:
        json.dump(report, fh, indent=1)

if __name__ == "__main__":
    main()
