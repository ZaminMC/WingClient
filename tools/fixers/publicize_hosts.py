#!/usr/bin/env python3
"""Publicize private members in decompiler-split host classes.

Parses the javac log for `error: <member> has private access in <Host>`,
locates the staged host file declaring that member, and drops `private`
from the declaration (package-private, matching the S21/S23 enum pattern).

Idempotent; run after each build until no new private-access errors appear.
"""
import re
import os
import sys
from collections import defaultdict

ROOT = '/home/z/work/extract/WingClient'
LOG = os.path.join(ROOT, 'reconstructed/java-client/target-linux/javac.log')
SRC = os.path.join(ROOT, 'reconstructed/java-client/src/main/java')

def main():
    log = open(LOG, encoding='utf-8', errors='replace').read()
    # (member, host) -> set of error-file slots
    hits = defaultdict(set)
    pat = re.compile(r'(s\d+/[\w$]+\.java):(\d+): error: (\w+) has private access in (\w+)')
    for m in pat.finditer(log):
        hits[(m.group(3), m.group(4))].add(m.group(1))
    if not hits:
        print('no private-access errors')
        return

    # index all staged sources by simple class name
    by_name = defaultdict(list)
    for dp, dn, fn in os.walk(SRC):
        dn.sort()
        for f in sorted(fn):
            if f.endswith('.java'):
                by_name[f[:-5]].append(os.path.join(dp, f))

    # decl patterns: field / method / class / enum (member name fixed)
    def decl_res(member):
        kw = re.escape(member)
        return [
            # nested class or interface or enum
            re.compile(r'private(\s+static)?(\s+final)?(\s+abstract)?\s+(class|interface|enum)\s+' + kw + r'\b'),
            # method or field: private [static] [final] <type...> name ( or ;
            re.compile(r'private(\s+static)?(\s+final)?(\s+(?:synchronized|native|abstract))?\s+[\w$.]+(?:\s*<[^>;=]*>)?(?:\[\])*\s+' + kw + r'\s*[;(=]'),
        ]

    fixed, missing = [], []
    for (member, host), slots in sorted(hits.items()):
        paths = by_name.get(host, [])
        done = False
        # prefer a host whose package matches one of the error files' packages
        err_pkgs = set()
        for s in slots:
            p = os.path.join(SRC, s)
            if os.path.exists(p):
                first = open(p, encoding='utf-8', errors='replace').readline()
                err_pkgs.add(first.strip())
        for path in sorted(paths):
            try:
                src = open(path, encoding='utf-8', errors='replace').read()
            except OSError:
                continue
            pkg = 'package ' + src.split('\n', 1)[0].replace('package ', '').strip()
            if err_pkgs and ('package ' + src.split('\n', 1)[0].split('package ')[1].strip() if 'package ' in src else '') not in err_pkgs:
                # package mismatch — skip unless no other candidate
                if len(paths) > 1 and any(os.path.exists(os.path.join(SRC, s2)) for s2 in []):
                    continue
            for res in decl_res(member):
                mm = res.search(src)
                if mm:
                    new = src[:mm.start()] + src[mm.start():mm.end()].replace('private', '', 1) + src[mm.end():]
                    open(path, 'w').write(new)
                    fixed.append((member, host, os.path.relpath(path, SRC)))
                    done = True
                    break
            if done:
                break
        if not done:
            missing.append((member, host, sorted(slots)))

    print(f'publicized {len(fixed)} decls in {len(set(f[1] for f in fixed))} hosts')
    for member, host, rel in fixed:
        print(f'  {host}.{member}  <-  {rel}')
    if missing:
        print(f'UNRESOLVED {len(missing)}:')
        for member, host, slots in missing:
            print(f'  {host}.{member} (from {slots[0]})')

if __name__ == '__main__':
    main()
