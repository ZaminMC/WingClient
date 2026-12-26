# Java source reconstruction — session 22 report (2026-12-26)

## Headline: 1,426 → 1,408 failing files, 2,160 → 2,091 errors — 15 more files cured to zero

| State | Failing | Errors |
|---|---|---|
| Session-21 end (`46bba583`) | 1,426 | 2,160 |
| S22 final (`5e1e9bc0`) | **1,408** | **2,091** |

Full attribution maintained (s99995). Delta: −69 errors, +18 clean files.

## Cured to zero this session (15 files)

| File | Was | Cure highlights |
|---|---|---|
| aip (S17 leftover) | 3 | CqbNames helper — `cq.b.values()`/`cq.b.a` expression-position shadowing by enum-constant `b`; type-position `cq.b.class` + Enum.valueOf escape (S21 pattern #4) |
| cq s06170 | 2 | CqNamesC retyped to `cq.c` returns (was int, poison import `mc.cq.c` dropped) |
| cq s03799 | 6 | BgrBNames helper for `bgr.b.X` float-const hijack; **helper must live in the consumer's package** (mc-package-private class invisible from net.badlion.a) |
| kh | 6 | raw `List`→`List<aCU>`, `Object var17`→`List<aNS>` (bId() contract), `petData.a((aDn)null)` overload disambiguation, `ArrayList<String>`, raw stream casts dropped |
| aHc | 5 | stream element types: one chain `map(aCU::bru)`→`List<Integer>` (md ctor contract), other `List<aCU>` (no map) — same var name, different content types |
| KR + KN | 5+1 | KN `static Library LB()` delegate + `KN.a.a(KN.a)` File-accessor rebuilt (font pipeline); KN `Object var1`→`List<File>` |
| Ny | 5 | boolean-vs-int `n4` split (NB.a returns boolean; second n4 use is int — separate variable), `Object`→`Pair<Integer,Integer>` cast (VX.dc), typed `List<NB.b/c>` render lists |
| GuiOtherSettingsOF | 6 | avhANames +`a(int)` ordinal mapping; `resetSettings()`→`avh.a()`; 3 new OptiFine stubs — **jar avp is a hollow shell; avs is the real GuiButton** (6-arg ctor), stubs extend avs |
| arO | 5 | arN.a private→package-private enum (switch-map, same as atg.f in S21) |
| aut | 5 | lost `chO`/`chP` field decls restored (String[]/Enum[]) + cx `av`→`update` |
| auG | 5 | missing `java.util.LinkedList` import; `List<bF>`→`List<auV>` (biH contract; auV extends render.bF) |
| aJf | 5 | `new aJf.a(null)` ctor-null mash ×2 (private no-arg), `aJf.a.aR(var3, var2, null)` 3-arg mash → 2-arg, raw handler List typed `aR` |
| aPk | 5 | mc.jy single-type import past namesake; `Object var4`→`bmk` (texture glId `b()` on bly/bmk) |

## Patterns proven this session (playbook additions)

1. **Helper placement rule**: a package-private Names-helper is only visible inside its own
   package — put it in the *consumer's* package (BgrBNames failed in mc, worked in net.badlion.a).
2. **Expression-position enum shadowing, helper recipe**: `X.y.CONST` where `y` is both a
   nested enum type and an outer enum constant → in a same-package helper use
   `Enum.valueOf(X.y.class, "CONST")` (class-literal is type-position and resolves).
3. **One raw var, two content types**: decompiled locals reused across stream chains with
   different element types (`List var5` once `List<Integer>` after `map`, once `List<aCU>`
   without) — type each *use* from its chain, not from the name.
4. **Hollow jar classes**: some relocated MC classes in the dat jar are stripped to no-arg
   shells (avp); the real implementation moved (avs extends avp). Stubs must extend the class
   that actually carries the ctor.
5. **Decompiler ctor arg-count mashes**: `new Nested(var1, var2, null)` where the trailing
   null is the synthetic outer-class ref — drop it (aJf.aR); `new Outer.Inner(null)` where the
   ctor is private no-arg — drop the arg entirely (aJf.a).

## S23 worklist

- `aZ` residue 4 (bk/bj Badlion render chain: needs fE field + bj k/l/a methods)
- `bF` s03709 5 (mc.aug namesake + false @Override), `ae` 8 (2 slots: `Iterable<int>` + ad.access$000), `aeq` 5 (adT.aXg static + Yh lambda)
- Next 5-error tier: aJf done; remaining ~20 files at 5 errors (aut done, auG done; dc/gt/id/…)
- Then the ~2,091-error long tail (mostly 1-4 per file)

## Git

Branch `integration`, HEAD `5e1e9bc0`, commits this session:
`78966b5b` (aip), `b70108c9` (cq both slots), `3fec324a` (kh), `4c342178` (aHc/KR/KN/Ny),
`cb55da8d` (GuiOtherSettingsOF), `a0edc797` (arO/aut/auG), `5e1e9bc0` (aJf/aPk) — all pushed.
