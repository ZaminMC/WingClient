#!/usr/bin/env python3
"""Rename misplaced interface-impl methods to their contract name. v2

Handles: @annotations on params, generic return types, FQN/simple arg
matching, angle-aware arg splitting, extends-base implicit impls, and
multi-class files (exact-decl replacement instead of first-occurrence).
"""
import re
import os

ROOT = '/home/z/work/extract/WingClient'
LOG = os.path.join(ROOT, 'reconstructed/java-client/target-linux/javac.log')
SRC = os.path.join(ROOT, 'reconstructed/java-client/src/main/java')

PRIM = {'String': 'String', 'Boolean': 'Boolean', 'Integer': 'Integer',
        'Float': 'Float', 'Double': 'Double', 'Long': 'Long', 'Object': 'Object'}

def split_args(a):
    parts, depth, cur = [], 0, ''
    for ch in a:
        if ch == '<':
            depth += 1
        elif ch == '>':
            depth -= 1
        if ch == ',' and depth == 0:
            parts.append(cur.strip())
            cur = ''
        else:
            cur += ch
    if cur.strip():
        parts.append(cur.strip())
    return parts

def simple(t):
    t = t.strip()
    t = t.split('<')[0]          # strip generics
    return t.split('.')[-1]      # strip package

def main():
    log = open(LOG, encoding='utf-8', errors='replace').read()
    pat = re.compile(
        r'(s\d+/[\w\$]+\.java):(\d+): error: '
        r'([\w\$.]+) is not abstract and does not override abstract method '
        r'(\w+)\(([^)]*)\) in (\w+)')
    todo = {}
    for m in pat.finditer(log):
        slot, cls, meth, arg, iface = (m.group(1), m.group(3), m.group(4),
                                       m.group(5), m.group(6))
        todo.setdefault(slot, []).append((cls, meth, arg, iface))
    print(f'files: {len(todo)}')

    # decl matcher: public [static] TYPE name(params)  — TYPE may be generic/array
    DECL = re.compile(
        r'public\s+(?:static\s+)?(?:final\s+)?(?:synchronized\s+)?'
        r'[\w$.]+(?:\s*<[^>;=]*>)?(?:\[\])*'
        r'\s+(\w+)\s*\(([^)]*)\)')

    fixed, skipped = [], []
    for slot, errs in sorted(todo.items()):
        p = os.path.join(SRC, slot)
        if not os.path.exists(p):
            skipped.append((slot, 'missing'))
            continue
        s = open(p, encoding='utf-8', errors='replace').read()
        has_iface = re.search(
            r'implements\s[^{;]*\b\w*' + re.escape(errs[0][3]) + r'\b', s)
        has_extends = re.search(r'\bextends\b', s)
        if not has_iface and not has_extends:
            skipped.append((slot, f'no implements/extends'))
            continue
        changed = s
        done_any = False
        for cls, meth, arg, iface in errs:
            args = split_args(arg)
            want = [simple(a) for a in args]
            best = None
            for c in DECL.finditer(s):
                ps = split_args(c.group(2))
                if len(ps) != len(want):
                    continue
                ok = True
                for prm, w in zip(ps, want):
                    toks = [t for t in prm.split() if not t.startswith('@')]
                    if not toks:
                        ok = False
                        break
                    if simple(toks[0]) != w:
                        ok = False
                        break
                if ok:
                    if c.group(1) == meth:
                        best = None      # already correct
                        break
                    if best is None:
                        best = c
                    else:
                        best = 'AMBIG'
            if best is None:
                continue
            if best == 'AMBIG':
                skipped.append((slot, f'ambiguous for {meth}'))
                continue
            decl = best.group(0)
            new_decl = re.sub(r'\)\s*$', ')',
                             re.sub(r'(\s)' + re.escape(best.group(1)) + r'(\s*\()',
                                    r'\1' + meth + r'\2', decl, count=1))
            if new_decl == decl:
                continue
            changed = changed.replace(decl, new_decl, 1)
            done_any = True
            fixed.append((slot, f'{best.group(1)} -> {meth}({arg})'))
        if done_any:
            open(p, 'w').write(changed)

    print(f'renamed {len(fixed)}, skipped {len(skipped)}')
    for slot, what in fixed[:40]:
        print(f'  OK {slot}: {what}')
    for slot, why in skipped[:20]:
        print(f'  SKIP {slot}: {why}')

if __name__ == '__main__':
    main()
