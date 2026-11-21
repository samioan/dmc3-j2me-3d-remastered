import javax.microedition.lcdui.Graphics;

/**
 * Desktop configuration, read by the patched game (tools/port_patches.py).
 *
 * The screen is 240x320; the port's logical screen is screenWidth x 320. Every frame keeps the
 * original 240-wide layout (its 3D view included: the FigureLayout centre and the Graphics3D target
 * are the canvas's), translated to the centre of the screen, with black side strips.
 *
 * At screenWidth 240 every helper leaves the drawing as the original, the configuration j2pk oracle
 * compares with the original class files.
 */
final class PortConfig {
   static final int BASE = 240;
   static final int HEIGHT = 320;

   static int screenWidth = BASE;

   /** Where the 240-wide layout starts on the screen. */
   static int ui() {
      return (screenWidth - BASE) / 2;
   }

   /** Start of l.paint: the layout goes to the middle of the screen, the sides are cleared. */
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
   }
}
