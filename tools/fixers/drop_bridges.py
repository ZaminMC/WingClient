#!/usr/bin/env python3
"""Drop decompiler-emitted Object-param bridge methods (v5, brace-exact).

Unlike v4 this never deletes a newline before the method: it removes
exactly the method header line(s) plus the balanced brace block, leaving
surrounding lines intact. Vineflower often puts the bridge on the same
line after a previous method's '}', so line-based surgery is unsafe —
we cut from the 'public' keyword itself.
"""
import re
import os

ROOT = '/home/z/work/extract/WingClient'
LOG = os.path.join(ROOT, 'reconstructed/java-client/target-linux/javac.log')
SRC = os.path.join(ROOT, 'reconstructed/java-client/src/main/java')

def main():
    log = open(LOG, encoding='utf-8', errors='replace').read()
    blocks = re.split(r'(?=s\d+/)', log)
    todo = {}
    for b in blocks:
        sm = re.search(r'second method:\s+(\w+)\((Object[^)]*)\) in (\S+)', b)
        if not sm:
            continue
        slot_m = re.match(r'(s\d+/[\w\$]+\.java):\d+:', b)
        if not slot_m:
            continue
        todo.setdefault(slot_m.group(1), set()).add(sm.group(1))
    print(f'files: {len(todo)}')

    fixed, skipped = [], []
    for slot, meths in sorted(todo.items()):
        p = os.path.join(SRC, slot)
        if not os.path.exists(p):
            skipped.append((slot, 'missing'))
            continue
        s = open(p, encoding='utf-8', errors='replace').read()
        orig = s
        for fm in meths:
            # method header: public RET METH ( Object a [, Object b] ) {
            head = re.compile(
                r'public\s+[\w$.]+(?:\s*<[^>]*?>)?\s*' + re.escape(fm) +
                r'\(\s*(?:final\s+)?Object\s+\w+'
                r'(?:\s*,\s*(?:final\s+)?Object\s+\w+)*\s*\)\s*\{')
            hm = head.search(s)
            if not hm:
                skipped.append((slot, f'nf {fm}'))
                continue
            # balanced-brace scan from the '{'
            i, depth = hm.end() - 1, 0
            while i < len(s):
                if s[i] == '{':
                    depth += 1
                elif s[i] == '}':
                    depth -= 1
                    if depth == 0:
                        break
                i += 1
            # remove [hm.start(), i] exactly; also eat ONE trailing newline
            end = i + 1
            if end < len(s) and s[end] == '\n':
                end += 1
            s = s[:hm.start()] + s[end:]
        if s != orig:
            open(p, 'w').write(s)
            fixed.append((slot, sorted(meths)))

    print(f'bridges dropped in {len(fixed)} files')
    for slot, m in fixed:
        print(f'  OK {slot}: {m}')
    for slot, why in skipped:
        print(f'  SKIP {slot}: {why}')

if __name__ == '__main__':
    main()
