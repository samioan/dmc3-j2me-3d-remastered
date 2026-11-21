// Devil May Cry 3D's identity for the kit's host, checker and launcher (kit/host/host_util.h includes this):
// the supported JAR, what the MIDlet and handset report, the original screen and the files the engine
// opens. Free of <windows.h> and of generated headers.
#pragma once
#include <string>
#include <vector>

// The PC input buffer (CONTROLS > INPUT BUFFER): 1 once tools/port_java/PortConfig.java has
// `static boolean inputBuffer` and `static void inputTick()` patched in where the game latches its
// keys (kit/docs/PLAYBOOK.md, controls). engine_glue.cpp then passes Options.inputBuffer on.
#define GAME_INPUT_BUFFER 0
// Touch: 1 for a game with pointerPressed/Dragged/Released (port.json oracle.pointer); the checker
// then plays the scripts' P/D/R events and the hosts deliver touches (engine_glue.cpp's pointer*).
#define GAME_POINTER 0

namespace gameapi {
// The original handset's screen; the port widens it.
constexpr int kBaseWidth = 240, kBaseHeight = 320;
} // namespace gameapi

namespace j2mehost {

// Devil May Cry 1.0.1, 240x320 (Devil May Cry 3D SE K800i-4.jar).
constexpr const char* kExpectedJarSha256 = "e7e60cf2fda43421b17511afa1e64ae08979086e4c04a33281a5af320bf83fab";
constexpr const char* kExpectedJarName = "Devil May Cry 3D (Devil May Cry 3D SE K800i-4.jar)";
constexpr const wchar_t* kTitle = L"Devil May Cry 3D";
constexpr const wchar_t* kUserFolder = L"DevilMayCry3D";              // %LOCALAPPDATA%\<this>: save and settings
constexpr const wchar_t* kWindowClass = L"DevilMayCry3DWindow";
constexpr const wchar_t* kDevDataDir = L"dmc3d\\extracted";        // tried upwards from the exe in a checkout
constexpr const char* kCheckDataDir = "dmc3d/extracted";           // the checker's default --data
constexpr const char* kSaveRecord = "24";                         // the game's record stores are numbered; "24" holds the settings
// What the MIDlet and the handset report (manifest values; the platform the game expects).
constexpr const char* kMidletVersion = "1.0.1";
constexpr const char* kMidletName = "Devil May Cry";
constexpr const char* kPlatform = "SonyEricssonK800i";          // the build's handset (the game does not read it)
// The JAR's manifest: what MIDlet.getAppProperty returns, null for other keys (tools/scenarios.py
// gives the oracle the same table).
inline const char* appProperty(const std::string& key) {
    static const char* const kManifest[][2] = {{"Manifest-Version", "1.0"}, {"Created-by", "J2ME suite"}, {"MIDlet-1", "Devil May Cry, /icon.png, DevilMayCry_J"}, {"MIDlet-Name", "Devil May Cry"}, {"MIDlet-Version", "1.0.1"}, {"MicroEdition-Configuration", "CLDC-1.1"}, {"MicroEdition-Profile", "MIDP-2.0"}, {"MIDlet-Data-Size", "512"}, {"MIDlet-Vendor", "CAPCOM/BiNPDA"}};
    for (const auto& kv : kManifest) if (key == kv[0]) return kv[1];
    return nullptr;
}

// Display. One frame per 66 ms (l.r: sleep(66 - elapsed)).
constexpr int kNativeFps = 15;
constexpr int kStartWidth = 570;                              // the first window's width (auto mode)
constexpr int kWidthChoices[] = {0, 240, 428, 512, 570, 748};
constexpr const char* kWidthHelp = "240 = original, 428 = 4:3, 512 = 16:10, 570 = 16:9, 748 = 21:9.";
constexpr const wchar_t* kWidthHelpW = L"240, 428, 512, 570, 748 or auto";

// Files the engine opens, used to validate a data directory. TODO: keep only what the engine needs
// (j2pk new listed the JAR's resources).
inline const std::vector<std::string>& requiredDataFiles() {
    static const std::vector<std::string> files{"CINFO.dat", "DataA1.jar", "DataA10.jar", "DataA11.jar", "DataA12.jar", "DataA13.jar", "DataA14.jar", "DataA15.jar", "DataA16.jar", "DataA17.jar", "DataA18.jar", "DataA21.jar", "DataA23.jar", "DataA25.jar", "DataA27.jar", "DataA30.jar", "DataA31.jar", "DataA32.jar", "DataA33.jar", "DataA34.jar", "DataA40.jar", "DataA41.jar", "DataA42.jar", "DataA43.jar", "DataA44.jar", "DataA45.jar", "DataA5.jar", "DataA8.jar", "DataA9.jar", "DataI00.jar", "DataI01.jar", "DataI02.jar", "DataI03.jar", "DataI04.jar", "DataI05.jar", "DataI06.jar", "DataI07.jar", "DataI08.jar", "DataI09.jar", "DataI10.jar"};
    return files;
}

} // namespace j2mehost
