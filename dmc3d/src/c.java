import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

class c {
    final String[] a_ALString;
    private static Player[][] a_AALPlayer = new Player[2][];

    c() {
        this.a_ALString = new String[] { "m_start.mid", "battle.mid", "stage4.mid" };
    }

    public void a(int p1, boolean p2) {
        try {
            this.a();
            if (p2) {
                a_AALPlayer[1][p1].setLoopCount(-1);
            } else {
                a_AALPlayer[1][p1].setLoopCount(1);
            }
            a_AALPlayer[1][p1].setMediaTime(0L);
            a_AALPlayer[1][p1].start();
        } catch (Exception e) {
        }
    }

    public void a(int p1, int p2, boolean p3) {
        try {
            if (a_AALPlayer[0][p1] != null && a_AALPlayer[0][p1].getState() == Player.STARTED) {
                return;
            }
            this.a(p1);
            a_AALPlayer[0][p1] = Manager.createPlayer(this.getClass().getResourceAsStream("/" + this.a_ALString[p1]), "audio/midi");
            a_AALPlayer[0][p1].realize();
            a_AALPlayer[0][p1].prefetch();
            if (p3) {
                a_AALPlayer[0][p1].setLoopCount(-1);
            } else {
                a_AALPlayer[0][p1].setLoopCount(1);
            }
            a_AALPlayer[0][p1].start();
        } catch (Exception e) {
        }
    }

    public void a() {
        int v1 = 0;
        try {
            for (; v1 < a_AALPlayer[1].length; v1++) {
                if (a_AALPlayer[1][v1] != null && a_AALPlayer[1][v1].getState() != Player.CLOSED) {
                    a_AALPlayer[1][v1].stop();
                }
                for (int v2 = 0; v2 < 99
                        && (a_AALPlayer[1][v1] == null || a_AALPlayer[1][v1].getState() == Player.STARTED); v2++) {
                    Thread.sleep(1L);
                }
            }
        } catch (Exception e) {
        }
    }

    public void a(int p1) {
        int v2 = 0;
        try {
            for (; v2 < a_AALPlayer[0].length; v2++) {
                if (v2 == p1) {
                    continue;
                }

                if (a_AALPlayer[0][v2] != null && a_AALPlayer[0][v2].getState() == Player.STARTED) {
                    a_AALPlayer[0][v2].stop();
                    a_AALPlayer[0][v2].deallocate();
                    a_AALPlayer[0][v2] = null;
                }

                for (int v3 = 0; v3 < 99
                        && (a_AALPlayer[0][v2] == null || a_AALPlayer[0][v2].getState() == Player.STARTED); v3++) {
                    Thread.sleep(1L);
                }
            }
        } catch (Exception e) {
        }
    }

    public void b(int p1) {
        int v2 = 0;
        try {
            for (; v2 < a_AALPlayer[0].length; v2++) {
                if (a_AALPlayer[0][v2] != null && a_AALPlayer[0][v2].getState() == Player.STARTED) {
                    a_AALPlayer[0][v2].stop();
                    a_AALPlayer[0][v2].deallocate();
                    a_AALPlayer[0][v2] = null;
                }

                for (int v3 = 0; v3 < 99
                        && (a_AALPlayer[0][v2] == null || a_AALPlayer[0][v2].getState() == Player.STARTED); v3++) {
                    Thread.sleep(1L);
                }
            }
        } catch (Exception e) {
        }
    }

    public void b() {
        this.a();
        this.b(0);
    }

    public void a(int p1, int p2) {
        String[] v3 = new String[] { "se_damage.wav", null, null, null, null, null };
        v3[1] = p1 == 0 ? "se_sword.wav" : "se_dageki.wav";
        v3[2] = p2 == 2 ? "se_explosion.wav" : p2 == 0 ? "se_gun2.wav" : "se_gun.wav";
        v3[3] = "se_ice.wav";
        v3[4] = "se_seal.wav";
        v3[5] = "ok_se.wav";

        try {
            a_AALPlayer[0] = new Player[this.a_ALString.length];

            for (int v5 = 0; v5 < this.a_ALString.length; v5++) {
                a_AALPlayer[0][v5] = Manager.createPlayer(this.getClass().getResourceAsStream("/" + this.a_ALString[v5]), "audio/midi");
                a_AALPlayer[0][v5].realize();
                a_AALPlayer[0][v5].prefetch();
            }

            a_AALPlayer[1] = new Player[v3.length];

            for (int v6 = 0; v6 < v3.length; v6++) {
                a_AALPlayer[1][v6] = Manager.createPlayer(this.getClass().getResourceAsStream("/" + v3[v6]), "audio/x-wav");
                a_AALPlayer[1][v6].realize();
                a_AALPlayer[1][v6].prefetch();
                ((VolumeControl) a_AALPlayer[1][v6].getControl("VolumeControl")).setLevel(80);
            }
        } catch (Exception e) {
        }
    }

    public void c_v() {
        this.b();
        for (int v1 = 0; v1 < a_AALPlayer[0].length; v1++) {
            a_AALPlayer[0][v1] = null;
        }
        for (int v2 = 0; v2 < a_AALPlayer[1].length; v2++) {
            a_AALPlayer[1][v2] = null;
        }
        System.gc();
    }
}
