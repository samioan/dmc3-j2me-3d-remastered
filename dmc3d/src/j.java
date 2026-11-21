public final class j {
    private int a_i;
    private int b;
    private boolean a_z;
    private int c;

    public j() {
        this.a_i = 0;
        this.b = 0;
        this.a_z = false;
    }

    private int a_i(int p1) {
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

    public void a_v(int p1) {
        int v2 = this.a_i(p1);
        this.b = v2;
        this.a_i |= v2;
    }

    public void b(int p1) {
        int v2 = this.a_i(p1);
        this.a_i ^= v2;
    }

    public void c(int p1) {
        if (p1 == 0) {
            this.b = 0;
            this.a_i = 0;
        }
    }

    public void a_v() {
        this.a_z = false;
        this.c = this.b;
    }

    public void b_v() {
        if (this.a_z) {
            this.c = 0;
            this.b = 0;
        }
    }

    public int a_i() {
        this.a_z = true;
        return this.c;
    }

    public int b_i() {
        return this.a_i;
    }
}
