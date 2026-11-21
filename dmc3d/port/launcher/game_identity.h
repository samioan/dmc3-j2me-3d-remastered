// What the launcher says and looks for: the one place that names the game.
#pragma once

#define GAME_GAME_TITLE L"Devil May Cry 3D"
#define GAME_GAME_TITLE_A "Devil May Cry 3D"
#define GAME_LAUNCHER_TITLE L"Devil May Cry 3D Remastered"
#define GAME_LAUNCHER_TITLE_A "Devil May Cry 3D Remastered"
// The supported build, as players know it (the picker and first-run hints).
#define GAME_BUILD_HINT L"Devil May Cry 1.0.1, 240x320 (Devil May Cry 3D SE K800i-4.jar)"
// Package layout (updater.cpp's check, the Play button).
#define GAME_LAUNCHER_EXE_LOWER "devilmaycry3d.exe"
#define GAME_LAUNCHER_EXE_W L"DevilMayCry3D.exe"
#define GAME_GAME_EXE_LOWER "bin/dmc3d.exe"
#define GAME_GAME_EXE_W L"dmc3d.exe"
// The short name: the installed JAR (game/<short>.jar), the window class, the update user agent and
// the release asset name (<short>Remastered-vX.Y.Z-win64.zip). The launcher exe is <short>.exe.
#define GAME_GAME_SHORT_A "DevilMayCry3D"
#define GAME_GAME_SHORT_W L"DevilMayCry3D"
#define GAME_GAME_EXE_A "dmc3d.exe"
// Window scales the launcher offers (whole multiples of 240x320 that fit a 1080p screen).
#define GAME_SCALE_CHOICES 1, 2, 3
