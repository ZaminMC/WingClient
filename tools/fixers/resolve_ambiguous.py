#!/usr/bin/env python3
"""S25 ambiguous-null batch resolver.
For each (file, line, method) with 'reference to X is ambiguous' caused by a null arg:
  1. read the staged source line -> extract the call text `recv.m(null...)`
  2. javap the jar class -> find the `Method X:(...)` descriptor invoked right after aconst_null
     in the method whose staged body contains that call
  3. rewrite `X(null` -> `X((T)null` where T is the descriptor's first arg type (staged-import-aware)
Usage: resolve_ambiguous.py <slot/file.java> <line> <method> ... (triples)
"""
import sys, re, subprocess, os

JAVAP = '/home/z/work/jdk/jdk-21.0.13.1+2/bin/javap'
ZIP = '/home/z/work/extract/WingClient/analysis/out/client/BLClient-1.8.9.decrypted.zip'
ROOT = '/home/z/work/extract/WingClient/reconstructed/java-client/src/main/java'

def pkg_of(rel):
    with open(os.path.join(ROOT, rel)) as f:
        return f.readline().replace('package ', '').strip().rstrip(';')

def jar_class(pkg, cls):
    return pkg.replace('.', '/') + '/' + cls.split('/')[-1]

def desc_to_java(d):
    m = {'I': 'int', 'Z': 'boolean', 'J': 'long', 'D': 'double', 'F': 'float', 'B': 'byte', 'C': 'char', 'S': 'short', 'V': 'void'}
    out, i = [], 0
    while i < len(d):
        c = d[i]
        if c == 'L':
            j = d.index(';', i)
            out.append(d[i+1:j].replace('/', '.'))
            i = j
        elif c == '[':
            # arrays: gather
            k = i
            while d[k] == '[': k += 1
            base = d[k]
            if base == 'L':
                j = d.index(';', k)
                name = d[k+1:j].replace('/', '.')
                i = j
            else:
                name = m[base]; i = k
            out.append(name + '[]' * (k - i))
        else:
            out.append(m[c])
        i += 1
    return out

def find_target(pkg, cls, call_text):
    """Run javap -c on the jar class; find invoke of the ambiguous method with a preceding aconst_null."""
    out = subprocess.run([JAVAP, '-c', '-p', '-cp', ZIP, pkg + '.' + cls.replace('/', '.')],
                         capture_output=True, text=True).stdout
    # collect all method descriptors matching after-null pattern
    hits = re.findall(r'aconst_null\s*\n\s*\d+: invoke\w+\s+#\d+\s+// (?:Interface)?Method [\w/$]+\.' +
                      re.escape(call_text) + r':\(([^)]*)\)', out)
    return hits

def main():
    triples = sys.argv[1:]
    assert len(triples) % 3 == 0
    for i in range(0, len(triples), 3):
        rel, line, meth = triples[i], int(triples[i+1]), triples[i+2]
        path = os.path.join(ROOT, rel)
        src = open(path).read().split('\n')
        call_line = src[line - 1]
        # extract receiver context: e.g. `db.getInstance().getModProfileManager().i(null);`
        pkg = pkg_of(rel)
        cls = rel.split('/')[-1].replace('.java', '')
        hits = find_target(pkg, cls, meth)
        print(f'{rel} L{line} {meth}(): bytecode descriptors after null: {hits or "NONE"}')
        if not hits:
            continue
        # choose first descriptor, map to java type
        args = desc_to_java(hits[0])
        t = args[0]
        # simple name for cast
        simple = t.split('.')[-1]
        new = call_line.replace(f'{meth}(null', f'{meth}(({simple})null', 1)
        if new == call_line:
            print(f'  !! no rewrite made for: {call_line.strip()[:70]}')
            continue
        src[line - 1] = new
        open(path, 'w').write('\n'.join(src))
        print(f'  -> {meth}(({simple})null  [{t}]')

if __name__ == '__main__':
    main()
