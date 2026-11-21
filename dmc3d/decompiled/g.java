import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public final class g {
    String a;
    // $SF: renamed from: a
    int field_15;
    String b;
    // $SF: renamed from: b
    int field_16;
    // $SF: renamed from: a
    byte[] field_17;
    String c;

    public g() {
        this.a = null;
        this.field_15 = 0;
        this.b = null;
        this.field_16 = 0;
        this.field_17 = new byte[4];
        this.c = "";
    }

    public void a(int p1) {
        this.field_17[0] = (byte) ((p1 >> 24) & 0xff);
        this.field_17[1] = (byte) ((p1 >> 16) & 0xff);
        this.field_17[2] = (byte) ((p1 >> 8) & 0xff);
        this.field_17[3] = (byte) (p1 & 0xff);
    }

    public void a(int p1, String p2) {
        this.a = null;
        if (p1 == 0) {
            this.a = "file:///ms/Other Documents/" + p2 + "/";
        } else {
            this.a = "file:///mc/Other Documents/" + p2 + "/";
        }
    }

    public boolean a() {
        return true;
    }

    public boolean a(String p1) {
        return true;
    }

    public boolean a(String p1, byte[] p2) {
        return true;
    }

    // $SF: renamed from: a
    public byte[] method_4(String p1) {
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

    // $SF: renamed from: a
    public void method_5() {
        this.field_15 = 0;
    }

    // $SF: renamed from: a
    public int method_6() {
        return this.field_15;
    }
}
