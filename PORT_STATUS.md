# Port status: Devil May Cry 3D

The one file that says where this port stands. Update it at the end of every session: the phase,
the last `j2pk verify` result, what is open. An agent starting work reads this first.

- Created: 2026-11-21 by `j2pk new` from `Devil May Cry 3D SE K800i-4.jar` (SHA-256 `e7e60cf2fda43421b17511afa1e64ae08979086e4c04a33281a5af320bf83fab`).
- MIDlet `DevilMayCry_J`, canvas `l`, screen 240x320.

## Phase

1. [x] Reference: from the Sony Ericsson K800i build (240x320, CAPCOM/BiNPDA 1.0.1). Sporeflower,
       0 errors against the kit's Mascot Capsule v3 compile stubs; narrowing 9 accepted (finally
       rethrows, tail copies, one unreachable repeated test in l.d, traced).
2. [ ] Names.
3. [x] Oracle: 6 seeds x 3000 ticks identical (`tools/scenarios.py`: eight FIRE presses to mission 1,
       then `keypad_mash` over the game's default action keys; seed 1 clears the mission). The
       oracle's Mascot Capsule (kit/oracle/adapter/com/mascotcapsule) computes the fixed-point
       AffineTrans/Vector3D/Util3D math and the .mtra frame counts exactly as kit/runtime/micro3d.cpp.
       The screen is the canvas's instance int l.g (5 = mission); oracle.state takes only static ints.
4. [x] Glue: frames are Display.callSerially calls (the kit runs them on the game thread), 66 ms each;
       `inGameplay()` = screen 5. Downloads (Connector) fail with "network unavailable" on both sides.
5. [~] Desktop: controls named after the game's actions; the 240 layout centred at any width.
       Not done: smooth-motion labels (3D frames are recorded as pixels), PC options menu.
6. [ ] Release.

## 3D

kit/runtime/micro3d_render.cpp parses .mbac (version 5, formats 2/2/3/1), .mtra (version 5,
segment types 0-6) and 8-bit BMP textures, and draws with a software rasterizer (depth buffer per
flush, perspective-correct texturing, colour key, half/add/sub blending, per-vertex lighting).
Checked by eye against the game's scenes; points, lines and point sprites in renderPrimitives,
sphere maps and toon shading are not drawn yet.

## Notes

- Replaces the first JAR used (devilmaycr_yrqkmsm9.jar, a repack "by Reedim" with smaller interface
  art): same models, scenes and code layout, one class more here.
- The game uses .mbac models, .mtra animations, renderFigure/renderPrimitives and fixed-point
  AffineTrans/Vector3D/Util3D math that feeds game state.

## TODO left by `j2pk new`

- `port.json` oracle.state: the canvas's static int state field (find it with `j2pk outline`).
- `port.json` emit: drop classes that are not game code (libraries, the IGP/ads loader if unused).
- `game_host.h`: kNativeFps (the game's frame time), kPlatform, requiredDataFiles (only what the
  engine opens).
- `game_input.h`: the game's controls.
- `engine_glue.cpp`: font sizes, which Runnables exist (config.run), inGameplay().
- `tools/scenarios.py`: a boot sequence that reaches gameplay.
- `launcher/assets/`: real banner and icon (the generated ones are placeholders).
- Linux / macOS / PS Vita (optional, kit/docs/references/linux-macos-vita.md): `j2pk desktop`,
  `j2pk vita`; port.json `vita_title_id` and `<id>/port/vita/sce_sys` LiveArea images before sharing a VPK.
- Android (optional, kit/docs/references/android.md): `j2pk android`; the touch buttons
  (`game_input.h` GAME_TOUCH_BUTTONS); `android/app/build.gradle` applicationId and release key.

## Last verify

<!-- j2pk:verify -->
2026-11-22 (kit 7089f1b, after the M3G work): ALL GATES PASS. reference 0 errors; narrowing 9 accepted, 0 new; debug and release ctest 4/4;
oracle 6 scenarios, 18,000 ticks identical; replay seeds 1 and 3 at base and 570 wide, 0 mismatches
(seed 3 replays only 421 world ticks); dist built. No hash baseline saved yet.
<!-- /j2pk:verify -->
