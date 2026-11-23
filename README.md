# Devil May Cry 3D Remastered

![Devil May Cry 3D Remastered](.github/social-preview.jpg)

A native Windows port of *Devil May Cry 3D*, CAPCOM's 2008 3D action game for J2ME (mobile Java)
phones. It is the original game's own code, decompiled and translated to C++, not emulated, and
adds widescreen, high-resolution 3D, high frame rates and modern controls.

**Status: 1.0.0.** The menus, mission select, missions, saving and the game's Mascot Capsule 3D
all run natively. At the original 240-pixel width the engine matches the original game's code
field for field: 6 fuzzed input scripts of 3,000 ticks each (18,000 ticks), one of which clears a
mission, are identical tick by tick. A complete human playthrough has not been recorded, so please
[open an issue](https://github.com/samioan/dmc3-j2me-3d-remastered/issues) if anything goes wrong;
the launcher picks up fixes automatically.

| Original | Launcher | You supply |
|---|---|---|
| Sony Ericsson K800i build, 240x320, Devil May Cry 1.0.1 | `DevilMayCry3D.exe` | `Devil May Cry 3D SE K800i-4.jar` (that build) |

## Download and play

**The game is not included.** It belongs to its rights holders, so you need your own copy of the
K800i `.jar` (SHA-256 `e7e60cf2...`). Other builds with the same layout are offered with a warning
and are untested.

1. Download the zip from the
   [Releases page](https://github.com/samioan/dmc3-j2me-3d-remastered/releases) and unzip it
   anywhere.
2. Run **DevilMayCry3D.exe** and choose your `.jar`, or put the `.jar` next to the launcher first
   and it is picked up by itself. The launcher checks it and keeps a copy in `game\`.
3. Pick a window size or fullscreen and press **Play**.

There is no installer, and no Visual C++ redistributable is needed. The launcher checks GitHub for
newer builds on start-up, offers an **Update** button when there is one, and keeps your JAR,
settings and saves.

### What the port adds

| | |
|---|---|
| Widescreen | Original 240, Auto, 4:3, 16:10, 16:9, 21:9: the 3D view shows more of the room, the HUD stays centred, nothing is stretched |
| 3D resolution | The 3D is drawn by Direct3D 11 at your window's resolution (or 2-4x the phone's), with up to 8x anti-aliasing, the HUD and text composed over it as on the phone |
| Frame rate | Original, your display's rate, fixed caps or unlimited |
| Game speed | Stays at the original 66 ms per frame |
| Sound | The MIDI music keeps playing under the sound effects, as on the K800i |
| Fullscreen | F11 or Alt+Enter toggles it |
| Controls | Keyboard and XInput gamepad, rebindable, laid out like Devil May Cry 3 on the PlayStation 2 |

The options are under **OPTIONS > PC OPTIONS**, on the title screen and in the pause menu: width,
frame rate, 3D resolution, anti-aliasing, fullscreen, scaling, audio, keyboard, gamepad and
controls. F1 in the game shows the controls; the zip's `README.txt` lists them and every shortcut.

### Controls

| Action | Keyboard | Gamepad | DMC3 (PS2) |
|---|---|---|---|
| Move | Arrows / WASD | Left stick / D-pad | Left stick |
| Sword | Space / J / Ctrl | Y | Triangle |
| Gun | K | X | Square |
| Jump (confirm in menus) | L / Shift | A | Cross |
| Style action | U | B | Circle |
| Dodge | I | RB | R1 (lock-on) |
| Confirm | Enter | A | Cross |
| Options / pause | Esc | Start | Start |
| Mission info / retry | Tab | Back | Select |

### Troubleshooting

The music is the phone's MIDI played through the Windows synthesizer, so it sounds different from
the handset; that is expected. If Direct3D 11 is not available the game draws with GDI instead,
with the 3D at the phone's resolution (and says so on screen if the GPU stops responding mid-game).

Settings and the save live in `%LOCALAPPDATA%\DevilMayCry3D\`; the game files stay in `game\` next
to the launcher. To uninstall, delete the game's folder, and that one too if you want to remove
your save.

## How it was made

The JAR is plain JVM bytecode with obfuscated names, so a decompiler (Sporeflower) recovers
close-to-original Java. Decompiler artifacts are fixed against the original bytecode
(`tools/fixes.py`), names go in `dmc3d/docs/names.map`, and the result compile-checks.

The port is translated mechanically by the shared
[j2me-port-kit](https://github.com/samioan/j2me-port-kit) (the `kit/` submodule): its J2Cpp turns
that Java into C++ on a Java/MIDP runtime with a Mascot Capsule v3 implementation (the fixed-point
math the game reads back, and a renderer for its .mbac models, .mtra animations and textures).
Desktop changes (widescreen, the PC options entry) are exact-text patches applied during
translation (`tools/port_patches.py`, `tools/port_java`), so the reference Java stays a plain
decompile. Every patch returns the original value at the original width, and `j2pk oracle` runs
the original class files on a JVM beside the built engine and fails on the first tick whose state
differs.

<!-- j2pk:evidence -->
The Release engine at the original 240 width matches the original class files field for field over 18,000 fuzzed ticks in 6 scenario(s); state under random input, not pixels. Replaying the recorded frames reproduces 2,567 world ticks exactly at 240 and 570. (`j2pk verify`, 2026-11-23 10:12.)
<!-- /j2pk:evidence -->

## Repository layout

| Path | Contents |
|---|---|
| `dmc3d/decompiled/` | Raw decompiler output (generated) |
| `dmc3d/src/` | Renamed reference Java with bytecode-verified fixes (generated) |
| `dmc3d/docs/` | `names.map`, accepted narrowing findings |
| `dmc3d/port/gen/` | The reference Java translated to C++ (generated, tracked) |
| `dmc3d/port/engine/` | The glue between the game and the kit's host, the controls |
| `dmc3d/port/launcher/` | The launcher's identity and artwork (`DevilMayCry3D.exe`) |
| `tools/` | Decompiler fixes, desktop patches, the oracle's input scripts, `make_art.py` |
| `kit/` | j2me-port-kit: pipeline, runtime, hosts, launcher, oracle |
| `roms/`, `dmc3d/extracted/` | Your JAR and its contents (gitignored, never commit) |

## Building from source

You need Windows, Visual Studio or the VS Build Tools with the C++ workload, CMake, Ninja,
Python 3.10+ and a JDK 17+.

```powershell
git clone --recurse-submodules https://github.com/samioan/dmc3-j2me-3d-remastered
.\setup.ps1 -Jar "<Devil May Cry 3D SE K800i-4.jar>"   # once: tools, reference Java, C++, build, check
python kit/j2pk.py translate         # regenerate dmc3d/port/gen after Java or patch changes
.\dmc3d\port\build.bat Release        # build and run the data-free tests
python kit/j2pk.py verify            # every gate: reference, narrowing, build, oracle, replays, package
.\dmc3d\port\build_dist.bat 1.0.0     # the release package in dmc3d\port\dist
```

Without a JAR, `dmc3d\port\build.bat` still builds everything from the tracked sources. See
[AGENTS.md](AGENTS.md) for the workflow and [PORT_STATUS.md](PORT_STATUS.md) for where the port
stands. CI builds without any game data.

## Releases and self-update

Pushing a tag such as `v1.2.3` runs the release workflow
([.github/workflows/release.yml](.github/workflows/release.yml)), which builds, tests, checks and
publishes `DevilMayCry3DRemastered-v1.2.3-win64.zip`. The tag sets the version; any `0.x` or
suffixed version is marked as a pre-release. Local builds carry a `-dev` version and never offer
updates.

The launcher finds updates by listing this repository's releases (an unauthenticated GitHub API
call, so the repository must be public) and taking the newest `v` tag with a `.zip` attached.
Keeping updates working for people who already have the game means:

- **Do not rename or move the repository.** The owner and name (`samioan/dmc3-j2me-3d-remastered`)
  are compiled into every released launcher (`dmc3d/port/CMakeLists.txt`).
- Keep the `v` tag prefix, the zip name, and the package layout (`DevilMayCry3D.exe` at the top,
  `bin\dmc3d.exe`).

## Legal

This project is not affiliated with, endorsed by, or supported by CAPCOM, BiNPDA, or the game's
original developers and publishers. *Devil May Cry* is a trademark of CAPCOM. See
[NOTICE.md](NOTICE.md) for attribution.
