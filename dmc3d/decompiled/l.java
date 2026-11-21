import com.mascotcapsule.micro3d.v3.ActionTable;
import com.mascotcapsule.micro3d.v3.AffineTrans;
import com.mascotcapsule.micro3d.v3.Effect3D;
import com.mascotcapsule.micro3d.v3.Figure;
import com.mascotcapsule.micro3d.v3.FigureLayout;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import com.mascotcapsule.micro3d.v3.Light;
import com.mascotcapsule.micro3d.v3.Texture;
import com.mascotcapsule.micro3d.v3.Util3D;
import com.mascotcapsule.micro3d.v3.Vector3D;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.util.Random;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.game.GameCanvas;
import javax.microedition.lcdui.game.Sprite;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;

public final class l extends GameCanvas implements Runnable {
    private static int[] g;
    // $SF: renamed from: h
    private static int[] field_65;
    // $SF: renamed from: i
    private static int[] field_66;
    private static int[] j;
    // $SF: renamed from: k
    private static int[] field_67;
    // $SF: renamed from: l
    private static int[] field_68;
    private static int[] m;
    private static int[] n;
    private static int[] o;
    private static int[] p;
    private static int[] q;
    private static int[] r;
    private static Image f;
    // $SF: renamed from: a
    private static Graphics3D field_107;
    // $SF: renamed from: u
    private boolean field_145;
    // $SF: renamed from: v
    private boolean field_146;
    // $SF: renamed from: w
    private boolean field_147;
    // $SF: renamed from: a
    h field_148;
    // $SF: renamed from: a
    private Font field_149;
    private int aQ;
    private int aR;
    // $SF: renamed from: a
    private Displayable field_150;
    private int aS;
    // $SF: renamed from: b
    private long field_151;
    // $SF: renamed from: c
    private long field_152;
    // $SF: renamed from: c
    final int field_153;
    // $SF: renamed from: a
    AffineTrans[] field_154;
    // $SF: renamed from: a
    int[] field_155;
    // $SF: renamed from: b
    int[] field_156;
    // $SF: renamed from: a
    final int[][] field_157;
    // $SF: renamed from: c
    final int[] field_158;
    // $SF: renamed from: a
    a field_159;
    // $SF: renamed from: d
    private long field_160;
    // $SF: renamed from: e
    private long field_161;
    // $SF: renamed from: a
    long field_162;
    // $SF: renamed from: d
    public int field_163;
    // $SF: renamed from: e
    public int field_164;
    // $SF: renamed from: a
    Image field_165;
    // $SF: renamed from: b
    Image field_166;
    // $SF: renamed from: c
    Image field_167;
    // $SF: renamed from: O
    private int[] field_168;
    private int aT;
    private int aU;
    private int aV;
    // $SF: renamed from: f
    int field_169;
    // $SF: renamed from: g
    int field_170;
    // $SF: renamed from: h
    int field_171;
    // $SF: renamed from: i
    int field_172;
    // $SF: renamed from: d
    boolean field_173;
    // $SF: renamed from: b
    final int[][] field_174;
    // $SF: renamed from: a
    String field_175;
    // $SF: renamed from: c
    final int[][] field_176;
    // $SF: renamed from: d
    final int[][] field_177;
    // $SF: renamed from: e
    final int[][] field_178;
    // $SF: renamed from: a
    final int[][][] field_179;
    // $SF: renamed from: a
    final byte[][] field_180;
    // $SF: renamed from: f
    final int[][] field_181;
    // $SF: renamed from: b
    final byte[] field_182;
    // $SF: renamed from: b
    final byte[][] field_183;
    // $SF: renamed from: a
    final byte[][][] field_184;
    // $SF: renamed from: c
    final byte[][] field_185;
    // $SF: renamed from: g
    final int[][] field_186;
    // $SF: renamed from: d
    final int[] field_187;
    // $SF: renamed from: h
    final int[][] field_188;
    // $SF: renamed from: i
    final int[][] field_189;
    // $SF: renamed from: j
    final int[][] field_190;
    // $SF: renamed from: d
    final byte[][] field_191;
    // $SF: renamed from: a
    final String[] field_192;
    // $SF: renamed from: c
    final byte[] field_193;
    // $SF: renamed from: d
    final byte[] field_194;
    // $SF: renamed from: e
    final byte[] field_195;
    // $SF: renamed from: f
    final byte[] field_196;
    // $SF: renamed from: g
    final byte[] field_197;
    // $SF: renamed from: h
    final byte[] field_198;
    // $SF: renamed from: i
    final byte[] field_199;
    // $SF: renamed from: k
    final int[][] field_200;
    // $SF: renamed from: e
    final byte[][] field_201;
    // $SF: renamed from: e
    final int[] field_202;
    // $SF: renamed from: b
    final int[][][] field_203;
    // $SF: renamed from: j
    byte[] field_204;
    // $SF: renamed from: b
    String[] field_205;
    // $SF: renamed from: a
    String[][] field_206;
    // $SF: renamed from: m
    private byte[] field_207;
    // $SF: renamed from: e
    private byte field_208;
    // $SF: renamed from: f
    private byte field_209;
    // $SF: renamed from: g
    private byte field_210;
    // $SF: renamed from: e
    public boolean field_211;
    // $SF: renamed from: f
    public boolean field_212;
    // $SF: renamed from: c
    String[] field_213;
    // $SF: renamed from: d
    String[] field_214;
    // $SF: renamed from: a
    boolean[] field_215;
    private int aW;
    // $SF: renamed from: f
    final int[] field_216;
    // $SF: renamed from: j
    int field_217;
    // $SF: renamed from: x
    private boolean field_218;
    // $SF: renamed from: e
    String[] field_219;
    // $SF: renamed from: a
    b field_220;
    // $SF: renamed from: b
    final String[][] field_221;
    // $SF: renamed from: k
    int field_222;
    // $SF: renamed from: f
    String[] field_223;
    // $SF: renamed from: a
    byte field_224;
    // $SF: renamed from: c
    String[][] field_225;
    // $SF: renamed from: d
    Image field_226;
    // $SF: renamed from: g
    boolean field_227;
    // $SF: renamed from: a
    private static j field_51 = new j();
    // $SF: renamed from: a
    private static g field_52 = new g();
    // $SF: renamed from: a
    private static Random field_53 = new Random();
    private static boolean h = false;
    // $SF: renamed from: a
    public static boolean field_54 = false;
    public static boolean b = false;
    public static boolean c = false;
    private static boolean i = true;
    private static byte[] k = null;
    // $SF: renamed from: b
    private static byte field_55 = 3;
    // $SF: renamed from: c
    private static byte field_56 = 3;
    // $SF: renamed from: a
    private static FigureLayout field_57 = null;
    // $SF: renamed from: a
    private static Effect3D field_58 = null;
    // $SF: renamed from: a
    private static Light field_59 = null;
    // $SF: renamed from: b
    private static FigureLayout field_60 = null;
    // $SF: renamed from: b
    private static Effect3D field_61 = null;
    // $SF: renamed from: a
    private static AffineTrans field_62 = null;
    // $SF: renamed from: b
    private static AffineTrans field_63 = null;
    // $SF: renamed from: c
    private static AffineTrans field_64 = null;
    // $SF: renamed from: a
    private static Texture[] field_69 = null;
    // $SF: renamed from: b
    private static Texture[] field_70 = null;
    // $SF: renamed from: c
    private static Texture[] field_71 = null;
    // $SF: renamed from: a
    private static ActionTable[] field_72 = null;
    private static int[] s = null;
    private static int[] t = null;
    private static int[] u = null;
    // $SF: renamed from: a
    private static Figure[] field_73 = null;
    // $SF: renamed from: a
    private static m field_74 = null;
    // $SF: renamed from: a
    private static f[] field_75 = null;
    // $SF: renamed from: a
    private static k field_76 = null;
    // $SF: renamed from: a
    private static i[] field_77 = null;
    // $SF: renamed from: a
    private static d field_78 = null;
    // $SF: renamed from: l
    private static int field_79 = 0;
    // $SF: renamed from: m
    private static int field_80 = 0;
    // $SF: renamed from: n
    private static int field_81 = 0;
    // $SF: renamed from: o
    private static int field_82 = 0;
    // $SF: renamed from: p
    private static int field_83 = 0;
    // $SF: renamed from: q
    private static int field_84 = 0;
    // $SF: renamed from: a
    private static Vector3D field_85 = new Vector3D();
    // $SF: renamed from: b
    private static Vector3D field_86 = new Vector3D();
    // $SF: renamed from: c
    private static Vector3D field_87 = new Vector3D();
    private static Vector3D d = new Vector3D();
    // $SF: renamed from: l
    private static int[][] field_88 = (int[][]) null;
    // $SF: renamed from: r
    private static int field_89 = 0;
    private static int[] v = null;
    private static int[] w = null;
    private static int[] x = new int[216];
    private static int[] y = new int[144];
    // $SF: renamed from: e
    private static Image field_90 = null;
    private static int[] z = null;
    private static int[] A = null;
    private static int[] B = null;
    private static int[] C = null;
    // $SF: renamed from: s
    private static int field_91 = 0;
    // $SF: renamed from: t
    private static int field_92 = 0;
    // $SF: renamed from: u
    private static int field_93 = 0;
    // $SF: renamed from: v
    private static int field_94 = 0;
    // $SF: renamed from: w
    private static int field_95 = 0;
    // $SF: renamed from: x
    private static int field_96 = 0;
    // $SF: renamed from: y
    private static int field_97 = 0;
    // $SF: renamed from: z
    private static int field_98 = 0;
    // $SF: renamed from: A
    private static int field_99 = 0;
    // $SF: renamed from: B
    private static int field_100 = 0;
    // $SF: renamed from: C
    private static int field_101 = -1;
    // $SF: renamed from: a
    public static c field_102 = null;
    // $SF: renamed from: a
    public static int field_103 = -1;
    // $SF: renamed from: j
    private static boolean field_104 = true;
    private static int[] D = null;
    // $SF: renamed from: D
    private static int field_105 = 0;
    private static int E = 0;
    // $SF: renamed from: l
    private static byte[] field_106 = null;
    // $SF: renamed from: a
    static byte[] field_108 = new byte[] {
        64, 16, 4, -126, 32, 8, 4, 65, 32, 8, -126, 64, 16, 4, -126, 32, 8, 4, 65, 32, 8, 2, 65, 16, 4, -126, 32, 16, 4,
        -127, 32, 8, 2, 65, 16, 8, -126, 64, 16, 4, -126, 32, 16, 4, -127, 32, 8, 4, 65, 32, 8, 2, 65, 16, 8, -126, 64, 16,
        4, -126, 64, 16, 4, -126, 32, 16, 4, -126, 32, 16, 4, -126, 32, 16, 4, -126, 64, 16, 4, -126, 64, 16, 8, -126, 64,
        16, 8, 2, 65, 32, 8, 4, -127, 32, 16, 4, -126, 64, 16, 8, 2, 65, 32, 8, 4, -127, 64, 16, 8, 2, 65, 32, 16, 4, -126,
        64, 16, 8, 4, -127, 64, 16, 8, 4, -127, 32, 16, 8, 2, -127, 64, 16, 8, 4, -127, 64, 32, 8, 4, -126, 64, 32, 16, 8,
        2, -127, 64, 32, 8, 4, 2, -127, 32, 16, 8, 4, 2, -127, 64, 16, 8, 4, 2, -127, 64, 32, 16, 8, 4, 2, -127, 64, 32, 16,
        8, 4, 2, -127, 64, 32, 16, 8, 4, 2, -127, 64, 32, 32, 16, 8, 4, 2, 1, -127, 64, 32, 16, 16, 8, 4, 2, 1, -127, 64,
        64, 32, 16, 8, 8, 4, 2, 2, -127, -128, 64, 64, 32, 16, 16, 8, 8, 4, 4, 2, 2, 1, -127, -128, 64, 64, 32, 32, 16, 16,
        16, 8, 8, 4, 4, 4, 2, 2, 2, 1, 1, 1, -127, -128, -128, -128, 64, 64, 64, 64, 64, 64, 32, 32, 32, 32, 32, 32, 32, 32,
        32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 64, 64, 64, 64, 64, -128, -128, -128, -128, 0, 1, 1, 1,
        1, 2, 2, 4, 4, 4, 8, 8, 16, 16, 32, 32, 32, 64, -128, -128, 0, 1, 1, 2, 2, 4, 8, 8, 16, 32, 32, 64, -128, 0, 1, 1,
        2, 4, 8, 16, 32, 32, 64, -128, 0, 1, 2, 4, 8, 16, 32, 64, -128, 0, 1, 2, 8, 16, 32, 64, -128, 0, 1, 4, 8, 16, 32,
        -128, 0, 1, 2, 8, 16, 64, -128, 0, 2, 4, 8, 32, -128, 0, 1, 4, 8, 32, -128, 0, 1, 4, 16, 32, -128, 0, 2, 8, 16, 64,
        0, 1, 4, 16, 64, 0, 1, 4, 16, 64, 0, 1, 4, 16, 64, 0, 1, 4, 32, -128, 0, 2, 8, 64, 0, 1, 4, 32, -128, 0, 4, 16, 64,
        0, 2, 16, 64, 0, 2, 8, 64, 0, 2, 8, 64, 0, 2, 8, 64, 0, 2, 16, -128, 0, 4, 32, 0, 1, 8, 64, 0, 2, 16, -128, 0, 4,
        32, 0, 2, 16, -128, 0, 4, 64, 0, 2, 16, 0, 1, 8, -128, 0, 4, 64, 0, 4, 32, 0, 2, 16, 0, 1, 16, 0, 1, 16, -128, 0, 8,
        -128, 0, 8, -128, 0, 8, -128, 0, 8, 0, 1, 16, 0, 1, 16, 0, 1, 32, 0, 2, 64, 0, 4, 64, 0, 8, -128
    };
    // $SF: renamed from: a
    static short[] field_109 = null;
    // $SF: renamed from: E
    private static int[] field_110 = null;
    private static int[] F = null;
    // $SF: renamed from: a
    private static Vector3D[] field_111 = null;
    // $SF: renamed from: b
    private static Vector3D[] field_112 = null;
    // $SF: renamed from: F
    private static int field_113 = 0;
    // $SF: renamed from: k
    private static boolean field_114 = true;
    private static int G = 64;
    private static int H = l.G * 2;
    private static int I = 0;
    private static int J = 0;
    private static int K = 0;
    private static int L = 0;
    private static int M = -1;
    // $SF: renamed from: G
    private static int[] field_115 = null;
    // $SF: renamed from: H
    private static int[] field_116 = null;
    // $SF: renamed from: I
    private static int[] field_117 = null;
    // $SF: renamed from: b
    private static boolean[] field_118 = null;
    // $SF: renamed from: l
    private static boolean field_119 = false;
    // $SF: renamed from: m
    private static boolean field_120 = false;
    // $SF: renamed from: n
    private static boolean field_121 = false;
    private static int N = -1;
    // $SF: renamed from: e
    private static Vector3D field_122 = null;
    private static int O = 0;
    // $SF: renamed from: o
    private static boolean field_123 = false;
    // $SF: renamed from: d
    private static byte field_124 = 0;
    private static int P = 0;
    private static int Q = 0;
    private static int R = 0;
    private static int S = 0;
    private static int T = 0;
    private static int U = -1;
    private static int V = 0;
    // $SF: renamed from: p
    private static boolean field_125 = false;
    // $SF: renamed from: f
    private static Vector3D field_126 = null;
    // $SF: renamed from: m
    private static int[][] field_127 = (int[][]) null;
    // $SF: renamed from: J
    private static int[] field_128 = null;
    // $SF: renamed from: K
    private static int[] field_129 = null;
    // $SF: renamed from: L
    private static int[] field_130 = null;
    // $SF: renamed from: c
    private static Vector3D[] field_131 = null;
    // $SF: renamed from: n
    private static int[][] field_132 = (int[][]) null;
    // $SF: renamed from: b
    static int field_133 = 0;
    // $SF: renamed from: d
    private static Vector3D[] field_134 = null;
    private static int W = -1;
    // $SF: renamed from: o
    private static int[][] field_135 = (int[][]) null;
    private static int X = 0;
    // $SF: renamed from: c
    private static int[][][] field_136 = (int[][][]) null;
    // $SF: renamed from: g
    private static Vector3D field_137 = null;
    private static int Y = 0;
    private static int Z = 0;
    private static int aa = 0;
    // $SF: renamed from: q
    private static boolean field_138 = false;
    private static int ab = 0;
    private static int ac = 0;
    private static int ad = 0;
    private static int ae = 0;
    private static int af = 0;
    private static int ag = 0;
    private static int ah = 0;
    private static int ai = 0;
    private static int aj = 0;
    private static int ak = -1;
    private static int al = 0;
    private static int am = -1;
    // $SF: renamed from: r
    private static boolean field_139 = false;
    private static int an = -1;
    private static int ao = 0;
    private static int ap = 0;
    private static int aq = 0;
    private static int ar = 0;
    private static int as = 0;
    private static int at = 0;
    private static int au = 0;
    private static int av = 0;
    private static int aw = 0;
    private static int ax = 0;
    // $SF: renamed from: M
    private static int[] field_140 = null;
    // $SF: renamed from: b
    private static String field_141 = "";
    private static int ay = 0;
    private static int az = 0;
    private static int aA = 0;
    private static int aB = 0;
    private static int aC = 0;
    private static int aD = 0;
    private static int aE = 0;
    private static int aF = 6;
    private static int aG = 0;
    private static int aH = 0;
    // $SF: renamed from: s
    private static boolean field_142 = false;
    private static int aI = -1;
    private static int aJ = 0;
    private static int aK = 0;
    private static int aL = 0;
    // $SF: renamed from: t
    private static boolean field_143 = false;
    private static int aM = 0;
    private static int aN = 0;
    private static int aO = 0;
    private static int aP = 0;
    // $SF: renamed from: N
    private static final int[] field_144 = new int[] { 42, 49, 55, 56, 55, 52, 35 };

    public l() {
        super(false);
        this.field_148 = new h(this);
        this.field_149 = Font.getFont(Font.FACE_MONOSPACE, Font.STYLE_PLAIN, Font.SIZE_SMALL);
        this.field_150 = null;
        this.aS = 0;
        this.field_151 = 0L;
        this.field_152 = System.currentTimeMillis();
        this.field_153 = 2;
        this.field_154 = null;
        this.field_155 = new int[4];
        this.field_156 = new int[4];
        this.field_157 = new int[][] {
            { 5000, 20000, 999999 },
            { 5000, 20000, 999999 },
            { 5000, 20000, 999999 },
            { 5000, 20000, 999999 },
            { 5000, 20000, 999999 },
            { 5000, 20000, 999999 },
            { 10000, 20000, 30000, 40000, 50000, 60000, 70000, 80000, 90000, 999999 },
            { 10000, 20000, 30000, 40000, 50000, 60000, 70000, 80000, 90000, 999999 }
        };
        this.field_158 = new int[] { 20000, 20000, 20000, 40000, 60000, 50000, 60000, 80000 };
        this.aT = 0;
        this.aU = 10;
        this.field_169 = 1;
        this.field_170 = 0;
        this.field_171 = 0;
        this.field_172 = 0;
        this.field_173 = true;
        this.field_174 = new int[][] {
            { 0, 0, 6, 8, 0, 0 },
            { 6, 0, 6, 8, 6, 0 },
            { 12, 0, 6, 8, 12, 0 },
            { 18, 0, 6, 8, 18, 0 },
            { 24, 0, 6, 8, 24, 0 },
            { 30, 0, 6, 8, 30, 0 },
            { 36, 0, 6, 8, 36, 0 },
            { 42, 0, 6, 8, 42, 0 },
            { 48, 0, 6, 8, 48, 0 },
            { 54, 0, 6, 8, 54, 0 },
            { 60, 0, 6, 8, 60, 0 },
            { 66, 0, 6, 8, 66, 0 },
            { 72, 0, 6, 8, 72, 0 },
            { 78, 0, 6, 8, 78, 0 },
            { 84, 0, 6, 8, 84, 0 },
            { 90, 0, 6, 8, 90, 0 },
            { 96, 0, 6, 8, 96, 0 },
            { 102, 0, 6, 8, 102, 0 },
            { 108, 0, 6, 8, 108, 0 },
            { 114, 0, 6, 8, 114, 0 },
            { 120, 0, 6, 8, 120, 0 },
            { 126, 0, 6, 8, 126, 0 },
            { 132, 0, 6, 8, 132, 0 },
            { 138, 0, 6, 8, 138, 0 },
            { 144, 0, 6, 8, 144, 0 },
            { 150, 0, 6, 8, 150, 0 },
            { 0, 8, 6, 8, 0, 8 },
            { 6, 8, 6, 8, 6, 8 },
            { 12, 8, 6, 8, 12, 8 },
            { 18, 8, 6, 8, 18, 8 },
            { 24, 8, 6, 8, 24, 8 },
            { 30, 8, 6, 8, 30, 8 },
            { 36, 8, 6, 8, 36, 8 },
            { 42, 8, 6, 8, 42, 8 },
            { 48, 8, 6, 8, 48, 8 },
            { 54, 8, 6, 8, 54, 8 },
            { 0, 16, 4, 6, 0, 16 },
            { 4, 16, 4, 6, 4, 16 },
            { 8, 16, 4, 6, 8, 16 },
            { 12, 16, 4, 6, 12, 16 },
            { 16, 16, 4, 6, 16, 16 },
            { 20, 16, 4, 6, 20, 16 },
            { 24, 16, 4, 6, 24, 16 },
            { 28, 16, 4, 6, 28, 16 },
            { 32, 16, 4, 6, 32, 16 },
            { 36, 16, 4, 6, 36, 16 },
            { 40, 16, 4, 6, 40, 16 },
            { 44, 16, 4, 6, 44, 16 },
            { 48, 16, 4, 6, 48, 16 },
            { 52, 16, 4, 6, 52, 16 },
            { 56, 16, 4, 6, 56, 16 },
            { 60, 16, 4, 6, 60, 16 },
            { 64, 16, 4, 6, 64, 16 },
            { 68, 16, 4, 6, 68, 16 },
            { 72, 16, 4, 6, 72, 16 },
            { 76, 16, 4, 6, 76, 16 },
            { 80, 16, 4, 6, 80, 16 },
            { 84, 16, 4, 6, 84, 16 },
            { 88, 16, 4, 6, 88, 16 },
            { 92, 16, 4, 6, 92, 16 },
            { 96, 16, 4, 6, 96, 16 },
            { 100, 16, 4, 6, 100, 16 },
            { 4, 22, 4, 6, 4, 22 },
            { 8, 22, 4, 6, 8, 22 },
            { 12, 22, 4, 6, 12, 22 },
            { 16, 22, 4, 6, 16, 22 },
            { 20, 22, 4, 6, 20, 22 },
            { 24, 22, 4, 6, 24, 22 },
            { 28, 22, 4, 6, 28, 22 },
            { 32, 22, 4, 6, 32, 22 },
            { 36, 22, 4, 6, 36, 22 }
        };
        this.field_175 = "";
        this.field_176 = new int[][] {
            { 64, 33, 30, 30, 0, 0 },
            { 96, 1, 30, 30, 0, 0 },
            { 208, 96, 47, 47, 0, 0 },
            { 41, 41, 22, 46, 0, 0 },
            { 32, 137, 12, 16, 181, 8 },
            { 44, 137, 12, 16, 181, 8 },
            { 56, 137, 12, 16, 181, 8 },
            { 68, 137, 12, 16, 181, 8 },
            { 80, 137, 12, 16, 181, 8 },
            { 92, 137, 12, 16, 181, 8 },
            { 104, 137, 12, 16, 181, 8 },
            { 116, 137, 12, 16, 181, 8 },
            { 128, 137, 12, 16, 181, 8 },
            { 140, 137, 12, 16, 181, 8 },
            { 133, 239, 6, 10, 43, 223 },
            { 0, 167, 36, 26, 2, 3 },
            { 32, 128, 112, 9, 36, 14 },
            { 118, 221, 21, 18, 159, 7 },
            { 36, 153, 74, 31, 163, 49 },
            { 68, 229, 26, 25, 163, 43 },
            { 39, 229, 29, 26, 163, 43 },
            { 67, 204, 31, 25, 163, 42 },
            { 39, 204, 28, 25, 157, 43 },
            { 94, 229, 25, 25, 163, 43 },
            { 0, 193, 34, 30, 147, 41 },
            { 0, 223, 39, 32, 150, 40 },
            { 98, 204, 45, 17, 186, 50 },
            { 138, 238, 53, 17, 182, 50 },
            { 143, 206, 48, 16, 189, 50 },
            { 133, 153, 58, 18, 178, 50 },
            { 139, 222, 52, 16, 181, 50 },
            { 123, 188, 68, 16, 170, 50 },
            { 133, 171, 58, 17, 180, 50 },
            { 36, 192, 23, 10, 8, 244 },
            { 36, 184, 62, 8, 29, 246 },
            { 59, 192, 23, 10, 209, 246 },
            { 98, 184, 13, 20, 5, 222 },
            { 111, 184, 13, 20, 5, 222 },
            { 227, 145, 28, 20, 4, 222 },
            { 128, 0, 32, 32, 0, 0 },
            { 128, 32, 32, 32, 0, 0 },
            { 128, 64, 32, 32, 0, 0 },
            { 0, 157, 22, 10, 0, 0 },
            { 192, 245, 22, 10, 0, 0 },
            { 213, 245, 22, 10, 0, 0 },
            { 0, 157, 22, 10, 0, 0 },
            { 170, 143, 22, 10, 0, 0 },
            { 0, 146, 22, 10, 0, 0 },
            { 110, 172, 22, 10, 0, 0 },
            { 110, 153, 22, 19, -11, -14 },
            { 119, 239, 15, 13, -24, 123 },
            { 196, 165, 13, 20, 0, 0 },
            { 214, 145, 13, 20, 0, 0 },
            { 208, 165, 12, 20, 0, 0 },
            { 219, 165, 13, 20, 0, 0 },
            { 231, 165, 13, 20, 0, 0 },
            { 243, 165, 12, 20, 0, 0 },
            { 194, 185, 12, 20, 0, 0 },
            { 205, 185, 13, 20, 0, 0 },
            { 217, 185, 10, 20, 0, 0 },
            new int[6],
            new int[6],
            { 226, 185, 13, 20, 0, 0 },
            { 238, 185, 17, 20, 0, 0 },
            { 192, 205, 14, 20, 0, 0 },
            { 205, 205, 12, 20, 0, 0 },
            { 216, 205, 13, 20, 0, 0 },
            new int[6],
            { 192, 225, 14, 20, 0, 0 },
            { 228, 205, 12, 20, 0, 0 },
            { 205, 225, 14, 20, 0, 0 },
            { 218, 225, 14, 20, 0, 0 },
            new int[6],
            { 239, 205, 16, 20, 0, 0 },
            new int[6],
            { 231, 225, 13, 20, 0, 0 },
            { 243, 225, 12, 20, 0, 0 },
            { 152, 137, 18, 15, 80, 180 },
            { 0, 223, 39, 32, 120, 85 },
            { 0, 193, 34, 30, 120, 85 },
            { 94, 229, 25, 25, 120, 85 },
            { 39, 204, 28, 25, 120, 85 },
            { 67, 204, 31, 25, 120, 85 },
            { 39, 229, 29, 26, 120, 85 },
            { 68, 229, 26, 25, 120, 85 },
            { 0, 0, 32, 32, 26, 50 },
            { 32, 64, 32, 32, 26, 90 },
            { 32, 0, 32, 32, 26, 130 },
            { 0, 64, 32, 32, 26, 50 },
            { 32, 32, 32, 32, 26, 90 },
            { 64, 0, 32, 32, 26, 130 },
            { 0, 96, 32, 32, 26, 70 },
            { 0, 32, 32, 32, 26, 110 },
            { 32, 96, 32, 32, 0, 92 },
            { 22, 153, 13, 12, 0, 0 },
            { 192, 96, 15, 21, 2, 4 },
            { 192, 117, 15, 21, 15, 4 },
            { 193, 152, 17, 13, -24, 123 },
            { 134, 6, 20, 20, 0, 0 }
        };
        this.field_177 = new int[][] {
            { 1, 0, 1, 5, 0 },
            { 1, 0, 1, 0, 0 },
            { 1, 0, 1, 1, 0 },
            { 1, 0, 1, 2, 0 },
            { 1, 0, 1, 3, 0 },
            { 1, 0, 1, 4, 0 },
            { 0, 1, 3, 0, 1 },
            { 0, 1, 3, 1, 1 },
            { 0, 1, 3, 2, 1 }
        };
        this.field_178 = new int[][] {
            { 1, 9, 1 },
            { 1, 24, 1 },
            { 2, 39, 5 },
            { 3, 54, 25 },
            { 4, 69, 100 },
            { 5, 84, 500 },
            { 7, 99, 1000 },
            { 10, 150, 2500 }
        };
        this.field_179 = new int[][][] {
            {
                { 0, 0, 3, 3, 0, 0, 5, 1, 0, 0, 250, 0, 2, 4, -1, 2, 2 },
                { 0, 0, 2, 2, 0, 0, 5, 1, 1, 0, 270, 0, 2, 4, -1, 4, 2 },
                { 0, 0, 4, 4, 0, 0, 0, 1, 3, 0, 300, 0, 3, 8, -1, 8, 0 },
                { 0, 0, 4, 4, 0, 0, 0, 2, 4, 0, 450, 0, 2, 8, -1, 20, 1 },
                { 0, 0, 1, 4, 3, 0, 6, 0, 0, 0, 70, 0, 1, 4, -1, 20, 2 },
                { 0, 0, 10, 10, 0, 0, 0, 0, 0, 0, 400, 0, 4, 8, -1, 20, 3 },
                { 0, 0, 6, 6, 0, 0, 0, 0, 0, 0, 220, 0, 3, 4, -1, 6, 4 },
                { 0, 0, 1, 1, 0, 0, 2, 5, 0, 0, 480, 0, 3, 8, -1, 10, 0 },
                { 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 250, 0, 3, 4, -1, 2, 2 },
                { 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 270, 0, 3, 4, -1, 4, 2 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 30, 1, 1, 2, -1, 2, 2 },
                { 1, 1, 0, 0, 3, 2, 6, 3, 0, 2, 40, 1, 2, 3, -1, 20, 2 },
                { 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 50, 1, 4, 6, -1, 20, 3 }
            },
            {
                { 0, 0, 2, 6, 0, 0, 8, 1, 1, 0, 200, 0, 2, 2, -1, 4, 2 },
                { 0, 0, 2, 6, 0, 0, 8, 1, 2, 0, 250, 0, 2, 6, -1, 4, 2 },
                { 0, 0, 7, 7, 0, 0, 0, 1, 5, 0, 350, 0, 3, 8, -1, 6, 0 },
                { 0, 0, 8, 8, 0, 0, 0, 6, 3, 0, 480, 0, 3, 8, -1, 20, 1 },
                { 0, 0, 4, 17, 3, 4, 17, 0, 0, 0, 90, 0, 1, 4, -1, 20, 3 },
                { 0, 0, 8, 8, 0, 0, 0, 0, 0, 0, 400, 0, 4, 8, -1, 20, 0 },
                { 0, 0, 4, 4, 0, 0, 0, 0, 0, 0, 360, 0, 3, 8, -1, 6, 4 },
                { 0, 0, 5, 5, 0, 0, 0, 0, 0, 0, 450, 0, 3, 8, -1, 12, 1 },
                { 0, 0, 2, 6, 0, 0, 0, 0, 0, 0, 200, 0, 3, 4, -1, 4, 2 },
                { 0, 0, 2, 6, 0, 0, 0, 0, 0, 0, 250, 0, 3, 4, -1, 4, 2 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 1, 1, 2, -1, 4, 3 },
                { 1, 0, 0, 0, 0, 7, 16, 0, 0, 3, 3, 1, 2, 3, -1, 20, 2 },
                { 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 8, 1, 4, 6, -1, 20, 0 }
            },
            {
                { 0, 0, 3, 3, 0, 0, 4, 1, 1, 0, 250, 0, 2, 4, -1, 2, 2 },
                { 0, 0, 2, 2, 0, 0, 3, 1, 2, 0, 300, 0, 2, 4, -1, 6, 2 },
                { 0, 0, 3, 3, 0, 0, 0, 1, 0, 0, 370, 0, 3, 8, -1, 6, 0 },
                { 0, 0, 4, 4, 0, 0, 0, 2, 4, 0, 400, 0, 2, 8, -1, 20, 0 },
                { 0, 0, 9, 12, 0, 0, 0, 0, 0, 0, 250, 0, 1, 4, 0, 20, 1 },
                { 0, 0, 6, 6, 0, 0, 0, 0, 0, 0, 500, 0, 4, 8, -1, 6, 4 },
                { 0, 0, 5, 5, 0, 0, 0, 0, 0, 0, 300, 0, 2, 8, -1, 6, 4 },
                { 0, 0, 1, 1, 0, 0, 2, 5, 0, 0, 500, 0, 3, 8, -1, 12, 3 },
                { 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 250, 0, 3, 4, -1, 2, 2 },
                { 0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 300, 0, 3, 4, -1, 4, 2 },
                { 1, 0, 0, 0, 0, 0, 0, 4, 1, 4, 500, 1, 2, 2, -1, 15, 3 },
                { 1, 0, 0, 0, 0, 0, 0, 4, 1, 1, 300, 1, 2, 3, -1, 15, 2 },
                { 1, 0, 0, 0, 0, 0, 1, 4, 1, 4, 750, 1, 4, 6, -1, 20, 1 }
            }
        };
        this.field_180 = new byte[][] { { 4, 3, 2 }, { -56, 100, 2 }, { 2, 2, 2 } };
        this.field_181 = new int[][] {
            { 1, 10000, 5000, 0, 0, 0 },
            { 1, 10000, 5000, 0, 1, 1 },
            { 1, 10000, 5000, 1, 0, 0 },
            { 1, 10000, 5000, 2, 0, 0 },
            { 1, 10000, 5000, 0, 0, 1 }
        };
        this.field_182 = new byte[] { 2, 5, 7, 9, 14, 19 };
        this.field_183 = new byte[][] { { 3, 3 }, { 1, 0 }, new byte[2] };
        this.field_184 = new byte[][][] {
            { { 11, 7, 1, 0, 0 }, { 11, 4, 1, 0, 0 }, { 11, 4, 0, 1, 0 } },
            { { 25, 0, 1, 0, 0 }, { 25, 0, 1, 0, 0 }, { 25, 0, 1, 0, 0 } }
        };
        this.field_185 = new byte[][] { { 0, 10 }, { 3, 35 }, { 5, 10 }, { 4, 10 }, { 6, 10 }, { 25, 0 }, new byte[2] };
        this.field_186 = new int[][] { { 0, 0, 0, 100, 300, 600 }, { 0, 0, 0, 400, 800, 1200 }, { 100, 100, 100, 90, 70, 50 } };
        this.field_187 = new int[] { 15, 30, 45, 60, 75, 90, 105, 120, 135, 150 };
        this.field_188 = new int[][] { { 0, 1024, 20 }, { 1280, 4096, -50 } };
        this.field_189 = new int[][] { { 64, 64, 64, 64, 0, 200, 0, 300, 600 }, { 0, 0, 200, 80, 0, 160, 450, 200, 80 } };
        this.field_190 = new int[][] {
            {
                4112, 16, 272, 4112, 16, 4112, 257, 4096, 4097, 272, 256, 16, 1, 256, 4097, 272, 1, 4096, 257, 4096, 257, 1, 4097,
                256
            },
            {
                4112, 16, 272, 4112, 16, 4112, 257, 4096, 4097, 272, 256, 16, 1, 256, 4097, 272, 1, 4096, 257, 4096, 257, 1, 4097,
                256
            }
        };
        this.field_191 = new byte[][] {
            { 2, 3, 4, 2, 2, 3, 2, 3, 2, 2, 4, 3, 3, 4, 2, 5, 3, 2, 2, 3, 4, 2, 4, 3 },
            { 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4 }
        };
        this.field_192 = new String[] {
            "dante.bmp", "dante.mbac", "dante_0_0.mtra", "dante_0_1.mtra", "dante_0_2.mtra", "dante_1_0.mtra", "dante_1_1.mtra",
            "dante_1_2.mtra", "dante_2_0.mtra", "dante_2_1.mtra", "dante_2_2.mtra", "enemy_textur.bmp", "enemy_normal.mbac",
            "enemy_normal.mtra", "enemy_worp.mbac", "enemy_worp.mtra", "enemy_yumi.mbac", "enemy_yumi.mtra", "kumokiri.mbac",
            "kumokiri.mtra", "map_00_00.bmp", "map_00_01.bmp", "map_01_00.bmp", "map_01_01.bmp", "map_02_00.bmp",
            "map_02_01.bmp", "map_00_00.mbac", "map_00_01.mbac", "map_00_02.mbac", "map_00_03.mbac", "map_00_04.mbac",
            "map_00_05.mbac", "map_01_00.mbac", "map_01_01.mbac", "map_01_02.mbac", "map_01_03.mbac", "map_01_04.mbac",
            "map_01_05.mbac", "map_02_00.mbac", "map_02_01.mbac", "map_02_02.mbac", "map_02_03.mbac", "map_02_04.mbac",
            "map_02_05.mbac", "2D.bmp", "dmc_2d_b.bmp", "cerberos_tex.bmp", "cerberos.mbac", "cerberos.mtra", "efx_ice.mbac",
            "efx_ice.mtra", "inf_rifle.mbac", "inf_rifle.mtra", "DataI00.jar", "DataI01.jar", "DataI02.jar", "DataI03.jar",
            "DataI04.jar", "DataI05.jar", "DataI06.jar", "DataI07.jar", "DataI08.jar", "DataI09.jar", "DataI10.jar",
            "DataI11.jar", "DataI12.jar"
        };
        this.field_193 = new byte[] { 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65 };
        this.field_194 = new byte[] { 20, 21, 22, 23, 24, 25 };
        this.field_195 = new byte[] { 44, 45 };
        this.field_196 = new byte[] { 0, 11, 11, 11, 11, 46 };
        this.field_197 = new byte[] { 1, 12, 14, 16, 18, 47, 49 };
        this.field_198 = new byte[] { 2, 3, 4, 5, 6, 7, 8, 9, 10, 13, 15, 17, 19, 48, 50 };
        this.field_199 = new byte[] { 51, 52 };
        this.field_200 = new int[][] { { 64, 111 }, { 112, 159 }, { 160, 207 }, { 208, 254 }, { 0, 255 } };
        this.field_201 = new byte[][] {
            new byte[0],
            { 2, 1, 5, 6, 7, 8, 3, 4, 0, -1, 11, 1, 4, 7, 8, 13, 12, 7 },
            { 2, 1, 5, 6, 7, 8, 3, 4, 0, -1, 12, 1, 4, 7, 8, 12, 12, 1 },
            { 2, 1, 5, 6, 7, 8, 3, 4, 0, -1, 18, 1, 4, 4, 5, 3, 8, 4 },
            { 2, 1, 5, 6, 7, 8, 3, 4, 0, 9, 8, 1, 4, 4, 5, 10, 30, 1 },
            { 0, 0, 0, 7, 0, 8, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 127 }
        };
        this.field_202 = new int[] { 640, 480, 480 };
        this.field_203 = new int[][][] {
            { { 19, 0, 1092, -450, -1320, 432, 420, 1320, 432, 420 } },
            {
                { 3, 300, 1600, -200, -1100, 630, 500, 1300, 430, 420 },
                { 4, 400, 1700, -100, -1100, 900, 300, 1300, 430, 420 },
                { 5, 500, 1800, -100, -1100, 1400, 300, 1300, 430, 420 },
                { 6, 600, 1900, 0, -1000, 1700, 500, 1300, 430, 420 },
                { 7, 700, 2000, 100, -800, 2000, 600, 1300, 430, 420 },
                { 8, 800, 2200, 100, -600, 2100, 900, 1300, 430, 420 },
                { 9, 800, 2200, 100, -500, 2100, 1000, 1300, 430, 420 },
                { 13, 800, 2200, 100, -400, 2100, 1000, 1300, 430, 420 },
                { 14, 800, 2200, 100, -400, 2200, 1100, 1300, 430, 420 },
                { 15, 700, 2200, 100, -800, 2300, 700, 1300, 430, 420 },
                { 16, 400, 1900, -200, -1200, 1400, 0, 1300, 430, 420 },
                { 17, 200, 1700, -500, -1200, 650, 100, 1300, 430, 420 },
                { 18, 100, 1400, -400, -1100, 430, 200, 1300, 430, 420 },
                { 23, 200, 1200, -400, -1100, 430, 200, 1300, 430, 420 },
                { 24, -20, 1200, -500, -1100, 430, 200, 1300, 430, 420 },
                { 25, -100, 1300, -500, -1100, 430, 200, 1300, 430, 420 },
                { 26, -200, 1300, -500, -1100, 430, 200, 1300, 430, 420 },
                { 27, -400, 1300, -500, -1100, 430, 200, 1300, 430, 420 },
                { 28, -300, 1300, -500, -1300, 430, 400, 1300, 430, 420 },
                { 29, -200, 1200, -500, -1300, 430, 400, 1300, 430, 420 },
                { 30, -200, 1200, -500, -1300, 430, 400, 1300, 430, 420 },
                { 31, -100, 1200, -500, -1300, 430, 400, 1300, 430, 420 },
                { 32, -60, 1200, -480, -1300, 430, 400, 1300, 430, 420 }
            },
            {
                { 0, 0, 1092, -450, -1320, 432, 420, 1320, 432, 420 },
                { 1, -200, 1400, -300, -1320, 432, 420, 1200, 480, 500 },
                { 2, -200, 1400, -300, -1320, 432, 420, 1200, 530, 600 },
                { 3, -300, 1600, -200, -1320, 432, 420, 1100, 630, 500 },
                { 4, -400, 1700, -100, -1320, 432, 420, 1100, 900, 300 },
                { 5, -500, 1800, -100, -1320, 432, 420, 1100, 1400, 300 },
                { 6, -600, 1900, 0, -1320, 432, 420, 1000, 1700, 500 },
                { 7, -700, 2000, 100, -1320, 432, 420, 800, 2000, 600 },
                { 8, -800, 2200, 100, -1320, 432, 420, 600, 2100, 900 },
                { 9, -800, 2200, 100, -1320, 432, 420, 500, 2100, 1000 },
                { 13, -800, 2200, 100, -1320, 432, 420, 400, 2100, 1000 },
                { 14, -800, 2200, 100, -1320, 432, 420, 400, 2200, 1100 },
                { 15, -700, 2200, 100, -1320, 432, 420, 800, 2300, 700 },
                { 16, -400, 1900, -200, -1320, 432, 420, 1200, 1400, 0 },
                { 17, -200, 1700, -500, -1320, 432, 420, 1200, 650, 100 },
                { 18, -100, 1400, -400, -1320, 432, 420, 1100, 430, 200 },
                { 23, -200, 1200, -400, -1320, 432, 420, 1100, 430, 200 },
                { 24, 20, 1200, -500, -1320, 432, 420, 1100, 430, 200 },
                { 25, 100, 1300, -500, -1320, 432, 420, 1100, 430, 200 },
                { 26, 200, 1300, -500, -1320, 432, 420, 1100, 430, 200 },
                { 27, 400, 1300, -500, -1320, 432, 420, 1100, 430, 200 },
                { 28, 300, 1300, -500, -1320, 432, 420, 1300, 430, 400 },
                { 29, 200, 1200, -500, -1320, 432, 420, 1300, 430, 400 },
                { 30, 200, 1200, -500, -1320, 432, 420, 1300, 430, 400 },
                { 31, 100, 1200, -500, -1320, 432, 420, 1300, 430, 400 },
                { 32, 60, 1200, -500, -1320, 432, 420, 1300, 430, 400 }
            },
            {
                { 0, 0, 1092, -450, -1320, 432, 420, 1320, 432, 420 },
                { 1, -20, 1500, -420, -1330, 640, 640, 1320, 432, 420 },
                { 2, -50, 1800, -400, -1260, 990, 880, 1320, 432, 420 },
                { 3, -200, 1900, -400, -1180, 1180, 1100, 1200, 600, 600 },
                { 4, -400, 1900, -400, -1100, 1360, 1320, 1200, 600, 600 },
                { 5, -450, 1900, -400, -1010, 1500, 1380, 1200, 600, 600 },
                { 6, -500, 1800, -500, -1010, 1500, 1380, 1100, 770, 400 },
                { 7, -560, 1700, -700, -1440, 1480, 1060, 940, 770, 300 },
                { 8, -650, 1600, -1100, -1850, 1480, 600, 800, 800, 300 },
                { 9, -700, 1300, -1300, -2160, 1330, -120, 620, 770, 300 },
                { 10, -800, 1100, -1400, -2280, 1000, -600, 500, 770, 300 },
                { 11, -900, 1100, -1400, -2040, 650, -1180, 500, 770, 300 },
                { 12, -600, 1100, -1400, -1010, 550, -1500, 500, 770, 300 },
                { 13, -400, 1100, -1400, -360, 530, -1300, 500, 770, 300 },
                { 14, -200, 1100, -1300, -250, 490, -800, 500, 770, 300 },
                { 15, -160, 1100, -1200, -400, 450, -300, 680, 730, 440 },
                { 16, -120, 1100, -1100, 1090, 510, -310, 770, 700, 440 },
                { 17, -110, 1100, 0, 1070, 650, -40, 840, 660, 440 },
                { 18, -100, 1100, -900, 1070, 650, 20, 920, 620, 440 },
                { 19, -70, 1100, -800, 1090, 650, 70, 1000, 590, 430 },
                { 20, -60, 1100, -700, 1170, 650, 130, 1100, 540, 430 },
                { 21, -40, 1100, -600, 1250, 650, 200, 1160, 500, 430 },
                { 22, -20, 1100, -500, 1290, 540, 310, 1200, 480, 430 }
            },
            {
                { 0, 0, 1092, -450, -1320, 432, 420, 1320, 432, 420 },
                { 1, 20, 1500, -420, -1320, 432, 420, 1330, 640, 640 },
                { 2, 50, 1800, -400, -1320, 432, 420, 1260, 990, 880 },
                { 3, 200, 1900, -400, -1200, 600, 600, 1180, 1180, 1100 },
                { 4, 400, 1900, -400, -1200, 600, 600, 1100, 1360, 1320 },
                { 5, 450, 1900, -400, -1200, 600, 600, 1010, 1500, 1380 },
                { 6, 500, 1800, -500, -1100, 770, 400, 1010, 1500, 1380 },
                { 7, 560, 1700, -700, -940, 770, 300, 1440, 1480, 1060 },
                { 8, 650, 1600, -1100, -800, 800, 300, 1850, 1480, 600 },
                { 9, 700, 1300, -1200, -620, 770, 300, 2160, 1330, -120 },
                { 10, 800, 1100, -1400, -500, 770, 300, 2280, 1000, -600 },
                { 11, 900, 1100, -1400, -500, 770, 300, 2040, 650, -1180 },
                { 12, 600, 1100, -1400, -500, 770, 300, 1010, 550, -1500 },
                { 13, 400, 1100, -1400, -500, 770, 300, 360, 530, -1300 },
                { 14, 200, 1100, -1300, -500, 770, 300, 250, 490, -800 },
                { 15, 160, 1100, -1200, -680, 730, 440, 400, 450, -300 },
                { 16, 120, 1100, -1100, -770, 700, 440, 1090, 510, -310 },
                { 17, 110, 1100, 0, -840, 660, 440, 1070, 650, -40 },
                { 18, 100, 1100, -900, -920, 620, 440, 1070, 650, 20 },
                { 19, 70, 1100, -800, -1000, 590, 430, 1090, 650, 70 },
                { 20, 60, 1100, -700, -1100, 540, 430, 1170, 650, 130 },
                { 21, 40, 1100, -600, -1160, 500, 430, 1250, 650, 200 },
                { 22, 20, 1100, -700, -1200, 480, 430, 1290, 540, 310 }
            },
            {
                { 5, 0, 1092, -450, -1320, 432, 420, 1320, 432, 420 },
                { 6, 0, 1210, -480, -1320, 432, 420, 1320, 432, 420 },
                { 7, 60, 1520, -380, -1200, 650, 390, 1280, 530, 510 },
                { 8, 120, 1800, -300, -1070, 870, 360, 1250, 630, 593 },
                { 9, 190, 2210, -230, -950, 1080, 330, 1210, 730, 680 },
                { 10, 250, 2520, -60, -830, 1300, 300, 1180, 840, 770 },
                { 11, 250, 2570, -20, -830, 1440, 300, 1140, 940, 850 },
                { 12, 122, 2450, -120, -930, 1240, 320, 1140, 940, 850 },
                { 13, 0, 2190, -240, -1020, 1040, 350, 1140, 940, 850 },
                { 14, -140, 1830, -240, -1120, 830, 370, 1140, 940, 850 },
                { 15, -270, 1560, -410, -1221, 630, 400, 1140, 900, 700 },
                { 16, -410, 1420, -290, -1320, 432, 420, 1140, 900, 680 },
                { 17, -330, 1320, -290, -1320, 432, 420, 1140, 870, 660 },
                { 18, -250, 1320, -420, -1320, 432, 420, 1140, 840, 650 },
                { 19, -170, 1320, -390, -1320, 432, 420, 1140, 800, 630 },
                { 20, -90, 1280, -480, -1320, 432, 420, 1140, 770, 610 },
                { 21, -10, 1280, -480, -1320, 432, 420, 1140, 740, 588 },
                { 22, 67, 1280, -480, -1320, 432, 420, 1140, 700, 570 },
                { 23, 150, 1280, -480, -1320, 432, 420, 1140, 700, 570 },
                { 24, 230, 1280, -480, -1320, 432, 420, 1140, 700, 570 },
                { 25, 310, 1280, -480, -1320, 432, 420, 1140, 700, 570 },
                { 28, 380, 1250, -480, -1320, 432, 420, 1140, 700, 570 },
                { 29, 380, 1200, -480, -1320, 432, 420, 1140, 700, 570 },
                { 30, 320, 1170, -480, -1320, 432, 420, 1190, 640, 530 },
                { 31, 260, 1160, -480, -1320, 432, 420, 1230, 570, 500 },
                { 32, 190, 1140, -480, -1320, 432, 420, 1280, 500, 460 },
                { 33, 130, 1130, -480, -1320, 432, 420, 1320, 432, 420 },
                { 34, 60, 1110, -480, -1320, 432, 420, 1320, 432, 420 }
            },
            {
                { 5, 0, 1092, -450, -1320, 432, 420, 1320, 432, 420 },
                { 6, 0, 1210, -480, -1320, 432, 420, 1320, 432, 420 },
                { 7, -60, 1520, -380, -1280, 530, 510, 1200, 650, 390 },
                { 8, -120, 1800, -300, -1250, 630, 593, 1070, 870, 360 },
                { 9, -190, 2210, -230, -1210, 730, 680, 950, 1080, 330 },
                { 10, -250, 2520, -60, -1180, 840, 770, 830, 1300, 300 },
                { 11, -250, 2570, -20, -1140, 940, 850, 830, 1440, 300 },
                { 12, -122, 2450, -120, -1140, 940, 850, 930, 1240, 320 },
                { 13, 0, 2190, -240, -1140, 940, 850, 1020, 1040, 350 },
                { 14, 140, 1830, -240, -1140, 940, 850, 1120, 830, 370 },
                { 15, 270, 1560, -410, -1140, 900, 700, 1221, 630, 400 },
                { 16, 410, 1420, -290, -1140, 900, 680, 1320, 432, 420 },
                { 17, 330, 1320, -290, -1140, 870, 660, 1320, 432, 420 },
                { 18, 250, 1320, -420, -1140, 840, 650, 1320, 432, 420 },
                { 19, 170, 1320, -390, -1140, 800, 630, 1320, 432, 420 },
                { 20, 90, 1280, -480, -1140, 770, 610, 1320, 432, 420 },
                { 21, 10, 1280, -480, -1140, 740, 588, 1320, 432, 420 },
                { 22, -67, 1280, -480, -1140, 700, 570, 1320, 432, 420 },
                { 23, -150, 1280, -480, -1140, 700, 570, 1320, 432, 420 },
                { 24, -230, 1280, -480, -1140, 700, 570, 1320, 432, 420 },
                { 25, -310, 1280, -480, -1140, 700, 570, 1320, 432, 420 },
                { 28, -380, 1250, -480, -1140, 700, 570, 1320, 432, 420 },
                { 29, -380, 1200, -480, -1190, 640, 530, 1320, 432, 420 },
                { 30, -320, 1170, -480, -1230, 570, 500, 1320, 432, 420 },
                { 31, -260, 1160, -480, -1280, 500, 460, 1320, 432, 420 },
                { 32, -190, 1140, -480, -1320, 432, 420, 1320, 432, 420 },
                { 33, -130, 1130, -480, -1320, 432, 420, 1320, 432, 420 },
                { 34, -60, 1110, -480, -1320, 432, 420, 1320, 432, 420 }
            },
            {
                { 0, 0, 1092, -450, -1320, 432, 420, 1320, 432, 420 },
                { 1, 70, 1100, -190, -1100, 760, 400, 1190, 410, 420 },
                { 2, 150, 1260, -90, -1070, 840, 600, 1050, 390, 420 },
                { 3, 150, 1430, -90, -1070, 780, 800, 920, 370, 420 },
                { 4, 2110, 1610, -220, -1070, 720, 1100, 850, 430, 420 },
                { 5, 1320, 1810, -240, -1070, 760, 940, 907, 710, 420 },
                { 6, 70, 1980, -260, -1070, 800, 770, 1000, 1010, 420 },
                { 7, 60, 1850, -310, -1070, 840, 600, 1080, 1150, 420 },
                { 8, 43, 1640, -360, -1160, 700, 540, 1160, 960, 420 },
                { 9, 20, 1370, -410, -1240, 570, 480, 1240, 700, 420 }
            },
            new int[0][]
        };
        this.field_204 = new byte[4];
        this.field_207 = new byte[5];
        this.field_208 = 0;
        this.field_211 = false;
        this.field_213 = new String[] {
            "0: Easy Mode: ", "1: Invincible: ", "2: Super Power: ", "3: Clear Mission", "4: Clear All", "5: Play Last",
            "6: Get All Items", "7: Get Orbs", " ", "8: Exit cheat screen"
        };
        this.field_214 = new String[] { "On", "Off" };
        this.field_215 = new boolean[3];
        this.field_216 = new int[] { 0, 6291456, 6291456, 0, 0, 6316128, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
        this.field_217 = 0;
        this.field_220 = null;
        this.field_221 = new String[][] {
            {
                "DataA1.jar", "DataA5.jar", "DataA9.jar", "DataA10.jar", "DataA21.jar", "DataA23.jar", "DataA25.jar", "DataA27.jar",
                "DataI00.jar", "DataI01.jar", "DataI02.jar", "DataI03.jar", "DataI04.jar", "DataI05.jar", "DataI06.jar",
                "DataI07.jar", "DataI08.jar", "DataI09.jar", "DataI10.jar", "DataI11.jar", "DataI12.jar", "DataA30.jar",
                "DataA31.jar", "DataA32.jar", "DataA33.jar", "DataA34.jar", "DataM00.jar", "DataM01.jar", "DataM02.jar",
                "DataM03.jar", "DataM04.jar", "DataM05.jar", "DataA40.jar", "DataA41.jar", "DataM10.jar", "DataM11.jar",
                "DataM12.jar", "DataM13.jar", "DataM14.jar", "DataM15.jar", "DataA42.jar", "DataA43.jar", "DataM20.jar",
                "DataM21.jar", "DataM22.jar", "DataM23.jar", "DataM24.jar", "DataM25.jar", "DataA44.jar", "DataA45.jar"
            },
            { "DataA13.jar", "DataA14.jar", "DataA15.jar" },
            { "DataA16.jar", "DataA17.jar", "DataA18.jar" },
            { "DataA11.jar", "DataA14.jar", "DataA17.jar" },
            { "DataA12.jar", "DataA15.jar", "DataA18.jar" }
        };
        this.field_222 = 0;
        this.field_224 = 0;
        this.field_225 = new String[53][5];
        this.field_227 = false;
        this.setFullScreenMode(true);
        this.field_159 = new a(this);
    }

    private void a(int p1, int p2) {
        this.aQ = p2;
        this.aR = p1;
    }

    public synchronized void paint(Graphics p1) {
        this.a(p1);
    }

    public void a() {
        this.z(0);
        System.gc();

        try {
            Thread.sleep(10L);
        } catch (InterruptedException e2) {
        }

        DevilMayCry_J.a.a();
    }

    public void run() {
        try {
            field_51.a();
            field_51.c(this.getKeyStates());

            if (this.field_169 != 0) {
                this.h();
                this.field_171 = this.field_170;
                this.field_170 = this.field_169;
                this.field_169 = 0;
                this.field_217 = 0;
                this.f();
                this.field_150 = null;
            }

            this.g();
            this.s();
            field_51.b();
            this.repaint();
            this.serviceRepaints();
            this.r();

            if (4000L <= Math.abs(this.field_161 - this.field_162)) {
                System.gc();
                this.field_162 = System.currentTimeMillis();
            }

            field_91++;
            Display.getDisplay(DevilMayCry_J.a).callSerially(this);
        } catch (Exception e2) {
        }
    }

    private void r() {
        this.field_160 = this.field_161;
        this.field_161 = System.currentTimeMillis();
        long v1 = this.field_161 - this.field_160;
        try {
            if (v1 < 66L) {
                Thread.sleep(66L - v1);
            } else {
                Thread.sleep(5L);
            }
        } catch (Exception e2) {
        }
    }

    public void b() {
        field_107 = new Graphics3D();
        this.d();
        this.field_163 = this.getWidth();
        this.field_164 = this.getHeight();
    }

    public void c() {
        field_69 = new Texture[2];
        field_71 = new Texture[1];
        this.N();
        this.r(4);
        this.field_154 = new AffineTrans[2];
        for (int v1 = 0; v1 < 2; v1++) {
            this.field_154[v1] = new AffineTrans();
        }
        g = new int[9];
        field_65 = new int[9];
        field_66 = new int[9];
        j = new int[9];
        field_67 = new int[9];
        field_68 = new int[9];
        m = new int[9];
        n = new int[9];
        o = new int[9];
        p = new int[9];
        q = new int[9];
        r = new int[9];

        for (int v2 = 0; v2 < 9; v2++) {
            g[v2] = 0;
            field_65[v2] = 0;
            field_66[v2] = 0;
            j[v2] = 0;
            field_67[v2] = 0;
            field_68[v2] = 0;
            m[v2] = 0;
            n[v2] = 0;
            o[v2] = 0;
            p[v2] = 4096;
            q[v2] = 4096;
            r[v2] = 4096;
        }

        if (field_63 == null) {
            field_63 = new AffineTrans();
        }

        Vector3D v3 = new Vector3D(0, 0, 1000);
        Vector3D v4 = new Vector3D(field_82, field_83, field_84 - 1000);
        Vector3D v5 = new Vector3D(0, 4096, 0);

        field_63.setViewTrans(v3, v4, v5);
        field_60 = new FigureLayout();
        field_60.setCenter(0, 0);
        field_60.setScale(4096, 4096);
        field_61 = new Effect3D();
        field_61.setLight(null);
        field_61.setSemiTransparentEnabled(false);
        field_61.setShading(0);
        field_61.setSphereMap(null);
        this.t();
        this.field_162 = System.currentTimeMillis();
    }

    public void d() {
        try {
            this.field_165 = Image.createImage("/capcom_logo.png");
            this.field_168 = new int[this.field_165.getWidth() * this.field_165.getHeight()];
            this.field_165.getRGB(
                this.field_168,
                0,
                this.field_165.getWidth(),
                0,
                0,
                this.field_165.getWidth(),
                this.field_165.getHeight()
            );
            this.field_166 = Image.createImage("/bar.png");
            this.field_167 = Image.createImage("/logo.png");
        } catch (Exception e2) {
        }
    }

    public void e() {
        field_52 = null;
        field_51 = null;
    }

    public void a(int p1) {
        this.field_169 = p1;
        a.a();
    }

    public void a(int p1, boolean p2) {
        this.field_169 = p1;
        if (p2) {
            this.c(0);
        }
    }

    // $SF: renamed from: a
    public int method_10() {
        return this.field_170;
    }

    // $SF: renamed from: b
    public int method_11() {
        return this.field_171;
    }

    // $SF: renamed from: c
    public int method_12() {
        return this.field_172;
    }

    public void b(int p1) {
        this.field_172 = p1;
    }

    public void f() {
        switch (this.method_10()) {
            case 1:
                this.H();
                return;
            case 5:
                this.X();
                return;
            case 6:
                this.ap();
                return;
            case 7:
                this.as();
                return;
            case 2:
                this.av();
                return;
            case 3:
                this.ay();
                return;
            case 8:
                this.aC();
                return;
            case 14:
                this.aD();
                return;
            case 4:
                this.aM();
                return;
            case 9:
                this.aP();
                return;
            case 10:
                this.aS();
                return;
            case 11:
                this.aV();
                return;
            case 12:
                this.aY();
                return;
            case 13:
                this.bb();
                return;
            case 16:
                this.aE();
                return;
            case 17:
                this.aF();
            default:
                return;
        }
    }

    public void g() {
        try {
            switch (this.method_10()) {
                case -2:
                    this.I();
                    break;
                case -1:
                    this.J();
                    break;
                case 5:
                    this.Z();
                    break;
                case 6:
                    this.ar();
                    break;
                case 7:
                    this.au();
                    break;
                case 2:
                    this.ax();
                    break;
                case 3:
                    this.aA();
                    break;
                case 8:
                    this.aH();
                    break;
                case 14:
                    this.aI();
                    break;
                case 4:
                    this.aO();
                    break;
                case 9:
                    this.aR();
                    break;
                case 10:
                    this.aU();
                    break;
                case 11:
                    this.aX();
                    break;
                case 12:
                    this.ba();
                    break;
                case 13:
                    this.bc();
                    break;
                case 15:
                    if (this.aQ != 0 || this.aR != 0) {
                        break;
                    }
                    this.a(1, 0);
                    break;
                case 16:
                    this.aJ();
                    break;
                case 17:
                    this.aK();
                    break;
                default:
                    break;
            }
        } catch (Exception e2) {
        }
    }

    public void h() {
        switch (this.method_10()) {
            case 1:
                this.K();
                return;
            case 5:
                this.Y();
                return;
            case 6:
                this.aq();
                return;
            case 7:
                this.at();
                return;
            case 2:
                this.aw();
                return;
            case 3:
                this.az();
                return;
            case 8:
                this.aG();
                return;
            case 4:
                this.aN();
                return;
            case 9:
                this.aQ();
                return;
            case 10:
                this.aT();
                return;
            case 11:
                this.aW();
                return;
            case 12:
                this.aZ();
                return;
            case 13:
                this.bd();
            default:
                return;
        }
    }

    public void a(Graphics p1) {
        if (field_54 || b) {
            return;
        }
        field_107.bind(p1);

        try {
            try {
                switch (this.method_10()) {
                    case -3:
                        this.t(p1);
                        break;
                    case -2:
                        this.n(p1);
                        break;
                    case -1:
                        this.p(p1);
                        break;
                    case 1:
                        this.l(p1);
                        break;
                    case 5:
                        this.m(p1);
                        break;
                    case 6:
                        this.q(p1);
                        break;
                    case 7:
                        this.r(p1);
                        break;
                    case 2:
                        this.s(p1);
                        break;
                    case 3:
                        this.u(p1);
                        break;
                    case 8:
                        this.v(p1);
                        break;
                    case 14:
                        this.w(p1);
                        break;
                    case 4:
                        this.A(p1);
                        break;
                    case 9:
                        this.B(p1);
                        break;
                    case 10:
                        this.C(p1);
                        break;
                    case 11:
                        this.D(p1);
                        break;
                    case 12:
                        this.E(p1);
                        break;
                    case 13:
                        this.F(p1);
                        break;
                    case 15:
                        this.y(p1);
                        break;
                    case 16:
                        this.x(p1);
                        break;
                    case 17:
                        this.o(p1);
                        break;
                    default:
                        break;
                }
            } catch (Throwable e2) {
                e2.printStackTrace();

                if (("" + e2).equals("java.lang.RuntimeException")) {
                    field_105 = 2;
                    this.a(12);
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }

        if (this.method_10() != -3) {
            this.b(p1);
        }

        if (field_54 || b) {
            p1.setClip(0, 0, 260, this.getHeight());
            p1.setColor(0xFFFFFF);
            p1.fillRect(0, 0, this.getWidth(), this.getHeight());
        }

        field_107.release(p1);
    }

    private void b(Graphics p1) {
        if (this.aQ != 0) {
            this.field_159.a(p1, this.field_223[this.aQ - 1], 2, this.field_164 - 16 + 1, 0, 4, 1, 0);
        }
        if (this.aR != 0) {
            this.field_159.a(p1, this.field_223[this.aR - 1], this.field_163 - 2, this.field_164 - 16 + 1, 0, 8, 1, 0);
        }
    }

    private synchronized void s() {
        int v1 = field_51.method_8();
        int v2 = 0;
        Displayable v3 = this.field_150;

        if (v1 == 131072) {
            v2 = this.aQ;
        } else if (v1 == 262144) {
            v2 = this.aR;
        } else if (v1 == 393216) {
            v2 = this.aQ;
        }

        if (this.method_10() == -1 && v1 == 262144) {
            DevilMayCry_J.a.destroyApp(false);
            DevilMayCry_J.a.notifyDestroyed();
            return;
        }

        if (v2 == 9 || v2 == 10 || v2 == 11) {
            this.field_147 = true;
        }

        switch (this.method_10()) {
            case 2:
                this.b(v2, v3);
                return;
            case 5:
                this.a(v2, v3);
                return;
            case 3:
                this.c(v2, v3);
                return;
            case 8:
                this.d(v2, v3);
                return;
            case 14:
                this.e(v2, v3);
                return;
            case 4:
                this.g(v2, v3);
                return;
            case 9:
                this.h(v2, v3);
                return;
            case 10:
                this.i(v2, v3);
                return;
            case 11:
                this.j(v2, v3);
                return;
            case 12:
                this.k(v2, v3);
                return;
            case 15:
                this.e(v2, v3);
                return;
            case 16:
                this.f(v2, v3);
            default:
                return;
        }
    }

    private void d(int p1) {
        if (p1 < 0) {
            for (int v2 = 0; v2 < 2; v2++) {
                this.field_154[v2].m00 = 0;
                this.field_154[v2].m01 = 0;
                this.field_154[v2].m02 = 0;
                this.field_154[v2].m03 = 0;
                this.field_154[v2].m10 = 0;
                this.field_154[v2].m11 = 0;
                this.field_154[v2].m12 = 0;
                this.field_154[v2].m13 = 0;
                this.field_154[v2].m20 = 0;
                this.field_154[v2].m21 = 0;
                this.field_154[v2].m22 = 0;
                this.field_154[v2].m23 = 0;
            }

            return;
        }

        this.field_154[p1].m00 = 0;
        this.field_154[p1].m01 = 0;
        this.field_154[p1].m02 = 0;
        this.field_154[p1].m03 = 0;
        this.field_154[p1].m10 = 0;
        this.field_154[p1].m11 = 0;
        this.field_154[p1].m12 = 0;
        this.field_154[p1].m13 = 0;
        this.field_154[p1].m20 = 0;
        this.field_154[p1].m21 = 0;
        this.field_154[p1].m22 = 0;
        this.field_154[p1].m23 = 0;
    }

    private void a(Graphics p1, String p2, int p3, int p4, int p5) {
        if (p5 == 0) {
            this.field_159.a(p1, p2, p3, p4, this.field_163, 4, 1, 0);
        } else if (p5 == 1) {
            this.field_159.a(p1, p2, p3, p4, this.field_163, 1, 1, 0);
        } else {
            for (int v7 = 0; v7 < p2.length(); v7 += p5) {
                int v8 = p2.length() >= v7 + p5 ? v7 + p5 : p2.length();
                this.field_159.a(p1, p2.substring(v7, v8), p3, p4, this.field_163, 4, 1, 0);
                p4 += 20;
            }
        }
    }

    private void a(Graphics p1, String p2, int p3, int p4, int p5, boolean p6, boolean p7) {
        int v8 = p7 ? 0 : 3;
        if (p5 == 0) {
            this.field_159.a(p1, p2, p3, p4, this.field_163, 4, 1, v8);
        } else if (p5 == 1) {
            this.field_159.a(p1, p2, p3, p4, this.field_163, 1, 1, v8);
        } else {
            for (int v10 = 0; v10 < p2.length(); v10 += p5) {
                int v11 = p2.length() >= v10 + p5 ? v10 + p5 : p2.length();
                this.field_159.a(p1, p2.substring(v10, v11), p3, p4, this.field_163, 4, 1, v8);
                p4 += 20;
            }
        }
    }

    private void a(Graphics p1, int p2) {
        int[][] v3 = new int[][] {
            { (this.getWidth() - field_90.getWidth()) / 2, 28 },
            { (this.getWidth() - field_90.getWidth()) / 2, 48 },
            { 127, 120 },
            { 106, 40 },
            { 0, 98 },
            new int[2]
        };
        if (field_90 != null) {
            p1.drawImage(field_90, v3[p2][0], v3[p2][1], Graphics.LEFT | Graphics.TOP);
        }
    }

    private void a(Graphics p1, String p2, int p3) {
        try {
            if (p2.equals("")) {
                return;
            }
            int[] v4 = new int[] { 1, 6, 1, 24 };
            for (int v5 = 0; v5 < 50; v5++) {
                int v6 = 250 - v5 * 5;
                p1.setColor((v6 << 16) | (v6 << 8) | v6);
                p1.fillRect(v4[0] * v5, v4[1], v4[2], v4[3]);
                p1.fillRect(this.getWidth() - v4[0] * v5 - 1, v4[1], v4[2], v4[3]);
            }

            p1.setColor(0xFFFFFF);
            p1.fillRect(0, v4[1] - 2, this.getWidth(), 2);
            p1.fillRect(0, v4[1] + v4[3] - 2, this.getWidth(), 2);
            p1.setColor(0x202020);
            p1.fillRect(0, v4[1], this.getWidth(), 1);
            p1.fillRect(0, v4[1] + v4[3], this.getWidth(), 1);
            this.b(p1, p2, 0, 7, p3);
        } catch (Exception e2) {
        }
    }

    private void c(Graphics p1) {
        p1.setColor(0x000000);
        p1.fillRect(0, 0, this.getWidth(), this.getHeight());
    }

    private void b(Graphics p1, int p2) {
        String[][][] v3 = new String[][][] {
            {
                {
                    this.field_223[214], this.field_223[215], this.field_223[166], this.field_223[216], this.field_223[217],
                    this.field_223[166], this.field_223[218], this.field_223[217], this.field_223[224], this.field_223[166],
                    this.field_223[220], this.field_223[221], this.field_223[166], this.field_223[222], this.field_223[223],
                    this.field_223[224], this.field_223[166], this.field_223[225], this.field_223[223], this.field_223[226],
                    this.field_223[166], this.field_223[227], this.field_223[223], this.field_223[228]
                },
                {
                    this.field_223[214], this.field_223[215], this.field_223[166], this.field_223[229], this.field_223[217],
                    this.field_223[166], this.field_223[230], this.field_223[217], this.field_223[224], this.field_223[166],
                    this.field_223[231], this.field_223[221], this.field_223[166], this.field_223[232], this.field_223[223],
                    this.field_223[224], this.field_223[166], this.field_223[233], this.field_223[223], this.field_223[226],
                    this.field_223[166], this.field_223[227], this.field_223[223], this.field_223[221]
                },
                {
                    this.field_223[214], this.field_223[215], this.field_223[166], this.field_223[234], this.field_223[217],
                    this.field_223[166], this.field_223[235], this.field_223[217], this.field_223[224], this.field_223[166],
                    this.field_223[236], this.field_223[221], this.field_223[166], this.field_223[237], this.field_223[223],
                    this.field_223[224], this.field_223[166], this.field_223[238], this.field_223[223], this.field_223[226],
                    this.field_223[166], this.field_223[227], this.field_223[223], this.field_223[221]
                }
            },
            {
                {
                    this.field_223[239], this.field_223[240], this.field_223[166], this.field_223[241], this.field_223[242],
                    this.field_223[166], this.field_223[243], this.field_223[244], this.field_223[166], this.field_223[245],
                    this.field_223[246], this.field_223[247], this.field_223[166], this.field_223[248], this.field_223[246],
                    this.field_223[228]
                },
                {
                    this.field_223[239], this.field_223[240], this.field_223[166], this.field_223[241], this.field_223[242],
                    this.field_223[166], this.field_223[243], this.field_223[244], this.field_223[166], this.field_223[245],
                    this.field_223[246], this.field_223[247], this.field_223[166], this.field_223[249], this.field_223[246],
                    this.field_223[226]
                },
                {
                    this.field_223[239], this.field_223[240], this.field_223[166], this.field_223[245], this.field_223[246],
                    this.field_223[247], this.field_223[166], this.field_223[250], this.field_223[246], this.field_223[226]
                }
            }
        };
        int v4 = p2 == 0 ? A[1] : A[2];

        this.a(p1, p2 == 0 ? this.field_223[12 + v4] : this.field_223[15 + v4], 0);
        this.a(p1, v3[p2 != 0 ? 1 : 0][v4], 36, 3, 14, 4);
    }

    private void b(Graphics p1, String p2, int p3, int p4, int p5) {
        String v6 = p2.toUpperCase().replace('V', 'U').replace('&', 'B').replace('K', 'R').replace('Q', 'O').replace('Ó', 'O').replace('Ä', 'A').replace('Í', 'I');
        int v7 = 0;
        int v9 = 0;

        try {
            for (; v9 < v6.length(); v9++) {
                char v13 = v6.charAt(v9);
                if (v13 == ' ') {
                    v7 += 8;
                } else {
                    int v14 = this.a(v13);
                    if (v14 != -1) {
                        v7 += this.field_176[v14][2] - 2;
                    }
                }
            }

            int v11 = (this.getWidth() - v7) / 2;
            for (int v12 = 0; v12 < v6.length(); v12++) {
                char v16 = v6.charAt(v12);
                if (v16 == ' ') {
                    v11 += 8;
                } else {
                    int v18 = this.a(v16);
                    if (v18 != -1) {
                        this.a(v18, p3 + v11, p4, 0, p5);
                        v11 += this.field_176[v18][2] - 2;
                    }
                }
            }

            this.n(field_107);
        } catch (Exception e2) {
        }

        field_107.flush();
    }

    private int a(char p1) {
        int v2 = -1;
        if ('A' <= p1 && p1 <= 'Z') {
            v2 = 51 + p1 - 65;
        } else if ('a' <= p1 && p1 <= 'z') {
            v2 = 51 + p1 - 97;
        }

        return v2;
    }

    private int a(Graphics p1, int p2, boolean p3) {
        int[][] v4 = new int[][] {
            { 2, 4, 236, 38, 1, 16777215, 6291456 },
            { 2, 4, 236, 26, 1, 16777215, 6291456 },
            { 2, 4, 236, 26, 1, 16777215, 6291456 },
            { 2, 144, 236, 94, 1, 16777215, 0 },
            { 2, 144, 236, 94, 1, 16777215, 0 },
            { 146, 54, 52, 52, 1, 16777215, 0 },
            { 2, 168, 236, 24, 1, 16777215, 0 },
            { 2, 54, 236, 158, 1, 16777215, 0 },
            { 2, 68, 236, 134, 1, 16777215, 0 },
            { 2, 68, 236, 116, 1, 16777215, 0 },
            { 2, 32, 236, 43, 1, 16777215, 0 },
            { 2, 74, 236, 43, 1, 16777215, 0 },
            { 2, 116, 180, 43, 1, 16777215, 0 },
            { 2, 44, 180, 43, 1, 16777215, 0 },
            { 2, 86, 180, 43, 1, 16777215, 0 },
            { 2, 128, 236, 43, 1, 16777215, 0 },
            { 2, 200, 236, 38, 1, 16777215, 0 },
            { 2, 186, 236, 52, 1, 16777215, 0 },
            { 2, 172, 236, 66, 1, 16777215, 0 }
        };
        if (p3) {
            this.a(p1, v4[p2][0], v4[p2][1], v4[p2][2], v4[p2][3], v4[p2][6]);
        }
        return v4[p2][1] + v4[p2][4] * 6;
    }

    private void a(Graphics p1, int p2, int p3, int p4) {
        String[] v5 = new String[2];
        byte v6 = 0;

        for (int v7 = 0; v7 < p4; v7++) {
            int v8 = this.field_176[p3 + v7][4];
            int v9 = this.field_176[p3 + v7][5];

            switch (p2) {
                case 1:
                    v6 = this.field_148.k[A[p2]];
                    v5[0] = this.field_223[12 + v7];
                    v5[1] = this.field_223[18 + A[p2]];
                    break;
                case 2:
                    v6 = this.field_148.l[A[p2]];
                    v5[0] = this.field_223[15 + v7];
                    v5[1] = this.field_223[21 + A[p2]];
                    break;
                case 0:
                    v6 = this.field_148.m[A[p2]];
                    v5[0] = this.field_223[24 + v7];
                    v5[1] = this.field_223[29 + A[p2]];
                    break;
                default:
                    break;
            }

            if (A[p2] == v7) {
                for (int v15 = v8 + this.field_176[p3 + v7][2] + 4; v15 < this.getWidth() - 9; v15++) {
                    int v16 = v15 - v8 + this.field_176[p3 + v7][2] + 4;
                    if (v16 > 255) {
                        v16 = 255;
                    }
                    p1.setColor(v16 << 16);
                    p1.fillRect(v15, v9, 1, this.field_176[p3 + v7][3]);
                }
            }

            p1.setColor(0xFFFFFF);

            if (this.method_45(p3 + v7 - 85)) {
                this.e(p3 + v7);
                this.a(
                    p1,
                    v5[0],
                    v8 + this.field_176[p3 + v7][2] + 10,
                    v9 + ((this.field_176[p3 + v7][3] - 18) >> 1),
                    0,
                    true,
                    true
                );
            } else {
                this.a(93, v8, v9);
                this.a(
                    p1,
                    "??????",
                    v8 + this.field_176[p3 + v7][2] + 10,
                    v9 + ((this.field_176[p3 + v7][3] - 18) >> 1),
                    0,
                    true,
                    true
                );
            }

            p1.setColor(A[p2] == v7 ? 0xFF0000 : 0xFFFFFF);
            p1.fillRect(9, v9 + this.field_176[p3 + v7][3], this.getWidth() - 18, 1);
        }

        this.a(
            p1,
            new String[] { this.field_223[148] + this.field_223[168] + (v6 + 1), v5[1] },
            176,
            17,
            4,
            true,
            0
        );
        if (am < 0) {
            this.c(p1, 5);
        } else {
            this.c(p1, 1);
        }
    }

    private void c(Graphics p1, int p2) {
        String[] v3 = new String[] { "[scr]" + this.field_223[43 + p2] };
        a v4 = this.field_159;
        int v5 = a.a(this.field_223[43 + p2]) <= this.field_163 - 2 ? 1 : 4;

        this.field_159.a(p1, 1, this.field_164 - 18 - 18 - 3, this.field_163 - 2, 1, v3, false, v5, 0);
    }

    private void d(Graphics p1) {
        p1.setColor(0xFFFFFF);

        String[] v2 = new String[2];
        int v3 = 0;

        try {
            for (; v3 < 3; v3++) {
                if ((field_75[field_98].b[v3 * 5 + 1] & 0xff) != field_115[0]) {
                    continue;
                }

                if (field_75[field_98].b[v3 * 5] == -1) {
                    v2[0] = this.field_223[31];
                    v2[1] = this.field_223[166] + this.field_223[37];
                    break;
                }

                if (field_75[field_98].b[v3 * 5 + 3] <= 0) {
                    continue;
                }
                v2[0] = this.field_223[31 + field_75[field_98].b[v3 * 5 + 3]];

                if (field_75[field_98].b[v3 * 5 + 3] == 3) {
                    v2[1] = field_75[field_98].b[v3 * 5 + 4]
                        + this.field_223[166]
                        + this.field_223[31 + field_75[field_98].b[v3 * 5 + 3] + 6];
                    break;
                }

                if (field_75[field_98].b[v3 * 5 + 3] == 1) {
                    v2[1] = field_75[field_98].b[v3 * 5 + 4]
                        + this.field_223[166]
                        + this.field_223[31 + field_75[field_98].b[v3 * 5 + 3] + 6];
                    break;
                }

                v2[1] = this.field_223[31 + field_75[field_98].b[v3 * 5 + 3] + 6];
                break;
            }

            this.a(p1, v2, 224, 3, 4, 4);
        } catch (Exception e2) {
        }
    }

    private void e(Graphics p1) {
        if (W >= 0) {
            this.a(
                p1,
                new String[] { this.field_223[52 + (W - 1)] + this.field_223[166] + this.field_223[157] },
                224,
                3,
                4,
                4
            );
        }
    }

    private void a(Graphics p1, int p2, int p3, boolean p4) {
        int v5 = this.field_176[42][2];
        int v6 = this.field_176[42][3];
        int[] v7 = new int[10];
        int[][] v8 = new int[2][50];

        for (int v9 = 0; v9 < 10; v9++) {
            v7[v9] = 0;
        }
        p1.setColor(0xFFFFFF);
        boolean v10 = true;
        for (int v11 = 0; v11 < 50; v11++) {
            if (this.field_148.field_19[v11] != 2) {
                v10 = false;
                break;
            }
        }

        for (int v13 = 0; v13 < 50; v13++) {
            v7[field_77[v13].a[0]]++;
        }

        for (int v15 = 0; v15 < 50; v15++) {
            v8[0][v15] = 15 + (field_77[v15].a[0] - field_77[0].a[0]) * 23;
            v8[1][v15] = 120 - (v7[field_77[v15].a[0]] + (v7[field_77[v15].a[0]] - 1)) * 6 / 2 + field_77[v15].a[1] * 2 * 6;
        }

        byte v16 = 0;
        for (int v17 = 9; v17 >= 0; v17--) {
            if (this.field_148.d[v17] != 0) {
                v16 = this.field_148.d[v17];
                break;
            }
        }

        for (int v19 = 0; v19 < 50; v19++) {
            int v24 = v10 ? 44 : 43;
            if (v16 == v19 && p3 < 0) {
                if (!v10) {
                    v24 = 43;
                }
            } else if (this.method_46(v19)) {
                if (!v10) {
                    v24 = 48;
                }
            } else if (this.field_148.field_19[v19] == 2) {
                v24 = 44;
            } else {
                v24 = 42 + this.field_148.field_19[v19];
                if (v24 == 46) {
                    v24 = 45;
                }
            }

            if (p2 >= 0 && v19 == field_77[field_96].a[2 + p2] && field_91 % 15 < 10) {
                v24 = p2 == 1 && !p4 ? 46 : 43;
            }

            if (p3 >= 0) {
                if (field_77[p3].a[3] != -1) {
                    if ((v19 == p3 || v19 == field_77[p3].a[3]) && field_91 % 15 < 10) {
                        v24 = 43;
                    }
                } else if ((v19 == p3 || v19 == field_77[p3].a[2]) && field_91 % 15 < 10) {
                    v24 = 43;
                }
            }

            if (v24 == 44 && this.field_148.field_20[v19] <= 2) {
                v24 = 47;
            }
            this.a(
                v24,
                v8[0][v19] - (this.field_176[v24][2] >> 1),
                v8[1][v19] - (this.field_176[v24][3] >> 1)
            );
        }

        this.n(field_107);
        field_107.flush();

        if (p3 >= 0) {
            byte v22 = field_77[p3].a[3];
            if (v22 == -1) {
                v22 = field_77[p3].a[2];
            }
            p1.setColor(field_91 % 15 >= 10 ? 0x606060 : 0xE50000);
            p1.drawLine(v8[0][p3] + (v5 >> 1) - 1, v8[1][p3], v8[0][p3] + (v5 >> 1), v8[1][p3]);
            p1.drawLine(v8[0][p3] + (v5 >> 1), v8[1][p3], v8[0][v22] - (v5 >> 1) - 1, v8[1][v22]);
            p1.drawLine(v8[0][v22] - (v5 >> 1) - 1, v8[1][v22], v8[0][v22] - (v5 >> 1), v8[1][v22]);
        } else {
            for (int v21 = 0; v21 < 50; v21++) {
                if (this.field_148.field_19[v21] == 0) {
                    continue;
                }

                for (int v27 = 0; v27 < 2; v27++) {
                    byte v31 = field_77[v21].a[2 + v27];
                    if (v31 <= 0) {
                        continue;
                    }

                    if (this.method_46(v21) && this.method_46(v31) && this.field_148.field_19[v31] != 0) {
                        if (v10) {
                            continue;
                        }
                        p1.setColor(0xFFFFFF);
                    } else {
                        if (field_96 != v21 || p2 != v27) {
                            continue;
                        }
                        p1.setColor(field_91 % 15 >= 10 ? 0x606060 : 0xE50000);
                    }

                    p1.drawLine(v8[0][v21] + (v5 >> 1) - 2, v8[1][v21], v8[0][v21] + (v5 >> 1), v8[1][v21]);
                    p1.drawLine(v8[0][v21] + (v5 >> 1), v8[1][v21], v8[0][v31] - (v5 >> 1) - 1, v8[1][v31]);
                    p1.drawLine(v8[0][v31] - (v5 >> 1) - 1, v8[1][v31], v8[0][v31] - (v5 >> 1) + 1, v8[1][v31]);
                }
            }
        }

        if (p3 < 0) {
            this.a(49, v8[0][field_96] + this.field_176[49][4], v8[1][field_96] + this.field_176[49][5]);
        }

        for (int v26 = 2; v26 < 7; v26++) {
            if (this.field_148.n[v26] < 1) {
                continue;
            }
            this.a(50, this.field_176[50][4] + this.field_176[50][2] * v26, this.field_176[50][5] - 50);
            this.n(field_107);
            field_107.flush();
            if (this.field_148.n[v26] == 2) {
                this.a(97, this.field_176[50][4] + this.field_176[50][2] * v26, this.field_176[50][5] - 50);
            }
        }

        this.n(field_107);
        field_107.flush();
    }

    private void d(Graphics p1, int p2) {
        int v3 = (int) (System.currentTimeMillis() / 50L % 30L);
        if (v3 < 0 || v3 >= 24) {
            return;
        }
        if (v3 > 12) {
            v3 = 24 - v3;
        }

        for (int v5 = 0; v5 < 20; v5++) {
            int v6 = v3 * 10 + 95 - (20 - v5) * 5;
            if (v6 < 12) {
                v6 = 12;
            }
            p1.setColor((v6 << 16) | ((12 - v3) << 8) | (12 - v3));
            p1.fillRect(v5 % 40 * 6, p2 - 2, 6, 20);
            p1.fillRect((40 - v5 % 40 - 1) * 6, p2 - 2, 6, 20);
        }
    }

    // $SF: renamed from: a
    private String[] method_13() {
        String[] v1 = new String[6];
        int v2;

        if (field_96 >= 50) {
            v1[0] = field_74.b[0];
            v2 = 1;
        } else {
            v2 = 1;
            v1[0] = this.field_223[58 + field_74.field_32[6]];
            if (field_74.field_32[6] <= 0) {
            }

            byte v4 = 0;
            int v7;

            if (field_74.field_32[8] == 1) {
                v7 = field_74.field_32[9];
            } else if (field_74.field_32[8] != 3) {
                v7 = v4;
            } else {
                v7 = field_74.field_32[9] * 10;
            }

            String v9 = "";
            if (v7 > 0) {
                v9 = v9 + v7 + this.field_223[166];
            }

            if (field_74.field_32[8] == 1) {
                v1[v2++] = v9 + this.field_223[68 + field_74.field_32[8]];
            } else if (field_74.field_32[8] == 3) {
                v1[v2++] = v9 + this.field_223[68 + field_74.field_32[8]];
            } else {
                v1[v2++] = this.field_223[68 + field_74.field_32[8]];
            }
        }

        String[] v5 = new String[v2];
        for (int v6 = 0; v6 < v2; v6++) {
            v5[v6] = v1[v6];
        }
        return v5;
    }

    private void f(Graphics p1) {
        int[][] v2 = new int[][] { { 36, 16, 108, 5, 3, 1 }, { 21, 248, 198, 4, 2, 0 } };
        int v3 = field_127[0][2] * v2[0][2] / field_127[0][3];
        int v4 = Math.abs(field_91 % 21 - 10);

        if (v3 < v2[0][2] * 2 / 10) {
            p1.setColor(field_74.field_32[6] == 7 ? this.a(11184810, 9578383, v4, 10) : 12267302);
            p1.fillRect(v2[0][0], v2[0][1], v3, v2[0][3]);
            p1.setColor(field_74.field_32[6] == 7 ? this.a(13421772, 11035816, v4, 10) : 15688547);
            p1.fillRect(v2[0][0], v2[0][1] + 1, v3, v2[0][4]);
            p1.setColor(field_74.field_32[6] == 7 ? this.a(16777215, 12422335, v4, 10) : 16759229);
            p1.fillRect(v2[0][0], v2[0][1] + 2, v3, v2[0][5]);
        } else {
            p1.setColor(field_74.field_32[6] == 7 ? this.a(11184810, 9578383, v4, 10) : 5483828);
            p1.fillRect(v2[0][0], v2[0][1], v3, v2[0][3]);
            p1.setColor(field_74.field_32[6] == 7 ? this.a(13421772, 11035816, v4, 10) : 9757296);
            p1.fillRect(v2[0][0], v2[0][1] + 1, v3, v2[0][4]);
            p1.setColor(field_74.field_32[6] == 7 ? this.a(16777215, 12422335, v4, 10) : 13893561);
            p1.fillRect(v2[0][0], v2[0][1] + 2, v3, v2[0][5]);
        }

        this.e(15);
        this.e(16);

        if (field_128[0] != -1) {
            int v17 = field_127[1][2] * v2[1][2] / field_127[1][3];
            p1.setColor(0xAA0000);
            p1.fillRect(v2[1][0], v2[1][1], v17, v2[1][3]);
            p1.setColor(0xDA0000);
            p1.fillRect(v2[1][0], v2[1][1] + 1, v17, v2[1][4]);
            this.e(33);
            this.e(34);
            this.a(34, (this.field_176[34][2] - 2) * 1 + this.field_176[34][4], this.field_176[34][5]);
            this.a(34, (this.field_176[34][2] - 2) * 2 + this.field_176[34][4], this.field_176[34][5]);
            this.e(35);
        }
    }

    private int a(int p1, int p2, int p3, int p4) {
        return (((((p1 & 0xff0000) >> 16) * p3 + ((p2 & 0xff0000) >> 16) * (p4 - p3)) / p4) << 16) | (((((p1 & 0xff00) >> 8) * p3 + ((p2 & 0xff00) >> 8) * (p4 - p3)) / p4) << 8) | ((((p1 & 0xff) >> 0) * p3 + ((p2 & 0xff) >> 0) * (p4 - p3)) / p4);
    }

    private void g(Graphics p1) {
        int[] v2 = new int[] { C[1] / 10000 % 10, C[1] / 1000 % 10, C[1] / 100 % 10, C[1] / 10 % 10, C[1] % 10 };
        boolean v3 = false;

        for (int v4 = 0; v4 < 5; v4++) {
            if (v2[v4] != 0 || v4 == 4) {
                v3 = true;
            }
            if (v3) {
                this.a(4 + v2[v4], (this.field_176[4][2] - 1) * v4 + this.field_176[4][4], this.field_176[4][5]);
            }
        }

        this.e(17);
    }

    private void h(Graphics p1) {
        if (field_74.field_32[8] == 1) {
            int v2 = field_74.field_32[9] - C[4];
            if (v2 < 0) {
                v2 = 0;
            }
            int[] v4 = new int[] { 35, 226 };
            for (int v5 = 0; v5 < (v2 < 100 ? 0 : 1) + (v2 < 10 ? 0 : 1) + 1; v5++) {
                if (v5 == 2) {
                    this.a(4 + v2 / 100, v4[0], v4[1]);
                }
                if (v5 == 1) {
                    this.a(4 + v2 % 100 / 10, v4[0] + this.field_176[4][2], v4[1]);
                }
                if (v5 == 0) {
                    this.a(4 + v2 % 10, v4[0] + this.field_176[4][2] + this.field_176[4][2], v4[1]);
                }
            }

            this.e(38);
        }
    }

    private void i(Graphics p1) {
        this.a(85 + this.field_148.e[1], 8, 262);
        this.a(88 + this.field_148.e[2], 48, 262);
        p1.drawRegion(
            f,
            0,
            this.field_148.e[0] * 40,
            100,
            40,
            Sprite.TRANS_NONE,
            this.field_163 - 100,
            260,
            Graphics.LEFT | Graphics.TOP
        );
    }

    private void j(Graphics p1) {
        if (field_74.field_32[6] == 1) {
            int[][] v2 = new int[][] { { 19, 226 }, { 50, 226 }, { 83, 226 }, { 43, 229, 74, 229 }, { 115, 226 }, { 127, 226 } };
            int v3 = (field_74.field_32[7] & 0xff) * 10 * 10 - C[0];

            if (v3 < 0) {
                v3 = 0;
            }
            this.a(4 + v3 / 600 / 10, v2[0][0], v2[0][1]);
            this.a(4 + v3 / 600 % 10, v2[0][0] + this.field_176[4][2], v2[0][1]);
            this.a(4 + v3 / 10 % 60 / 10, v2[1][0], v2[1][1]);
            this.a(4 + v3 / 10 % 60 % 10, v2[1][0] + this.field_176[4][2], v2[1][1]);
            this.a(4 + v3 % 10, v2[2][0], v2[2][1]);

            if (field_128[0] == -1 || field_127[1][1] != 0) {
                if (v3 != 0 && field_55 == 0) {
                    this.a(4 + (1 + 3 * (field_91 % 3)), v2[2][0] + this.field_176[4][2], v2[2][1]);
                } else {
                    this.a(4, v2[2][0] + this.field_176[4][2], v2[2][1]);
                }
            } else {
                this.a(4, v2[2][0] + this.field_176[4][2], v2[2][1]);
            }

            this.a(14, v2[3][0], v2[3][1]);
            this.a(14, v2[3][2], v2[3][3]);
            this.e(v3 < 300 ? 37 : 36);
        }
    }

    private void k(Graphics p1) {
        int[] v2 = new int[] { 179, 68, 39, 2 };
        if (z[0] != 0) {
            int v3 = z[0] - 1;
            if (z[2] >= 8) {
                int v4 = (z[1] - this.field_178[v3][1]) * v2[2] / (this.field_178[z[0]][1] - this.field_178[v3][1]);
                if (v4 < v2[2] * 4 / 10) {
                    p1.setColor(0xE50000);
                } else {
                    p1.setColor(0xE5A700);
                }
                p1.fillRect(v2[0], v2[1], v4, v2[3]);
                this.e(18);
            }

            if (z[2] >= 0) {
                if (z[2] < 4) {
                    this.a(
                        19 + v3,
                        this.field_176[19 + v3][4] + (4 - z[2]) * 50,
                        this.field_176[19 + v3][5] - (4 - z[2]) * 2,
                        4,
                        0
                    );
                } else if (z[2] < 8) {
                    this.a(19 + v3, this.field_176[19 + v3][4], this.field_176[19 + v3][5], 8 - z[2], 0);
                } else {
                    this.e(19 + v3);
                }
            }

            if (z[2] >= 4) {
                if (z[2] < 8) {
                    this.a(
                        26 + v3,
                        this.field_176[26 + v3][4] + (8 - z[2]) * 50,
                        this.field_176[26 + v3][5] - (8 - z[2]) * 2,
                        8,
                        0
                    );
                } else if (z[2] < 12) {
                    this.a(26 + v3, this.field_176[26 + v3][4], this.field_176[26 + v3][5], 12 - z[2], 0);
                } else {
                    this.e(26 + v3);
                }
            }
        }
    }

    // $SF: renamed from: a
    private AffineTrans method_14(int p1) {
        AffineTrans v2 = new AffineTrans();
        AffineTrans v3 = new AffineTrans();
        AffineTrans v4 = new AffineTrans();
        AffineTrans v5 = new AffineTrans();

        v5.m00 = p[p1];
        v5.m01 = 0;
        v5.m02 = 0;
        v5.m03 = g[p1];
        v5.m10 = 0;
        v5.m11 = q[p1];
        v5.m12 = 0;
        v5.m13 = field_65[p1];
        v5.m20 = 0;
        v5.m21 = 0;
        v5.m22 = r[p1];
        v5.m23 = -field_66[p1];
        v2.rotationX(m[p1]);
        v3.rotationY(n[p1]);
        v4.rotationZ(o[p1]);
        v2.multiply(v3, v2);
        v2.multiply(v2, v4);
        v5.multiply(v5, v2);
        return v5;
    }

    // $SF: renamed from: a
    private void method_15(int p1, int p2, int p3, int p4) {
        field_64 = this.method_14(p1);

        if (p2 != 0) {
            g[p1] += (field_64.m00 * p2) >> 12;
            field_65[p1] += (field_64.m10 * p2) >> 12;
            field_66[p1] -= (field_64.m20 * p2) >> 12;
        }

        if (p3 != 0) {
            g[p1] += (field_64.m01 * p3) >> 12;
            field_65[p1] += (field_64.m11 * p3) >> 12;
            field_66[p1] -= (field_64.m21 * p3) >> 12;
        }

        if (p4 != 0) {
            g[p1] += (field_64.m02 * p4) >> 12;
            field_65[p1] += (field_64.m12 * p4) >> 12;
            field_66[p1] -= (field_64.m22 * p4) >> 12;
        }
    }

    private void a(Graphics3D p1) {
        for (int v2 = 0; v2 < 4; v2++) {
            if (field_127[v2][0] < 0 || !field_118[v2] || field_127[v2][13] == 1) {
                continue;
            }
            if (field_128[0] == -1) {
                field_73[field_127[v2][0]].setPosture(field_72[field_127[v2][0]], s[v2], u[v2] * 65536);
            } else {
                field_73[v2].setPosture(field_72[v2], s[v2], u[v2] * 65536);
            }
            this.d(0);
            field_64 = this.method_14(v2);
            this.field_154[0].multiply(field_62, field_64);
            field_57.setAffineTrans(this.field_154[0]);
            if (field_128[0] == -1) {
                p1.renderFigure(field_73[field_127[v2][0]], 0, 0, field_57, field_58);
            } else {
                p1.renderFigure(field_73[v2], 0, 0, field_57, field_58);
            }
        }
    }

    private void b(Graphics3D p1) {
        try {
            if (field_129[1] == 1) {
                field_73[6].setPosture(field_72[5], s[5], u[5] * 65536);
                field_64 = this.method_14(7);
                this.d(0);
                this.field_154[0].multiply(field_62, field_64);
                field_57.setAffineTrans(this.field_154[0]);
                p1.renderFigure(field_73[6], 0, 0, field_57, field_58);
                if (field_55 == 0) {
                    u[5]++;
                }
                int v2 = field_72[5].getNumFrame(s[5]);
                if (u[5] * 65536 > v2) {
                    field_129[1] = 0;
                }
            }
        } catch (Exception e2) {
        }
    }

    private void c(Graphics3D p1) {
        this.d(0);
        field_64 = this.method_14(4);
        this.field_154[0].multiply(field_62, field_64);
        field_57.setAffineTrans(this.field_154[0]);
        p1.renderFigure(field_73[5], 0, 0, field_57, field_58);
    }

    private void a(Graphics3D p1, int p2) {
        Vector3D v3 = new Vector3D(0, 0, 1000);
        Vector3D v4 = new Vector3D(0, 0, -1000);
        Vector3D v5 = new Vector3D(0, 4096, 0);

        field_62.setViewTrans(v3, v4, v5);
        this.d(0);
        this.d(1);
        this.field_154[1].m00 = 4096;
        this.field_154[1].m11 = 4096;
        this.field_154[1].m22 = 4096;
        this.field_154[0].multiply(field_62, this.field_154[1]);
        field_57.setAffineTrans(this.field_154[0]);

        int[] v7;
        Vector3D[] v6 = new Vector3D[] {
            new Vector3D((v7 = new int[] { -620, 620, -800, 800 })[0], v7[2], -50), new Vector3D(v7[1], v7[2], -50),
            new Vector3D(v7[1], v7[3], -50), new Vector3D(v7[0], v7[3], -50)
        };
        int[] v8 = new int[] { v6[0].x, v6[0].y, v6[0].z, v6[1].x, v6[1].y, v6[1].z, v6[2].x, v6[2].y, v6[2].z, v6[3].x, v6[3].y, v6[3].z };
        int[][] v9 = new int[][] { { 16711680 }, { 11141120 }, new int[1], { 16775065 }, { 16773632 }, { 7196662 }, { 44783 } };
        int[] v10 = new int[] { 67110944 };

        p1.renderPrimitives(null, 0, 0, field_57, field_58, v10[0], 1, v8, this.field_155, this.field_155, v9[p2]);
    }

    private void a(Graphics3D p1, int p2, int p3, int p4, boolean p5, boolean p6, boolean p7) {
        this.d(0);
        this.d(1);
        this.field_154[1].m00 = 4096;
        this.field_154[1].m11 = 4096;
        this.field_154[1].m22 = 4096;
        this.field_154[0].multiply(field_62, this.field_154[1]);
        field_57.setAffineTrans(this.field_154[0]);

        Vector3D[] v8 = new Vector3D[4];
        int[] v9 = new int[] { 500, 1600, -50 };
        int v12;
        int[] v10 = new int[] { 0, 0, 0, (v12 = field_62.m03), 0, 0, 0, 0, 0, 0, 0, 0 };

        v10[0] = v12;
        int v13 = field_62.m13;
        v10[4] = v13;
        v10[1] = v13;
        int v14 = field_62.m23;
        v10[5] = v14;
        v10[2] = v14;
        v10[0] -= (field_62.m20 * v9[2]) >> 12;
        v10[1] -= (field_62.m21 * v9[2]) >> 12;
        v10[2] -= (field_62.m22 * v9[2]) >> 12;
        v10[3] = v10[0];
        v10[4] = v10[1];
        v10[5] = v10[2];
        v10[0] -= (field_62.m00 * v9[0]) >> 12;
        v10[1] -= (field_62.m01 * v9[0]) >> 12;
        v10[2] -= (field_62.m02 * v9[0]) >> 12;
        v10[3] += (field_62.m00 * v9[0]) >> 12;
        v10[4] += (field_62.m01 * v9[0]) >> 12;
        v10[5] += (field_62.m02 * v9[0]) >> 12;
        v10[6] = v10[3];
        v10[7] = v10[4];
        v10[8] = v10[5];
        v10[9] = v10[0];
        v10[10] = v10[1];
        v10[11] = v10[2];
        v10[0] += (field_62.m10 * v9[1]) >> 12;
        v10[1] += (field_62.m11 * v9[1]) >> 12;
        v10[2] += (field_62.m12 * v9[1]) >> 12;
        v10[3] += (field_62.m10 * v9[1]) >> 12;
        v10[4] += (field_62.m11 * v9[1]) >> 12;
        v10[5] += (field_62.m12 * v9[1]) >> 12;
        v10[6] -= (field_62.m10 * v9[1]) >> 12;
        v10[7] -= (field_62.m11 * v9[1]) >> 12;
        v10[8] -= (field_62.m12 * v9[1]) >> 12;
        v10[9] -= (field_62.m10 * v9[1]) >> 12;
        v10[10] -= (field_62.m11 * v9[1]) >> 12;
        v10[11] -= (field_62.m12 * v9[1]) >> 12;

        int v15 = 255 / p3 * p2;
        int[] v16 = new int[1];

        if (p5) {
            v16[0] |= (v15 << 16);
        }
        if (p6) {
            v16[0] |= (v15 << 8);
        }
        if (p7) {
            v16[0] |= v15;
        }
        int[] v17 = new int[] { 67111104, 67111136, 67111072 };
        p1.renderPrimitives(null, 0, 0, field_57, field_58, v17[p4], 1, v10, this.field_155, this.field_155, v16);
    }

    private void d(Graphics3D p1) {
        int[] v2 = new int[] { 0, 1, 2, 1 };
        int v3 = 0;

        for (int v4 = 0; v4 < 18; v4++) {
            if (field_132[v4][0] >= 3) {
                v3++;
            }
        }

        if (v3 > 0) {
            this.d(0);
            this.d(1);
            this.field_154[1] = this.method_14(4);
            this.field_154[0].multiply(field_62, this.field_154[1]);
            field_57.setAffineTrans(this.field_154[0]);
            int v6 = 0;
            for (int v7 = 0; v7 < 18; v7++) {
                if (field_132[v7][0] < 3) {
                    continue;
                }

                int v9 = v6 * 12;
                int v10 = v6 * 8;
                int v11 = 100;
                int v12 = 0;

                if (field_132[v7][1] == 0) {
                    if (field_132[v7][2] >= 10) {
                        v11 *= 3;
                    }
                } else if (field_132[v7][1] == 1) {
                    v12 = 1;
                    if (field_132[v7][2] >= 1000) {
                        v11 *= 3;
                    }
                }

                int[] v15 = x;
                int[] v16 = x;
                int v17 = field_131[v7].x;

                v16[v9 + 3] = v17;
                v15[v9] = v17;

                int[] v18 = x;
                int[] v19 = x;
                int v20 = field_131[v7].y;

                v19[v9 + 4] = v20;
                v18[v9 + 1] = v20;

                int[] v21 = x;
                int[] v22 = x;
                int v23 = field_131[v7].z;

                v22[v9 + 5] = v23;
                v21[v9 + 2] = v23;
                x[v9] -= (field_62.m00 * (v11 >> 1)) >> 12;
                x[v9 + 1] -= (field_62.m01 * (v11 >> 1)) >> 12;
                x[v9 + 2] -= (field_62.m02 * (v11 >> 1)) >> 12;
                x[v9 + 3] += (field_62.m00 * (v11 >> 1)) >> 12;
                x[v9 + 4] += (field_62.m01 * (v11 >> 1)) >> 12;
                x[v9 + 5] += (field_62.m02 * (v11 >> 1)) >> 12;
                x[v9 + 6] = x[v9 + 3];
                x[v9 + 7] = x[v9 + 4];
                x[v9 + 8] = x[v9 + 5];
                x[v9 + 9] = x[v9];
                x[v9 + 10] = x[v9 + 1];
                x[v9 + 11] = x[v9 + 2];
                x[v9 + 6] -= (field_62.m10 * v11) >> 12;
                x[v9 + 7] -= (field_62.m11 * v11) >> 12;
                x[v9 + 8] -= (field_62.m12 * v11) >> 12;
                x[v9 + 9] -= (field_62.m10 * v11) >> 12;
                x[v9 + 10] -= (field_62.m11 * v11) >> 12;
                x[v9 + 11] -= (field_62.m12 * v11) >> 12;
                y[v10] = this.field_176[v12][0];
                y[v10 + 1] = this.field_176[v12][1] + this.field_176[v12][3];
                y[v10 + 2] = this.field_176[v12][0] + this.field_176[v12][2];
                y[v10 + 3] = y[v10 + 1];
                y[v10 + 4] = y[v10 + 2];
                y[v10 + 5] = this.field_176[v12][1];
                y[v10 + 6] = y[v10];
                y[v10 + 7] = y[v10 + 5];
                v6++;
            }

            p1.renderPrimitives(
                field_71[0],
                0,
                0,
                field_57,
                field_58,
                67121344,
                v3,
                x,
                this.field_155,
                y,
                this.field_156
            );
        }
    }

    private void e(Graphics3D p1) {
        int[] v2 = new int[] { 0, 1, 2, 1 };
        int v3 = 0;

        for (int v4 = 0; v4 < 2; v4++) {
            if (field_135[v4][0] >= 1) {
                v3++;
            }
        }

        if (v3 > 0) {
            this.d(0);
            this.d(1);
            this.field_154[1] = this.method_14(4);
            this.field_154[0].multiply(field_62, this.field_154[1]);
            field_57.setAffineTrans(this.field_154[0]);

            int[] v6 = new int[v3 * 4 * 3];
            int[] v7 = new int[v3 * 4 * 2];
            int v8 = 0;

            for (int v9 = 0; v9 < 2; v9++) {
                if (field_135[v9][0] < 1) {
                    continue;
                }

                int v11 = v8 * 12;
                int v12 = v8 * 8;
                int v13 = field_134[v9].x;

                v6[v11 + 3] = v13;
                v6[v11] = v13;
                int v14 = field_134[v9].y;
                v6[v11 + 4] = v14;
                v6[v11 + 1] = v14;
                int v15 = field_134[v9].z;
                v6[v11 + 5] = v15;
                v6[v11 + 2] = v15;
                v6[v11] -= (field_62.m00 * 150) >> 12;
                v6[v11 + 1] -= (field_62.m01 * 150) >> 12;
                v6[v11 + 2] -= (field_62.m02 * 150) >> 12;
                v6[v11 + 3] += (field_62.m00 * 150) >> 12;
                v6[v11 + 4] += (field_62.m01 * 150) >> 12;
                v6[v11 + 5] += (field_62.m02 * 150) >> 12;
                v6[v11 + 6] = v6[v11 + 3];
                v6[v11 + 7] = v6[v11 + 4];
                v6[v11 + 8] = v6[v11 + 5];
                v6[v11 + 9] = v6[v11];
                v6[v11 + 10] = v6[v11 + 1];
                v6[v11 + 11] = v6[v11 + 2];
                v6[v11 + 6] -= (field_62.m10 * 300) >> 12;
                v6[v11 + 7] -= (field_62.m11 * 300) >> 12;
                v6[v11 + 8] -= (field_62.m12 * 300) >> 12;
                v6[v11 + 9] -= (field_62.m10 * 300) >> 12;
                v6[v11 + 10] -= (field_62.m11 * 300) >> 12;
                v6[v11 + 11] -= (field_62.m12 * 300) >> 12;
                int v17 = 39 + (field_91 % (10 + v2.length) >= v2.length ? 0 : v2[field_91 % (10 + v2.length)]);
                v7[v12] = this.field_176[v17][0];
                v7[v12 + 1] = this.field_176[v17][1];
                v7[v12 + 2] = this.field_176[v17][0] + this.field_176[v17][2];
                v7[v12 + 3] = v7[v12 + 1];
                v7[v12 + 4] = v7[v12 + 2];
                v7[v12 + 5] = this.field_176[v17][1] + this.field_176[v17][3];
                v7[v12 + 6] = v7[v12];
                v7[v12 + 7] = v7[v12 + 5];
                v8++;
            }

            p1.renderPrimitives(
                field_71[0],
                0,
                0,
                field_57,
                field_58,
                67121344,
                v3,
                v6,
                this.field_155,
                v7,
                this.field_156
            );
        }
    }

    private void f(Graphics3D p1) {
        this.d(0);
        this.d(1);
        this.field_154[1] = this.method_14(4);
        this.field_154[0].multiply(field_62, this.field_154[1]);
        field_57.setAffineTrans(this.field_154[0]);

        int[] v2 = new int[24];
        int[] v3 = new int[16];
        int[] v4 = new int[3];
        int v5 = 150;

        for (int v6 = 0; v6 < 4; v6++) {
            boolean v7 = false;
            switch (field_127[v6][0]) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                    if (field_127[v6][37] <= 0) {
                        break;
                    }
                    v7 = true;
                    v2[0] = field_127[v6][38];
                    v2[1] = field_127[v6][39];
                    v2[2] = -field_127[v6][40];
                    if (field_55 != 0) {
                        break;
                    }
                    field_127[v6][37]--;
                    break;
                case 5:
                    if (field_128[6] > 0) {
                        v7 = true;
                        v2[0] = field_128[7];
                        v2[1] = field_128[8];
                        v2[2] = -field_128[9];
                        if (field_55 == 0) {
                            field_128[6]--;
                        }
                        v5 = 250;
                    }
                    break;
                default:
                    break;
            }

            if (!v7) {
                continue;
            }
            v2[0] -= (field_62.m20 * v5) >> 12;
            v2[1] -= (field_62.m21 * v5) >> 12;
            v2[2] -= (field_62.m22 * v5) >> 12;

            switch (field_91 % 3) {
                case 1:
                    v2[0] += (field_62.m00 * 20) >> 12;
                    v2[1] += (field_62.m01 * 20) >> 12;
                    v2[2] += (field_62.m02 * 20) >> 12;
                    break;
                case 2:
                    v2[0] -= (field_62.m00 * 20) >> 12;
                    v2[1] -= (field_62.m01 * 20) >> 12;
                    v2[2] -= (field_62.m02 * 20) >> 12;
                    break;
                default:
                    break;
            }

            v2[3] = v2[0];
            v2[4] = v2[1];
            v2[5] = v2[2];
            v4[0] = (field_62.m00 * v5) >> 12;
            v4[1] = (field_62.m01 * v5) >> 12;
            v4[2] = (field_62.m02 * v5) >> 12;
            v2[0] -= v4[0];
            v2[1] -= v4[1];
            v2[2] -= v4[2];
            v2[3] += v4[0];
            v2[4] += v4[1];
            v2[5] += v4[2];
            v2[6] = v2[3];
            v2[7] = v2[4];
            v2[8] = v2[5];
            v2[9] = v2[0];
            v2[10] = v2[1];
            v2[11] = v2[2];
            v4[0] = (field_62.m10 * v5) >> 12;
            v4[1] = (field_62.m11 * v5) >> 12;
            v4[2] = (field_62.m12 * v5) >> 12;
            v2[0] += v4[0];
            v2[1] += v4[1];
            v2[2] += v4[2];
            v2[3] += v4[0];
            v2[4] += v4[1];
            v2[5] += v4[2];
            v2[6] -= v4[0];
            v2[7] -= v4[1];
            v2[8] -= v4[2];
            v2[9] -= v4[0];
            v2[10] -= v4[1];
            v2[11] -= v4[2];
            v3[0] = this.field_176[2][0];
            v3[1] = this.field_176[2][1];
            v3[2] = this.field_176[2][0] + this.field_176[2][2];
            v3[3] = v3[1];
            v3[4] = v3[2];
            v3[5] = this.field_176[2][1] + this.field_176[2][3];
            v3[6] = v3[0];
            v3[7] = v3[5];
            p1.renderPrimitives(
                field_71[0],
                0,
                0,
                field_57,
                field_58,
                67121344,
                1,
                v2,
                this.field_155,
                v3,
                this.field_156
            );
        }
    }

    private void g(Graphics3D p1) {
        int[] v2 = new int[] { 600, 2500 };
        for (int v3 = 1; v3 < 4; v3++) {
            if (field_127[v3][0] != 1
                    || s[v3] != this.field_201[field_127[v3][0]][8]
                    || field_127[v3][31] > 0) {
                continue;
            }
            int v4 = u[v3];
            this.d(0);
            this.d(1);
            this.field_154[1] = this.method_14(4);
            this.field_154[0].multiply(field_62, this.field_154[1]);
            field_57.setAffineTrans(this.field_154[0]);

            int[] v5 = new int[12];
            int[] v6 = new int[8];

            v5[0] = g[v3];
            v5[1] = field_65[v3];
            v5[2] = -field_66[v3];
            v5[3] = v5[0];
            v5[4] = v5[1];
            v5[5] = v5[2];
            v5[0] -= (field_62.m00 * (v2[0] >> 1)) >> 12;
            v5[1] -= (field_62.m01 * (v2[0] >> 1)) >> 12;
            v5[2] -= (field_62.m02 * (v2[0] >> 1)) >> 12;
            v5[3] += (field_62.m00 * (v2[0] >> 1)) >> 12;
            v5[4] += (field_62.m01 * (v2[0] >> 1)) >> 12;
            v5[5] += (field_62.m02 * (v2[0] >> 1)) >> 12;
            v5[6] = v5[3];
            v5[7] = v5[4] + v2[1];
            v5[8] = v5[5];
            v5[9] = v5[0];
            v5[10] = v5[1] + v2[1];
            v5[11] = v5[2];
            v6[0] = this.field_176[3][0];
            v6[1] = this.field_176[3][1] + this.field_176[3][3];
            v6[2] = this.field_176[3][0] + this.field_176[3][2];
            v6[3] = v6[1];
            v6[4] = v6[2];
            v6[5] = this.field_176[3][1] + v4 * 2;
            v6[6] = v6[0];
            v6[7] = v6[5];
            p1.renderPrimitives(
                field_69[1],
                0,
                0,
                field_57,
                field_58,
                67121328,
                1,
                v5,
                this.field_155,
                v6,
                this.field_156
            );
        }
    }

    private void h(Graphics3D p1) {
        if (V <= 0) {
            return;
        }

        int[] v2 = new int[] { 550, 100 };
        int[] v3 = new int[] { 108, 86, 17, 7 };
        int[] v4 = new int[24];
        int[] v5 = new int[16];

        this.d(0);
        this.d(1);
        this.field_154[1] = this.method_14(6);
        this.field_154[0].multiply(field_62, this.field_154[1]);
        field_57.setAffineTrans(this.field_154[0]);
        int v6 = 1;
        v4[0] = 0;
        v4[v6++] = v2[1];
        v4[v6++] = v2[0] >> 1;
        v4[v6++] = 0;
        v4[v6++] = v2[1];
        v4[v6++] = -v2[0] >> 1;
        v4[v6++] = 0;
        v4[v6++] = 0;
        v4[v6++] = -v2[0] >> 1;
        v4[v6++] = 0;
        v4[v6++] = 0;
        v4[v6++] = v2[0] >> 1;
        v4[v6++] = v2[1] >> 1;
        v4[v6++] = v2[1] >> 1;
        v4[v6++] = v2[0] >> 1;
        v4[v6++] = v2[1] >> 1;
        v4[v6++] = v2[1] >> 1;
        v4[v6++] = -v2[0] >> 1;
        v4[v6++] = -v2[1] >> 1;
        v4[v6++] = v2[1] >> 1;
        v4[v6++] = -v2[0] >> 1;
        v4[v6++] = -v2[1] >> 1;
        v4[v6++] = v2[1] >> 1;
        v4[v6] = v2[0] >> 1;

        for (int v28 = 0; v28 < 2; v28++) {
            int v29 = v28 * 8;
            v5[v29] = v3[0];
            v5[v29 + 1] = v3[1];
            v5[v29 + 2] = v3[0] + v3[2];
            v5[v29 + 3] = v3[1];
            v5[v29 + 4] = v5[v29 + 2];
            v5[v29 + 5] = v3[1] + v3[3];
            v5[v29 + 6] = v5[v29];
            v5[v29 + 7] = v3[1] + v3[3];
        }

        p1.renderPrimitives(
            field_69[1],
            0,
            0,
            field_57,
            field_58,
            67121344,
            2,
            v4,
            this.field_155,
            v5,
            this.field_156
        );
    }

    private void i(Graphics3D p1) {
        int v2 = Math.abs((this.field_189[0][7] >> 1) - (field_91 << 2) % this.field_189[0][7]) * 2;
        int[] v3 = null;
        int[] v4 = null;

        for (int v5 = 0; v5 < 3; v5++) {
            if (field_75[field_98].b[v5 * 5] == -1) {
                continue;
            }
            boolean v8 = false;
            if (field_75[field_98].b[v5 * 5 + 3] <= 0) {
                continue;
            }

            for (int v10 = v5 - 1; v10 >= 0; v10--) {
                if (field_75[field_98].b[v5 * 5] == field_75[field_98].b[v10 * 5]
                        && field_75[field_98].b[v5 * 5 + 1] == field_75[field_98].b[v10 * 5 + 1]
                        && field_75[field_98].b[v5 * 5 + 3] == field_75[field_98].b[v10 * 5 + 3]) {
                    v8 = true;
                }
            }

            if (v8) {
                continue;
            }
            if (v3 == null) {
                v3 = new int[] {
                    -this.field_189[0][7] + this.field_189[0][4], this.field_189[0][8] + this.field_189[0][5], this.field_189[0][6],
                    this.field_189[0][4] + (v2 - (this.field_189[0][7] >> 1)), this.field_189[0][8] + this.field_189[0][5],
                    this.field_189[0][6], this.field_189[0][4] + (v2 - (this.field_189[0][7] >> 1)),
                    -this.field_189[0][8] + this.field_189[0][5], this.field_189[0][6], -this.field_189[0][7] + this.field_189[0][4],
                    -this.field_189[0][8] + this.field_189[0][5], this.field_189[0][6],
                    this.field_189[0][4] + (v2 - (this.field_189[0][7] >> 1)), this.field_189[0][8] + this.field_189[0][5],
                    this.field_189[0][6], this.field_189[0][7] + this.field_189[0][4], this.field_189[0][8] + this.field_189[0][5],
                    this.field_189[0][6], this.field_189[0][7] + this.field_189[0][4], -this.field_189[0][8] + this.field_189[0][5],
                    this.field_189[0][6], this.field_189[0][4] + (v2 - (this.field_189[0][7] >> 1)),
                    -this.field_189[0][8] + this.field_189[0][5], this.field_189[0][6]
                };
            }
            if (v4 == null) {
                v4 = new int[] {
                    this.field_189[0][0], this.field_189[0][1] + v2 / 10, this.field_189[0][0] + (this.field_189[0][2] >> 1),
                    this.field_189[0][1], this.field_189[0][0] + (this.field_189[0][2] >> 1),
                    this.field_189[0][1] + this.field_189[0][3], this.field_189[0][0], this.field_189[0][1] + this.field_189[0][3],
                    this.field_189[0][0] + (this.field_189[0][2] >> 1), this.field_189[0][1],
                    this.field_189[0][0] + this.field_189[0][2], this.field_189[0][1], this.field_189[0][0] + this.field_189[0][2],
                    this.field_189[0][1] + this.field_189[0][3] - v2 / 10, this.field_189[0][0] + (this.field_189[0][2] >> 1),
                    this.field_189[0][1] + this.field_189[0][3]
                };
            }
            this.d(0);

            AffineTrans v15 = new AffineTrans();
            AffineTrans v16 = new AffineTrans();
            int v17 = 0;
            int v18 = field_75[field_98].b[v5 * 5 + 1] & 0xff;
            byte v19 = field_75[field_98].b[v5 * 5 + 2];
            int v20 = v18 % 16 * 400 - 3200 + 200;
            int v21 = (field_76.a[v18] & 0xff) * 150;
            int v22 = (v18 / 16 * 400 - 3200 + 200) * -1;

            switch (v19) {
                case 0:
                    v22 += 190;
                    break;
                case 1:
                    v17 = 1024;
                    v20 -= 190;
                    break;
                case 2:
                    v17 = 2048;
                    v22 -= 190;
                    break;
                case 3:
                    v17 = 3072;
                    v20 += 190;
                    break;
                default:
                    break;
            }

            v16.m00 = 4096;
            v16.m01 = 0;
            v16.m02 = 0;
            v16.m03 = v20;
            v16.m10 = 0;
            v16.m11 = 4096;
            v16.m12 = 0;
            v16.m13 = v21;
            v16.m20 = 0;
            v16.m21 = 0;
            v16.m22 = 4096;
            v16.m23 = -v22;

            if (v17 > 0) {
                v15.rotationY(v17);
                v16.multiply(v16, v15);
            }

            this.field_154[0].multiply(field_62, v16);
            field_57.setAffineTrans(this.field_154[0]);
            p1.renderPrimitives(
                field_71[0],
                0,
                0,
                field_57,
                field_58,
                67121344,
                2,
                v3,
                this.field_155,
                v4,
                this.field_156
            );
        }
    }

    private void j(Graphics3D p1) {
        if (M >= 0) {
            return;
        }

        int[] v2 = new int[] { 0, 800, 80, 80 };
        int[] v3 = null;
        int[] v4 = null;

        for (int v5 = 0; v5 < 3; v5++) {
            if (field_115[0] == (field_75[field_98].b[v5 * 5 + 1] & 0xff) && field_91 % 10 < 5) {
                return;
            }
            if ((field_75[field_98].b[v5 * 5] == -1 || field_75[field_98].b[v5 * 5 + 3] != 0)
                    && field_75[field_98].b[v5 * 5 + 3] != -1) {
                continue;
            }
            boolean v8 = false;
            for (int v9 = v5 - 1; v9 >= 0; v9--) {
                if (field_75[field_98].b[v5 * 5] == field_75[field_98].b[v9 * 5]
                        && field_75[field_98].b[v5 * 5 + 1] == field_75[field_98].b[v9 * 5 + 1]
                        && field_75[field_98].b[v5 * 5 + 3] == field_75[field_98].b[v9 * 5 + 3]) {
                    v8 = true;
                }
            }

            if (v8) {
                continue;
            }
            if (v3 == null) {
                v3 = new int[] { 0, v2[1], v2[0], -v2[2] >> 1, v2[1] + v2[3], v2[0], v2[2] >> 1, v2[1] + v2[3], v2[0] };
            }
            if (v4 == null) {
                v4 = new int[] { 44783 };
            }
            this.d(0);

            AffineTrans v14 = new AffineTrans();
            AffineTrans v15 = new AffineTrans();
            int v16 = 0;
            int v17 = field_75[field_98].b[v5 * 5 + 1] & 0xff;
            byte v18 = field_75[field_98].b[v5 * 5 + 2];
            int v19 = v17 % 16 * 400 - 3200 + 200;
            int v20 = (field_76.a[v17] & 0xff) * 150;
            int v21 = (v17 / 16 * 400 - 3200 + 200) * -1;

            switch (v18) {
                case 0:
                    v21 += 190;
                    break;
                case 1:
                    v16 = 1024;
                    v19 -= 190;
                    break;
                case 2:
                    v16 = 2048;
                    v21 -= 190;
                    break;
                case 3:
                    v16 = 3072;
                    v19 += 190;
                    break;
                default:
                    break;
            }

            v15.m00 = 4096;
            v15.m01 = 0;
            v15.m02 = 0;
            v15.m03 = v19;
            v15.m10 = 0;
            v15.m11 = 4096;
            v15.m12 = 0;
            v15.m13 = v20;
            v15.m20 = 0;
            v15.m21 = 0;
            v15.m22 = 4096;
            v15.m23 = -v21;

            if (v16 > 0) {
                v14.rotationY(v16);
                v15.multiply(v15, v14);
            }

            this.field_154[0].multiply(field_62, v15);
            field_57.setAffineTrans(this.field_154[0]);
            p1.renderPrimitives(null, 0, 0, field_57, field_58, 50333824, 1, v3, this.field_155, this.field_155, v4);
        }
    }

    private void k(Graphics3D p1) {
        if (field_128[1] != 3) {
            return;
        }
        if (field_55 == 0) {
            field_128[11]++;
        }

        int v2 = field_128[11] > 5 ? 5 : field_128[11] / 1 + 1;
        int[] v3 = new int[] { field_65[2], 400, 500 };

        if (field_128[11] > 5) {
            v3[0] -= (field_128[11] - 5) * 300;
        }

        if (v3[0] <= 0) {
            if (v3[0] + 300 > 0) {
                this.c(5);
            }

            if (v3[0] <= -5000) {
                field_128[1] = -1;
                return;
            }
        }

        field_65[3] = v3[0];

        int[] v4 = new int[] { 103, 36, 24, 25 };
        int[] v6 = new int[72 * v2];

        v6[0] = 0;
        v6[1] = v3[0];
        v6[2] = -v3[1] >> 1;
        v6[3] = v3[1] >> 1;
        v6[4] = v3[0];
        v6[5] = 0;
        v6[6] = 0;
        v6[7] = v3[0] + v3[2];
        v6[8] = 0;
        v6[9] = v3[1] >> 1;
        v6[10] = v3[0];
        v6[11] = 0;
        v6[12] = 0;
        v6[13] = v3[0];
        v6[14] = v3[1] >> 1;
        v6[15] = 0;
        v6[16] = v3[0] + v3[2];
        v6[17] = 0;
        v6[18] = 0;
        v6[19] = v3[0];
        v6[20] = v3[1] >> 1;
        v6[21] = -v3[1] >> 1;
        v6[22] = v3[0];
        v6[23] = 0;
        v6[24] = 0;
        v6[25] = v3[0] + v3[2];
        v6[26] = 0;
        v6[27] = -v3[1] >> 1;
        v6[28] = v3[0];
        v6[29] = 0;
        v6[30] = 0;
        v6[31] = v3[0];
        v6[32] = -v3[1] >> 1;
        v6[33] = 0;
        v6[34] = v3[0] + v3[2];
        v6[35] = 0;
        v6[36] = 0;
        v6[37] = v3[0];
        v6[38] = -v3[1] >> 1;
        v6[39] = v3[1] >> 1;
        v6[40] = v3[0];
        v6[41] = 0;
        v6[42] = 0;
        v6[43] = v3[0] - v3[2];
        v6[44] = 0;
        v6[45] = v3[1] >> 1;
        v6[46] = v3[0];
        v6[47] = 0;
        v6[48] = 0;
        v6[49] = v3[0];
        v6[50] = v3[1] >> 1;
        v6[51] = 0;
        v6[52] = v3[0] - v3[2];
        v6[53] = 0;
        v6[54] = 0;
        v6[55] = v3[0];
        v6[56] = v3[1] >> 1;
        v6[57] = -v3[1] >> 1;
        v6[58] = v3[0];
        v6[59] = 0;
        v6[60] = 0;
        v6[61] = v3[0] - v3[2];
        v6[62] = 0;
        v6[63] = -v3[1] >> 1;
        v6[64] = v3[0];
        v6[65] = 0;
        v6[66] = 0;
        v6[67] = v3[0];
        v6[68] = -v3[1] >> 1;
        v6[69] = 0;
        v6[70] = v3[0] - v3[2];
        v6[71] = 0;

        for (int v5 = 1; v5 < v2; v5++) {
            for (int v7 = 0; v7 < 72; v7++) {
                if (v7 % 3 == 0) {
                    v6[72 * v5 + v7] = v6[v7] >> (v5 >= 4 ? 2 : 1);
                } else {
                    v6[72 * v5 + v7] = v6[v7];
                }

                switch (v5) {
                    case 2:
                        if (v7 % 3 == 0) {
                            v6[72 * v5 + v7] += v3[1];
                        } else if (v7 % 3 == 1) {
                            v6[72 * v5 + v7] += v3[1] >> 2;
                        } else if (v7 % 3 == 2) {
                            v6[72 * v5 + v7] -= v3[1];
                        }

                        if (v7 < 36) {
                            if (v7 % 9 >= 6) {
                                if (v7 % 3 == 0) {
                                    v6[72 * v5 + v7] += v3[1] >> 1;
                                } else if (v7 % 3 == 1) {
                                    v6[72 * v5 + v7] += v3[1] >> 1;
                                } else if (v7 % 3 == 2) {
                                    v6[72 * v5 + v7] -= v3[1] >> 1;
                                }
                            }
                        } else if (v7 % 9 >= 6) {
                            if (v7 % 3 == 0) {
                                v6[72 * v5 + v7] -= v3[1] >> 1;
                            } else if (v7 % 3 == 1) {
                                v6[72 * v5 + v7] -= v3[1] >> 1;
                            } else if (v7 % 3 == 2) {
                                v6[72 * v5 + v7] += v3[1] >> 1;
                            }
                        }
                        continue;
                    case 3:
                        if (v7 % 3 == 0) {
                            v6[72 * v5 + v7] -= v3[1] >> 1;
                        } else if (v7 % 3 == 2) {
                            v6[72 * v5 + v7] += v3[1] >> 1;
                        }

                        if (v7 < 36) {
                            if (v7 % 9 >= 6) {
                                if (v7 % 3 == 0) {
                                    v6[72 * v5 + v7] -= v3[1] >> 1;
                                } else if (v7 % 3 == 1) {
                                    v6[72 * v5 + v7] -= v3[1] >> 1;
                                } else if (v7 % 3 == 2) {
                                    v6[72 * v5 + v7] -= v3[1] >> 1;
                                }
                            }
                        } else if (v7 % 9 >= 6) {
                            if (v7 % 3 == 0) {
                                v6[72 * v5 + v7] += v3[1] >> 1;
                            } else if (v7 % 3 == 1) {
                                v6[72 * v5 + v7] += v3[1] >> 1;
                            } else if (v7 % 3 == 2) {
                                v6[72 * v5 + v7] += v3[1] >> 1;
                            }
                        }
                        continue;
                    case 4:
                        if (v7 % 3 == 0) {
                            v6[72 * v5 + v7] -= v3[1];
                        } else if (v7 % 3 == 1) {
                            v6[72 * v5 + v7] -= v3[1] >> 2;
                        } else if (v7 % 3 == 2) {
                            v6[72 * v5 + v7] += v3[1];
                        }

                        if (v7 < 36) {
                            if (v7 % 9 >= 6) {
                                if (v7 % 3 == 0) {
                                    v6[72 * v5 + v7] -= v3[1] >> 1;
                                } else if (v7 % 3 == 1) {
                                    v6[72 * v5 + v7] += v3[1] >> 2;
                                } else if (v7 % 3 == 2) {
                                    v6[72 * v5 + v7] += v3[1] >> 1;
                                }
                            }
                        } else if (v7 % 9 >= 6) {
                            if (v7 % 3 == 0) {
                                v6[72 * v5 + v7] += v3[1] >> 1;
                            } else if (v7 % 3 == 1) {
                                v6[72 * v5 + v7] -= v3[1] >> 2;
                            } else if (v7 % 3 == 2) {
                                v6[72 * v5 + v7] -= v3[1] >> 1;
                            }
                        }
                        break;
                    default:
                        break;
                }
            }
        }

        int[] v11 = new int[48 * v2];
        for (int v12 = 0; v12 < 8 * v2; v12++) {
            v11[6 * v12] = v4[0];
            v11[6 * v12 + 1] = v4[1] + v4[3];
            v11[6 * v12 + 2] = v4[0] + v4[2];
            v11[6 * v12 + 3] = v4[1] + v4[3];
            v11[6 * v12 + 4] = v4[0];
            v11[6 * v12 + 5] = v4[1];
        }

        this.d(0);

        AffineTrans v8 = new AffineTrans();
        int v9 = g[2];
        int v10 = field_66[2];

        v8.m00 = 4096;
        v8.m01 = 0;
        v8.m02 = 0;
        v8.m03 = v9;
        v8.m10 = 0;
        v8.m11 = 4096;
        v8.m12 = 0;
        v8.m13 = 0;
        v8.m20 = 0;
        v8.m21 = 0;
        v8.m22 = 4096;
        v8.m23 = -v10;
        this.field_154[0].multiply(field_62, v8);
        field_57.setAffineTrans(this.field_154[0]);
        p1.renderPrimitives(
            field_69[1],
            0,
            0,
            field_57,
            field_58,
            50344096,
            8 * v2,
            v6,
            this.field_155,
            v11,
            this.field_156
        );
    }

    private void l(Graphics3D p1) {
        int[][] v2 = new int[][] {
            { -150, 100, -286, 150, 100, -286, 125, 0, -238, -125, 0, -238 },
            { -315, 70, 0, -158, 70, -300, -125, 0, -238, -250, 0, 0 },
            { -150, 100, 285, -300, 100, 0, -250, 0, 0, -125, 0, 238 },
            { -158, 70, 300, -158, 70, 300, -125, 0, 238, 125, 0, 238 },
            { 300, 100, 0, 150, 100, 286, 125, 0, 286, 250, 0, 0 },
            { 158, 70, -300, 315, 70, 0, 250, 0, 0, 125, 0, -238 }
        };
        int[] v3 = new int[] { 96, 32, 32, 32 };
        int[] v4 = new int[v2.length * 4 * 3];
        int[] v5 = new int[v2.length * 4 * 2];
        AffineTrans v6 = new AffineTrans();

        new AffineTrans();
        AffineTrans v7 = this.method_14(4);
        v6.multiply(field_62, v7);
        field_57.setAffineTrans(v6);
        AffineTrans v8 = new AffineTrans();
        v8.m22 = 4096;
        v8.m11 = 4096;
        v8.m00 = 4096;
        v8.rotationY(field_91 % 8 * 512);

        for (int v9 = 0; v9 < v2.length; v9++) {
            for (int v11 = 0; v11 < v2[v9].length; v11 += 3) {
                int v13 = v9 * 4 * 3 + v11;
                v4[v13] = g[0];
                v4[v13 + 1] = v2[v9][v11 + 1] + field_65[0];
                v4[v13 + 2] = -field_66[0];
                v4[v13] += (v8.m00 * v2[v9][v11]) >> 12;
                v4[v13 + 2] += (v8.m02 * v2[v9][v11]) >> 12;
                v4[v13] += (v8.m20 * v2[v9][v11 + 2]) >> 12;
                v4[v13 + 2] += (v8.m22 * v2[v9][v11 + 2]) >> 12;
                if (v4[v13 + 1] > field_65[0]) {
                    v4[v13 + 1] += B[0] / 3 * 3 * 40;
                }
            }
        }

        for (int v10 = 0; v10 < v2.length; v10++) {
            int v12 = v10 * 8;
            v5[v12] = v3[0];
            v5[v12 + 1] = v3[1];
            v5[v12 + 2] = v3[0] + v3[2];
            v5[v12 + 3] = v3[1];
            v5[v12 + 4] = v5[v12 + 2];
            v5[v12 + 5] = v3[1] + v3[3];
            v5[v12 + 6] = v5[v12];
            v5[v12 + 7] = v3[1] + v3[3];
        }

        p1.renderPrimitives(
            field_71[0],
            0,
            0,
            field_57,
            field_58,
            67121344,
            v2.length,
            v4,
            this.field_155,
            v5,
            this.field_156
        );
    }

    private void m(Graphics3D p1) {
        int[] v2 = new int[] { 0, 0, 240, 256 };
        int[] v3 = new int[] { 160, 0, 95, 95 };
        int[] v4 = new int[] { 0, 0, 0, this.getWidth(), 0, 0, this.getWidth(), -this.getHeight(), 0, 0, -this.getHeight(), 0 };
        int[] v5 = new int[] { v3[0], v3[1], v3[0] + v3[2], v3[1], v3[0] + v3[2], v3[1] + v3[3], v3[0], v3[1] + v3[3] };

        this.d(0);
        field_64 = this.method_14(4);
        this.field_154[0].multiply(field_63, field_64);
        field_60.setAffineTrans(this.field_154[0]);
        p1.renderPrimitives(
            field_71[0],
            0,
            0,
            field_60,
            field_61,
            67121280,
            1,
            v4,
            this.field_155,
            v5,
            this.field_156
        );
    }

    private void b(Graphics p1, int p2, int p3, int p4) {
        int[] v5 = new int[] { 180, 10 };
        String[] v6 = new String[5];

        v6[0] = this.field_223 != null ? this.field_223[203] : this.field_206[this.field_224][0];
        v6[1] = "";
        v6[2] = "";
        v6[3] = this.field_223 != null ? this.field_223[204] : "";
        v6[4] = this.field_223 != null ? this.field_223[205] : "";

        int v7 = v5[0] / 2;
        int v8 = 510 / v5[0];

        try {
            p1.setColor(0x000000);
            p1.fillRect(0, 0, this.getWidth(), this.getHeight());
            if (p4 == 3 || (p3 != 1 && this.method_10() == 7)) {
                this.a(p1, 4);
            }
            int v9 = 0;
            if (p3 != 1) {
                v9 = this.method_10() == 7 ? 75 : 60;
                p1.setColor(0x606060);
                p1.fillRect((this.getWidth() - v5[0]) / 2, (this.getHeight() - v5[1]) / 2 + v9, v5[0], v5[1]);
                int v12 = v5[0] * p2 / p3;
                for (int v14 = v7; v14 > 0; v14--) {
                    if (v14 * 2 <= v12) {
                        p1.setColor((255 - v7 * 1) << 16);
                        p1.fillRect(
                            (this.getWidth() - v5[0]) / 2,
                            (this.getHeight() - v5[1]) / 2 + v9 + 1,
                            v14 * 2,
                            v5[1] - 2
                        );
                        v7--;
                    }
                }

                this.a(p1, (this.getWidth() - v5[0]) / 2, (this.getHeight() - v5[1]) / 2 + v9, v5[0], v5[1], -1);
            }

            if (p4 == 3) {
                this.a(p1, v6[p4], 0, this.field_164 / 2 - 8 + 50, 1);
            } else {
                this.a(p1, v6[p4], 0, this.field_164 / 2 - 36 + v9, 1);
            }
        } catch (Exception e2) {
        }
    }

    int a(Vector3D p1) {
        return Util3D.sqrt(p1.x * p1.x + p1.y * p1.y + p1.z * p1.z);
    }

    Vector3D a(Vector3D p1, Vector3D p2) {
        Vector3D v3 = new Vector3D();
        v3.x = p1.x + p2.x;
        v3.y = p1.y + p2.y;
        v3.z = p1.z + p2.z;
        return v3;
    }

    Vector3D b(Vector3D p1, Vector3D p2) {
        Vector3D v3 = new Vector3D();
        v3.x = p1.x - p2.x;
        v3.y = p1.y - p2.y;
        v3.z = p1.z - p2.z;
        return v3;
    }

    // $SF: renamed from: a
    int method_16(int p1, int p2) {
        int v3 = Math.abs((p1 + 4096) % 4096) - Math.abs((p2 + 4096) % 4096);
        if (v3 <= -2048) {
            v3 += 4096;
        } else if (v3 >= 2048) {
            v3 -= 4096;
        }

        return v3;
    }

    int a(Vector3D p1, Vector3D p2, Vector3D p3, Vector3D p4, int p5) {
        Vector3D v6 = this.b(p4, p3);
        int v7 = this.a(v6);

        if (v7 == 0) {
            return -1;
        }
        int v8 = (int) (4096L * Vector3D.innerProduct(this.b(p1, p3), v6) / (v7 * v7));
        if (v8 < 0 || 4096 < v8) {
            return -1;
        }
        v6.x = (v6.x * v8) >> 12;
        v6.y = (v6.y * v8) >> 12;
        v6.z = (v6.z * v8) >> 12;

        Vector3D v9 = this.a(p3, v6);
        Vector3D v10 = this.b(p2, p1);
        int v11 = this.a(v10);

        if (v11 == 0) {
            return -1;
        }
        int v12 = (int) (4096L * Vector3D.innerProduct(this.b(v9, p1), v10) / (v11 * v11));
        if (v12 < 0 || 4096 < v12) {
            return -1;
        }
        v10.x = (v10.x * v12) >> 12;
        v10.y = (v10.y * v12) >> 12;
        v10.z = (v10.z * v12) >> 12;
        return this.a(this.b(this.a(p1, v10), v9)) <= p5 ? this.a(this.b(p1, v9)) : -1;
    }

    private void t() {
        field_88 = new int[50][];
        for (int v1 = 0; v1 < 50; v1++) {
            field_88[v1] = new int[8];
        }
        v = new int[600];
        w = new int[400];
    }

    private void e(int p1) {
        if (field_89 >= 50) {
            return;
        }
        field_88[field_89][0] = this.field_176[p1][0];
        field_88[field_89][1] = this.field_176[p1][1];
        field_88[field_89][2] = this.field_176[p1][2];
        field_88[field_89][3] = this.field_176[p1][3];
        field_88[field_89][4] = this.field_176[p1][4];
        field_88[field_89][5] = -this.field_176[p1][5];
        field_88[field_89][6] = 0;
        field_88[field_89][7] = 0;
        field_89++;
    }

    private void a(int p1, int p2, int p3) {
        if (field_89 >= 50) {
            return;
        }
        field_88[field_89][0] = this.field_176[p1][0];
        field_88[field_89][1] = this.field_176[p1][1];
        field_88[field_89][2] = this.field_176[p1][2];
        field_88[field_89][3] = this.field_176[p1][3];
        field_88[field_89][4] = p2;
        field_88[field_89][5] = -p3;
        field_88[field_89][6] = 0;
        field_88[field_89][7] = 0;
        field_89++;
    }

    private void a(int p1, int p2, int p3, int p4, int p5) {
        if (field_89 >= 50) {
            return;
        }
        field_88[field_89][0] = this.field_176[p1][0];
        field_88[field_89][1] = this.field_176[p1][1];
        field_88[field_89][2] = this.field_176[p1][2];
        field_88[field_89][3] = this.field_176[p1][3];
        field_88[field_89][4] = p2;
        field_88[field_89][5] = -p3;
        field_88[field_89][6] = p4;
        field_88[field_89][7] = p5;
        field_89++;
    }

    private void n(Graphics3D p1) {
        try {
            if (field_89 == 0) {
                return;
            }

            int v3 = 0;
            int v4 = 0;

            for (; v3 < field_89; v3++) {
                v[v4++] = field_88[v3][4] - field_88[v3][6];
                v[v4++] = field_88[v3][5] + field_88[v3][7];
                v[v4++] = 0;
                v[v4++] = field_88[v3][4] + field_88[v3][2] + field_88[v3][6];
                v[v4++] = field_88[v3][5] + field_88[v3][7];
                v[v4++] = 0;
                v[v4++] = field_88[v3][4] + field_88[v3][2] + field_88[v3][6];
                v[v4++] = field_88[v3][5] - field_88[v3][3] - field_88[v3][7];
                v[v4++] = 0;
                v[v4++] = field_88[v3][4] - field_88[v3][6];
                v[v4++] = field_88[v3][5] - field_88[v3][3] - field_88[v3][7];
                v[v4++] = 0;
            }

            int v5 = 0;
            int v6 = 0;

            for (; v5 < field_89; v5++) {
                w[v6++] = field_88[v5][0];
                w[v6++] = field_88[v5][1];
                w[v6++] = field_88[v5][0] + field_88[v5][2];
                w[v6++] = field_88[v5][1];
                w[v6++] = field_88[v5][0] + field_88[v5][2];
                w[v6++] = field_88[v5][1] + field_88[v5][3];
                w[v6++] = field_88[v5][0];
                w[v6++] = field_88[v5][1] + field_88[v5][3];
            }

            this.d(0);
            field_64 = this.method_14(4);
            this.field_154[0].multiply(field_63, field_64);
            field_60.setAffineTrans(this.field_154[0]);
            p1.renderPrimitives(
                field_71[0],
                0,
                0,
                field_60,
                field_61,
                67121296,
                field_89,
                v,
                this.field_155,
                w,
                this.field_156
            );
            field_89 = 0;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    // $SF: renamed from: a
    private int method_17(int p1) {
        return field_128[0] == -1 ? (int) field_76.b[p1] : field_76.b[p1] + 6;
    }

    private void u() {
        if (field_102 == null) {
            field_102 = new c();
            field_102.a(A[1], A[2]);
        }
    }

    private void v() {
        if (field_102 != null) {
            field_102.c();
            field_102 = null;
        }
    }

    public void c(int p1) {
        try {
            if (field_104) {
                if (this.field_177[p1][0] == 0) {
                    field_102.a(this.field_177[p1][3], this.field_177[p1][1], this.field_177[p1][4] != 0);
                } else if (this.field_177[p1][0] == 1) {
                    field_102.a(this.field_177[p1][3], this.field_177[p1][4] != 0);
                }
            }

            if (this.field_177[p1][4] == 1) {
                field_103 = p1;
            }
        } catch (Throwable e2) {
            field_105 = 3;
            this.a(12);
        }
    }

    public void i() {
        try {
            field_102.a();
        } catch (Throwable e2) {
            field_105 = 3;
            this.a(12);
        }
    }

    public void j() {
        try {
            field_102.b(1);
            field_102.b(2);
            field_102.b(3);
            field_103 = -1;
        } catch (Throwable e2) {
            field_105 = 3;
            this.a(12);
        }
    }

    public void k() {
        try {
            field_102.b();
        } catch (Throwable e2) {
        }
    }

    private void w() {
        int v1 = field_51.method_8();
        field_51.method_9();

        if (field_74.field_32[6] == 3 || field_74.field_32[6] == 5) {
            v1 &= ~D[1];
            int v3 = D[1];
            if (A[0] == 0) {
                v1 &= ~D[3];
                int v6 = D[3];
            }
        }

        if (field_127[0][14] == 0) {
            if (field_65[0] >= field_117[0] * 150 + field_127[0][12]) {
                field_65[0] -= field_127[0][12];

                if (field_65[0] > field_117[0] * 150 && field_67[0] - field_65[0] >= 0) {
                    if (s[0] == 2) {
                        if (u[0] <= 4) {
                            u[0] = 5;
                        }
                    } else if ((6 > t[0] || t[0] > 7)
                            && (6 > s[0] || s[0] > 8)
                            && s[0] != 13
                            && s[0] != 24
                            && s[0] != 5
                            && field_127[0][5] <= 0
                            && (21 > s[0] || s[0] > 23)) {
                        s[0] = 2;
                        u[0] = 5;
                    }
                }

                if (s[0] == 6 && u[0] < this.field_179[A[1]][0][2] + 1) {
                    if ((v1 & D[3]) != 0) {
                        t[0] = 7;
                    }
                } else if (s[0] == 7 && u[0] < this.field_179[A[1]][1][2] + 1) {
                    if ((v1 & D[3]) != 0) {
                        t[0] = 6;
                    }
                } else if ((21 > s[0] || s[0] > 23)
                        && (s[0] != 24 || A[2] != 0)
                        && !field_119
                        && field_127[0][1] != 0
                        && ((v1 & D[1]) != 0 || field_120)) {
                    if (field_65[0] - field_117[0] * 150 <= 750 && field_127[0][8] > 0) {
                        field_120 = true;
                    } else {
                        field_119 = true;
                        if (field_127[0][32] == 0) {
                            this.method_37();
                        }
                        s[0] = 13;
                        u[0] = 0;
                        t[0] = -1;
                        field_127[0][8] = 0;

                        if (this.field_179[A[1]][7][7] == 5) {
                            field_127[0][12] = 360;
                            field_122.x = 0;
                            field_122.y = 0;
                            field_122.z = 0;
                            field_127[0][32] = 1;
                        } else {
                            field_127[0][12] = 120;
                        }
                    }
                }
            } else {
                field_65[0] = field_117[0] * 150;
                field_127[0][7] = 0;
                field_127[0][8] = 0;
                field_127[0][32] = 0;
                field_119 = false;
                field_120 = false;
                field_127[0][12] = 120;

                if (s[0] == 2) {
                    if (u[0] <= 6) {
                        u[0] = 7;
                    }
                } else if (s[0] == 13) {
                    if (u[0] <= this.field_179[A[1]][7][6]) {
                        u[0] = this.field_179[A[1]][7][6] + 1;
                    }
                } else if (s[0] == 24 && this.field_179[A[2]][11][1] == 1) {
                    s[0] = 2;
                    u[0] = 7;
                }

                if (s[0] != 10 && s[0] != 24) {
                    field_127[0][27] = 0;
                }
            }
        }

        for (int v7 = 0; v7 < 4; v7++) {
            j[v7] = g[v7];
            field_67[v7] = field_65[v7];
            field_68[v7] = field_66[v7];
        }
    }

    private void x() {
        int v1 = field_51.method_8();
        int v2 = field_51.method_9();

        if (field_74.field_32[6] == 3 || field_74.field_32[6] == 5) {
            v1 &= ~D[1];
            v2 &= ~D[1];

            if (A[0] == 0) {
                v1 &= ~D[3];
                v2 &= ~D[3];
            }
        }

        if (field_74.field_32[6] == 4 || field_74.field_32[6] == 5) {
            v1 &= ~D[0];
            v2 &= ~D[0];

            if (A[0] == 1) {
                v1 &= ~D[3];
                v2 &= ~D[3];
            }
        }

        if (field_127[0][24] >= 0) {
            if (s[0] == 6 && u[0] < this.field_179[A[1]][0][2] + 1) {
                if ((v1 & D[1]) != 0 && field_65[0] == field_117[0] * 150) {
                    t[0] = 7;
                }
            } else if (s[0] == 7
                    && u[0] < this.field_179[A[1]][1][2] + 1
                    && (v1 & D[1]) != 0
                    && field_65[0] == field_117[0] * 150) {
                t[0] = 8;
            }

            v1 = 0;
        }

        boolean v16 = false;
        if (field_127[0][1] == 0) {
            return;
        }

        if (field_127[0][5] > 0) {
            field_127[0][5]--;
            int v17 = 640 / (12 - field_127[0][5]);
            if (v17 > 400) {
                v17 = 400;
            }
            this.method_15(0, 0, 0, -v17);
            return;
        }

        if (s[0] == 4) {
            return;
        }

        if ((v2 & 0xf000) == 0) {
            if (field_124 >= 0) {
                field_124 = -1;
            }
        } else if (field_124 > 0) {
            field_124--;
        } else if (field_124 < 0) {
            field_124 = 3;
        }

        if ((6 <= s[0] && s[0] <= 12)
                || (13 == s[0] && this.field_179[A[1]][7][7] == 5)
                || s[0] == 25
                || (15 <= s[0] && s[0] <= 17)
                || (21 <= s[0] && s[0] <= 24)
                || (26 <= s[0] && s[0] <= 28)) {
            int v19 = this.method_18();
            if (v19 >= 0) {
                switch (this.field_179[A[v19 >= 10 ? 2 : 1]][v19][7]) {
                    case 1:
                        if (u[0] != this.field_179[A[v19 >= 10 ? 2 : 1]][v19][8]) {
                            break;
                        }
                        this.method_15(0, 0, 0, 80);
                        break;
                    case 2:
                        if (u[0] > this.field_179[A[v19 >= 10 ? 2 : 1]][v19][8]) {
                            break;
                        }
                        this.method_15(0, 0, 0, 160);
                        break;
                    case 4:
                        if (u[0] > this.field_179[A[v19 >= 10 ? 2 : 1]][v19][8]) {
                            break;
                        }
                        this.method_15(0, 0, 0, -160);
                        break;
                    case 6:
                        if (u[0] >= this.field_179[A[v19 >= 10 ? 2 : 1]][v19][8]
                                && u[0] < this.field_179[A[v19 >= 10 ? 2 : 1]][v19][2]) {
                            this.method_15(0, 0, 0, 160);
                        }
                        break;
                    default:
                        break;
                }
            }

            if (v19 == 5 && this.field_184[0][A[1]][2] == 1 && u[0] == this.field_179[A[1]][5][2]) {
                this.d(-1, 5);
            }
        } else if (s[0] == 3) {
            if (u[0] <= 5) {
                this.method_15(0, 0, 0, 320 / u[0]);
            }
        } else if ((v2 & 0xf000) != 0) {
            if (field_127[0][32] != 1) {
                if ((v2 & 0xf000) == O && (field_122.x != 0 || field_122.z != 0) && field_123) {
                    g[0] += field_122.x;
                    field_66[0] += field_122.z;
                } else {
                    field_123 = false;
                    field_122.x = 0;
                    field_122.y = 0;
                    field_122.z = 0;
                    int v21 = 80;
                    if (18 <= s[0] && s[0] <= 20) {
                        this.method_37();
                        v21 /= 2;
                    }

                    if ((v2 & 0x1000) != 0) {
                        field_122.x += (field_62.m02 * v21) >> 12;
                        field_122.z -= (field_62.m22 * v21) >> 12;
                    }

                    if ((v2 & 0x8000) != 0) {
                        field_122.x -= (field_62.m02 * v21) >> 12;
                        field_122.z += (field_62.m22 * v21) >> 12;
                    }

                    if ((v2 & 0x2000) != 0) {
                        field_122.x -= (field_62.m00 * v21) >> 12;
                        field_122.z += (field_62.m20 * v21) >> 12;
                    }

                    if ((v2 & 0x4000) != 0) {
                        field_122.x += (field_62.m00 * v21) >> 12;
                        field_122.z -= (field_62.m20 * v21) >> 12;
                    }

                    g[0] += field_122.x;
                    field_66[0] += field_122.z;
                    O = v2 & 0xf000;
                }
            }

            if (field_65[0] == field_117[0] * 150 && (18 > s[0] || s[0] > 20)) {
                int v29 = l.b(field_68[0] - field_66[0], j[0] - g[0]);
                int v30 = this.method_16(n[0], -1024 + v29);

                if (v30 < -500) {
                    n[0] += 4596;
                    n[0] %= 4096;
                } else if (v30 > 500) {
                    n[0] += 3596;
                    n[0] %= 4096;
                } else {
                    n[0] = -1024 + v29 + 4096;
                    n[0] %= 4096;
                }
            }

            if (s[0] == 0) {
                s[0] = 1;
            }
        } else {
            O = 0;
            if (s[0] == 1) {
                s[0] = 0;
            }
        }

        if (s[0] != 9
                && s[0] != 13
                && (s[0] != 6 || u[0] >= this.field_179[A[1]][0][2] + 1)
                && (s[0] != 7 || u[0] >= this.field_179[A[1]][1][2] + 1)
                && (s[0] != 8 || u[0] >= this.field_179[A[1]][2][2] + 1)
                && (s[0] != 10 || u[0] >= this.field_179[A[1]][4][2] + 1)
                && (s[0] != 24 || (u[0] >= this.field_179[A[1]][4][2] + 1 && A[2] == 1))
                && (s[0] != 12 || u[0] >= this.field_179[A[1]][6][2] + 1)
                && (15 > s[0] || s[0] > 20)
                && (21 > s[0] || s[0] > 23)
                && (26 > s[0] || s[0] > 28)
                && (s[0] != 3 || u[0] > 5)) {
            if (s[0] == 12 && u[0] == this.field_179[A[1]][6][2] + 1 && (v2 & D[1]) != 0) {
                v1 |= D[2];
                field_122.x = 0;
                field_122.y = 0;
                field_122.z = 0;
                field_127[0][32] = 1;
            }

            if (field_130[0] != 1 && (v1 & D[2]) != 0) {
                boolean v33 = false;
                field_127[0][24] = -1;

                if (field_65[0] == field_117[0] * 150) {
                    if (s[0] != 2) {
                        field_127[0][7] = 1;
                        field_127[0][8] += 600;
                        v33 = true;
                        s[0] = 2;
                        u[0] = 0;
                        t[0] = -1;
                    }
                } else if (field_127[0][7] == 1) {
                    if (2660 <= n[0] && n[0] < 3484) {
                        if (field_115[0] % 16 - 1 < 0) {
                            v33 = true;
                        } else if (field_65[0] <= (field_76.a[field_115[0] - 1] & 0xff) * 150) {
                            v33 = true;
                        }
                    }

                    if (612 <= n[0] && n[0] < 1636) {
                        if (field_115[0] % 16 + 1 >= 16) {
                            v33 = true;
                        } else if (field_65[0] <= (field_76.a[field_115[0] + 1] & 0xff) * 150) {
                            v33 = true;
                        }
                    }

                    if (1636 <= n[0] && n[0] < 2660) {
                        if (field_115[0] - 16 < 0) {
                            v33 = true;
                        } else if (field_65[0] <= (field_76.a[field_115[0] - 16] & 0xff) * 150) {
                            v33 = true;
                        }
                    }

                    if ((3484 <= n[0] && n[0] < 4096) || (0 <= n[0] && n[0] < 612)) {
                        if (field_115[0] + 16 >= 256) {
                            v33 = true;
                        } else if (field_65[0] <= (field_76.a[field_115[0] + 16] & 0xff) * 150) {
                            v33 = true;
                        }
                    }

                    if (v33) {
                        field_127[0][7] = 0;
                        field_127[0][8] = 600;
                        v33 = true;
                        s[0] = 2;
                        u[0] = 0;
                        t[0] = -1;
                        field_127[0][12] = 120;
                    }
                }

                if (v33 && !field_123 && field_127[0][32] == 0) {
                    field_122.x = 0;
                    field_122.z = 0;

                    if ((v2 & 0x1000) != 0) {
                        field_122.x += (field_62.m02 * 80) >> 12;
                        field_122.z -= (field_62.m22 * 80) >> 12;
                    }

                    if ((v2 & 0x8000) != 0) {
                        field_122.x -= (field_62.m02 * 80) >> 12;
                        field_122.z += (field_62.m22 * 80) >> 12;
                    }

                    if ((v2 & 0x2000) != 0) {
                        field_122.x -= (field_62.m00 * 80) >> 12;
                        field_122.z += (field_62.m20 * 80) >> 12;
                    }

                    if ((v2 & 0x4000) != 0) {
                        field_122.x += (field_62.m00 * 80) >> 12;
                        field_122.z -= (field_62.m20 * 80) >> 12;
                    }
                }
            }

            if (field_127[0][8] > 0) {
                g[0] += field_122.x;
                field_66[0] += field_122.z;
                field_65[0] += field_127[0][8];
                field_127[0][8] -= field_127[0][12];
                if (field_127[0][8] <= 0) {
                    field_127[0][8] = 0;
                }
            }

            if (field_127[0][24] >= 0) {
                if (((v2 & D[1]) == 0 || A[0] != 0) && ((v2 & D[0]) == 0 || A[0] != 1)) {
                    field_127[0][25] = field_127[0][24];
                    field_127[0][25] *= this.field_184[A[0]][A[1 + A[0]]][4];
                    v16 = true;

                    if (field_127[0][24] != 0) {
                        s[0] = this.field_184[A[0]][A[1 + A[0]]][0];
                        u[0] = this.field_184[A[0]][A[1 + A[0]]][1] + 2;
                    } else if (s[0] == this.field_184[A[0]][A[1 + A[0]]][0]) {
                        field_127[0][24] = -1;
                        field_127[0][25] = 0;
                        s[0] = 0;
                        u[0] = 0;
                    }
                } else if (field_127[0][24] != 0) {
                    field_127[0][24]++;
                    s[0] = this.field_184[A[0]][A[1 + A[0]]][0];
                    u[0] = this.field_184[A[0]][A[1 + A[0]]][1] + field_127[0][24] % 2;

                    if (field_127[0][24] >= 50) {
                        v16 = true;
                        u[0] = this.field_184[A[0]][A[1 + A[0]]][1] + 2;
                    }
                }
            }

            if (field_127[0][25] > 0) {
                if ((v1 & D[0]) != 0 && A[0] == 1 && !v16 && field_130[0] == 0 && (26 > s[0] || s[0] > 28)) {
                    int v57 = n[0];
                    int v58 = this.d(this.method_37(), 12);

                    n[0] = v57;
                    s[0] = 26 + v58;
                    u[0] = 0;
                    t[0] = -1;
                    if (A[0] == 1) {
                        field_121 = true;
                    }
                    v1 = 0;
                }

                field_127[0][25]--;
                if (2 <= s[0] && s[0] <= 13) {
                    field_127[0][25] = 0;
                }
            }

            if (s[0] != 2 || u[0] != 0) {
                if ((v1 & D[0]) != 0) {
                    if (field_130[0] == 0 && !field_119) {
                        int v49 = 15;
                        if ((v2 & 0xf000) != 0) {
                            v49 = 18;
                            if (A[2] == 2) {
                                v49 = 15;
                            }
                        }

                        if (field_65[0] > field_117[0] * 150) {
                            v49 = A[2] == 2 ? s[0] : 21;
                            field_127[0][32] = 1;
                        }

                        if ((v49 > s[0] || s[0] > v49 + 2) && (26 > s[0] || s[0] > 28)) {
                            if (v49 == 21) {
                                if (field_127[0][12] == 120) {
                                    field_127[0][12] = 3;
                                } else if (field_127[0][12] < 120) {
                                    field_127[0][12] = field_127[0][12] * 3;
                                    if (field_127[0][12] >= 120) {
                                        field_127[0][12] = 119;
                                    }
                                }
                            }

                            int v76 = this.d(this.method_37(), 10);
                            s[0] = v49 + v76;
                            u[0] = 0;
                            t[0] = -1;
                            if (A[0] == 1) {
                                field_121 = true;
                            }
                        }
                    }
                } else if ((v1 & D[1]) != 0) {
                    if ((v2 & 0xf000) != 0) {
                        if (s[0] != 13 && !field_120) {
                            int v64 = n[0];
                            this.method_37();
                            int v65 = 9;
                            if ((v1 & 0xf000) != 0) {
                                v65 = 12;
                            } else if (field_124 > 0) {
                                v65 = 12;
                            }

                            if (s[0] != v65) {
                                s[0] = v65;
                                u[0] = 0;
                            } else {
                                n[0] = v64;
                            }
                        }
                    } else if (s[0] != 8 && s[0] != 13 && !field_120) {
                        this.method_37();

                        if (s[0] == 6) {
                            t[0] = 7;
                        } else if (s[0] == 7) {
                            t[0] = 8;
                        } else {
                            s[0] = 6;
                            u[0] = 0;
                            Y = 2;
                        }

                        if (A[0] == 0) {
                            field_127[0][24] = 0;
                        }
                    }
                } else if ((v1 & D[3]) != 0) {
                    if (field_65[0] > field_117[0] * 150) {
                        boolean v54 = false;
                        field_127[0][32] = 1;

                        if (A[0] == 0) {
                            if (s[0] != 13 && !field_120) {
                                if (s[0] == 6) {
                                    t[0] = 7;
                                } else if (s[0] == 7) {
                                    t[0] = 6;
                                } else {
                                    s[0] = 6;
                                    u[0] = 0;
                                }

                                v54 = true;
                            }
                        } else if (A[0] == 1
                                && this.field_179[A[2]][11][1] == 1
                                && field_127[0][27] < this.field_179[A[2]][11][4]
                                && s[0] != 24) {
                            s[0] = 24;
                            u[0] = 0;
                            t[0] = -1;
                            this.d(-1, 11);
                            v54 = true;
                        }

                        if (v54) {
                            if (field_127[0][12] == 120) {
                                field_127[0][12] = 3;
                            } else if (field_127[0][12] < 120) {
                                field_127[0][12] = field_127[0][12] * 3;
                                if (field_127[0][12] >= 120) {
                                    field_127[0][12] = 119;
                                }
                            }

                            field_127[0][8] = 0;
                        }
                    } else {
                        int v53 = A[A[0] + 1];
                        int v62 = A[0] == 0 ? 4 : 11;

                        if (this.field_179[v53][v62][1] == 0) {
                            int v75 = A[0] == 0 ? 10 : 24;
                            if (s[0] != v75) {
                                s[0] = v75;
                                u[0] = 0;
                                t[0] = -1;
                                int v79 = this.method_37();
                                field_127[0][27] = 0;

                                if (v75 == 24) {
                                    int v80 = this.d(v79, 11);
                                    if (A[2] == 2) {
                                        s[0] = 15 + v80;
                                    }
                                }
                            } else if (this.field_179[v53][v62][4] > 0
                                    && this.field_183[v53][A[0]] <= field_127[0][27]
                                    && field_127[0][27] < 6) {
                                t[0] = v75;
                            }
                        }
                    }
                } else if (field_65[0] <= field_117[0] * 150 + field_127[0][12]
                        && field_130[0] != 1
                        && (v1 & D[4]) != 0
                        && s[0] != 3) {
                    s[0] = 3;
                    u[0] = 0;
                    t[0] = -1;

                    if ((v2 & 0xf000) != 0) {
                        int v73 = l.b(field_68[0] - field_66[0], j[0] - g[0]);
                        int v74 = this.method_16(n[0], -1024 + v73);

                        if (v74 < -500) {
                            n[0] += 4596;
                            n[0] %= 4096;
                        } else if (v74 > 500) {
                            n[0] += 3596;
                            n[0] %= 4096;
                        } else {
                            n[0] = -1024 + v73 + 4096;
                            n[0] %= 4096;
                        }
                    }
                }
            }
        }

        if (v16 && A[0] == 1 && field_127[0][24] > 0) {
            int v25 = n[0];
            int v26 = this.method_37();

            n[0] = v25;
            int v28 = this.d(v26, 12);
            s[0] = 26 + v28;
            u[0] = 0;
            t[0] = -1;
            if (A[0] == 1) {
                field_121 = true;
            }
        }

        if (field_130[0] == 1) {
            this.method_29();
            field_127[0][26] = -1;
        }

        this.method_30();

        if (s[0] != 3 || u[0] > 6) {
            int v23 = this.method_32();
            if (v23 == -1 && U >= 0) {
                v23 = this.method_34();
            }
            if (v23 >= 0) {
                this.b(v23, true);
            }
        }

        if (v16) {
            if (s[0] == 11 && this.field_184[0][A[1]][2] == 1) {
                field_127[0][26] = field_127[0][24];
            }
            field_127[0][24] = -1;

            if (s[0] == 11 && this.field_184[A[0]][A[1 + A[0]]][3] == 1) {
                field_127[0][7] = 1;
                field_127[0][8] += 600;
                field_65[0] += field_127[0][8];
                field_127[0][8] -= field_127[0][12];
            }
        }

        if ((field_128[0] != 5 || field_127[1][2] > 0)
                && field_74.field_32[6] == 7
                && field_91 % 2 == 0) {
            field_127[0][2] -= field_74.field_32[7] & 0xff;
        }
    }

    private void y() {
        this.am();
        this.aj();

        for (int v1 = 1; v1 <= 3; v1++) {
            if (field_127[v1][0] < 0) {
                continue;
            }

            if (field_127[v1][31] > 0) {
                if ((field_127[v1][31] & (1 << X)) <= 0) {
                    continue;
                }
                field_127[v1][31] = 0;
            }

            if (field_128[0] != -1 && v1 > 1) {
                continue;
            }

            if (field_127[v1][14] == 0) {
                if (field_65[v1] >= (field_76.a[field_115[v1]] & 0xff) * 150 + field_127[v1][12]) {
                    field_65[v1] -= field_127[v1][12];
                } else if (field_127[v1][8] <= 0) {
                    field_65[v1] = (field_76.a[field_115[v1]] & 0xff) * 150;

                    if (s[v1] == this.field_201[field_127[v1][0]][6]
                            && u[v1] <= this.field_201[field_127[v1][0]][14]) {
                        u[v1] = this.field_201[field_127[v1][0]][14] + 1;
                        field_127[v1][7] = 0;
                    }
                }
            }

            if (field_127[v1][14] == 0) {
                if (field_65[v1] >= (field_76.a[field_115[v1]] & 0xff) * 150 + field_127[v1][12]) {
                    field_65[v1] -= field_127[v1][12];
                }

                if (field_65[v1] >= (field_76.a[field_115[v1]] & 0xff) * 150 + field_127[v1][12]) {
                    field_65[v1] -= field_127[v1][12];

                    if (field_127[v1][8] <= 0
                            && s[v1] != this.field_201[field_127[v1][0]][6]
                            && s[v1] != this.field_201[field_127[v1][0]][2]) {
                        field_127[v1][12] = 120;
                        field_127[v1][7] = 1;
                        if (s[v1] != this.field_201[field_127[v1][0]][5]) {
                            s[v1] = this.field_201[field_127[v1][0]][6];
                        }
                        u[v1] = this.field_201[field_127[v1][0]][14];
                    }
                } else if (field_127[v1][8] <= 0) {
                    field_65[v1] = (field_76.a[field_115[v1]] & 0xff) * 150;

                    if (s[v1] == this.field_201[field_127[v1][0]][6]
                            && u[v1] <= this.field_201[field_127[v1][0]][14]) {
                        u[v1] = this.field_201[field_127[v1][0]][14] + 1;
                        field_127[v1][7] = 0;
                    }
                }
            }

            if (field_127[v1][6] <= 0) {
                if (field_127[v1][7] > 0) {
                    if (s[v1] == this.field_201[field_127[v1][0]][6]
                            && u[v1] == this.field_201[field_127[v1][0]][13]) {
                        if (field_127[v1][9] != 1) {
                            this.method_15(v1, 0, 0, 240);
                        }
                        field_65[v1] += field_127[v1][8];
                        field_127[v1][8] -= 120;

                        if (field_127[v1][8] <= 0) {
                            field_127[v1][8] = 0;
                            field_127[v1][7] = 0;
                            u[v1] = this.field_201[field_127[v1][0]][14];
                        }
                    }
                } else if (field_127[v1][11] > 0) {
                    field_127[v1][11]--;

                    if (field_127[v1][11] <= 0) {
                        field_127[v1][10] = 0;
                        field_127[v1][11] = 0;
                        field_127[v1][8] = 0;
                    }
                } else if (field_127[v1][10] > 0) {
                    field_65[v1] += field_127[v1][8];
                    field_127[v1][8] -= 120;

                    if (field_127[v1][8] <= 0) {
                        field_127[v1][11] = 3;
                        field_127[v1][8] = 1;
                        field_127[v1][12] = 0;
                    }
                } else if (field_127[v1][5] > 0) {
                    this.method_40(v1, 0);
                    this.method_15(v1, 0, 0, -320);
                    field_127[v1][5]--;
                } else if (s[v1] == this.field_201[field_127[v1][0]][3]) {
                    if (field_127[v1][41] == 3 && u[v1] >= this.field_201[field_127[v1][0]][17]) {
                        this.method_15(v1, 0, 0, -40);
                    }
                } else if (s[v1] == this.field_201[field_127[v1][0]][9]) {
                    if (field_127[v1][24] > 0) {
                        this.j(v1);
                    } else if (field_127[v1][17] > 0) {
                        this.method_15(v1, 0, 0, 320);
                    }
                } else if (field_127[v1][1] == 1) {
                    boolean v2 = false;
                    if (s[v1] == this.field_201[field_127[v1][0]][0]
                            || s[v1] == this.field_201[field_127[v1][0]][1]) {
                        Vector3D v3 = new Vector3D(g[v1], field_65[v1], field_66[v1]);
                        field_64 = this.method_14(v1);

                        if (field_128[0] == -1) {
                            v3.x += (field_64.m02 * field_127[v1][4]) >> 12;
                            v3.z -= (field_64.m22 * field_127[v1][4]) >> 12;
                        } else {
                            v3.x += (field_64.m02 * 1800) >> 12;
                            v3.z -= (field_64.m22 * 1800) >> 12;
                        }

                        v3.x -= g[0];
                        v3.y -= field_65[0];
                        v3.z -= field_66[0];
                        int v5 = this.a(v3);
                        if (field_128[0] == -1) {
                            if (v5 < field_127[0][4] + field_127[v1][4]) {
                                if ((field_53.nextInt() >>> 1) % 1000 < 20) {
                                    switch (field_127[v1][0]) {
                                        case 1:
                                        case 2:
                                            if (s[v1] != this.field_201[field_127[v1][0]][5]) {
                                                s[v1] = this.field_201[field_127[v1][0]][7];
                                            }
                                            u[v1] = 0;
                                            break;
                                        case 4:
                                            if (s[v1] != this.field_201[field_127[v1][0]][5]) {
                                                s[v1] = this.field_201[field_127[v1][0]][7];
                                            }
                                            u[v1] = 0;
                                            if ((field_53.nextInt() >>> 1) % 1000 < 800 && s[v1] != this.field_201[field_127[v1][0]][5]) {
                                                s[v1] = this.field_201[field_127[v1][0]][9];
                                            }
                                            break;
                                        default:
                                            break;
                                    }
                                } else if (field_127[v1][0] == 3) {
                                    if (field_127[v1][29] == 0) {
                                        field_127[v1][29] = 1;
                                        field_127[v1][30] = 10;
                                        if (s[v1] != this.field_201[field_127[v1][0]][5]) {
                                            s[v1] = this.field_201[field_127[v1][0]][0];
                                        }
                                        u[v1] = 0;
                                    }
                                } else {
                                    v2 = true;
                                }
                            } else if (v5 < (field_127[0][4] + field_127[v1][4]) << 1) {
                                switch (field_127[v1][0]) {
                                    case 1:
                                    case 2:
                                        if ((field_53.nextInt() >>> 1) % 1000 >= 5) {
                                            break;
                                        }
                                        if (s[v1] != this.field_201[field_127[v1][0]][5]) {
                                            s[v1] = this.field_201[field_127[v1][0]][7];
                                        }
                                        u[v1] = 0;
                                        break;
                                    case 4:
                                        if ((field_53.nextInt() >>> 1) % 1000 >= 5) {
                                            break;
                                        }
                                        if (s[v1] != this.field_201[field_127[v1][0]][5]) {
                                            s[v1] = this.field_201[field_127[v1][0]][7];
                                        }
                                        u[v1] = 0;
                                        if ((field_53.nextInt() >>> 1) % 1000 >= 800 || s[v1] == this.field_201[field_127[v1][0]][5]) {
                                            break;
                                        }
                                        s[v1] = this.field_201[field_127[v1][0]][9];
                                        break;
                                    case 3:
                                        if (field_127[v1][29] == 0 && field_127[v1][42] == 0) {
                                            field_127[v1][29] = field_91 % 2 == 0 ? 2 : 3;
                                            field_127[v1][30] = 20;
                                            if (s[v1] != this.field_201[field_127[v1][0]][5]) {
                                                s[v1] = this.field_201[field_127[v1][0]][0];
                                            }
                                            u[v1] = 0;
                                        }
                                        break;
                                    default:
                                        break;
                                }
                            } else {
                                switch (field_127[v1][0]) {
                                    case 1:
                                    case 2:
                                        if ((field_53.nextInt() >>> 1) % 1000 >= 5) {
                                            break;
                                        }
                                        if (s[v1] != this.field_201[field_127[v1][0]][5]) {
                                            s[v1] = this.field_201[field_127[v1][0]][7];
                                        }
                                        u[v1] = 0;
                                        break;
                                    case 4:
                                        if ((field_53.nextInt() >>> 1) % 1000 >= 5) {
                                            break;
                                        }
                                        if (s[v1] != this.field_201[field_127[v1][0]][5]) {
                                            s[v1] = this.field_201[field_127[v1][0]][7];
                                        }
                                        u[v1] = 0;
                                        if ((field_53.nextInt() >>> 1) % 1000 >= 800 || s[v1] == this.field_201[field_127[v1][0]][5]) {
                                            break;
                                        }
                                        s[v1] = this.field_201[field_127[v1][0]][9];
                                        break;
                                    case 3:
                                        if (U < 0 && field_65[v1] > field_65[0] - 300 && (field_53.nextInt() >>> 1) % 1000 < 20) {
                                            if (s[v1] != this.field_201[field_127[v1][0]][5]) {
                                                s[v1] = this.field_201[field_127[v1][0]][7];
                                            }
                                            u[v1] = 0;
                                        }
                                        break;
                                    default:
                                        break;
                                }
                            }
                        } else if (field_128[1] != 3) {
                            if (v5 < 2200) {
                                if ((field_53.nextInt() >>> 1) % 1000 < (field_128[6] <= 0 ? 20 : 80)) {
                                    int v9 = (field_53.nextInt() >>> 1) % 2;
                                    t[v1] = 3 + v9 * 2 + (field_115[0] % 16 >= 8 ? 1 : 0);
                                    if ((field_53.nextInt() >>> 1) % 1000 < 250) {
                                        t[v1] = 1 + (field_115[0] % 16 >= 8 ? 1 : 0);
                                    }

                                    if (t[v1] >= 3 && (field_53.nextInt() >>> 1) % 1000 < 700) {
                                        int v11 = field_115[0] % 16 - 8;
                                        if (Math.abs(v11) < 2) {
                                            t[v1] = 5 + v9;
                                        } else if (v11 < 0) {
                                            t[v1] = 3;
                                        } else {
                                            t[v1] = 4;
                                        }
                                    }

                                    if (t[v1] == 1 || t[v1] == 2) {
                                        field_128[13] = 1;
                                    }
                                }
                            } else {
                                t[v1] = 1 + (field_115[0] % 16 >= 8 ? 1 : 0);

                                if (t[v1] == 1 || t[v1] == 2) {
                                    if (field_115[0] / 16 <= 10) {
                                        field_128[13] = 1;
                                    } else if ((field_53.nextInt() >>> 1) % 1000 < 250) {
                                        field_128[13] = 1;
                                    } else {
                                        field_128[13] = 0;
                                    }
                                }
                            }
                        }
                    }

                    if (field_128[0] == -1) {
                        if (field_127[v1][0] == 2) {
                            if (s[v1] != this.field_201[field_127[v1][0]][0]
                                    && s[v1] == this.field_201[field_127[v1][0]][1]) {
                                this.j(v1);

                                if ((field_53.nextInt() >>> 1) % 1000 < 20) {
                                    if (s[v1] != this.field_201[field_127[v1][0]][5]) {
                                        s[v1] = this.field_201[field_127[v1][0]][0];
                                    }
                                    u[v1] = 0;
                                    field_127[v1][6] = 1;
                                }
                            }
                        } else if (field_127[v1][29] > 0) {
                            switch (field_127[v1][29]) {
                                case 1:
                                    this.j(v1);
                                    this.method_15(v1, 0, 0, -40);
                                    break;
                                case 2:
                                case 3:
                                    if (field_127[v1][30] < 8) {
                                        n[v1] += 512 * (field_127[v1][29] == 2 ? 1 : -1);
                                        n[v1] += 4096;
                                        n[v1] %= 4096;
                                        this.method_15(v1, 0, 0, -40);
                                    } else {
                                        this.method_15(v1, 40 * (field_91 / 100 % 2 == 0 ? 1 : -1), 0, 0);
                                        this.j(v1);
                                    }
                                    break;
                                default:
                                    break;
                            }

                            if (field_127[v1][30]-- <= 0) {
                                field_127[v1][29] = 0;

                                if (field_127[v1][16] == 1
                                        && field_65[v1] == (field_76.a[field_115[v1]] & 0xff) * 150
                                        && (field_53.nextInt() >>> 1) % 1000 < 20) {
                                    field_127[v1][7] = 1;
                                    field_127[v1][8] += 500;
                                    if (s[v1] != this.field_201[field_127[v1][0]][5]) {
                                        s[v1] = this.field_201[field_127[v1][0]][6];
                                    }
                                    u[v1] = 0;
                                    field_127[v1][33] = 1;
                                }
                            }
                        } else if (s[v1] == this.field_201[field_127[v1][0]][0]
                                || s[v1] == this.field_201[field_127[v1][0]][1]) {
                            if (u[v1] == 0) {
                                int v7 = (field_53.nextInt() >>> 1) % 100;
                                if (v7 < 30) {
                                    if (s[v1] != this.field_201[field_127[v1][0]][5]) {
                                        s[v1] = this.field_201[field_127[v1][0]][1];
                                    }
                                    field_127[v1][33] = 0;
                                } else if (v7 < 60) {
                                    if (field_127[v1][16] == 1 && field_65[v1] == (field_76.a[field_115[v1]] & 0xff) * 150) {
                                        int v10 = l.b(field_66[0] - field_66[v1], g[0] - g[v1]);
                                        if (Math.abs(this.method_16(n[0], -1024 + v10)) <= 1000) {
                                            field_127[v1][7] = 1;
                                            field_127[v1][8] += 500;
                                            field_127[v1][9] = 0;
                                            if (s[v1] != this.field_201[field_127[v1][0]][5]) {
                                                s[v1] = this.field_201[field_127[v1][0]][6];
                                            }
                                            field_127[v1][33] = 1;
                                            if ((field_53.nextInt() >>> 1) % 1000 < 100) {
                                                field_127[v1][9] = 1;
                                            }
                                        }
                                    }
                                } else {
                                    if (s[v1] != this.field_201[field_127[v1][0]][5]) {
                                        s[v1] = this.field_201[field_127[v1][0]][0];
                                    }

                                    if (v7 < 95) {
                                        if (v2) {
                                            field_127[v1][33] = 2;
                                        } else {
                                            field_127[v1][33] = 3;
                                        }
                                    } else {
                                        field_127[v1][33] = 2;
                                    }
                                }
                            }

                            if (field_127[v1][42] <= 0) {
                                if (field_127[v1][33] == 3) {
                                    if (g[v1] < g[0]) {
                                        g[v1] += 10;
                                    } else if (g[v1] > g[0]) {
                                        g[v1] -= 10;
                                    }

                                    if (field_66[v1] < field_66[0]) {
                                        field_66[v1] += 10;
                                    } else if (field_66[v1] > field_66[0]) {
                                        field_66[v1] -= 10;
                                    }
                                } else if (field_127[v1][33] == 2) {
                                    this.method_15(v1, 20 * (field_91 / 1000 % 2 == 0 ? 1 : -1), 0, 0);
                                }
                            }

                            this.j(v1);
                        }
                    }
                }
            }

            this.B(v1);
        }
    }

    private void b(int p1, boolean p2) {
        if (this.field_215[1]) {
            return;
        }
        if (field_127[0][1] == 0) {
            return;
        }
        int v3 = field_127[p1][18];
        if (this.field_145) {
            v3 /= 2;
        }
        field_127[0][2] -= v3;
        C[3] += v3;
        if (C[3] > 99999) {
            C[3] = 99999;
        }
        if (field_74.field_32[6] == 6) {
            field_127[0][2] = 0;
        }
        z[0] = 0;
        z[1] = 0;
        z[2] = -1;
        z[3] = -1;
        z[4] = -1;
        z[5] = -1;
        z[6] = -1;
        z[7] = -1;
        field_127[0][24] = -1;
        if (field_129[0] == 0) {
            field_129[1] = 0;
        }

        if (field_127[0][5] <= 0) {
            s[0] = 4;
            u[0] = 0;
            t[0] = -1;
        } else if (field_127[0][2] <= 0) {
            field_127[0][5] = 0;
        } else {
            int v8;
            if (field_128[0] == -1) {
                v8 = l.b(field_66[0] - field_66[p1], g[0] - g[p1]);
            } else {
                int v5 = this.field_203[0][0][1 + 3 * p1];
                int v6 = this.field_203[0][0][3 + 3 * p1];

                v8 = l.b(field_66[0] - v6, g[0] - v5);
            }

            n[0] = -1024 + v8 + 4096;
            n[0] %= 4096;
            s[0] = 3;
            u[0] = 4;
            t[0] = -1;
            field_127[0][12] = 120;
        }

        field_127[0][37] = 3;
        field_127[0][38] = g[0];
        field_127[0][39] = field_65[0] + 400;
        field_127[0][40] = field_66[0];
        this.c(1);
    }

    private void f(int p1) {
        int v2 = this.method_18();
        if (v2 == -1) {
            return;
        }

        int v3 = v2 >= 10 ? A[2] : A[1];
        int v4 = 0;

        if (v2 < 10 && A[0] == 0) {
            v4 = B[0];
        } else if (v2 >= 10 && A[0] == 1) {
            v4 = B[0];
        }

        int v7 = v2 >= 10 ? B[2] : B[1];
        if (field_101 == 1) {
            v4 = 0;
            v7 = 0;
        }

        int v10 = this.field_179[v3][v2][10] * ((v4 + 1) * 5 + 100) * (v7 * 10 + 100) / 10000 - field_127[p1 + 1][19];
        if (this.field_179[v3][v2][11] == field_127[p1 + 1][20]) {
            v10 /= 2;
        } else if (this.field_179[v3][v2][11] == field_127[p1 + 1][21]) {
            v10 *= 2;
        }

        if (field_128[0] != -1 && field_128[5] != 0) {
            v10 /= 3;
        }

        if (v2 >= 10) {
            Vector3D v15 = new Vector3D(0, 0, 0);
            v15.x = g[p1 + 1] - g[0];
            v15.z = field_66[p1 + 1] - field_66[0];
            int v16 = this.a(v15);
            if (v16 <= 400) {
                v10 = v10 * (this.field_180[A[2]][0] & 0xff) / 2;
            } else if (v16 <= 1200) {
                v10 = v10 * (this.field_180[A[2]][1] & 0xff) / 2;
            } else {
                v10 = v10 * (this.field_180[A[2]][2] & 0xff) / 2;
            }
        }

        int v14 = 0;
        if (field_127[0][24] > 0) {
            v14 = field_127[0][24];
        } else if (field_127[0][26] > 0) {
            v14 = field_127[0][26];
        }

        if (v14 > 0) {
            v10 = v14 > 30 ? v10 * 2 : v10 * (v14 / 3 + 10) / 10;
        }
        if (this.field_215[2]) {
            v10 *= 100;
        }
        if (this.field_145) {
            v10 *= 2;
        }

        if (v10 > 0) {
            if (field_74.field_32[6] != 9) {
                field_127[p1 + 1][2] -= v10;
            } else if (v2 == 8 || v2 == 9 || v2 == 5 || v2 == 12 || v2 == 4 || v2 == 11) {
                field_127[p1 + 1][2] -= v10;
            }

            int v29 = 0;
            if (v2 >= 10) {
                if (A[0] == 1) {
                    v29 = B[0] / 3 * 5;
                }
            } else if (A[0] == 0) {
                v29 = B[0] / 3 * 5;
            }

            if (field_91 - field_127[p1 + 1][36] >= 20) {
                field_127[p1 + 1][34] = this.field_179[v3][v2][15] + v29;
            } else {
                field_127[p1 + 1][34] += this.field_179[v3][v2][15] + v29;
            }
            field_127[p1 + 1][36] = field_91;
            field_127[p1 + 1][41] = this.field_179[v3][v2][16];
            field_127[p1 + 1][37] = 3;
            field_127[p1 + 1][38] = g[p1 + 1];
            field_127[p1 + 1][39] = field_65[p1 + 1] + 400;
            field_127[p1 + 1][40] = field_66[p1 + 1];
        }

        int v26 = field_127[0][24] < 50 ? 1 : 6;
        int v27 = 1;

        for (int v28 = 0; v28 < 5; v28++) {
            if (v2 == z[3 + v28]) {
                v27++;
            }
        }

        z[1] += this.field_179[v3][v2][13] * v26 / v27;
        if (z[2] < 0) {
            z[2] = 0;
        }
        if (v2 == 10 && field_65[0] == (field_76.a[field_115[0]] & 0xff) * 150) {
            z[1] -= this.field_179[v3][v2][13] / v27;
        }
        z[3 + field_91 % 5] = v2;

        if (field_74.field_32[6] != 9) {
            field_127[p1 + 1][23] += this.e(3, 0);
        } else if (v2 == 8 || v2 == 9 || v2 == 5 || v2 == 12 || v2 == 4 || v2 == 11) {
            field_127[p1 + 1][23] += this.e(3, 0);
        }

        if (v2 < 10) {
            this.c(2);
        }
        field_127[p1 + 1][7] = 0;
        field_127[p1 + 1][8] = 0;
    }

    private void g(int p1) {
        this.f(p1);

        if (field_128[0] == -1) {
            if (field_65[p1 + 1] >= (field_76.a[field_115[p1 + 1]] & 0xff) * 150 + field_127[p1 + 1][12]) {
                s[p1 + 1] = this.field_201[field_127[p1 + 1][0]][2];
                u[p1 + 1] = this.field_201[field_127[p1 + 1][0]][11];
                field_127[p1 + 1][12] = -20;
                field_127[p1 + 1][34] = 0;
            } else if (field_127[p1 + 1][34] >= field_127[p1 + 1][35]) {
                if (field_127[p1 + 1][41] == 0) {
                    field_127[p1 + 1][5] = 1;
                    s[p1 + 1] = this.field_201[field_127[p1 + 1][0]][4];
                } else if (field_127[p1 + 1][41] == 1) {
                    field_127[p1 + 1][5] = 3;
                    s[p1 + 1] = this.field_201[field_127[p1 + 1][0]][4];
                } else {
                    s[p1 + 1] = this.field_201[field_127[p1 + 1][0]][3];
                }

                u[p1 + 1] = 0;
                field_127[p1 + 1][34] = 0;

                if (field_127[p1 + 1][42] > 0) {
                    field_127[p1 + 1][42] = 0;
                } else if (field_127[p1 + 1][24] > 0) {
                    field_127[p1 + 1][24] = 0;
                    field_127[p1 + 1][17] = 0;
                }
            }
        } else if (field_127[p1 + 1][34] >= field_127[p1 + 1][35]) {
            s[p1 + 1] = 7;
            u[p1 + 1] = 0;
            field_127[p1 + 1][34] = 0;
            if (field_128[1] == 2) {
                field_128[1] = -1;
            }
        }

        if (field_127[p1 + 1][41] == 4 && field_128[0] == -1) {
            s[p1 + 1] = this.field_201[field_127[p1 + 1][0]][2];
            u[p1 + 1] = 0;
            field_127[p1 + 1][7] = 0;
            field_127[p1 + 1][8] = 800;
            field_127[p1 + 1][10] = 1;
            field_127[p1 + 1][34] = 0;
        }

        if (A[1] == 2) {
            field_127[0][43] = 2;
        }
    }

    private void h(int p1) {
        this.f(p1);

        if (field_128[0] == -1) {
            if (field_65[p1 + 1] >= (field_76.a[field_115[p1 + 1]] & 0xff) * 150 + field_127[p1 + 1][12]) {
                s[p1 + 1] = this.field_201[field_127[p1 + 1][0]][2];
                u[p1 + 1] = this.field_201[field_127[p1 + 1][0]][11];
                field_127[p1 + 1][12] = -20;
                field_127[p1 + 1][34] = 0;
            } else if (field_127[p1 + 1][34] >= field_127[p1 + 1][35]) {
                if (field_127[p1 + 1][41] == 0) {
                    field_127[p1 + 1][5] = 1;
                    s[p1 + 1] = this.field_201[field_127[p1 + 1][0]][4];
                } else if (field_127[p1 + 1][41] == 1) {
                    field_127[p1 + 1][5] = 3;
                    s[p1 + 1] = this.field_201[field_127[p1 + 1][0]][4];
                } else {
                    s[p1 + 1] = this.field_201[field_127[p1 + 1][0]][3];
                }

                u[p1 + 1] = 0;
                field_127[p1 + 1][34] = 0;

                if (field_127[p1 + 1][42] > 0) {
                    field_127[p1 + 1][42] = 0;
                } else if (field_127[p1 + 1][24] > 0) {
                    field_127[p1 + 1][24] = 0;
                    field_127[p1 + 1][17] = 0;
                }
            }
        } else if (field_127[p1 + 1][34] >= field_127[p1 + 1][35]) {
            s[p1 + 1] = 7;
            u[p1 + 1] = 0;
            field_127[p1 + 1][34] = 0;
            if (field_128[1] == 2) {
                field_128[1] = -1;
            }
        }
    }

    // $SF: renamed from: d
    private int method_18() {
        switch (s[0]) {
            case 6:
                return field_65[0] > (field_76.a[field_115[0]] & 0xff) * 150 ? 8 : 0;
            case 7:
                return field_65[0] > (field_76.a[field_115[0]] & 0xff) * 150 ? 9 : 1;
            case 8:
                return 2;
            case 9:
                return 3;
            case 10:
                return 4;
            case 11:
                return 5;
            case 12:
                return 6;
            case 13:
                return 7;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                return 10;
            case 24:
                return 11;
            case 26:
            case 27:
            case 28:
                return 12;
            default:
                return -1;
        }
    }

    private void i(int p1) {
        switch (field_128[0]) {
            case 5:
                field_128[1] = p1;
                field_128[3] = 0;
                field_128[2] = field_115[0];
                field_128[4] = 0;

                if (field_128[1] == 0) {
                    field_127[2][13] = 0;
                    s[2] = 0;
                    u[2] = 0;
                    g[2] = s[1] == 1 ? -1044 : 1044;
                    field_65[2] = 0;
                    field_66[2] = -440;
                    this.method_40(2, 0);
                    this.c(4);
                } else if (field_128[1] != 2 && field_128[1] == 3) {
                    g[2] = g[0];
                    field_65[2] = field_117[0] * 150 + 1500;
                    field_66[2] = field_66[0];
                    g[3] = g[2];
                    field_65[3] = field_65[2];
                    field_66[3] = field_66[2];
                    field_128[11] = 0;
                }
            default:
                return;
        }
    }

    private void z() {
        if (field_128[0] != -1 && s[0] != 4) {
            field_128[12]--;

            if (field_128[12] <= 0) {
                field_128[12] = 0;

                if (field_127[0][1] == 1) {
                    if (field_128[1] == 0) {
                        g[3] = g[2];
                        field_65[3] = field_65[2];
                        field_66[3] = field_66[2];
                        m[3] = m[2];
                        n[3] = n[2];
                        o[3] = o[2];
                        p[3] = p[2];
                        q[3] = q[2];
                        r[3] = r[2];
                        this.method_15(3, 0, 0, u[2] * 260);
                        Vector3D v1 = new Vector3D();
                        v1.x = g[3] - g[0];
                        v1.y = field_65[3] - field_65[0];
                        v1.z = field_66[3] - field_66[0];

                        if (this.a(v1) < 400) {
                            this.b(2, true);
                            field_128[12] = 10;
                        }
                    } else if (field_128[1] == 2) {
                        g[3] = g[1];
                        field_65[3] = field_65[1];
                        field_66[3] = field_66[1];
                        m[3] = m[1];
                        n[3] = n[1];
                        o[3] = o[1];
                        p[3] = p[1];
                        q[3] = q[1];
                        r[3] = r[1];
                        Vector3D[] v2 = new Vector3D[] { new Vector3D(), new Vector3D(), new Vector3D(), new Vector3D() };
                        v2[0].x = g[0];
                        v2[0].y = field_65[0];
                        v2[0].z = field_66[0];
                        v2[1].x = g[0];
                        v2[1].y = field_65[0] + 800;
                        v2[1].z = field_66[0];
                        this.method_15(3, 0, 0, 2500);
                        v2[2].x = g[3];
                        v2[2].y = field_65[3] + 500;
                        v2[2].z = field_66[3];
                        n[3] += s[1] == 5 ? -600 : 600;
                        n[3] += (u[1] - 17) * (s[1] == 5 ? 100 : -100);
                        this.method_15(3, 0, 0, 1800);
                        v2[3].x = g[3];
                        v2[3].y = field_65[3] + 400;
                        v2[3].z = field_66[3];

                        if (this.a(v2[0], v2[1], v2[2], v2[3], 500) >= 0 && (s[0] != 3 || u[0] > 6)) {
                            field_127[0][5] = 12;
                            this.b(2, true);
                            field_128[12] = 10;
                        }

                        if (u[1] >= 28) {
                            field_128[1] = -1;
                        }
                    } else if (field_128[1] == 3
                            && field_128[11] > 5
                            && field_65[2] - (field_128[11] - 5) * 300 > 0
                            && Math.abs(field_65[0] - field_65[3]) <= 450) {
                        Vector3D v5 = new Vector3D();
                        v5.x = g[3] - g[0];
                        v5.y = field_65[3] - field_65[0];
                        v5.z = field_66[3] - field_66[0];

                        if (this.a(v5) < 600) {
                            this.b(2, true);
                            field_128[12] = 10;
                        }
                    }
                }
            }
        }
    }

    private void A() {
        int v1 = field_51.method_9();
        for (int v2 = 0; v2 < 4; v2++) {
            if (field_127[v2][0] < 0 || field_127[v2][31] > 0) {
                continue;
            }

            if (v2 == 0) {
                if (field_127[v2][5] > 0) {
                    u[v2] = field_127[v2][5] - 1;
                    if (u[v2] >= 4) {
                        u[v2] = 4;
                    }
                    if (u[v2] != 0) {
                        continue;
                    }
                    s[v2] = 0;
                    continue;
                }

                if (s[v2] == 2) {
                    if (u[v2] == 4 || u[v2] == 6) {
                        continue;
                    }
                } else if (s[v2] == 6 && u[v2] == this.field_179[A[1]][0][6]) {
                    if (t[v2] == 7) {
                        s[v2] = t[v2];
                        t[v2] = 0;
                        u[v2] = 0;
                        if (field_65[0] <= (field_76.a[field_115[0]] & 0xff) * 150 + field_127[0][12]) {
                            Y = 2;
                        }
                    } else if (Y > 0 && field_127[0][24] == -1) {
                        Y--;
                        continue;
                    }
                } else if (s[v2] == 7 && u[v2] == this.field_179[A[1]][1][6]) {
                    if (t[v2] == 8 || t[v2] == 6) {
                        s[v2] = t[v2];
                        t[v2] = 0;
                        u[v2] = 0;
                    } else if (Y > 0) {
                        Y--;
                        continue;
                    }
                } else if (s[v2] == 13) {
                    if (this.field_179[A[1]][7][7] == 5 && u[v2] == this.field_179[A[1]][7][6]) {
                        continue;
                    }
                } else if (s[v2] == 10) {
                    if (u[v2] == this.field_179[A[1]][4][6]) {
                        if (field_127[0][27] < this.field_183[A[1]][0] || t[v2] == 10) {
                            t[v2] = 0;
                            u[v2] = this.field_179[A[1]][4][5];
                        }

                        field_127[0][27]++;
                    } else if (this.field_179[A[1]][4][14] >= 0 && u[v2] == 5) {
                        this.method_28(0, 0);
                    }
                } else if (s[v2] == 24) {
                    if (u[v2] == this.field_179[A[2]][11][6]) {
                        if (field_127[0][27] < this.field_183[A[2]][1]) {
                            u[v2] = this.field_179[A[2]][11][5];
                            this.d(-1, 11);
                        }

                        field_127[0][27]++;
                    }

                    if (this.field_181[this.field_179[A[2]][11][9]][3] == 2) {
                        int v6 = u[v2] - this.field_179[A[2]][11][5];
                        if (v6 / 3 < 6 && v6 % 3 == 0) {
                            this.d(-1, 11);
                        }
                    }
                } else if (s[v2] == 11 || s[v2] == 25) {
                    if (u[v2] == this.field_184[A[0]][A[1 + A[0]]][1] - 1) {
                        if (field_127[0][24] == 0 && (v1 & D[1]) != 0) {
                            field_127[0][24]++;
                        }
                    } else if (u[v2] == this.field_184[A[0]][A[1 + A[0]]][1] + 2 - 1
                            && this.field_184[A[0]][A[1 + A[0]]][3] == 1) {
                        continue;
                    }
                }
            } else {
                switch (field_127[v2][0]) {
                    case 1:
                    case 2:
                    case 3:
                        if (s[v2] == this.field_201[field_127[v2][0]][0]
                                && field_127[v2][29] > 0
                                && u[v2] == this.field_201[field_127[v2][0]][15]) {
                            u[v2]--;
                            continue;
                        }
                    case 4:
                        if (field_127[v2][7] > 0) {
                            if (s[v2] != this.field_201[field_127[v2][0]][6]
                                    || (u[v2] != this.field_201[field_127[v2][0]][13]
                                            && u[v2] != this.field_201[field_127[v2][0]][14])) {
                                break;
                            }
                            continue;
                        }

                        if (field_127[v2][10] > 0) {
                            if (s[v2] != this.field_201[field_127[v2][0]][2]
                                    || u[v2] != this.field_201[field_127[v2][0]][12]) {
                                break;
                            }
                            u[v2] = this.field_201[field_127[v2][0]][11];
                            break;
                        }

                        if (s[v2] != this.field_201[field_127[v2][0]][9]) {
                            break;
                        }

                        if (u[v2] == 5) {
                            field_127[v2][24] = 15;
                            break;
                        }

                        if (u[v2] < 6) {
                            break;
                        }

                        if (field_127[v2][24] > 0) {
                            u[v2] = 6 + field_127[v2][24] % 2;
                            field_127[v2][24]--;
                            if (field_127[v2][24] > 0) {
                                continue;
                            }
                            if (field_127[v2][24] != 0) {
                                break;
                            }
                            field_127[v2][17] = 7;
                            u[v2] = 8;
                            continue;
                        }

                        if (field_127[v2][17] <= 0) {
                            break;
                        }
                        u[v2] = 8 + field_127[v2][17] % 2;
                        field_127[v2][17]--;
                        if (field_127[v2][17] != 0) {
                            continue;
                        }
                        field_127[v2][24] = 0;
                        field_127[v2][17] = 0;
                        break;
                    case 5:
                        if (s[v2] == 1 || s[v2] == 2) {
                            if (field_128[1] == -1) {
                                if (u[v2] != 0) {
                                }

                                if (u[v2] == 18) {
                                    if (field_128[13] == 1) {
                                        this.i(3);
                                    }
                                    if (field_128[13] == 0) {
                                        this.i(0);
                                    }
                                }
                            }
                        } else if (s[v2] == 5 || s[v2] == 6) {
                            if (u[v2] == 17 && field_128[1] == -1) {
                                this.i(2);
                            }
                        } else if (s[v2] == 8 && u[v2] >= 80) {
                            field_127[v2][28] = 1;
                            continue;
                        }
                        break;
                    default:
                        break;
                }
            }

            u[v2]++;
            int v4 = field_128[0] == -1
                ? field_72[field_127[v2][0]].getNumFrame(s[v2])
                : field_72[v2].getNumFrame(s[v2]);
            if (u[v2] * 65536 <= v4) {
                continue;
            }

            if (v2 == 0) {
                if (s[v2] == 5) {
                    u[v2] = v4 / 65536;
                    field_127[v2][28] = 1;
                    continue;
                }

                if (s[v2] == 2) {
                    s[v2] = 0;
                } else if (6 <= t[v2] && t[v2] <= 8) {
                    s[v2] = t[v2];
                    t[v2] = 0;
                } else if (6 <= s[v2] && s[v2] <= 8) {
                    s[v2] = 0;
                    if (field_127[0][24] == 0) {
                        s[v2] = 11;
                    }
                } else if (15 <= s[v2] && s[v2] <= 17) {
                    s[v2] = 14;
                } else if (26 <= s[v2] && s[v2] <= 28) {
                    s[v2] = 14;
                    if (field_127[0][24] == 0 && (v1 & D[0]) != 0) {
                        field_127[0][24]++;
                    }
                } else {
                    if (21 <= s[v2] && s[v2] <= 23) {
                        s[v2] = 2;
                        u[v2] = 6;
                        continue;
                    }

                    if (s[v2] == 24) {
                        if (this.field_179[A[2]][11][1] == 1) {
                            s[v2] = 2;
                            u[v2] = 6;
                            field_127[0][27] = this.field_179[A[2]][11][4];
                            continue;
                        }

                        s[v2] = 0;
                    } else if (18 <= s[v2] && s[v2] <= 20) {
                        s[v2] = 14;
                        if (field_127[0][24] == 0 && (v1 & D[0]) != 0) {
                            field_127[0][24]++;
                        }
                    } else if (s[v2] == 14) {
                        s[v2] = 0;

                        if (A[0] == 1) {
                            if (field_121) {
                                field_127[0][24] = 0;
                                field_121 = false;
                            }

                            if (field_127[0][24] == 0 && (v1 & D[0]) != 0) {
                                field_127[0][24]++;
                            }
                        }
                    } else if (s[v2] == 4) {
                        s[v2] = 0;
                    } else if (s[v2] == 12) {
                        s[v2] = 0;
                    } else if (s[v2] == 13) {
                        s[v2] = 0;
                    } else if (s[v2] == 10) {
                        s[v2] = 0;
                    } else if (s[v2] == 9) {
                        s[v2] = 0;
                    } else if (s[v2] == 11) {
                        if (field_65[0] > field_117[0] * 150) {
                            s[v2] = 2;
                            u[v2] = 6;
                            continue;
                        }

                        s[v2] = 0;
                    } else if (26 <= s[v2] && s[v2] <= 28) {
                        s[v2] = 0;
                    } else if (s[v2] == 3) {
                        s[v2] = 0;
                    }
                }
            } else {
                switch (field_127[v2][0]) {
                    case 4:
                        if (s[v2] == this.field_201[field_127[v2][0]][9]) {
                            s[v2] = this.field_201[field_127[v2][0]][1];
                        }
                    case 1:
                    case 2:
                    case 3:
                        if (s[v2] == this.field_201[field_127[v2][0]][1]) {
                            break;
                        }

                        if (s[v2] == this.field_201[field_127[v2][0]][0]) {
                            if (field_127[v2][0] == 2) {
                                this.k(v2);
                                s[v2] = this.field_201[field_127[v2][0]][8];
                            }

                            if (field_127[v2][0] != 3) {
                                break;
                            }
                            s[v2] = this.field_201[field_127[v2][0]][1];
                            break;
                        }

                        if (s[v2] == this.field_201[field_127[v2][0]][2]) {
                            s[v2] = this.field_201[field_127[v2][0]][4];
                            break;
                        }

                        if (s[v2] == this.field_201[field_127[v2][0]][3]) {
                            s[v2] = this.field_201[field_127[v2][0]][1];
                            break;
                        }

                        if (s[v2] == this.field_201[field_127[v2][0]][4]) {
                            s[v2] = this.field_201[field_127[v2][0]][1];
                            break;
                        }

                        if (s[v2] == this.field_201[field_127[v2][0]][6]) {
                            s[v2] = this.field_201[field_127[v2][0]][1];
                            break;
                        }

                        if (s[v2] == this.field_201[field_127[v2][0]][7]) {
                            s[v2] = this.field_201[field_127[v2][0]][1];
                            if (field_127[v2][0] == 3 || (field_53.nextInt() >>> 1) % 1000 >= 100) {
                                break;
                            }
                            s[v2] = this.field_201[field_127[v2][0]][7];
                            break;
                        }

                        if (s[v2] == this.field_201[field_127[v2][0]][8]) {
                            s[v2] = this.field_201[field_127[v2][0]][1];
                            field_127[v2][6] = 0;

                            if (field_127[v2][0] == 2) {
                                Vector3D v8 = new Vector3D(g[v2], field_65[v2], field_66[v2]);
                                field_64 = this.method_14(v2);
                                v8.x += (field_64.m02 * field_127[v2][4]) >> 12;
                                v8.z -= (field_64.m22 * field_127[v2][4]) >> 12;
                                v8.x -= g[0];
                                v8.y -= field_65[0];
                                v8.z -= field_66[0];
                                if (this.a(v8) < field_127[0][4] + field_127[v2][4]
                                        && (field_53.nextInt() >>> 1) % 1000 < 800) {
                                    s[v2] = this.field_201[field_127[v2][0]][7];
                                }
                            }

                            if (field_127[v2][0] != 3 || field_65[v2] <= 0) {
                                break;
                            }
                            field_127[v2][42] = 1;
                            break;
                        }

                        if (s[v2] != this.field_201[field_127[v2][0]][5] || field_127[v2][13] != 0) {
                            break;
                        }
                        field_127[v2][13] = 1;
                        this.l(v2);
                        if (field_101 == 0 || field_101 == 1) {
                            field_127[v2][15] = 1;
                        }

                        if (field_127[v2][15] > 0) {
                            field_127[v2][6] = 20;
                            break;
                        }

                        field_127[v2][28] = 1;
                        break;
                    case 5:
                        if (s[v2] == this.field_201[field_127[v2][0]][1]) {
                            if (field_128[1] == 3 || t[v2] < 0) {
                                break;
                            }
                            s[v2] = t[v2];
                            t[v2] = -1;
                            break;
                        }

                        if (s[v2] == 1) {
                            s[v2] = this.field_201[field_127[v2][0]][1];
                            break;
                        }

                        if (s[v2] == 2) {
                            s[v2] = this.field_201[field_127[v2][0]][1];
                            break;
                        }

                        if (s[v2] == 3) {
                            s[v2] = this.field_201[field_127[v2][0]][1];
                            break;
                        }

                        if (s[v2] == 4) {
                            s[v2] = this.field_201[field_127[v2][0]][1];
                            break;
                        }

                        if (s[v2] == 5) {
                            s[v2] = this.field_201[field_127[v2][0]][1];
                            field_128[1] = -1;
                            break;
                        }

                        if (s[v2] == 6) {
                            s[v2] = this.field_201[field_127[v2][0]][1];
                            field_128[1] = -1;
                            break;
                        }

                        if (s[v2] != this.field_201[field_127[v2][0]][3]) {
                            break;
                        }
                        int v7 = field_53.nextInt();
                        s[v2] = 3 + (v7 >>> 1) % 2 * 2 + (field_115[0] % 16 >= 8 ? 1 : 0);
                        break;
                    case 6:
                        if (field_127[2][13] == 0) {
                            field_127[2][13] = 1;
                            field_128[1] = -1;
                        }
                        break;
                    default:
                        break;
                }
            }

            u[v2] = 0;
        }
    }

    private void j(int p1) {
        int v2 = l.b(field_66[0] - field_66[p1], g[0] - g[p1]);
        int v3 = this.method_16(n[p1], 1024 + v2);

        if (v3 < -500) {
            n[p1] += 500;
            n[p1] %= 4096;
        } else if (v3 > 500) {
            n[p1] -= 500;
            n[p1] %= 4096;
        } else {
            n[p1] = 1024 + v2 + 4096;
            n[p1] %= 4096;
        }
    }

    private void k(int p1) {
        Vector3D v2 = new Vector3D();
        int v3 = n[p1];

        v2.x = g[p1] - g[0];
        v2.y = field_65[p1] - field_65[0];
        v2.z = field_66[p1] - field_66[0];
        int v4 = this.a(v2);
        if (v4 == 0) {
            v4 = 1;
        }

        for (int v7 = 0; v7 < 3; v7++) {
            if (v4 < 1000) {
                g[p1] = g[0];
                field_65[p1] = field_65[0];
                field_66[p1] = field_66[0];
                n[p1] = (v3 + (field_53.nextInt() >>> 1) % 2048 + 1024) % 4096;
                this.method_15(p1, 0, 0, field_127[0][4] + field_127[p1][4] - 1);
                this.method_40(p1, 0);
            } else {
                this.method_15(p1, 0, 0, 1000);
            }

            field_115[p1] = this.c(g[p1], field_66[p1]);

            if (field_115[p1] != -1 && field_76.a[field_115[p1]] < 31) {
                field_65[p1] = (field_76.a[field_115[p1]] & 0xff) * 150;
                field_116[p1] = field_65[p1] / 150;
            } else {
                g[p1] = j[p1];
                field_66[p1] = field_68[p1];
                field_115[p1] = this.c(g[p1], field_66[p1]);
            }

            for (int v9 = 1; v9 <= 3; v9++) {
                if (v9 == p1 || field_127[v9][1] == 0) {
                    continue;
                }
                v2.x = g[p1] - g[v9];
                v2.y = field_65[p1] - field_65[v9];
                v2.z = field_66[p1] - field_66[v9];
                v4 = this.a(v2);
                if (v4 == 0) {
                    v4 = 1;
                }

                if (v4 < field_127[v9][4] + field_127[p1][4]) {
                    g[p1] = j[p1];
                    field_66[p1] = field_68[p1];
                    n[p1] = v3;
                    break;
                }
            }

            if (v4 >= 1000 || n[p1] != v3) {
                return;
            }
        }
    }

    private void l(int p1) {
        field_131[p1 - 1].x = g[p1];
        field_131[p1 - 1].y = field_65[p1] + 300;
        field_131[p1 - 1].z = -field_66[p1];
        field_132[p1 - 1][0] = 3;
        field_132[p1 - 1][1] = this.e(0, p1);
        field_132[p1 - 1][3] = 300;

        if (field_132[p1 - 1][1] == 0) {
            field_132[p1 - 1][2] = this.e(4, p1);
        } else if (field_132[p1 - 1][1] == 1) {
            field_132[p1 - 1][2] = this.e(1, -1);
        }

        field_127[p1][23] = 0;
    }

    static int b(int p0, int p1) {
        int v2 = Math.abs(p1);
        int v3 = Math.abs(p0);

        if (field_109 == null) {
            field_109 = new short[(field_108.length << 3) + 1];
            field_109[0] = 0;
            short v4 = 0;
            for (int v5 = 0; v5 < field_109.length - 1; v5++) {
                v4 += (short) ((field_108[v5 >> 3] >> (v5 & 7)) & 1);
                field_109[v5 + 1] = v4;
            }

            field_108 = null;
        }

        if (v2 > v3) {
            if (p1 == 0) {
                return 0;
            }
        } else if (p0 == 0) {
            return 0;
        }

        short v8 = v2 > v3
            ? field_109[v3 * (field_109.length - 1) / v2]
            : field_109[v2 * (field_109.length - 1) / v3];
        if (p1 >= 0) {
            if (p0 >= 0) {
                return v2 > v3 ? (int) v8 : 1024 - v8;
            }
            if (v2 > v3) {
                return -v8;
            }
            return -1024 + v8;
        }

        if (p0 >= 0) {
            return v2 > v3 ? 2048 - v8 : 1024 + v8;
        }
        if (v2 > v3) {
            return -2048 + v8;
        }
        return -1024 - v8;
    }

    // $SF: renamed from: a
    private boolean method_19(int p1, int p2) {
        int[] v3 = new int[] { 1, 1, 5, 1, 50, 50, 50, 10, 4, 11, 5, 3, 8, 5, 3, 3, 2, 7, 3, 1, 2, 1, 1, 1, 1 };
        boolean v4 = false;

        for (; true; p1++) {
            try {
                if (p1 >= p2) {
                    return v4;
                }
                RecordStore v7 = RecordStore.openRecordStore("" + p1, true);
                if (v7.getNumRecords() != v3[p1]) {
                    for (int v11 = v7.getNumRecords(); v11 < v3[p1]; v11++) {
                        v7.addRecord("0".getBytes(), 0, 1);
                    }
                } else if (p1 == 24) {
                    byte[] v12 = v7.getRecord(1);
                    if ("rsdmc".equals(new String(v12))) {
                        v4 = true;
                    }
                }

                v7.closeRecordStore();
            } catch (RecordStoreException e2) {
            }
        }
    }

    private void B() {
        this.field_148.b = 0;
        this.field_148.field_18[0] = 640;
        this.field_148.field_18[1] = 65600;
        this.field_148.field_18[2] = 3072;
        this.field_148.field_18[3] = 10;
        this.field_148.field_18[4] = 1;
        this.field_148.field_19[0] = 1;
        for (int v1 = 1; v1 < 50; v1++) {
            this.field_148.field_19[v1] = 0;
        }
        for (int v2 = 0; v2 < 50; v2++) {
            this.field_148.field_20[v2] = -1;
        }
        for (int v3 = 0; v3 < 50; v3++) {
            this.field_148.field_21[v3] = 0;
        }
        for (int v4 = 0; v4 < 10; v4++) {
            this.field_148.d[v4] = 0;
        }
        field_97 = 0;
        field_96 = 0;
        for (int v5 = 0; v5 < 4; v5++) {
            this.field_148.e[v5] = 0;
        }
        for (int v6 = 0; v6 < 11; v6++) {
            this.field_148.f[v6] = 0;
        }
        for (int v7 = 0; v7 < 5; v7++) {
        }
        this.field_148.f[0] = 1;
        this.field_148.f[3] = 1;
        this.field_148.f[6] = 1;
        this.field_148.f[7] = 1;
        for (int v8 = 0; v8 < 3; v8++) {
            this.field_148.field_22[v8] = 0;
        }
        this.field_148.field_22[0] = 1;
        for (int v9 = 0; v9 < 8; v9++) {
            this.field_148.i[v9] = 0;
        }
        for (int v10 = 0; v10 < 5; v10++) {
            this.field_148.j[v10] = 0;
        }
        for (int v11 = 0; v11 < 3; v11++) {
            this.field_148.k[v11] = 0;
        }
        for (int v12 = 0; v12 < 3; v12++) {
            this.field_148.l[v12] = 0;
        }
        for (int v13 = 0; v13 < 2; v13++) {
            this.field_148.m[v13] = 0;
        }
        for (int v14 = 0; v14 < 7; v14++) {
            this.field_148.n[v14] = 0;
        }
        for (int v15 = 0; v15 < 12; v15++) {
            this.field_148.field_23[v15] = 0;
        }
        this.field_148.field_24 = 0;
        for (int v16 = 0; v16 < 2; v16++) {
            this.field_148.field_25[v16] = 0;
        }
        this.field_148.field_26 = 0;
    }

    private void C() {
        this.field_148.field_19[0] = 1;
        for (int v1 = 1; v1 < 50; v1++) {
            this.field_148.field_19[v1] = 0;
        }
        for (int v2 = 0; v2 < 50; v2++) {
            this.field_148.field_20[v2] = -1;
        }
        for (int v3 = 0; v3 < 50; v3++) {
            this.field_148.field_21[v3] = 0;
        }
        for (int v4 = 0; v4 < 10; v4++) {
            this.field_148.d[v4] = 0;
        }
        field_97 = 0;
        field_96 = 0;
        for (int v5 = 0; v5 < 7; v5++) {
            this.field_148.n[v5] = 0;
        }
        this.a(false);
    }

    private void m(int p1) {
        if (p1 >= 2) {
            for (int v2 = 0; v2 < 4; v2++) {
                this.field_148.e[v2] = 1;
            }
            for (int v4 = 0; v4 < 11; v4++) {
                this.field_148.f[v4] = 1;
            }
            for (int v5 = 0; v5 < 3; v5++) {
                this.field_148.field_22[v5] = 1;
            }
            for (int v7 = 0; v7 < 8; v7++) {
                this.field_148.i[v7] = 1;
            }
            for (int v9 = 0; v9 < 5; v9++) {
                this.field_148.j[v9] = 1;
            }
            for (int v11 = 0; v11 < 3; v11++) {
                this.field_148.k[v11] = 1;
            }
            for (int v12 = 0; v12 < 3; v12++) {
                this.field_148.l[v12] = 1;
            }
            for (int v13 = 0; v13 < 2; v13++) {
                this.field_148.m[v13] = 1;
            }
            for (int v14 = 0; v14 < 7; v14++) {
                this.field_148.n[v14] = 2;
            }
            return;
        }

        for (int v3 = 0; v3 < 50 - (p1 == 1 ? 1 : 0); v3++) {
            this.field_148.field_19[v3] = 2;
        }
        for (int v6 = 0; v6 < 50; v6++) {
            this.field_148.field_20[v6] = 1;
        }
        for (int v8 = 0; v8 < 50; v8++) {
            this.field_148.field_21[v8] = 1;
        }
        for (int v10 = 0; v10 < 10; v10++) {
            this.field_148.d[v10] = 1;
        }

        if (p1 == 1) {
            field_97 = 49;
            field_96 = 49;
        }
    }

    private void D() {
        int v1 = 0;
        try {
            for (; v1 < 23; v1++) {
                RecordStore v2 = RecordStore.openRecordStore("" + v1, true);
                for (int v3 = 0; v3 < v2.getNumRecords(); v3++) {
                    byte[] v4 = v2.getRecord(v3 + 1);
                    switch (v1) {
                        case 0:
                            this.field_148.a = v4[0];
                            continue;
                        case 1:
                            this.field_148.b = v4[0];
                            continue;
                        case 2:
                            this.field_148.field_18[v3] = Integer.parseInt(new String(v4));
                            continue;
                        case 3:
                            this.field_148.c = v4[0];
                            continue;
                        case 4:
                            this.field_148.field_19[v3] = v4[0];
                            continue;
                        case 5:
                            this.field_148.field_20[v3] = v4[0];
                            continue;
                        case 6:
                            this.field_148.field_21[v3] = v4[0];
                            continue;
                        case 7:
                            this.field_148.d[v3] = v4[0];
                            continue;
                        case 8:
                            this.field_148.e[v3] = v4[0];
                            continue;
                        case 9:
                            this.field_148.f[v3] = v4[0];
                            continue;
                        case 10:
                            this.field_148.g[v3] = v4[0];
                            continue;
                        case 11:
                            this.field_148.field_22[v3] = v4[0];
                            continue;
                        case 12:
                            this.field_148.i[v3] = v4[0];
                            continue;
                        case 13:
                            this.field_148.j[v3] = v4[0];
                            continue;
                        case 14:
                            this.field_148.k[v3] = v4[0];
                            continue;
                        case 15:
                            this.field_148.l[v3] = v4[0];
                            continue;
                        case 16:
                            this.field_148.m[v3] = v4[0];
                            continue;
                        case 17:
                            this.field_148.n[v3] = v4[0];
                            continue;
                        case 18:
                            this.field_148.field_23[v3] = Integer.parseInt(new String(v4));
                            continue;
                        case 19:
                            this.field_148.field_24 = Integer.parseInt(new String(v4));
                            continue;
                        case 20:
                            this.field_148.field_25[v3] = Integer.parseInt(new String(v4));
                            continue;
                        case 21:
                            this.field_148.field_26 = v4[0];
                            continue;
                        case 22:
                            this.field_148.field_27 = v4[0];
                            break;
                        default:
                            break;
                    }
                }

                v2.closeRecordStore();
            }
        } catch (RecordStoreException e2) {
        }
    }

    private void a(boolean p1) {
        byte[] v2 = new byte[1];
        try {
            this.E();

            for (int v3 = 0; v3 < 23; v3++) {
                RecordStore v5 = RecordStore.openRecordStore("" + v3, true);
                int v6 = v5.getNumRecords();

                for (int v7 = 0; v7 < v6; v7++) {
                    boolean v8 = false;
                    int v9 = 0;

                    switch (v3) {
                        case 0:
                            if (p1) {
                                this.field_148.a = 1;
                            } else {
                                this.field_148.a = 0;
                            }
                            v2[0] = this.field_148.a;
                            break;
                        case 1:
                            v2[0] = this.field_148.b;
                            break;
                        case 2:
                            v8 = true;
                            v9 = this.field_148.field_18[v7];
                            break;
                        case 3:
                            v2[0] = this.field_148.c;
                            break;
                        case 4:
                            v2[0] = this.field_148.field_19[v7];
                            break;
                        case 5:
                            v2[0] = this.field_148.field_20[v7];
                            break;
                        case 6:
                            v2[0] = this.field_148.field_21[v7];
                            break;
                        case 7:
                            v2[0] = this.field_148.d[v7];
                            break;
                        case 8:
                            v2[0] = this.field_148.e[v7];
                            break;
                        case 9:
                            v2[0] = this.field_148.f[v7];
                            break;
                        case 10:
                            v2[0] = this.field_148.g[v7];
                            break;
                        case 11:
                            v2[0] = this.field_148.field_22[v7];
                            break;
                        case 12:
                            v2[0] = this.field_148.i[v7];
                            break;
                        case 13:
                            v2[0] = this.field_148.j[v7];
                            break;
                        case 14:
                            v2[0] = this.field_148.k[v7];
                            break;
                        case 15:
                            v2[0] = this.field_148.l[v7];
                            break;
                        case 16:
                            v2[0] = this.field_148.m[v7];
                            break;
                        case 17:
                            v2[0] = this.field_148.n[v7];
                            break;
                        case 18:
                            v8 = true;
                            v9 = this.field_148.field_23[v7];
                            break;
                        case 19:
                            v8 = true;
                            v9 = this.field_148.field_24;
                            break;
                        case 20:
                            v8 = true;
                            v9 = this.field_148.field_25[v7];
                            break;
                        case 21:
                            v2[0] = this.field_148.field_26;
                            break;
                        case 22:
                            v2[0] = this.field_148.field_27;
                            break;
                        default:
                            break;
                    }

                    if (v8) {
                        v5.setRecord(v7 + 1, Integer.toString(v9).getBytes(), 0, Integer.toString(v9).length());
                    } else {
                        v5.setRecord(v7 + 1, v2, 0, 1);
                    }
                }

                v5.closeRecordStore();
            }
        } catch (RecordStoreException e2) {
        }

        try {
            RecordStore v4 = RecordStore.openRecordStore("24", true);
            v4.setRecord(1, "rsdmc".getBytes(), 0, "rsdmc".length());
            v4.closeRecordStore();
        } catch (RecordStoreException e3) {
        }
    }

    public void l() {
        RecordStore v1 = null;
        try {
            v1 = RecordStore.openRecordStore("lgm", true);

            if (v1.getNumRecords() != 0) {
                byte[] v6 = v1.getRecord(1);
                DataInputStream v7 = new DataInputStream(new ByteArrayInputStream(v6));

                this.field_224 = v7.readByte();
                this.field_145 = v7.readBoolean();
                v7.close();
            }
        } catch (Exception e4) {
        } finally {
            try {
                if (v1 != null) {
                    v1.closeRecordStore();
                }
            } catch (Exception e3) {
            }
        }
    }

    public void m() {
        RecordStore v1 = null;
        try {
            RecordStore.deleteRecordStore("lgm");
        } catch (Exception e3) {
        }

        try {
            try {
                v1 = RecordStore.openRecordStore("lgm", true);

                ByteArrayOutputStream v5 = new ByteArrayOutputStream();
                DataOutputStream v6 = new DataOutputStream(v5);

                v6.writeByte(this.field_224);
                v6.writeBoolean(this.field_145);
                byte[] v7 = v5.toByteArray();
                v1.addRecord(v7, 0, v7.length);
            } finally {
                if (v1 != null) {
                    v1.closeRecordStore();
                }
            }
        } catch (Exception e4) {
        }
    }

    private void E() {
        this.field_148.b = (byte) (field_104 ? 0 : 1);

        if (D != null) {
            for (int v1 = 0; v1 < 5; v1++) {
                this.field_148.field_18[v1] = D[v1];
            }
        }

        if (A != null) {
            this.field_148.e[1] = (byte) A[1];
            this.field_148.e[2] = (byte) A[2];
            this.field_148.e[3] = (byte) A[3];
        }
    }

    public byte[] a(String p1) {
        byte[] v2 = new byte[256];
        ByteArrayOutputStream v3 = new ByteArrayOutputStream();
        HttpConnection v4 = null;
        InputStream v5 = null;
        byte[] v6 = null;

        try {
            label0: {
                label1: {
                    label2: {
                        label3: {
                            try {
                                v3.reset();
                                String v14 = DevilMayCry_J.a.getAppProperty("DMC-URL") + p1;
                                if (c) {
                                    return null;
                                }
                                v4 = (HttpConnection) Connector.open(v14, Connector.READ, true);
                                v4.setRequestMethod(HttpConnection.GET);

                                if (!c) {
                                    int v17 = v4.getResponseCode();
                                    if (c) {
                                        break label3;
                                    }
                                    if (v17 < HttpConnection.HTTP_OK || v17 >= HttpConnection.HTTP_MULT_CHOICE) {
                                        break label1;
                                    }
                                    int v24 = Integer.parseInt(v4.getHeaderField("Content-Length"));
                                    v5 = v4.openInputStream();
                                    int v26 = 0;
                                    while (true) {
                                        int v27 = v5.read(v2, 0, v2.length);
                                        if (v27 == -1) {
                                            break;
                                        }
                                        v26 += v27;
                                        v3.write(v2, 0, v27);
                                        if (!c) {
                                            continue;
                                        }

                                        try {
                                            v4.close();
                                            v4 = null;
                                        } catch (Exception e8) {
                                        }

                                        try {
                                            v5.close();
                                            v5 = null;
                                        } catch (Exception e9) {
                                        }
                                        break label2;
                                    }

                                    try {
                                        v5.close();
                                        v5 = null;
                                    } catch (Exception e10) {
                                    }

                                    try {
                                        v4.close();
                                        v4 = null;
                                    } catch (Exception e11) {
                                    }

                                    if (v26 == v24) {
                                    }
                                    v6 = v3.toByteArray();
                                    break label0;
                                }
                            } catch (Exception e2) {
                                if (!e2.getMessage().equals("network locked")) {
                                }
                                return v6;
                            } catch (Throwable e7) {
                                return v6;
                            }

                            try {
                                v4.close();
                                v4 = null;
                                return null;
                            } catch (Exception e12) {
                                return null;
                            } catch (Throwable e13) {
                                return v6;
                            }
                        }

                        try {
                            v4.close();
                            v4 = null;
                            return null;
                        } catch (Exception e14) {
                            return null;
                        } catch (Throwable e15) {
                            return v6;
                        }
                    }

                    try {
                        v3.close();
                        v3 = null;
                        return null;
                    } catch (Exception e16) {
                        return null;
                    } catch (Throwable e17) {
                        return v6;
                    }
                }

                try {
                    v4.close();
                    v4 = null;
                    return null;
                } catch (Exception e18) {
                    return null;
                } catch (Throwable e19) {
                    return v6;
                }
            }

            try {
                v3.close();
                v3 = null;
                return v6;
            } catch (Exception e20) {
                return v6;
            } catch (Throwable e21) {
                return v6;
            }
        } finally {
            try {
                v4.close();
            } catch (Exception e4) {
            }

            try {
                v5.close();
            } catch (Exception e5) {
            }

            try {
                v3.close();
            } catch (Exception e6) {
            }
        }
    }

    // $SF: renamed from: a
    public int method_20(String p1) {
        HttpConnection v2 = null;
        int v3 = -1;

        try {
            label0: {
                try {
                    v2 = (HttpConnection) Connector.open(DevilMayCry_J.a.getAppProperty("DMC-URL") + p1, Connector.READ, true);
                    v2.setRequestMethod(HttpConnection.GET);
                    int v10 = v2.getResponseCode();
                    if (v10 < HttpConnection.HTTP_OK || v10 >= HttpConnection.HTTP_MULT_CHOICE) {
                        break label0;
                    }

                    try {
                        Thread.sleep(800L);
                    } catch (Exception e6) {
                    }

                    v3 = Integer.parseInt(v2.getHeaderField("Content-Length"));
                } catch (Exception e2) {
                    if (!e2.getMessage().equals("network locked")) {
                    }
                    return v3;
                } catch (Throwable e5) {
                    return v3;
                }

                try {
                    v2.close();
                    v2 = null;
                    return v3;
                } catch (Exception e7) {
                    return v3;
                } catch (Throwable e8) {
                    return v3;
                }
            }

            try {
                v2.close();
                v2 = null;
                return -1;
            } catch (Exception e9) {
                return -1;
            } catch (Throwable e10) {
                return v3;
            }
        } finally {
            try {
                v2.close();
            } catch (Exception e4) {
            }
        }
    }

    // $SF: renamed from: a
    public boolean method_21(String p1) {
        return true;
    }

    private void n(int p1) {
        field_114 = true;
        field_110 = new int[180];
        field_111 = new Vector3D[24];

        for (int v2 = 0; v2 < 6; v2++) {
            field_111[v2] = new Vector3D();
            field_111[v2].x = -this.field_189[p1][7] + this.field_189[p1][4] + this.field_189[p1][7] * 2 / 5 * v2;
            field_111[v2].y = this.field_189[p1][8] + this.field_189[p1][5];
            field_111[v2].z = this.field_189[p1][6];
        }

        for (int v3 = 6; v3 < 12; v3++) {
            field_111[v3] = new Vector3D();
            field_111[v3].x = -this.field_189[p1][7] + this.field_189[p1][4];
            field_111[v3].y = this.field_189[p1][8] + this.field_189[p1][5] - this.field_189[p1][8] * 2 / 5 * (v3 - 6);
            field_111[v3].z = this.field_189[p1][6];
        }

        for (int v4 = 12; v4 < 18; v4++) {
            field_111[v4] = new Vector3D();
            field_111[v4].x = this.field_189[p1][7] + this.field_189[p1][4];
            field_111[v4].y = this.field_189[p1][8] + this.field_189[p1][5] - this.field_189[p1][8] * 2 / 5 * (v4 - 12);
            field_111[v4].z = this.field_189[p1][6];
        }

        for (int v5 = 18; v5 < 24; v5++) {
            field_111[v5] = new Vector3D();
            field_111[v5].x = -this.field_189[p1][7] + this.field_189[p1][4] + this.field_189[p1][7] * 2 / 5 * (v5 - 18);
            field_111[v5].y = -this.field_189[p1][8] + this.field_189[p1][5];
            field_111[v5].z = this.field_189[p1][6];
        }

        F = new int[120];
        field_112 = new Vector3D[24];

        for (int v6 = 0; v6 < 6; v6++) {
            field_112[v6] = new Vector3D();
            field_112[v6].x = this.field_189[p1][2] / 5 * v6;
            field_112[v6].y = 0;
        }

        for (int v7 = 6; v7 < 12; v7++) {
            field_112[v7] = new Vector3D();
            field_112[v7].x = 0;
            field_112[v7].y = this.field_189[p1][3] / 5 * (v7 - 6);
        }

        for (int v8 = 12; v8 < 18; v8++) {
            field_112[v8] = new Vector3D();
            field_112[v8].x = this.field_189[p1][2];
            field_112[v8].y = this.field_189[p1][3] / 5 * (v8 - 12);
        }

        for (int v9 = 18; v9 < 24; v9++) {
            field_112[v9] = new Vector3D();
            field_112[v9].x = this.field_189[p1][2] / 5 * (v9 - 18);
            field_112[v9].y = this.field_189[p1][3];
        }

        int v10 = 0;
        for (int v11 = 0; v11 < 4; v11++) {
            for (int v13 = 6 * v11; v13 < 6 * (v11 + 1) - 1; v13++) {
                F[v10++] = this.field_189[p1][0] + field_112[v13].x;
                F[v10++] = this.field_189[p1][1] + field_112[v13].y;
                F[v10++] = this.field_189[p1][0] + field_112[v13 + 1].x;
                F[v10++] = this.field_189[p1][1] + field_112[v13 + 1].y;
                F[v10++] = this.field_189[p1][0] + (this.field_189[p1][2] >> 1);
                F[v10++] = this.field_189[p1][1] + (this.field_189[p1][3] >> 1);
            }
        }

        field_113 = this.field_188[p1][0];
    }

    private void F() {
        F = null;
        field_110 = null;

        if (field_111 != null) {
            for (int v1 = 0; v1 < 24; v1++) {
                field_111[v1] = null;
            }
            field_111 = null;
        }

        if (field_112 != null) {
            for (int v2 = 0; v2 < 24; v2++) {
                field_112[v2] = null;
            }
            field_112 = null;
        }
    }

    private void o(int p1) {
        int v2 = 0;
        int v3 = 0;
        int v4 = 0;

        if (field_114) {
            field_113 += this.field_188[p1][2];

            switch (p1) {
                case 1:
                    if (field_113 > 0) {
                        break;
                    }
                    field_113 = 4096;
                    field_114 = false;
                    break;
                case 0:
                    if (field_113 > 512) {
                        field_114 = false;
                    }
                    break;
                default:
                    break;
            }
        }

        for (int v8 = 0; v8 < 4; v8++) {
            for (int v12 = 6 * v8; v12 < 6 * (v8 + 1) - 1; v12++) {
                int v13 = 0;
                switch (p1) {
                    case 1:
                        v13 = field_113 % 4096 / this.field_191[p1][v12];
                        break;
                    case 0:
                        v13 = field_113 * this.field_191[p1][v12];
                        break;
                    default:
                        break;
                }

                this.d(0);
                this.field_154[0] = this.method_23(v12 % 2 == 0 ? field_113 : -field_113);

                if ((this.field_190[p1][v12] & 0xff00) == 0) {
                    if (v12 % 6 == 2) {
                        v3 = 0;
                    } else if (v12 % 6 < 2) {
                        v3 = -v13;
                    } else {
                        v3 = v13;
                    }
                } else if ((this.field_190[p1][v12] & 0xff00) == 256) {
                    v3 = -v13;
                } else if ((this.field_190[p1][v12] & 0xff00) == 4096) {
                    v3 = v13;
                }

                if ((this.field_190[p1][v12] & 0xff) == 0) {
                    if (v12 / 6 == 2) {
                        v4 = 0;
                    } else if (v12 / 6 < 2) {
                        v4 = v13;
                    } else {
                        v4 = -v13;
                    }
                } else if ((this.field_190[p1][v12] & 0xff) == 16) {
                    v4 = v13;
                } else if ((this.field_190[p1][v12] & 0xff) == 1) {
                    v4 = -v13;
                }

                int v21 = this.field_154[0].m00;
                int v22 = field_111[v12].x;
                int v23 = this.field_154[0].m10;
                int v24 = field_111[v12].x;
                int v25 = this.field_154[0].m20;
                int v26 = field_111[v12].x;
                int v27 = this.field_154[0].m01;
                int v28 = field_111[v12].y;
                int v29 = this.field_154[0].m11;
                int v30 = field_111[v12].y;
                int v31 = this.field_154[0].m21;
                int v32 = field_111[v12].y;
                int v33 = this.field_154[0].m02;
                int v34 = field_111[v12].z;
                int v35 = this.field_154[0].m12;
                int v36 = field_111[v12].z;
                int v37 = this.field_154[0].m22;
                int v38 = field_111[v12].z;

                field_110[v2++] = ((v21 * v22) >> 12) + ((v27 * v28) >> 12) + ((v33 * v34) >> 12) + v3;
                field_110[v2++] = ((v23 * v24) >> 12) + ((v29 * v30) >> 12) + ((v35 * v36) >> 12) + v4;
                field_110[v2++] = ((v25 * v26) >> 12) + ((v31 * v32) >> 12) + ((v37 * v38) >> 12) + v13;

                int v42 = this.field_154[0].m00;
                int v43 = field_111[v12 + 1].x;
                int v44 = this.field_154[0].m10;
                int v45 = field_111[v12 + 1].x;
                int v46 = this.field_154[0].m20;
                int v47 = field_111[v12 + 1].x;
                int v48 = this.field_154[0].m01;
                int v49 = field_111[v12 + 1].y;
                int v50 = this.field_154[0].m11;
                int v51 = field_111[v12 + 1].y;
                int v52 = this.field_154[0].m21;
                int v53 = field_111[v12 + 1].y;
                int v54 = this.field_154[0].m02;
                int v55 = field_111[v12 + 1].z;
                int v56 = this.field_154[0].m12;
                int v57 = field_111[v12 + 1].z;
                int v58 = this.field_154[0].m22;
                int v59 = field_111[v12 + 1].z;

                field_110[v2++] = ((v42 * v43) >> 12) + ((v48 * v49) >> 12) + ((v54 * v55) >> 12) + v3;
                field_110[v2++] = ((v44 * v45) >> 12) + ((v50 * v51) >> 12) + ((v56 * v57) >> 12) + v4;
                field_110[v2++] = ((v46 * v47) >> 12) + ((v52 * v53) >> 12) + ((v58 * v59) >> 12) + v13;
                field_110[v2++] = this.field_189[p1][4] + v3;
                field_110[v2++] = this.field_189[p1][5] + v4;
                field_110[v2++] = this.field_189[p1][6] + v13;
            }
        }
    }

    private void b(Graphics3D p1, int p2) {
        AffineTrans v3 = new AffineTrans();
        new AffineTrans();

        AffineTrans v4 = new AffineTrans();
        AffineTrans v5 = new AffineTrans();
        int v6 = 0;
        int v7 = 0;
        int v8 = 0;
        int v9 = 0;

        switch (p2) {
            case 0:
                int v14 = field_75[field_98].b[M * 5 + 1] & 0xff;
                byte v15 = field_75[field_98].b[M * 5 + 2];

                v6 = v14 % 16 * 400 - 3200 + 200;
                v7 = (field_76.a[v14] & 0xff) * 150;
                v8 = (v14 / 16 * 400 - 3200 + 200) * -1;

                switch (v15) {
                    case 0:
                        v8 += 190;
                        break;
                    case 1:
                        v9 = 1024;
                        v6 -= 190;
                        break;
                    case 2:
                        v9 = 2048;
                        v8 -= 190;
                        break;
                    case 3:
                        v9 = 3072;
                        v6 += 190;
                        break;
                    default:
                        break;
                }
                break;
            default:
                break;
        }

        v5.m00 = 4096;
        v5.m01 = 0;
        v5.m02 = 0;
        v5.m03 = v6;
        v5.m10 = 0;
        v5.m11 = 4096;
        v5.m12 = 0;
        v5.m13 = v7;
        v5.m20 = 0;
        v5.m21 = 0;
        v5.m22 = 4096;
        v5.m23 = -v8;

        if (v9 > 0) {
            v4.rotationY(v9);
            v5.multiply(v5, v4);
        }

        v3.multiply(field_62, v5);
        field_57.setAffineTrans(v3);
        p1.renderPrimitives(
            field_71[0],
            0,
            0,
            field_57,
            field_58,
            50344128,
            20,
            field_110,
            this.field_155,
            F,
            this.field_156
        );
    }

    // $SF: renamed from: a
    private boolean method_22() {
        return field_114;
    }

    // $SF: renamed from: b
    private AffineTrans method_23(int p1) {
        AffineTrans v2 = new AffineTrans();
        new AffineTrans();

        AffineTrans v3 = new AffineTrans();
        AffineTrans v4 = new AffineTrans();

        v4.m00 = 4096;
        v4.m01 = 0;
        v4.m02 = 0;
        v4.m03 = 0;
        v4.m10 = 0;
        v4.m11 = 4096;
        v4.m12 = 0;
        v4.m13 = 0;
        v4.m20 = 0;
        v4.m21 = 0;
        v4.m22 = 4096;
        v4.m23 = 0;
        v2.rotationX(p1);
        v3.rotationZ(-p1);
        v2.multiply(v2, v3);
        v4.multiply(v4, v2);
        return v4;
    }

    private void G() {
        int v1 = field_75[field_98].b[M * 5 + 1] & 0xff;
        byte v2 = field_75[field_98].b[M * 5 + 2];
        int v3 = v1 % 16 * 400 - 3200 + 200;
        int v4 = (v1 / 16 * 400 - 3200 + 200) * -1;
        int v5 = (field_76.a[v1] & 0xff) * 150 + 200;
        int v6;
        int v7;

        switch (v2) {
            default:
                v6 = v3;
                v7 = v4;
                break;
            case 0:
                v6 = v3;
                v7 = v4 - 1000;
                break;
            case 1:
                v6 = v3 + 1000;
                v7 = v4;
                break;
            case 2:
                v6 = v3;
                v7 = v4 + 1000;
                break;
            case 3:
                v6 = v3 - 1000;
                v7 = v4;
                break;
        }

        int v8 = v5 + 200;
        int v9 = v7 * -1;
        Vector3D v10 = new Vector3D(v6, v8, v9);
        Vector3D v11 = new Vector3D(v3 - v6, v5 - v8, v4 * -1 - v9);
        Vector3D v12 = new Vector3D(0, 4096, 0);

        field_62.setViewTrans(v10, v11, v12);
    }

    private void H() {
    }

    private void I() {
        this.aT += this.aU;

        if (this.aT >= 255) {
            this.aT = 255;
            this.field_159.b();
            this.c();
            this.q();
            this.l();
            this.field_207[this.field_224] = 25;
            this.aU *= -2;
            this.aV++;
        } else if (this.aT < 0) {
            this.aT = 0;
            this.a(-1);
        }
    }

    private void J() {
        int v1 = field_51.method_8();
        if ((v1 & 0x1000) != 0) {
            this.field_224--;
            this.field_224 += 5;
            this.field_224 %= 5;
            this.field_209 = 1;
        } else if ((v1 & 0x8000) != 0) {
            this.field_224++;
            this.field_224 %= 5;
            this.field_209 = 1;
        }

        if (v1 == 262144) {
            this.a();
        }

        if ((v1 & 0x10000) != 0 || v1 == 131072) {
            this.m();
            this.a(0, 0);
            this.a(6);
        }
    }

    private void p(int p1) {
        switch (p1) {
            case 0:
                this.be();
                k = new byte[4];
                for (int v2 = 0; v2 < 4; v2++) {
                    k[v2] = -1;
                }
                g = new int[9];
                field_65 = new int[9];
                field_66 = new int[9];
                j = new int[9];
                field_67 = new int[9];
                field_68 = new int[9];
                m = new int[9];
                n = new int[9];
                o = new int[9];
                p = new int[9];
                q = new int[9];
                r = new int[9];

                for (int v3 = 0; v3 < 9; v3++) {
                    g[v3] = 0;
                    field_65[v3] = 0;
                    field_66[v3] = 0;
                    j[v3] = 0;
                    field_67[v3] = 0;
                    field_68[v3] = 0;
                    m[v3] = 0;
                    n[v3] = 0;
                    o[v3] = 0;
                    p[v3] = 4096;
                    q[v3] = 4096;
                    r[v3] = 4096;
                }

                this.field_154 = new AffineTrans[2];
                for (int v5 = 0; v5 < 2; v5++) {
                    this.field_154[v5] = new AffineTrans();
                }

                label4: {
                    b v9;
                    try {
                        v9 = new b();
                    } catch (Exception e3) {
                        try {
                            break label4;
                        } finally {
                            ((b) null).close();
                        }
                    } catch (Throwable e2) {
                        ((b) null).close();
                        throw $sf$rethrow0(e2);
                    }

                    v9.close();
                }

                this.L();
                this.M();
                field_64 = new AffineTrans();
                field_69 = new Texture[2];
                field_70 = new Texture[2];
                field_71 = new Texture[1];
                field_72 = new ActionTable[6];
                s = new int[6];
                t = new int[6];
                u = new int[6];
                field_73 = new Figure[7];
                this.t();
                this.S();
                this.field_148.a();
                return;
            case 1:
                h = this.method_19(0, 25);
                return;
            case 2:
                if (h) {
                    this.D();
                }
                if (!h) {
                    this.B();
                }

                for (int v4 = 0; v4 < 10; v4++) {
                    if (this.field_148.d[v4] != 0) {
                        byte v7 = this.field_148.d[v4];
                        field_97 = v7;
                        field_96 = v7;
                    }
                }

                this.T();
                this.U();

                for (int v6 = 0; v6 < 50; v6++) {
                    if (field_77[v6].a[3] != -1 && this.field_148.field_19[field_77[v6].a[3]] != 2) {
                        this.field_148.field_19[field_77[v6].a[3]] = 4;
                    }
                }

                this.method_43(0, -1, true);
                this.method_54();
                field_104 = this.field_148.b == 0;
                D = new int[5];
                D[0] = this.field_148.field_18[0];
                D[1] = this.field_148.field_18[1];
                D[2] = this.field_148.field_18[2];
                D[4] = this.field_148.field_18[4];
                D[3] = this.field_148.field_18[3];

                if (this.field_148.a == 1) {
                    this.B();
                    this.E();
                }

                A = new int[4];
                A[0] = this.field_148.e[0];
                A[1] = this.field_148.e[1];
                A[2] = this.field_148.e[2];
                A[3] = this.field_148.e[3];
                B = new int[4];
                B[1] = this.field_148.k[A[1]];
                B[2] = this.field_148.l[A[2]];
                B[0] = this.field_148.m[A[0]];
                C = new int[8];
                for (int v10 = 0; v10 < 8; v10++) {
                    C[v10] = 0;
                }

                if (field_78 == null) {
                    field_78 = new d(this);
                    field_78.a();
                }

                this.z(0);
                this.u();
            default:
                return;
        }
    }

    private void K() {
    }

    private void l(Graphics p1) {
        this.b(p1, 0, 8, 0);
    }

    // $SF: renamed from: a
    private byte[] method_24(int p1) {
        try {
            String v3 = this.method_25(p1, 0);
            this.method_25(p1, 1);
            field_52.a(20060129);
            field_52.a(this.field_148.c & 0xff, "DMCData");
            byte[] v4 = field_52.method_4(v3);
            if (v4 != null) {
            }
            return v4;
        } catch (Exception e3) {
            return null;
        } catch (Throwable e2) {
            throw $sf$rethrow0(e2);
        }
    }

    // $SF: renamed from: a
    private String method_25(int p1, int p2) {
        String v4 = p2 == 0
            ? (new String[] {
                "DataA1.jar", "DataA8.jar", "DataA10.jar", "DataA11.jar", "DataA12.jar", "DataA13.jar", "DataA14.jar",
                "DataA15.jar", "DataA16.jar", "DataA17.jar", "DataA18.jar", "DataA9.jar", "DataA20.jar", "DataA21.jar",
                "DataA22.jar", "DataA23.jar", "DataA24.jar", "DataA25.jar", "DataA26.jar", "DataA27.jar", "DataA40.jar",
                "DataA41.jar", "DataA42.jar", "DataA43.jar", "DataA44.jar", "DataA45.jar", "DataM00.jar", "DataM01.jar",
                "DataM02.jar", "DataM03.jar", "DataM04.jar", "DataM05.jar", "DataM10.jar", "DataM11.jar", "DataM12.jar",
                "DataM13.jar", "DataM14.jar", "DataM15.jar", "DataM20.jar", "DataM21.jar", "DataM22.jar", "DataM23.jar",
                "DataM24.jar", "DataM25.jar", "DataA5.jar", "DataA7.jar", "DataA34.jar", "DataA30.jar", "DataA31.jar",
                "DataA32.jar", "DataA33.jar", "DataA2.jar", "DataA2.jar", "DataI00.jar", "DataI01.jar", "DataI02.jar",
                "DataI03.jar", "DataI04.jar", "DataI05.jar", "DataI06.jar", "DataI07.jar", "DataI08.jar", "DataI09.jar",
                "DataI10.jar", "DataI11.jar", "DataI12.jar"
            })[p1]
            : this.field_192[p1];
        return v4;
    }

    private void L() {
        try {
            field_57 = new FigureLayout();
            field_57.setCenter(this.getWidth() / 2, this.getHeight() / 2);
            field_57.setPerspective(50, 25000, 512);
            field_59 = new Light();
            field_59.setAmbIntensity(1536);
            field_59.setDirection(new Vector3D(2048, 2048, 0));
            field_59.setDirIntensity(4096);
            field_58 = new Effect3D();
            field_58.setLight(field_59);
            field_58.setSemiTransparentEnabled(true);
            field_58.setShading(0);
            field_58.setSphereMap(null);
            field_60 = new FigureLayout();
            field_60.setCenter(0, 0);
            field_60.setScale(4096, 4096);
            field_61 = new Effect3D();
            field_61.setLight(null);
            field_61.setSemiTransparentEnabled(false);
            field_61.setShading(0);
            field_61.setSphereMap(null);
        } catch (Exception e2) {
        }
    }

    private void M() {
        Vector3D v1 = new Vector3D(0, 0, 1000);
        Vector3D v2 = new Vector3D(0, 0, -1000);
        Vector3D v3 = new Vector3D(0, 4096, 0);

        if (field_62 == null) {
            field_62 = new AffineTrans();
        }
        field_62.setViewTrans(v1, v2, v3);
        if (field_63 == null) {
            field_63 = new AffineTrans();
        }
        field_63.setViewTrans(v1, v2, v3);
    }

    private void b(boolean p1) {
        try {
            if (!p1 || field_90 == null) {
                field_90 = Image.createImage("/logo.png");
            }
        } catch (Exception e2) {
        }
    }

    private void q(int p1) {
        field_52.a(20060129);
        field_52.a(this.field_148.c & 0xff, "DMCData");

        for (int v2 = 0; true; v2++) {
            try {
                label1: {
                    if (v2 < 100) {
                        field_90 = null;
                        System.gc();

                        try {
                            Thread.sleep(10L);
                        } catch (Exception e3) {
                        }

                        if (field_90 != null) {
                            break label1;
                        }
                        E = this.field_193[p1];
                        byte[] v4 = field_52.method_4(this.field_192[E]);
                        if (v4 != null) {
                        }
                        field_90 = Image.createImage(v4, 0, v4.length);
                    }

                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void n() {
        int v1 = (field_53.nextInt() >>> 1) % 5 + 1;
        if (v1 == 4) {
            v1 = 5;
        }
        this.q(v1);
    }

    private void N() {
        try {
            if (field_71[0] == null) {
                E = 44;
                byte[] v1 = this.method_24(E);
                field_71[0] = new Texture(v1, true);
            }
        } catch (Exception e2) {
            this.a(12);
        }
    }

    private void r(int p1) {
        int v2 = p1 == -1 ? 0 : p1;
        int v3 = p1 == -1 ? 3 : p1;

        try {
            for (; v2 <= v3; v2++) {
                if (v2 < 2) {
                    field_69[v2] = null;
                } else if (v2 < 4) {
                    field_70[v2 - 2] = null;
                }

                System.gc();

                try {
                    Thread.sleep(10L);
                } catch (Exception e4) {
                }

                if (v2 < 2) {
                    if (v2 == 0) {
                        E = 0;
                    } else if (field_75[field_98].e[0] >= 5) {
                        E = 46;
                    } else {
                        E = 11;
                    }
                } else if (v2 < 4) {
                    E = this.field_194[v2 - 2 + field_74.field_32[3] * 2];
                }

                byte[] v5 = this.method_24(E);
                if (v5 == null) {
                    return;
                }

                if (v2 < 2 && v2 != 0) {
                    boolean v6 = field_75[field_98].e[0] >= 5;
                    for (int v7 = 0; v7 < (v6 ? 1 : 4); v7++) {
                        int v8 = (field_74.field_32[15] & (3 << ((3 - v7) << 1))) >> ((3 - v7) << 1);
                        if (v8 <= 0) {
                            continue;
                        }
                        InputStream v9 = this.getClass().getResourceAsStream("pallet_" + (v6 ? 1 : 0) + "_" + (v8 - 1) + ".act");
                        try {
                            byte[] v11 = new byte[769];
                            v9.read(v11);

                            for (int v13 = this.field_200[v7 + (v6 ? 4 : 0)][0]; v13 < this.field_200[v7 + (v6 ? 4 : 0)][1]; v13++) {
                                v5[v13 * 4 + 14 + 40] = v11[v13 * 3 + 2];
                                v5[v13 * 4 + 1 + 14 + 40] = v11[v13 * 3 + 1];
                                v5[v13 * 4 + 2 + 14 + 40] = v11[v13 * 3];
                            }
                        } catch (Exception e5) {
                            try {
                                v9.close();
                            } catch (Exception e6) {
                            }
                            continue;
                        } catch (Throwable e2) {
                            try {
                                v9.close();
                            } catch (Exception e7) {
                            }

                            throw $sf$rethrow0(e2);
                        }

                        try {
                            v9.close();
                        } catch (Exception e8) {
                        }
                    }
                }

                if (v2 < 2) {
                    field_69[v2] = new Texture(v5, true);
                } else if (v2 < 4) {
                    field_70[v2 - 2] = new Texture(v5, true);
                }
            }
        } catch (Exception e3) {
            this.a(12);
        }
    }

    private void s(int p1) {
        int v2 = p1 == -1 ? 0 : p1;
        int v3 = p1 == -1 ? 4 : p1;
        int v4 = A[1] * 3 + A[2];
        int v6 = v2;

        try {
            for (; v6 <= v3; v6++) {
                if (v6 > 0) {
                    v4 = v6 + 9 - 1;
                }
                if (field_128 != null && field_128[0] != -1) {
                    v4 = (field_75[field_98].e[15 * (v6 - 1)] & 0xff) + 9 - 1;
                }
                E = this.field_198[v4];
                byte[] v10 = this.method_24(E);
                if (v10 == null) {
                    return;
                }

                if (v6 == 0) {
                    for (int v12 = 0; v12 < 10; v12++) {
                        System.gc();
                    }

                    try {
                        Thread.sleep(10L);
                    } catch (Exception e3) {
                    }

                    for (int v13 = 0; v13 < 1000; v13++) {
                    }
                }

                field_72[v6] = null;
                field_72[v6] = new ActionTable(v10);
            }
        } catch (Exception e2) {
            if (aa != 0) {
                throw new OutOfMemoryError();
            }
            this.a(12);
        }

        for (; v2 <= v3; v2++) {
            if (v2 == 0) {
                s[v2] = 0;
                t[v2] = -1;
            } else {
                s[v2] = 0;
                t[v2] = -1;
            }

            u[v2] = 0;
        }
    }

    private void t(int p1) {
        int v2 = p1 == -1 ? 0 : p1;
        int v3 = p1 == -1 ? 4 : p1;

        try {
            for (; v2 <= v3; v2++) {
                int v5 = v2;
                if (field_128 != null && field_128[0] != -1) {
                    v5 = field_75[field_98].e[15 * (v2 - 1)] & 0xff;
                }
                if (field_73[v2] != null) {
                    field_73[v2].setTexture(field_71[0]);
                }
                field_73[v2] = null;
                E = this.field_197[v5];
                field_73[v2] = new Figure("/" + this.field_192[E]);

                if (v2 == 0) {
                    field_73[v2].setTexture(field_69[0]);
                    field_73[v2].setPosture(field_72[v2], 0, 0);
                } else {
                    field_73[v2].setTexture(field_69[1]);
                    field_73[v2].setPosture(field_72[v2], 0, 0);
                }
            }
        } catch (Exception e2) {
            this.a(12);
        }
    }

    private void O() {
        for (int v1 = 1; v1 < 5; v1++) {
            if (field_73[v1] != null) {
                field_73[v1].setTexture(field_71[0]);
            }
        }

        field_69[1] = null;
    }

    private void P() {
        for (int v1 = 1; v1 < 5; v1++) {
            if (field_73[v1] != null) {
                field_73[v1].setTexture(field_71[0]);
            }
            field_73[v1] = null;
            field_72[v1] = null;
        }
    }

    private void Q() {
        for (int v1 = 0; v1 < 1; v1++) {
            if (field_73[5 + v1] != null) {
                field_73[5 + v1].setTexture(field_71[0]);
            }
            field_73[5 + v1] = null;
        }
    }

    private void u(int p1) {
        int v2 = 0;
        try {
            for (; v2 < 1; v2++) {
                E = 26 + field_74.field_32[3] * 6 + p1;
                byte[] v3 = this.method_24(E);
                if (v3 == null) {
                    return;
                }
                field_73[5 + v2] = new Figure(v3);
                field_73[5 + v2].setTexture(field_70);
            }
        } catch (Exception e2) {
            this.a(12);
        }
    }

    private void R() {
        int v1 = 0;
        try {
            for (; v1 < 1; v1++) {
                E = this.field_199[1];
                field_72[5 + v1] = null;
                field_72[5 + v1] = new ActionTable(this.field_192[E]);
            }
        } catch (Exception e2) {
        }

        int v2 = 0;
        try {
            for (; v2 < 1; v2++) {
                E = this.field_199[0];
                field_73[6 + v2] = null;
                field_73[6 + v2] = new Figure(this.field_192[E]);
                field_73[6 + v2].setTexture(field_71[0]);
                field_73[6 + v2].setPosture(field_72[5 + v2], 0, 0);
            }
        } catch (Exception e3) {
        }
    }

    private void S() {
        if (field_77 == null) {
            field_77 = new i[50];

            for (int v1 = 0; v1 < 50; v1++) {
                field_77[v1] = new i(this);
                field_77[v1].a();
            }
        }

        if (field_76 == null) {
            field_76 = new k(this);
            field_76.a();
        }

        if (field_74 == null) {
            field_74 = new m(this);
            field_74.a();
        }

        if (field_75 == null) {
            field_75 = new f[10];

            for (int v2 = 0; v2 < 10; v2++) {
                field_75[v2] = new f(this);
                field_75[v2].a();
            }
        }
    }

    private void v(int p1) {
        byte[] v2 = null;
        try {
            InputStream v5 = this.getClass().getResourceAsStream("MINFO.dat");
            label0: {
                try {
                    v5.skip(768 * p1 + 16);
                    v2 = new byte[768];
                    v5.read(v2);
                } catch (Exception e4) {
                    try {
                        v5.close();
                    } catch (Exception e5) {
                    }
                    break label0;
                } catch (Throwable e2) {
                    try {
                        v5.close();
                    } catch (Exception e6) {
                    }

                    throw $sf$rethrow0(e2);
                }

                try {
                    v5.close();
                } catch (Exception e7) {
                }
            }

            for (int v4 = 0; v4 < 16; v4++) {
                byte v10 = v2[v4];
            }

            for (int v9 = 0; v9 < 256; v9++) {
                field_76.a[v9] = v2[v9];
                field_76.b[v9] = v2[256 + v9];
                field_76.c[v9] = v2[512 + v9];
            }
        } catch (Exception e3) {
        }
    }

    private void T() {
        System.gc();

        try {
            Thread.sleep(10L);
        } catch (Exception e3) {
        }

        if (field_106 == null) {
            InputStream v1 = null;
            ByteArrayOutputStream v2 = new ByteArrayOutputStream();

            try {
                v1 = this.getClass().getResourceAsStream("TINFO.dat");
                byte[] v7 = new byte[256];
                while (true) {
                    int v8 = v1.read(v7, 0, v7.length);
                    if (v8 == -1) {
                        break;
                    }
                    v2.write(v7, 0, v8);
                }

                field_106 = v2.toByteArray();
                this.bf();
            } catch (Exception e6) {
            } finally {
                try {
                    v1.close();
                } catch (Exception e4) {
                }

                try {
                    v2.close();
                } catch (Exception e5) {
                }
            }
        }
    }

    private void w(int p1) {
        try {
            field_74.a[0] = this.field_225[p1][0];
        } catch (Exception e2) {
        }
    }

    private void x(int p1) {
        int v2 = 2068 + 4 * p1;
        int v3 = ((field_106[v2] & 0xff) << 0) + ((field_106[v2 + 1] & 0xff) << 8) + ((field_106[v2 + 2] & 0xff) << 16) + ((field_106[v2 + 3] & 0xff) << 24);

        try {
            field_74.b[0] = this.field_225[p1][1];
            field_74.b[1] = this.field_225[p1][2];
            int v4 = v3 + 512 + 152;
            field_74.c[0] = this.field_225[p1][3];
            field_74.c[1] = this.field_225[p1][4];
            for (int v5 = 0; v5 < 17; v5++) {
                field_74.field_32[v5] = field_106[v5 + v4];
            }
        } catch (Exception e2) {
        }
    }

    private void y(int p1) {
        int v2 = 2068 + 4 * p1;
        int v3 = ((field_106[v2] & 0xff) << 0) + ((field_106[v2 + 1] & 0xff) << 8) + ((field_106[v2 + 2] & 0xff) << 16) + ((field_106[v2 + 3] & 0xff) << 24) + 664;
        byte v4 = field_106[v3 + 2];
        int v5 = v3 + 17;
        int v7 = 0;

        try {
            for (; v7 < v4; v7++) {
                for (int v8 = 0; v8 < 3; v8++) {
                    field_75[v7].a[v8] = field_106[v8 + v5];
                }
                int v9 = v5 + 3;
                for (int v10 = 0; v10 < 3; v10++) {
                    for (int v13 = 0; v13 < 5; v13++) {
                        field_75[v7].b[v10 * 5 + v13] = field_106[v10 + 3 * v13 + v9];
                    }
                    field_75[v7].field_13[v10] = field_75[v7].b[v10 * 5 + 3];
                }

                int v11 = v9 + 15;
                for (int v12 = 0; v12 < 18; v12++) {
                    for (int v16 = 0; v16 < 2; v16++) {
                        field_75[v7].c[v12 * 2 + v16] = field_106[v12 + 18 * v16 + v11];
                    }
                    field_75[v7].g[v12] = field_75[v7].c[v12 * 2];
                }

                int v14 = v11 + 36;
                for (int v15 = 0; v15 < 2; v15++) {
                    for (int v19 = 0; v19 < 2; v19++) {
                        field_75[v7].d[v15 * 2 + v19] = field_106[v15 + 2 * v19 + v14];
                    }
                    field_75[v7].h[v15] = field_75[v7].d[v15 * 2];
                }

                v5 = v14 + 4;

                for (int v18 = 0; v18 < 3; v18++) {
                    for (int v20 = 0; v20 < 15; v20++) {
                        field_75[v7].e[15 * v18 + v20] = field_106[v20 + v5];
                    }
                    v5 += 15;
                }
            }
        } catch (Exception e2) {
        }
    }

    private void U() {
        int v1 = 2284;
        int v3 = 0;

        while (v3 < 50) {
            int v4 = v1 + 664;
            try {
                byte v5 = field_106[v4 + 2];
                field_77[v3].a[2] = field_106[v4];
                field_77[v3].a[3] = field_106[v4 + 1];
                field_77[v3].a[5] = field_106[v4 + 10];
                field_77[v3].a[6] = field_106[v4 + 11];

                for (int v6 = 0; v6 < 2; v6++) {
                    if (field_77[v3].a[2 + v6] >= 0 && field_77[field_77[v3].a[2 + v6]].a[4] == -1) {
                        field_77[field_77[v3].a[2 + v6]].a[4] = (byte) v3;
                    }
                }

                v1 = v4 + 17 + 103 * v5;
                v3++;
            } catch (Exception e2) {
                return;
            }
        }
    }

    private void V() {
        field_115 = new int[4];
        field_116 = new int[4];
        field_117 = new int[4];
        field_118 = new boolean[4];
        field_122 = new Vector3D();
        field_126 = new Vector3D();
        field_127 = new int[4][44];
        field_128 = new int[15];
        field_128[0] = -1;
        field_129 = new int[2];
        field_130 = new int[6];
        field_132 = new int[21][];
        for (int v1 = 0; v1 < 21; v1++) {
            field_132[v1] = new int[4];
        }
        field_131 = new Vector3D[21];
        for (int v2 = 0; v2 < 21; v2++) {
            field_131[v2] = new Vector3D();
        }
        field_135 = new int[2][];
        for (int v3 = 0; v3 < 2; v3++) {
            field_135[v3] = new int[2];
        }
        field_134 = new Vector3D[2];
        for (int v4 = 0; v4 < 2; v4++) {
            field_134[v4] = new Vector3D();
        }
        z = new int[8];
        field_136 = new int[6][10][7];
        field_137 = new Vector3D();
    }

    private void W() {
        field_137 = null;

        if (field_136 != null) {
            for (int v1 = 0; v1 < 6; v1++) {
                for (int v4 = 0; v4 < 10; v4++) {
                    field_136[v1][v4] = null;
                }
                field_136[v1] = (int[][]) null;
            }

            field_136 = (int[][][]) null;
        }

        z = null;

        if (field_134 != null) {
            for (int v2 = 0; v2 < 2; v2++) {
                field_134[v2] = null;
            }
            field_134 = null;
        }

        if (field_135 != null) {
            for (int v3 = 0; v3 < 2; v3++) {
                field_135[v3] = null;
            }
            field_135 = (int[][]) null;
        }

        if (field_131 != null) {
            for (int v5 = 0; v5 < 21; v5++) {
                field_131[v5] = null;
            }
            field_131 = null;
        }

        if (field_132 != null) {
            for (int v6 = 0; v6 < 21; v6++) {
                field_132[v6] = null;
            }
            field_132 = (int[][]) null;
        }

        field_130 = null;
        field_129 = null;
        field_128 = null;

        if (field_127 != null) {
            for (int v7 = 0; v7 < 4; v7++) {
                field_127[v7] = null;
            }
            field_127 = (int[][]) null;
        }

        field_126 = null;
        field_122 = null;
        field_118 = null;
        field_117 = null;
        field_116 = null;
        field_115 = null;
    }

    private void z(int p1) {
        this.Q();
        if (p1 <= 3) {
            this.P();
        }
        if (p1 <= 2) {
            this.O();
        }
        this.W();

        if (p1 <= 1) {
            for (int v2 = 0; v2 < 1; v2++) {
                if (field_73[5 + v2] != null) {
                    field_73[5 + v2].setTexture(field_71[0]);
                }
            }

            for (int v4 = 0; v4 < 2; v4++) {
                field_70[v4] = null;
            }
        }

        if (p1 <= 0) {
            this.v();

            for (int v3 = 0; v3 < 1; v3++) {
                field_73[6 + v3] = null;
                field_72[5 + v3] = null;
            }

            field_73[0] = null;
            field_72[0] = null;
        }
    }

    private void c(boolean p1) {
        for (int v2 = 0; v2 < 4; v2++) {
            if (!p1 && v2 == 0) {
                continue;
            }
            for (int v4 = 0; v4 < 44; v4++) {
                field_127[v2][v4] = 0;
            }
        }

        if (p1) {
            field_127[0][0] = 0;
            field_127[0][1] = 1;
            field_127[0][2] = 2000;
            field_127[0][3] = 2000;
            field_127[0][12] = 120;
            field_127[0][4] = 200;
            field_127[0][31] = 0;
            field_127[0][24] = -1;
            if (field_74.field_32[6] == 2) {
                field_127[0][2] = 2000 * (field_74.field_32[7] & 0xff) / 100;
            }
        }

        for (int v3 = 0; v3 < 3; v3++) {
            field_127[v3 + 1][0] = -1;
            field_127[v3 + 1][28] = 1;
            if ((field_75[field_98].e[15 * v3 + 5] & 0xff) <= 0) {
                continue;
            }
            field_127[v3 + 1][1] = 1;
            field_127[v3 + 1][12] = 120;
            field_127[v3 + 1][0] = field_75[field_98].e[15 * v3] & 0xff;
            field_127[v3 + 1][13] = field_75[field_98].e[15 * v3 + 7];
            field_127[v3 + 1][14] = field_75[field_98].e[15 * v3 + 4];
            field_127[v3 + 1][16] = field_75[field_98].e[15 * v3 + 13];
            field_127[v3 + 1][15] = field_75[field_98].e[15 * v3 + 1] & 0xff;
            field_127[v3 + 1][22] = field_75[field_98].e[15 * v3 + 12] & 0xff;
            field_127[v3 + 1][28] = 0;
            field_127[v3 + 1][18] = (field_75[field_98].e[15 * v3 + 8] & 0xff) * 10;
            field_127[v3 + 1][19] = field_75[field_98].e[15 * v3 + 9] & 0xff;
            field_127[v3 + 1][20] = field_75[field_98].e[15 * v3 + 10] & 0xff;
            field_127[v3 + 1][21] = field_75[field_98].e[15 * v3 + 11] & 0xff;
            field_127[v3 + 1][31] = field_75[field_98].e[15 * v3 + 14];
            field_127[v3 + 1][2] = (field_75[field_98].e[15 * v3 + 5] & 0xff) * 100;
            field_127[v3 + 1][3] = (field_75[field_98].e[15 * v3 + 5] & 0xff) * 100;
            field_127[v3 + 1][4] = (field_75[field_98].e[15 * v3 + 6] & 0xff) * 10;
            field_127[v3 + 1][35] = field_75[field_98].e[15 * v3 + 3] & 0xff;

            if (field_101 == 2) {
                field_127[v3 + 1][18] += 5 * field_78.a[4] / 5;
                field_127[v3 + 1][2] += 10 * field_78.a[4] / 5;
                field_127[v3 + 1][3] += 10 * field_78.a[4] / 5;
            }
        }

        for (int v5 = 0; v5 < 15; v5++) {
            field_128[v5] = 0;
        }
        field_128[0] = -1;
        field_128[1] = -1;

        if (field_127[1][0] > 4) {
            field_128[0] = field_75[field_98].e[0] & 0xff;

            if (field_101 == 2) {
                field_127[1][18] += 5 * field_78.a[4] / 5;
                field_127[1][2] += 10 * field_78.a[4] / 5;
                field_127[1][3] += 10 * field_78.a[4] / 5;
            }

            int v6 = 0;
            for (int v7 = 0; v7 < 3; v7++) {
                if (field_127[v7 + 1][2] > 0) {
                    v6++;
                }
            }

            field_128[10] = v6;
        }
    }

    private void A(int p1) {
        for (int v2 = 0; v2 < 4; v2++) {
            if ((p1 != -1 && p1 != v2) || field_127[v2][0] < 0) {
                continue;
            }
            int v3;
            if (v2 == 0) {
                v3 = field_75[field_98].a[1] & 0xff;
                n[v2] = (field_75[field_98].a[2] * 1024 + 2048) % 4096;

                if (field_98 != field_100) {
                    for (int v7 = 0; v7 < 3; v7++) {
                        if (field_75[field_98].b[v7 * 5] == field_100) {
                            v3 = field_75[field_98].b[v7 * 5 + 1] & 0xff;
                            n[v2] = field_75[field_98].b[v7 * 5 + 2] * 1024 % 4096;
                            break;
                        }
                    }
                }

                s[v2] = 0;
                t[v2] = -1;
            } else {
                v3 = field_75[field_98].e[15 * (v2 - 1) + 2] & 0xff;

                if (field_128[0] == 5) {
                    s[v2] = 0;
                    t[v2] = -1;
                    m[v2] = 4096;
                    n[v2] = 4096;
                    o[v2] = 4096;
                } else {
                    s[v2] = this.field_201[field_127[v2][0]][8];
                    t[v2] = -1;
                }
            }

            int[] v8 = g;
            int v9 = v3 % 16 * 400 - 3200 + 200;

            j[v2] = v9;
            v8[v2] = v9;

            int[] v10 = field_65;
            int[] v11 = field_67;
            int v12 = (field_76.a[v3] & 0xff) * 150;

            v11[v2] = v12;
            v10[v2] = v12;

            int[] v13 = field_66;
            int v14 = (v3 / 16 * 400 - 3200 + 200) * -1;

            field_68[v2] = v14;
            v13[v2] = v14;
            if (field_128[0] == 5) {
                g[v2] -= 200;
            }
            field_115[v2] = this.c(g[v2], field_66[v2]);
            field_116[v2] = field_65[v2] / 150;
            field_117[v2] = this.method_27(v2);
            field_118[v2] = true;
            u[v2] = 0;
        }
    }

    private void X() {
        this.d(true);
    }

    private void d(boolean p1) {
        System.gc();
        field_100 = 0;
        this.aa();
        this.p();
        X = -1;
        P = 0;
        field_57.setPerspective(50, 25000, 682);

        for (int v2 = 0; v2 < field_74.field_32[2]; v2++) {
            for (int v4 = 0; v4 < 3; v4++) {
                field_75[v2].b[v4 * 5 + 3] = field_75[v2].field_13[v4];
            }
            for (int v5 = 0; v5 < 18; v5++) {
                field_75[v2].c[v5 * 2] = field_75[v2].g[v5];
            }
            for (int v6 = 0; v6 < 2; v6++) {
                field_75[v2].d[v6 * 2] = field_75[v2].h[v6];
            }
        }

        field_133 = this.e(2, -1);
        this.ae();
        this.ag();
        field_78.b();
        for (int v3 = 0; v3 < 8; v3++) {
            C[v3] = 0;
        }
        B[1] = this.field_148.k[A[1]];
        B[2] = this.field_148.l[A[2]];
        B[0] = this.field_148.m[A[0]];
        z[0] = 0;
        z[1] = 0;
        z[3] = -1;
        z[4] = -1;
        z[5] = -1;
        z[6] = -1;
        z[7] = -1;
        field_92 = 0;
        field_95 = 0;
        field_94 = 6;
        M = -1;
        field_119 = false;
        field_120 = false;
        field_121 = false;
        N = -1;
        O = 0;
        field_124 = 3;
        Y = 0;
        U = -1;
        V = 0;
        W = -1;
        field_122.x = 0;
        field_122.y = 0;
        field_122.z = 0;
        field_55 = 3;
        this.method_26();

        if (p1) {
            this.c(8);
            this.a(2, 11);
        }
    }

    private void Y() {
        this.a(0, 0);
        this.F();
        this.z(4);
        field_55 = 3;
        field_56 = 3;
        field_92 = 0;
        field_95 = 0;
        field_94 = 6;
        System.gc();

        try {
            Thread.sleep(10L);
        } catch (Exception e2) {
        }
    }

    private void Z() {
        int v1 = field_51.method_8();
        field_51.method_9();

        if (N >= 0) {
            this.e(N == 1);
            if (field_78.a[4] == 1) {
                this.c(8);
            }
            if (N == 1) {
                field_55 = 9;
            }
            N = -1;
            return;
        }

        if (field_74.field_32[6] == 8) {
            field_59.setDirIntensity(16 * (field_74.field_32[7] & 0xff));
            field_59.setAmbIntensity(16 * (field_74.field_32[7] & 0xff));
        } else {
            field_59.setDirIntensity(4096);
            field_59.setAmbIntensity(1536);
        }

        if (field_127[0][43] > 0) {
            field_59.setDirIntensity(4096);
            field_59.setAmbIntensity(4096);
            if (field_55 == 0) {
                field_127[0][43]--;
            }
        }

        if (field_55 >= 3) {
            if (field_55 == 3) {
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;
                    field_55 = 5;
                    this.a(2, 3);
                    field_94 = 6;
                }
            } else if (field_55 == 5) {
                if (field_94 <= -20) {
                    field_94 = 0;
                    field_55 = 0;
                }
            } else if (field_55 == 6) {
                if (field_94 == 0 && field_95 == 0) {
                    field_95 = 1;
                    this.a(0, 0);
                }
            } else if (field_55 == 8) {
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;

                    switch (L) {
                        case 0:
                            field_95 = 0;
                            this.j();
                            field_55 = 10;
                            break;
                        case 1:
                            this.a(2);
                            this.j();
                            break;
                        default:
                            break;
                    }
                } else if ((v1 & 0x1000) != 0) {
                    L--;
                    L += 2;
                    L %= 2;
                } else if ((v1 & 0x8000) != 0) {
                    L++;
                    L %= 2;
                }
            } else if (field_55 == 7) {
                if (field_94 == -20 && field_95 == 0) {
                    if (field_101 == -1) {
                        field_95 = 1;
                    } else {
                        this.j();
                        this.a(4);
                    }
                }
            } else if (field_55 == 9) {
                field_55 = 3;
            } else if (field_55 == 10) {
                field_100 = 0;
                field_98 = 0;
                this.d(false);
                field_78.a[4] = 0;
                N = 1;
            } else if (field_55 == 11 || field_55 == 12) {
                if ((v1 & 0x1000) != 0) {
                    this.field_217--;
                } else if ((v1 & 0x8000) != 0) {
                    this.field_217++;
                }

                if (v1 == 1
                        || v1 == 2
                        || v1 == 4
                        || v1 == 8
                        || v1 == 16
                        || v1 == 32
                        || v1 == 64
                        || v1 == 128
                        || v1 == 256
                        || v1 == 512
                        || v1 == 1024
                        || v1 == 2048
                        || v1 == 65536) {
                    this.a(2, 3);
                    field_55 = 0;
                }
            }

            if (field_94 > 0) {
                field_94--;
            }
            if (field_55 == 0 && field_95 == 0) {
                this.ao();
            }
            return;
        }

        if (M >= 0) {
            if (this.method_22()) {
                this.o(0);
                return;
            }

            M = -1;
            this.F();
        }

        if (field_55 == 2) {
            this.aH();
            return;
        }

        if (field_92 <= 0 && this.method_35(v1)) {
            this.a(1, 0);
            return;
        }

        this.A();
        this.w();
        if (field_92 <= 0) {
            this.x();
        }
        if (s[0] == 2 && u[0] == 6) {
            field_127[0][12] = 120;
        }
        if (field_55 == 0) {
            this.y();
        }

        for (int v2 = 1; v2 < 4; v2++) {
            if (field_127[v2][0] >= 0
                    && field_128[0] == -1
                    && s[v2] == this.field_201[field_127[v2][0]][2]
                    && this.field_201[field_127[v2][0]][12] < u[v2]) {
                field_127[v2][12] = 120;
            }
        }

        this.ac();
        if (field_128[0] == -1) {
            this.ad();
        }
        this.z();
        this.ak();
        this.al();
        this.an();
        this.af();
        this.ah();
        this.ai();
        this.aa();
        this.ab();
        field_117[0] = this.method_27(0);

        if (field_55 == 0 && field_95 == 0) {
            this.ao();

            if (this.method_36()) {
                if (field_78.a[0] == 0) {
                    field_95 = 1;
                } else if (field_78.a[0] == 1) {
                    field_94 = 48;
                    field_55 = 7;
                } else {
                    field_94 = 48;
                    field_55 = 6;
                }

                this.a(0, 0);
            }
        }
    }

    private void m(Graphics p1) {
        p1.fillRect(0, 0, this.getWidth(), this.getHeight());
        if (N >= 0) {
            return;
        }

        if (field_55 == 2) {
            this.v(p1);
            return;
        }

        if (M >= 0) {
            this.G();
        } else if (this.method_26()) {
            return;
        }

        p1.setColor(0x000000);

        if (field_55 == 9) {
            this.b(p1, 1, 1, 0);
            return;
        }

        if (field_55 == 10) {
            this.b(p1, 0, 1, 0);
            return;
        }

        if (field_92 == 0 && field_95 == 0) {
            if (field_55 == 0) {
                if (M < 0) {
                    this.f(p1);
                    this.g(p1);
                    this.h(p1);
                    this.j(p1);
                    this.i(p1);
                    this.n(field_107);
                    field_107.flush();
                }
            } else if (field_55 == 3) {
                if (field_91 % 15 < 10) {
                    this.a(p1, this.field_223[44], 0, 342, 1, true, true);
                }
            } else if (field_55 == 11) {
                this.d(p1);
            } else if (field_55 == 12) {
                this.e(p1);
            }
        }

        field_107.release(p1);
        p1.setClip(0, 40, 260, 180);
        field_107.bind(p1);
        this.m(field_107);
        field_107.flush();

        if (M >= 0) {
            this.b(field_107, 0);
        } else {
            this.a(field_107);
            this.b(field_107);
            this.d(field_107);
            this.e(field_107);
            if (field_55 == 0) {
                this.f(field_107);
            }
            this.g(field_107);
            this.h(field_107);
            this.k(field_107);
            if (field_127[0][24] > 0) {
                this.l(field_107);
            }
        }

        this.c(field_107);
        this.i(field_107);
        this.j(field_107);
        field_107.flush();

        if (field_92 == 0 && field_95 == 0) {
            this.k(p1);
            this.n(field_107);
            field_107.flush();
        }

        p1.setClip(0, 0, this.field_163, this.field_164);

        if (field_55 >= 5) {
            if (field_55 == 5) {
                if (field_94 < this.field_176[51][3] >> 1 && field_94 > 0) {
                    this.b(
                        p1,
                        (field_101 == -1 ? this.field_223[101] : this.field_223[88])
                            + this.field_223[166]
                            + this.field_223[117],
                        0,
                        101,
                        -field_94
                    );
                }

                if (field_94 <= 0) {
                    this.b(
                        p1,
                        (field_101 == -1 ? this.field_223[101] : this.field_223[88])
                            + this.field_223[166]
                            + this.field_223[117],
                        0,
                        101,
                        0
                    );
                    field_94--;
                }
            } else if (field_55 == 6) {
                if (48 - field_94 < this.field_176[51][3] >> 1) {
                    int v2 = this.field_176[51][3];
                    int v3 = field_94;

                    this.b(p1, this.field_223[102], 0, 101, -((v2 >> 1) - (48 - v3)));
                } else {
                    this.b(p1, this.field_223[102], 0, 101, 0);
                }

                if (field_94 == 0) {
                    this.b(p1, this.field_223[102], 0, 101, 0);
                } else {
                    field_94--;
                }
            } else if (field_55 == 7) {
                if (48 - field_94 < this.field_176[51][3] >> 1) {
                    int v4 = this.field_176[51][3];
                    int v5 = field_94;

                    this.b(p1, this.field_223[119], 0, 101, -((v4 >> 1) - (48 - v5)));
                } else if (field_95 == 0) {
                    this.b(p1, this.field_223[119], 0, 101, 0);
                    field_94--;
                }
            }

            this.n(field_107);
            field_107.flush();
        } else if (field_55 == 3 || field_55 == 4) {
            this.a(field_107, 2);
            field_107.flush();

            if (field_96 < 50) {
                this.a(p1, this.field_223[101] + this.field_223[166] + (field_96 + 1), 9, 70, 0, true, true);
                this.a(p1, field_74.a[0], 9, 90, 0, true, true);
            } else {
                this.a(p1, this.field_223[26 + field_101], 9, 70, 0, true, true);
            }

            if (field_96 < 50) {
                this.a(p1, this.field_223[158], 7, 130, 0, true, true);
            }
            this.a(p1, this.method_13(), 150, 17, 4, true, 0);
        }

        if (field_92 > 0) {
            this.M();
            this.a(field_107, field_92, 20, 0, true, true, true);
            field_107.flush();
            this.method_26();
            if (field_95 >= 18) {
                return;
            }
        } else if (field_95 > 0) {
            this.M();
            if (field_78.a[0] == 0 || field_78.a[0] == 1) {
                this.a(field_107, field_95, 20, 1, false, true, true);
            } else {
                this.a(field_107, field_95, 20, 0, true, true, true);
            }
            field_107.flush();
            this.method_26();

            if (field_55 == 8) {
                String[] v6 = new String[] { this.field_223[146], this.field_223[147] };
                p1.setColor(0xFFFFFF);
                this.b(p1, this.field_223[106], 0, 101, 0);
                this.n(field_107);
                field_107.flush();
                this.a(p1, this.field_223[159], 9, 234, 1, true, true);

                for (int v7 = 0; v7 < v6.length; v7++) {
                    boolean v8 = L == v7;
                    this.a(p1, v6[v7], 0, 18 * (15 + v7), 1, v8, v8);
                }
            }

            if (field_95 >= 18) {
                return;
            }
        } else if (M < 0) {
            if (field_127[0][37] > 0 && field_55 != 4) {
                this.a(field_107, field_127[0][37] != 1 ? 1 : 0);
                field_107.flush();
            }

            if (field_55 == 0 && (field_128[0] == -1 || field_127[1][1] != 0)) {
                C[0]++;
                if (C[0] > 99999) {
                    C[0] = 99999;
                }
            }
        }
    }

    private void a(int p1, Displayable p2) {
        if (p1 == 2) {
            if (field_55 != 2 && field_55 != 4) {
                field_56 = field_55;
                field_55 = 2;
                this.i();
                this.j();
                this.aC();
            }
        } else if (p1 == 1) {
            if (field_55 == 2) {
                if (ao == 0) {
                    this.g(11, ap);
                } else if (ao == 2) {
                    this.a(1, 9);
                    ao = 0;
                    ap = aq;
                    this.c(0);
                } else {
                    this.a(1, 9);
                    ao = 0;
                    ap = aq;
                    this.c(0);
                }
            } else if (field_55 == 11 || field_55 == 12) {
                this.a(2, 3);
                field_55 = 0;
            }
        } else if (p1 == 4) {
            if (field_55 == 4) {
                field_55 = field_56;
                if (field_55 == 3) {
                    this.a(2, 0);
                } else {
                    this.a(2, 3);
                }
                this.c(8);
            }
        } else if (p1 == 3) {
            if (field_55 != 2 && field_55 != 4) {
                field_56 = field_55;
                field_55 = 4;
                this.i();
                this.a(4, 0);
            }
        } else if (p1 == 7 && ao == 2) {
            D[0] = 640;
            D[1] = 65600;
            D[2] = 3072;
            D[3] = 10;
            D[4] = 1;
            this.c(0);
        }
    }

    // $SF: renamed from: b
    private boolean method_26() {
        boolean v1 = false;
        boolean v2 = false;
        int v3 = this.method_17(field_115[0]);

        if ((v3 != -1 || X == -1) && X != v3) {
            X = v3;
            v2 = true;
            field_137.x = field_136[field_75[field_98].a[0]][X][0];
            field_137.y = field_136[field_75[field_98].a[0]][X][1] + (((field_76.a[field_115[0]] & 0xff) * 150) >> 1);
            field_137.z = field_136[field_75[field_98].a[0]][X][2];

            if (field_136[field_75[field_98].a[0]][X][6] != 3) {
                field_126.x = g[0];
                field_126.y = field_65[0];
                field_126.z = -field_66[0];
            } else {
                field_126.x = field_136[field_75[field_98].a[0]][X][3];
                field_126.y = field_136[field_75[field_98].a[0]][X][4];
                field_126.z = field_136[field_75[field_98].a[0]][X][5];
            }

            field_123 = true;
            field_79 = field_137.x;
            field_80 = field_137.y;
            field_81 = field_137.z;
            field_82 = field_126.x;
            field_83 = field_126.y + 100;
            field_84 = field_126.z;
            field_85.x = field_79;
            field_85.y = field_80;
            field_85.z = field_81;
            field_86.x = field_82 - field_79;
            field_86.y = field_83 - field_80;
            field_86.z = field_84 - field_81;
            field_87.x = 0;
            field_87.y = 4096;
            field_87.z = 0;

            try {
                field_62.setViewTrans(field_85, field_86, field_87);
            } catch (Exception e2) {
            }
        }

        if (field_136[field_75[field_98].a[0]][X][6] == 2 && field_55 == 0) {
            if (P > 0) {
                P--;
                field_137.x -= Q / (4 - P);
                field_137.z += R / (4 - P);
            } else {
                int v8 = field_137.x;
                int v9 = field_137.z;

                d.x = field_137.x - g[0];
                d.y = 0;
                d.z = -field_137.z - field_66[0];
                int v10 = this.a(d);
                if (v10 > 1800) {
                    field_137.x += (field_62.m02 * (v10 - 1800)) >> 12;
                    field_137.z += (field_62.m22 * (v10 - 1800)) >> 12;
                } else if (v10 < 850) {
                    P = 4;
                    Q = field_137.x - g[0];
                    R = -field_137.z - field_66[0];
                    if (Math.abs(field_137.x - Q * 3) >= 3200) {
                        Q *= -1;
                    }
                    if (Math.abs(field_137.z + R * 3) >= 3200) {
                        R *= -1;
                    }
                    field_137.x -= Q;
                    field_137.z += R;
                } else if (v10 < 1300) {
                    field_137.x += (field_62.m02 * (v10 - 1300)) >> 12;
                    field_137.z += (field_62.m22 * (v10 - 1300)) >> 12;
                }

                int v11 = this.c(field_137.x, -field_137.z);
                if (P <= 0) {
                    boolean v12 = false;
                    if (v11 == -1) {
                        v12 = true;
                    } else if (v3 == -1) {
                        v12 = true;
                    } else if (field_137.y <= (field_76.a[v11] & 0xff) * 150) {
                        v12 = true;
                    }

                    if (v12) {
                        field_137.x = v8;
                        field_137.z = v9;
                    }
                }
            }
        }

        field_79 = field_137.x;
        field_80 = field_137.y;
        field_81 = field_137.z;

        if (field_136[field_75[field_98].a[0]][X][6] != 3 && field_55 == 0) {
            int[] v6 = new int[3];
            for (int v7 = 0; v7 < 3; v7++) {
                if (v7 == 0) {
                    v6[v7] = field_126.x - g[0];
                }
                if (v7 == 1) {
                    v6[v7] = field_126.y - field_65[0];
                }
                if (v7 == 2) {
                    v6[v7] = field_126.z + field_66[0];
                }

                if (v6[v7] < -300) {
                    v6[v7] += 300;
                } else if (v6[v7] > 300) {
                    v6[v7] -= 300;
                } else if (-60 >= v6[v7] || v6[v7] >= 60) {
                    if (v6[v7] < 0) {
                        v6[v7] = -60;
                    } else if (v6[v7] > 0) {
                        v6[v7] = 60;
                    }
                }
            }

            field_126.x -= v6[0];
            field_126.y -= v6[1];
            field_126.z -= v6[2];
        }

        field_82 = field_126.x;
        field_83 = field_126.y + 100;
        field_84 = field_126.z;

        if (field_136[field_75[field_98].a[0]][X][6] == 1) {
            field_79 += field_126.x - field_136[field_75[field_98].a[0]][X][3];
            field_80 += field_126.y - field_136[field_75[field_98].a[0]][X][4];
            field_81 += field_126.z - field_136[field_75[field_98].a[0]][X][5];
        }

        field_85.x = field_79;
        field_85.y = field_80;
        field_85.z = field_81;
        field_86.x = field_82 - field_79;
        field_86.y = field_83 - field_80;
        field_86.z = field_84 - field_81;
        field_87.x = 0;
        field_87.y = 4096;
        field_87.z = 0;

        try {
            field_62.setViewTrans(field_85, field_86, field_87);
        } catch (Exception e3) {
        }

        if (field_136[field_75[field_98].a[0]][X][6] == 2) {
            if (v2) {
                int v20 = field_137.x;
                int v21 = field_137.z;

                d.x = 0;
                d.y = 0;
                d.z = 0;
                d.x = field_137.x - g[0];
                d.z = -field_137.z - field_66[0];
                int v22 = this.a(d);
                if (v22 > 1800) {
                    field_137.x += (field_62.m02 * (v22 - 1800)) >> 12;
                    field_137.z += (field_62.m22 * (v22 - 1800)) >> 12;
                } else if (v22 < 1300) {
                    field_137.x += (field_62.m02 * (v22 - 1300)) >> 12;
                    field_137.z += (field_62.m22 * (v22 - 1300)) >> 12;
                }
            }

            Vector3D v16 = field_85;
            int v17 = field_137.x;

            field_79 = v17;
            v16.x = v17;

            Vector3D v18 = field_85;
            int v19 = field_137.z;

            field_81 = v19;
            v18.z = v19;

            try {
                field_62.setViewTrans(field_85, field_86, field_87);
            } catch (Exception e4) {
            }
        }

        if (field_92 > 0) {
            field_62.m23 -= field_93 * field_92;

            if (field_92 <= 20) {
                field_57.setPerspective(50, 25000, 682 + field_92 * 25);
                field_92++;
            } else {
                field_98 = field_99;
                N = 0;
                field_92 = 0;
                field_57.setPerspective(50, 25000, 682);
                v1 = true;
            }
        } else if (field_95 > 0) {
            if (field_95 <= 20) {
                field_95++;
            } else if (field_78.a[0] == 0 || field_78.a[0] == 1) {
                if (field_101 == -1) {
                    if (field_55 < 8) {
                        L = 0;
                        field_55 = 8;
                    }
                } else {
                    this.a(4);
                    this.j();
                }
            } else if (field_101 == -1) {
                this.a(10);
                this.j();
            } else {
                this.a(4);
                this.j();
            }
        }

        return v1;
    }

    private void aa() {
        for (int v1 = 0; v1 < 4; v1++) {
            field_115[v1] = this.c(g[v1], field_66[v1]);
            field_116[v1] = field_65[v1] / 150;
        }
    }

    private int c(int p1, int p2) {
        if (Math.abs(p1) >= 3200 || Math.abs(p2) >= 3200) {
            return -1;
        }
        return (-p2 + 3200) / 400 * 16 + (p1 + 3200) / 400;
    }

    // $SF: renamed from: b
    private int method_27(int p1) {
        if (field_115[p1] < 0) {
            return 0;
        }
        int v2 = (this.field_185[field_127[p1][0]][1] & 0xff) * 10;
        if (v2 <= 0) {
            return field_76.a[field_115[p1]] & 0xff;
        }

        int v3 = (g[p1] + 3200) % 400 - 200;
        int v4 = (-field_66[p1] + 3200) % 400 - 200;
        int v5 = 0;

        if (Math.abs(v3) + v2 >= 200) {
            if (v3 >= 0) {
                if (field_115[p1] % 16 + 1 < 16) {
                    v5 |= 1;
                    if (field_76.a[field_115[p1] + 1] > field_76.a[field_115[p1]]) {
                        return field_76.a[field_115[p1] + 1] & 0xff;
                    }
                }
            } else if (field_115[p1] % 16 - 1 >= 0) {
                v5 |= 0x10;
                if (field_76.a[field_115[p1] - 1] > field_76.a[field_115[p1]]) {
                    return field_76.a[field_115[p1] - 1] & 0xff;
                }
            }
        }

        if (Math.abs(v4) + v2 >= 200) {
            if (v4 < 0) {
                if (field_115[p1] / 16 - 1 >= 0) {
                    v5 |= 0x100;
                    if (field_76.a[field_115[p1] - 16] > field_76.a[field_115[p1]]) {
                        return field_76.a[field_115[p1] - 16] & 0xff;
                    }
                }
            } else if (field_115[p1] / 16 + 1 < 16) {
                v5 |= 0x1000;
                if (field_76.a[field_115[p1] + 16] > field_76.a[field_115[p1]]) {
                    return field_76.a[field_115[p1] + 16] & 0xff;
                }
            }
        }

        switch (v5) {
            case 257:
                if (field_76.a[field_115[p1] - 16 + 1] <= field_76.a[field_115[p1]]) {
                    break;
                }
                return field_76.a[field_115[p1] - 16 + 1] & 0xff;
            case 4097:
                if (field_76.a[field_115[p1] + 16 + 1] <= field_76.a[field_115[p1]]) {
                    break;
                }
                return field_76.a[field_115[p1] + 16 + 1] & 0xff;
            case 272:
                if (field_76.a[field_115[p1] - 16 - 1] <= field_76.a[field_115[p1]]) {
                    break;
                }
                return field_76.a[field_115[p1] - 16 - 1] & 0xff;
            case 4112:
                if (field_76.a[field_115[p1] + 16 - 1] > field_76.a[field_115[p1]]) {
                    return field_76.a[field_115[p1] + 16 - 1] & 0xff;
                }
                break;
            default:
                break;
        }

        return field_76.a[field_115[p1]] & 0xff;
    }

    private void ab() {
        for (int v1 = 0; v1 < 4; v1++) {
            if ((field_128[0] != -1 && v1 > 1) || field_127[v1][0] < 0) {
                continue;
            }

            int v2 = v1 == 0 ? 80 : 10;
            boolean v3 = n[v1] < 2048;
            boolean v4 = n[v1] < 1024 || (2048 <= n[v1] && n[v1] < 3072);

            if (this.a(v1, 0, false)) {
                boolean v5 = g[v1] > j[v1];
                g[v1] = j[v1];
                field_66[v1] = field_68[v1];

                if (Math.abs(g[v1]) >= Math.abs(field_66[v1])) {
                    if (v4) {
                        field_66[v1] -= v2 * (v5 ? 1 : -1);
                    } else {
                        field_66[v1] += v2 * (v5 ? 1 : -1);
                    }
                } else if (v3) {
                    int[] v11 = g;
                    v11[v1] = v11[v1] - v2 * -1;
                } else {
                    int[] v9 = g;
                    v9[v1] = v9[v1] + v2 * -1;
                }

                field_115[v1] = this.c(g[v1], field_66[v1]);
                if (v1 >= 1) {
                    this.B(v1);
                }
            }

            if (this.a(v1, 0, false)) {
                g[v1] = j[v1];
                field_66[v1] = field_68[v1];
                field_115[v1] = this.c(g[v1], field_66[v1]);
            }

            if (field_127[v1][14] == 1) {
                continue;
            }

            if (this.a(v1, 1, false)) {
                int v6 = field_68[v1];
                int v7 = j[v1];
                boolean v8 = g[v1] > j[v1];

                g[v1] = j[v1];
                field_66[v1] = field_68[v1];
                if (v4) {
                    field_66[v1] -= v2 * (v8 ? 1 : -1);
                } else {
                    field_66[v1] += v2 * (v8 ? 1 : -1);
                }
                field_115[v1] = this.c(g[v1], field_66[v1]);

                if (this.a(v1, 0, false)) {
                    g[v1] = j[v1];
                    field_66[v1] = field_68[v1];
                    field_115[v1] = this.c(g[v1], field_66[v1]);
                } else if (this.a(v1, 1, false)) {
                    g[v1] = j[v1];
                    field_66[v1] = field_68[v1];

                    if (v3) {
                        int[] v19 = g;
                        v19[v1] = v19[v1] - v2 * -1;
                    } else {
                        int[] v17 = g;
                        v17[v1] = v17[v1] + v2 * -1;
                    }

                    field_115[v1] = this.c(g[v1], field_66[v1]);

                    if (this.a(v1, 0, false)) {
                        g[v1] = j[v1];
                        field_66[v1] = field_68[v1];
                        field_115[v1] = this.c(g[v1], field_66[v1]);
                    } else if (this.a(v1, 1, false)) {
                        g[v1] = j[v1];
                        field_66[v1] = field_68[v1];
                        field_115[v1] = this.c(g[v1], field_66[v1]);
                    }
                }
            }

            if (field_127[v1][8] <= 0 && (field_76.a[field_115[v1]] & 0xff) == field_116[v1] + 1) {
                field_65[v1] = (field_76.a[field_115[v1]] & 0xff) * 150;
            }
        }
    }

    private boolean a(int p1, int p2, boolean p3) {
        byte v4 = this.field_185[field_127[p1][0]][1];
        if (p2 == 0) {
            if (field_115[p1] < 0) {
                return true;
            }
        } else if (p2 == 1) {
            int v6 = p1 == 0 ? this.method_27(p1) : field_76.a[field_115[p1]] & 0xff;
            if (v6 >= 0 && v6 > field_116[p1] + 1) {
                return true;
            }
        }

        return false;
    }

    private void ac() {
        if (field_127[0][1] == 0) {
            return;
        }
        Vector3D v1 = new Vector3D();
        for (int v2 = 1; v2 <= 3; v2++) {
            if (field_127[v2][1] == 0 || field_127[v2][14] == 1) {
                continue;
            }
            v1.x = g[0] - g[v2];
            v1.y = field_65[0] - field_65[v2];
            v1.z = field_66[0] - field_66[v2];
            int v3 = this.a(v1);
            if (v3 == 0) {
                v3 = 1;
            }
            int v5 = field_127[0][4] + field_127[v2][4];
            if (v3 >= v5) {
                continue;
            }

            if (field_128[0] == -1) {
                int v6 = (g[0] + g[v2]) >> 1;
                int v7 = (field_66[0] + field_66[v2]) >> 1;

                g[0] = v6 + v1.x * (v5 >> 1) / v3;
                field_66[0] = v7 + v1.z * (v5 >> 1) / v3;
                g[v2] = v6 - v1.x * (v5 >> 1) / v3;
                field_66[v2] = v7 - v1.z * (v5 >> 1) / v3;
                if (field_127[v2][42] > 0) {
                    field_127[v2][42] = 0;
                }
            } else {
                g[0] = j[0];
                field_66[0] = field_68[0];
                field_66[0] -= 100;
                field_115[0] = this.c(g[0], field_66[0]);
            }
        }
    }

    private void B(int p1) {
        if (field_127[p1][1] == 0) {
            return;
        }
        Vector3D v2 = new Vector3D();
        v2.x = g[p1] - g[0];
        v2.y = field_65[p1] - field_65[0];
        v2.z = field_66[p1] - field_66[0];
        int v3 = this.a(v2);
        if (v3 == 0) {
            v3 = 1;
        }

        if (v3 < field_127[0][4] + field_127[p1][4]) {
            g[p1] = j[p1];
            field_66[p1] = field_68[p1];
            field_115[p1] = this.c(g[p1], field_66[p1]);
            if (field_127[p1][42] > 0) {
                field_127[p1][42] = 0;
            }
        }
    }

    private void ad() {
        Vector3D v1 = new Vector3D();
        for (int v2 = 1; v2 <= 3; v2++) {
            if (field_127[v2][1] == 0) {
                continue;
            }

            for (int v3 = v2 + 1; v3 <= 3; v3++) {
                if (field_127[v3][1] == 0) {
                    continue;
                }
                v1.x = g[v3] - g[v2];
                v1.y = field_65[v3] - field_65[v2];
                v1.z = field_66[v3] - field_66[v2];
                int v4 = this.a(v1);
                if (v4 == 0) {
                    v4 = 1;
                }
                int v6 = field_127[v2][4] + field_127[v3][4];
                if (v4 >= v6) {
                    continue;
                }
                g[v2] = j[v2] - v1.x * (v6 >> 2) / v4;
                field_66[v2] = field_68[v2] - v1.z * (v6 >> 2) / v4;
                if (field_127[v2][42] > 0) {
                    field_127[v2][42] = 0;
                }
            }
        }
    }

    private void ae() {
        for (int v1 = 0; v1 < 18; v1++) {
            field_131[v1].x = 0;
            field_131[v1].y = 0;
            field_131[v1].z = 0;
            field_132[v1][0] = 0;
            field_132[v1][1] = 0;
            field_132[v1][2] = 0;
            field_132[v1][3] = -1;
        }

        for (int v2 = 0; v2 < 18; v2++) {
            if (field_75[field_98].c[v2 * 2] == 0) {
                continue;
            }

            int v3 = 1;
            int v4 = field_75[field_98].c[v2 * 2 + 1] & 0xff;

            switch (field_75[field_98].c[v2 * 2]) {
                case 1:
                    v4 = (field_53.nextInt() >>> 1) % 256;
                    field_132[v2 + 3][0] = 3;
                    field_132[v2 + 3][2] = 1;
                    break;
                case 2:
                    field_132[v2 + 3][0] = 3;
                    field_132[v2 + 3][2] = 5;
                    break;
                case 3:
                    v3 = 3;
                    field_132[v2 + 3][0] = 2;
                    field_132[v2 + 3][2] = 10;
                    break;
                default:
                    break;
            }

            field_132[v2 + 3][1] = 0;
            field_131[v2 + 3].x = v4 % 16 * 400 - 3200 + 200;
            field_131[v2 + 3].y = (field_76.a[v4] & 0xff) * 150 + 300 * v3;
            field_131[v2 + 3].z = v4 / 16 * 400 - 3200 + 200;
        }
    }

    private void af() {
        Vector3D v1 = new Vector3D();
        if (field_127[0][1] == 0) {
            return;
        }

        for (int v2 = 0; v2 < 21; v2++) {
            label1: {
                if (field_132[v2][0] < 2) {
                    break label1;
                }

                if (field_132[v2][3] > 0) {
                    field_132[v2][3]--;

                    if (field_132[v2][3] <= 0) {
                        field_132[v2][0] = 1;
                        break label1;
                    }
                }

                if (field_132[v2][0] == 4) {
                    v1.x = field_131[v2].x - g[0];
                    v1.y = field_131[v2].y - field_65[0] - 300;
                    v1.z = field_131[v2].z + field_66[0];
                }

                if (field_132[v2][0] == 2) {
                    if (this.c(field_131[v2].x, -field_131[v2].z) != field_115[0] || s[0] != 0) {
                        break label1;
                    }
                    field_132[v2][0] = 3;
                    break label1;
                }

                if (field_132[v2][0] == 3) {
                    v1.x = field_131[v2].x - g[0];
                    v1.y = field_131[v2].y - field_65[0] - 300;
                    v1.z = field_131[v2].z + field_66[0];
                    if (this.a(v1) >= 750) {
                        break label1;
                    }
                    field_132[v2][0] = 4;
                    break label1;
                }

                if (field_132[v2][0] != 4) {
                    break label1;
                }

                int v3 = (v1.x <= 0 ? v1.x * -1 : v1.x) + (v1.y <= 0 ? v1.y * -1 : v1.y) + (v1.z <= 0 ? v1.z * -1 : v1.z);
                int v4 = ((750 - v3) >> 1) + 120;

                if (v4 < 120) {
                    v4 = 120;
                }

                if (v3 > v4) {
                    field_131[v2].x -= v4 * v1.x / v3;
                    field_131[v2].y -= v4 * v1.y / v3;
                    field_131[v2].z -= v4 * v1.z / v3;
                    break label1;
                }

                if (field_132[v2][1] == 0) {
                    C[1] += field_132[v2][2];
                    C[5] += field_132[v2][2];
                    if (C[1] > 99999) {
                        C[1] = 99999;
                    }
                    if (C[5] > 99999) {
                        C[5] = 99999;
                    }
                } else if (field_132[v2][1] == 1 && field_127[0][2] > 0 && field_127[0][2] < 2000) {
                    C[2]++;
                    field_127[0][2] += field_132[v2][2];
                    if (field_127[0][2] > 2000) {
                        field_127[0][2] = 2000;
                    }
                }

                field_132[v2][0] = 1;
                if (v2 < 3) {
                    break label1;
                }
                field_75[field_98].c[(v2 - 3) * 2] = 0;
            }
        }
    }

    private void ag() {
        for (int v1 = 0; v1 < 2; v1++) {
            field_134[v1].x = 0;
            field_134[v1].y = 0;
            field_134[v1].z = 0;
            field_135[v1][0] = 0;
            field_135[v1][1] = 1;
        }

        for (int v2 = 0; v2 < 2; v2++) {
            if (field_75[field_98].d[v2 * 2] == 0
                    || (field_75[field_98].d[v2 * 2] >= 2 && this.field_148.n[field_75[field_98].d[v2 * 2]] > 0)) {
                continue;
            }
            int v3 = field_75[field_98].d[v2 * 2 + 1] & 0xff;
            field_135[v2][0] = 1;
            field_135[v2][1] = field_75[field_98].d[v2 * 2];
            field_134[v2].x = v3 % 16 * 400 - 3200 + 200;
            field_134[v2].y = (field_76.a[v3] & 0xff) * 150 + 300;
            field_134[v2].z = v3 / 16 * 400 - 3200 + 200;
        }
    }

    private void ah() {
        if (field_127[0][1] == 0) {
            return;
        }
        Vector3D v1 = new Vector3D();
        for (int v2 = 0; v2 < 2; v2++) {
            if (field_135[v2][0] == 0) {
                continue;
            }
            v1.x = field_134[v2].x - g[0];
            v1.y = field_134[v2].y - field_65[0] - 300;
            v1.z = field_134[v2].z + field_66[0];
            if (this.a(v1) >= 200) {
                continue;
            }
            field_135[v2][0] = 0;
            field_75[field_98].d[v2 * 2] = 0;
            W = field_135[v2][1];
            field_55 = 12;
            this.a(1, 0);
        }
    }

    private void ai() {
        if (field_91 % 10 == 0 && z[1] > 0 && z[2] >= 8) {
            z[1]--;
        }

        do {
            if (z[1] > this.field_178[z[0]][1]) {
                if (z[0] < 7) {
                    z[0]++;
                    z[2] = 0;
                } else {
                    z[1] = this.field_178[z[0]][1];
                }
            } else {
                if (z[0] == 0) {
                    break;
                }
                if (z[2] >= 0) {
                    z[2]++;
                }
                if (z[1] > this.field_178[z[0] - 1][1]) {
                    break;
                }
                z[0]--;
                z[2] = -1;

                if (z[1] <= 0 || z[0] <= 0) {
                    z[0] = 0;
                    z[1] = 0;
                    z[3] = -1;
                    z[4] = -1;
                    z[5] = -1;
                    z[6] = -1;
                    z[7] = -1;
                    break;
                }
            }
        } while (z[0] != 0);
    }

    // $SF: renamed from: b
    private void method_28(int p1, int p2) {
        field_129[0] = p1;

        switch (p1) {
            case 0:
                g[7] = g[p2];
                field_65[7] = field_65[p2];
                field_66[7] = field_66[p2];
                m[7] = 4096;
                n[7] = 4096;
                o[7] = 4096;
                this.c(4);
                break;
            case 1:
                if (field_128[0] == -1) {
                    g[7] = g[p2];
                    field_65[7] = field_65[p2] + 450;
                    field_66[7] = field_66[p2];
                } else {
                    int v3 = this.method_31();
                    g[7] = this.field_203[s[1]][v3][1 + 3 * p2];
                    field_65[7] = this.field_203[s[1]][v3][2 + 3 * p2];
                    field_66[7] = this.field_203[s[1]][v3][3 + 3 * p2];
                }

                m[7] = (m[0] + 3072) % 4096;
                n[7] = n[0];
                o[7] = o[0];
                break;
            default:
                break;
        }

        field_129[1] = 1;
        s[5] = p1;
        u[5] = 0;
    }

    private void C(int p1) {
        U = p1;
        V = 20;
        this.j(p1);

        int[] v2 = g;
        int[] v3 = j;
        int v4 = g[p1];

        v3[6] = v4;
        v2[6] = v4;

        int[] v5 = field_65;
        int[] v6 = field_67;
        int v7 = field_65[p1] + 200;

        v6[6] = v7;
        v5[6] = v7;

        int[] v8 = field_66;
        int[] v9 = field_68;
        int v10 = field_66[p1];

        v9[6] = v10;
        v8[6] = v10;
        m[6] = -512;
        n[6] = n[p1];
        o[6] = o[p1];
        this.method_15(6, 0, 0, 400);
        Vector3D v11 = new Vector3D();
        v11.x = g[p1] - g[0];
        v11.y = field_65[p1] - field_65[0];
        v11.z = field_66[p1] - field_66[0];
        S = this.a(v11);
        T = 0;
        field_125 = false;
    }

    private void aj() {
        if (U >= 0) {
            T += 150;
            this.method_15(6, 0, 0, 150);

            if (T <= S >> 1) {
                m[6] = -512 + 512 * T / (S >> 1);
            } else if (T < S) {
                m[6] = 1536 * T / S - 768;
            } else {
                m[6] = 768;
            }

            if (U >= 0) {
                int v1 = this.c(g[6], field_66[6]);
                if (v1 < 0 || field_65[6] <= (field_76.a[v1] & 0xff) * 150) {
                    U = -1;
                }
            }
        } else if (V > 0) {
            V--;
        }
    }

    private int d(int p1, int p2) {
        int v3 = 0;
        int v4 = this.field_179[A[2]][p2][9];

        field_130[0] = this.field_181[v4][0];
        field_130[1] = this.field_181[v4][1];
        field_130[2] = this.field_181[v4][2];
        field_130[3] = this.field_181[v4][3];
        field_130[5] = this.field_181[v4][5];
        field_130[4] = this.field_181[v4][4];
        g[5] = g[0];
        field_65[5] = field_65[0] + 450;
        field_66[5] = field_66[0];
        m[5] = m[0];
        n[5] = n[0];
        o[5] = o[0];

        if (field_130[3] == 1) {
            field_65[5] = field_65[0];
            m[5] = 1024;
        } else if (field_130[3] == 2) {
            for (int v6 = 0; v6 < this.field_182.length; v6++) {
                if (u[0] != this.field_182[v6]) {
                    continue;
                }

                if (v6 < 4) {
                    n[5] = v6 * 1024;
                    break;
                }

                n[5] = (v6 - 4) * 2048;
                m[5] = -512;
                break;
            }
        }

        if (p1 != -1) {
            Vector3D v7 = new Vector3D();
            int v10;

            if (field_128[0] == -1) {
                v7.x = g[5] - g[p1 + 1];
                v7.y = 0;
                v7.z = field_66[5] - field_66[p1 + 1];
                v10 = l.b(this.a(v7), field_65[5] - field_65[p1 + 1] - 450);
            } else {
                int v8 = this.method_31();
                v7.x = g[5] - this.field_203[s[1]][v8][1 + 3 * p1];
                v7.y = 0;
                v7.z = field_66[5] - this.field_203[s[1]][v8][3 + 3 * p1];
                v10 = l.b(this.a(v7), field_65[5] - this.field_203[s[1]][v8][2 + 3 * p1]);
            }

            this.method_16(m[5], 1024 - v10);
            m[5] = 1024 - v10;
            m[5] %= 4096;

            if (m[5] > 200) {
                field_65[5] -= 450;
                v3 = 2;
            } else if (m[5] < -200) {
                v3 = 1;
            }
        }

        field_59.setAmbIntensity(3072);
        field_127[0][8] = 0;
        if (p2 != 5) {
            this.c(3);
        }
        return v3;
    }

    // $SF: renamed from: e
    private int method_29() {
        int v1 = 0;
        byte[] v2 = new byte[3];

        for (int v3 = 0; v3 < 3; v3++) {
            v2[v3] = 0;
        }

        if (field_130[0] == 1) {
            this.c(g[5], field_66[5]);

            do {
                v1 += 200;

                if (v1 >= field_130[2]) {
                    this.method_15(5, 0, 0, field_130[2] - v1);
                    v1 = field_130[2];
                } else {
                    this.method_15(5, 0, 0, 200);
                }

                int v8 = field_65[5] / 150;
                if (v8 <= 0) {
                    field_130[0] = 0;
                    return -1;
                }

                int v9 = this.c(g[5], field_66[5]);
                if (v9 < 0 || (field_76.a[v9] & 0xff) > v8) {
                    field_130[0] = 0;
                    return -1;
                }

                for (int v10 = 0; v10 < 3; v10++) {
                    if (field_127[v10 + 1][1] == 0 || field_127[v10 + 1][6] > 0) {
                        continue;
                    }
                    Vector3D v11 = new Vector3D();
                    if (field_128[0] == -1) {
                        v11.x = g[5] - g[1 + v10];
                        v11.y = 0;
                        v11.z = field_66[5] - field_66[1 + v10];
                        if (this.a(v11) >= field_127[v10 + 1][4] + 400) {
                            continue;
                        }
                        int v15 = Math.abs(field_65[5] - field_65[1 + v10]);
                        if (field_130[3] == 1) {
                            v15 = field_65[5] - field_65[1 + v10];
                        }
                        if (v15 < 0 || v15 > 450) {
                            continue;
                        }

                        int v18 = l.b(field_66[5] - field_66[v10 + 1], g[5] - g[v10 + 1]);
                        int v19 = this.method_16(n[5], -1024 + v18);

                        if (field_130[3] == 1) {
                            v19 = 0;
                        }
                        if (Math.abs(v19) > 768) {
                            continue;
                        }
                        field_130[0] = 0;
                        if (field_130[5] > 0 && (field_129[1] == 0 || field_129[0] == 0)) {
                            this.method_28(1, v10 + 1);
                        }

                        if (field_130[4] != 1) {
                            this.h(v10);
                            return v10;
                        }

                        if (v2[v10] != 0) {
                            continue;
                        }
                        int v21 = s[0];
                        s[0] = 24;
                        this.h(v10);
                        s[0] = v21;
                        v2[v10] = 1;
                        continue;
                    }

                    int v12 = this.method_31();
                    int v13 = s[1];

                    if (v12 < 0) {
                        continue;
                    }

                    for (int v14 = 0; v14 < 3; v14++) {
                        v11.x = g[5] - this.field_203[v13][v12][1 + 3 * v14];
                        v11.y = 0;
                        v11.z = field_66[5] - this.field_203[v13][v12][3 + 3 * v14];
                        if (this.a(v11) >= this.field_202[v14] + 400
                                || Math.abs(field_65[5] - this.field_203[v13][v12][2 + 3 * v14]) > 450) {
                            continue;
                        }
                        field_130[0] = 0;
                        this.h(v10);
                        field_128[5] = v14;
                        field_128[6] = 3;
                        field_128[7] = this.field_203[v13][v12][1 + 3 * v14];
                        field_128[8] = this.field_203[v13][v12][2 + 3 * v14];
                        field_128[9] = this.field_203[v13][v12][3 + 3 * v14];
                        if (field_128[5] == 0) {
                            field_128[8] -= 500;
                        }
                        if (field_130[5] > 0 && (field_129[1] == 0 || field_129[0] == 0)) {
                            this.method_28(1, v14);
                        }
                        return v10;
                    }
                }

                if (v1 >= field_130[2]) {
                    field_130[0] = 0;
                    break;
                }
            } while (v1 < field_130[1]);
        }

        return -2;
    }

    // $SF: renamed from: f
    private int method_30() {
        boolean v1 = false;
        boolean v2 = false;
        int v3 = this.method_18();

        if (v3 >= 0
                && v3 < 10
                && (v3 != 5 || this.field_184[0][A[1]][2] != 1)
                && u[0] >= this.field_179[A[1]][v3][2]
                && u[0] <= this.field_179[A[1]][v3][3]) {
            v1 = true;
            if (this.field_179[A[1]][v3][14] >= 0) {
                v2 = true;
            }
        }

        if (!v1) {
            return -1;
        }

        int v6 = 0;
        Vector3D v9;
        int v10;
        Vector3D v14;

        label0: {
            while (true) {
                if (v6 >= (field_128[0] == -1 ? 3 : 1)) {
                    return -1;
                }

                if (field_127[v6 + 1][1] != 0
                        && field_127[v6 + 1][6] <= 0
                        && (field_128[0] == -1 ? field_127[v6 + 1][37] <= 0 : field_128[6] <= 0)) {
                    v9 = new Vector3D(g[0], field_65[0], field_66[0]);

                    if (!v2) {
                        field_64 = this.method_14(0);
                        v9.x += (field_64.m02 * field_127[0][4]) >> 12;
                        v9.z -= (field_64.m22 * field_127[0][4]) >> 12;
                        v10 = field_127[0][4];
                    } else {
                        v10 = 750;
                    }

                    int v12 = this.c(v9.x, v9.z);
                    int v13 = (field_65[0] + 450) / 150;

                    if (v12 >= 0 && (field_76.a[v12] & 0xff) <= v13) {
                        v14 = new Vector3D();
                        if (field_128[0] != -1) {
                            break label0;
                        }
                        v14.x = v9.x - g[1 + v6];
                        v14.y = 0;
                        v14.z = v9.z - field_66[1 + v6];
                        if (this.a(v14) < v10 + field_127[v6 + 1][4] && Math.abs(v9.y - field_65[1 + v6]) <= 450) {
                            break;
                        }
                    }
                }

                v6++;
            }

            this.g(v6);
            return v6;
        }

        int v15 = this.method_31();
        if (v15 < 0) {
            return -1;
        }
        int v16 = 0;
        while (true) {
            if (v16 >= 3) {
                return -1;
            }
            v14.x = v9.x - this.field_203[s[1]][v15][1 + 3 * v16];
            v14.y = 0;
            v14.z = v9.z - this.field_203[s[1]][v15][3 + 3 * v16];
            if (this.a(v14) < v10 + this.field_202[v16] && Math.abs(v9.y - field_65[1 + v6]) <= 450) {
                break;
            }
            v16++;
        }

        field_128[5] = v16;
        field_128[6] = 3;
        field_128[7] = this.field_203[s[1]][v15][1 + 3 * v16];
        field_128[8] = this.field_203[s[1]][v15][2 + 3 * v16];
        field_128[9] = this.field_203[s[1]][v15][3 + 3 * v16];
        if (field_128[5] == 0) {
            field_128[8] -= 500;
        }
        this.g(v6);
        return v6;
    }

    // $SF: renamed from: g
    private int method_31() {
        int v1 = 0;
        try {
            for (; v1 < this.field_203[s[1]].length; v1++) {
                if (u[1] <= this.field_203[s[1]][v1][0]) {
                    return v1;
                }
            }
        } catch (Exception e2) {
        }

        return -1;
    }

    // $SF: renamed from: h
    private int method_32() {
        int v1 = -1;
        if (field_127[0][1] == 0) {
            return -1;
        }
        if (s[0] == 4) {
            return -1;
        }

        for (int v3 = 1; v3 <= 3; v3++) {
            if (field_127[v3][1] == 0) {
                continue;
            }

            switch (field_127[v3][0]) {
                case 1:
                case 2:
                    if (s[v3] != this.field_201[field_127[v3][0]][7]
                            || u[v3] != this.field_201[field_127[v3][0]][10]) {
                        break;
                    }
                    v1 = this.method_33(v3);
                    break;
                case 4:
                    if (s[v3] == this.field_201[field_127[v3][0]][7]) {
                        if (u[v3] == this.field_201[field_127[v3][0]][10]) {
                            v1 = this.method_33(v3);
                        }
                    } else if (s[v3] == this.field_201[field_127[v3][0]][9] && u[v3] == 8) {
                        v1 = this.method_33(v3);

                        if (v1 != -1) {
                            u[v3] = 9;
                            field_127[v3][17] = 0;
                            field_127[0][5] = 12;
                        }
                    }
                    break;
                case 3:
                    if (s[v3] != this.field_201[field_127[v3][0]][7]
                            || u[v3] != this.field_201[field_127[v3][0]][10]) {
                        break;
                    }
                    if (U < 0) {
                        this.C(v3);
                    } else {
                        u[v3] = 24;
                    }
                    break;
                case 5:
                    if ((s[v3] != 3 || field_115[0] % 16 > 7) && (s[v3] != 4 || field_115[0] % 16 < 8)) {
                        break;
                    }

                    if (field_65[0] - field_65[v3] <= 800) {
                        if (u[v3] == 11) {
                            v1 = this.method_33(v3);
                        }
                        if (v1 != -1) {
                            field_127[0][5] = 12;
                        }
                    }
                    break;
                default:
                    break;
            }

            if (v1 != -1) {
                return v1;
            }
        }

        return v1;
    }

    // $SF: renamed from: c
    private int method_33(int p1) {
        Vector3D v2 = new Vector3D(g[p1], field_65[p1], field_66[p1]);
        field_64 = this.method_14(p1);
        v2.x += (field_64.m02 * field_127[p1][4]) >> 12;
        v2.z -= (field_64.m22 * field_127[p1][4]) >> 12;
        int v3 = this.c(v2.x, v2.z);
        v2.x -= g[0];
        v2.y -= field_65[0];
        v2.z -= field_66[0];

        if (this.a(v2) < field_127[0][4] + field_127[p1][4]) {
            int v4 = (field_65[0] + 450) / 150;
            if (v3 >= 0 && (field_76.a[v3] & 0xff) <= v4) {
                return p1;
            }
            if (s[p1] == this.field_201[field_127[p1][0]][9]) {
                u[p1] = 9;
            }
        }

        return -1;
    }

    // $SF: renamed from: i
    private int method_34() {
        if (field_125) {
            return -2;
        }
        Vector3D v1 = new Vector3D();
        v1.x = g[6] - g[0];
        v1.y = field_65[6] - field_65[0] - 400;
        v1.z = field_66[6] - field_66[0];

        if (this.a(v1) < field_127[0][4]) {
            field_125 = true;
            return U;
        }

        return -2;
    }

    private void ak() {
        if (field_127[0][1] == 1 && field_127[0][2] <= 0) {
            field_127[0][1] = 0;
            s[0] = 5;
            u[0] = 0;
            field_120 = false;
            field_119 = false;
            field_127[0][12] = 120;
            field_127[0][5] = 0;
            field_127[0][24] = -1;
        }
    }

    private void al() {
        int v1 = 1;
        try {
            for (; v1 < 4; v1++) {
                if (field_127[v1][1] != 1 || field_127[v1][2] > 0) {
                    continue;
                }

                if (field_128[0] == -1) {
                    field_127[v1][1] = 0;
                    field_127[v1][7] = 0;
                    field_127[v1][8] = 0;
                    field_127[v1][10] = 0;
                    field_127[v1][11] = 0;
                    field_127[v1][5] = 3;
                    field_127[v1][12] = 120;
                    field_127[v1][24] = 0;
                    field_127[v1][17] = 0;
                    field_127[v1][42] = 0;
                    s[v1] = this.field_201[field_127[v1][0]][5];
                    u[v1] = 0;
                } else if (v1 <= 1) {
                    field_127[v1][1] = 0;
                    s[v1] = 8;
                    u[v1] = 0;
                    field_128[1] = -1;
                }

                C[4]++;
                if (C[4] > 99999) {
                    C[4] = 99999;
                }
                C[6]++;
                if (C[6] > 99999) {
                    C[6] = 99999;
                }
                C[7] = C[0];
            }
        } catch (Exception e2) {
        }
    }

    private void am() {
        for (int v1 = 1; v1 < 4; v1++) {
            if (this.field_204[v1] == 0 && field_127[v1][6] == 1) {
                this.field_204[v1] = 30;
            }
            if (this.field_204[v1] <= 0) {
                continue;
            }
            this.field_204[v1]--;

            if (this.field_204[v1] == 1 && field_127[v1][6] == 1) {
                field_127[v1][6] = 0;
                this.field_204[v1] = 0;
            }
        }
    }

    private void an() {
        for (int v1 = 1; v1 < 4; v1++) {
            if (field_127[v1][1] != 0 || field_127[v1][6] <= 1) {
                continue;
            }
            field_127[v1][6]--;
            if (field_127[v1][6] != 1 || field_127[v1][15] <= 0) {
                continue;
            }
            s[v1] = this.field_201[field_127[v1][0]][8];
            u[v1] = 0;
            field_127[v1][2] = field_127[v1][3];
            field_127[v1][13] = 0;
            field_127[v1][14] = 0;
            field_127[v1][1] = 1;
            field_127[v1][15]--;
            this.A(v1);
        }
    }

    private void ao() {
        boolean v1 = false;
        int v2 = 0;

        while (true) {
            if (v2 >= 3) {
                return;
            }

            if (field_75[field_98].b[v2 * 5] != -1) {
                switch (field_75[field_98].b[v2 * 5 + 3] & 0xff) {
                    case 2:
                        if (field_127[1][28] != 1 || field_127[2][28] != 1 || field_127[3][28] != 1) {
                            break;
                        }
                        v1 = true;
                        break;
                    case 3:
                        if (C[5] < (field_75[field_98].b[v2 * 5 + 4] & 0xff)) {
                            break;
                        }
                        v1 = true;
                        break;
                    case 4:
                        if (field_75[field_98].d[0] != 0) {
                            break;
                        }
                        v1 = true;
                        break;
                    case 1:
                        if (C[6] < (field_75[field_98].b[v2 * 5 + 4] & 0xff)) {
                            break;
                        }
                        v1 = true;
                        break;
                    case 5:
                        byte v5 = field_75[field_98].b[v2 * 5 + 4];
                        int v6 = (((field_75[field_98].b[v2 * 5 + 4] & 0xff) / 16 - 8) * 400 + 200) * -1;
                        int v7 = (field_76.a[field_75[field_98].b[v2 * 5 + 4] & 0xff] & 0xff) * 150;

                        if (Math.abs(g[0] - (((v5 & 0xff) % 16 - 8) * 400 + 200)) <= 300
                                && Math.abs(field_66[0] - v6) <= 300
                                && field_65[0] == v7) {
                            v1 = true;
                        }
                        break;
                    default:
                        break;
                }
            }

            if (v1) {
                break;
            }
            v2++;
        }

        M = v2;
        this.n(0);
        this.c(5);

        for (int v4 = v2 + 1; v4 < 3; v4++) {
            if (field_75[field_98].b[v2 * 5] == field_75[field_98].b[v4 * 5]
                    && field_75[field_98].b[v2 * 5 + 1] == field_75[field_98].b[v4 * 5 + 1]
                    && field_75[field_98].b[v2 * 5 + 3] == field_75[field_98].b[v4 * 5 + 3]) {
                field_75[field_98].b[v4 * 5 + 3] = -1;
            }
        }

        field_75[field_98].b[v2 * 5 + 3] = -1;
    }

    // $SF: renamed from: a
    private boolean method_35(int p1) {
        if (((p1 & D[1]) != 0 || (p1 & D[0]) != 0) && (s[0] == 0 || s[0] == 1)) {
            for (int v2 = 0; v2 < 3; v2++) {
                if ((field_75[field_98].b[v2 * 5 + 1] & 0xff) != field_115[0]) {
                    continue;
                }
                boolean v3 = false;
                switch (field_75[field_98].b[v2 * 5 + 2]) {
                    case 0:
                        if (1024 > n[0] || n[0] > 3072) {
                            break;
                        }
                        v3 = true;
                        break;
                    case 1:
                        if (2048 > n[0] || n[0] > 4096) {
                            break;
                        }
                        v3 = true;
                        break;
                    case 2:
                        if (3072 > n[0] && n[0] > 1024) {
                            break;
                        }
                        v3 = true;
                        break;
                    case 3:
                        if (0 <= n[0] && n[0] <= 2048) {
                            v3 = true;
                        }
                        break;
                    default:
                        break;
                }

                if (!v3) {
                    continue;
                }

                if (field_75[field_98].b[v2 * 5] == -1) {
                    field_55 = 11;
                    return true;
                }

                if (field_75[field_98].b[v2 * 5 + 3] <= 0) {
                    field_92 = 1;
                    Vector3D v9 = new Vector3D();
                    v9.x = field_137.x - g[0];
                    v9.y = field_137.y - field_65[0];
                    v9.z = field_137.z + field_66[0];
                    field_93 = this.a(v9) / 20;
                    field_99 = field_75[field_98].b[v2 * 5];
                    return true;
                }

                field_55 = 11;
                return true;
            }

            return false;
        }

        return false;
    }

    // $SF: renamed from: c
    private boolean method_36() {
        boolean v1 = false;
        int[] v2 = new int[] { 500, 500, 500, 400, 300, 200, 100 };
        int[] v3 = new int[] { 3000, 2000, 1500, 1200, 900, 600, 0 };
        int[] v4 = new int[] { 11, 9, 7, 5, 3, 2, 1 };

        if (this.field_212) {
            this.field_212 = false;
            field_78.a[0] = 2;
            field_78.field_11 = field_74.field_32[4];
            field_78.b = (field_74.field_32[5] & 0xff) * 100 + C[1];
            field_78.c = v4[field_78.a[5]];
            field_78.a[0] = 2;
            field_78.a[1] = this.field_186[0].length;
            field_78.a[3] = this.field_186[2].length;
            field_78.a[2] = this.field_186[1].length;
            int v5 = v2[v2.length - 1];
            for (int v6 = 0; v6 < this.field_186[0].length; v6++) {
                if (C[0] <= field_74.field_32[12] * 100 + this.field_186[0][v6]) {
                    field_78.a[1] = v6;
                    v5 = v2[v6];
                    break;
                }
            }

            int v8 = v5;
            int v9 = v2[v2.length - 1];

            for (int v10 = 0; v10 < this.field_186[2].length; v10++) {
                if (C[1] >= this.field_186[2][v10] * field_74.field_32[13]) {
                    field_78.a[3] = v10;
                    v9 = v2[v10];
                    break;
                }
            }

            int v17 = v8 + v9;
            int v18 = v2[v2.length - 1];

            for (int v19 = 0; v19 < this.field_186[1].length; v19++) {
                if (C[3] <= this.field_186[1][v19]) {
                    field_78.a[2] = v19;
                    v18 = v2[v19];
                    break;
                }
            }

            int v30 = v17 + v18;
            for (int v31 = 0; v31 < v3.length; v31++) {
                if (v30 >= v3[v31]) {
                    field_78.a[5] = v31;
                    break;
                }
            }

            field_78.field_11 = field_74.field_32[4];
            field_78.b = (field_74.field_32[5] & 0xff) * 100 + C[1];
            field_78.c = v4[field_78.a[5]];

            if (this.field_145) {
                field_78.a[1] = 0;
                field_78.a[3] = 0;
                field_78.a[2] = 0;
                field_78.a[5] = 0;
            }

            return true;
        }

        if (field_127[0][2] <= 0 && field_127[0][28] == 0) {
            return v1;
        }

        if (field_127[0][28] == 1
                || (field_74.field_32[6] == 1 && (field_74.field_32[7] & 0xff) * 10 * 10 - C[0] <= -1)) {
            if (field_127[0][28] == 1) {
                field_127[0][2] = 0;
                field_78.a[0] = 0;
            } else {
                field_78.a[0] = 1;
            }

            if (field_101 != -1) {
                switch (field_101) {
                    case 0:
                    case 1:
                        field_78.a[5] = C[1];
                        break;
                    case 2:
                        field_78.a[1] = C[0] / 10;
                        field_78.a[3] = C[1];
                        field_78.a[5] = (field_74.field_32[12] & 0xff) * 10;
                        field_78.a[5] += field_78.a[4] * 5 / 5;
                        field_78.a[5] -= field_78.a[1] / field_78.a[4];
                        field_78.a[5] *= field_78.a[4];
                        field_78.a[5] += field_78.a[3];
                        if (field_78.a[5] < 0) {
                            field_78.a[5] = 0;
                        }
                        if (field_78.a[5] > 99999) {
                            field_78.a[5] = 99999;
                        }
                        break;
                    default:
                        break;
                }

                if (field_78.a[5] < 0) {
                    field_78.a[5] = 0;
                } else if (field_78.a[5] > 9999) {
                    field_78.a[5] = field_78.a[5];
                }
            }

            return true;
        }

        switch (field_74.field_32[8] & 0xff) {
            case 1:
                if (C[4] < (field_74.field_32[9] & 0xff)) {
                    break;
                }
                v1 = true;
                break;
            case 2:
                if (field_98 != (field_74.field_32[9] & 0xff)
                        || field_127[1][28] != 1
                        || field_127[2][28] != 1
                        || field_127[3][28] != 1) {
                    break;
                }
                v1 = true;
                break;
            case 7:
                if (field_128[0] != 5 || field_127[1][28] != 1) {
                    break;
                }
                v1 = true;
                break;
            case 6:
                if (field_98 != (field_74.field_32[9] & 0xff)) {
                    break;
                }
                v1 = true;
                break;
            case 4:
                if (field_75[field_74.field_32[9]].d[0] != 0) {
                    break;
                }
                v1 = true;
                break;
            case 3:
                if (C[1] < (field_74.field_32[9] & 0xff) * 10) {
                    break;
                }
                v1 = true;
                break;
            case 5:
                byte v14 = field_74.field_32[9];
                int v15 = (((field_74.field_32[9] & 0xff) / 16 - 8) * 400 + 200) * -1;
                int v16 = (field_76.a[field_74.field_32[9] & 0xff] & 0xff) * 150;

                if (Math.abs(g[0] - (((v14 & 0xff) % 16 - 8) * 400 + 200)) <= 300
                        && Math.abs(field_66[0] - v15) <= 300
                        && field_65[0] == v16) {
                    v1 = true;
                }
                break;
            default:
                break;
        }

        if (v1) {
            field_78.a[0] = 2;
            field_78.a[1] = this.field_186[0].length;
            field_78.a[3] = this.field_186[2].length;
            field_78.a[2] = this.field_186[1].length;
            int v20 = v2[v2.length - 1];
            for (int v21 = 0; v21 < this.field_186[0].length; v21++) {
                if (C[0] <= field_74.field_32[12] * 100 + this.field_186[0][v21]) {
                    field_78.a[1] = v21;
                    v20 = v2[v21];
                    break;
                }
            }

            int v32 = v20;
            int v33 = v2[v2.length - 1];

            for (int v34 = 0; v34 < this.field_186[2].length; v34++) {
                if (C[1] >= this.field_186[2][v34] * field_74.field_32[13]) {
                    field_78.a[3] = v34;
                    v33 = v2[v34];
                    break;
                }
            }

            int v40 = v32 + v33;
            int v41 = v2[v2.length - 1];

            for (int v42 = 0; v42 < this.field_186[1].length; v42++) {
                if (C[3] <= this.field_186[1][v42]) {
                    field_78.a[2] = v42;
                    v41 = v2[v42];
                    break;
                }
            }

            int v45 = v40 + v41;
            for (int v46 = 0; v46 < v3.length; v46++) {
                if (v45 >= v3[v46]) {
                    field_78.a[5] = v46;
                    break;
                }
            }

            field_78.field_11 = field_74.field_32[4];
            field_78.b = (field_74.field_32[5] & 0xff) * 100 + C[1];
            field_78.c = v4[field_78.a[5]];

            if (this.field_145) {
                field_78.a[1] = field_78.a[1] - 1 >= 0 ? field_78.a[1] - 1 : 0;
                field_78.a[3] = field_78.a[3] - 1 >= 0 ? field_78.a[3] - 1 : 0;
                field_78.a[2] = field_78.a[2] - 1 >= 0 ? field_78.a[2] - 1 : 0;
                field_78.a[5] = field_78.a[5] - 1 >= 0 ? field_78.a[5] - 1 : 0;
            }
        }

        return v1;
    }

    // $SF: renamed from: j
    private int method_37() {
        return field_128[0] == -1 ? this.method_38() : this.method_39();
    }

    // $SF: renamed from: k
    private int method_38() {
        int v1 = -1;
        int v2 = -1;
        int v3 = 0;

        for (int v4 = 0; v4 < 3; v4++) {
            if (field_127[v4 + 1][1] == 0 || field_127[v4 + 1][6] > 0) {
                continue;
            }
            Vector3D v8 = new Vector3D(g[v4 + 1], 0, field_66[v4 + 1]);
            v8.x -= g[0];
            v8.y = 0;
            v8.z -= field_66[0];
            int v9 = this.a(v8);
            if ((v1 != -1 && v9 >= v1) || v9 >= 1800) {
                continue;
            }
            int v10 = l.b(field_66[0] - field_66[v4 + 1], g[0] - g[v4 + 1]);
            if (Math.abs(this.method_16(n[0], -1024 + v10)) <= 768) {
                v1 = v9;
                v2 = v4;
                v3 = v10;
            }
        }

        if (0 <= v2) {
            n[0] = -1024 + v3 + 4096;
            n[0] %= 4096;
        }

        return v2;
    }

    // $SF: renamed from: l
    private int method_39() {
        int v1 = -1;
        int v2 = -1;
        int v3 = this.method_31();

        if (v3 < 0) {
            return v2;
        }

        for (int v6 = 0; v6 < 3; v6++) {
            Vector3D v7 = new Vector3D();
            v7.x = this.field_203[s[1]][v3][1 + 3 * v6];
            v7.z = this.field_203[s[1]][v3][3 + 3 * v6];
            v7.x -= g[0];
            v7.y = 0;
            v7.z -= field_66[0];
            int v8 = this.a(v7);
            if ((v1 == -1 || v8 < v1) && v8 < 1800) {
                v1 = v8;
                v2 = v6;
            }
        }

        if (0 <= v2) {
            int v9 = l.b(
                field_66[0] - this.field_203[s[1]][v3][3 + 3 * v2],
                g[0] - this.field_203[s[1]][v3][1 + 3 * v2]
            );
            n[0] = -1024 + v9 + 4096;
            n[0] %= 4096;
        }

        return v2;
    }

    // $SF: renamed from: c
    private void method_40(int p1, int p2) {
        int v3 = l.b(field_66[p1] - field_66[p2], g[p1] - g[p2]);
        n[p1] = -1024 + v3 + 4096;
        n[p1] %= 4096;
    }

    private void e(boolean p1) {
        this.a(0, 0);
        boolean v2 = field_128[0] == 5;
        if (field_101 == 2) {
            if ((field_78.a[4] + 1) % 5 == 0) {
                field_99 = 9;
                field_98 = 9;
            } else if (field_78.a[4] == 0) {
                field_99 = 0;
                field_98 = 0;
            } else {
                field_99 = (field_53.nextInt() >>> 1) % 8;
                if (field_99 >= field_98) {
                    field_99++;
                }
                field_98 = field_99;
            }

            for (int v3 = 0; v3 < field_74.field_32[2]; v3++) {
                for (int v4 = 0; v4 < 3; v4++) {
                    field_75[v3].b[v4 * 5 + 3] = field_75[v3].field_13[v4];
                }
            }
        }

        while (true) {
            try {
                System.gc();

                try {
                    Thread.sleep(10L);
                } catch (Exception e3) {
                }

                this.v(field_75[field_98].a[0] & 0xff);
                break;
            } catch (Throwable e2) {
            }
        }

        this.c(p1);
        this.A(-1);
        X = -1;
        this.method_26();
        P = 0;
        if (field_128[0] == 5) {
            v2 = true;
        }

        if (v2) {
            this.Q();

            while (true) {
                this.P();

                try {
                    System.gc();

                    try {
                        Thread.sleep(10L);
                    } catch (Exception e5) {
                    }

                    for (int v6 = 1; v6 <= 1; v6++) {
                        this.r(v6);
                    }

                    for (int v8 = 1; v8 <= (field_128[0] == 5 ? 2 : 4); v8++) {
                        this.s(v8);
                        this.t(v8);
                    }

                    k[3] = (byte) (field_75[field_98].e[0] < 5 ? 0 : 1);
                    break;
                } catch (Throwable e4) {
                }
            }
        }

        int v7;
        while (true) {
            this.Q();

            try {
                System.gc();

                try {
                    Thread.sleep(10L);
                } catch (Exception e7) {
                }

                this.u(field_75[field_98].a[0] & 0xff);
                v7 = 0;
                break;
            } catch (Throwable e6) {
            }
        }

        for (; v7 < 2; v7++) {
            field_129[v7] = 0;
        }
        this.ae();
        this.ag();
        z[2] = -1;
        C[5] = 0;
        C[6] = 0;
        U = -1;
        V = 0;
        field_78.a[4]++;
        if (field_78.a[4] > 99999) {
            field_78.a[4] = 99999;
        }
        field_100 = field_98;
        if (field_55 == 3) {
            this.a(2, 0);
        } else {
            this.a(2, 3);
        }
    }

    private int e(int p1, int p2) {
        int v3 = 0;
        switch (p1) {
            case 0:
                field_133 -= this.field_185[field_127[p2][0]][0];
                if (field_74.field_32[6] == 6 || field_133 > 0) {
                    return v3;
                }
                field_133 = this.e(2, -1);
                return 1;
            case 1:
                return (field_53.nextInt() >>> 1) % 6 == 0 ? 1000 : 500;
            case 2:
                return 20 + (field_53.nextInt() >>> 1) % 3;
            case 3:
                int v6 = this.method_18();
                int v10 = v6 >= 10 ? A[2] : A[1];

                return field_101 == 1
                    ? this.field_179[v10][v6][12] * this.field_178[z[0]][2]
                    : this.field_179[v10][v6][12] * this.field_178[z[0]][0];
            case 4:
                int v7 = field_127[p2][23] + field_127[p2][22];
                if (field_101 != 1) {
                    v3 = v7 + (C[4] < 5 ? C[4] : 5) * (B[0] + B[A[0] + 1] * 2);
                } else {
                    v3 = v7 - (C[0] - C[7]) * 10;
                    if (v3 < field_127[p2][22]) {
                        v3 = field_127[p2][22];
                    }
                }
            default:
                return v3;
        }
    }

    private void ap() {
        Z = 0;
    }

    private void aq() {
    }

    private void ar() {
        try {
            System.gc();

            try {
                Thread.sleep(10L);
            } catch (Exception e3) {
            }

            switch (Z) {
                case 2:
                case 3:
                case 4:
                    this.p(Z - 2);
                    break;
                case 5:
                    this.N();
                    this.r(0);
                    break;
                case 6:
                    f = Image.createImage("/style.png");
                    break;
                case 7:
                    this.a(2);
                    break;
                default:
                    break;
            }

            Z++;
        } catch (Throwable e2) {
        }
    }

    private void n(Graphics p1) {
        System.gc();
        e.a(this.field_168, this.aT);
        Image v2 = Image.createRGBImage(this.field_168, this.field_165.getWidth(), this.field_165.getHeight(), true);
        p1.setColor(0x000000);
        p1.fillRect(0, 0, this.field_163, this.field_164);
        p1.drawImage(
            v2,
            (this.field_163 - this.field_165.getWidth()) / 2 + 6,
            (this.field_164 - this.field_165.getHeight()) / 2,
            0
        );
    }

    private void o(Graphics p1) {
        p1.setColor(0x000000);
        p1.fillRect(0, 0, this.field_163, this.field_164);
        p1.drawImage(
            this.field_226,
            (this.field_163 - this.field_226.getWidth()) / 2 + 6,
            (this.field_164 - this.field_226.getHeight()) / 2,
            0
        );
        this.a(p1, "PEGI & USK 16+ / 15+ (BBFC)", 0, this.field_164 - 18 - 20, 1, true, true);
        this.a(p1, this.field_206[this.field_224][4], 0, 12, 1, true, true);
        this.field_227 = true;
    }

    private void p(Graphics p1) {
        if (this.field_209 == 1) {
            this.field_208 -= 2;

            if (this.field_208 <= -10) {
                this.field_208 = -10;
                this.field_209 = 2;
                this.field_210 = this.field_224;
            }
        } else if (this.field_209 == 2) {
            this.field_208 += 2;

            if (this.field_208 >= 0) {
                this.field_208 = 0;
                this.field_209 = 0;
            }
        }

        p1.setColor(0x000000);
        p1.fillRect(0, 0, this.field_163, this.field_164);
        this.a(p1, this.field_206[this.field_210][3], this.field_208);

        for (int v2 = 0; v2 < 5; v2++) {
            if (v2 == this.field_224) {
                this.field_207[v2] += 5;
                if (this.field_207[v2] > 25) {
                    this.field_207[v2] = 25;
                }
            } else {
                this.field_207[v2] -= 3;
                if (this.field_207[v2] < 0) {
                    this.field_207[v2] = 0;
                }
            }

            int v3 = this.field_164 / 8 * (v2 + 2) - 8;
            p1.drawImage(this.field_166, 15 + this.field_207[v2], v3 + 16, Graphics.LEFT | Graphics.TOP);
            this.a(p1, this.field_205[v2], 40 + this.field_207[v2], v3, 0, false, v2 == this.field_224);
        }

        this.field_159.a(p1, this.field_206[this.field_224][2], 2, this.field_164 - 16, 0, 4, 1, 0);
        this.field_159.a(
            p1,
            this.field_206[this.field_224][1],
            this.field_163 - 2,
            this.field_164 - 16,
            0,
            8,
            1,
            0
        );
    }

    private void q(Graphics p1) {
        this.b(p1, Z - 1, 6, 0);
        p1.drawImage(this.field_167, 0, 0, Graphics.LEFT | Graphics.TOP);
        this.a(p1, " " + this.field_206[this.field_224][5], 0, this.field_164 - 18 - 20, 1, true, true);
    }

    private void as() {
        this.j();
        Z = 0;
        aa = 5;
        field_100 = 0;
        field_99 = 0;
        field_98 = 0;
        this.n();
    }

    private void at() {
        Z = 0;
        aa = 5;
    }

    private void au() {
        try {
            System.gc();

            try {
                Thread.sleep(10L);
            } catch (Exception e3) {
            }

            switch (Z) {
                case 1:
                    this.x(field_96);
                    this.y(field_96);
                    int v5;
                    if (k[0] != A[1] * 3 + A[2]) {
                        v5 = 0;
                    } else if (k[1] != field_74.field_32[3]) {
                        v5 = 1;
                    } else if (k[2] == field_74.field_32[15] && k[3] == (field_75[field_98].e[0] < 5 ? 0 : 1)) {
                        if (k[3] == (field_75[field_98].e[0] < 5 ? 0 : 1)) {
                            break;
                        }
                        v5 = 3;
                    } else {
                        v5 = 2;
                    }

                    this.z(v5);
                    break;
                case 2:
                    this.y(field_96);

                    if (k[0] != A[1] * 3 + A[2]) {
                        Z = 3;
                        field_138 = true;
                    } else if (k[1] != field_74.field_32[3]) {
                        Z = 7;
                        field_138 = true;
                    } else {
                        Z = 9;
                        field_138 = false;
                    }

                    Z--;
                    break;
                case 3:
                    for (int v2 = 0; v2 < 10; v2++) {
                        System.gc();
                    }

                    try {
                        Thread.sleep(20L);
                    } catch (Exception e4) {
                    }

                    this.s(0);
                    break;
                case 4:
                    this.t(0);
                    break;
                case 5:
                    if (A[1] != 2 && A[2] != 2) {
                        break;
                    }
                    this.R();
                    break;
                case 6:
                    this.u();
                    k[0] = (byte) (A[1] * 3 + A[2]);
                    break;
                case 7:
                    this.r(2);
                    break;
                case 8:
                    this.r(3);
                    k[1] = field_74.field_32[3];
                    break;
                case 9:
                    this.V();
                    this.v(field_75[field_98].a[0]);
                    this.c(true);
                    this.A(-1);
                    for (int v3 = 0; v3 < 2; v3++) {
                        field_129[v3] = 0;
                    }

                    if (field_138) {
                        Z = 10;
                    } else if (k[2] != field_74.field_32[15] || k[3] != (field_75[field_98].e[0] < 5 ? 0 : 1)) {
                        Z = 10;
                    } else if (k[3] != (field_75[field_98].e[0] < 5 ? 0 : 1)) {
                        Z = 11;
                    } else {
                        Z = 12;
                    }

                    Z--;
                    break;
                case 10:
                    this.r(1);
                    k[2] = field_74.field_32[15];
                    break;
                case 11:
                    for (int v4 = 1; v4 <= (field_128[0] == 5 ? 2 : 4); v4++) {
                        this.s(v4);
                        this.t(v4);
                    }

                    k[3] = (byte) (field_75[field_98].e[0] < 5 ? 0 : 1);
                    break;
                case 12:
                    this.Q();
                    this.u(field_75[field_98].a[0]);
                    this.a(5);
                    break;
                default:
                    break;
            }

            Z++;
        } catch (Throwable e2) {
            if (aa-- == 0) {
                field_105 = 1;
                this.a(12);
            } else {
                Z = 0;
                for (int v1 = 0; v1 < 4; v1++) {
                    k[v1] = -1;
                }
            }
        }
    }

    private void r(Graphics p1) {
        if (Z <= 1) {
            this.b(p1, 0, 13, 0);
        } else {
            this.b(p1, Z, 13, 0);
        }
    }

    private void av() {
        this.field_167 = null;
        this.b(false);
        ae = 0;
        if (this.method_11() == 6) {
            af = -1;
        } else {
            af = 1;
        }

        if (this.method_11() == 3 || (this.method_11() == 4 && av == 0)) {
            ab = 3;
            ac = this.method_11() - 3;
            if (this.field_148.field_26 == 0) {
                ad = 0;
            } else {
                ad = 1;
            }
            this.a(1, 9);
        } else if (this.method_11() == 5 || this.method_11() == 4) {
            ab = 0;
            if (this.field_148.field_26 == 0) {
                ac = 0;
            } else {
                ac = 1;
            }
            this.a(5, 9);
        } else {
            ab = 0;
            if (this.method_11() != 6) {
                this.a(5, 9);
            }
            if (this.method_11() == 8) {
                ac = 2;
            }

            if (this.method_11() == 16) {
                ac = 3;
            } else if (this.method_11() == 11) {
                ac = 3;
            } else if (this.field_148.field_26 == 0) {
                ac = 0;
            } else {
                ac = 1;
            }

            ad = ac;
        }

        field_57.setPerspective(50, 25000, 512);
        this.M();
    }

    private void aw() {
        field_90 = null;
        this.a(0, 0);
    }

    private void ax() {
        int v1 = field_51.method_8();
        field_51.method_9();

        if (af == 1) {
            switch (ab) {
                case 0:
                    if ((v1 & 0x10000) != 0 || this.field_147) {
                        this.field_147 = false;

                        if (ac == 0) {
                            if (this.field_148.field_26 == 1) {
                                this.method_41(1, 1);
                            } else {
                                this.method_41(6, this.field_145 ? 0 : 1);
                            }
                            this.a(1, 9);
                            this.c(6);
                        } else if (ac == 1) {
                            if (this.field_148.field_26 == 1) {
                                this.method_41(3, field_101 == -1 ? 0 : 1);
                                this.c(6);
                                this.a(1, 9);
                            }
                        } else if (ac == 2) {
                            field_78.a[5] = 15;
                            this.a(8, true);
                        } else if (ac == 3) {
                            aM = 0;
                            this.a(16, true);
                        } else if (ac == 4) {
                            this.o();
                        }
                    } else if ((v1 & 0x1000) != 0) {
                        ac--;
                        if (ac == 1 && this.field_148.field_26 == 0) {
                            ac--;
                        }
                        ac += 4;
                        ac %= 4;
                    } else if ((v1 & 0x8000) != 0) {
                        ac++;
                        if (ac == 1 && this.field_148.field_26 == 0) {
                            ac++;
                        }
                        ac %= 4;
                    }

                    return;
                case 6:
                    if ((v1 & 0x10000) != 0 || this.field_147) {
                        this.field_147 = false;
                        if (ac == 0) {
                            this.field_145 = true;
                        } else {
                            this.field_145 = false;
                        }
                        this.m();
                        this.method_41(3, 0);
                    } else if ((v1 & 0x1000) != 0) {
                        ac--;
                        ac += 2;
                        ac %= 2;
                    } else if ((v1 & 0x8000) != 0) {
                        ac++;
                        ac %= 2;
                    }

                    return;
                case 1:
                    if ((v1 & 0x10000) != 0 || this.field_147) {
                        this.field_147 = false;

                        if (ac == 0) {
                            this.method_41(2, 0);
                            this.a(0, 0);
                        } else if (ac == 1) {
                            this.method_41(0, 0);
                            this.a(5, 9);
                            this.j();
                        }
                    } else if ((v1 & 0x1000) != 0) {
                        ac--;
                        ac += 2;
                        ac %= 2;
                    } else if ((v1 & 0x8000) != 0) {
                        ac++;
                        ac %= 2;
                    }

                    return;
                case 2:
                    this.B();
                    A[0] = this.field_148.e[0];
                    A[1] = this.field_148.e[1];
                    A[2] = this.field_148.e[2];
                    A[3] = this.field_148.e[3];
                    B[1] = this.field_148.k[A[1]];
                    B[2] = this.field_148.l[A[2]];
                    B[0] = this.field_148.m[A[0]];
                    this.a(true);
                    this.method_41(6, 0);
                    this.a(1, 9);
                    return;
                case 3:
                    if ((v1 & 0x10000) != 0 || this.field_147) {
                        this.field_147 = false;

                        if (ac == 0) {
                            if (field_97 != 0) {
                                this.method_41(4, 0);
                            } else {
                                field_101 = -1;
                                this.a(3, true);
                            }
                        } else if (ac == 1) {
                            this.a(4, true);
                        }
                    } else if ((v1 & 0x1000) != 0) {
                        ac--;
                        ac += 2;
                        ac %= 2;
                    } else if ((v1 & 0x8000) != 0) {
                        ac++;
                        ac %= 2;
                    }

                    return;
                case 4:
                    if ((v1 & 0x10000) != 0 || this.field_147) {
                        this.field_147 = false;

                        if (ac != 0 && ac == 1) {
                            field_96 = 0;
                            field_97 = 0;
                            this.f(field_96, field_97);
                        }

                        this.a(3, true);
                    } else if ((v1 & 0x1000) != 0) {
                        ac--;
                        ac += 2;
                        ac %= 2;
                    } else if ((v1 & 0x8000) != 0) {
                        ac++;
                        ac %= 2;
                    }

                    return;
                case 5:
                    if ((v1 & 0x10000) != 0 || this.field_147) {
                        this.field_147 = false;

                        if (ac == 0) {
                            this.a(17, true);
                        } else if (ac == 1) {
                            this.method_41(0, ad);
                            this.a(5, 9);
                        }
                    } else if ((v1 & 0x1000) != 0) {
                        ac--;
                        ac += 2;
                        ac %= 2;
                    } else if ((v1 & 0x8000) != 0) {
                        ac++;
                        ac %= 2;
                    }
                default:
                    return;
            }
        }
    }

    public void o() {
        boolean v1 = true;
        try {
            DevilMayCry_J.a.platformRequest("http://bango.capcom-mobile.com");
        } catch (Exception e2) {
            v1 = false;
        }

        if (v1) {
            this.a();
        } else {
            this.a(15);
        }
    }

    private void s(Graphics p1) {
        String[][] v2 = new String[][] {
            new String[0],
            { this.field_223[251], this.field_223[252] },
            { this.field_223[253] },
            null,
            null,
            null,
            null
        };
        String[] v3 = new String[2];

        v3[0] = ac == 0 ? this.field_223[254] : this.field_223[255];
        v3[1] = ac == 0 ? this.field_223[256] : this.field_223[257];
        v2[3] = v3;
        v2[4] = new String[] { this.field_223[258] };
        v2[5] = new String[] { this.field_223[259] };
        v2[6] = new String[] { this.field_223[175] };
        String[][] v4 = new String[][] {
            { this.field_223[109], this.field_223[90], this.field_223[111], this.field_223[96], this.field_223[266] },
            { this.field_223[146], this.field_223[147] },
            { this.field_223[260] },
            { this.field_223[101], this.field_223[88] },
            { this.field_223[146], this.field_223[147] },
            { this.field_223[146], this.field_223[147] },
            { this.field_223[142], this.field_223[143] }
        };
        this.c(p1);
        this.a(p1, 5);
        if (af == -1) {
            af = 0;
        }

        if (af == 0) {
            this.a(field_107, ae++, 10, 0, true, true, true);

            if (ae >= 10) {
                af = 1;
                this.a(5, 9);
            }
        }

        field_107.flush();
        int v5 = ab == 0 ? 1 : 0;
        if (af == 1) {
            if (ab != 2) {
                if (ab == 0) {
                    this.d(p1, 176 + 22 * ac);
                } else {
                    this.d(p1, 22 * (8 + ac));
                }
            }

            if (v2[ab].length > 0) {
                this.a(p1, v2[ab], 22 * 10 + 5, 17, 1, true, 0);
            }

            for (int v6 = 0; v6 < v4[ab].length - v5; v6++) {
                boolean v7 = ac == v6;
                if (ab == 0) {
                    if (ac == 1 && this.field_148.field_26 == 0) {
                        v7 = false;
                    }
                    this.a(p1, v4[ab][v6], 0, 176 + 22 * v6, 1, v7, v7);
                } else {
                    this.a(p1, v4[ab][v6], 0, 22 * (8 + v6), 1, v7, v7);
                }
            }

            if (ab == 0) {
                this.a(
                    p1,
                    this.field_223[166] + this.field_223[140],
                    0,
                    this.field_164 - 18 - 20,
                    1,
                    true,
                    true
                );
            }
        }

        field_107.flush();
    }

    private void t(Graphics p1) {
        this.c(p1);
        this.field_215[0] = this.field_145;
        int v2 = 40;
        for (int v3 = 0; v3 < 3; v3++) {
            this.field_159.a(
                p1,
                this.field_213[v3] + (this.field_215[v3] ? this.field_214[0] : this.field_214[1]),
                20,
                v2,
                0,
                4,
                1,
                0
            );
            v2 += 18;
        }

        for (int v5 = 3; v5 < this.field_213.length; v5++) {
            this.field_159.a(p1, this.field_213[v5], 20, v2, 0, 4, 1, 0);
            v2 += 18;
        }
    }

    private void D(int p1) {
        if (p1 == 48) {
            this.field_145 = !this.field_145;
            this.field_215[0] = this.field_145;
        } else if (p1 == 49) {
            this.field_215[1] = !this.field_215[1];
        } else if (p1 == 50) {
            this.field_215[2] = !this.field_215[2];
        } else if (p1 == 51) {
            this.field_212 = true;
        } else if (p1 == 52) {
            this.m(0);
        } else if (p1 == 53) {
            this.m(1);
        } else if (p1 == 54) {
            this.m(2);
        } else if (p1 == 55) {
            this.field_148.field_24 = 999899;
        }
    }

    private void a(Graphics p1, String[] p2, int p3, int p4, int p5, boolean p6, int p7) {
        String[] v8 = p6 ? a.a(p2, this.field_163 - 14, 1) : p2;
        this.a(
            p1,
            1,
            p3,
            this.field_163 - 2,
            (p7 <= 0 ? v8.length : p7) * 18 + 2 + 4,
            this.field_216[p4]
        );

        for (int v9 = 0; v9 < v8.length; v9++) {
            if (v8[v9].startsWith("[alt]")) {
                this.a(p1, 4, p3 + 1 + 3 + v9 * 18, this.field_163 - 12 + 7, 16);
            }
        }

        this.field_159.a(p1, 1, p3 + 1, this.field_163, v8.length, v8, false, p5, 0);
    }

    private void a(Graphics p1, int p2, int p3, int p4, int p5) {
        int v6 = 215 / p4;
        if (v6 < 1) {
            v6 = 1;
        }
        int v8 = 40;
        for (; p2 <= p4; p2 += v6) {
            v8 += v6;
            if (v8 > 255) {
                v8 = 255;
            }
            p1.setColor(v8, 0, 0);
            p1.fillRect(p2, p3, v6, p5);
        }
    }

    private void a(Graphics p1, int p2, int p3, int p4, int p5, int p6) {
        if (p6 != -1) {
            p1.setColor(p6);
            p1.fillRect(p2, p3 + 1, p4, p5 - 2);
        }

        p1.setColor(90, 90, 90);
        p1.fillRect(p2, p3, 1, p5);
        p1.fillRect(p2 + p4 - 1, p3, 1, p5);

        int v7 = p4 / 2 / 15;
        int v8 = 1;
        int v9 = 90;

        for (; v8 < p4; v8 += v7) {
            if (v8 + v7 > p4) {
                v7 = p4 - v8;
            }
            v9 = v8 < p4 / 2 ? v9 + 11 : v9 - 11;
            if (v9 < 90) {
                v9 = 90;
            }
            if (v9 > 255) {
                v9 = 255;
            }
            p1.setColor(v9, v9, v9);
            p1.fillRect(p2 + v8, p3, v7, 1);
            p1.fillRect(p2 + v8, p3 + p5 - 1, v7, 1);
        }
    }

    private void a(Graphics p1, String[] p2, int p3, int p4, int p5, int p6) {
        String[] v7 = a.a(p2, this.field_163 - 14 - 7, 1);
        this.a(p1, 1, p3, this.field_163 - 2, p5 * 18 + 2 + 4, this.field_216[p4]);

        if (this.field_217 < 0) {
            this.field_217 = 0;
        } else if (v7.length <= p5) {
            this.field_217 = 0;
        } else if (this.field_217 > v7.length - p5) {
            this.field_217 = v7.length - p5;
        }

        int v9 = this.field_217;
        for (int v10 = 0; v9 < v7.length && v10 < p5; v10++) {
            if (v7[v9].startsWith("[alt]")) {
                this.a(p1, 2, p3 + 1 + 3 + v10 * 18, this.field_163 - 2 - 4 - 7, 18);
            }
            v9++;
        }

        this.field_159.a(p1, 1, p3 + 1, this.field_163, p5, v7, true, p6, this.field_217);
        if (this.field_217 != 0) {
            a.a(p1, this.field_163 - 1 - 7 - 2, p3 + 3, 0, 4, 16777215);
        }
        if (v7.length - this.field_217 > p5) {
            a.a(p1, this.field_163 - 1 - 7 - 2, p3 + p5 * 18 + 2 - 5, 1, 4, 16777215);
        }
    }

    private void b(int p1, Displayable p2) {
        if (p1 == 1) {
            if (ab == 1) {
                this.method_41(0, 0);
                this.a(5, 9);
                this.j();
            } else if (ab == 3) {
                if (this.field_148.field_26 == 0) {
                    this.method_41(0, 0);
                } else {
                    this.method_41(0, 1);
                }
                this.a(5, 9);
                this.j();
            } else if (ab == 4) {
                this.method_41(3, 0);
            } else if (ab == 6) {
                this.method_41(0, 0);
                this.a(5, 9);
            }
        } else if (p1 == 5 && ab == 0) {
            this.method_41(5, 1);
            this.a(0, 9);
        }
    }

    // $SF: renamed from: d
    private void method_41(int p1, int p2) {
        ad = ac;
        ab = p1;
        ac = p2;
        this.c(0);
    }

    private void ay() {
        try {
            System.gc();

            try {
                Thread.sleep(10L);
            } catch (Exception e3) {
            }

            ag = 0;
            ah = 0;

            if (this.method_12() == 8) {
                this.b(0);
                ag = 3;
                ah = 5;
                this.c(7);
            }

            if (this.method_12() == 10) {
                this.b(0);
                this.x(field_96);
                this.q((field_74.field_32[16] & 0xf0) >> 4);
                ag = 1;
                ah = 5;
                this.c(7);
            }

            ai = ah;
            B[1] = this.field_148.k[A[1]];
            B[2] = this.field_148.l[A[2]];
            B[0] = this.field_148.m[A[0]];
            ak = -1;
            al = 0;
            am = -1;
            field_96 = field_97;
            field_101 = -1;
            an = -1;
            field_139 = true;

            for (int v1 = 0; v1 < 50; v1++) {
                if (this.field_148.field_19[v1] != 2) {
                    field_139 = false;
                }
            }

            int v2 = 0;
            int v3 = 0;

            for (int v4 = 1; v4 < 50; v4++) {
                if (field_77[v4].a[0] == 0) {
                    field_77[v4].a[0] = (byte) (v2 + 1);
                    if (field_77[v4 - 1].a[0] < field_77[v4].a[0]) {
                        v3 = 0;
                    }
                } else if (v2 != field_77[v4].a[0]) {
                    v2++;
                    v3 = 0;
                }

                field_77[v4].a[1] = (byte) v3++;
            }

            this.w(field_96);
            if (ag == 3) {
                this.a(1, 9);
            } else {
                this.a(1, 10);
            }
        } catch (Throwable e2) {
        }
    }

    private void az() {
        field_97 = field_96;
        field_90 = null;
        this.a(0, 0);
    }

    private void aA() {
        if ((ag == 1 || ag == 2) && field_90 == null) {
            this.a(12);
            return;
        }

        int v1 = field_51.method_8();
        field_51.method_9();

        switch (ag) {
            case 0:
                int v2 = field_96;
                if (field_139) {
                    if ((v1 & 0x1000) != 0) {
                        if (field_96 > 0 && field_77[field_96 - 1].a[0] == field_77[field_96].a[0]) {
                            field_96--;
                        }
                    } else if ((v1 & 0x8000) != 0) {
                        if (field_96 < 49 && field_77[field_96 + 1].a[0] == field_77[field_96].a[0]) {
                            field_96++;
                        }
                    } else if ((v1 & 0x2000) != 0) {
                        int v3 = -1;
                        int v4 = -1;

                        if (field_77[field_96].a[0] == 0) {
                            v4 = 47;
                        } else if (field_77[field_96].a[0] == 9) {
                            v4 = 38 + field_77[field_96].a[1];
                        } else {
                            for (int v13 = field_96 - 1; v13 >= 0; v13--) {
                                if (field_77[v13].a[0] == field_77[field_96].a[0] - 1 && v3 == -1) {
                                    v3 = v13;
                                }

                                if (field_77[v13].a[1] == field_77[field_96].a[1]) {
                                    v4 = v13;
                                    break;
                                }
                            }
                        }

                        if (v4 != -1) {
                            field_96 = v4;
                        } else if (v3 != -1) {
                            field_96 = v3;
                        }
                    } else if ((v1 & 0x4000) != 0) {
                        int v5 = -1;
                        int v6 = -1;

                        if (field_77[field_96].a[0] >= 9) {
                            v6 = 0;
                        } else if (field_77[field_96].a[0] == 8) {
                            if (field_77[field_96].a[1] < 2) {
                                v6 = 45;
                            } else if (field_77[field_96].a[1] > 6) {
                                v6 = 49;
                            } else {
                                v6 = 45 + field_77[field_96].a[1] - 2;
                            }
                        } else {
                            for (int v17 = field_96 + 1; v17 < 50; v17++) {
                                if (field_77[v17].a[0] == field_77[field_96].a[0] + 1 && v5 == -1) {
                                    v5 = v17;
                                }

                                if (field_77[v17].a[1] == field_77[field_96].a[1]) {
                                    v6 = v17;
                                    break;
                                }
                            }
                        }

                        if (v6 != -1) {
                            field_96 = v6;
                        } else if (v5 != -1) {
                            field_96 = v5;
                        }
                    }
                }

                if (field_96 != v2) {
                    this.w(field_96);
                }
                if ((v1 & 0x10000) == 0 && !this.field_147) {
                    return;
                }
                this.field_147 = false;
                this.a(1, 10);
                this.j();
                this.method_42(ag + 1, 5);
                this.x(field_96);
                this.q((field_74.field_32[16] & 0xf0) >> 4);
                this.c(7);
                return;
            case 1:
                if ((v1 & 0x1000) != 0) {
                    this.field_217--;
                } else if ((v1 & 0x8000) != 0) {
                    this.field_217++;
                }

                if ((v1 & 0x10000) == 0 && !this.field_147) {
                    return;
                }
                this.field_147 = false;
                this.method_42(ag + 1, ai);
                return;
            case 2:
                if ((v1 & 0x10000) == 0 && !this.field_147) {
                    return;
                }
                this.field_147 = false;
                this.method_42(ag + 1, 5);
                this.a(1, 9);
                return;
            case 3:
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;

                    switch (ah) {
                        case 0:
                            this.method_42(4, ai);
                            this.a(1, 8);
                            break;
                        case 1:
                            this.method_42(5, ai);
                            this.a(1, 8);
                            break;
                        case 2:
                            this.method_42(6, ai);
                            break;
                        case 3:
                            this.method_42(7, ai);
                            break;
                        case 5:
                            this.a(7);
                            break;
                        default:
                            break;
                    }

                    a.a();
                } else if ((v1 & 0x1000) != 0) {
                    ah--;
                    ah += 6;
                    ah %= 6;
                    if (ah == 4) {
                        ah--;
                    }
                } else if ((v1 & 0x8000) != 0) {
                    ah++;
                    ah %= 6;
                    if (ah == 4) {
                        ah++;
                    }
                }

                return;
            case 4:
            case 5:
            case 6:
            case 7:
                this.E(ag - 4);
            default:
                return;
        }
    }

    private void u(Graphics p1) {
        String[] v2 = new String[] {
            this.field_223[107], this.field_223[112], this.field_223[98], this.field_223[115], this.field_223[84],
            this.field_223[85], this.field_223[86], this.field_223[87]
        };
        String[][] v3 = new String[][] {
            new String[0],
            new String[0],
            new String[0],
            { this.field_223[83], this.field_223[95], this.field_223[118], this.field_223[87], "", this.field_223[108] },
            new String[0],
            new String[0],
            new String[0],
            new String[0]
        };

        p1.setFont(this.field_149);
        this.c(p1);

        switch (ag) {
            case 0:
                this.a(p1, -1, -1, false);
                if (field_139 && field_91 % 15 < 10) {
                    this.a(p1, this.field_223[94], 9, 40, 0);
                }

                if (this.field_148.field_20[field_96] >= 0) {
                    this.a(
                        p1,
                        new String[] { "[alt]" + this.field_223[101] + this.field_223[166] + (field_96 + 1), "", "[scr]" + field_74.a[0] },
                        200,
                        17,
                        4,
                        false,
                        0
                    );
                    this.a(78 + this.field_148.field_20[field_96], 196, 205);
                } else {
                    this.a(
                        p1,
                        new String[] { "[alt]" + this.field_223[101] + this.field_223[166] + (field_96 + 1), "[scr]" + field_74.a[0] },
                        200,
                        17,
                        4,
                        false,
                        0
                    );
                }

                this.a(p1, v2[ag], 0);
                break;
            case 1:
                this.a(p1, 1);
                if (field_74.a[0] != null) {
                    this.a(
                        p1,
                        new String[] { "[alt]" + this.field_223[101] + this.field_223[166] + (field_96 + 1), "[scr]" + field_74.a[0] },
                        4,
                        0,
                        4,
                        false,
                        0
                    );
                }
                if (field_74.b[0] == null) {
                    break;
                }
                this.a(p1, new String[] { field_74.b[0] }, 144, 3, 8, 4);
                break;
            case 2:
                this.a(p1, 1);
                this.a(
                    p1,
                    new String[] { "[alt]" + this.field_223[101] + this.field_223[166] + (field_96 + 1), "[scr]" + field_74.a[0] },
                    4,
                    0,
                    4,
                    false,
                    0
                );
                if (field_96 < 50) {
                    this.a(p1, this.field_223[158], 7, 166, 0, true, true);
                }
                this.a(p1, this.method_13(), 186, 17, 4, true, 0);
                break;
            case 3:
                this.d(p1, 50 + 22 * ah);

                for (int v4 = 0; v4 < v3[ag].length; v4++) {
                    boolean v5 = ah == v4;
                    this.a(p1, v3[ag][v4], 0, 50 + 22 * v4, 1, v5, v5);
                }

                this.a(
                    p1,
                    new String[] {
                        this.field_223[83]
                            + this.field_223[168]
                            + this.field_223[12 + A[1]]
                            + this.field_223[166]
                            + this.field_223[148]
                            + (B[1] + 1),
                        this.field_223[95]
                            + this.field_223[168]
                            + this.field_223[15 + A[2]]
                            + this.field_223[166]
                            + this.field_223[148]
                            + (B[2] + 1),
                        this.field_223[118]
                            + this.field_223[168]
                            + this.field_223[24 + A[0]]
                            + this.field_223[166]
                            + this.field_223[148]
                            + (B[0] + 1)
                    },
                    205,
                    18,
                    4,
                    true,
                    0
                );
                this.a(p1, v2[ag], 0);
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                this.e(p1, ag - 4);
                break;
            default:
                break;
        }

        this.n(field_107);
        field_107.flush();
    }

    private void c(int p1, Displayable p2) {
        if (p1 == 1) {
            if (an >= 0) {
                an = -1;
                am = -1;
                this.a(1, 8);
                this.c(0);
            } else if (am == 0) {
                am = -1;
            } else if (ag == 0) {
                this.a(2, true);
            } else if (ag == 1) {
                this.method_42(0, 0);
                this.a(1, 9);
                this.c(6);
            } else if (ag == 2) {
                this.method_42(1, 0);
            } else if (ag == 3) {
                field_90 = null;
                this.a(1, 10);
                this.method_42(2, 0);
                this.q((field_74.field_32[16] & 0xf0) >> 4);
            } else if (ag == 4 || ag == 5 || ag == 6 || ag == 7) {
                A[0] = this.field_148.e[0];
                A[1] = this.field_148.e[1];
                A[2] = this.field_148.e[2];
                A[3] = this.field_148.e[3];
                B[1] = this.field_148.k[A[1]];
                B[2] = this.field_148.l[A[2]];
                B[0] = this.field_148.m[A[0]];
                ak = -1;
                am = -1;
                this.method_42(3, ai);
                this.a(1, 9);
            }
        } else if (p1 == 8) {
            this.field_217 = 0;
            this.c(0);
            field_90 = null;
            an = 0;
            this.a(1, 0);
        }
    }

    // $SF: renamed from: e
    private void method_42(int p1, int p2) {
        ai = ah;
        ag = p1;
        ah = p2;
        this.c(0);
    }

    // $SF: renamed from: a
    private void method_43(int p1, int p2, boolean p3) {
        if (p3) {
            field_77[p1].a[0] = 0;
        } else {
            field_77[p1].a[0] = (byte) (field_77[p2].a[0] + 1);
        }

        for (int v4 = 0; v4 < 2; v4++) {
            byte v5 = field_77[p1].a[2 + v4];
            if (v5 > 0) {
                this.method_43(v5, p1, false);
            }
        }
    }

    // $SF: renamed from: d
    private int method_44(int p1) {
        switch (p1 / 3) {
            case 0:
                return this.field_148.k[p1 % 3];
            case 1:
                return this.field_148.l[p1 % 3];
            case 2:
                return this.field_148.m[p1 % 3];
            default:
                return -1;
        }
    }

    private void E(int p1) {
        int v2 = field_51.method_8();
        field_51.method_9();

        if (an >= 0) {
            if (p1 == 0) {
                int v4 = A[1];
            } else {
                int v3 = A[2];
            }

            if (p1 != 1 || A[2] != 2) {
                if ((v2 & 0x1000) != 0) {
                    this.field_217 -= 13;
                } else if ((v2 & 0x8000) != 0) {
                    this.field_217 += 13;
                }
            }

            return;
        }

        if (am >= 0) {
            if (am == 0) {
                if ((v2 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;
                    am = -1;
                    if (p1 == 0 || p1 == 1) {
                        this.a(1, 8);
                    } else {
                        this.a(1, 9);
                    }
                }
            } else {
                am -= 7;
            }

            return;
        }

        switch (p1) {
            case 0:
                if ((v2 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;
                    this.field_148.e[1] = (byte) A[1];
                    am = 21;
                    this.a(0, 0);
                    a.a();
                    this.c(0);
                } else if ((v2 & 0x8000) != 0) {
                    int v7 = -1;
                    for (int v9 = A[1] + 1; v9 < 3; v9++) {
                        if (this.method_45(v9)) {
                            v7 = v9;
                            break;
                        }
                    }

                    if (v7 < 0) {
                        for (int v29 = 0; v29 < A[1]; v29++) {
                            if (this.method_45(v29)) {
                                v7 = v29;
                                break;
                            }
                        }
                    }

                    if (v7 >= 0) {
                        A[1] = v7;
                    }
                } else if ((v2 & 0x1000) != 0) {
                    int v13 = -1;
                    for (int v15 = A[1] - 1; v15 >= 0; v15--) {
                        if (this.method_45(v15)) {
                            v13 = v15;
                            break;
                        }
                    }

                    if (v13 < 0) {
                        for (int v36 = 2; v36 >= A[1] + 1; v36--) {
                            if (this.method_45(v36)) {
                                v13 = v36;
                                break;
                            }
                        }
                    }

                    if (v13 >= 0) {
                        A[1] = v13;
                    }
                }

                return;
            case 1:
                if ((v2 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;
                    this.field_148.e[2] = (byte) A[2];
                    am = 21;
                    this.a(0, 0);
                    a.a();
                    this.c(0);
                } else if ((v2 & 0x8000) != 0) {
                    int v10 = -1;
                    for (int v12 = A[2] + 1; v12 < 3; v12++) {
                        if (this.method_45(3 + v12)) {
                            v10 = v12;
                            break;
                        }
                    }

                    if (v10 < 0) {
                        for (int v31 = 0; v31 < A[2]; v31++) {
                            if (this.method_45(3 + v31)) {
                                v10 = v31;
                                break;
                            }
                        }
                    }

                    if (v10 >= 0) {
                        A[2] = v10;
                    }
                } else if ((v2 & 0x1000) != 0) {
                    int v17 = -1;
                    for (int v19 = A[2] - 1; v19 >= 0; v19--) {
                        if (this.method_45(3 + v19)) {
                            v17 = v19;
                            break;
                        }
                    }

                    if (v17 < 0) {
                        for (int v37 = 2; v37 >= A[2] + 1; v37--) {
                            if (this.method_45(3 + v37)) {
                                v17 = v37;
                                break;
                            }
                        }
                    }

                    if (v17 >= 0) {
                        A[2] = v17;
                    }
                }

                return;
            case 2:
                if ((v2 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;
                    this.field_148.e[0] = (byte) A[0];
                    am = 21;
                    this.a(0, 0);
                    a.a();
                    this.c(0);
                } else if ((v2 & 0x8000) != 0) {
                    A[0]++;
                    A[0] %= 2;
                } else if ((v2 & 0x1000) != 0) {
                    A[0]--;
                    A[0] += 2;
                    A[0] %= 2;
                }

                return;
            case 3:
                int[] v5 = new int[] { 3, 3, 2 };
                if ((v2 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;
                    int v6 = this.method_44(aj);
                    if (v6 < this.field_157[aj].length - 1
                            && this.field_157[aj][v6] <= this.field_148.field_24
                            && this.method_45(aj)) {
                        this.field_148.field_24 -= this.field_157[aj][v6];
                        am = 21;
                        this.a(0, 0);
                        a.a();

                        switch (aj / 3) {
                            case 0:
                                this.field_148.k[aj % 3]++;
                                break;
                            case 1:
                                this.field_148.l[aj % 3]++;
                                break;
                            case 2:
                                this.field_148.m[aj % 3]++;
                                this.field_148.field_25[aj % 3] = 0;
                                break;
                            default:
                                break;
                        }

                        this.c(0);
                    }
                } else if ((v2 & 0x4000) != 0) {
                    if (aj % 3 + 1 >= v5[aj / 3]) {
                        aj -= v5[aj / 3];
                    }
                    aj++;
                } else if ((v2 & 0x2000) != 0) {
                    if (aj % 3 - 1 < 0) {
                        aj += v5[aj / 3];
                    }
                    aj--;
                } else if ((v2 & 0x8000) != 0) {
                    boolean v25 = true;
                    for (int v27 = aj / 3 + 1; v27 < v5.length; v27++) {
                        if (aj % 3 < v5[v27]) {
                            aj = v27 * 3 + aj % 3;
                            v25 = false;
                            break;
                        }
                    }

                    if (v25) {
                        for (int v39 = 0; v39 < aj / 3; v39++) {
                            if (aj % 3 < v5[v39]) {
                                aj = v39 * 3 + aj % 3;
                                break;
                            }
                        }
                    }
                } else if ((v2 & 0x1000) != 0) {
                    boolean v32 = true;
                    for (int v34 = aj / 3 - 1; v34 >= 0; v34--) {
                        if (aj % 3 < v5[v34]) {
                            aj = v34 * 3 + aj % 3;
                            v32 = false;
                            break;
                        }
                    }

                    if (v32) {
                        for (int v42 = v5.length - 1; v42 >= aj / 3 + 1; v42--) {
                            if (aj % 3 < v5[v42]) {
                                aj = v42 * 3 + aj % 3;
                                break;
                            }
                        }
                    }
                }
            default:
                return;
        }
    }

    private void e(Graphics p1, int p2) {
        String[] v3 = new String[3];
        if (an >= 0) {
            this.b(p1, p2);
            return;
        }

        switch (p2) {
            case 0:
                this.a(p1, 1, 85, 3);
                break;
            case 1:
                this.a(p1, 2, 88, 3);
                break;
            case 2:
                this.a(p1, 0, 91, 2);
                break;
            case 3:
                int[] v4 = new int[] { 80, 38, 20, 10, 3, 3 };
                int v5 = this.a(p1, 10, true);

                if (this.field_224 == 1) {
                    this.a(p1, this.field_223[83].substring(0, 5), 9, v5 + 10, 0, true, true);
                } else if (this.field_224 == 3) {
                    this.a(p1, this.field_223[83].substring(0, 8) + ".", 9, v5 + 10, 0, true, true);
                } else {
                    this.a(p1, this.field_223[83], 9, v5 + 10, 0, true, true);
                }

                int v10 = this.a(p1, 11, true);
                if (this.field_224 == 3) {
                    this.a(p1, this.field_223[95].substring(0, 7) + ".", 9, v10 + 10, 0, true, true);
                } else {
                    this.a(p1, this.field_223[95], 9, v10 + 10, 0, true, true);
                }
                int v15 = this.a(p1, 12, true);
                this.a(p1, this.field_223[118], 9, v15 + 10, 0, true, true);

                for (int v16 = 0; v16 < 8; v16++) {
                    int v18 = v4[0] + (v4[2] + this.field_176[85 + v16][2]) * (v16 % v4[4]) + 8;
                    int v19 = v4[1] + (v4[3] + this.field_176[85 + v16][3]) * (v16 / v4[5]);

                    if (v16 == aj) {
                        int v20 = Math.abs(field_91 % 14 - 7) * 32;
                        p1.setColor(0xff0000 | ((255 - v20) << 8) | (255 - v20));
                        p1.fillRect(v18 - 2, v19 - 2, this.field_176[85 + v16][2] + 4, this.field_176[85][3] + 4);
                        p1.setColor(0x000000);
                        p1.fillRect(v18, v19, this.field_176[85 + v16][2], this.field_176[85][3]);
                    }

                    if (this.method_45(v16)) {
                        this.a(85 + v16, v18, v19);
                    } else {
                        this.a(93, v18, v19);
                    }
                }

                this.a(77, 160, 164);
                int v17 = this.method_44(aj);
                if (v17 < this.field_157[aj].length - 1) {
                    if (this.field_157[aj][v17] <= this.field_148.field_24 && this.method_45(aj)) {
                        this.a(
                            p1,
                            "" + this.field_148.field_24,
                            234 - a.a("" + this.field_148.field_24),
                            166,
                            0,
                            true,
                            true
                        );
                    } else {
                        this.a(
                            p1,
                            "" + this.field_148.field_24,
                            234 - a.a("" + this.field_148.field_24),
                            166,
                            0,
                            true,
                            false
                        );
                    }
                } else {
                    this.a(
                        p1,
                        "" + this.field_148.field_24,
                        234 - a.a("" + this.field_148.field_24),
                        166,
                        0,
                        true,
                        false
                    );
                }

                String[] v22;
                if (this.method_45(aj)) {
                    if (aj < 3) {
                        v3[0] = this.field_223[12 + aj];
                        v3[1] = "" + (this.field_148.k[aj] + 1);
                        v3[2] = this.field_223[12 + aj];
                    } else if (aj < 6) {
                        v3[0] = this.field_223[15 + aj - 3];
                        v3[1] = "" + (this.field_148.l[aj - 3] + 1);
                        v3[2] = this.field_223[15 + aj - 3];
                    } else {
                        v3[0] = this.field_223[24 + aj - 3 - 3];
                        v3[1] = "" + (this.field_148.m[aj - 3 - 3] + 1);
                        v3[2] = aj - 3 - 3 == 0 ? this.field_223[197] : this.field_223[196];
                    }

                    v22 = new String[] { v3[0] + this.field_223[166] + this.field_223[148] + v3[1], null, null };
                    v22[1] = v17 >= this.field_157[aj].length - 1
                        ? this.field_223[123] + this.field_223[168] + this.field_223[170]
                        : this.field_223[123] + this.field_223[168] + this.field_157[aj][v17];
                    v22[2] = v3[2] + this.field_223[166] + this.field_223[174];
                } else {
                    v22 = new String[] { this.field_223[162] };
                }

                this.a(p1, v22, 204, 17, 4, true, 0);
                if (am < 0) {
                    this.c(p1, 4);
                } else {
                    this.c(p1, 1);
                }
                break;
            default:
                break;
        }

        this.n(field_107);
        field_107.flush();

        if (am >= 0) {
            int[][] v6 = new int[][] {
                { 6, this.getHeight() >> 1, 228, 24, 1, 16777215, 7208960 },
                { 6, 54, 228, 24, 1, 16777215, 7208960 },
                { 6, 96, 228, 24, 1, 16777215, 7208960 },
                { 6, 138, 228, 24, 1, 16777215, 7208960 }
            };
            int v7 = 0;

            if (p2 == 3) {
                if (aj < 3) {
                    v7 = 1;
                } else if (aj < 6) {
                    v7 = 2;
                } else {
                    v7 = 3;
                }
            }

            int v9 = v6[v7][3] - am;
            p1.setColor(v6[v7][5]);
            p1.fillRect(v6[v7][0], v6[v7][1] - (v9 >> 1), v6[v7][2], v9);
            p1.setColor(v6[v7][6]);
            p1.fillRect(
                v6[v7][0] + v6[v7][4],
                v6[v7][1] + v6[v7][4] - (v9 >> 1),
                v6[v7][2] - v6[v7][4] * 2,
                v9 - v6[v7][4] * 2
            );

            if (am == 0) {
                p1.setColor(0xFFFFFF);
                int v11 = v6[v7][1] + v6[v7][4] * 3 - (v9 >> 1);
                switch (p2) {
                    case 0:
                        this.a(
                            p1,
                            this.field_223[12 + A[1]] + this.field_223[166] + this.field_223[163],
                            0,
                            v11 + 2,
                            1,
                            true,
                            true
                        );
                        break;
                    case 1:
                        this.a(
                            p1,
                            this.field_223[15 + A[2]] + this.field_223[166] + this.field_223[163],
                            0,
                            v11 + 2,
                            1,
                            true,
                            true
                        );
                        break;
                    case 2:
                        this.a(
                            p1,
                            this.field_223[24 + A[0]] + this.field_223[166] + this.field_223[164],
                            0,
                            v11 + 2,
                            1,
                            true,
                            true
                        );
                        break;
                    case 3:
                        if (aj < 3) {
                            this.a(
                                p1,
                                this.field_223[12 + aj] + this.field_223[166] + this.field_223[161],
                                0,
                                v11 + 2,
                                1,
                                true,
                                true
                            );
                        } else if (aj < 6) {
                            this.a(
                                p1,
                                this.field_223[15 + aj - 3] + this.field_223[166] + this.field_223[161],
                                0,
                                v11 + 2,
                                1,
                                true,
                                true
                            );
                        } else {
                            this.a(
                                p1,
                                this.field_223[24 + aj - 3 - 3] + this.field_223[166] + this.field_223[152],
                                0,
                                v11 + 2,
                                1,
                                true,
                                true
                            );
                        }
                        break;
                    default:
                        break;
                }
            }
        }

        this.a(p1, this.field_223[84 + p2], 0);
    }

    // $SF: renamed from: b
    private boolean method_45(int p1) {
        return this.field_148.f[p1] != 0;
    }

    private void aB() {
        field_97 = 0;
        for (int v1 = 0; v1 < 10; v1++) {
            this.field_148.d[v1] = 0;
        }
    }

    private void f(int p1, int p2) {
        int v3;
        for (v3 = 0; true; v3++) {
            if (v3 >= 10) {
                return;
            }
            if (this.field_148.d[v3] == p1 && v3 < 9) {
                break;
            }
        }

        this.field_148.d[v3 + 1] = (byte) p2;
        for (int v4 = v3 + 2; v4 < 10; v4++) {
            this.field_148.d[v4] = 0;
        }
    }

    // $SF: renamed from: c
    private boolean method_46(int p1) {
        for (int v2 = 0; v2 < 10; v2++) {
            if (this.field_148.d[v2] == p1) {
                return true;
            }
        }

        return false;
    }

    private void aC() {
        System.gc();
        ao = 0;
        ap = 0;
        aq = 0;

        if (this.method_10() != 5) {
            ar = 0;
            as = 0;
            at = 0;
            field_52.a(20060129);
            field_52.a(this.field_148.c & 0xff, "DMCData");
        } else {
            ar = 1;
        }

        this.a(1, 9);
    }

    private void aD() {
        this.a(1, 0);
    }

    private void aE() {
        this.a(1, 9);
    }

    private void aF() {
        try {
            this.field_226 = Image.createImage("/advert.png");
        } catch (Exception e2) {
        }
    }

    private void aG() {
        this.a(0, 0);
    }

    private void aH() {
        int v1 = field_51.method_8();
        field_51.method_9();
        int v2 = 3;
        if (ar != 0) {
            v2++;
        }
        if (field_52.method_6() != 0) {
            return;
        }

        switch (ao) {
            case 0:
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;

                    switch (ap) {
                        case 0:
                            this.g(ap + 1, field_104 ? 0 : 1);
                            this.a(0, 9);
                            return;
                        case 1:
                            this.g(ap + 1, 0);
                            this.a(1, 7);
                            return;
                        case 2:
                            if (ar == 0) {
                                this.g(ap + 1, 0);
                                ap = this.field_145 ? 0 : 1;
                            } else {
                                this.g(8, 0);
                            }

                            this.a(1, 9);
                            return;
                        case 3:
                            if (ar != 0) {
                                this.a(1, 9);
                                this.g(9, 0);
                            }
                        default:
                            return;
                    }
                }

                if ((v1 & 0x1000) != 0) {
                    ap--;
                    int v6 = ap;
                    if (ar != 0) {
                    }
                    ap = v6 + v2;
                    int v10 = ap;
                    if (ar != 0) {
                    }
                    ap = v10 % v2;
                } else if ((v1 & 0x8000) != 0) {
                    ap++;
                    int v8 = ap;
                    if (ar != 0) {
                    }
                    ap = v8 % v2;
                }

                return;
            case 1:
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;
                    this.g(0, 0);
                    this.a(1, 9);
                }

                if ((v1 & 0x1000) != 0) {
                    ap--;
                    ap += 2;
                    ap %= 2;
                    field_104 = ap == 0;
                } else if ((v1 & 0x8000) != 0) {
                    ap++;
                    ap %= 2;
                    field_104 = ap == 0;
                }

                return;
            case 2:
                if (v1 == 1
                        || v1 == 2
                        || v1 == 4
                        || v1 == 8
                        || v1 == 16
                        || v1 == 32
                        || v1 == 64
                        || v1 == 128
                        || v1 == 256
                        || v1 == 512
                        || v1 == 1024
                        || v1 == 2048
                        || v1 == 65536) {
                    int v4 = 0;
                    for (int v5 = 0; v5 < 17; v5++) {
                        if (((D[ap] >> v5) & 1) != 0) {
                            v4++;
                        }
                    }

                    if (v4 >= 2) {
                        D[ap] = 0;
                    }

                    for (int v9 = 0; v9 < 5; v9++) {
                        if ((v1 & D[v9]) != 0) {
                            D[v9] &= ~v1;
                        }
                    }

                    D[ap] |= v1;
                } else if ((v1 & 0x1000) != 0) {
                    ap--;
                    ap += 5;
                    ap %= 5;
                } else if ((v1 & 0x8000) != 0) {
                    ap++;
                    ap %= 5;
                }

                return;
            case 3:
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;
                    if (ap == 0) {
                        this.field_146 = true;
                    } else {
                        this.field_146 = false;
                    }
                    this.g(4, 1);
                } else if ((v1 & 0x1000) != 0) {
                    ap--;
                    ap += 2;
                    ap %= 2;
                } else if ((v1 & 0x8000) != 0) {
                    ap++;
                    ap %= 2;
                }

                return;
            case 4:
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;

                    if (ap == 0) {
                        this.a(0, 0);
                        this.field_218 = false;
                        this.field_145 = this.field_146;
                        this.n();
                        this.g(5, 0);
                    } else {
                        this.g(0, 0);
                    }
                } else if ((v1 & 0x1000) != 0) {
                    ap--;
                    ap += 2;
                    ap %= 2;
                } else if ((v1 & 0x8000) != 0) {
                    ap++;
                    ap %= 2;
                }

                return;
            case 5:
                if (!this.field_218) {
                    return;
                }
                this.C();
                this.g(0, 0);
                this.a(1, 9);
                return;
            case 8:
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;

                    if (ap == 0) {
                        this.b(8);

                        if (this.method_47()) {
                            this.n();
                            ao = 13;
                        } else if (field_101 == -1) {
                            this.a(3);
                        } else {
                            this.a(4);
                        }

                        this.a(0, 0);
                    } else {
                        this.g(0, 2);
                    }
                } else if ((v1 & 0x1000) != 0) {
                    ap--;
                    ap += 2;
                    ap %= 2;
                } else if ((v1 & 0x8000) != 0) {
                    ap++;
                    ap %= 2;
                }

                return;
            case 9:
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;

                    if (ap == 0) {
                        if (this.method_47()) {
                            this.b(2);
                            this.n();
                            ao = 13;
                        } else {
                            this.a(2);
                        }

                        this.a(0, 9);
                    } else {
                        this.g(0, 3);
                    }
                } else if ((v1 & 0x1000) != 0) {
                    ap--;
                    ap += 2;
                    ap %= 2;
                } else if ((v1 & 0x8000) != 0) {
                    ap++;
                    ap %= 2;
                }

                return;
            case 10:
                field_100 = 0;
                field_98 = 0;
                this.d(false);
                field_78.a[4] = 0;
                N = 1;
                ao++;
                return;
            case 11:
                if (this.method_47()) {
                    this.n();
                    ao = 13;
                    this.a(0, 0);
                } else if (this.method_10() == 8) {
                    this.a(2);
                } else if (this.method_10() == 5) {
                    field_55 = field_56;
                    this.c(8);
                    if (field_55 == 3) {
                        this.a(2, 11);
                    } else {
                        this.a(2, 3);
                    }
                }

                return;
            case 12:
                if (this.method_12() == 8) {
                    if (field_101 == -1) {
                        this.a(3);
                    } else {
                        this.a(4);
                    }
                } else if (this.method_12() == 2) {
                    this.b(0);
                    this.a(2);
                } else if (this.method_10() == 8) {
                    this.a(2);
                } else if (this.method_10() == 5) {
                    field_55 = field_56;
                    this.c(8);
                    if (field_55 == 3) {
                        this.a(2, 9);
                    } else {
                        this.a(2, 3);
                    }
                }

                return;
            case 13:
                this.a(false);
                ao = 12;
            default:
                return;
        }
    }

    private void aI() {
        int v1 = field_51.method_8();
        field_51.method_9();

        if ((v1 & 0x1000) != 0) {
            this.field_217 -= 13;
        } else if ((v1 & 0x8000) != 0) {
            this.field_217 += 13;
        }
    }

    private void aJ() {
        int v1 = field_51.method_8();
        field_51.method_9();

        if ((v1 & 0x10000) != 0 || this.field_147) {
            this.field_147 = false;

            switch (aN) {
                case 0:
                    this.a(14, true);
                    return;
                case 1:
                    aM = 1;
                    this.a(1, 0);
                    this.g(14, 0);
                default:
                    return;
            }
        }

        if ((v1 & 0x1000) != 0) {
            aN--;
            aN += aN == 1 ? 2 : 2;
            aN %= aN == 1 ? 2 : 2;
        } else if ((v1 & 0x8000) != 0) {
            aN++;
            aN %= aN == 1 ? 2 : 2;
        }
    }

    private void aK() {
        if (this.field_227) {
            try {
                Thread.sleep(5000L);
            } catch (Exception e2) {
            }

            this.a();
        }
    }

    private void v(Graphics p1) {
        try {
            String[] v2 = new String[] {
                "", this.field_223[182], this.field_223[183], this.field_223[180], this.field_223[181], "", "", "",
                this.field_223[184], this.field_223[185], "", "", "", "", ""
            };
            String[][] v3 = new String[][] { { this.field_223[116], this.field_223[100], this.field_223[141] }, null };
            String[] v4 = new String[] { this.field_223[116], this.field_223[100], this.field_223[113], null };

            v4[3] = (field_101 == -1 ? this.field_223[101] : this.field_223[88])
                + this.field_223[166]
                + this.field_223[93];
            v3[1] = v4;

            String[] v5 = new String[] { "", "" };
            String[][] v6 = new String[][] { { this.field_223[187] }, { this.field_223[188] }, null, null };
            String[] v7 = new String[1];

            v7[0] = ar == 0 ? this.field_223[177] : this.field_223[191];
            v6[2] = v7;
            String[] v8 = new String[1];
            v8[0] = ar == 0 ? this.field_223[265] : this.field_223[192];
            v6[3] = v8;

            String[][] v9 = new String[][] {
                new String[0],
                { this.field_223[187] },
                { this.field_223[193], this.field_223[194] },
                { this.field_223[178] },
                { this.field_223[179] },
                new String[0],
                { " " },
                { " ", "DMCData ", " ", " " },
                { this.field_223[191], this.field_223[195] },
                { this.field_223[192], this.field_223[195] },
                new String[0],
                new String[0],
                new String[0],
                new String[0],
                new String[0]
            };
            String[] v10 = new String[] { this.field_223[196], this.field_223[197], this.field_223[198], this.field_223[199], this.field_223[200] };
            String[] v11 = new String[] { this.field_223[201], this.field_223[202] };
            String[] v12 = new String[] { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "*", "#", "^", "<", ">", "v", "OK" };
            String[] v13 = new String[] { this.field_223[146], this.field_223[147] };
            String[] v14 = new String[] { this.field_223[142], this.field_223[143] };

            this.c(p1);
            this.a(p1, v2[ao], 0, 48, 1, true, true);
            if (ao == 0 || ao == 11) {
                this.a(p1, v6[ap], 22 * (9 + (ar == 1 ? 0 : 0)), 18, 1, true, 0);
            }
            if (v9[ao].length > 0) {
                this.a(p1, v9[ao], 22 * (9 + (ao == 2 ? 1 : 0)), 18, 1, true, 0);
            }

            switch (ao) {
                case 0:
                case 11:
                    this.d(p1, 22 * (4 + ap));

                    for (int v15 = 0; v15 < v3[ar].length; v15++) {
                        boolean v21 = ap == v15;
                        this.a(p1, v3[ar][v15], 0, 22 * (4 + v15), 1, v21, v21);
                    }
                    break;
                case 1:
                    this.d(p1, 22 * (4 + ap));

                    for (int v16 = 0; v16 < v11.length; v16++) {
                        boolean v22 = ap == v16;
                        this.a(p1, v11[v16], 0, 22 * (4 + v16), 1, v22, v22);
                    }
                    break;
                case 2:
                    this.d(p1, 22 * (4 + ap));

                    for (int v17 = 0; v17 < v10.length; v17++) {
                        boolean v23 = ap == v17;
                        this.a(p1, v10[v17], 38, 22 * (4 + v17), 0, v23, v23);
                        int v27 = -1;
                        for (int v28 = 0; v28 < 17; v28++) {
                            if (((D[v17] >> v28) & 1) != 0) {
                                this.a(p1, v12[v28], 165, 22 * (4 + v17), 0, v23, v23);
                                v27 = v28;
                                break;
                            }
                        }

                        for (int v30 = 16; v30 >= 0; v30--) {
                            if (((D[v17] >> v30) & 1) == 0) {
                                continue;
                            }
                            if (v30 == v27) {
                                break;
                            }
                            this.a(p1, v12[v30], 199, 22 * (4 + v17), 0, v23, v23);
                            break;
                        }

                        if (v27 == -1) {
                            this.a(p1, this.field_223[170], 165, 22 * (4 + v17), 0, v23, v23);
                        }
                    }
                    break;
                case 3:
                    this.d(p1, 22 * (4 + ap));

                    for (int v18 = 0; v18 < v14.length; v18++) {
                        boolean v24 = ap == v18;
                        this.a(p1, v14[v18], 0, 22 * (4 + v18), 1, v24, v24);
                    }
                    break;
                case 4:
                    this.d(p1, 22 * (4 + ap));

                    for (int v19 = 0; v19 < v13.length; v19++) {
                        boolean v25 = ap == v19;
                        this.a(p1, v13[v19], 0, 22 * (4 + v19), 1, v25, v25);
                    }
                    break;
                case 5:
                    this.b(p1, 0, 1, 3);
                    this.field_218 = true;
                    break;
                case 8:
                case 9:
                    this.d(p1, 22 * (4 + ap));

                    for (int v20 = 0; v20 < v13.length; v20++) {
                        boolean v26 = ap == v20;
                        this.a(p1, v13[v20], 0, 22 * (4 + v20), 1, v26, v26);
                    }
                    break;
                case 10:
                    this.b(p1, 0, 1, 0);
                    break;
                case 13:
                    this.b(p1, 0, 1, 3);
                    break;
                case 12:
                    this.b(p1, 1, 1, 3);
                    break;
                default:
                    break;
            }

            if (ao <= 9 || ao == 11) {
                this.a(p1, this.field_223[111], 0);
            }
        } catch (Exception e2) {
        }
    }

    private void w(Graphics p1) {
        this.c(p1);
        this.a(p1, this.field_223[144], 0);
        this.a(p1, new String[] { this.field_223[176] }, 37, 17, 14, 4);
    }

    private void x(Graphics p1) {
        switch (aM) {
            case 0:
                this.c(p1);
                this.a(p1, this.field_223[96], 0);
                String[] v2 = new String[] { this.field_223[144], this.field_223[145] };
                this.d(p1, 22 * (4 + aN));

                for (int v3 = 0; v3 < v2.length; v3++) {
                    boolean v4 = aN == v3;
                    this.a(p1, v2[v3], 0, 22 * (4 + v3), 1, v4, v4);
                }

                return;
            case 1:
                this.z(p1);
            default:
                return;
        }
    }

    private void y(Graphics p1) {
        this.c(p1);
        this.a(p1, this.field_223[2], 0);
        this.a(p1, new String[] { "Go to the video games section of the portal" }, 37, 17, 14, 4);
    }

    private void z(Graphics p1) {
        this.c(p1);
        this.a(p1, this.field_223[145], 0);
        this.a(p1, this.field_219, 37, 17, 14, 4);
    }

    private void aL() {
        this.field_219 = new String[6];
        this.field_219[0] = DevilMayCry_J.a.getAppProperty("MIDlet-Name");
        this.field_219[1] = this.field_223[261] + " " + DevilMayCry_J.a.getAppProperty("MIDlet-Version");
        this.field_219[2] = this.field_223[262];
        this.field_219[3] = " ";
        this.field_219[4] = this.field_223[263];
        this.field_219[5] = this.field_223[264];
    }

    private void d(int p1, Displayable p2) {
        if (p1 == 1) {
            if (field_52.method_6() != 0) {
                if (field_52.method_6() != 1) {
                    this.g(0, 2);
                } else {
                    this.a(0, 9);
                }
                field_52.method_5();
                return;
            }

            if (ao == 0) {
                this.g(11, ap);
            } else {
                if (ao == 2) {
                    this.a(1, 9);
                } else {
                    this.a(1, 9);
                }
                ao = 0;
                ap = aq;
                this.c(0);
            }
        }

        if (p1 == 7 && ao == 2) {
            D[0] = 640;
            D[1] = 65600;
            D[2] = 3072;
            D[3] = 10;
            D[4] = 1;
            this.c(0);
        }
    }

    private void e(int p1, Displayable p2) {
        if (p1 == 1) {
            this.a(16);
        }
    }

    private void f(int p1, Displayable p2) {
        if (p1 == 1) {
            switch (aM) {
                case 0:
                    ac = 3;
                    this.a(2, true);
                    break;
                case 1:
                    aM = 0;
                    this.a(16, true);
                    break;
                default:
                    break;
            }
        }

        if (p1 == 9) {
            switch (aN) {
                case 0:
                    this.a(14, true);
                    return;
                case 1:
                    aM = 1;
                    this.a(1, 0);
                    this.g(14, 0);
                default:
                    return;
            }
        }
    }

    private void g(int p1, int p2) {
        aq = ap;
        ao = p1;
        ap = p2;
        this.c(0);
    }

    // $SF: renamed from: d
    private boolean method_47() {
        boolean v1 = false;
        if (this.field_148.b != (field_104 ? 0 : 1)) {
            v1 = true;
        }

        if (D != null) {
            for (int v6 = 0; v6 < 5; v6++) {
                if (this.field_148.field_18[v6] != D[v6]) {
                    v1 = true;
                }
            }

            return v1;
        }

        return v1;
    }

    private void aM() {
        System.gc();

        try {
            Thread.sleep(10L);
        } catch (Exception e2) {
        }

        if (field_101 < 0) {
            field_101 = 0;
        }
        av = 0;
        aw = field_101;
        ax = field_101;
        an = -1;

        if (this.method_11() == 2) {
            aw = 0;
            ax = 0;
            this.x(aw + 50);
            this.a(1, 9);
        } else if (this.method_12() == 8) {
            this.b(0);
            av = 1;
            aw = 4;
            this.c(7);
            this.a(1, 9);
        } else {
            if (field_101 != 2) {
                av = 5;
            } else {
                av = 9;
                this.q(7);
            }

            this.c(6);
            this.a(0, 10);
        }
    }

    private void aN() {
        field_90 = null;
        this.a(0, 0);
    }

    private void aO() {
        if (av == 9 && field_90 == null) {
            this.a(12);
            return;
        }

        int v1 = field_51.method_8();
        field_51.method_9();

        switch (av) {
            case 0:
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;
                    this.j();
                    field_101 = aw;
                    field_96 = field_101 + 50;
                    this.h(1, 4);
                    this.x(field_96);
                    this.c(7);
                } else if ((v1 & 0x1000) != 0) {
                    int v2 = -1;
                    for (int v4 = aw - 1; v4 >= 0; v4--) {
                        if (this.field_148.field_22[v4] > 0) {
                            v2 = v4;
                            break;
                        }
                    }

                    if (v2 < 0) {
                        for (int v12 = 2; v12 >= aw + 1; v12--) {
                            if (this.field_148.field_22[v12] > 0) {
                                v2 = v12;
                                break;
                            }
                        }
                    }

                    if (v2 >= 0) {
                        aw = v2;
                    }
                } else if ((v1 & 0x8000) != 0) {
                    int v5 = -1;
                    for (int v7 = aw + 1; v7 < 3; v7++) {
                        if (this.field_148.field_22[v7] > 0) {
                            v5 = v7;
                            break;
                        }
                    }

                    if (v5 < 0) {
                        for (int v13 = 0; v13 < aw - 1; v13++) {
                            if (this.field_148.field_22[v13] > 0) {
                                v5 = v13;
                                break;
                            }
                        }
                    }

                    if (v5 >= 0) {
                        aw = v5;
                    }
                }

                return;
            case 1:
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;

                    switch (aw) {
                        case 0:
                            this.h(2, ax);
                            this.a(1, 8);
                            return;
                        case 1:
                            this.h(3, ax);
                            this.a(1, 8);
                            return;
                        case 2:
                            this.h(4, ax);
                            return;
                        case 4:
                            this.a(7);
                        default:
                            return;
                    }
                }

                if ((v1 & 0x1000) != 0) {
                    aw--;
                    aw += 5;
                    aw %= 5;
                    if (aw == 3) {
                        aw--;
                    }
                } else if ((v1 & 0x8000) != 0) {
                    aw++;
                    aw %= 5;
                    if (aw == 3) {
                        aw++;
                    }
                }

                return;
            case 5:
                if ((v1 & 0x10000) == 0 && !this.field_147) {
                    return;
                }
                this.field_147 = false;

                if (this.field_148.field_23[field_101] < field_78.a[5]) {
                    av = 8;
                    this.a(0, 0);
                } else {
                    av = 6;
                    this.a(0, 9);
                }

                aw = 0;
                return;
            case 6:
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;

                    switch (aw) {
                        case 0:
                            av = 1;
                            aw = 4;
                            ax = 0;
                            this.c(0);
                            this.c(7);
                            this.a(1, 9);
                            return;
                        case 1:
                            this.a(2, true);
                            this.j();
                        default:
                            return;
                    }
                }

                if ((v1 & 0x1000) != 0) {
                    aw--;
                    aw += 2;
                    aw %= 2;
                } else if ((v1 & 0x8000) != 0) {
                    aw++;
                    aw %= 2;
                }

                return;
            case 2:
            case 3:
            case 4:
                this.E(av - 2);
                return;
            case 7:
                av = 6;
                aw = 0;
                return;
            case 8:
                this.field_148.field_26 = 1;
                this.field_148.field_23[field_101] = field_78.a[5];
                this.a(false);
                av = 7;
                return;
            case 9:
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;
                    this.h(5, 0);
                }
            default:
                return;
        }
    }

    private void A(Graphics p1) {
        try {
            String[] v2 = new String[] {
                this.field_223[88], this.field_223[115], this.field_223[84], this.field_223[85], this.field_223[86],
                this.field_223[114], this.field_223[114], "", "", this.field_223[114]
            };
            String[][] v3 = new String[10][];
            String[] v4 = new String[3];

            v4[0] = this.field_148.field_22[0] == 0 ? "???? ???" : this.field_223[26];
            v4[1] = this.field_148.field_22[1] == 0 ? "????? ????" : this.field_223[27];
            v4[2] = this.field_148.field_22[2] == 0 ? "?????? ??????" : this.field_223[28];
            v3[0] = v4;
            v3[1] = new String[] { this.field_223[83], this.field_223[95], this.field_223[118], "", this.field_223[89] };
            v3[2] = new String[0];
            v3[3] = new String[0];
            v3[4] = new String[0];
            v3[5] = new String[0];
            v3[6] = new String[] { this.field_223[113], this.field_223[93] };
            v3[7] = new String[0];
            v3[8] = new String[0];
            v3[9] = new String[0];
            String[] v5 = new String[] { this.field_223[146], this.field_223[147] };
            this.c(p1);

            switch (av) {
                case 6:
                    this.a(p1, new String[] { this.field_223[165] }, 202, 6, 1, true, 0);
                    this.d(p1, 18 * (15 + aw) - 4);
                case 5:
                    this.a(p1, this.field_223[114], 40, 108, 0, false, true);
                    this.a(p1, this.field_223[97], 40, 144, 0, false, true);

                    int v6 = field_78.a[5];
                    int v7 = this.field_148.field_23[field_101];

                    switch (field_101) {
                        case 0:
                        case 1:
                            this.a(p1, "" + v6, 180 - a.a("" + v6), 108, 0, false, true);
                            this.a(p1, "" + v7, 180 - a.a("" + v6), 144, 0, false, true);
                            this.a(77, 180 - a.a("" + v6) - this.field_176[77][2] - 6, 106);
                            this.a(77, 180 - a.a("" + v6) - this.field_176[77][2] - 6, 142);
                            break;
                        case 2:
                            this.a(p1, "" + v6, 150 - a.a("" + v6), 108, 0, false, true);
                            this.a(p1, "" + v7, 150 - a.a("" + v6), 144, 0, false, true);
                            break;
                        default:
                            break;
                    }

                    if (this.field_148.field_23[field_101] < field_78.a[5] && field_91 % 15 < 10) {
                        this.b(p1, this.field_223[110], 0, 182, 0);
                    }

                    for (int v10 = 0; v10 < v3[av].length; v10++) {
                        boolean v15 = aw == v10;
                        this.a(p1, v3[av][v10], 0, 18 * (15 + v10) - 4, 1, v15, v15);
                    }
                    break;
                case 0:
                    if (v3[av].length > 0) {
                        this.d(p1, 50 + 22 * aw);
                    }

                    for (int v8 = 0; v8 < v3[av].length; v8++) {
                        boolean v13 = aw == v8;
                        this.a(p1, v3[av][v8], 0, 50 + 22 * v8, 1, v13, v13);
                    }

                    this.a(p1, this.field_223[97], 6, 18 * 7, 0, false, true);
                    p1.setColor(0xB2B2B2);
                    p1.drawLine(1, 122, 120, 122);
                    p1.drawLine(1, 144, 120, 144);

                    String v11 = "" + this.field_148.field_23[aw];
                    a v12 = this.field_159;

                    this.a(p1, v11, 6 + a.a(this.field_223[97]) + 10, 18 * 7, 0, false, true);
                    this.a(p1, new String[] { this.field_223[211 + aw] }, 150, 18, 4, true, 8);
                    break;
                case 1:
                    if (v3[av].length > 0) {
                        this.d(p1, 50 + 22 * aw);
                    }

                    for (int v9 = 0; v9 < v3[av].length; v9++) {
                        boolean v14 = aw == v9;
                        this.a(p1, v3[av][v9], 0, 50 + 22 * v9, 1, v14, v14);
                    }

                    this.a(
                        p1,
                        new String[] {
                            this.field_223[83]
                                + this.field_223[168]
                                + this.field_223[12 + A[1]]
                                + this.field_223[166]
                                + this.field_223[148]
                                + (B[1] + 1),
                            this.field_223[95]
                                + this.field_223[168]
                                + this.field_223[15 + A[2]]
                                + this.field_223[166]
                                + this.field_223[148]
                                + (B[2] + 1),
                            this.field_223[118]
                                + this.field_223[168]
                                + this.field_223[24 + A[0]]
                                + this.field_223[166]
                                + this.field_223[148]
                                + (B[0] + 1)
                        },
                        205,
                        18,
                        4,
                        true,
                        0
                    );
                    break;
                case 2:
                case 3:
                case 4:
                    this.e(p1, av - 2);
                    break;
                case 8:
                    this.b(p1, 0, 1, 3);
                    break;
                case 7:
                    this.b(p1, 1, 1, 3);
                    break;
                case 9:
                    this.a(p1, 1);
                    p1.setColor(0xFFFFFF);
                    p1.drawLine(8, 180, this.getWidth() - 8, 180);
                    this.a(
                        p1,
                        this.field_223[125] + this.field_223[168] + field_78.a[4],
                        8,
                        18 * 10 + 6,
                        0,
                        true,
                        true
                    );
                    this.a(
                        p1,
                        this.field_223[121] + this.field_223[168] + field_78.a[1],
                        8,
                        18 * 11 + 6,
                        0,
                        true,
                        true
                    );
                    this.a(
                        p1,
                        this.field_223[123] + this.field_223[168] + field_78.a[3],
                        8,
                        18 * 12 + 6,
                        0,
                        true,
                        true
                    );
                    p1.drawLine(8, 242, this.getWidth() - 8, 242);
                    this.a(
                        p1,
                        this.field_223[120],
                        this.getWidth() - 8 - a.a(this.field_223[120]),
                        18 * 14,
                        0,
                        true,
                        true
                    );
                    this.a(
                        p1,
                        "" + field_78.a[5],
                        this.getWidth() - 8 - a.a("" + field_78.a[5]),
                        18 * 15,
                        0,
                        true,
                        true
                    );
                    p1.drawLine(8, 290, this.getWidth() - 8, 290);
                    break;
                default:
                    break;
            }

            this.n(field_107);
            field_107.flush();
            if (an < 0) {
                this.a(p1, v2[av], 0);
            }
        } catch (Exception e2) {
        }
    }

    private void g(int p1, Displayable p2) {
        if (p1 == 1) {
            if (an >= 0) {
                an = -1;
                am = -1;
                this.a(1, 8);
                this.c(0);
            } else if (am == 0) {
                am = -1;
            } else if (av == 0) {
                this.a(2, true);
            } else if (av == 1) {
                this.h(0, field_101);
                this.c(6);
            } else if (av == 2 || av == 3 || av == 4) {
                A[0] = this.field_148.e[0];
                A[1] = this.field_148.e[1];
                A[2] = this.field_148.e[2];
                B[1] = this.field_148.k[A[1]];
                B[2] = this.field_148.l[A[2]];
                B[0] = this.field_148.m[A[0]];
                ak = -1;
                am = -1;
                this.h(1, ax);
                this.a(1, 9);
            }
        } else if (p1 == 8) {
            this.c(0);
            field_90 = null;
            an = 0;
            this.a(1, 0);
        }
    }

    private void h(int p1, int p2) {
        ax = aw;
        av = p1;
        aw = p2;
        this.c(0);
    }

    private void aP() {
        field_140 = new int[8];
        field_140[0] = 0;
        field_140[1] = 0;
        field_140[2] = 0;
        field_140[3] = 0;
        field_140[4] = 0;
        field_140[5] = 0;
        field_140[6] = 0;
        field_140[7] = 0;
        field_141 = "";
        ay = 0;
        az = 0;
        field_52.a(20060129);
        field_52.a(this.field_148.c & 0xff, "DMCData");

        if (!field_52.b("")) {
            this.field_148.field_27 = -1;
            this.a(false);
        }

        if (this.field_148.field_27 >= 0) {
            ay = 10;
            az = 0;
        }

        this.F(-1);
        this.a(0, 0);
    }

    private void aQ() {
        field_140 = null;
        c = false;
    }

    private void aR() {
        int v1 = field_51.method_8();
        field_51.method_9();
        if (field_52.method_6() != 0) {
            return;
        }

        switch (ay) {
            case 0:
                this.a(6);
                return;
            case 1:
            case 4:
                if ((v1 & 0x10000) != 0) {
                    switch (az) {
                        case 0:
                            ay = 5;
                            return;
                        case 1:
                            if (ay == 1) {
                                DevilMayCry_J.a.destroyApp(false);
                                DevilMayCry_J.a.notifyDestroyed();
                            } else if (ay == 4) {
                                ay = 1;
                                az = 0;
                            }
                        default:
                            return;
                    }
                }

                if ((v1 & 0x1000) != 0) {
                    az = 0;
                } else if ((v1 & 0x8000) != 0) {
                    az = 1;
                }

                return;
            case 5:
                field_52.a((this.field_148.c & 0xff) != 0 ? 1 : 0, "DMCData");

                if (field_52.b("")) {
                    ay = 6;
                    az = 0;
                } else {
                    field_52.a();

                    if (field_52.method_6() != 0) {
                        if (field_52.method_6() == 4 || field_52.method_6() == 7 || field_52.method_6() == 8) {
                            this.a(5, 0);
                        } else {
                            this.a(1, 0);
                        }
                    }
                }

                return;
            case 6:
                c = false;

                if (this.method_52(-1, true)) {
                    if (field_140[4] > 0) {
                        ay = 2;
                    }
                } else if (field_140[5] >= field_140[6]) {
                    ay = 8;
                    this.a(6);
                }

                return;
            case 7:
                if (c) {
                    c = false;
                } else {
                    c = false;

                    if (this.method_52(-1, true)) {
                        if (field_140[4] > 0) {
                            ay = 2;
                        }
                    } else if (field_140[5] >= field_140[6]) {
                        ay = 8;
                    }
                }

                return;
            case 2:
                if (this.method_48(-1) == -1) {
                    if (this.field_220 != null) {
                        this.field_220.close();
                        this.field_220 = null;
                    }

                    ay = 4;
                    az = 0;
                    this.a(0, 0);
                } else {
                    ay = 3;
                }

                return;
            case 3:
                if (!this.method_49()) {
                    ay = 4;
                    az = 0;
                    this.a(0, 0);
                } else if (field_52.method_6() != 0) {
                    if (field_52.method_6() == 4 || field_52.method_6() == 7 || field_52.method_6() == 8) {
                        this.a(5, 0);
                    } else {
                        this.a(1, 0);
                    }
                } else {
                    if (this.field_220 != null) {
                        this.field_220.close();
                        this.field_220 = null;
                    }

                    field_140[0]++;
                    field_140[5]++;
                    ay = 7;
                }

                return;
            case 8:
                ay = 9;
                return;
            case 9:
                this.a(false);
                this.a(6);
                return;
            case 10:
                if ((v1 & 0x10000) != 0) {
                    switch (az) {
                        case 0:
                            ay = 11;
                            return;
                        case 1:
                            az = 0;
                        default:
                            return;
                    }
                }

                if ((v1 & 0x1000) != 0) {
                    az = 0;
                } else if ((v1 & 0x8000) != 0) {
                    az = 1;
                }

                return;
            case 11:
                int v2 = 0;
                boolean v3 = false;
                int v4 = 0;

                for (; v2 < this.field_221.length; v2++) {
                    int v5 = 0;
                    while (v5 < this.field_221[v2].length) {
                        if (this.field_148.field_27 != v4) {
                            v5++;
                            v4++;
                            continue;
                        }

                        if (field_52.b(this.field_221[v2][v5])) {
                            field_52.a(this.field_221[v2][v5]);
                        }

                        if (field_52.method_6() != 0) {
                            ay = 10;
                            az = 0;
                            this.a(1, 0);
                        } else {
                            this.field_148.field_27 = -1;
                            this.a(false);
                            ay = 0;
                        }

                        v3 = true;
                        break;
                    }

                    if (v3) {
                        break;
                    }
                }
            default:
                return;
        }
    }

    private void B(Graphics p1) {
        p1.setColor(0x000000);
        p1.fillRect(0, 0, this.getWidth(), this.getHeight());
    }

    private void h(int p1, Displayable p2) {
        if (p1 == 5) {
            DevilMayCry_J.a.destroyApp(false);
            DevilMayCry_J.a.notifyDestroyed();
        }

        if (p1 == 1) {
            if (field_52.method_6() != 0) {
                if (field_52.method_6() == 9) {
                    this.a(13);
                }
                field_52.method_5();
                c = false;
                this.a(0, 0);
            } else if (ay == 0) {
                this.a(6);
            }
        }
    }

    // $SF: renamed from: e
    private int method_48(int p1) {
        System.gc();

        try {
            Thread.sleep(10L);
        } catch (Exception e3) {
        }

        byte[] v2 = this.a(field_141);
        if (v2 != null) {
            try {
                if (this.field_220 != null) {
                    this.field_220.close();
                    this.field_220 = null;
                }

                this.field_220 = new b(v2);
            } catch (Exception e4) {
                try {
                } finally {
                    if (v2 == null) {
                    }
                }
            } catch (Throwable e2) {
                if (v2 == null) {
                }
                throw $sf$rethrow0(e2);
            }

            return 0;
        }

        if (this.field_220 != null) {
            this.field_220.close();
            this.field_220 = null;
        }

        return -1;
    }

    // $SF: renamed from: e
    private boolean method_49() {
        boolean v1 = true;
        InputStream v2 = null;
        ByteArrayOutputStream v3 = null;
        byte[] v4 = null;

        label0: {
            label1: {
                label2: {
                    label3: {
                        label4: {
                            try {
                                String[] v9 = this.field_220.a();
                                int v10 = v9.length;
                                int v14 = 0;

                                while (true) {
                                    if (v14 < v10) {
                                        this.field_220.a(v9[v14]);
                                        v2 = this.field_220.method_2(v9[v14]);
                                        byte[] v17 = new byte[256];
                                        v3 = new ByteArrayOutputStream();

                                        while (true) {
                                            int v19 = v2.read(v17);
                                            if (v19 == -1) {
                                                break;
                                            }
                                            v3.write(v17, 0, v19);
                                            if (!c) {
                                                continue;
                                            }

                                            try {
                                                v2.close();
                                                v2 = null;
                                            } catch (Exception e8) {
                                            }

                                            if (v3 != null) {
                                                try {
                                                    v3.close();
                                                    v3 = null;
                                                } catch (Exception e9) {
                                                }
                                            }

                                            if (v4 == null) {
                                            }

                                            if (this.field_220 != null) {
                                                this.field_220.close();
                                                this.field_220 = null;
                                            }

                                            if (v2 == null) {
                                                break label3;
                                            }
                                            break label4;
                                        }

                                        v2.close();
                                        v2 = null;
                                        v4 = v3.toByteArray();
                                        v3.close();
                                        v3 = null;
                                        if (!field_52.a(v9[v14], v4)) {
                                            break;
                                        }
                                        v4 = null;
                                        v14++;
                                        continue;
                                    }

                                    if (v2 == null) {
                                        break label1;
                                    }
                                    break label2;
                                }

                                if (field_52.method_6() != 1) {
                                    boolean v23 = false;
                                    int v24 = 0;

                                    for (int v25 = 0; v25 < this.field_221.length; v25++) {
                                        for (int v32 = 0; v32 < this.field_221[v25].length; v32++) {
                                            if (v9[v14].equals(this.field_221[v25][v32])) {
                                                this.field_148.field_27 = (byte) v24;
                                                v23 = true;
                                                break;
                                            }

                                            v24++;
                                        }

                                        if (v23) {
                                            break;
                                        }
                                    }

                                    this.a(false);
                                }

                                return v1;
                            } catch (Exception e3) {
                                v1 = false;

                                try {
                                    break label0;
                                } finally {
                                    if (v2 != null) {
                                        try {
                                            v2.close();
                                        } catch (Exception e4) {
                                        }
                                    }

                                    if (v3 != null) {
                                        try {
                                            v3.close();
                                        } catch (Exception e5) {
                                        }
                                    }

                                    if (v4 == null) {
                                    }
                                }
                            } catch (Throwable e2) {
                                if (v2 != null) {
                                    try {
                                        v2.close();
                                    } catch (Exception e6) {
                                    }
                                }

                                if (v3 != null) {
                                    try {
                                        v3.close();
                                    } catch (Exception e7) {
                                    }
                                }

                                if (v4 == null) {
                                }
                                throw $sf$rethrow0(e2);
                            }
                        }

                        try {
                            v2.close();
                        } catch (Exception e10) {
                        }
                    }

                    try {
                        if (v3 != null) {
                            v3.close();
                        }
                    } catch (Exception e11) {
                    }

                    if (v4 == null) {
                    }
                    return false;
                }

                try {
                    v2.close();
                } catch (Exception e12) {
                }
            }

            if (v3 != null) {
                try {
                    v3.close();
                } catch (Exception e13) {
                }
            }

            if (v4 == null) {
            }
        }

        if (this.field_220 != null) {
            this.field_220.close();
            this.field_220 = null;
        }

        return v1;
    }

    // $SF: renamed from: b
    private String method_50(int p1, int p2) {
        int v3 = this.method_51(p1, p2);
        return "DL_FILE" + (v3 / 10 == 0 ? "0" : "") + v3 + ".jar";
    }

    // $SF: renamed from: f
    private int method_51(int p1, int p2) {
        return (new byte[][] {
            {
                10, 11, 11, 0, 20, 20, 20, 20, 30, 30, 30, 30, 20, 30, 30, 13, 13, 13, 10, 12, 30, 21, 21, 21, 21, 11, 0, 0, 0, 30,
                11, 21, 20, 12, 21, 21, 12, 10, 0, 11, 12, 12, 10, 13, 10, 13, 13, 13, 12, 13
            },
            { 3, 4, 5 },
            { 6, 7, 8 },
            { 1, 4, 7 },
            { 2, 5, 8 }
        })[p1][p2] & 0xff;
    }

    private void F(int p1) {
        int v2 = 0;
        int[] v3 = new int[20];

        for (int v4 = 0; v4 < v3.length; v4++) {
            v3[v4] = -1;
        }

        for (int v6 = 0; v6 < this.field_221.length; v6++) {
            for (int v9 = 0; v9 < this.field_221[v6].length; v9++) {
                if ((p1 != -1 && p1 != v6) || this.method_53(v6)) {
                    continue;
                }

                for (int v10 = 0; v10 < v3.length; v10++) {
                    int v12 = this.method_51(v6, v9);
                    if (v3[v10] == v12) {
                        break;
                    }
                    if (v3[v10] != -1) {
                        continue;
                    }
                    v3[v10] = v12;
                    if (v6 <= field_140[1] && v9 <= field_140[2]) {
                        field_140[5] = v2;
                    }
                    v2++;
                    break;
                }
            }
        }

        for (int v7 = 0; v7 < v3.length; v7++) {
            if (v3[v7] == -1) {
                field_140[6] = v7;
                return;
            }
        }
    }

    // $SF: renamed from: a
    private boolean method_52(int p1, boolean p2) {
        int v3 = 0;
        field_140[3] = 0;
        System.gc();
        for (int v4 = 0; v4 < this.field_221.length; v4++) {
            field_140[3] += this.field_221[v4].length;
        }

        for (int v6 = 0; v6 < this.field_221.length; v6++) {
            for (int v8 = 0; v8 < this.field_221[v6].length; v8++) {
                if (v3++ < field_140[0]) {
                    continue;
                }

                if (p1 != -1 && p1 != v6) {
                    field_140[0]++;
                    return false;
                }

                field_140[1] = v6;
                field_140[2] = v8;

                if (this.method_53(v6)) {
                    field_140[0]++;
                    return false;
                }

                if (field_52.b(this.field_221[v6][v8])) {
                    field_140[0]++;
                    return false;
                }

                if (p2) {
                    field_141 = this.method_50(v6, v8);
                    field_140[4] = this.method_20(field_141);
                    field_140[7] = v6;

                    if (field_140[4] <= 0) {
                        ay = 4;
                        az = 0;
                        aJ = 4;
                        aK = 0;
                        this.a(0, 0);
                    }
                }

                return true;
            }
        }

        field_140[0] = field_140[3] + 1;
        field_140[5] = field_140[6];
        return false;
    }

    // $SF: renamed from: d
    private boolean method_53(int p1) {
        switch (p1) {
            case 0:
                return false;
            case 1:
            case 2:
            case 3:
            case 4:
                if (this.field_148.g[p1] == 1) {
                    return false;
                }
            default:
                return true;
        }
    }

    private void aS() {
        System.gc();

        try {
            Thread.sleep(10L);
        } catch (Exception e2) {
        }

        aC = 0;
        aD = 0;
        aF = 6;
        aG = 0;
        aH = 0;
        aA = 1;
        field_90 = null;
        this.q(11);
        this.c(6);
        this.a(0, 10);
    }

    private void aT() {
        field_90 = null;
        aA = 1;
        this.a(0, 0);
    }

    private void aU() {
        if (field_90 == null) {
            this.a(12);
            return;
        }

        int v1 = field_51.method_8();
        field_51.method_9();

        switch (aA) {
            case 1:
                if ((v1 & 0x10000) == 0 && !this.field_147) {
                    return;
                }
                this.field_147 = false;

                if (aH < 2) {
                    boolean v2 = false;
                    if (aH == 1) {
                        if (field_78.field_11 < 0) {
                            v2 = true;
                        } else if (field_78.field_11 < 8) {
                            if (this.field_148.f[field_78.field_11] == 1) {
                                v2 = true;
                            } else {
                                this.field_148.f[field_78.field_11] = 1;
                            }
                        } else if (field_78.field_11 < 11) {
                            int v5 = field_78.field_11 - 8;
                            if (this.field_148.field_22[v5] == 1) {
                                v2 = true;
                            } else {
                                this.field_148.field_22[v5] = 1;
                            }
                        } else if (field_78.field_11 < 19) {
                            int v8 = field_78.field_11 - 11;
                            if (this.field_148.i[v8] == 1) {
                                v2 = true;
                            } else {
                                this.field_148.field_24 += this.field_158[v8];
                                if (this.field_148.field_24 > 999999) {
                                    this.field_148.field_24 = 999999;
                                }
                                this.field_148.i[v8] = 1;
                            }
                        } else {
                            v2 = true;
                        }
                    }

                    if (v2) {
                        field_90 = null;
                        this.b(2, 0, true);
                        this.q(field_74.field_32[16] & 0xf);
                    } else {
                        aH++;
                    }
                } else {
                    field_90 = null;
                    this.q(field_74.field_32[16] & 0xf);
                    this.b(2, 0, true);
                }

                return;
            case 2:
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;
                    this.field_148.field_19[field_96] = 2;
                    if (W != -1 && this.field_148.n[W] == 0) {
                        this.field_148.n[W] = 1;
                    }
                    if (this.field_148.field_20[field_96] == -1
                            || this.field_148.field_20[field_96] > field_78.a[5]) {
                        this.field_148.field_20[field_96] = (byte) field_78.a[5];
                    }

                    if ((field_74.field_32[0] == -1 && field_74.field_32[1] == -1)
                            || (field_74.field_32[10] == 3 && this.method_55() && this.field_148.field_21[field_96] == 0)) {
                        aI = this.method_54();
                        aH = aI < 0 ? 0 : this.getWidth() >> 1;

                        if (aI >= 0) {
                            aE = 5;
                            this.b(3, aD, true);
                        } else {
                            this.b(5, aD, true);
                            this.a(6, 10);
                        }
                    } else {
                        aI = this.method_54();
                        field_142 = this.method_55();
                        if (field_74.field_32[10] == 3) {
                            field_142 = true;
                        }
                        aH = aI < 0 ? 0 : this.getWidth() >> 1;

                        if (aI >= 0) {
                            aE = 4;
                            this.b(3, aD, true);
                        } else {
                            this.b(4, aD, true);
                            this.a(6, 9);
                        }
                    }

                    a.a();
                }

                if ((v1 & 0x1000) != 0) {
                    this.field_217--;
                } else if ((v1 & 0x8000) != 0) {
                    this.field_217++;
                }

                return;
            case 3:
                if ((v1 & 0x10000) == 0 && !this.field_147) {
                    return;
                }
                this.field_147 = false;
                this.b(aE, 0, true);
                this.a(6, 9);
                return;
            case 4:
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;

                    if (aC == 0) {
                        if (field_74.field_32[0] != -1) {
                            if (this.field_148.field_19[field_74.field_32[0]] == 0) {
                                this.field_148.field_19[field_74.field_32[0]] = 3;
                            }
                            field_97 = field_74.field_32[0];
                            this.f(field_96, field_97);
                            this.b(8, 0, false);
                            this.a(0, 0);
                        }
                    } else if (!field_142 && field_74.field_32[1] != -1) {
                        if (this.field_148.field_19[field_74.field_32[1]] == 0) {
                            this.field_148.field_19[field_74.field_32[1]] = 3;
                        }
                        field_97 = field_74.field_32[1];
                        this.f(field_96, field_97);
                        this.b(8, 0, false);
                        this.a(0, 0);
                    }

                    a.a();
                } else if ((v1 & 0x1000) != 0) {
                    if (field_74.field_32[1] != -1) {
                        aC--;
                        aC += 2;
                        aC %= 2;
                    }

                    if (aC == 1 && (field_74.field_32[10] == 1 || field_74.field_32[10] == 2)) {
                        if (field_142) {
                            this.a(6, 0);
                        } else {
                            this.a(6, 9);
                        }
                        return;
                    }

                    this.a(6, 9);
                } else if ((v1 & 0x8000) != 0) {
                    if (field_74.field_32[1] != -1) {
                        aC++;
                        aC %= 2;
                    }

                    if (aC == 1 && (field_74.field_32[10] == 1 || field_74.field_32[10] == 2)) {
                        if (field_142) {
                            this.a(6, 0);
                        } else {
                            this.a(6, 9);
                        }
                        return;
                    }

                    this.a(6, 9);
                }

                return;
            case 5:
                if ((v1 & 0x10000) == 0 && !this.field_147) {
                    return;
                }
                this.field_147 = false;

                if (aH == 0) {
                    this.aB();
                    this.b(8, 0, false);
                    this.a(0, 0);
                } else {
                    aH = 0;
                }

                return;
            case 6:
                if ((v1 & 0x10000) != 0 || this.field_147) {
                    this.field_147 = false;

                    switch (aC) {
                        case 0:
                            this.b(10);
                            this.j();
                            this.b(8, 0, false);
                            this.a(0, 0);
                            return;
                        case 1:
                            aA = aB;
                            aC = aD;
                            this.c(0);
                            this.a(6, 9);
                        default:
                            return;
                    }
                }

                if ((v1 & 0x1000) != 0) {
                    aC = 0;
                } else if ((v1 & 0x8000) != 0) {
                    aC = 1;
                }

                return;
            case 7:
                this.a(3, false);
                return;
            case 8:
                this.field_148.field_25[A[0]] += field_78.c;
                if (this.field_148.field_25[A[0]] > this.field_187[B[0]]) {
                    this.field_148.field_25[A[0]] = this.field_187[B[0]];
                }

                if (B[0] < this.field_187.length - 1
                        && this.field_148.field_25[A[0]] == this.field_187[B[0]]) {
                    this.field_148.field_25[A[0]] = 0;
                    this.field_148.m[A[0]]++;
                }

                this.field_148.field_24 += field_78.b;
                if (this.field_148.field_24 > 999999) {
                    this.field_148.field_24 = 999999;
                }
                this.field_148.field_26 = 1;
                this.a(false);
                this.b(7, 0, false);
            default:
                return;
        }
    }

    private void C(Graphics p1) {
        int v2 = 0;
        String[] v3 = new String[] {
            this.field_223[104], this.field_223[102], this.field_223[105], this.field_223[105], this.field_223[105],
            this.field_223[105], this.field_223[105], "", ""
        };
        String[] v4 = new String[] { this.field_223[146], this.field_223[147] };

        this.c(p1);

        switch (aA) {
            case 1:
                if (aH < 2) {
                    String[] v10 = new String[] {
                        this.field_223[121] + this.field_223[169], this.field_223[122] + this.field_223[169],
                        this.field_223[123] + this.field_223[169]
                    };
                    this.a(p1, 3);
                    v2 = this.a(p1, 5, true);

                    a v12 = this.field_159;
                    int v13 = a.a(this.field_223[124]);

                    this.a(p1, this.field_223[124], 172 - v13 / 2, v2 - 23, 0, true, true);
                    int v14 = C[0] / 10 + 1;
                    v10[0] = v10[0] + "" + v14 / 60 / 10 + v14 / 60 % 10 + this.field_223[167] + v14 % 60 / 10 + v14 % 60 % 10;
                    v10[1] = v10[1] + "" + C[3];
                    v10[2] = v10[2] + "" + C[1];
                    this.a(
                        p1,
                        v10[0] + this.field_223[169] + this.field_223[76 + field_78.a[1]],
                        9,
                        v2,
                        0,
                        true,
                        true
                    );
                    this.a(
                        p1,
                        v10[1] + this.field_223[169] + this.field_223[76 + field_78.a[2]],
                        9,
                        v2 + 20,
                        0,
                        true,
                        true
                    );
                    this.a(
                        p1,
                        v10[2] + this.field_223[169] + this.field_223[76 + field_78.a[3]],
                        9,
                        v2 + 40,
                        0,
                        true,
                        true
                    );
                    int v15 = 78 + field_78.a[5];
                    this.a(
                        v15,
                        146 + ((52 - this.field_176[v15][2]) >> 1),
                        54 + ((52 - this.field_176[v15][3]) >> 1)
                    );
                    this.a(
                        p1,
                        this.field_223[126] + this.field_223[169] + (field_74.field_32[5] & 0xff) * 100,
                        9,
                        v2 + 100 - 6,
                        0,
                        true,
                        true
                    );
                    this.a(
                        p1,
                        this.field_223[127] + this.field_223[169] + field_78.c,
                        9,
                        v2 + 120 - 6,
                        0,
                        true,
                        true
                    );
                    int[] v16 = new int[] { 9 + a.a(this.field_223[128] + this.field_223[168]), v2 + 160 + 1, 100, 16 };
                    this.a(
                        p1,
                        this.field_223[172] + this.field_223[24 + A[0]] + this.field_223[173],
                        9,
                        v2 + 140,
                        0,
                        true,
                        true
                    );
                    this.a(p1, this.field_223[128] + this.field_223[169], 9, v2 + 160, 0, true, true);

                    if (B[0] >= this.field_187.length - 1) {
                        p1.setColor(0xE50000);
                        this.a(p1, this.field_223[129], v16[0], v2 + 160, 0);
                        aH = 1;
                    } else {
                        int v21 = this.field_148.field_25[A[0]];
                        int v28 = aH == 0 ? v21 + aG : v21 + field_78.c;
                        int v32 = B[0];

                        if (v28 >= this.field_187[B[0]]) {
                            v28 = this.field_187[B[0]];
                            v32++;
                        }

                        this.a(p1, "" + v28, v16[0] + v16[2] + 18, v2 + 160, 0, true, true);
                        p1.fillRect(v16[0], v16[1] - 1, v16[2], v16[3]);
                        p1.setColor(0x000000);
                        p1.fillRect(v16[0] + 1, v16[1], v16[2] - 2, v16[3] - 2);
                        p1.setColor(0xE50000);
                        int v41 = v28 * (v16[2] - 2) / this.field_187[B[0]];
                        p1.fillRect(v16[0] + 1, v16[1], v41, v16[3] - 2);

                        if (v32 > B[0]) {
                            p1.setColor(0xFFFF00);
                            this.a(p1, this.field_223[130], v16[0], v2 + 180, 0);
                            this.field_159.b(
                                p1,
                                this.field_223[24 + A[0]] + this.field_223[166] + this.field_223[152],
                                0,
                                v2 + 200,
                                this.field_163,
                                1,
                                1,
                                0
                            );
                            aH = 1;
                        } else {
                            p1.setColor(0xFFFFFF);
                            if (aH == 1) {
                                this.a(
                                    p1,
                                    this.field_187[B[0]] - v28 + this.field_223[166] + this.field_223[131],
                                    v16[0],
                                    v2 + 180,
                                    1
                                );
                            }
                        }

                        if (aG < field_78.c) {
                            aG++;
                        } else {
                            aH = 1;
                        }
                    }
                }

                p1.setColor(0xFFFFFF);

                if (aH == 2) {
                    int v17 = 0;
                    int v18 = 0;
                    int v19 = 0;

                    if (8 <= field_78.field_11 && field_78.field_11 < 11) {
                        v19 = field_78.field_11 - 3 - 3 - 2;
                    }
                    String[][] v26 = new String[][] {
                        { this.field_223[149] },
                        { this.field_223[26 + v19] + this.field_223[166] + this.field_223[150] },
                        { this.field_223[151] },
                        { "N/A", "N/A", "N/A", "N/A" }
                    };
                    if (field_78.field_11 >= 0) {
                        if (field_78.field_11 < 3) {
                            v2 = this.a(p1, 7, false);
                            this.a(p1, this.field_223[132], 0, v2 - 5, 1, true, true);
                            this.a(
                                p1,
                                this.field_223[171] + this.field_223[12 + field_78.field_11] + this.field_223[171],
                                0,
                                v2 + 20 - 5,
                                1,
                                true,
                                true
                            );
                            this.field_159.b(p1, this.field_223[18 + field_78.field_11], 7, v2 + 80 + 2, this.field_163 - 8, 4, 1, 0);
                            this.a(
                                85 + field_78.field_11,
                                (this.getWidth() - this.field_176[85 + field_78.field_11][2]) / 2,
                                v2 + 32
                            );
                            v18 = 7;
                        } else if (field_78.field_11 < 6) {
                            v2 = this.a(p1, 7, false);
                            this.a(p1, this.field_223[133], 0, v2 - 5, 1, true, true);
                            this.a(
                                p1,
                                this.field_223[171] + this.field_223[15 + field_78.field_11 - 3] + this.field_223[171],
                                0,
                                v2 + 20 - 5,
                                1,
                                true,
                                true
                            );
                            this.field_159.b(
                                p1,
                                this.field_223[21 + field_78.field_11 - 3],
                                7,
                                v2 + 80 + 2,
                                this.field_163 - 8,
                                4,
                                1,
                                0
                            );
                            this.a(
                                85 + field_78.field_11,
                                (this.getWidth() - this.field_176[85 + field_78.field_11][2]) / 2,
                                v2 + 32
                            );
                            v18 = 7;
                        } else if (field_78.field_11 >= 8) {
                            if (field_78.field_11 < 11) {
                                v2 = this.a(p1, 8, false);
                                this.a(p1, this.field_223[134], 0, v2, 1, true, true);
                                this.a(
                                    p1,
                                    this.field_223[171] + this.field_223[26 + field_78.field_11 - 3 - 3 - 2] + this.field_223[171],
                                    0,
                                    v2 + 20 + 8,
                                    1,
                                    true,
                                    true
                                );
                                v17 = 1;
                                v18 = 3;
                            } else {
                                v2 = this.a(p1, 9, false);
                                this.a(p1, this.field_223[135], 0, v2, 1, true, true);
                                int v50 = (this.getWidth() - a.a("" + this.field_158[field_78.field_11 - 3 - 3 - 2 - 3]) - this.field_176[17][2]) / 2;
                                this.a(
                                    p1,
                                    "" + this.field_158[field_78.field_11 - 3 - 3 - 2 - 3],
                                    v50 + this.field_176[17][2],
                                    v2 + 20 + 8,
                                    0,
                                    true,
                                    true
                                );
                                this.a(17, v50 - 9, v2 + 20 + 6 + (18 - this.field_176[17][3]) / 2);
                                v17 = 2;
                                v18 = 3;
                            }
                        }

                        p1.drawLine(6, v2 + 20 * v18 + 8 + 18, this.getWidth() - 6, v2 + 20 * v18 + 8 + 18);
                        this.field_159.b(p1, v26[v17][0], 6, v2 + 20 * (v18 + 1) + 4 + 18, this.field_163 - 10, 4, 1, 0);
                    }
                }

                p1.fillRect(9, 340, this.getWidth() - 18, 1);
                break;
            case 2:
                this.a(p1, 1);
                if (field_74.b[1] == null) {
                    break;
                }
                this.a(p1, new String[] { field_74.b[1] }, 144, 3, 8, 4);
                break;
            case 3:
                this.a(p1, -1, aI, false);

                if (field_91 % 15 < 10) {
                    if (field_74.field_32[10] == 3) {
                        this.b(p1, this.field_223[136], 0, 184, 0);
                    } else {
                        this.b(p1, this.field_223[137], 0, 184, 0);
                    }
                }

                aH -= 5;
                if (aH > 0) {
                    break;
                }
                aH = 1;
                break;
            case 4:
                this.a(p1, aC, -1, !field_142);

                int[][] v22 = new int[][] { { 2, 183, 236, 38, 1 }, { 2, 225, 236, 38, 1 } };
                int v23 = 0;

                for (int v24 = 0; v24 < field_74.c.length; v24++) {
                    if (v24 == aC) {
                        int v43 = Math.abs(field_91 % 14 - 7) * 32;
                        p1.setColor(0xff0000 | ((255 - v43) << 8) | (255 - v43));
                    } else {
                        p1.setColor(0xFFFFFF);
                    }

                    if (field_74.field_32[v24] != -1) {
                        p1.fillRect(v22[v24][0], v22[v24][1] + 10, v22[v24][2], v22[v24][3]);
                        if (v24 == aC) {
                            p1.setColor(0x280000);
                        } else {
                            p1.setColor(0x000000);
                        }
                        p1.fillRect(
                            v22[v24][0] + v22[v24][4],
                            v22[v24][1] + v22[v24][4] + 10,
                            v22[v24][2] - v22[v24][4] * 2,
                            v22[v24][3] - v22[v24][4] * 2
                        );
                    }

                    int v47 = v22[v24][1] + v22[v24][4] * 3 + 10;
                    if (field_74.field_32[v24] != -1) {
                        if (v24 == 1 && field_142) {
                            if (aC == 0) {
                                p1.setColor(0x606060);
                                String[] v57 = new String[] { this.field_223[138] };
                                if (v23 > 0) {
                                    a.field_9 -= 2 * v23;
                                }
                                this.field_159.a(p1, 1, v47 + 6, this.field_163 - 14, 1, v57, false, 4, 0);
                                v23++;
                            } else {
                                p1.setColor(0xE50000);

                                if (field_74.field_32[10] == 1) {
                                    String[] v58 = new String[] {
                                        "[scr]"
                                            + this.field_223[101]
                                            + this.field_223[166]
                                            + field_74.field_32[11]
                                            + this.field_223[166]
                                            + this.field_223[153]
                                    };
                                    if (v23 > 0) {
                                        a.field_9 -= 2 * v23;
                                    }
                                    this.field_159.a(p1, 1, v47 + 6, this.field_163 - 14, 1, v58, false, 4, 0);
                                    v23++;
                                } else if (field_74.field_32[10] == 2) {
                                    String[] v59 = new String[] {
                                        this.field_223[124]
                                            + this.field_223[166]
                                            + this.field_223[76 + field_74.field_32[11]]
                                            + this.field_223[166]
                                            + this.field_223[154]
                                    };
                                    if (v23 > 0) {
                                        a.field_9 -= 2 * v23;
                                    }
                                    this.field_159.a(p1, 1, v47 + 6, this.field_163 - 14, 1, v59, false, 4, 0);
                                    v23++;
                                }
                            }
                        } else {
                            String[] v56 = new String[] { "[scr]" + field_74.c[v24] };
                            if (v23 > 0) {
                                a.field_9 -= 2 * v23;
                            }
                            this.field_159.a(p1, 1, v47 + 6, this.field_163 - 14, 1, v56, false, 4, 0);
                            v23++;
                        }
                    }

                    if (v24 == 0) {
                        this.a(p1, this.field_223[139], 9, v47 - 28, 0, true, true);
                    }
                }
                break;
            case 5:
                String[][] v6 = new String[][] {
                    { this.field_223[206], this.field_223[207], "", this.field_223[208] },
                    { "", "", this.field_223[209], this.field_223[210] }
                };
                boolean v7 = true;

                for (int v8 = 0; v8 < 50; v8++) {
                    if (this.field_148.field_19[v8] != 2) {
                        v7 = false;
                    }
                }

                this.a(p1, 1);
                this.a(p1, v6[v7 ? 1 : 0], 150, 0, 1, true, 0);
                break;
            case 6:
                this.a(
                    p1,
                    new String[] { "[alt]" + this.field_223[101] + this.field_223[166] + (field_96 + 1), "[scr]" + field_74.a[0] },
                    65,
                    17,
                    4,
                    false,
                    0
                );
                this.a(p1, this.field_223[155], 0, 144, 1, true, true);
                this.d(p1, 18 * (10 + aC));

                for (int v9 = 0; v9 < v4.length; v9++) {
                    boolean v30 = aC == v9;
                    this.a(p1, v4[v9], 0, 18 * (10 + v9), 1, v30, v30);
                }
                break;
            case 8:
                this.b(p1, 0, 1, 3);
                break;
            case 7:
                this.b(p1, 1, 1, 3);
                break;
            default:
                break;
        }

        this.n(field_107);
        field_107.flush();
        if (aA != 0) {
            this.a(p1, v3[aA], 0);
        }
    }

    private void i(int p1, Displayable p2) {
        if (p1 == 6 && aA != 6) {
            this.b(6, 0, true);
            this.a(0, 9);
        }
    }

    private void b(int p1, int p2, boolean p3) {
        if (p1 == 8) {
            this.n();
        }
        aB = aA;
        aD = aC;
        aA = p1;
        aC = p2;
        if (p3) {
            this.c(0);
        }
    }

    // $SF: renamed from: m
    private int method_54() {
        int v1 = -1;
        if (field_74.field_32[10] != 0
                && this.field_148.field_21[field_96] == 0
                && !this.method_55()) {
            v1 = field_96;
            this.field_148.field_21[field_96] = 1;
        }

        return v1;
    }

    // $SF: renamed from: f
    private boolean method_55() {
        boolean v1 = false;
        if (field_74.field_32[10] != 0) {
            v1 = true;

            if (field_74.field_32[10] == 1) {
                if (this.field_148.field_19[field_74.field_32[11]] != 0
                        && this.field_148.field_19[field_74.field_32[11]] < 3) {
                    v1 = false;
                }
            } else if (field_74.field_32[10] == 2) {
                if (this.field_148.field_20[field_96] != -1
                        && field_74.field_32[11] >= this.field_148.field_20[field_96]) {
                    v1 = false;
                }
            } else if (field_74.field_32[10] == 3 && this.field_148.n[field_74.field_32[11]] >= 1) {
                this.field_148.n[field_74.field_32[11]] = 2;
                v1 = false;
            }
        }

        return v1;
    }

    private void aV() {
        field_140 = new int[8];
        field_140[0] = 0;
        field_140[1] = 0;
        field_140[2] = 0;
        field_140[3] = 0;
        field_140[4] = 0;
        field_140[5] = 0;
        field_140[6] = 0;
        field_140[7] = 0;
        field_141 = "";
        aJ = 0;
        aK = 0;
        aL = 0;
        field_52.a(20060129);
        field_52.a(this.field_148.c & 0xff, "DMCData");
        this.c(6);
        this.a(1, 0);
    }

    private void aW() {
        field_140 = null;
        c = false;
    }

    private void aX() {
        try {
            int v1 = field_51.method_8();
            field_51.method_9();
            if (field_52.method_6() != 0) {
                return;
            }

            switch (aJ) {
                case 0:
                    if ((v1 & 0x10000) != 0) {
                        if (!field_143) {
                            boolean v2 = false;
                            if (aL < 2) {
                                if (this.field_148.f[aL + 1] > 0) {
                                    v2 = true;
                                }
                            } else if (this.field_148.f[aL + 2] > 0) {
                                v2 = true;
                            }

                            if (v2 && this.field_148.g[this.method_56()] == 0) {
                                this.c(0);
                                field_140[0] = 0;
                                field_140[1] = 0;
                                field_140[2] = 0;
                                field_140[3] = 0;
                                field_140[4] = 0;
                                field_140[5] = 0;
                                field_140[6] = 0;
                                field_140[7] = 0;
                                this.field_148.g[this.method_56()] = 1;
                                this.F(this.method_56());

                                for (int v7 = 0; v7 < 100; v7++) {
                                    if (this.method_52(this.method_56(), false)) {
                                        aJ = 1;
                                        this.field_148.g[this.method_56()] = 0;
                                        break;
                                    }

                                    if (field_140[0] >= field_140[3] + 1) {
                                        aJ = 9;
                                        this.j();
                                        this.a(0, 0);
                                        break;
                                    }
                                }
                            }
                        } else if (this.field_148.j[aL] == 1) {
                            this.c(0);
                            aJ = 10;
                        }
                    } else if ((v1 & 0x4000) != 0) {
                        aL++;

                        if (!field_143) {
                            if (aL % 2 == 0) {
                                aL -= 2;
                            }
                        } else {
                            aL %= 5;
                        }
                    } else if ((v1 & 0x2000) != 0) {
                        if (!field_143) {
                            if (aL % 2 == 0) {
                                aL += 2;
                            }
                        } else if (aL % 5 == 0) {
                            aL += 5;
                        }

                        aL--;
                    } else if ((v1 & 0x8000) != 0) {
                        if (!field_143) {
                            aL += 2;

                            if (aL >= 4) {
                                aL = 0;
                                field_143 = true;
                            } else {
                                aL %= 4;
                            }
                        } else {
                            aL = 0;
                            field_143 = false;
                        }
                    } else if ((v1 & 0x1000) != 0) {
                        if (!field_143) {
                            aL -= 2;

                            if (aL < 0) {
                                aL = 0;
                                field_143 = true;
                            }

                            aL += 4;
                            aL %= 4;
                        } else {
                            aL = 2;
                            field_143 = false;
                        }
                    }
                    break;
                case 1:
                case 4:
                    if ((v1 & 0x10000) != 0) {
                        switch (aK) {
                            case 0:
                                aJ = 5;
                                this.j();
                                this.a(0, 0);
                                this.z(0);
                                for (int v3 = 0; v3 < 4; v3++) {
                                    k[v3] = -1;
                                }
                                this.u();
                                break;
                            case 1:
                                this.field_148.g[this.method_56()] = 0;
                                this.c(0);
                                if (aJ == 4) {
                                    this.c(6);
                                }
                                aJ = 0;
                                aK = 0;
                                this.a(1, 0);
                                break;
                            default:
                                break;
                        }
                    } else if ((v1 & 0x1000) != 0) {
                        aK = 0;
                    } else if ((v1 & 0x8000) != 0) {
                        aK = 1;
                    }
                    break;
                case 5:
                    field_52.a((this.field_148.c & 0xff) != 0 ? 1 : 0, "DMCData");

                    if (field_52.b("")) {
                        aJ = 6;
                        aK = 0;
                    } else {
                        field_52.a();

                        if (field_52.method_6() != 0) {
                            if (field_52.method_6() == 4 || field_52.method_6() == 7 || field_52.method_6() == 8) {
                                this.a(5, 0);
                            } else {
                                this.a(1, 0);
                            }
                        }
                    }
                    break;
                case 6:
                    c = false;
                    this.field_148.g[this.method_56()] = 1;

                    if (this.method_52(this.method_56(), true)) {
                        if (field_140[4] > 0) {
                            aJ = 2;
                        }
                    } else {
                        aJ = 9;
                        this.a(0, 0);
                    }
                    break;
                case 7:
                    if (c) {
                        c = false;
                    } else {
                        c = false;
                        this.field_148.g[this.method_56()] = 1;

                        if (this.method_52(this.method_56(), true)) {
                            if (field_140[4] > 0) {
                                aJ = 2;
                            }
                        } else {
                            field_140[5]++;
                            if (field_140[0] >= field_140[3] + 1) {
                                aJ = 9;
                            }
                        }
                    }
                    break;
                case 2:
                    if (this.method_48(this.method_56()) == -1) {
                        aJ = 4;
                        aK = 0;
                        this.a(0, 0);
                    } else {
                        aJ = 3;
                    }
                    break;
                case 3:
                    this.field_148.g[this.method_56()] = 0;

                    if (!this.method_49()) {
                        aJ = 4;
                        aK = 0;
                        this.a(0, 0);
                    } else if (field_52.method_6() != 0) {
                        if (field_52.method_6() == 4 || field_52.method_6() == 7 || field_52.method_6() == 8) {
                            this.a(5, 0);
                        } else {
                            this.a(1, 0);
                        }
                    } else {
                        field_140[0]++;
                        field_140[5]++;
                        aJ = 7;
                    }
                    break;
                case 8:
                    this.c(6);
                    this.a(1, 0);
                    aJ = 0;
                    break;
                case 9:
                    this.a(false);
                    aJ = 8;
                    break;
                case 10:
                    if ((v1 & 0x10000) != 0) {
                        switch (aK) {
                            case 0:
                                aJ = 11;
                                break;
                            case 1:
                                aJ = 0;
                                this.c(0);
                                break;
                            default:
                                break;
                        }

                        aK = 0;
                    } else if ((v1 & 0x1000) != 0) {
                        aK = 0;
                    } else if ((v1 & 0x8000) != 0) {
                        aK = 1;
                    }
                    break;
                case 11:
                    if (this.method_21(
                        (new String[] {
                            "url://game.capcom.jp/v/dmc/?uid=1&sid=AQY2&end=doln", "url://game.capcom.jp/v/dmc/?uid=1&sid=AQY2&end=myzb",
                            "url://game.capcom.jp/v/dmc/?uid=1&sid=AQY2&end=rklv", "url://game.capcom.jp/v/dmc/?uid=1&sid=AQY2&end=pawq",
                            "url://game.capcom.jp/v/dmc/?uid=1&sid=AQY2&end=egix"
                        })[aL]
                    )) {
                        aJ = 0;
                    } else {
                        aJ = 12;
                    }
                    break;
                case 12:
                    if ((v1 & 0x10000) != 0) {
                        switch (aK) {
                            case 0:
                                aJ = 11;
                                break;
                            case 1:
                                aJ = 0;
                                this.c(0);
                                break;
                            default:
                                break;
                        }

                        aK = 0;
                    } else if ((v1 & 0x1000) != 0) {
                        aK = 0;
                    } else if ((v1 & 0x8000) != 0) {
                        aK = 1;
                    }
                    break;
                default:
                    break;
            }
        } catch (Exception e2) {
        }
    }

    private void D(Graphics p1) {
    }

    private void j(int p1, Displayable p2) {
        if (p1 == 5) {
            DevilMayCry_J.a.destroyApp(false);
            DevilMayCry_J.a.notifyDestroyed();
        }

        if (p1 == 1) {
            if (field_52.method_6() != 0) {
                field_52.method_5();
                c = false;
                this.a(0, 0);
            } else if (aJ == 0) {
                this.j();
                this.a(2, true);
            } else {
                aJ = 0;
                aK = 0;
                this.c(0);
            }
        }
    }

    // $SF: renamed from: n
    private int method_56() {
        switch (aL) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            default:
                return -1;
        }
    }

    private void aY() {
        aO = 0;
        aP = 0;

        if (field_102 != null) {
            this.i();
            this.j();
        }

        this.a(5, 0);
    }

    private void aZ() {
    }

    private void ba() {
    }

    private void E(Graphics p1) {
        p1.setColor(0x000000);
        p1.fillRect(0, 0, this.getWidth(), this.getHeight());
        p1.setColor(0xFFFFFF);
        p1.drawString("paintState_Error", 40, 40, 0);
    }

    private void k(int p1, Displayable p2) {
        if (p1 == 5) {
            DevilMayCry_J.a.destroyApp(false);
            DevilMayCry_J.a.notifyDestroyed();
        }
    }

    private void bb() {
    }

    private void bc() {
        int v1 = field_51.method_8();
        field_51.method_9();

        if ((v1 & 0x10000) != 0) {
            this.a(9);
        } else if ((v1 & 0x4000) != 0) {
            this.field_148.c = (byte) (((this.field_148.c & 0xff) + 1) % 2);
        } else if ((v1 & 0x2000) != 0) {
            this.field_148.c = (byte) (((this.field_148.c & 0xff) - 1 + 2) % 2);
        }
    }

    private void bd() {
    }

    private void F(Graphics p1) {
        p1.setColor(0x000000);
        p1.fillRect(0, 0, this.getWidth(), this.getHeight());
        p1.setColor(0xFFFFFF);
        p1.drawString("paintState_SelData", 40, 40, 0);
    }

    void p() {
        int v1 = 0;
        int v2 = 0;
        byte[] v3 = null;
        InputStream v4 = null;

        try {
            v4 = this.getClass().getResourceAsStream("CINFO.dat");
            v3 = new byte[2520];
            v4.read(v3);
        } catch (Exception e4) {
        } finally {
            try {
                v4.close();
            } catch (Exception e3) {
            }
        }

        for (int v14 = 0; v14 < 6; v14++) {
            for (int v17 = 0; v17 < 10; v17++) {
                for (int v20 = 0; v20 < 7; v20++) {
                    while (v3[v2++] != 44) {
                    }
                    byte[] v23 = new byte[v2 - v1 - 1];
                    for (int v24 = 0; v24 < v2 - v1 - 1; v24++) {
                        v23[v24] = v3[v1 + v24];
                    }
                    field_136[v14][v17][v20] = Integer.parseInt(new String(v23));
                    v1 = v2;
                }
            }
        }
    }

    protected void keyPressed(int p1) {
        if (this.field_211) {
            if (p1 == Canvas.KEY_NUM8) {
                if (this.field_170 != -3) {
                    this.aW = this.field_170;
                    this.field_170 = -3;
                } else {
                    this.field_170 = this.aW;
                }

                return;
            }

            if (this.field_170 == -3) {
                this.D(p1);
                return;
            }
        }

        field_51.method_7(p1);
    }

    protected void keyReleased(int p1) {
        if (field_51 != null) {
            field_51.b(p1);
        }
    }

    protected void hideNotify() {
        if (this.method_10() == 5 && (field_55 == 5 || field_55 == 0)) {
            field_56 = field_55;
            field_55 = 4;
            this.a(4, 0);
        }

        if (field_102 != null) {
            this.k();
        }
    }

    protected void showNotify() {
        if (2 == this.method_10() || 10 == this.method_10() || 4 == this.method_10()) {
            this.c(6);
        } else if (3 == this.method_10()) {
            this.c(7);
        }
    }

    private void be() {
        this.field_223 = new String[268];
        this.a(this.field_223, "all.txt", 5, 268);
        this.aL();
    }

    private final void a(String[] p1, String p2, int p3, int p4) {
        DataInputStream v5 = null;
        try {
            v5 = new DataInputStream(this.getClass().getResourceAsStream("/" + p2));
            for (int v10 = 0; v10 < p3; v10++) {
                v5.readUTF();
            }
            for (int v11 = 0; v11 < p4 * this.field_224; v11++) {
                v5.readUTF();
            }
            for (int v12 = 0; v12 < p4; v12++) {
                p1[v12] = v5.readUTF();
            }
        } catch (Exception e4) {
        } finally {
            if (v5 != null) {
                try {
                    v5.close();
                } catch (Exception e3) {
                }
            }
        }
    }

    private void bf() {
        DataInputStream v1 = null;
        try {
            v1 = new DataInputStream(this.getClass().getResourceAsStream("/mission.txt"));
            for (int v4 = 0; v4 < 5; v4++) {
                v1.readUTF();
            }
            for (int v5 = 0; v5 < 270 * this.field_224; v5++) {
                v1.readUTF();
            }

            for (int v6 = 0; v6 < 53; v6++) {
                this.field_225[v6][0] = v1.readUTF();
                this.field_225[v6][1] = v1.readUTF();
                this.field_225[v6][2] = v1.readUTF();
                this.field_225[v6][3] = v1.readUTF();
                this.field_225[v6][4] = v1.readUTF();
            }
        } catch (Throwable e3) {
        } finally {
            if (v1 != null) {
                try {
                    v1.close();
                } catch (Exception e2) {
                }
            }
        }
    }

    public final void q() {
        DataInputStream v1 = null;
        this.field_205 = new String[5];
        this.field_206 = new String[5][6];

        try {
            v1 = new DataInputStream(this.getClass().getResourceAsStream("/boot.txt"));
            for (int v6 = 0; v6 < 5; v6++) {
                this.field_205[v6] = v1.readUTF();
            }

            for (int v7 = 0; v7 < 5; v7++) {
                for (int v8 = 0; v8 < 6; v8++) {
                    this.field_206[v7][v8] = v1.readUTF();
                }
            }
        } catch (Exception e4) {
        } finally {
            if (v1 != null) {
                try {
                    v1.close();
                } catch (Exception e3) {
                }
            }
        }

        this.field_210 = this.field_224;
    }

    private static java.lang.RuntimeException $sf$rethrow0(java.lang.Throwable value) {
        if (value instanceof java.lang.Error) throw (java.lang.Error) value;
        return (java.lang.RuntimeException) value;
    }
}
