# Java source reconstruction — session 19 report (2026-12-26)

## Headline: 1,496 → 1,468 failing files, 2,549 → 2,362 errors — 14 more files cured to zero

| State | Failing | Errors |
|---|---|---|
| Session-18 end (`0498a4cf8`) | 1,496 | 2,549 |
| S19 final (`12d5fec7`) | **1,468** | **2,362** |

Full attribution maintained (build completes through `s99995`). Delta: −187 errors.

## Session event: workspace was RECYCLED and rebuilt from scratch

`/home/z/work` was gone at session start. Recovery, fully reproducible:
1. Temurin 21 GA JDK re-downloaded (Adoptium API, same version 21.0.13.1).
2. Repo cloned fresh from `origin/integration` at `0498a4cf8`.
3. Baseline build reproduced **exactly** (1496/4860/2549, s99995 attribution intact) —
   all libs/stubs/jars are in-repo, so a recycle costs ~10 min, zero lost work.

## Cured to zero this session

| File | Was | Cure highlights |
|---|---|---|
| jX | 12 | raw-List lambda params cast to aCU (brR/getName/isLocked/brQ/brv/isActive), EN method-ref → typed cx<String> lambda |
| bcy + bcy$3$1 | 20 | synthetic-accessor bridges static a(bcy,ave)/b(bcy)/a(bcy) on ave f field; staged mc.hv restored to full jar shape (a()-e() accessors, em/fj/ep impls, nested enum a) |
| CapeUtils | 11 | bet +4 cape members (getNameClear/set/getLocationOfCape/setElytraOfCape), bma imageFound→Boolean + getImageBuffer + 4-arg CIB ctor, CapeImageBuffer stub retyped (bet,jy) |
| YG | 10 | YC package-private statics via reflection bridge `__ref` (split-package invisibility) |
| awz$1 | 10 | access$000–500 bridges on awz (ip/port/ave/Logger), val$ip dup fix, axu.L() → avo fontRenderer |
| bc/bd/bb | 28 | **same-package namesake capture**: staged net.badlion.a.{bb,bc,bd} referenced Badlion wn/adm/cj/akw/akz/adc/im/em/eu/ix/aln namesakes; single-type imports bound all three (bb's missing imports were the override-failure root) |
| VboRegion | 10 | LinkedList.Node qualification (5 casts), contains(getItem()), bfl.glMultiDrawArrays(int,IntBuffer,IntBuffer), bfy private a() publicized, bfh.setupArrayPointers |
| bt | 9 | bh interface + bt imports (alz/cq/aiw/cqNames) cascaded to all bh-impls; **aiw.a.d/c/e → aiwNames.D/C/E** (field-a-shadows-nested-type-a expression trap) |
| kT/kV/kU | 24 | kR/kU private Dm/Dl publicized (lost synthetic accessors), kT/kV f(Boolean) → update(Boolean) cx contract |
| aaW family (8 files) | 50+ | 6 cx<crosshair.b> wrappers (aaX–aaZ, aba–abd) rebuilt from broken one-line mashes: ctor aaW.b → aaW, update contract, getter a–g mapping; aaW.a(aaW,b) → FQN crosshair.b (**nested class shadows import** trap) |
| asA | 8 | Vector3d var2 chain repaired (((List)var2).add garbage → Vector3d.add), bbe() Vector3dc cast, raw-Optional method-ref → typed lambda |
| azi | 8 | OdinNative stub: LeaveRoom(long)/SetAudioDevice(boolean,long) overloads, AudioDevice.getDeviceId(), GetAudioDevices → AudioDeviceList |
| aRy | 8 | TextureUtils.scaleToGrid/scaleToMin int overloads, aRx Logger a() getter, Iterable<int> → List<Integer>, Y.processTexture jy unify |
| aq | 8→2 | ImmutableList.<Preset> witness, double[] cast (ap.bBm ortho), Cs casts, UI/Vg dual-scope variable split |

Also: Fw/aKY/aQ/ce/rY/I/v now at 7 errors each (next tier).

## Patterns proven this session (additions to the playbook)

1. **Same-package namesake capture (generalized)**: net.badlion.a contains Badlion
   twins of ~40 mc short-names (wn adm cj akw akz adc im em eu ix aln bcy hv jy a …).
   A staged file referencing the mc twin needs `import mc.X;` — **and so does the
   staged sup/interface it implements** (bb's own missing imports broke all subclasses'
   @Override). Cure-order: fix the contract file first, then the impls.
2. **Nested class shadows import**: inside aaW, bare `b` resolved to the nested
   `aaW.b` even with `import ...crosshair.b` present. Inner-class names always beat
   imports. Cure: FQN in signatures of that file.
3. **Field-shadows-nested-type in expressions**: `aiw.a.d` parses `aiw.a` as the
   *field* (amm property object), then fails on `.d`. No import can fix an expression;
   route through a Names-helper (`aiwNames.D = Enum.valueOf(aiw.a.class, "d")`) —
   the established cqNames pattern (s06170).
4. **Split-package static invisibility**: YC's package-private statics aren't visible
   to staged sources (different package fragments). When the static is a pure
   accessor, a small reflection bridge (`__ref`) restores compilability without
   forking a 136-member class.
5. **Lost synthetic accessors**: decompiled inner-class files call `Outer.access$NNN(...)`
   that the decompiler of the outer file didn't emit. Rebuild them as package-private
   statics on the outer class (awz access$000–500), or publicize the field (kR/kU).
6. **Decompiler one-line class mashes**: aaX–abd had `{ class decl ... }` squeezed
   onto one line with two update() bodies and a wrong ctor param (aaW.b). Recognize by
   the shape, rebuild from the sibling template.
7. **Dual-scope same-name locals**: aq's `uI` is Vg-typed in one branch, UI-typed in
   another (decompiler merged two locals). Split into uI/uI2 per scope.

## What's left (S20 worklist)

- `a.java`/`f.java` (10 each, but multi-slot: 4 distinct classes each — census per slot)
- `aq` residue (2: Ze ctor / a(Cs,Object...) overloads)
- `Fw`, `aKY`, `aQ`, `ce`, `rY`, `I`, `v` (7 each)
- Remaining ~2,362 errors: the long tail is now mostly single-digit families; the
  same five patterns (imports / accessors / namesakes / contracts / casts) cover them.

## Git

- Branch `integration`, HEAD `12d5fec7`, commits this session:
  `7d727850` (A-1/2 jX), `a97e4583` (A-3/4 bcy), `a6a91310` (B-1/2 YG+CapeUtils),
  `6ba44ba7` (B-3..6 awz$1), `abcc65d2` (C-1/2 bc/bd/bb), `b321f1a5` (C-3..5 VboRegion),
  `0066413e` (D-1..3 bt), `63564acc` (D-4..6 kT/kV/kU), `e6b5687f` (E-1..5 aaW),
  `d654875a` (E-6..8 azi), `bea36b03` (E-9/10 asA), `fea12d67` (E-11/12 aRy),
  `12d5fec7` (E-13..15 aq).
- All pushed to `origin/integration`.
