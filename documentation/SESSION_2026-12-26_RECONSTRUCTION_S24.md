# Java source reconstruction — session 24 report (2026-12-26)

## Headline

676 → **665 failing files**, 1,144 → **1,096 errors** (−11 files, −48 errors), plus a
full workspace disaster recovery that consumed roughly half the session.

## Disaster recovery (the sandbox was recycled between messages)

`/home/z/work` — the entire working tree with the repo, the JDK, mc jars — was gone.
Recovery took 4 steps with zero data loss:

1. **Repo**: `git clone --depth 1 --branch integration` from
   `https://github.com/ZaminMC/WingClient` — the repo is public, anonymous clone
   works (64,627 files). All critical assets live in the repo itself:
   `analysis/work/stage3-extra-classes`, `analysis/work/mc-relocated-dat/…jar`,
   `analysis/out/client/BLClient…zip`, `third-party/libs` (51 jars),
   `tools/fixers/*`, `reconstructed/java-client/src/main/java/s99995`
   (the attribution file). HEAD = `5678e6ca`, the S23 final commit.
2. **JDK**: system had JRE 21.0.13.1+2 (headless, no javac). Downloaded the
   Adoptium 21 GA JDK tarball via the api.adoptium.net v3 binary endpoint; it
   extracts to a directory literally named `jdk-21.0.13.1+2`, matching the path
   hardcoded in `tools/fixers/build_full.py` — no script changes needed.
3. **Baseline verification**: `build_full.py` reproduced 676 failing / 1,144
   errors / s99995 attribution — exact match with S23's pushed state.

**Push is blocked this session**: the GitHub token in AGENTS.md (`ghp_cUzU…`)
returns 401 Unauthorized / "Invalid username or token". All S24 commits are local
only. The token needs to be refreshed by the repo owner; then
`git push origin integration` will publish all of them (they are ordinary
sequential commits).

## Wave 1 — named 5-error files cured (8 files, 48 errors)

| File | Errors | Root cause & fix |
|---|---|---|
| u (s05781) | 5 | staged `t.java` (AssetUtil) missing the package-private statics the jar declares: added `mi(String)`, `eR()`, `cfr_renamed_0(int)` accessors (the last is Vineflower's escape for a method literally named `if`). |
| ax (s05384) | 5 | `aw.java` (Damage Tint) missing `access$000()` (LOGGER getter), `a(Clip)` and `beq()` (static field cbs set/get) used by its sibling runnable — added as package-private statics. |
| bdc$1 (s06000) | 5 | `bdc.java` missing all four synthetic accessors (`a(bdc,jy)`, `a(bdc,String)`, `a(bdc)`, `b(bdc,jy)`) that its skin-load callback uses — added, matching the jar signatures exactly. |
| ae (s02537) | 5 | three stacked issues: `ad.java` missing `access$000()` logger accessor; `(Iterable<int>)` cast (illegal — primitive type arg) → `(List<Integer>)`; `mc.dd`/`mc.zw` FQNs hijacked by the same-package `net.badlion.a.mc` namesake class → single-type imports (JLS 7.5.1). |
| aO + aP (s05349/50) | 5 | `aP implements aO.a<T>` in a non-generic class — the bare `T` bound to a namesake type instead of the interface's parameter; fixed as `implements aO.a<bF>` + `K(bF)`. `aO.lock(aO.a<T>)` had the same disease → `lock(aO.a<bF>)`. `List<b>` bound to render-package `b` → `List<net.badlion.a.b>`. |
| ar (s05252) | 5 | `aq.b` is a `private static enum` (publicize, S23 recipe) + two switch-map rebind lines said `aq.values()` but meant `aq.b.values()` / `aq.d.values()`. |
| Z (s05333) | 5 | synthetic accessors declared with namesake-bound return types (`cx` → render cx, `aui` → mc.aui): pin returns to FQNs (`net.badlion.clientcommon.util.cx`, `net.badlion.a.aui`); biome-name locals declared `Object` broke `WY + Object` concat → `String` (2 sites). |

## Playbook additions

1. **Workspace recovery runbook**: the repo is public and self-contained (jars,
   stubs, attribution file all committed). Recovery = clone + Adoptium JDK tarball
   (dir name matches the build script's hardcoded path) + build to verify. No
   out-of-repo state is required anymore — anything not in git was ephemeral.
2. **`cfr_renamed_0`**: Vineflower renames members whose names are Java keywords
   (`if`, `do`, …). When a sibling class calls `t.cfr_renamed_0`, add that exact
   accessor name; do not "fix" it to the keyword.
3. **Synthetic-accessor reconstruction** (S24's dominant pattern): when a sibling
   class calls `Host.access$000()`, `Host.a(Host,X)`, `Host.beq()` etc., read the
   true signatures from the jar (`javap -p`, incl. package-private statics) and
   add exactly those accessors to the staged host. S23's publicize-host recipe
   handles fields; this handles the synthetic getters/setters.
4. **Bare type-parameter capture**: inside a non-generic class, `T` in an
   implements/extends clause or method body is a *type name lookup*, not a
   type-variable reference — it binds to any same-package/importable class named
   `T`. Always spell the concrete type argument.
5. **Object-declared locals that break concats**: decompilers emit `Object varX`
   for locals assigned from multiple branches; when a later line does
   `CustomType + varX` or `varX.method()`, retype the declaration to the branch
   type (verify all assignments still compile).

## Remaining work (S25)

- **jI (s04136), c (s05133)** — the two remaining 5-error files from the tier.
- **59 ambiguous `method(null)`** — each needs a semantic pick between two
  overloads (`i(null)` on YC: YB vs Map; `k(null)` on Us: File vs WJ;
  `a(aCU,cx<Boolean>)` vs `a(aCU,aDl)` in aCX; varargs in HJ; …). A
  context-insensitive batch is not safe; do them one at a time.
- ~80 `no suitable method found`, ~380 cannot-find-symbol, 222 incompatible-types
  long tail.
- Top structural counts still zero: contract 0, name-clash 0, private-access 0,
  duplicate-class 0 — the residue is genuinely per-file.

## Git

Branch `integration`. Local HEAD after this session: 5 commits ahead of
`5678e6ca` (waves 1a-c, 1d-e, 1f, 1g, 1h). **Not pushed — AGENTS.md token is
dead (401).** Commits are sequential and conflict-free; a valid token is the
only thing needed to publish them.
