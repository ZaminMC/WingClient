# Session 54 — confirmation runs on the final artifact, first frame captures through the live GL pipeline, and the offline bridge poll pacing: the log-volume boundary fixed (1.78 GB → 6 MB per run)

The S53 session closed with the final artifact verified but its confirmation
run, documentation and push still pending. This session runs the
confirmations, captures the first rendered frames of the reconstruction, and
fixes the last runtime-quality defect the confirmations exposed: the offline
compatibility bridge returned its contract payload instantly, turning the
client's tracker threads into hot loops that flooded the run log at
~15 MB/s (1.78 GB per 115 s run).

## Final-artifact confirmation runs

Two canonical-runner confirmations of the repackaged S53 artifact
(`wing-client-java-4.5.12.jar`, 7,591 entries):

- the S53 confirmation (log before the pacing fix): **115 s stable, zero
  crashes**, every S50–S52 marker identical plus the font/gui/menu markers;
- the S54 paced confirmation (`verification/runtime-launch-linux-jdk11-s54.log`):
  **115 s stable, zero crashes**, same marker set at ~1/300th of the log
  volume.

An attempted manual re-derivation of the runner (classpath without the
vanilla client jar and without `-Dwing.offline=true`) reproduces the
original's own gate outcome exactly — the compatibility native's `Unlock`
returns the decoded failure and the client shuts down with the original
`Unlock failed shutting down.` message — recorded here as an incidental
confirmation that the S52 `Unlock` contract behaves as decoded, and as the
reason the canonical runner is the single reproduction path.

## First frame captures (live GL pipeline)

`ffmpeg -f x11grab` snapshots against the runner's Xvfb display during the
confirmation runs (`download/s54-frames/` in the sandbox workspace,
`verification/frames-s54/` in the repo):

- t≈20 s — the wrapper-init phase panel (a bright rectangular UI surface on
  the pre-menu black screen);
- t≈55 s and t≈45 s (paced run) — the vanilla loading screen rendering the
  **missing-texture checkerboard** (black/magenta): the loading background
  texture is launcher-provisioned content that is not on the offline
  resource path, and vanilla's own missing-texture fallback renders exactly
  per contract — through the live llvmpipe GL context, with the centered
  progress element drawn.

This is the first direct visual evidence that the reconstruction's GL
pipeline (texture binding, quad rendering, GUI element drawing) works
end-to-end, not only that the context enumerates.

## The log-volume boundary: offline bridge poll pacing (compatibility native)

Both tracker threads rely on the native call blocking — the original bridge
long-polls the launcher session:

- `net.badlion.a.aBE` (`PlayerUpdateThread`): an **unbounded** `run()` loop
  with no sleep of its own; its only throttle is
  `Wrapper.getPendingPlayerUpdate()` blocking.
- `net.badlion.a.aBI` (`StreamsServiceThread`): polls
  `Wrapper.getStreamsMessage()` with a 1 ms yield between polls — a yield,
  not a backoff; the original call blocks on the stream push.

The offline compat surface returned `{"error":"failed"}` instantly, so both
threads spun at full speed: ~11,281 `getPendingPlayerUpdate` calls per 3 MB
of log, the streams error path at ~1,000/s once the machine was no longer
CPU-starved, 1.78 GB per 115 s run.

Fix (compatibility-native side, offline profile only — the unlocked-path
contract is untouched): `gen_badlion_electron_compat.py` gains
`PACE_NOT_UNLOCKED_MS` and the generated `badlion_electron_compat.c` waits
on the not-unlocked path before serving the unchanged contract payload:

- `getPendingPlayerUpdate` — 1000 ms (the pending-update poll cadence);
- `getStreamsMessage` — 500 ms (a comparable no-data wait for the stream
  push).

The wait is native-side (`usleep`), matching the original's native-side
blocking wait shape. Rebuilt natives keep the full export surface (68 + 81
JNI exports). Effect measured on the S54 confirmation run: **6.0 MB per
115 s run** (vs 1.78 GB — ~294x), with the poll cadences at the expected
~1/s and ~2/s and zero behavioral change in the client-visible payloads.

The remaining log volume is the faithful caught-exception reporting: the Kp
clone fallback during GUI construction (COMPARISON.md boundary 4 — the
original bytecode carries the identical
`catch(CloneNotSupportedException) → Logger.catching → new Jj(new aCN(),
new aCN())` structure in `gM.nW`; re-verified this session against the
original exception table, which catches `java/lang/CloneNotSupportedException`
exactly). A side note pinned here: the original class files carry no
`Exceptions` attributes on that call chain while the recompiled classes must
declare `throws CloneNotSupportedException` for javac to compile the
surviving catch blocks — descriptors at the call sites are invokevirtual,
so linkage is unaffected.

## Verification

- S54 confirmation run (`verification/runtime-launch-linux-jdk11-s54.log`):
  115 s, zero crashes; the paced poll cadence visible in the log
  (`Waiting for player pending update...` at 1/s; stream-fetch errors at
  2/s); menus construct; frame snapshots captured mid-run.
- Natives rebuilt via `native-linux/build_native_linux.sh`: 68 + 81 exports,
  same totals as the S52 milestone.
- No client-jar changes: the S53 artifact (compile census 6,381/6,381,
  package census 7,591 entries / link audit 0 unresolved) is unchanged; the
  pacing lives in the compatibility native.

## Files

- `reconstructed/java-client/native-linux/gen_badlion_electron_compat.py` —
  `PACE_NOT_UNLOCKED_MS` + `bl_wait_ms` emission.
- `reconstructed/java-client/native-linux/badlion_electron_compat.c` —
  regenerated (68 natives; waits on the two offline poll paths).
- `verification/runtime-launch-linux-jdk11-s54.log` — the paced confirmation
  run (trimmed to the marker-rich head + the steady-state tail; the full
  paced log is 6.0 MB).
- `verification/frames-s54/` — the captured frames (wrapper panel,
  missing-texture loading screen).
- `verification/COMPARISON.md` — new S54 rows (frame capture, poll pacing);
  log-volume note.

## Next

The client runs full-length sessions with sane log volumes. The remaining
known gaps are backend-dependent content (update feed, gRPC endpoints —
blocked offline as before), the un-provisioned loading-screen textures
(launcher-provisioned content; vanilla's missing-texture fallback renders),
and the launcher-domain runtime comparison (Electron side). The next
java-client milestone is the GUI depth: the menus construct and open
(`Opening menu: class net.badlion.a.qk`), and the next session can pursue
menu-content verification (element states, settings surfaces) against the
recovered behavior contracts.
