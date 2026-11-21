Devil May Cry 3D - desktop port (unofficial)
================================================================

This package contains no game data. You need your own copy of the J2ME game
"Devil May Cry 3D" (a .jar file).

Which JAR
---------
This port plays Devil May Cry 1.0.1, 240x320 (Devil May Cry 3D SE K800i-4.jar).
    SHA-256 e7e60cf2fda43421b17511afa1e64ae08979086e4c04a33281a5af320bf83fab

Other builds with the same resource layout are offered with a warning and are
untested.

Starting
--------
1. Run DevilMayCry3D.exe (the launcher).
2. Choose your .jar when it asks -- or put the .jar next to DevilMayCry3D.exe before
   starting it. The launcher checks it and keeps a copy in game\, so the
   original can be moved or deleted.
3. Pick a window size or fullscreen, and press Play.

The launcher also updates this folder when a new release is published: an
Update button appears beside the version number. Your JAR (game\), the
launcher's choices (launcher.cfg), settings and saves are never touched.

bin\dmc3d.exe is the game itself and can be started directly too (--jar FILE,
or a .jar next to it). Press F1 in the game for the controls.

Files
-----
Settings and saves live in %LOCALAPPDATA%\DevilMayCry3D. A settings.ini placed next to
bin\dmc3d.exe takes precedence. Run the game with --help for command line options.

bin\dmc3d_check.exe is the project's verification tool; it is not needed to
play.
