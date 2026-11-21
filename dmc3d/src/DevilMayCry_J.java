import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class DevilMayCry_J extends MIDlet {
    public static DevilMayCry_J a_LDevilMayCry_J = null;
    public static l a_Ll = null;

    public DevilMayCry_J() {
        a_LDevilMayCry_J = this;
        a_Ll = new l();
        a_Ll.b_v();
        a_Ll.a_v(-2);
        new Thread(a_Ll).start();
        Display.getDisplay(this).setCurrent(a_Ll);
    }

    public void startApp() {
    }

    public void pauseApp() {
    }

    public void destroyApp(boolean p1) {
        if (a_Ll != null) {
            a_Ll.e_v();
        }
    }

    public void a() {
        try {
            this.destroyApp(false);
            a_Ll = null;
            System.gc();

            try {
                Thread.sleep(10L);
            } catch (InterruptedException e2) {
            }

            this.notifyDestroyed();
        } catch (Exception e) {
        }
    }
}
