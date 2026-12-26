# Java source reconstruction — session 21 report (2026-12-26)

## Headline: 1,451 → 1,426 failing files, 2,274 → 2,160 errors — 20 more files cured to zero

| State | Failing | Errors |
|---|---|---|
| Session-20 end (`46ca35eb`) | 1,451 | 2,274 |
| S21 final (`0fbcac89`) | **1,426** | **2,160** |

Full attribution maintained (s99995). Delta: −114 errors, +25 clean files. Biggest single-session error drop since S18.

## Cured to zero this session (20 files)

| File(s) | Was | Cure highlights |
|---|---|---|
| aQ (both slots) | 14 | staged auh decompiler-drop restored (fields a-e, 3 ctors, nested enum a); single-type imports mc.jy/mc.nb/mc.auh bind jar versions past net.badlion.a namesakes; `auh.a.c` field-shadow → Enum.valueOf escape; false @Override dropped; raw Set<Xk> |
| ce (both slots) | 15 | cx a→update; mc.amv/mc.pk single imports (badlion namesake overrides); 2 false @Override |
| ayy (both slots) | 10 | FmtNames helper (mc.a TextFormatting consts past ayl.a field-shadow); ArrayList<axS> typed; raw-EI cast → diamond; cx<String> lambda typed |
| lx (8 across session) | 8 | staged duplicate lt.java DELETED (jar twin wins; the dup split staged/jar types and broke aF()); lt itself fixed (serialize/deserialize contracts, ctor-null, typed list); gzANames helper; FmtNames.O; mb<K,V> generic cast (UserList b(K) overload clash); method-ref detour past the mc-name-hijack |
| Ha + GZ | 12 | GZ package accessors (aiJ/aiK) + adM b→accept |
| Dr + Dq | 12 | Dq access_Si + cx f→update |
| YH | 6 | BL-zip YC vs stage3 YC classpath split (javac binds cp-first BL version lacking vV()/a(YC,File) statics) → YHBridge nested reflection helper |
| M (both slots) | 7 | H<V> bAM→bAI contract; mc.axu import; a(null) → (Runnable)null |
| U (all 3 slots) | 8 | cx av/g→update ×2; mc.zw import |
| atk | 6 | atg.f private→package-private enum (switch-map) |
| ca (both slots) | 7 | mc.ahu import; Enum.valueOf consts F/H/G/A; ahu_a_bridge reflection for static a(cq,cq) |
| aJT | 6 | lost `char var13` declaration restored |
| wn s06237 + WnNames | 12 | WnNames bottom typed wn.a via Enum.valueOf |
| BgrNamesB | 6 | bgr.b typed returns via Enum.valueOf |
| BfjNames + caller | 12 | bfj$a is an int-constant class not an enum — bare `a.X` constants via restored mc.bfj.a import; bottom static int rX() |
| nF + nE | 6 | nE access_Hi + WY.BOLD.toString() concat |
| so + sm | 6 | sm access_MT |
| azk$1 + azk | 6 | azk access_e(azh)/access_g(bde); run() rewritten bde-direct (ping e=-1L, version d=msg) |

Partially cured: aZ 6→4 (mc.wn/alz bound; bk/bj Badlion render chain needs a deeper rebuild — deferred to S22 with the bgo/bgl callers).

## Patterns proven this session (playbook additions)

1. **Staged-jar twin split**: a decompiled source file for a class that already exists in the
   classpath jars makes javac see two distinct types with the same FQN (staged source wins the
   name, jar keeps the method signatures) — every cross-reference then fails "X cannot be
   converted to mc.X". Cure: DELETE the staged twin when the jar version is identical
   (javap-compare first; lt was byte-identical in shape).
2. **Classpath-order member shadowing (BL vs stage3)**: two binaries of the same FQN on the cp
   — javac binds the earlier entry; helpers written against the later entry's statics fail.
   Cure: nested reflection bridge (YHBridge), or reorder cp deliberately (risky, global).
3. **Single-type import beats same-package namesake**: `import mc.lt;` / `import mc.axu;`
   inside a net.badlion.a-class file rebinds the bare name to the jar class even when a
   net.badlion.a namesake exists. This is the standard cure for "X cannot be converted to mc.X"
   families (aQ/ce/M/U/aZ).
4. **Type-position vs expression-position asymmetry**: `ahu.a` as a *type* resolves to the
   nested enum, but as an *expression prefix* resolves to the static field (amm). Constants
   must go through Enum.valueOf; static methods need a bridge method (see ca).
5. **Nested-class import binds only the simple name**: `import mc.bfj.a;` binds `a`, but does
   NOT help other files' `a` references; and helper files that did `import mc.wn.a;` while
   *returning* type `a` got TextFormatting. Never write helper return types as single-letter
   names that collide with mc.a.
6. **Names-helper hygiene**: every helper (Wn/Bgr/Bfj/Fmt/gz/ajz/aiw/Crash) must reference
   target classes BARE (never `mc.` FQN — poisoned from inside package mc), and must type
   returns explicitly (never `static a rX()`).
7. **Lost local declarations** (aJT `char var13`): decompiler drops a local that is only used
   in compound assignments (`var13 = var1.charAt(...)`) — redeclare with the seed value.
8. **int-constant nested classes are not enums** (bfj$a): Enum.valueOf fails; use plain
   `bfj.a.X` constant access via the single-type import.

## S22 worklist

- `aZ` residue 4 (bk.fE / Badlion bj method chain: bgo/bgl/bk family needs fE field + bj k/l/a methods rebuilt)
- `cq` s03799 6 (bgr.b float-deref chain), `kh` 6 (aCU::isActive method-ref + petData.a ambiguity)
- `GuiOtherSettingsOF` 6 (TooltipManager/GuiOptionButtonOF/GuiOptionSliderOF optifine stubs)
- KR/Ny/aHc (5 each), then the ~2,160-error long tail (mostly 1-3 per file)

## Git

Branch `integration`, HEAD `0fbcac89`, commits this session:
`bf2851a4` (wave 1 aQ/ce), `00146328` (ayy), `a5c3edde` (lx), `7ed4111d` (Ha/Dr/YH),
`5202cb7f` (M/U), `b977745d` (atk/ca/aZ), `04a83fb8` (aJT/Wn/Bgr), `bf24c775` (nF/so),
`0fbcac89` (azk$1) — all pushed.
