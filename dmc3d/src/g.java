import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public final class g {
    String a_LString;
    int a_i;
    String b_LString;
    int b_i;
    byte[] a_Ab;
    String c;

    public g() {
        this.a_LString = null;
        this.a_i = 0;
        this.b_LString = null;
        this.b_i = 0;
        this.a_Ab = new byte[4];
        this.c = "";
    }

    public void a(int p1) {
        this.a_Ab[0] = (byte) ((p1 >> 24) & 0xff);
        this.a_Ab[1] = (byte) ((p1 >> 16) & 0xff);
        this.a_Ab[2] = (byte) ((p1 >> 8) & 0xff);
        this.a_Ab[3] = (byte) (p1 & 0xff);
    }

    public void a(int p1, String p2) {
        this.a_LString = null;
        if (p1 == 0) {
            this.a_LString = "file:///ms/Other Documents/" + p2 + "/";
        } else {
            this.a_LString = "file:///mc/Other Documents/" + p2 + "/";
        }
    }

    public boolean a_z() {
        return true;
    }

    public boolean a_z(String p1) {
        return true;
    }

    public boolean a(String p1, byte[] p2) {
        return true;
    }

    public byte[] a_Ab(String p1) {
        byte[] v2 = null;
        try {
            InputStream v3 = this.getClass().getResourceAsStream("/" + p1);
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

    public boolean b(String p1) {
        return true;
    }

    public void a_v() {
        this.a_i = 0;
    }

    public int a_i() {
        return this.a_i;
    }
}
