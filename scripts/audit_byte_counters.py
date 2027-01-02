#!/usr/bin/env python3
"""Audit staged sources for the byte/short loop-counter decompiler artifact.

Pattern: a `byte varN = 0;` local followed by compound increments (`varN += k`,
`varN++`) inside a loop that also indexes arrays with it. The original
bytecode for such loops uses iinc on an INT slot (javac only emits iinc for
int locals; a recompiled byte local truncates via i2b and wraps at +-128).
The original bytecode's iinc therefore proves the declared local was int and
the decompiler mis-typed it.

Usage: audit_byte_counters.py [src_root] [out_json]
"""
import json
import os
import re
import subprocess
import sys

SRC_ROOT = sys.argv[1] if len(sys.argv) > 1 else \
    "/tmp/my-project/work/RatioClient/reconstructed/java-client/src/main/java"
OUT = sys.argv[2] if len(sys.argv) > 2 else \
    "/tmp/my-project/work/phase4/byte-counter-audit.json"

DECL = re.compile(r'\b(byte|short)\s+(var\d+)\s*=\s*0\s*;')
INC = re.compile(r'\{0}\s*(\+=|(\+\+|--))')

def scan_file(path):
    try:
        text = open(path, encoding="utf-8", errors="replace").read()
    except Exception:
        return []
    hits = []
    lines = text.splitlines()
    for i, line in enumerate(lines):
        m = DECL.search(line)
        if not m:
            continue
        typ, name = m.group(1), m.group(2)
        inc_pat = re.compile(r'\b' + re.escape(name) + r'\s*(\+=|(\+\+)|(--))')
        incs = []
        for j in range(i + 1, min(i + 40, len(lines))):
            if inc_pat.search(lines[j]):
                incs.append((j + 1, lines[j].strip()[:90]))
        if incs:
            hits.append({"file": path, "line": i + 1, "type": typ, "name": name,
                         "increments": incs})
    return hits

def verify_with_javap(orig_class):
    """True if the original class uses iinc on the counter slot (int semantics)."""
    if not orig_class or not os.path.exists(orig_class):
        return None
    try:
        out = subprocess.run(["/tmp/my-project/work/jdk21/bin/javap", "-c", "-p", orig_class],
                             capture_output=True, text=True, timeout=120).stdout
        return "iinc" in out
    except Exception:
        return None

def main():
    results = []
    for dirpath, _, files in os.walk(SRC_ROOT):
        for fn in files:
            if fn.endswith(".java"):
                results.extend(scan_file(os.path.join(dirpath, fn)))
    with open(OUT, "w", encoding="utf-8") as fh:
        json.dump(results, fh, indent=1)
    by_file = {}
    for r in results:
        by_file.setdefault(r["file"], []).append(r)
    print(f"files with byte/short counter patterns: {len(by_file)}")
    for f, rs in sorted(by_file.items()):
        print(f"== {os.path.relpath(f, SRC_ROOT)}")
        for r in rs:
            print(f"   line {r['line']}: {r['type']} {r['name']} ({len(r['increments'])} increments)")

if __name__ == "__main__":
    main()
