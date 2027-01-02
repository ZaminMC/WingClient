#!/usr/bin/env python3
"""Verify byte-counter audit hits against the original bytecode.

For each staged source hit, locate the original class (dat archive):
  package net.badlion.*  -> net/badlion/.../<Base>.class
  package mc.*           -> <Base>.class (root)
and inspect the enclosing method's bytecode for how the counter is updated:
  - `iinc <slot>` on the counter slot (no i2b in the method)  -> int local, decompiler artifact
  - i2b present in the method                                  -> genuine byte local

Usage: verify_byte_counters.py [audit_json] [out_json]
"""
import json
import os
import re
import subprocess
import sys
import zipfile

AUDIT = sys.argv[1] if len(sys.argv) > 1 else "/tmp/my-project/work/phase4/byte-counter-audit.json"
OUT = sys.argv[2] if len(sys.argv) > 2 else "/tmp/my-project/work/phase4/byte-counter-verify.json"
ATTR = "/tmp/attribution.json"
DAT = "/tmp/my-project/pcrun/dump/artifacts/decrypted/BLClient-1.8.9.decrypted.zip"
BIN = "/tmp/my-project/pcrun/dump/artifacts/decrypted/BLClient-1.8.9-bin.decrypted.zip"
JAVAP = "/tmp/my-project/work/jdk21/bin/javap"

def load_attr_map():
    d = json.load(open(ATTR))
    m = {}
    for e in d:
        # path like s05119\\o.java ; staged dir name = key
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
        # launch-infrastructure classes kept at original names inside the dat
        path = pkg.replace(".", "/") + "/" + base + ".class"
    else:
        return None, None
    for zp in (DAT, BIN):
        with zipfile.ZipFile(zp) as z:
            names = set(z.namelist())
            if path in names:
                return z.read(path), zp
            # inner classes share the outer class for verification
    return None, None

def method_blocks(javap_out):
    """Split javap -c output into (signature, body) blocks."""
    blocks = []
    cur_sig = None
    cur = []
    for line in javap_out.splitlines():
        if re.match(r"^\s{2}(public|private|protected|static|final|synchronized|abstract|\w).*\(", line) \
           and ("Code:" in javap_out[javap_out.find(line):javap_out.find(line)+400] or True) \
           and not line.strip().startswith("//"):
            if cur_sig is not None:
                blocks.append((cur_sig, cur))
            cur_sig = line.strip()
            cur = []
        elif cur_sig is not None:
            cur.append(line)
    if cur_sig is not None:
        blocks.append((cur_sig, cur))
    return blocks

def main():
    hits = json.load(open(AUDIT))
    attr = load_attr_map()
    cache = {}
    report = []
    for h in hits:
        staged_key = h["file"].rstrip("/").split("/")[-2]
        entry = attr.get(staged_key)
        if entry is None:
            report.append({**h, "verdict": "NO-ATTR", "evidence": None})
            continue
        cb, src = get_class_bytes(entry)
        if cb is None:
            report.append({**h, "verdict": "NO-CLASS", "evidence": None})
            continue
        tmp = "/tmp/_verify_class.class"
        open(tmp, "wb").write(cb)
        out = subprocess.run([JAVAP, "-c", "-p", "-l", tmp], capture_output=True, text=True, timeout=180).stdout
        if staged_key not in cache:
            cache[staged_key] = out
        # find the enclosing method: the method whose bytecode contains the
        # counter's declaration pattern; use the first increment line's context
        inc_line = h["increments"][0][1]
        # locate the method block containing an instruction window matching the
        # counter's loop (search for the h name variable usage is impossible in
        # bytecode; instead find methods containing iinc or i2b near baload loops)
        verdicts = []
        for sig, body in method_blocks(out):
            has_i2b = any("i2b" in l for l in body)
            has_iinc = any("iinc" in l for l in body)
            if has_i2b or has_iinc:
                verdicts.append({"sig": sig[:120], "i2b": has_i2b, "iinc": has_iinc})
        report.append({**h, "verdict": "SCANNED", "class_source": str(src),
                       "methods": verdicts})
    with open(OUT, "w", encoding="utf-8") as fh:
        json.dump(report, fh, indent=1)
    for r in report:
        print(f"== {r['file'].split('java/')[-1]} line {r['line']} ({r['type']} {r['name']}) -> {r['verdict']}")
        for m in r.get("methods", [])[:6]:
            print(f"   {m['sig']}  i2b={m['i2b']} iinc={m['iinc']}")

if __name__ == "__main__":
    main()
