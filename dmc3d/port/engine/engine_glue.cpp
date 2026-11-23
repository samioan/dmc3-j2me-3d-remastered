// Connects the generated engine (game_gen.h) to the host-facing API (engine_api.h). This is the only
// hand-written file that sees the game's own identifiers; the schedule, clock and screen are the
// kit's (kit/host/engine_sched.h), the class list, Runnable dispatch and state fingerprint are
// generated from port.json (gen/game_port.h).
//
// The game runs on its own thread (the canvas's run()), scheduled as a fiber on the game clock;
// other threads it starts get one slice per tick (Threads::Services, port.json oracle.threads).
// l.run() is one frame: logic, repaint + serviceRepaints (the tick), a sleep to the 66 ms frame, then
// Display.callSerially(this) queues the next frame (the kit's game thread runs queued calls in order).
// l.r measures the frame from the previous r() call, before its sleep: with no drawing time it sleeps
// 5 ms and 61 ms in turn, two frames per 66 ms. The phone spent the rest drawing the 3D; port.json
// oracle.frame_ms 66 gives each painted tick that time, so every frame lasts 66 ms (15 fps).
// The 3D (Mascot Capsule v3: kit/runtime/micro3d.h) draws at Graphics3D.flush inside paint.
#include "engine_api.h"
#include "engine_sched.h"
#include "game_gen.h"
#include "game_port.h"

namespace j2me {
namespace {
gameapi::Options g_options;
bool g_quit = false;
bool g_started = false;
Ref<PortMidlet> g_midlet;

// The canvas: what startApp set current.
PortCanvas* canvas() { return jinstanceof<PortCanvas>(Display::shown) ? jcast<Ref<PortCanvas>>(Display::shown).get() : nullptr; }
}

int hostCanvasWidth() { return gameapi::kBaseWidth; }
int hostCanvasHeight() { return gameapi::kBaseHeight; }
void hostQuit() { g_quit = true; }

} // namespace j2me

namespace gameapi {
using namespace j2me;

void configure(const Options& options) {
    PortConfig::screenWidth = options.screenWidth; // the layout is centred in every paint
#if GAME_INPUT_BUFFER
    PortConfig::inputBuffer = options.inputBuffer; // PortConfig.inputTick (game_host.h)
#endif
    sched::setInterpolation(options.interpolation);
    const bool menu = g_started ? g_options.optionsMenu : options.optionsMenu;
    g_options = options;
    g_options.optionsMenu = menu;
}

void start(std::int64_t randomSeed, bool) {
    if (g_started) return;
    g_started = true;
    fontConfigure(12, 14, 16, "Tahoma"); // the game measures one system font (small) for its message boxes
    sched::Config config;
    config.threads = sched::Threads::Services;
    config.canvas = [] { return static_cast<Canvas*>(canvas()); };
    config.run = portRun;
    // the canvas's Runnable, the MIDlet's own (a MIDlet that implements Runnable), or a java.util.Timer's
    // thread (OracleThread.start does the same)
    config.isGameThread = [](const Ref<Object>& r) {
        return jinstanceof<PortCanvas>(r) || jinstanceof<PortMidlet>(r) || jinstanceof<TimerThread>(r);
    };
    config.recordPaint = [] { return inGameplay(); };
    config.frameMs = kFrameMs; // port.json oracle.frame_ms: l.r's sleep assumes the phone's drawing time
    config.audioMixed = kAudioMixed; // port.json oracle.audio "mixed": c keeps the MIDI music playing under WAV effects
    sched::install(config);
    sched::setInterpolation(g_options.interpolation);
    portClinitAll();
    PortConfig::screenWidth = g_options.screenWidth; // after the class initializers reset it
    PortConfig::desktop = g_options.optionsMenu; // PC OPTIONS on the OPTIONS screen (PortMenu)
#if GAME_INPUT_BUFFER
    PortConfig::inputBuffer = g_options.inputBuffer; // after the class initializers reset it
#endif
    sched::ensureScreen(g_options.screenWidth, kBaseHeight);
    (void)randomSeed; // the game seeds java.util.Random from the (deterministic) game clock
    try {
        g_midlet = jnew<PortMidlet>(); // the constructor may load data (Tomb Raider) and throw without it
        g_midlet->startApp(); // creates the canvas, starts the game thread, setCurrent
        if (kShowNotifyAtStart)
            if (PortCanvas* c = canvas()) c->showNotify(); // setCurrent shows it (port.json oracle.show_notify)
    } catch (JavaThrow& e) {
        hostLog("startApp: " + jutf8(e.ex->toString()));
        if (g_midlet == nullptr) g_quit = true; // the MIDlet could not be created: a phone would not launch it
    }
    sched::startGameFiber();
}

void tick() {
    if (!g_started || g_quit) return;
    sched::ensureScreen(g_options.screenWidth, kBaseHeight);
    if (!sched::runTick()) g_quit = true;
}

bool renderInterpolated(double alpha) { return g_started && sched::renderInterpolated(alpha); }
Frame frame() { return sched::frame(); }

void keyPressed(int key) {
    if (PortCanvas* c = g_started ? canvas() : nullptr)
        if (GameCanvas::keyEvent(c, key, true)) sched::deliver("keyPressed", [&] { c->keyPressed(key); });
}
void keyReleased(int key) {
    if (PortCanvas* c = g_started ? canvas() : nullptr)
        if (GameCanvas::keyEvent(c, key, false)) sched::deliver("keyReleased", [&] { c->keyReleased(key); });
}
#if GAME_POINTER
void pointerPressed(int x, int y) {
    if (PortCanvas* c = g_started ? canvas() : nullptr) sched::deliver("pointerPressed", [&] { c->pointerPressed(x, y); });
}
void pointerDragged(int x, int y) {
    if (PortCanvas* c = g_started ? canvas() : nullptr) sched::deliver("pointerDragged", [&] { c->pointerDragged(x, y); });
}
void pointerReleased(int x, int y) {
    if (PortCanvas* c = g_started ? canvas() : nullptr) sched::deliver("pointerReleased", [&] { c->pointerReleased(x, y); });
}
#endif
void hideNotify() { if (PortCanvas* c = g_started ? canvas() : nullptr) { try { c->hideNotify(); } catch (JavaThrow&) {} } }
void showNotify() { if (PortCanvas* c = g_started ? canvas() : nullptr) { try { c->showNotify(); } catch (JavaThrow&) {} } }
bool finished() { return g_quit; }

void shutdown() {
    if (!g_started || g_quit || g_midlet == nullptr) return;
    try {
        g_midlet->destroyApp(true);
    } catch (JavaThrow&) {
    }
}

double tickSeconds() { return sched::tickSeconds(); }

// The screen is the canvas's instance int l.g (g_i; 2 menus, 3 briefing, 5 mission). port.json
// oracle.state takes only a static int, so the oracle compares it inside the canvas fingerprint.
int gameState() { return g_started ? portState() : -1; } // port.json oracle.state (gen/game_port.h)
int levelIndex() { return -1; }
bool inGameplay() {
    PortCanvas* c = g_started ? canvas() : nullptr;
    return c != nullptr && c->g_i == 5;
}
// 1 in play; 0 in menus and the mission's prompts that wait for SELECT (l.b_b 3 and 4 the mission
// info, 8 "Continue?", 11 and 12 press any key), where game_input.h's JUMP confirms.
int inputContext() {
    if (!inGameplay()) return 0;
    const int sub = PortCanvas::b_b;
    return sub == 3 || sub == 4 || sub == 8 || sub == 11 || sub == 12 ? 0 : 1;
}

std::uint64_t stateHash() {
    StateSink sink;
    portCapture(sink, canvas());
    return sink.hash;
}

void dumpState(std::vector<std::string>& lines) {
    StateSink sink;
    sink.lines = &lines;
    portCapture(sink, canvas());
}

std::string describeState() {
    if (!g_started) return "not started";
    PortCanvas* c = canvas();
    return "state=" + std::to_string(gameState()) + " screen=" + std::to_string(c ? c->g_i : -1) +
           " clock=" + std::to_string(sched::clock() - sched::kClockStart);
}

std::string fontMetrics() { return j2me::fontMetrics(); }

} // namespace gameapi
