public final class j {
    private int a;
    private int b;
    // $SF: renamed from: a
    private boolean field_30;
    private int c;

    public j() {
        this.a = 0;
        this.b = 0;
        this.field_30 = false;
    }

    private int a(int p1) {
        int v2 = 0;
        switch (p1) {
            case -1:
                return 4096;
            case -2:
                return 32768;
            case -3:
                return 8192;
            case -4:
                return 16384;
            case -5:
                return 65536;
            case 48:
                return 1;
            case 49:
                return 2;
            case 50:
                return 4;
            case 51:
                return 8;
            case 52:
                return 16;
            case 53:
                return 32;
            case 54:
                return 64;
            case 55:
                return 128;
            case 56:
                return 256;
            case 57:
                return 512;
            case 42:
                return 1024;
            case 35:
                return 2048;
            case -6:
                return 131072;
            case -7:
                v2 = 262144;
            default:
                return v2;
        }
    }

    // $SF: renamed from: a
    public void method_7(int p1) {
        int v2 = this.a(p1);
        this.b = v2;
        this.a |= v2;
    }

    public void b(int p1) {
        int v2 = this.a(p1);
        this.a ^= v2;
    }

    public void c(int p1) {
        if (p1 == 0) {
            this.b = 0;
            this.a = 0;
        }
    }

    public void a() {
        this.field_30 = false;
        this.c = this.b;
    }

    public void b() {
        if (this.field_30) {
            this.c = 0;
            this.b = 0;
        }
    }

    // $SF: renamed from: a
    public int method_8() {
        this.field_30 = true;
        return this.c;
    }

    // $SF: renamed from: b
    public int method_9() {
        return this.a;
    }
}
