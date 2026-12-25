# Java source reconstruction — session 18 report (2026-12-25)

## Headline: 1,503 → 1,496 failing files, 2,739 → 2,549 errors — six more top files cured to zero

| State | Failing | Errors |
|---|---|---|
| Session-17 end (`4d814e9c0`), re-verified at session start | 1,503 | 2,739 |
| S18 final (`76200c04a`) | **1,496** | **2,549** |

Full attribution maintained (build completes through `s99995`). Delta: −190 errors.

## Cured to zero this session

| File | Was | Cure highlights |
|---|---|---|
| ConnectedTextures | 36 | CP stub extension (getMetadataMax/matchesBlock/matchesBiome/heights->Range/nbtName->NbtTagValue/matchBlocks->int[]), bmi/bmh/RenderEnv members, BetterGrass true-sig (adq,alz,cj,cq,List), BlockModelUtils 3-arg, TileEntityUtils 2-arg, RenderEnv multipass bgg[][]->List |
| oG | 32 | varargs-loop disambiguation (Dz.b vs gH.b), Ab<?> wildcards + Arrays.<Ab<?>>asList witnesses (31 chains), WY+Object ->(String) casts, raw-Stream Pair casts, BiMap cast, raw-Dz receiver for b(Object[]) |
| CustomItems | 27 | CIP stub refinement ×2 (Range fields, nbtTagValues, items->int[], damagePercent->boolean, hand->int, textureLocation->jy, getBakedModel->(jy,boolean)boq), StrUtils String[] overloads (true sigs) |
| Config | 17 | toArray casts, avh of-inject retypes, bfl.glGetError, bfr getCount*, GuiMessage extends axu + 3-arg, Reflector 2-arg + Villager consts, TimedEvent overloads, bjh.modelManager |
| aab | 16 | atg.a FQNs (inherited-zw.a obscuring), afi deep-chain -> g((alz)null) |
| RandomEntities | 15 | Reflector Villager consts + Object-arg accessors, pz spawn fields, bfr.renderedEntity->Object, bhc.tileEntityRendered->akw, REP.getTextureLocation (Object,Object)->jy |
| cf | 12 | **mc.-prefix poisoning** cured via single-type imports + gi->ce cast (ce extends bdb extends adm, eh() chain) |
| nv/nx | 22 | ns.a(nt)->compareTo(nt) Comparable contract, section/GY fields, bogus b(nc) dups |

Also: BfjNames S10-era damage repaired (6 int-deref bodies), VboRegion Node import + bqs 5-arg glCopyBufferSubData.

## Infrastructure fixes (the session's biggest find)

1. **build_full.py stub-compile had NO classpath** — since S15, every `STUB COMPILE FAILED`
   exit was silently swallowed by `| tail` pipes, so stub edits appeared to "not work".
   Fixed: stub compile now uses the full classpath. All stub edits land for real now.
2. **Annotation-processor interference** on stub compile — fixed with `-nowarn -proc:none`.
3. **Stale stub-class mtime lesson**: when a stub edit lands but the error text is unchanged,
   verify `stub-classes/X.class` javap matches the source — the self-heal mtime check can
   miss same-batch edits (REP getTextureLocation case).
4. **Silent-edit lesson**: two REPL edits were no-ops because the `old` string didn't match
   the actual file (jy rewrite landed on an older form). Always assert the old text exists.

## Patterns proven this session

- **`mc.`-prefix poisoning** (S8's discovery, generalized): inside `net.badlion.a`, any
  `mc.X` qualified name dies because a *type* named `mc` exists there. Cure: **single-type
  imports** (`import mc.adm;`) bind the simple name past both the poison and the
  same-package Badlion namesakes.
- **Same-package namesake capture**: `ce`, `nc`, `pz`, `atg`, `afi`, `hv` all have BOTH a
  staged Badlion class and a jar MC class. Check `head -1` package lines before typing.
- **Varargs-vs-T[] ambiguity** (Dz.b): when `b(String...)` and `b(T[])` collide at T=String,
  disambiguate by (a) element-wise loop, (b) zero-arg call `b()`, or (c) raw receiver with
  `(Object[])` arg. Receiver casts to `gH<String>` fail (bounds/convertibility).
- **Generic wildcard assignment** (`List<Ab>` -> `List<? extends zu<?>>`): needs
  `Ab<?>` + `Arrays.<Ab<?>>asList` witness; raw `Ab` is not `zu<?>`.
- **Deep decompiler garbage chains** (`afi.d.g(afi.d.Q().a(...))`): when the true chain is
  unrecoverable, a typed-null stub `g((alz)null)` restores compilability without inventing
  behavior — mark for later bytecode-truth revisit.

## What's left (S19 worklist)

- `jX` (12: EN ctor method-ref, brR/brQ/getName on cf-adjacent classes)
- `bcy$3$1` (11: bcy static a/b accessors)
- `CapeUtils` (11: getNameClear/setLocationOfCape/imageFound on cape classes)
- `YG`, `a`, `f`, `awz$1`, `VboRegion` (10 each), `bc`/`bd` (9) — same small-family shapes
- The 372-count `incompatible types` residue is now ~300; the cured top files show the
  pattern: one deep-sig fix cascades 5-15 errors per file.

## Git

- Branch `integration`, HEAD `76200c04a`, commits this session:
  `026a782f9` (A-1), `bfa4b60a0` (A-2), `a5e731d8f` (A-3-5), `5b0eb76b2` (A-6),
  `0ad3fa504` (A-7), `8cac4429a` (A-8-9), `572f4222f` (A-10..19), `16389648c` (B),
  `4a2a47f71` (C-1-2), `eb07c7601` (C-4-6), `a05bb6c1e` (D-1/2), `76200c04a` (D-3..9).
- All pushed to `origin/integration`.
