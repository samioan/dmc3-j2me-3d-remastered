import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class DevilMayCry_J extends MIDlet {
    public static DevilMayCry_J a = null;
    // $SF: renamed from: a
    public static l field_34 = null;

    public DevilMayCry_J() {
        a = this;
        field_34 = new l();
        field_34.b();
        field_34.a(-2);
        new Thread(field_34).start();
        Display.getDisplay(this).setCurrent(field_34);
    }

    public void startApp() {
    }

    public void pauseApp() {
    }

    public void destroyApp(boolean p1) {
        if (field_34 != null) {
            field_34.e();
        }
    }

    public void a() {
        try {
            this.destroyApp(false);
            field_34 = null;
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
