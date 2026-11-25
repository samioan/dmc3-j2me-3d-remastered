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
    # ---- widescreen: the mission's 3D band and its sky backdrop cover the whole width
    ("l.java", "        p1.setClip(0, 40, 260, 180);\n",
     "        PortConfig.worldClip(p1, 0, 40, 260, 180);\n", 1),
    ("l.java", "        int[] v4 = new int[] { 0, 0, 0, this.getWidth(), 0, 0, this.getWidth(), -this.getHeight(), 0, 0, -this.getHeight(), 0 };\n",
     "        int[] v4 = PortConfig.backdrop(this.getWidth(), this.getHeight());\n", 1),
    # ---- widescreen: what spans the phone's width spans the whole screen
    # the menu title band (l.a(Graphics, String, int)): its edge gradients at the screen's edges,
    # its rules across the screen
    ("l.java", "                p1.fillRect(v4[0] * v5, v4[1], v4[2], v4[3]);\n"
               "                p1.fillRect(this.getWidth() - v4[0] * v5 - 1, v4[1], v4[2], v4[3]);\n",
     "                PortConfig.wideClip(p1);\n"
     "                p1.fillRect(PortConfig.left() + v4[0] * v5, v4[1], v4[2], v4[3]);\n"
     "                p1.fillRect(PortConfig.right(this.getWidth()) - v4[0] * v5 - 1, v4[1], v4[2], v4[3]);\n"
     "                PortConfig.restoreClip(p1);\n", 1),
    ("l.java", "            p1.fillRect(0, v4[1] - 2, this.getWidth(), 2);\n"
               "            p1.fillRect(0, v4[1] + v4[3] - 2, this.getWidth(), 2);\n"
               "            p1.setColor(0x202020);\n"
               "            p1.fillRect(0, v4[1], this.getWidth(), 1);\n"
               "            p1.fillRect(0, v4[1] + v4[3], this.getWidth(), 1);\n",
     "            PortConfig.wideClip(p1);\n"
     "            p1.fillRect(PortConfig.left(), v4[1] - 2, PortConfig.full(this.getWidth()), 2);\n"
     "            p1.fillRect(PortConfig.left(), v4[1] + v4[3] - 2, PortConfig.full(this.getWidth()), 2);\n"
     "            p1.setColor(0x202020);\n"
     "            p1.fillRect(PortConfig.left(), v4[1], PortConfig.full(this.getWidth()), 1);\n"
     "            p1.fillRect(PortConfig.left(), v4[1] + v4[3], PortConfig.full(this.getWidth()), 1);\n"
     "            PortConfig.restoreClip(p1);\n", 1),
    # the pulsing bar behind a selected row (l.d(Graphics, int))
    ("l.java", "            p1.fillRect(v5 % 40 * 6, p2 - 2, 6, 20);\n            p1.fillRect((40 - v5 % 40 - 1) * 6, p2 - 2, 6, 20);\n",
     "            PortConfig.barBlock(p1, v5 % 40, p2 - 2);\n            PortConfig.barBlock(p1, 40 - v5 % 40 - 1, p2 - 2);\n", 1),
    # the white flash at the end of l.a(Graphics)
    ("l.java", "            p1.setClip(0, 0, 260, this.getHeight());\n            p1.setColor(0xFFFFFF);\n"
               "            p1.fillRect(0, 0, this.getWidth(), this.getHeight());\n",
     "            PortConfig.worldClip(p1, 0, 0, 260, this.getHeight());\n            p1.setColor(0xFFFFFF);\n"
     "            p1.fillRect(PortConfig.left(), 0, PortConfig.full(this.getWidth()), this.getHeight());\n", 1),
    # the full-screen overlays drawn with Mascot quads (l.a(Graphics3D, ...)): the title's white fade,
    # the mission's start / end fills, fades and damage flashes; the renderer clips at the flush
    ("l.java", "            this.a(a_LGraphics3D, ae++, 10, 0, true, true, true);\n\n            if (ae >= 10) {\n"
               "                af = 1;\n                this.a_v(5, 9);\n            }\n        }\n\n        a_LGraphics3D.flush();\n",
     "            this.a(a_LGraphics3D, ae++, 10, 0, true, true, true);\n\n            if (ae >= 10) {\n"
     "                af = 1;\n                this.a_v(5, 9);\n            }\n        }\n\n"
     "        PortConfig.wideClip(p1);\n        a_LGraphics3D.flush();\n        PortConfig.restoreClip(p1);\n", 1),
    # the info panel's dark backdrop and Dante's hit flash (l.a(Graphics3D, int)): one view-space quad
    # sized for the phone's width, widened with the screen
    ("l.java", "new Vector3D((v7 = new int[] { -620, 620, -800, 800 })[0], v7[2], -50)",
     "new Vector3D((v7 = PortConfig.wideQuad(new int[] { -620, 620, -800, 800 }))[0], v7[2], -50)", 1),
    ("l.java", "            this.a(a_LGraphics3D, 2);\n            a_LGraphics3D.flush();\n",
     "            this.a(a_LGraphics3D, 2);\n            PortConfig.wideClip(p1);\n            a_LGraphics3D.flush();\n"
     "            PortConfig.restoreClip(p1);\n", 1),
    ("l.java", "            this.a(a_LGraphics3D, t_i, 20, 0, true, true, true);\n            a_LGraphics3D.flush();\n",
     "            this.a(a_LGraphics3D, t_i, 20, 0, true, true, true);\n            PortConfig.wideClip(p1);\n"
     "            a_LGraphics3D.flush();\n            PortConfig.restoreClip(p1);\n", 1),
    ("l.java", "                this.a(a_LGraphics3D, w_i, 20, 0, true, true, true);\n            }\n            a_LGraphics3D.flush();\n",
     "                this.a(a_LGraphics3D, w_i, 20, 0, true, true, true);\n            }\n            PortConfig.wideClip(p1);\n"
     "            a_LGraphics3D.flush();\n            PortConfig.restoreClip(p1);\n", 1),
    ("l.java", "                this.a(a_LGraphics3D, m_AAi[0][37] != 1 ? 1 : 0);\n                a_LGraphics3D.flush();\n",
     "                this.a(a_LGraphics3D, m_AAi[0][37] != 1 ? 1 : 0);\n                PortConfig.wideClip(p1);\n"
     "                a_LGraphics3D.flush();\n                PortConfig.restoreClip(p1);\n", 1),
    # ---- widescreen: the mission HUD goes to the screen's edges (PortConfig.hudLeft / hudRight, 0 on
    # the phone). Its sprites are queued in l_AAi (x in [4]) and drawn by l.n(Graphics3D) in one
    # flush; portShiftHud moves the entries queued since a mark. Left: Dante's health bar (l.f, its
    # fill and frame sprites 15, 16; the boss bar at the bottom stays centred), the weapons
    # (l.i sprites) and the counters beside them (l.h, l.j). Right: the red orbs (l.g), the style
    # portrait (l.i's drawRegion) and the style rank meter (l.k).
    ("l.java", "        int[][] v2 = new int[][] { { 36, 16, 108, 5, 3, 1 }",
     "        int[][] v2 = new int[][] { { 36 + PortConfig.hudLeft(), 16, 108, 5, 3, 1 }", 1),
    ("l.java", "        this.e_v(15);\n        this.e_v(16);\n",
     "        int portHud = this.portHudMark();\n        this.e_v(15);\n        this.e_v(16);\n"
     "        this.portShiftHud(portHud, PortConfig.hudLeft());\n", 1),
    ("l.java", "            this.d_i - 100,\n", "            PortConfig.right(this.d_i) - 100,\n", 1),
    ("l.java", "                    this.f(p1);\n                    this.g(p1);\n                    this.h(p1);\n"
               "                    this.j(p1);\n                    this.i(p1);\n"
               "                    this.n(a_LGraphics3D);\n                    a_LGraphics3D.flush();\n",
     "                    PortConfig.wideClip(p1);\n                    this.f(p1);\n"
     "                    int portHud = this.portHudMark();\n                    this.g(p1);\n"
     "                    this.portShiftHud(portHud, PortConfig.hudRight());\n"
     "                    portHud = this.portHudMark();\n                    this.h(p1);\n"
     "                    this.j(p1);\n                    this.i(p1);\n"
     "                    this.portShiftHud(portHud, PortConfig.hudLeft());\n"
     "                    this.n(a_LGraphics3D);\n                    a_LGraphics3D.flush();\n"
     "                    PortConfig.restoreClip(p1);\n", 1),
    ("l.java", "            this.k(p1);\n",
     "            int portRank = this.portHudMark();\n            p1.translate(PortConfig.hudRight(), 0);\n"
     "            this.k(p1);\n            p1.translate(-PortConfig.hudRight(), 0);\n"
     "            this.portShiftHud(portRank, PortConfig.hudRight());\n", 1),
    # ---- widescreen: the softkey labels (l.b(Graphics) on every screen, and the language screen's
    # pair in l.p) in the screen's bottom corners, 2 pixels in as on the phone
    ("l.java", "        if (this.aQ != 0) {\n"
               "            this.a_La.a(p1, this.f_ALString[this.aQ - 1], 2, this.e_i - 16 + 1, 0, 4, 1, 0);\n"
               "        }\n        if (this.aR != 0) {\n"
               "            this.a_La.a(p1, this.f_ALString[this.aR - 1], this.d_i - 2, this.e_i - 16 + 1, 0, 8, 1, 0);\n"
               "        }\n",
     "        PortConfig.wideClip(p1);\n        if (this.aQ != 0) {\n"
     "            this.a_La.a(p1, this.f_ALString[this.aQ - 1], PortConfig.left() + 2, this.e_i - 16 + 1, 0, 4, 1, 0);\n"
     "        }\n        if (this.aR != 0) {\n"
     "            this.a_La.a(p1, this.f_ALString[this.aR - 1], PortConfig.right(this.d_i) - 2, this.e_i - 16 + 1, 0, 8, 1, 0);\n"
     "        }\n        PortConfig.restoreClip(p1);\n", 1),
    ("l.java", "        this.a_La.a(p1, this.a_AALString[this.a_b][2], 2, this.e_i - 16, 0, 4, 1, 0);\n"
               "        this.a_La.a(p1, this.a_AALString[this.a_b][1], this.d_i - 2, this.e_i - 16, 0, 8, 1, 0);\n",
     "        PortConfig.wideClip(p1);\n"
     "        this.a_La.a(p1, this.a_AALString[this.a_b][2], PortConfig.left() + 2, this.e_i - 16, 0, 4, 1, 0);\n"
     "        this.a_La.a(p1, this.a_AALString[this.a_b][1], PortConfig.right(this.d_i) - 2, this.e_i - 16, 0, 8, 1, 0);\n"
     "        PortConfig.restoreClip(p1);\n", 1),
    # ---- PC OPTIONS (tools/port_java/PortMenu.java): one more row on the OPTIONS screen (l.v / l.aH,
    # sub-page ao 0) with the desktop menus, opening the PortMenu screen as sub-page 60
    ("l.java", "        int v2 = 3;\n        if (ar != 0) {\n            v2++;\n        }\n"
               "        if (a_Lg.a_i() != 0) {\n            return;\n        }\n\n        switch (ao) {\n",
     "        int v2 = 3;\n        if (ar != 0) {\n            v2++;\n        }\n        v2 = PortMenu.rows(v2);\n"
     "        if (a_Lg.a_i() != 0) {\n            return;\n        }\n\n"
     "        if (ao == PortMenu.STATE) {\n            PortMenu.input(this, this.w_z ? v1 | 0x10000 : v1);\n"
     "            this.w_z = false;\n            return;\n        }\n\n        switch (ao) {\n", 1),
    ("l.java", "                    this.w_z = false;\n\n                    switch (ap) {\n",
     "                    this.w_z = false;\n\n                    if (PortMenu.isRow(ap)) {\n"
     "                        PortMenu.open(this);\n                        return;\n                    }\n\n"
     "                    switch (ap) {\n", 1),
    ("l.java", "    private void v(Graphics p1) {\n        try {\n",
     "    private void v(Graphics p1) {\n        if (ao == PortMenu.STATE) {\n"
     "            PortMenu.paint(this, p1);\n            return;\n        }\n\n        try {\n", 1),
    ("l.java", "            v3[1] = v4;\n",
     "            v3[1] = v4;\n            v3[0] = PortMenu.optionRows(v3[0]);\n"
     "            v3[1] = PortMenu.optionRows(v3[1]);\n", 1),
    ("l.java", "                this.a(p1, v6[ap], 22 * (9 + (ar == 1 ? 0 : 0)), 18, 1, true, 0);\n",
     "                this.a(p1, PortMenu.help(v6, ap), 22 * (9 + (ar == 1 ? 0 : 0)), 18, 1, true, 0);\n", 1),
    # BACK (the right softkey, command 1) on the PortMenu screen: title OPTIONS (state 8) and pause (b_b 2)
    ("l.java", "    private void d(int p1, Displayable p2) {\n",
     "    private void d(int p1, Displayable p2) {\n        if (p1 == 1 && ao == PortMenu.STATE) {\n"
     "            PortMenu.back(this);\n            return;\n        }\n\n", 1),
    ("l.java", "    private void a(int p1, Displayable p2) {\n",
     "    private void a(int p1, Displayable p2) {\n        if (p1 == 1 && b_b == 2 && ao == PortMenu.STATE) {\n"
     "            PortMenu.back(this);\n            return;\n        }\n\n", 1),
    # PortMenu's access to the canvas (helpers only; no field is added)
    ("l.java", "    protected void keyPressed(int p1) {\n",
     "    static int portMode() {\n        return ar;\n    }\n\n"
     "    final int portHudMark() {\n        return r_i;\n    }\n\n"
     "    final void portShiftHud(int from, int dx) {\n        for (int i = from; i < r_i; i++) {\n"
     "            l_AAi[i][4] += dx;\n        }\n    }\n\n"
     "    final void portOpen(int page) {\n        this.g(page, 0);\n    }\n\n"
     "    final void portLeave(int row) {\n        ao = 0;\n        ap = row;\n        this.c_v(0);\n    }\n\n"
     "    final int portWidth() {\n        return this.d_i;\n    }\n\n"
     "    final void portClear(Graphics g) {\n        this.c(g);\n    }\n\n"
     "    final void portTitle(Graphics g, String title) {\n        this.a(g, title, 0);\n    }\n\n"
     "    final void portBar(Graphics g, int y) {\n        this.d(g, y);\n    }\n\n"
     "    final void portText(Graphics g, String s, int x, int y, int anchor, boolean selected) {\n"
     "        this.a_La.a(g, s, x, y, this.d_i, anchor, 1, selected ? 0 : 3);\n    }\n\n"
     "    protected void keyPressed(int p1) {\n", 1),
]
