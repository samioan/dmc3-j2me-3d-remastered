import javax.microedition.lcdui.Graphics;

/**
 * The desktop options screen ("PC OPTIONS"), drawn with the game's own menu pieces: the title band
 * (l.portTitle), the pulsing row bar (l.portBar), the bitmap font (l.portText) and the help box
 * (l.portHelp); the SELECT / BACK softkeys stay the OPTIONS screen's.
 *
 * Reached from the OPTIONS screen (canvas state 8 from the title menu, or the mission's pause with
 * b_b == 2; both draw l.v and read l.aH): when the host installs the desktop menus (PortConfig.desktop;
 * never in the oracle's runs) the screen gets one more row, PC OPTIONS, after DIFFICULTY (title) or
 * after the mission row (pause). Selecting it sets the screen's sub-page (l.ao) to STATE: l.aH hands
 * this screen the frame's key bits (input) and l.v draws it (paint). The right softkey (BACK) goes up
 * one level (back); leaving returns to the OPTIONS rows on PC OPTIONS. The settings live in the host
 * (PortNative.setting*).
 *
 * Game members used, through helpers patched into l (no fields are added).
 */
final class PortMenu {
   /** The OPTIONS screen's sub-page (l.ao) of this screen; the game's own are 0-14. */
   static final int STATE = 60;
   static final String ENTRY = "PC OPTIONS";
   static final String HELP = "Display, sound and controls of the PC version";
   /** Setting rows that fit between the title band and the softkeys. */
   private static final int VISIBLE = 11;
   private static final int TOP = 40;
   private static final int ROW_H = 22;

   static int page = -1;
   static int row;
   static int topRow;
   static int scroll;

   /** The OPTIONS screen's row count (l.aH's v2): one more with the desktop menus. */
   static int rows(int original) {
      return PortConfig.desktop ? original + 1 : original;
   }

   /** The PC OPTIONS row: after the 3 title rows, or the 4 pause rows. */
   static boolean isRow(int r) {
      return PortConfig.desktop && r == (l.portMode() == 0 ? 3 : 4);
   }

   /** The OPTIONS screen's rows as drawn: PC OPTIONS appended with the desktop menus. */
   static String[] optionRows(String[] original) {
      if (!PortConfig.desktop) {
         return original;
      }

      String[] r = new String[original.length + 1];
      for (int i = 0; i < original.length; i++) {
         r[i] = original[i];
      }

      r[original.length] = ENTRY;
      return r;
   }

   /** The help box text of the selected OPTIONS row. */
   static String[] help(String[][] original, int r) {
      return isRow(r) ? new String[] { HELP } : original[r];
   }

   static void open(l game) {
      page = -1;
      row = 0;
      topRow = 0;
      scroll = 0;
      game.portOpen(STATE);
   }

   /** The right softkey (BACK): up from a page, or out to the OPTIONS rows. */
   static void back(l game) {
      if (PortNative.settingCapturing()) {
         return;
      }

      if (page >= 0) {
         page = -1;
         row = topRow;
         scroll = 0;
      } else {
         PortNative.settingsClosed();
         game.portLeave(l.portMode() == 0 ? 3 : 4);
      }
   }

   private static int count() {
      return page < 0 ? PortNative.pageCount() : PortNative.settingCount(page);
   }

   /** l.aH on this sub-page: the frame's new key (the game's bits: arrows, FIRE and the keypad). */
   static void input(l game, int keys) {
      if (PortNative.settingCapturing() || keys == 0) {
         return;
      }

      boolean up = (keys & (0x1000 | 4)) != 0;
      boolean down = (keys & (0x8000 | 256)) != 0;
      boolean left = (keys & (0x2000 | 16)) != 0;
      boolean right = (keys & (0x4000 | 64)) != 0;
      boolean select = (keys & (0x10000 | 32)) != 0;
      int rows = count();
      if (rows <= 0) {
         return;
      }

      if (up) {
         row = (row + rows - 1) % rows;
      } else if (down) {
         row = (row + 1) % rows;
      } else if (page < 0) {
         if (select || right) {
            topRow = row;
            page = row;
            row = 0;
            scroll = 0;
         }
      } else if (left) {
         PortNative.settingChange(page, row, -1);
      } else if (right) {
         PortNative.settingChange(page, row, 1);
      } else if (select) {
         PortNative.settingChange(page, row, 0);
      }
   }

   /** l.v on this sub-page (the softkeys are drawn after it, as for every screen). */
   static void paint(l game, Graphics g) {
      int rows = count();
      if (row >= rows) {
         row = rows > 0 ? rows - 1 : 0;
      }

      game.portClear(g);
      game.portTitle(g, page < 0 ? ENTRY : PortNative.pageName(page).toUpperCase());
      int w = game.portWidth();
      if (page < 0) {
         // the pages, centred where the OPTIONS screen draws its rows
         for (int i = 0; i < rows; i++) {
            int y = ROW_H * (4 + i);
            if (i == row) {
               game.portBar(g, y);
            }

            game.portText(g, PortNative.pageName(i).toUpperCase(), 0, y, 1, i == row);
         }

         return;
      }

      if (row < scroll) {
         scroll = row;
      }

      if (row >= scroll + VISIBLE) {
         scroll = row - VISIBLE + 1;
      }

      int shown = rows - scroll < VISIBLE ? rows - scroll : VISIBLE;
      for (int i = 0; i < shown; i++) {
         int r = scroll + i;
         int y = TOP + ROW_H * i;
         boolean selected = r == row;
         if (selected) {
            game.portBar(g, y);
         }

         String value = PortNative.settingCapturing() && selected ? "..." : PortNative.settingValue(page, r);
         game.portText(g, PortNative.settingName(page, r), 8, y, 4, selected);
         game.portText(g, value, w - 8, y, 8, selected);
      }
   }
}
