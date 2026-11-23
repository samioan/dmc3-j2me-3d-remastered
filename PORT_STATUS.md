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
       Audio "mixed" (port.json oracle.audio): `c` keeps MIDI music and WAV effects in separate
       Players and never restarts the music after an effect, as the K800i mixed them; WAV has its own
       channel on both sides, so an effect no longer stops the music (Windows and SDL hosts; Android
       still has one player).
       Gamepad defaults follow DMC3 on the PS2 (game_input.h): Y sword, X gun, A jump (confirm in
       menus and the mission's prompts: inputContext 0 for l.b_b 3, 4, 8, 11, 12), B style, RB dodge.
5. [~] Desktop: controls named after the game's actions; PC OPTIONS on the OPTIONS screen (title and
       pause; tools/port_java/PortMenu.java, sub-page ao 60); widescreen: the 240 layout centred, the
       mission's 3D band (clip y 40..220) and sky backdrop widened to the whole width, at the phone's
       projection scale (kit micro3d: field of view from the canvas width, not the widened screen).
       The menu title band, the row bar, the white fade and the mission's overlay flashes (Mascot
       quads, flushed with the clip widened) span the whole screen; the mission info panel's dark
       backdrop and Dante's red hit flash (l.a(Graphics3D, int), a view-space quad sized for 240)
       have their quad widened with the screen (PortConfig.wideQuad).
       HD 3D (kit runtime/hd3d.h, host/win32_d3d11.cpp): the Windows host presents with Direct3D 11
       and draws the Mascot flushes at the window's resolution with 4x MSAA by default, composed in
       paint order with the 2D around them (DISPLAY: 3D RESOLUTION, ANTI-ALIASING); GDI if Direct3D
       is unavailable. Checked with `--shot` against the screen image (mission, info panel, hit flash).
       Frames are 66 ms (port.json oracle.frame_ms 66: l.r measures from before its previous sleep,
       so with no drawing time it ran two frames per 66 ms).
       Not done: smooth-motion labels (3D frames are recorded as pixels).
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
2026-11-23 (kit 940a468; frame_ms 66, audio mixed, PC options, widescreen,
HD 3D): ALL GATES PASS. reference 0 errors; narrowing 9 accepted, 0 new; debug and release ctest 5/5;
oracle 6 scenarios, 18,000 ticks identical; replay seeds 1 and 3 at base and 570 wide (2157 and 410
world ticks), 0 mismatches; dist built.
<!-- /j2pk:verify -->
