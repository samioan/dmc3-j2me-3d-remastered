import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.game.Sprite;

public class a {
    // $SF: renamed from: a
    protected byte field_0;
    // $SF: renamed from: a
    private Image[] field_2;
    private static String[] b;
    // $SF: renamed from: a
    private Boolean[] field_3;
    // $SF: renamed from: a
    private static byte[][] field_4;
    // $SF: renamed from: a
    private short[][] field_5;
    // $SF: renamed from: a
    private long[] field_6;
    // $SF: renamed from: a
    private boolean field_7;
    // $SF: renamed from: a
    public l field_8;
    // $SF: renamed from: a
    public static int field_9;
    private static String[] c;
    // $SF: renamed from: a
    private static final String[] field_1 = new String[] { "title_font", "small", "small_sp" };

    a(l p1) {
        this.field_0 = 1;
        this.field_6 = new long[256];
        this.field_7 = false;
        this.field_8 = p1;
    }

    public void a(Graphics p1, String p2, int p3, int p4, int p5, int p6, int p7, int p8) {
        int v9 = 0;
        try {
            if (p6 == 1 || p6 == 8) {
                int v10 = a.a(p2, p7);
                if (p6 == 1) {
                    p3 = p5 / 2 - v10 / 2;
                } else if (p6 == 8) {
                    p3 -= v10;
                }
            }

            for (int v13 = 0; v13 < p2.length(); v13++) {
                char v14 = p2.charAt(v13);
                int v15 = p7;

                if (a.a(v14) && p7 != 0) {
                    v15 = p7 + 1;
                }
                int v16 = b[v15].indexOf(v14);
                if (v14 == ' ') {
                    v9 += 4;
                } else if (v16 >= 0) {
                    p1.drawRegion(
                        this.field_2[v15 + p8],
                        this.field_5[v15][v16],
                        0,
                        field_4[v15][v16],
                        this.field_2[v15 + p8].getHeight(),
                        Sprite.TRANS_NONE,
                        p3 + v9,
                        p4,
                        Graphics.LEFT | Graphics.TOP
                    );
                    v9 += field_4[v15][v16] + 1;
                }
            }
        } catch (Exception e) {
        }
    }

    private boolean a(String p1, int p2, int p3, int p4) {
        return a.a(p1, p4) >= p3 - p2;
    }

    public void b(Graphics p1, String p2, int p3, int p4, int p5, int p6, int p7, int p8) {
        if (this.a(p2, p3, p5, p7)) {
            String[] v9 = a.a(p2, p5 - p3, p7);
            for (int v10 = 0; v10 < v9.length; v10++) {
                this.a(p1, v9[v10], p3, p4 + v10 * 18, p5, p6, p7, p8);
            }
            return;
        }

        this.a(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public void a(Graphics p1, int p2, int p3, int p4, int p5, String[] p6, boolean p7, int p8, int p9) {
        int v10 = 0;
        field_9 += 2;

        if (p6 != null) {
            if (p7) {
                for (; p9 < p6.length && v10 < p5; p9++) {
                    if (p9 >= p6.length || p6[p9] == null) {
                        continue;
                    }
                    if (p6[p9].startsWith("[alt]")) {
                        this.a(p1, p6[p9].substring(5), p2 + 6, p3 + 4 + v10 * 18, p4, p8, 1, 0);
                    } else {
                        this.a(p1, p6[p9], p2 + 6, p3 + 4 + v10 * 18, p4, p8, 1, 0);
                    }
                    v10++;
                }

                return;
            }

            for (int v12 = 0; v12 < p6.length && v10 < p5; v12++) {
                if (v12 >= p6.length || p6[v12] == null) {
                    continue;
                }

                if (p6[v12].startsWith("[alt]")) {
                    this.a(p1, p6[v12].substring(5), p2 + 6, p3 + 4 + v10 * 18, p4, p8, 1, 0);
                } else if (p6[v12].startsWith("[scr]")) {
                    int v17 = a.a(p6[v12].substring(5));
                    if (v17 >= p4) {
                        p1.setClip(p2 + 6, p3 + 4 + v10 * 18, p4, 16);

                        if (field_9 > 0) {
                            p1.setClip(p2 + 6, p3 + 4 + v10 * 18, p4, 16);
                            int v18 = v17 + 24;
                            this.a(p1, p6[v12].substring(5), p2 + 6 - field_9 % v18, p3 + 4 + v10 * 18, p4, p8, 1, 0);
                            this.a(p1, p6[v12].substring(5), p2 + 6 + v18 - field_9 % v18, p3 + 4 + v10 * 18, p4, p8, 1, 0);
                        } else {
                            this.a(p1, p6[v12].substring(5), p2 + 6, p3 + 4 + v10 * 18, p4, p8, 1, 0);
                        }
                    } else {
                        this.a(p1, p6[v12].substring(5), p2 + 6, p3 + 4 + v10 * 18, p4, p8, 1, 0);
                    }
                } else {
                    this.a(p1, p6[v12], p2 + 6, p3 + 4 + v10 * 18, p4, p8, 1, 0);
                }

                v10++;
            }

            p1.setClip(0, 0, this.field_8.field_163, this.field_8.field_164);
        }
    }

    public static void a() {
        field_9 = -20;
    }

    public void b() {
        try {
            this.field_2 = new Image[6];
            b = new String[3];
            this.field_3 = new Boolean[3];
            field_4 = new byte[3][];
            this.field_5 = new short[3][];
            this.field_2[1] = Image.createImage("/" + field_1[1] + ".png");
            this.field_2[2] = Image.createImage("/" + field_1[2] + ".png");
            this.field_2[4] = this.a(1, 9868950, 0);
            this.field_2[5] = this.a(2, 9868950, 0);
            this.a(1);
            this.a(2);
        } catch (Exception e) {
        }
    }

    private Image a(int p1, int p2, int p3) {
        Image v4 = null;
        try {
            byte[] v5 = this.method_0("/" + field_1[p1] + ".png");
            int v6 = 0;

            for (int v7 = 0; v7 < v5.length; v7++) {
                if (v5[v7] == 80 && v5[v7 + 1] == 76 && v5[v7 + 2] == 84 && v5[v7 + 3] == 69) {
                    v6 = v7 + 4 + 3;
                }
            }

            if (p3 == 0) {
                v5[v6] = (byte) ((p2 >> 16) & 0xff);
                v5[v6 + 1] = (byte) ((p2 >> 8) & 0xff);
                v5[v6 + 2] = (byte) (p2 & 0xff);
            } else {
                int v10 = this.a(v5, v6 - 8 - 3);
                for (int v11 = v6; v11 < v6 + (v10 - 3); v11++) {
                    byte v13 = v5[v11];
                    int v15;

                    if (v13 > 0) {
                        byte v16 = (byte) (v13 - p3);
                        v15 = v16 >= 0 ? v16 : 0;
                    } else {
                        byte v14 = (byte) (v13 - p3);
                        v15 = v14 >= -128 ? (int) v14 : v14 + 256;
                    }

                    v5[v11] = (byte) v15;
                }
            }

            this.method_1(v5, v6 - 8 - 3);
            v4 = Image.createImage(v5, 0, v5.length);
        } catch (Exception e) {
        }

        return v4;
    }

    private void a(int p1) {
        DataInputStream v3;
        try {
            InputStream v2 = this.getClass().getResourceAsStream("/" + field_1[p1] + ".bmf");
            v3 = new DataInputStream(v2);
            this.field_3[p1] = new Boolean(v3.readBoolean());
            b[p1] = v3.readUTF();
            int v4 = b[p1].length();
            field_4[p1] = new byte[v4];
            this.field_5[p1] = new short[v4];
            short v5 = 0;
            for (int v6 = 0; v6 < v4; v6++) {
                field_4[p1][v6] = v3.readByte();
                this.field_5[p1][v6] = v5;
                v5 += field_4[p1][v6];
            }
        } catch (Exception e) {
            return;
        }

        try {
            v3.close();
        } catch (IOException e2) {
        } catch (Exception e3) {
        }
    }

    public static void a(Graphics p0, int p1, int p2, int p3, int p4, int p5) {
        try {
            p0.setColor(p5);

            int v6 = 1;
            int v7 = 3;

            if (p3 == 0) {
                for (int v10 = 0; v10 < p4; v10++) {
                    p0.fillRect(p1 + v7, p2 + v10, v6, 1);
                    v6 += 2;
                    v7--;
                }
            } else if (p3 == 1) {
                for (; p4 > 0; p4--) {
                    p0.fillRect(p1 + v7, p2 + p4, v6, 1);
                    v6 += 2;
                    v7--;
                }
            } else if (p3 == 2) {
                for (int v16 = 0; v16 < p4; v16++) {
                    p0.fillRect(p1 + v16, p2 + v7 - 3, 1, v6);
                    v6 += 2;
                    v7--;
                }
            } else if (p3 == 3) {
                for (; p4 > 0; p4--) {
                    p0.fillRect(p1 + p4, p2 + v7 - 3, 1, v6);
                    v6 += 2;
                    v7--;
                }
            }
        } catch (Exception e) {
        }
    }

    public static int a(String p0) {
        return a.a(p0, 1);
    }

    public static int a(String p0, int p1) {
        int v2 = 0;
        int v4 = 0;

        try {
            for (; v4 < p0.length(); v4++) {
                char v7 = p0.charAt(v4);
                if (v7 == ' ' || v7 == '\240') {
                    v2 += 4;
                } else if (a.a(v7) && p1 != 0) {
                    v2 += field_4[p1 + 1][b[p1 + 1].indexOf(v7)] + 1;
                } else {
                    v2 += field_4[p1][b[p1].indexOf(v7)] + 1;
                }
            }

            v2--;
        } catch (Exception e) {
        }

        return v2;
    }

    public static final String[] a(String p0, int p1, int p2) {
        String[] v3 = null;
        try {
            if (p0 == null || p0.equals("")) {
                return null;
            }
            c = new String[64];

            int v6 = 0;
            int v7 = 0;
            int v8 = 0;

            for (int v9 = 0; v9 < p0.length(); v9++) {
                if (p0.charAt(v9) != ' ' && p0.charAt(v9) != '\n' && p0.charAt(v9) != '$') {
                    continue;
                }

                if (p0.charAt(v9) == '\n' || p0.charAt(v9) == '$') {
                    if (a.a(p0.substring(v7, v9), p2) >= p1) {
                        c[v8++] = p0.substring(v7, v6);
                        v7 = v6 + 1;
                    }

                    c[v8++] = p0.substring(v7, v9);
                    v6 = v9;
                    v7 = v9 + 1;
                } else {
                    if (a.a(p0.substring(v7, v9), p2) >= p1) {
                        c[v8++] = p0.substring(v7, v6);
                        v7 = v6 + 1;
                    }

                    v6 = v9;
                }
            }

            if (a.a(p0.substring(v7, p0.length() - 1), p2) >= p1) {
                c[v8++] = p0.substring(v7, v6);
                v7 = v6 + 1;
            }

            c[v8++] = p0.substring(v7);
            v3 = new String[v8];
            System.arraycopy(c, 0, v3, 0, v3.length);
        } catch (Exception e) {
        }

        return v3;
    }

    public static final String[] a(String[] p0, int p1, int p2) {
        String v3 = "";
        for (int v4 = 0; v4 < p0.length; v4++) {
            if (!p0[v4].equals("")) {
                v3 = v3 + p0[v4] + (v4 == p0.length - 1 ? "" : "\n");
            }
        }

        return a.a(v3, p1, p2);
    }

    private static boolean a(char p0) {
        return (p0 < '0' || p0 > '9') && (p0 < 'A' || p0 > 'Z') && (p0 < 'a' || p0 > 'z');
    }

    // $SF: renamed from: a
    private byte[] method_0(String p1) {
        byte[] v2 = null;
        try {
            InputStream v3 = this.getClass().getResourceAsStream(p1);
            ByteArrayOutputStream v4 = new ByteArrayOutputStream();
            int v6 = v3.read();

            while (v6 >= 0) {
                v4.write(v6);
                v6 = v3.read();
            }

            v2 = v4.toByteArray();
        } catch (Exception e) {
        }

        return v2;
    }

    private int a(byte[] p1, int p2) {
        byte[] v3 = new byte[4];
        for (int v4 = 0; v4 < 4; v4++) {
            v3[v4] = p1[p2 + v4];
        }
        return this.a(v3);
    }

    // $SF: renamed from: a
    private void method_1(byte[] p1, int p2) {
        try {
            byte[] v3 = new byte[4];
            for (int v4 = 0; v4 < 4; v4++) {
                v3[v4] = p1[p2 + v4];
            }

            int v5 = this.a(v3) / 3;
            byte[] v6 = this.a(p1, p2 + 4, p2 + 8 + v5 * 3);

            for (int v7 = 0; v7 < 4; v7++) {
                p1[p2 + 8 + v5 * 3 + v7] = v6[v7];
            }
        } catch (Exception e) {
        }
    }

    private void c() {
        for (int v1 = 0; v1 < 256; v1++) {
            long v2 = v1;
            for (int v3 = 0; v3 < 8; v3++) {
                v2 = (v2 & 1L) == 0L ? v2 >> 1 : 0xedb88320L ^ (v2 >> 1);
            }
            this.field_6[v1] = v2;
        }

        this.field_7 = true;
    }

    private long a(long p1, byte[] p3, int p4, int p5) {
        if (!this.field_7) {
            this.c();
        }
        for (; p4 < p5; p4++) {
            p1 = this.field_6[(int) ((p1 ^ p3[p4]) & 0xffL)] ^ (p1 >> 8);
        }
        return p1;
    }

    private byte[] a(byte[] p1, int p2, int p3) {
        long v4 = this.a(4294967295L, p1, p2, p3) ^ 0xffffffffL;
        byte[] v5 = new byte[] { 0, 0, 0, (byte) v4 };

        v5[2] = (byte) (v4 >> 8);
        v5[1] = (byte) (v4 >> 16);
        v5[0] = (byte) (v4 >> 24);
        return v5;
    }

    public int a(byte[] p1) {
        int v2 = 0;
        for (int v3 = 0; v3 < 4; v3++) {
            v2 += (p1[v3] & 0xff) << ((3 - v3) * 8);
        }
        return v2;
    }
}
