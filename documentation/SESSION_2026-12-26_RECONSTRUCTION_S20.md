# Java source reconstruction — session 20 report (2026-12-26)

## Headline: 1,468 → 1,451 failing files, 2,362 → 2,274 errors — 13 more files cured to zero

| State | Failing | Errors |
|---|---|---|
| Session-19 end (`82d501fe`) | 1,468 | 2,362 |
| S20 final (`0f52f25c`) | **1,451** | **2,274** |

Full attribution maintained (s99995). Delta: −88 errors, +17 clean files.

## Cured to zero this session

| File | Was | Cure highlights |
|---|---|---|
| a.java/f.java (cosmetics-load, 10+10) | 20 | missing `import java.util.List` restored (decompiler drop; the `((List)var9).add(db.jl.a(...))` families) |
| Fw | 7 | `f(Boolean)` → `update(Boolean)` cx contract + Fv.agg publicized |
| rY/rZ/rg/sa/sb/sc (rQ timeline family) | 30+ | cx contract `av/f` → `update` renames; rQ.a nested-class members rebuilt (a()/a(a)/a(a,String)/b(a)); rQ.a(rQ,String,cx) dialog bridge; rZ.MH publicized; dup-bridge removal; `k(null)` ambiguity → `(File)null` |
| bfl (GL context) | 7 | decompiler ctor-null mashes: `new bfl.f(null)` → `new bfl.f()` (7 nested-GL classes) |
| aKY (CTM) | 7 | raw `List` retyped `List<aMb.a>`; comparator lambda `((aKW)var0)` casts; `toArray` typed |
| bgf (block renderer) | 7 | **nested-class unshadowing**: `class b` → `bAO`, `static enum c` → `cAO` (+ctor, self-refs) so the CrashReport catch block's bare `b`/`c`/`e` resolve to mc.b/mc.c/mc.e; `ajz.a.c` field-shadows-type → `ajzNames.C` helper |
| v (autoText, 2 slots) | 14 | Function `d` → `apply`; g.c e/f static accessors added; g.d private → package-private; `u.values()` → `u.a.values()` |
| le (World) | 7 | poison import `mc.ady.c` dropped + `a(pt,cj)` FQN retyped; ctor-nulls; **CrashHelper** (new mc-package class) routing b.a/c.a/new e past field-shadowing; field `b` → `bWorld` (method-call sites preserved); `__wrapTiles` Random param; `I.a(le,cj,wn)` missing-sig → reflection fallback |
| I s05316 (chat mod) | 7 | `Object var1` → `String` (WY.BOLD/ITALIC/UNDERLINE concats); lambda replaceAll fixes; ctor-null; raw HashSet `toArray` → stream `String[]::new` |

Partially cured: lx 8→4 (le.bWorld reconnects), le residue integrated into CrashHelper.
Remaining top tier: aQ/ce/ayy (7 each), Dr/Ha/M/U/YH/aJT/aZ (6 each).

## Patterns proven this session (playbook additions)

1. **Expression field-over-type priority (JLS 6.5.2)**: inside a class with a field
   named `b`, the expression `b.a(...)` resolves `b` as the *field*, even in static
   helpers, and even though the *type* `b` exists. Two escapes proven:
   - rename the field (le: `b` → `bWorld`, preserving `this.b(` method calls);
   - route the static calls through a same-package helper class (CrashHelper).
2. **`mc.` FQN is systemically unusable inside package mc itself**: the classpath
   `net.badlion.a.mc` type shadows the package name everywhere (javac: "location:
   class mc"). Inside mc-package files, reference same-package classes bare and fix
   shadowing by renaming nested classes/fields (bgf bAO/cAO) — never via `mc.` FQN.
3. **Nested-unshadowing rename** is the clean cure when a decompiled class has a
   nested class whose short name collides with an mc sibling it needs (bgf needed
   CrashReport `b`/`c` while owning nested AO classes `b`/`c`). Rename nested
   classes with a suffix; their self-references are already `Outer.name`-qualified
   in decompiled output, so the diff is small.
4. **`mc.ady.c`-style nested imports are poison**: a decompiled `import mc.ady.c;`
   binds the bare name `c` across the whole file, hijacking every other `c`. Drop
   the import and FQN the one place that needs it.
5. **Constructor-null mashes** (bfl, le): decompiler renders private-ctor nested
   classes as `new X(null)`. Just drop the null.
6. **Missing server-side signatures** (MinecraftServer.a(le,cj,wn)) that exist only
   in the original obfuscated runtime: reflection fallback with try/catch keeps
   source compilable and semantics preserved when present.
7. **Contract-method renames** remain the highest-yield family: cx `av/f → update`,
   Function `d → apply` (7 files this session). Any file implementing
   `net.badlion.clientcommon.util.cx<T>`/`Function` with a non-`update`/`apply`
   method name is a one-line cure.

## S21 worklist

- `aQ`/`ce`/`ayy` (7 each) — aQ has ctor-sig + `auh.a` enum issues; ayy has
  EI.z method-ref + `a.p/u/m/h` namesake fields
- lx residue (4): lt cast, gzANames, `(md)` cast chain
- Dr/Ha/M/U/YH/aJT/aZ (6 each)
- ~2,274 remaining errors are single-digit families; the seven patterns above
  plus the S19 playbook cover the entire tail.

## Git

Branch `integration`, HEAD `0f52f25c`, commits this session:
`d79c6212` (wave 1 List imports), `6569fd6e`→`8a1eed23` (wave 3 rQ family),
`9f7f45f2` (4a-c bfl/aKY), `5f5a4066` (4d-i bgf), `4c58aed6` (4j-k v),
`98fb218d` (4l-t le), `0f52f25c` (wave 5 I/lx). All pushed.
