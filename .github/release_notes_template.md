<!--
The body of every GitHub release, with {{TAG}} substituted by .github/workflows/release.yml.
-->
## Devil May Cry 3D Remastered {{TAG}}

A Windows port of CAPCOM's *Devil May Cry 3D* (2008, J2ME, Sony Ericsson K800i, 240x320), the
original game's own code translated to native C++, with widescreen, high-resolution 3D, smooth
frame rates, keyboard and gamepad. The menus, mission select, missions, saving and the Mascot
Capsule 3D all run natively.

### Getting it running

1. Download `DevilMayCry3DRemastered-{{TAG}}-win64.zip` below and unzip it anywhere.
2. Run **DevilMayCry3D.exe**.
3. Point it at your own copy of the K800i (240x320, Devil May Cry 1.0.1)
   `Devil May Cry 3D SE K800i-4.jar`, or put the `.jar` next to `DevilMayCry3D.exe` before
   starting it.
4. Press **Play**.

Installed copies update themselves: the launcher offers each new release.

### This download does not include the game

It cannot: the game belongs to its rights holders. You supply your own copy.

### PC options

**OPTIONS > PC OPTIONS**, on the title screen and in the pause menu, has **Width** (240 original,
Auto, 4:3, 16:10, 16:9, 21:9: widescreen shows more of the room, nothing is stretched), **3D
resolution** (the 3D drawn by Direct3D 11 at your window's resolution, or 2-4x the phone's) and
**Anti-aliasing** (up to 8x), **Frame rate**, fullscreen and scaling, audio, and rebindable
keyboard and gamepad controls (the gamepad laid out like Devil May Cry 3 on the PlayStation 2).
The music keeps playing under the sound effects, as on the K800i. F1 in the game lists the
controls.

### Notes

- Windows 64-bit. No installer and no Visual C++ redistributable: unzip and run.
- Your JAR is copied into `game\` beside the launcher. Settings and saves live in
  `%LOCALAPPDATA%\DevilMayCry3D`.
- No complete human playthrough has been recorded; please report anything that goes wrong at
  https://github.com/samioan/dmc3-j2me-3d-remastered/issues.

*Devil May Cry* is a trademark of CAPCOM. This project is not affiliated with or endorsed by
CAPCOM, BiNPDA or the game's other rights holders.
