#!/usr/bin/env python3
"""Rebuild proper generic signatures for all-Object impl methods.

Error: `METH(Object) in FILE and METH(T) in IFACE have the same erasure,
yet neither overrides the other` where FILE's only impl takes Object.
Fix: read the interface's type argument from the implements/extends
clause and retype the Object param(s) accordingly, dropping the
now-redundant cast in the body when trivial.
"""
import re
import os

ROOT = '/home/z/work/extract/WingClient'
LOG = os.path.join(ROOT, 'reconstructed/java-client/target-linux/javac.log')
SRC = os.path.join(ROOT, 'reconstructed/java-client/src/main/java')

PRIM_BOX = {'String': 'String', 'Boolean': 'Boolean', 'Integer': 'Integer',
            'Float': 'Float', 'MutableBoolean': 'MutableBoolean',
            'MutableInt': 'MutableInt', 'MutableDouble': 'MutableDouble'}

def main():
    log = open(LOG, encoding='utf-8', errors='replace').read()
    pat = re.compile(
        r'(s\d+/[\w\$]+\.java):(\d+): error: name clash: '
        r'(\w+)\((Object[^)]*)\) in \S+ and \3\((\S+)\) in (\S+) '
        r'have the same erasure')
    todo = {}
    for m in pat.finditer(log):
        todo.setdefault(m.group(1), []).append((m.group(3), m.group(5)))
    print(f'files: {len(todo)}')

    fixed, skipped = [], []
    for slot, pairs in sorted(todo.items()):
        p = os.path.join(SRC, slot)
        if not os.path.exists(p):
            skipped.append((slot, 'missing'))
            continue
        s = open(p, encoding='utf-8', errors='replace').read()
        orig = s
        for meth, want in pairs:
            # find implements clause type arg: class X implements IFACE<T...>
            iface_re = re.compile(
                r'implements\s+[\w$.]*' + re.escape(want) +
                r'\s*<([^>{]*)>', re.S)
            im = iface_re.search(s)
            ext_re = re.compile(
                r'extends\s+[\w$.]*' + re.escape(want) + r'\s*<([^>{]*)>', re.S)
            em = ext_re.search(s)
            arg = None
            for m2 in [im, em]:
                if m2:
                    # For 2-arg interfaces (BiFunction-like) take first type arg
                    parts = [x.strip() for x in m2.group(1).split(',')]
                    arg = parts[0]
                    break
            if not arg:
                skipped.append((slot, f'no type arg for {want}'))
                continue
            arg = arg.split('<')[0].split('.')[-1]
            head = re.compile(
                r'(\bpublic\s+[^\n{]*?\b' + re.escape(meth) +
                r'\(\s*)(?:final\s+)?Object(\s+\w+)')
            hm = head.search(s)
            if not hm:
                skipped.append((slot, f'nf {meth}'))
                continue
            s = s[:hm.start(2)] + arg + s[hm.end(2):]
        if s != orig:
            open(p, 'w').write(s)
            fixed.append((slot, pairs))

    print(f'retyped {len(fixed)} files')
    for slot, pairs in fixed:
        print(f'  OK {slot}: {pairs}')
    for slot, why in skipped[:12]:
        print(f'  SKIP {slot}: {why}')

if __name__ == '__main__':
    main()
