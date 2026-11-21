import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

class b extends InputStream {
    private byte[] a_Ab;
    private int[] a_Ai;
    private int[] b_Ai;
    private String[] a_ALString;
    private int[] c_Ai;
    private int[] l;
    private int[] m;
    private int[] n;
    private int[] o;
    private int[] p;
    private int[] q;
    private int a_i;
    private int b_i;
    private int c_i;
    private int d_i;
    private byte[] c_Ab;
    private int e_i;
    private int f_i;
    private boolean a_z;
    private boolean b_z;
    private int g_i;
    private int h_i;
    private byte[] d_Ab;
    private static final int[] d_Ai = new int[] { 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 0 };
    private static final int[] e_Ai = new int[] { 0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10, 11, 11, 12, 12, 13, 13 };
    private static final int[] f_Ai = new int[] {
        3, 4, 5, 6, 7, 8, 9, 10, 11, 13, 15, 17, 19, 23, 27, 31, 35, 43, 51, 59, 67, 83, 99, 115, 131, 163, 195, 227, 258
    };
    private static final int[] g_Ai = new int[] {
        1, 2, 3, 4, 5, 7, 9, 13, 17, 25, 33, 49, 65, 97, 129, 193, 257, 385, 513, 769, 1025, 1537, 2049, 3073, 4097, 6145,
        8193, 12289, 16385, 24577
    };
    private static final byte[] b_Ab = new byte[] { 16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15 };
    private static int[] h_Ai = new int[288];
    private static int[] i = new int[17];
    private static int[] j = new int[32];
    private static final int[] k = new int[] { 0, 0, 0, 0, 0, 32 };

    static {
        int[] v0 = new int[288];
        int v1;

        for (v1 = 0; v1 < 144; v1++) {
            v0[v1] = 8;
        }
        for (; v1 < 256; v1++) {
            v0[v1] = 9;
        }
        for (; v1 < 280; v1++) {
            v0[v1] = 7;
        }
        for (; v1 < 288; v1++) {
            v0[v1] = 8;
        }
        b.a(v0, 16, h_Ai, i, null);
        for (int v5 = 0; v5 < 32; v5++) {
            j[v5] = v5;
        }
    }

    b() {
        this.e_i = 0;
        this.f_i = 0;
    }

    b(byte[] p1) {
        this.e_i = 0;
        this.f_i = 0;
        this.a_Ab = p1;
        this.a_v();
    }

    String[] a_ALString() {
        return this.a_ALString;
    }

    int a_i(String p1) {
        for (int v2 = 0; v2 < this.a_ALString.length; v2++) {
            if (this.a_ALString[v2].equals(p1)) {
                return this.b_Ai[v2];
            }
        }

        return -1;
    }

    public InputStream a_LInputStream(String p1) throws IOException {
        for (int v2 = 0; v2 < this.a_ALString.length; v2++) {
            if (!this.a_ALString[v2].equals(p1)) {
                continue;
            }
            int v3 = this.c_Ai[v2];
            if ((0xff & this.a_Ab[v3]) != 80
                    || (0xff & this.a_Ab[v3 + 1]) != 75
                    || (0xff & this.a_Ab[v3 + 2]) != 3
                    || (0xff & this.a_Ab[v3 + 3]) != 4) {
                throw new IOException("Bad local file header signature in ZIP format.");
            }

            byte v4 = this.a_Ab[v3 + 8];
            byte v5 = this.a_Ab[v3 + 9];
            int v6 = v3 + 30 + (0xff & this.a_Ab[v3 + 26]) + ((0xff & this.a_Ab[v3 + 27]) << 8) + (0xff & this.a_Ab[v3 + 28]) + ((0xff & this.a_Ab[v3 + 29]) << 8);

            if ((0xff & v4) + ((0xff & v5) << 8) == 0) {
                return new ByteArrayInputStream(this.a_Ab, v6, this.a_Ai[v2]);
            }
            return new b(this.a_Ab, v6, this.a_Ai[v2]);
        }

        return null;
    }

    private void a_v() {
        int v2 = this.a_Ab.length >= 65557 ? this.a_Ab.length - 65557 + 1 : 0;
        int v3;

        while (true) {
            if ((0xff & this.a_Ab[v2]) != 80
                    || (0xff & this.a_Ab[v2 + 1]) != 75
                    || (0xff & this.a_Ab[v2 + 2]) != 5
                    || (0xff & this.a_Ab[v2 + 3]) != 6) {
                v2++;
                continue;
            }

            v3 = (0xff & this.a_Ab[v2 + 16]) + ((0xff & this.a_Ab[v2 + 17]) << 8) + ((0xff & this.a_Ab[v2 + 18]) << 16) + ((0xff & this.a_Ab[v2 + 19]) << 24);

            if ((0xff & this.a_Ab[v3]) != 80
                    || (0xff & this.a_Ab[v3 + 1]) != 75
                    || (0xff & this.a_Ab[v3 + 2]) != 1
                    || (0xff & this.a_Ab[v3 + 3]) != 2) {
                v2++;
                continue;
            }

            if (this.a_Ab[v2 + 4] == this.a_Ab[v2 + 6]
                    && this.a_Ab[v2 + 5] == this.a_Ab[v2 + 7]
                    && this.a_Ab[v2 + 8] == this.a_Ab[v2 + 10]
                    && this.a_Ab[v2 + 9] == this.a_Ab[v2 + 11]) {
                break;
            }
        }

        int v4 = (0xff & this.a_Ab[v2 + 8]) + ((0xff & this.a_Ab[v2 + 9]) << 8);
        this.a_Ai = new int[v4];
        this.b_Ai = new int[v4];
        this.a_ALString = new String[v4];
        this.c_Ai = new int[v4];

        for (int v6 = 0; v6 < v4; v6++) {
            if ((0xff & this.a_Ab[v3]) != 80
                    || (0xff & this.a_Ab[v3 + 1]) != 75
                    || (0xff & this.a_Ab[v3 + 2]) != 1
                    || (0xff & this.a_Ab[v3 + 3]) != 2) {
                throw new IllegalArgumentException("Bad signature in ZIP format.");
            }

            int v7 = v3 + 10;
            int v8 = (0xff & this.a_Ab[v7]) + ((0xff & this.a_Ab[v7 + 1]) << 8);

            if (v8 != 0 && v8 != 8) {
                throw new IllegalArgumentException("Not acceptable ZIP data.");
            }
            int v9 = v7 + 10;
            this.a_Ai[v6] = (0xff & this.a_Ab[v9]) + ((0xff & this.a_Ab[v9 + 1]) << 8) + ((0xff & this.a_Ab[v9 + 2]) << 16) + ((0xff & this.a_Ab[v9 + 3]) << 24);
            int v10 = v9 + 4;
            this.b_Ai[v6] = (0xff & this.a_Ab[v10]) + ((0xff & this.a_Ab[v10 + 1]) << 8) + ((0xff & this.a_Ab[v10 + 2]) << 16) + ((0xff & this.a_Ab[v10 + 3]) << 24);

            int v11 = v10 + 4;
            int v12 = (0xff & this.a_Ab[v11]) + ((0xff & this.a_Ab[v11 + 1]) << 8);
            int v13 = v11 + 2;
            int v14 = (0xff & this.a_Ab[v13]) + ((0xff & this.a_Ab[v13 + 1]) << 8);
            int v15 = v13 + 2;
            int v16 = (0xff & this.a_Ab[v15]) + ((0xff & this.a_Ab[v15 + 1]) << 8);
            int v17 = v15 + 10;

            this.c_Ai[v6] = (0xff & this.a_Ab[v17]) + ((0xff & this.a_Ab[v17 + 1]) << 8) + ((0xff & this.a_Ab[v17 + 2]) << 16) + ((0xff & this.a_Ab[v17 + 3]) << 24);

            int v18 = v17 + 4;
            byte[] v19 = new byte[v12];

            for (int v20 = 0; v20 < v12; v20++) {
                v19[v20] = this.a_Ab[v20 + v18];
            }
            this.a_ALString[v6] = new String(v19);
            v3 = v18 + v12 + v14 + v16;
        }
    }

    private b(byte[] p1, int p2, int p3) {
        this.e_i = 0;
        this.f_i = 0;
        this.a_Ab = p1;
        this.a_i = p2;
        this.b_i = p2 + p3;
        this.b_z = true;
        this.c_Ab = new byte[32768];
        this.n = new int[1];
        this.p = new int[1];
        this.d_Ab = new byte[1];
    }

    public int read() throws IOException {
        return this.read(this.d_Ab, 0, 1) == -1 ? -1 : 0xff & this.d_Ab[0];
    }

    public int read(byte[] p1, int p2, int p3) throws IOException {
        int v4 = p2 + p3;
        int v6 = 0;

        while (true) {
            System.gc();

            if (this.f_i < this.e_i) {
                if (this.e_i - this.f_i > 32768) {
                    throw new IOException("Error ???");
                }

                if ((this.f_i & 0x7fff) >= (this.e_i & 0x7fff)) {
                    int v11 = 32768 - (this.f_i & 0x7fff);
                    if (v11 > v4 - p2) {
                        v11 = v4 - p2;
                    }
                    System.arraycopy(this.c_Ab, this.f_i & 0x7fff, p1, p2, v11);
                    this.f_i += v11;
                    p2 += v11;
                    v6 += v11;
                }

                int v13 = p2 < v4 ? v4 - p2 >= this.e_i - this.f_i ? this.e_i - this.f_i : v4 - p2 : 0;
                System.arraycopy(this.c_Ab, this.f_i & 0x7fff, p1, p2, v13);
                this.f_i += v13;
                p2 += v13;
                v6 += v13;
            }

            if (p2 == v4) {
                break;
            }

            if (this.b_z) {
                if (this.a_z) {
                    if (v6 > 0) {
                        break;
                    }
                    return -1;
                }

                this.b_z = false;
                this.a(1);
                this.a_z = (this.c_i & 1) != 0;
                this.c_i >>>= 1;
                this.d_i--;
                this.a(2);
                this.g_i = 3 & this.c_i;
                this.c_i >>>= 2;
                this.d_i -= 2;

                if (this.g_i == 0) {
                    this.c_i >>>= this.d_i;
                    this.d_i = 0;
                    int v16 = (0xff & this.a_Ab[this.a_i]) + ((0xff & this.a_Ab[this.a_i + 1]) << 8);
                    if (v16 != (0xffff & ~((0xff & this.a_Ab[this.a_i + 2]) + ((0xff & this.a_Ab[this.a_i + 3]) << 8)))) {
                        throw new IOException("Illegal Stored block.");
                    }
                    this.a_i += 4;
                    this.h_i = this.a_i + v16;
                } else if (this.g_i == 2) {
                    this.a(5);
                    int v17 = (0x1f & this.c_i) + 257;
                    this.c_i >>>= 5;
                    this.d_i -= 5;
                    this.a(5);
                    int v18 = (0x1f & this.c_i) + 1;
                    this.c_i >>>= 5;
                    this.d_i -= 5;
                    this.a(4);
                    int v19 = (0xf & this.c_i) + 4;
                    this.c_i >>>= 4;
                    this.d_i -= 4;
                    int[] v20 = new int[19];
                    for (int v21 = 0; v21 < v19; v21++) {
                        this.a(3);
                        v20[b_Ab[v21]] = 7 & this.c_i;
                        this.c_i >>>= 3;
                        this.d_i -= 3;
                    }

                    int[] v22 = new int[19];
                    int[] v23 = new int[9];
                    int[] v24 = new int[1];

                    b.a(v20, 8, v22, v23, v24);

                    int[] v25 = new int[v17 + v18];
                    int v26 = 0;
                    int v27 = 0;

                    while (v27 < v17 + v18) {
                        int v30 = 0;
                        int v31 = 0;

                        do {
                            v30++;
                            this.a(1);
                            v31 = (v31 << 1) | (this.c_i & 1);
                            this.c_i >>>= 1;
                            this.d_i--;
                            if (v23[v30] > v31) {
                                break;
                            }
                        } while (v30 < v24[0]);

                        int v34;
                        for (v34 = 0; v34 < v22.length && v22[v34] != v31; v34++) {
                        }
                        if (v34 == v22.length) {
                            throw new IOException("No code found.");
                        }

                        if (v34 < 16) {
                            v25[v27++] = v34;
                            v26 = v34;
                            continue;
                        }

                        if (v34 == 16) {
                            this.a(2);
                            int v37 = 3 + (3 & this.c_i);
                            this.c_i >>>= 2;
                            this.d_i -= 2;
                            while (v37-- > 0) {
                                v25[v27++] = v26;
                            }
                            continue;
                        }

                        if (v34 == 17) {
                            this.a(3);
                            int v40 = 3 + (7 & this.c_i);
                            this.c_i >>>= 3;
                            this.d_i -= 3;
                            while (v40-- > 0) {
                                v25[v27++] = 0;
                            }
                            v26 = 0;
                            continue;
                        }

                        if (v34 == 18) {
                            this.a(7);
                            int v44 = 11 + (0x7f & this.c_i);
                            this.c_i >>>= 7;
                            this.d_i -= 7;
                            while (v44-- > 0) {
                                v25[v27++] = 0;
                            }
                            v26 = 0;
                        } else {
                            throw new IOException("Error ???");
                        }
                    }

                    this.l = new int[287];
                    this.o = new int[17];
                    int[] v28 = new int[v17];
                    System.arraycopy(v25, 0, v28, 0, v17);
                    b.a(v28, 16, this.l, this.o, this.n);
                    this.m = new int[32];
                    this.q = new int[33];
                    int[] v29 = new int[v18];
                    System.arraycopy(v25, v17, v29, 0, v18);
                    b.a(v29, 16, this.m, this.q, this.p);
                } else if (this.g_i == 3) {
                    throw new IOException("Error in compressed data.");
                }
            }

            if (this.g_i == 0) {
                int v14 = this.h_i - this.a_i >= v4 - p2 ? v4 - p2 : this.h_i - this.a_i;
                System.arraycopy(this.a_Ab, this.a_i, p1, p2, v14);
                this.a_i += v14;
                p2 += v14;
                v6 += v14;
                continue;
            }

            if (this.g_i == 1) {
                this.a(h_Ai, j, i, k, 16, 5);
                continue;
            }

            if (this.g_i == 2) {
                this.a(this.l, this.m, this.o, this.q, this.n[0], this.p[0]);
            } else {
                throw new IOException("Error in compressed data.");
            }
        }

        return v6;
    }

    public void close() {
        this.a_Ab = null;
        this.c_Ai = null;
        this.b_Ai = null;
        this.a_Ai = null;
        this.a_ALString = null;
        j = null;
        i = null;
        h_Ai = null;
        this.q = null;
        this.p = null;
        this.o = null;
        this.n = null;
        this.m = null;
        this.l = null;
        this.d_Ab = null;
        this.c_Ab = null;
    }

    private void a(int p1) throws EOFException {
        while (this.d_i < p1) {
            if (this.a_i >= this.b_i) {
                throw new EOFException("End of archive.");
            }
            this.c_i |= ((0xff & this.a_Ab[this.a_i++]) << this.d_i);
            this.d_i += 8;
        }
    }

    private void a(int[] p1, int[] p2, int[] p3, int[] p4, int p5, int p6) throws IOException {
        while (this.e_i - this.f_i < 512) {
            int v7 = 0;
            int v8 = 0;

            do {
                v7++;
                this.a(1);
                v8 = (v8 << 1) | (this.c_i & 1);
                this.c_i >>>= 1;
                this.d_i--;
                if (p3[v7] > v8) {
                    break;
                }
            } while (v7 < p5);

            int v11;
            for (v11 = 0; v11 < p1.length && p1[v11] != v8; v11++) {
            }

            if (v11 < 256) {
                this.c_Ab[this.e_i++ & 0x7fff] = (byte) (0xff & v11);
                continue;
            }

            if (v11 == 256) {
                this.b_z = true;
                return;
            }

            if (v11 >= 257 && v11 <= 285) {
                int v12 = v11 - 257;
                int v13 = d_Ai[v12];

                this.a(v13);
                int v14 = f_Ai[v12] + (((1 << v13) - 1) & this.c_i);
                this.c_i >>>= v13;
                this.d_i -= v13;

                int v15 = 0;
                int v16 = 0;

                do {
                    v15++;
                    this.a(1);
                    v16 = (v16 << 1) | (this.c_i & 1);
                    this.c_i >>>= 1;
                    this.d_i--;
                    if (p4[v15] > v16) {
                        break;
                    }
                } while (v15 < p6);

                int v19;
                for (v19 = 0; v19 < p2.length && p2[v19] != v16; v19++) {
                }
                int v20 = e_Ai[v19];
                this.a(v20);
                int v21 = g_Ai[v19] + (((1 << v20) - 1) & this.c_i);
                this.c_i >>>= v20;
                this.d_i -= v20;
                int v22 = this.e_i + v14;
                while (this.e_i < v22) {
                    this.c_Ab[this.e_i & 0x7fff] = this.c_Ab[(this.e_i - v21) & 0x7fff];
                    this.e_i++;
                }
            } else {
                throw new IOException("Illegal code.");
            }
        }
    }

    private static void a(int[] p0, int p1, int[] p2, int[] p3, int[] p4) {
        int[] v5 = new int[p1 + 1];
        for (int v7 = p0.length - 1; v7 >= 0; v7--) {
            v5[p0[v7]]++;
        }
        if (v5[0] == p0.length) {
            return;
        }
        v5[0] = 0;
        int v8 = 0;
        for (int v9 = 1; v9 <= p1; v9++) {
            v8 = (v8 + v5[v9 - 1]) << 1;
            p3[v9] = v8;
        }

        if (p4 != null) {
            for (; p1 > 0 && v5[p1] <= 0; p1--) {
            }
            p4[0] = p1;
        }

        int v11 = p0.length - 1;
        for (int v12 = 0; v12 <= v11; v12++) {
            int v14 = p0[v12];
            if (v14 != 0) {
                p2[v12] = p3[v14];
                p3[v14]++;
            } else {
                p2[v12] = -1;
            }
        }
    }
}
