#!/usr/bin/env python3
"""Rename misplaced interface-impl methods to their contract name.

For each `X is not abstract and does not override abstract method M(I) in IFACE`
error: open the file, find the single public method whose parameter list
unifies with I (same arity; parameter type text matches the error's), and
rename it to M. Only touches files that actually implement the interface.
"""
import re
import os
import sys

ROOT = '/home/z/work/extract/WingClient'
LOG = os.path.join(ROOT, 'reconstructed/java-client/target-linux/javac.log')
SRC = os.path.join(ROOT, 'reconstructed/java-client/src/main/java')

PRIM = {
    'String': 'java.lang.String', 'Boolean': 'java.lang.Boolean',
    'Integer': 'java.lang.Integer', 'Float': 'java.lang.Float',
    'Double': 'java.lang.Double', 'Long': 'java.lang.Long',
    'Object': 'java.lang.Object',
}

def norm(t):
    t = t.strip()
    return PRIM.get(t, t)

def main():
    log = open(LOG, encoding='utf-8', errors='replace').read()
    pat = re.compile(
        r'(s\d+/[\w\$]+\.java):(\d+): error: \w+ is not abstract and does not '
        r'override abstract method (\w+)\(([^)]*)\) in (\w+)')
    # slot -> (contract method, arg, iface)
    todo = {}
    for m in pat.finditer(log):
        slot, meth, arg, iface = m.group(1), m.group(3), m.group(4), m.group(5)
        todo[slot] = (meth, arg, iface)
    print(f'files: {len(todo)}')

    fixed, skipped = [], []
    for slot, (meth, arg, iface) in sorted(todo.items()):
        p = os.path.join(SRC, slot)
        if not os.path.exists(p):
            skipped.append((slot, 'missing'))
            continue
        s = open(p, encoding='utf-8', errors='replace').read()
        if not re.search(r'implements\s[^{;]*\b' + re.escape(iface) + r'\b', s):
            skipped.append((slot, f'no implements {iface}'))
            continue
        # find candidate: public <ret> NAME(TYPE ARG) where TYPE textually matches arg (or generic)
        arg_re = re.escape(norm(arg))
        cand = re.compile(
            r'public\s+[\w$.]+\s+(\w+)\(\s*' + arg_re +
            r'(?:\s+\w+)?\s*\)\s*\{')
        names = [c.group(1) for c in cand.finditer(s)]
        if meth in names:
            skipped.append((slot, 'already ok'))
            continue
        if len(set(names)) != 1:
            skipped.append((slot, f'ambiguous candidates {sorted(set(names))[:4]}'))
            continue
        old = names[0]
        # rename only the declaration (plus any this.name internal calls stay — the
        # method is the impl entry point; internal recursion is unlikely but guarded
        # by \b anyway)
        s2 = re.sub(r'(\bpublic\s+[\w$.]+\s+)' + re.escape(old) + r'(\s*\(\s*' + arg_re + r')',
                    r'\1' + meth + r'\2', s, count=1)
        if s2 == s:
            skipped.append((slot, 'decl regex failed'))
            continue
        open(p, 'w').write(s2)
        fixed.append((slot, f'{old} -> {meth}({arg})'))

    print(f'renamed {len(fixed)}, skipped {len(skipped)}')
    for slot, what in fixed[:50]:
        print(f'  OK {slot}: {what}')
    for slot, why in skipped[:25]:
        print(f'  SKIP {slot}: {why}')

if __name__ == '__main__':
    main()
