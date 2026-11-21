import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

class b extends InputStream {
    private byte[] a;
    // $SF: renamed from: a
    private int[] field_35;
    // $SF: renamed from: b
    private int[] field_36;
    // $SF: renamed from: a
    private String[] field_37;
    private int[] c;
    private int[] l;
    private int[] m;
    private int[] n;
    private int[] o;
    private int[] p;
    private int[] q;
    // $SF: renamed from: a
    private int field_39;
    // $SF: renamed from: b
    private int field_40;
    // $SF: renamed from: c
    private int field_41;
    // $SF: renamed from: d
    private int field_42;
    // $SF: renamed from: c
    private byte[] field_43;
    // $SF: renamed from: e
    private int field_44;
    // $SF: renamed from: f
    private int field_45;
    // $SF: renamed from: a
    private boolean field_46;
    // $SF: renamed from: b
    private boolean field_47;
    // $SF: renamed from: g
    private int field_48;
    // $SF: renamed from: h
    private int field_49;
    // $SF: renamed from: d
    private byte[] field_50;
    private static final int[] d = new int[] { 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 0 };
    private static final int[] e = new int[] { 0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10, 11, 11, 12, 12, 13, 13 };
    private static final int[] f = new int[] {
        3, 4, 5, 6, 7, 8, 9, 10, 11, 13, 15, 17, 19, 23, 27, 31, 35, 43, 51, 59, 67, 83, 99, 115, 131, 163, 195, 227, 258
    };
    private static final int[] g = new int[] {
        1, 2, 3, 4, 5, 7, 9, 13, 17, 25, 33, 49, 65, 97, 129, 193, 257, 385, 513, 769, 1025, 1537, 2049, 3073, 4097, 6145,
        8193, 12289, 16385, 24577
    };
    // $SF: renamed from: b
    private static final byte[] field_38 = new byte[] { 16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15 };
    private static int[] h = new int[288];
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
        b.a(v0, 16, h, i, null);
        for (int v5 = 0; v5 < 32; v5++) {
            j[v5] = v5;
        }
    }

    b() {
        this.field_44 = 0;
        this.field_45 = 0;
    }

    b(byte[] p1) {
        this.field_44 = 0;
        this.field_45 = 0;
        this.a = p1;
        this.method_3();
    }

    String[] a() {
        return this.field_37;
    }

    int a(String p1) {
        for (int v2 = 0; v2 < this.field_37.length; v2++) {
            if (this.field_37[v2].equals(p1)) {
                return this.field_36[v2];
            }
        }

        return -1;
    }

    // $SF: renamed from: a
    public InputStream method_2(String p1) throws IOException {
        for (int v2 = 0; v2 < this.field_37.length; v2++) {
            if (!this.field_37[v2].equals(p1)) {
                continue;
            }
            int v3 = this.c[v2];
            if ((0xff & this.a[v3]) != 80
                    || (0xff & this.a[v3 + 1]) != 75
                    || (0xff & this.a[v3 + 2]) != 3
                    || (0xff & this.a[v3 + 3]) != 4) {
                throw new IOException("Bad local file header signature in ZIP format.");
            }

            byte v4 = this.a[v3 + 8];
            byte v5 = this.a[v3 + 9];
            int v6 = v3 + 30 + (0xff & this.a[v3 + 26]) + ((0xff & this.a[v3 + 27]) << 8) + (0xff & this.a[v3 + 28]) + ((0xff & this.a[v3 + 29]) << 8);

            if ((0xff & v4) + ((0xff & v5) << 8) == 0) {
                return new ByteArrayInputStream(this.a, v6, this.field_35[v2]);
            }
            return new b(this.a, v6, this.field_35[v2]);
        }

        return null;
    }

    // $SF: renamed from: a
    private void method_3() {
        int v2 = this.a.length >= 65557 ? this.a.length - 65557 + 1 : 0;
        int v3;

        while (true) {
            if ((0xff & this.a[v2]) != 80
                    || (0xff & this.a[v2 + 1]) != 75
                    || (0xff & this.a[v2 + 2]) != 5
                    || (0xff & this.a[v2 + 3]) != 6) {
                v2++;
                continue;
            }

            v3 = (0xff & this.a[v2 + 16]) + ((0xff & this.a[v2 + 17]) << 8) + ((0xff & this.a[v2 + 18]) << 16) + ((0xff & this.a[v2 + 19]) << 24);

            if ((0xff & this.a[v3]) != 80
                    || (0xff & this.a[v3 + 1]) != 75
                    || (0xff & this.a[v3 + 2]) != 1
                    || (0xff & this.a[v3 + 3]) != 2) {
                v2++;
                continue;
            }

            if (this.a[v2 + 4] == this.a[v2 + 6]
                    && this.a[v2 + 5] == this.a[v2 + 7]
                    && this.a[v2 + 8] == this.a[v2 + 10]
                    && this.a[v2 + 9] == this.a[v2 + 11]) {
                break;
            }
        }

        int v4 = (0xff & this.a[v2 + 8]) + ((0xff & this.a[v2 + 9]) << 8);
        this.field_35 = new int[v4];
        this.field_36 = new int[v4];
        this.field_37 = new String[v4];
        this.c = new int[v4];

        for (int v6 = 0; v6 < v4; v6++) {
            if ((0xff & this.a[v3]) != 80
                    || (0xff & this.a[v3 + 1]) != 75
                    || (0xff & this.a[v3 + 2]) != 1
                    || (0xff & this.a[v3 + 3]) != 2) {
                throw new IllegalArgumentException("Bad signature in ZIP format.");
            }

            int v7 = v3 + 10;
            int v8 = (0xff & this.a[v7]) + ((0xff & this.a[v7 + 1]) << 8);

            if (v8 != 0 && v8 != 8) {
                throw new IllegalArgumentException("Not acceptable ZIP data.");
            }
            int v9 = v7 + 10;
            this.field_35[v6] = (0xff & this.a[v9]) + ((0xff & this.a[v9 + 1]) << 8) + ((0xff & this.a[v9 + 2]) << 16) + ((0xff & this.a[v9 + 3]) << 24);
            int v10 = v9 + 4;
            this.field_36[v6] = (0xff & this.a[v10]) + ((0xff & this.a[v10 + 1]) << 8) + ((0xff & this.a[v10 + 2]) << 16) + ((0xff & this.a[v10 + 3]) << 24);

            int v11 = v10 + 4;
            int v12 = (0xff & this.a[v11]) + ((0xff & this.a[v11 + 1]) << 8);
            int v13 = v11 + 2;
            int v14 = (0xff & this.a[v13]) + ((0xff & this.a[v13 + 1]) << 8);
            int v15 = v13 + 2;
            int v16 = (0xff & this.a[v15]) + ((0xff & this.a[v15 + 1]) << 8);
            int v17 = v15 + 10;

            this.c[v6] = (0xff & this.a[v17]) + ((0xff & this.a[v17 + 1]) << 8) + ((0xff & this.a[v17 + 2]) << 16) + ((0xff & this.a[v17 + 3]) << 24);

            int v18 = v17 + 4;
            byte[] v19 = new byte[v12];

            for (int v20 = 0; v20 < v12; v20++) {
                v19[v20] = this.a[v20 + v18];
            }
            this.field_37[v6] = new String(v19);
            v3 = v18 + v12 + v14 + v16;
        }
    }

    private b(byte[] p1, int p2, int p3) {
        this.field_44 = 0;
        this.field_45 = 0;
        this.a = p1;
        this.field_39 = p2;
        this.field_40 = p2 + p3;
        this.field_47 = true;
        this.field_43 = new byte[32768];
        this.n = new int[1];
        this.p = new int[1];
        this.field_50 = new byte[1];
    }

    public int read() throws IOException {
        return this.read(this.field_50, 0, 1) == -1 ? -1 : 0xff & this.field_50[0];
    }

    public int read(byte[] p1, int p2, int p3) throws IOException {
        int v4 = p2 + p3;
        int v6 = 0;

        while (true) {
            System.gc();

            if (this.field_45 < this.field_44) {
                if (this.field_44 - this.field_45 > 32768) {
                    throw new IOException("Error ???");
                }

                if ((this.field_45 & 0x7fff) >= (this.field_44 & 0x7fff)) {
                    int v11 = 32768 - (this.field_45 & 0x7fff);
                    if (v11 > v4 - p2) {
                        v11 = v4 - p2;
                    }
                    System.arraycopy(this.field_43, this.field_45 & 0x7fff, p1, p2, v11);
                    this.field_45 += v11;
                    p2 += v11;
                    v6 += v11;
                }

                int v13 = p2 < v4
                    ? v4 - p2 >= this.field_44 - this.field_45 ? this.field_44 - this.field_45 : v4 - p2
                    : 0;
                System.arraycopy(this.field_43, this.field_45 & 0x7fff, p1, p2, v13);
                this.field_45 += v13;
                p2 += v13;
                v6 += v13;
            }

            if (p2 == v4) {
                break;
            }

            if (this.field_47) {
                if (this.field_46) {
                    if (v6 > 0) {
                        break;
                    }
                    return -1;
                }

                this.field_47 = false;
                this.a(1);
                this.field_46 = (this.field_41 & 1) != 0;
                this.field_41 >>>= 1;
                this.field_42--;
                this.a(2);
                this.field_48 = 3 & this.field_41;
                this.field_41 >>>= 2;
                this.field_42 -= 2;

                if (this.field_48 == 0) {
                    this.field_41 >>>= this.field_42;
                    this.field_42 = 0;
                    int v16 = (0xff & this.a[this.field_39]) + ((0xff & this.a[this.field_39 + 1]) << 8);
                    if (v16 != (0xffff & ~((0xff & this.a[this.field_39 + 2]) + ((0xff & this.a[this.field_39 + 3]) << 8)))) {
                        throw new IOException("Illegal Stored block.");
                    }
                    this.field_39 += 4;
                    this.field_49 = this.field_39 + v16;
                } else if (this.field_48 == 2) {
                    this.a(5);
                    int v17 = (0x1f & this.field_41) + 257;
                    this.field_41 >>>= 5;
                    this.field_42 -= 5;
                    this.a(5);
                    int v18 = (0x1f & this.field_41) + 1;
                    this.field_41 >>>= 5;
                    this.field_42 -= 5;
                    this.a(4);
                    int v19 = (0xf & this.field_41) + 4;
                    this.field_41 >>>= 4;
                    this.field_42 -= 4;
                    int[] v20 = new int[19];
                    for (int v21 = 0; v21 < v19; v21++) {
                        this.a(3);
                        v20[field_38[v21]] = 7 & this.field_41;
                        this.field_41 >>>= 3;
                        this.field_42 -= 3;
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
                            v31 = (v31 << 1) | (this.field_41 & 1);
                            this.field_41 >>>= 1;
                            this.field_42--;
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
                            int v37 = 3 + (3 & this.field_41);
                            this.field_41 >>>= 2;
                            this.field_42 -= 2;
                            while (v37-- > 0) {
                                v25[v27++] = v26;
                            }
                            continue;
                        }

                        if (v34 == 17) {
                            this.a(3);
                            int v40 = 3 + (7 & this.field_41);
                            this.field_41 >>>= 3;
                            this.field_42 -= 3;
                            while (v40-- > 0) {
                                v25[v27++] = 0;
                            }
                            v26 = 0;
                            continue;
                        }

                        if (v34 == 18) {
                            this.a(7);
                            int v44 = 11 + (0x7f & this.field_41);
                            this.field_41 >>>= 7;
                            this.field_42 -= 7;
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
                } else if (this.field_48 == 3) {
                    throw new IOException("Error in compressed data.");
                }
            }

            if (this.field_48 == 0) {
                int v14 = this.field_49 - this.field_39 >= v4 - p2 ? v4 - p2 : this.field_49 - this.field_39;
                System.arraycopy(this.a, this.field_39, p1, p2, v14);
                this.field_39 += v14;
                p2 += v14;
                v6 += v14;
                continue;
            }

            if (this.field_48 == 1) {
                this.a(h, j, i, k, 16, 5);
                continue;
            }

            if (this.field_48 == 2) {
                this.a(this.l, this.m, this.o, this.q, this.n[0], this.p[0]);
            } else {
                throw new IOException("Error in compressed data.");
            }
        }

        return v6;
    }

    public void close() {
        this.a = null;
        this.c = null;
        this.field_36 = null;
        this.field_35 = null;
        this.field_37 = null;
        j = null;
        i = null;
        h = null;
        this.q = null;
        this.p = null;
        this.o = null;
        this.n = null;
        this.m = null;
        this.l = null;
        this.field_50 = null;
        this.field_43 = null;
    }

    private void a(int p1) throws EOFException {
        while (this.field_42 < p1) {
            if (this.field_39 >= this.field_40) {
                throw new EOFException("End of archive.");
            }
            this.field_41 |= ((0xff & this.a[this.field_39++]) << this.field_42);
            this.field_42 += 8;
        }
    }

    private void a(int[] p1, int[] p2, int[] p3, int[] p4, int p5, int p6) throws IOException {
        while (this.field_44 - this.field_45 < 512) {
            int v7 = 0;
            int v8 = 0;

            do {
                v7++;
                this.a(1);
                v8 = (v8 << 1) | (this.field_41 & 1);
                this.field_41 >>>= 1;
                this.field_42--;
                if (p3[v7] > v8) {
                    break;
                }
            } while (v7 < p5);

            int v11;
            for (v11 = 0; v11 < p1.length && p1[v11] != v8; v11++) {
            }

            if (v11 < 256) {
                this.field_43[this.field_44++ & 0x7fff] = (byte) (0xff & v11);
                continue;
            }

            if (v11 == 256) {
                this.field_47 = true;
                return;
            }

            if (v11 >= 257 && v11 <= 285) {
                int v12 = v11 - 257;
                int v13 = d[v12];

                this.a(v13);
                int v14 = f[v12] + (((1 << v13) - 1) & this.field_41);
                this.field_41 >>>= v13;
                this.field_42 -= v13;

                int v15 = 0;
                int v16 = 0;

                do {
                    v15++;
                    this.a(1);
                    v16 = (v16 << 1) | (this.field_41 & 1);
                    this.field_41 >>>= 1;
                    this.field_42--;
                    if (p4[v15] > v16) {
                        break;
                    }
                } while (v15 < p6);

                int v19;
                for (v19 = 0; v19 < p2.length && p2[v19] != v16; v19++) {
                }
                int v20 = e[v19];
                this.a(v20);
                int v21 = g[v19] + (((1 << v20) - 1) & this.field_41);
                this.field_41 >>>= v20;
                this.field_42 -= v20;
                int v22 = this.field_44 + v14;
                while (this.field_44 < v22) {
                    this.field_43[this.field_44 & 0x7fff] = this.field_43[(this.field_44 - v21) & 0x7fff];
                    this.field_44++;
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
