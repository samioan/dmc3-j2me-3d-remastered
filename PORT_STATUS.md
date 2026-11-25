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
       The mission HUD goes to the screen's edges (PortConfig.hudLeft / hudRight, 0 at 240): left
       column Dante's health bar, the weapons and the counters beside them (l.f, l.i, l.h, l.j);
       right column the red orbs, the style portrait and the style rank meter (l.g, l.i, l.k). The
       HUD sprites are queued in l_AAi and shifted after queueing (l.portShiftHud); the boss bar
       stays centred. The softkey labels (l.b(Graphics) on every screen, the language screen's
       pair in l.p) sit in the screen's bottom corners.
       HD 3D (kit runtime/hd3d.h, host/win32_d3d11.cpp): the Windows host presents with Direct3D 11
       and draws the Mascot flushes at the window's resolution with 4x MSAA by default, composed in
       paint order with the 2D around them (DISPLAY: 3D RESOLUTION, ANTI-ALIASING); GDI if Direct3D
       is unavailable. Checked with `--shot` against the screen image (mission, info panel, hit flash).
       Frames are 66 ms (port.json oracle.frame_ms 66: l.r measures from before its previous sleep,
       so with no drawing time it ran two frames per 66 ms).
       Not done: smooth-motion labels (3D frames are recorded as pixels).
6. [x] Release: v1.0.0 (2026-11-23). Repository samioan/dmc3-j2me-3d-remastered (the launcher's
       update source, dmc3d/port/CMakeLists.txt); launcher banner, icon and .github/social-preview.jpg
       from the owner's key art (tools/make_art.py). The kit submodule (samioan/j2me-port-kit) is
       private, so GitHub Actions cannot check it out: CI and the release workflow fail until it is
       public or the workflows get a token; the v1.0.0 package is built locally (build_dist.bat).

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
- Linux / macOS / PS Vita (optional, kit/docs/references/linux-macos-vita.md): `j2pk desktop`,
  `j2pk vita`; port.json `vita_title_id` and `<id>/port/vita/sce_sys` LiveArea images before sharing a VPK.
- Android (optional, kit/docs/references/android.md): `j2pk android`; the touch buttons
  (`game_input.h` GAME_TOUCH_BUTTONS); `android/app/build.gradle` applicationId and release key.

## Last verify

<!-- j2pk:verify -->
| Gate | Result | When | Last line |
|---|---|---|---|
| reference | ok | 2026-11-23 10:12 | compile check: OK (0 errors) |
| narrowing | ok | 2026-11-23 10:12 | dmc3d: 9 finding(s), 9 accepted, 0 new |
| translate | ok | 2026-11-23 10:12 | wrote 0 of 18 files -> dmc3d\port\gen |
| hash | ok | 2026-11-23 10:12 | no baseline yet (j2pk verify --stages hash --save-baseline) |
| debug | ok | 2026-11-23 10:12 | 100% tests passed out of 5 / Total Test time (real) =   2.56 sec |
| release | ok | 2026-11-23 10:12 | 100% tests passed out of 5 / Total Test time (real) =   0.15 sec |
| oracle | ok | 2026-11-23 10:12 | engine equivalence: 18000 ticks, 6 scenario(s), all state fingerprints identical |
| replay | ok | 2026-11-23 10:13 | replay: 410 world ticks reproduced exactly at alpha 1, 0 mismatches, 1230 in-between frames |
| dist | ok | 2026-11-23 10:13 | Built 0.0.0-local into C:\Users\Admin\Desktop\Projects\devil-may-cry-3d-remastered\dmc3d\port\dist\  |
<!-- /j2pk:verify -->
