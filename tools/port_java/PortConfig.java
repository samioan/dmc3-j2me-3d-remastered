import javax.microedition.lcdui.Graphics;

/**
 * Desktop configuration, read by the patched game (tools/port_patches.py).
 *
 * The screen is 240x320; the port's logical screen is screenWidth x 320. Every frame keeps the
 * original 240-wide layout (menus, HUD, the FigureLayout centre at getWidth() / 2), translated to the
 * centre of the screen, with black side strips. In a mission the 3D view (the band y 40..220 that
 * l.m(Graphics) clips to before drawing the world) is widened to the whole screen width: its clip and
 * the sky backdrop quad (l.m(Graphics3D)) cover the side strips too, and the projection keeps the
 * phone's scale (kit micro3d: the field of view is the canvas's 240 pixels), so the sides show more of
 * the room instead of zooming. The game culls nothing by screen position.
 *
 * At screenWidth 240 every helper leaves the drawing as the original, the configuration j2pk oracle
 * compares with the original class files.
 */
final class PortConfig {
   static final int BASE = 240;
   static final int HEIGHT = 320;

   static int screenWidth = BASE;
   /** The host installed the desktop menus (the PC options entry); never in the oracle's runs. */
   static boolean desktop;

   /** Where the 240-wide layout starts on the screen. */
   static int ui() {
      return (screenWidth - BASE) / 2;
   }

   /**
    * Start of l.paint: the layout goes to the middle of the screen, the sides are cleared. The colour
    * starts black, as in the fresh Graphics a phone hands paint: the mission's first fillRect (l.m,
    * the HUD panels around the 3D band) sets no colour and would take the previous frame's last one
    * (the HUD's light green, red when Dante is hit).
    */
   static void beginFrame(Graphics g) {
      int u = ui();
      if (u > 0) {
         g.translate(u, 0);
         g.setClip(-u, 0, screenWidth, HEIGHT);
         g.setColor(0);
         g.fillRect(-u, 0, u, HEIGHT);
         g.fillRect(BASE, 0, screenWidth - BASE - u, HEIGHT);
         g.setClip(0, 0, BASE, HEIGHT);
      }

      g.setColor(0);
   }

   /** l.m(Graphics): the mission's 3D band, (0, 40, 260, 180) on the phone, across the whole screen. */
   static void worldClip(Graphics g, int x, int y, int w, int h) {
      int u = ui();
      if (u > 0) {
         g.setClip(-u, y, screenWidth, h);
      } else {
         g.setClip(x, y, w, h);
      }
   }

   private static int savedX, savedY, savedW, savedH;

   /**
    * Before a flush of the game's full-screen overlays (l.a(Graphics3D, ...): the title's white fade,
    * the mission start / end and damage flashes, quads far larger than the view): the clip spans the
    * whole screen, so the overlay covers the side strips too. restoreClip puts the game's clip back.
    */
   static void wideClip(Graphics g) {
      int u = ui();
      if (u > 0) {
         savedX = g.getClipX();
         savedY = g.getClipY();
         savedW = g.getClipWidth();
         savedH = g.getClipHeight();
         g.setClip(-u, 0, screenWidth, HEIGHT);
      }
   }

   static void restoreClip(Graphics g) {
      if (ui() > 0) {
         g.setClip(savedX, savedY, savedW, savedH);
      }
   }

   /** The screen's left edge in the layout's coordinates (0 on the phone). */
   static int left() {
      return -ui();
   }

   /** The mission HUD's left-column shift: to the screen's left edge (0 on the phone). */
   static int hudLeft() {
      return -ui();
   }

   /** The mission HUD's right-column shift: to the screen's right edge (0 on the phone). */
   static int hudRight() {
      return ui();
   }

   /** The screen's right edge for a layout edge at width (width on the phone). */
   static int right(int width) {
      return width + ui();
   }

   /** The screen's width for a layout width (width on the phone). */
   static int full(int width) {
      return width + 2 * ui();
   }

   /**
    * l.d(Graphics, int), the pulsing bar behind a selected row: block i of 40 (6 pixels each on the
    * phone, 0..19 from the left edge, 20..39 to the right one) spread over the whole screen width.
    */
   static void barBlock(Graphics g, int i, int y) {
      int u = ui();
      if (u <= 0) {
         g.fillRect(i * 6, y, 6, 20);
         return;
      }

      int x0 = -u + i * screenWidth / 40;
      int x1 = -u + (i + 1) * screenWidth / 40;
      wideClip(g);
      g.fillRect(x0, y, x1 - x0, 20);
      restoreClip(g);
   }

   /** l.m(Graphics3D): the sky backdrop quad, 0..width on the phone, widened by the side strips. */
   static int[] backdrop(int width, int height) {
      int u = ui();
      return new int[] { -u, 0, 0, width + u, 0, 0, width + u, -height, 0, -u, -height, 0 };
   }

   /**
    * l.a(Graphics3D, int): the screen-filling quad behind the mission info panel and the red / dark
    * flash when Dante is hit, { left, right, bottom, top } in view units ({ -620, 620, -800, 800 },
    * a little wider than the phone's 240 pixels at the projection's scale). Its x extent grows with
    * the screen width, so the overlay covers the side strips too.
    */
   static int[] wideQuad(int[] q) {
      if (screenWidth > BASE) {
         q[0] = -((-q[0] * screenWidth + BASE - 1) / BASE);
         q[1] = (q[1] * screenWidth + BASE - 1) / BASE;
      }
      return q;
   }
}
