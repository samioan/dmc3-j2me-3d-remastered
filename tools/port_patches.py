"""Desktop-port changes for Devil May Cry 3D, applied to dmc3d/src before translation (j2pk translate).

Each entry is (file, old, new, expected_match_count); j2pk translate refuses to run when a count
differs. dmc3d/src itself is never modified. Rules:

  * No field is added to the game's classes (port state lives in tools/port_java).
  * Every helper returns the original value at the original width (240) with the original
    menus; that configuration must stay state-identical to the original bytecode (j2pk oracle).
  * The original width is never replaced globally: centre the original layout, widen only the
    world view. kit/docs/PLAYBOOK.md has the widescreen patterns.
"""

PORT_PATCHES: list[tuple[str, str, str, int]] = [
    # every frame: the 240 layout centred on the wide screen (PortConfig.beginFrame)
    ("l.java", "    public synchronized void paint(Graphics p1) {\n",
     "    public synchronized void paint(Graphics p1) {\n        PortConfig.beginFrame(p1);\n", 1),
]
