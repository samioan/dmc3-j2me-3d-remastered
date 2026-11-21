// Devil May Cry 3D's controls for the kit's hosts (kit/host/host_core.h includes this inside namespace
// j2mehost, after host_keys.h's VK_* keys and Pad* buttons): the actions (the four directions first,
// and ActPause, the one action Esc may be rebound to), their settings names and menu labels, default
// bindings, the phone key each sends, and the F1 help text. Windows and Android share all of it.
//
// The game's five actions and their default keys (l.D: GUN 7/9, SWORD SELECT/6, JUMP */#, STYLE 1/3,
// DODGE 0; the player can rebind them in OPTIONS > KEY SETTINGS, so these send the defaults). The
// D-pad moves Dante; SELECT confirms in menus; the left softkey is INFO / retry, the right OPTIONS.
#pragma once

enum Action { ActUp, ActDown, ActLeft, ActRight, ActFire, ActAlt, ActStar, ActPound, ActDodge, ActConfirm, ActPause, ActBack, ActCount };
constexpr int kFirstButtonAction = ActFire; // gamepad-bindable actions start here (the d-pad and stick always steer)
const char* const kActionNames[ActCount] = {"up", "down", "left", "right", "sword", "gun", "jump", "style", "dodge", "confirm", "options", "info"};
const char* const kActionLabels[ActCount] = {"UP", "DOWN", "LEFT", "RIGHT", "SWORD", "GUN", "JUMP", "STYLE", "DODGE", "CONFIRM",
                                             "OPTIONS", "INFO"};

inline void gameDefaultBindings(std::vector<int> (&keys)[ActCount], unsigned (&pad)[ActCount]) {
    keys[ActUp] = {VK_UP, 'W'};
    keys[ActDown] = {VK_DOWN, 'S'};
    keys[ActLeft] = {VK_LEFT, 'A'};
    keys[ActRight] = {VK_RIGHT, 'D'};
    keys[ActFire] = {VK_SPACE, 'J', VK_CONTROL};
    keys[ActAlt] = {'K'};
    keys[ActStar] = {'L', VK_SHIFT};
    keys[ActPound] = {'U'};
    keys[ActDodge] = {'I'};
    keys[ActConfirm] = {VK_RETURN};
    keys[ActPause] = {VK_ESCAPE};
    keys[ActBack] = {VK_TAB};
    pad[ActFire] = PadX;
    pad[ActAlt] = PadY | PadRT;
    pad[ActStar] = PadA;
    pad[ActPound] = PadLB;
    pad[ActDodge] = PadB;
    pad[ActPause] = PadStart;
    pad[ActBack] = PadBack;
}

// Desktop action -> phone key: the same in menus and in play (ctx unused).
inline int gameKeyFor(Action a, int ctx) {
    (void)ctx;
    switch (a) {
        case ActUp: return gameapi::KeyUp;
        case ActDown: return gameapi::KeyDown;
        case ActLeft: return gameapi::KeyLeft;
        case ActRight: return gameapi::KeyRight;
        case ActFire: return gameapi::KeyFire;
        case ActAlt: return gameapi::Key7;
        case ActStar: return gameapi::KeyStar;
        case ActPound: return gameapi::Key1;
        case ActDodge: return gameapi::Key0;
        case ActConfirm: return gameapi::KeyFire;
        case ActPause: return gameapi::KeySoftRight;
        case ActBack: return gameapi::KeySoftLeft;
        default: return 0;
    }
}

constexpr const char* kControlsHelp =
    "Move: arrows / WASD   Sword: Space / J / Ctrl   Gun: K   Jump: L / Shift   Style: U   Dodge: I\n"
    "Confirm: Enter   Options: Esc   Info / retry: Tab   Phone keypad: 0-9\n"
    "Gamepad: X sword, Y / RT gun, A jump, LB style, B dodge, Start options, Back info\n";
