"""The oracle's scenarios for Devil May Cry 3D (`j2pk oracle`, `j2pk verify`).

SYS_PROPS are what the original class files see (oracle.sys.* = System.getProperty, oracle.prop.* =
the manifest); scenario(seed, ticks) is the scripted input, the same for both sides.
"""
import random

from j2pk.script import DOWN, FIRE, LEFT, NUM, POUND, RIGHT, SOFT_L, SOFT_R, STAR, UP, keypad_mash, tap

# The JAR's manifest, as game_host.h's appProperty table (keep the two the same).
MANIFEST = {"Manifest-Version": "1.0", "Created-by": "J2ME suite", "MIDlet-1": "Devil May Cry, /icon.png, DevilMayCry_J", "MIDlet-Name": "Devil May Cry", "MIDlet-Version": "1.0.1", "MicroEdition-Configuration": "CLDC-1.1", "MicroEdition-Profile": "MIDP-2.0", "MIDlet-Data-Size": "512", "MIDlet-Vendor": "CAPCOM/BiNPDA"}
SYS_PROPS = {"oracle.sys.microedition.platform": "SonyEricssonK800i", **{"oracle.prop." + k: v for k, v in MANIFEST.items()},
             "oracle.width": "240", "oracle.height": "320"}


# 66 ms frames (l.r: sleep to 66 ms), one paint per frame: 3000 ticks is three minutes of play
DEFAULT_TICKS = 3000
REPLAY_TICKS = 2500


def boot(events, start):
    """Title NEW GAME, difficulty NORMAL, MISSION, briefing, objective, setup MISSION START:
    eight FIRE presses; the mission (canvas screen l.g 5) from about tick 330."""
    t = start
    for _ in range(8):
        tap(events, t, FIRE, 2)
        t += 40
    return t + 20


def scenario(seed, ticks):
    rng = random.Random(seed)
    events = []
    t = boot(events, 40)
    # D-pad, SWORD (FIRE, 6), GUN (7, 9), JUMP (*, #), STYLE (1, 3), DODGE (0): the game's defaults
    move = [LEFT, RIGHT, RIGHT, LEFT, UP, DOWN, FIRE, FIRE, NUM[6], NUM[7], NUM[9], STAR, POUND, NUM[1], NUM[3], NUM[0]]
    if seed % 3 == 0:
        move += [SOFT_L, SOFT_R]   # pause and mission menus
    keypad_mash(events, rng, t, ticks, move)
    return events
