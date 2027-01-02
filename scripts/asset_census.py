#!/usr/bin/env python3
"""Census of client-side resource references: what the client reads from the
resource manager / classpath, to derive the launcher-provisioned asset set.

Scans every staged Java source of reconstructed/java-client for:
  - db.jd.dY("...")  / Vs.dY(...)  resource-manager locators
  - x.getResourceAsStream("...") / x.ae(ns, path)
and buckets the referenced paths:
  - blc-root:      blc/...                     (classpath-root provisioned assets)
  - mc-blc:        assets/minecraft/blc/...    (resource-manager provisioned assets)
  - mc-vanilla:    other assets/minecraft/...  (client jar / dat resources)
  - other:         anything else (textures/..., font/..., blockstates/...)

Then compares against the resources actually present in the decrypted dat/bin
archives and the vanilla client jar, and reports the missing (provisioned) set.
"""
import json
import os
import re
import sys
import zipfile
from collections import defaultdict

SRC_ROOT = sys.argv[0] and "/tmp/my-project/work/RatioClient/reconstructed/java-client/src/main/java"
DAT_ZIP = "/tmp/my-project/pcrun/dump/artifacts/decrypted/BLClient-1.8.9.decrypted.zip"
BIN_ZIP = "/tmp/my-project/pcrun/dump/artifacts/decrypted/BLClient-1.8.9-bin.decrypted.zip"
JAR = "/tmp/my-project/pcrun/dump/artifacts/client/PRODUCTION4/1.8.9/BLClient.jar"
OUT = sys.argv[1] if len(sys.argv) > 1 else "/tmp/my-project/work/phase4/asset-census.json"

RE_DY = re.compile(r'\bdY\("([^"]+)"\)')
RE_GRS = re.compile(r'\bgetResourceAsStream\("([^"]+)"\)')
RE_AE = re.compile(r'\b(?:x\.)?ae\("([a-z0-9_]+)",\s*"([^"]+)"\)')
# resource manager dY with a runtime prefix is not statically known; note in report

def scan_sources():
    refs = defaultdict(set)   # bucket -> set of paths
    where = defaultdict(set)  # path -> sample files
    n_files = 0
    for dirpath, _, files in os.walk(SRC_ROOT):
        for fn in files:
            if not fn.endswith(".java"):
                continue
            n_files += 1
            p = os.path.join(dirpath, fn)
            try:
                text = open(p, encoding="utf-8", errors="replace").read()
            except Exception:
                continue
            rel = os.path.relpath(p, SRC_ROOT)
            for m in RE_DY.finditer(text):
                path = m.group(1)
                bucket = classify(path)
                refs[bucket].add(path)
                where[path].add(rel)
            for m in RE_GRS.finditer(text):
                path = m.group(1).lstrip("/")
                bucket = classify(path)
                refs[bucket].add(path)
                where[path].add(rel)
            for m in RE_AE.finditer(text):
                path = f"assets/{m.group(1)}/{m.group(2)}"
                bucket = classify(path)
                refs[bucket].add(path)
                where[path].add(rel)
    return refs, where, n_files

def classify(path):
    if path.startswith("assets/minecraft/blc/") or path.startswith("assets/minecraft/common/"):
        return "mc-provisioned"
    if path.startswith("assets/minencraft/") or path.startswith("assets/minecraft/"):
        return "mc-vanilla"
    if path.startswith("blc/"):
        return "blc-root"
    if path.startswith("assets/"):
        return "mc-other-namespace"
    if path.startswith("textures/") or path.startswith("font/") or path.startswith("models/") \
       or path.startswith("blockstates/") or path.startswith("shaders/") or path.startswith("texts/") \
       or path.startswith("lang/") or path.startswith("pack.mcmeta") or path.startswith("log4j2"):
        return "mc-domain-relative"
    return "other"

def archive_entries():
    have = set()
    for zpath in (DAT_ZIP, BIN_ZIP, JAR):
        with zipfile.ZipFile(zpath) as z:
            for n in z.namelist():
                if n.endswith(".class") or n.endswith("/"):
                    continue
                have.add(n)
    return have

def main():
    refs, where, n_files = scan_sources()
    have = archive_entries()
    report = {"scanned_java_files": n_files, "buckets": {}}
    for bucket, paths in sorted(refs.items()):
        missing = []
        for p in sorted(paths):
            candidates = {p}
            if bucket in ("mc-domain-relative", "mc-vanilla"):
                candidates |= {f"assets/minecraft/{p}"}
            if not any(c in have for c in candidates):
                missing.append({"path": p, "refs": sorted(where[p])[:4]})
        report["buckets"][bucket] = {"count": len(paths), "missing": missing}
    os.makedirs(os.path.dirname(OUT), exist_ok=True)
    with open(OUT, "w", encoding="utf-8") as fh:
        json.dump(report, fh, indent=1)
    for b, v in report["buckets"].items():
        print(f"== {b}: {v['count']} referenced, {len(v['missing'])} missing")
        for m in v["missing"][:40]:
            print(f"   MISSING {m['path']}")
    print("report:", OUT)

if __name__ == "__main__":
    main()
