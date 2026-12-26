# Java source reconstruction — session 25 report (2026-12-26)

## Headline

676 → **613 failing files**, 1,144 → **1,017 errors** (−63 files, −127 errors). The
`method(null)`-ambiguous family is now **fully cleared** (was 48 sites in 48 files;
0 remain). README rewritten as a concise progress page per project owner request.

## Ambiguous-null family: batch-cleared with a bytecode-dispatch pipeline

Every `error: reference to X is ambiguous` was a `recv.m(null)` call where javac
can't pick between two overloads that both accept null. The original jar bytecode
records the *exact* overload that was invoked (invokevirtual descriptors), so each
fix is mechanical and evidence-backed:

1. `javap -c` the jar class, find the `aconst_null` → `invokeXxx Method m:(Ltarget;)` pair.
2. Rewrite `m(null)` → `m((target)null)` in the staged source (FQN when a namesake
   class shadows the simple name).

Built `scripts/resolve_ambiguous.py` (repo copy: `tools/fixers/`) to automate the
probe step; the rewrite itself stayed manual-review per site.

Sub-families discovered and killed in bulk:

| Pattern | Meaning | Files |
|---|---|---|
| `k((Wr)null)` | `db.minecraft.k(Wr)` — leave-world/launchWorld(World) | 17 |
| `a((axu)null)` / `a((bdb)null)` | `ave.a(...)` — set screen / unload world client | 4 |
| `a((Vg)null)` | `eH.a(Vg)` — emote stopAnimation avatar clear | 5 |
| `a((aCU)null, (cx<Boolean>)null)` | cosmetics/chat UI callback pairs | 4 |
| one-offs: `(Yl)`, `(Map)`, `(Class)`, `(Xl)`, `(zu)`, `(aCN)`, `(alB)`, `(ayW)`, `(String)`, `(FileFilter)`, `(bK)`, `(Vk)`, `(Iu<?>)`, `(axP)`, `(ew)` | — | 18 |

## Other cures this session

- **jI s04136** — `zV.n(List)` was a decompiler recursion artifact (`this.n(var1)`
  self-call); jar bytecode shows `BN(); n((Collection)var1)`. Also raw `List` →
  `List<aCU>` for lambda member lookup.
- **c s05133** — raw `List` generics for tutorial/survey stream lambdas.
- **aOl/aOG** — the `ave` namesake tangle: aOl's `minecraft` field is genuinely
  `mc.ave` (Minecraft), while same-package `net.badlion.a.ave` is a tiny callback
  class that captured aOG's ctor signature. Fixed with `import mc.ave` in aOG
  (single-type import beats same-package resolution). 3 null casts to `(axu)`.
- **yQ s04939** — conditional `Class<hL> = cond ? hL.class : hm.class` widened to
  `Class<? extends yM>` (both extend yM per jar).
- **aCX s01524 / yF s04928 / ayo s05946 (partial)** — raw-type collections feeding
  lambdas, method-ref casts.

## Playbook additions

1. **Bytecode-dispatch null casts**: the dispatch target of every ambiguous null is
   in the jar; never guess overload semantics from context — always `javap -c`.
2. **Field-shadows-type**: `mc.f.a(char)` where the enclosing class also declares a
   field `f` — the field wins name resolution and the call breaks. ayo (s05946) is
   the remaining case; `mc.f` prefix gets captured by the `net.badlion.a.mc`
   namesake's supertype chain (`mb.f: ParameterizedType`). Needs a dedicated
   approach (import-static or field rename with justification) — left for S26.
3. **Namesake package import**: when class `X` in package P is shadowed by an
   import-on-demand of package Q containing X, a single-type `import Q.X;` restores
   the intended binding (JLS 7.5.1 regularity).

## Numbers

- Session start: 676 failing / 1,144 errors. End: **613 / 1,017**.
- 63 files cured this session; cumulative S23→S25: 1,408 → 613 (−795).
- Clean sources: 5,747 / 6,360 = 90.4%.
- README.md now carries the concise progress table (S17→S25 trend, % done,
  sessions-remaining estimate).
- All work pushed to `origin/integration` (new token works; S24's 6 backlog
  commits went up first, then every wave commit of this session).

## Remaining work (S26)

- **ayo s05946** (4 errors) — the field-shadow puzzle above.
- ~150 no-suitable-method, ~380 cannot-find-symbol, ~200 incompatible-types long
  tail across 612 files; largest single-file error count is now ~10, so the long
  tail is genuinely flat — no more mega-families detected in the residue.
- Estimated completion: ~8–12 more sessions at the current pace (−50 files/session).

## Git

Branch `integration`, all commits pushed through wave 2w + this report. Commit
style: one commit per wave with before/after counts.
