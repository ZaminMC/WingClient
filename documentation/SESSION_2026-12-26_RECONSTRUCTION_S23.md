# Java source reconstruction — session 23 report (2026-12-26)

## Headline: 1,408 → 676 failing files, 2,091 → 1,144 errors — the biggest single-session drop of the project (−732 files, −947 errors)

| State | Failing | Errors |
|---|---|---|
| Session-22 end (`eee819a8`) | 1,408 | 2,091 |
| S23 final (`7d6f9fe0`) | **676** | **1,144** |

Full attribution maintained (s99995 verified in every build log).

## The three mega-families (wave 1) — structural, batch-fixed

### 1. Private-member access after nested-class splitting (~128 errors, 64 host groups)
Decompiler-split sibling classes (A's nested classes became top-level B/C/… files)
still access the original host's private members. New tool
`tools/fixers/publicize_hosts.py`: parses the javac log, locates the staged host
declaration, drops `private` (package-private). 69 declarations across 61 hosts in
one pass, then 5 stragglers by hand (enum-shadow via `Enum.valueOf(X.a.class, …)`
recipe for `amm`-family holders; bU's `mc.adm` FQN hijacked by the
`net.badlion.a.mc` namesake class).

### 2. Interface-contract method names (~796 errors, the single largest family)
Vineflower emits impl methods with obfuscated names (`d`, `f`, `g`, `av`, `dx`…)
instead of the interface contract (`update`, `apply`, `accept`, `format`,
`onChange`, `compare`, `read`, `write`…). New tool
`tools/fixers/rename_contract_impls.py` (two matcher generations):
- v1: exact arg-text match — 185 renames
- v2: @annotation-tolerant, generic-return tolerant, FQN/simple arg unification,
  multi-arg, extends-base implicit impls — 275 more renames
Affected: cx (Badlion consumer callback), Ui/Um (gui widgets), adM/adL/adK,
Callable (58), Function/Comparator/TypeAdapter (gson), Pk/KB (JOML UI), no/Iu
(netty), FileVisitor, IEntityRenderer (OptiFine), OdinEventCallback — 500+ files.

### 3. Decompiler-emitted bridge methods (name clash, 63 errors)
Vineflower kept compiler-synthetic `METH(Object[,Object])` bridges next to the real
generic override → "same erasure, neither overrides" clashes. New tool
`tools/fixers/drop_bridges.py`: brace-exact removal of the Object bridge.
- **v4 lesson (recorded)**: line-based cutting corrupts Vineflower's same-line
  method chains (`}{ public…`) — 21 files were damaged, restored from HEAD, redone
  with balanced-brace surgery. Never delete by lines; cut from the `public` keyword
  to the matching `}`.
- All-Object-impl variant (19 files): the file's ONLY impl took Object params —
  `tools/fixers/retype_object_impls.py` reads the implements-clause type argument
  and retypes params (`Object` → `aaz.b`, `VJ.b`, …). One regex regression
  (`Objectaaz.b` mashes) repaired by follow-up pass.

Also fixed: gzANames twin-class duplicate (s06170 copy deleted, s99995 merged with
the e/E/D/C alias set), gz$1/bcy$4 switch-map enum refs.

## Wave 2 — named files cured to zero

| File | Was | Fix |
|---|---|---|
| dc | 5 | staged db missing `static Logger eR()` — package-private accessor added |
| gt | 5 | `fI().r(lB.qS())`: wildcard `Class<? extends yM>` can't witness `<T extends yM>` — raw call + `(lC)` result cast; 2 raw `Optional` → `Optional<aiQ>` |
| Sf | 5 | staged Qi's setter is `u(Float)`, jar kept `c(Float)` — alias added; 5× `Float.valueOf` wrapping |
| ae (s05365) | 2 | duplicate `update` produced by retype pass — merged |
| id | 5 | switch-map referenced `hX.a.X` but staged enum is `hX$a` (mangled name) — 6 refs remapped |
| aeq | 5 | lambda `Function` generics: staged `Xk` interface (has getX/getY/getZ) is the element type, not mc.cj; namesake `net.badlion.a.cj` bypassed via `import mc.cj` |
| bF | 5 | **playbook correction**: single-type import `mc.aug` DOES beat a same-package namesake (JLS 7.5.1) — prior sessions' belief "same-package always wins" was wrong. Plus 3 false `@Override` on empty hooks |
| BdeNames | 5 | `bde$a.a()` returns `eu` (Direction) not int — retyped ca/cb/cc; ghost cv/rv dropped (no constant `v` exists) |

## Playbook additions this session

1. **Single-type import beats same-package namesake** (JLS 7.5.1) — corrects S21's
   classpath-order rule; use `import mc.X;` whenever a same-package `X` hijacks.
2. **FQN escape is impossible when a same-package class is named `mc`** — the FQN
   `mc.Whatever` resolves against the class `net.badlion.a.mc`; only a single-type
   import can disambiguate.
3. **Nested-class-split private access**: publicize the host member
   (package-private), never bridge by reflection when both sides are staged source.
4. **Contract-name restoration is mechanical** whenever the interface is generic:
   the impl's unique same-arity method is the contract method, rename it.
5. **Bridge removal must be brace-exact** (see v4 lesson above).
6. **Wildcard-class witnesses fail**: `Class<? extends B>` cannot witness
   `<T extends B>` — call raw and cast the result.
7. **Mangled nested names**: staged files may declare `hX$a` where the decompiler
   text says `hX.a` — trust the staged declaration, rewrite the reference.
8. **Enum-holder accessors**: verify the REAL return type in the jar (bde$a.a() →
   eu) before generating Names-helper methods; drop ghost constants.

## Remaining work (S24)

- 59 `reference to X is ambiguous` errors — `method(null)` with two applicable
  overloads; needs case-by-case semantic picks (context type or both-sigs review).
  Sample groups: `i(null)` YC (YB vs Map), `k(null)` Us (File vs WJ),
  `a(aCU,cx<Boolean>)` vs `a(aCU,aDl)` in aCX, varargs-vs-arg in HJ.
- ~80 `no suitable method found for a/b` + 380 cannot-find-symbol long tail.
- Top 5-error files left: ae (s02537, Iterable<int> + ad.access$000), jI, c
  (s05133), Z, aO, ax, u, bdc$1, ar (s05252 switch-map on private aq.b).
- Structural families still zero: contract 0, name-clash 0, private-access 0,
  duplicate-class 0. The residue is now genuinely case-by-case.

## Tooling shipped this session

- `tools/fixers/publicize_hosts.py` — log-driven private→package-private batch
- `tools/fixers/rename_contract_impls.py` — contract-name restoration (v2 matcher)
- `tools/fixers/drop_bridges.py` — Object-bridge removal (brace-exact)
- `tools/fixers/retype_object_impls.py` — all-Object impl retyping from implements clause

## Git

Branch `integration`, HEAD `7d6f9fe0`. Session commits: `9cf475c7` (aZ+enum hosts),
`d8abe3cf` (publicize+rename v1), `3e0c629c` (rename v2), `01c9e62e` (rename v3),
`906b5399` (bridges v5), `2dbda28c` (retypes+gzANames), `f07b503e` (dc/gt),
`7db67247` (Sf/ae), `c3779822` (id/aeq), `ab30c932` (bF), `7d6f9fe0` (BdeNames)
— all pushed.
