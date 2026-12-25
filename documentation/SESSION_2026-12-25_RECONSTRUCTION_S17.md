# Java source reconstruction — session 17 report (2026-12-25)

## Headline: 1,534 → 1,503 failing files, 3,090 → 2,739 errors — nine more wave families cured

| State | Failing | Errors |
|---|---|---|
| Session-16 end (`22a5f4ff2`), re-verified at session start | 1,534 | 3,090 |
| S17 final (`22937d07e`) | **1,503** | **2,739** |

Full attribution maintained (build completes through `s99995`, no abort-truncation).
Delta: −31 files, −351 errors.

## What ran (the engine)

1. **Baseline integrity first.** The session opened with one dirty file (a leftover D2
   whole-ternary `(boolean)` wrap on `oG.java:3030`) — reverted, then re-baselined to
   exactly 1,534/3,090 before any fixer ran. A nested-cast "census" detour (378 sites)
   was investigated and **rejected as mostly legal decompiler chains** — two bad strip
   waves were fully reverted (`git checkout`), baseline re-verified bit-exact, lesson
   logged: *decompiler-emitted redundant-but-balanced cast chains are legal code; only
   error-driven fixes, never source-shape sweeps.*
2. **C→D2→K fixpoint round 1**: C restored 619 Object→typed methods (its 2nd landing
   after the detour revert), D2 caret-casts 608, K de-bridged 621. Errors 3,090→3,017.
   Round 2: D2 exhausted (0), K 4 → 2,932.
3. **Wave 3 families** (stubs + helpers):
   - `ListQuadsOverlay.addQuad(bgg, als)` 2-arg stub + `ConnectedTexturesCompact` staged
     (CT 63→37; CustomItems/unmasked cascades followed).
   - FIXER N: 38 static-final writes un-finaled (26 files).
   - FIXER H2 (generalized const-shadow helper): `atTNames`/`IJNames`/`IiNames`/`RqNames`
     with `Enum.valueOf(X.a.class, …)` class-literal fields — the field-shadow cure.
   - FIXER O + P: erasure-equal duplicate methods deleted (aLW/aLK/aLP/aLQ/aLw/aMg/aMi
     family — decompiler emitted `parse(String, aMb.a)` + `parse(String, net.badlion.a.aMb.a)`
     twice+; P fixed O's normalizer by qualifying lowercase-led nested refs).
   - Synthetics: `this$N`/`val$X` un-privated across bcy/bdg/bnp (17 decls).
   - OptiFine core: `VboRange` staged from usage, bqs +GL15-long members, `mc.hv`
     (S45PacketTitle + Type enum) staged, `hX$a` tutorial-step enum staged (top-level
     dollar-name form — the tree's nested-class convention).
4. **SwitchMap family closed** (ave$10, bcy$4, cq$1, bgo$1): the decompiler emits the
   `$SwitchMap$…` array *assignment* without its `int[]` declaration — declare it, then
   remap field-shadowed enum refs (`auh.a.c` → `auhNames.C`, `cq.c.a` → `cqNames.PA`)
   through `*Names` class-literal helpers.
5. **avh.a OptiFine consts**: GuiOtherSettingsOF referenced `avh.a.LAGOMETER` etc.;
   staged vanilla enum has only a–S/R (45 consts, no OptiFine). Appended 10 OptiFine
   consts (aT..bC — first attempt T..AC collided with existing private fields U..Y;
   renamed), plus `avhANames` uppercase aliases. GOSOF + cc cured.

## Family ledger this session

| Family | Cure | Files |
|---|---|---|
| C restore (Object→typed) | methods restored | 619 |
| D2 caret-casts | insertion | 608 |
| K de-bridges | removal | 625 |
| N static-final writes | un-final | 26 |
| H2 const-shadows | class-literal helpers | 9+ |
| O/P dup-methods | erasure-equal delete | 34 |
| synthetics private | un-private | 10 |
| SwitchMap decls | declare + helper | 4 |
| OptiFine enum consts | append + alias | 2 |
| staged classes | VboRange/Compact/mc.hv/hX$a/CustomItemsComparator | 5 |

## What's left (the honest worklist)

- `ConnectedTextures` (36), `oG` (32), `CustomItems` (27), `Config` (17),
  `RandomEntities` (17), `aab` (16): deep-signature work — wrong-`a` resolution in
  `net.badlion.a` (star-import ambiguity), amm/amj private access, `atg.a`/`zw.a`
  misretyped returns, missing `x.bAy()`.
- The 372-count `incompatible types` residue is no longer D2-curable (D2 exhausted);
  each needs the true signature from javap or a staged stub member.
- 45 override/interface bridges, 18 ctor mismatches, 13 non-static `a` refs.
- The `atT` `.values()` pattern (class-literal `getEnumConstants()`) is proven and
  reusable for every remaining `X.a.values()` field-shadow.

## Proven patterns (add to the playbook)

- **Field-vs-nested-class shadow**: helper class `XNames` in the owner's package with
  `public static final X.a CONST = Enum.valueOf(X.a.class, "…")` — the class literal
  resolves as a TYPE position, immune to the field shadow. Fields, not methods, for
  zero-call-site friction. For `.values()` use `X.a.class.getEnumConstants()`.
- **Missing `$SwitchMap$` declaration**: the decompiler writes the assignment only;
  prepend `int[]`. Never rename the variable — dollar names are legal identifiers.
- **Erasure-equal dupes**: normalize param lists by FQN-qualifying *lowercase-led*
  nested refs (`aMb.a` → `net.badlion.a.aMb.a`) before grouping.
- **Nested classes in this tree** are top-level files with dollar names
  (`bcy$3.java`, `class cq$1`) — `static` modifier must be dropped.
- **Legal ≠ broken**: balanced redundant cast chains compile; don't "clean" them.

## Git

- Branch `integration`, HEAD `22937d07e`, commits this session:
  `fa20631f2` (fixpoint r1), `36057f18d` (r2), `7599b2dba` (3a), `25115ebba` (3b),
  `53589133c` (3c-f), `f8461425d` (3g-i), `d334c40d6` (3j), `343a23ade` (3k-l),
  `f24b0d63c` (3m), `b05ad92fa` (4a), `0bcccb855` (4b-c), `22937d07e` (4d-e).
- All pushed to `origin/integration`.
