public class e {
    public e() {
    }

    public static void a(int[] p0, int p1, int p2, int p3) {
        int v4 = p0.length;
        for (int v5 = 0; v5 < v4; v5++) {
            int v6 = 0;
            int v7 = p0[v5] & 0xffffff;

            if (p2 != v7) {
                if (p3 == v7) {
                    v6 = 255;
                } else if (p1 > 0) {
                    v6 = p1;
                }
            }

            p0[v5] = v7 + (v6 << 24);
        }
    }

    public static void a(int[] p0, int p1) {
        e.a(p0, p1, -1, -1);
    }
}
