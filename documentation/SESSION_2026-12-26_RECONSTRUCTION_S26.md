# Java source reconstruction — session 26 report (2026-12-26)

## Headline

613 → **573 failing files**, 1,017 → **954 errors** (−40 files, −63 errors). Third
sandbox recycle in the project's history; recovery was zero-loss this time (the
runbook from S24 worked verbatim: public clone + Adoptium JDK 21 + `build_full.py`
reproduced the pushed baseline exactly before any edits).

## Recovery (3 steps, ~5 min)

1. `git clone` (full, not depth-1 — `analysis/`, jars, stubs all come with it), checkout `integration` (`600339f7b`).
2. Adoptium 21 GA JDK → extracts to the exact path hardcoded in `tools/fixers/build_full.py`.
3. Baseline build: 613 / 1,017 / 5,747 clean — byte-exact match with S25's push.

## The session's discovery: decompiler override-rename disease

Four independent "does not override abstract method" families turned out to share
one root cause: **Vineflower renamed a covariant override to some other name, and
the ACC_SYNTHETIC Object-erasure bridge in the jar proves the true name.** Pattern:

```
javap -v: real method  protected Vector2f bAJ()    (flags: ACC_PROTECTED)
          bridge       protected Object bAI()      (flags: ACC_SYNTHETIC)
=> original source name was bAI (the abstract it overrides); decompiler renamed it.
```

Families killed with this single pattern:

| Family | Abstract | Files | Fix |
|---|---|---|---|
| Iu interface (sliders) | `b(FFZ)/E(FF)/aO/aP/b(Iq$a)` | 7 | add 5 realizations to `Iq` delegating to a/D/aM/aN (jar's own bridge bodies) |
| Pk uniform setters | `d(int,T)` | 13 | rename subclass `b/e/a(int,X)` → `d` |
| H<V> copiers | `bAI()` | 8 | rename `bAJ..bAR` → `bAI` |
| gson TypeAdapter | `read/write` | 5 | rename `a(JsonReader)` → `read`, `a(JsonWriter,X)` → `write` |

## Other cures

- **ayo s05946** (last session's puzzle): field `f` (book texture) shadowed the
  `mc.f` class; `mc.f` prefix got captured by a namesake's supertype chain. Fix:
  rename the field to `fBookTexture` with a provenance comment (jar field name
  recorded), keep the two `mc.f.a(char)` call sites as-is.
- **Wf deref family**: `gM.java:36` declares `protected int Wf` — an inherited
  *field* shadows the `Wf` *interface* in every subclass (`int cannot be
  dereferenced` at `Wf.a.POSITION`). FQN-qualified 10 sites across Cs/AZ/Bc/He.
- **renderTileEntityFast (5 files)**: the `IEntityRenderer` **stub** (ours) had
  the wrong contract. Jar evidence: `bhd` implements it with an empty body and a
  raw `akw`-erased signature; `MethodParameters` preserves `te,x,y,z,
  partialTicks,destroyStage,buffer`. Fix: stub buffer param `Object` → `mc.bfd`,
  method made `default {}` (mirrors bhd's empty impl), `<T>` kept **unbounded**
  (bounding it caused a name clash with the precompiled bhd).
- **aq s05377**: raw `Ze` ctor call — explicit type witness `new Ze<Cs.a>(...)`
  + `Integer` lambda cast.
- **Namesake single-import pins**: aGM/aGO/aGQ/aI (`az`, `Xv.a`, `gD.a`, `bgm.c`),
  aC accessor return types (`net.badlion.a.f`, inherited field type).

## Playbook additions

1. **Bridge-name recovery**: for any "does not override", `javap -v` the jar
   subclass; the ACC_SYNTHETIC bridge's *name* is the abstract it overrides —
   rename the staged method to the bridge name. One pattern, 33 files this session.
2. **Stub contracts must mirror jar erasure**: a stub interface that generics-bound
   T can name-clash against precompiled jar implementors; match the jar's raw
   signatures (and use `default` bodies where the jar's abstract-parent supplies
   the impl).
3. **Inherited-field-shadows-class**: an inherited field with the same name as a
   class/interface breaks all simple-name references in subclasses (Wf, and last
   session's mc.f). FQN or field-rename with provenance comment.

## Numbers

- Session: 613 → 573 failing (−40), 1,017 → 954 errors (−63). Clean: 5,787 (90.9%).
- Cumulative S23→S26: 1,408 → 573.
- Remaining error census: 320 cannot-find-symbol, 192 incompatible-types, then a
  flat long tail; largest override families are gone.
- All commits pushed through `9cb517315` on `integration`.

## Remaining work (S27)

- ~120 private-access sites (S23 publicize-host recipe is ready for these).
- ~18 float-deref, ~14 ctor-arity, Iterator/FileVisitor/Xg/ahL small families.
- ayo-style and Wf-style leftovers may reappear; both recipes are now in the playbook.
- Estimated ~8–11 more sessions at the current pace.
