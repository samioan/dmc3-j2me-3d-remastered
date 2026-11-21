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
    private static int[] g_Ai;
    private static int[] h_Ai;
    private static int[] i_Ai;
    private static int[] j_Ai;
    private static int[] k_Ai;
    private static int[] l_Ai;
    private static int[] m_Ai;
    private static int[] n_Ai;
    private static int[] o_Ai;
    private static int[] p_Ai;
    private static int[] q_Ai;
    private static int[] r_Ai;
    private static Image f_LImage;
    private static Graphics3D a_LGraphics3D;
    private boolean u_z;
    private boolean v_z;
    private boolean w_z;
    h a_Lh;
    private Font a_LFont;
    private int aQ;
    private int aR;
    private Displayable a_LDisplayable;
    private int aS;
    private long b_j;
    private long c_j;
    final int c_i;
    AffineTrans[] a_ALAffineTrans;
    int[] a_Ai;
    int[] b_Ai;
    final int[][] a_AAi;
    final int[] c_Ai;
    a a_La;
    private long d_j;
    private long e_j;
    long a_j;
    public int d_i;
    public int e_i;
    Image a_LImage;
    Image b_LImage;
    Image c_LImage;
    private int[] O_Ai;
    private int aT;
    private int aU;
    private int aV;
    int f_i;
    int g_i;
    int h_i;
    int i_i;
    boolean d_z;
    final int[][] b_AAi;
    String a_LString;
    final int[][] c_AAi;
    final int[][] d_AAi;
    final int[][] e_AAi;
    final int[][][] a_AAAi;
    final byte[][] a_AAb;
    final int[][] f_AAi;
    final byte[] b_Ab;
    final byte[][] b_AAb;
    final byte[][][] a_AAAb;
    final byte[][] c_AAb;
    final int[][] g_AAi;
    final int[] d_Ai;
    final int[][] h_AAi;
    final int[][] i_AAi;
    final int[][] j_AAi;
    final byte[][] d_AAb;
    final String[] a_ALString;
    final byte[] c_Ab;
    final byte[] d_Ab;
    final byte[] e_Ab;
    final byte[] f_Ab;
    final byte[] g_Ab;
    final byte[] h_Ab;
    final byte[] i_Ab;
    final int[][] k_AAi;
    final byte[][] e_AAb;
    final int[] e_Ai;
    final int[][][] b_AAAi;
    byte[] j_Ab;
    String[] b_ALString;
    String[][] a_AALString;
    private byte[] m_Ab;
    private byte e_b;
    private byte f_b;
    private byte g_b;
    public boolean e_z;
    public boolean f_z;
    String[] c_ALString;
    String[] d_ALString;
    boolean[] a_Az;
    private int aW;
    final int[] f_Ai;
    int j_i;
    private boolean x_z;
    String[] e_ALString;
    b a_Lb;
    final String[][] b_AALString;
    int k_i;
    String[] f_ALString;
    byte a_b;
    String[][] c_AALString;
    Image d_LImage;
    boolean g_z;
    private static j a_Lj = new j();
    private static g a_Lg = new g();
    private static Random a_LRandom = new Random();
    private static boolean h_z = false;
    public static boolean a_z = false;
    public static boolean b_z = false;
    public static boolean c_z = false;
    private static boolean i_z = true;
    private static byte[] k_Ab = null;
    private static byte b_b = 3;
    private static byte c_b = 3;
    private static FigureLayout a_LFigureLayout = null;
    private static Effect3D a_LEffect3D = null;
    private static Light a_LLight = null;
    private static FigureLayout b_LFigureLayout = null;
    private static Effect3D b_LEffect3D = null;
    private static AffineTrans a_LAffineTrans = null;
    private static AffineTrans b_LAffineTrans = null;
    private static AffineTrans c_LAffineTrans = null;
    private static Texture[] a_ALTexture = null;
    private static Texture[] b_ALTexture = null;
    private static Texture[] c_ALTexture = null;
    private static ActionTable[] a_ALActionTable = null;
    private static int[] s_Ai = null;
    private static int[] t_Ai = null;
    private static int[] u_Ai = null;
    private static Figure[] a_ALFigure = null;
    private static m a_Lm = null;
    private static f[] a_ALf = null;
    private static k a_Lk = null;
    private static i[] a_ALi = null;
    private static d a_Ld = null;
    private static int l_i = 0;
    private static int m_i = 0;
    private static int n_i = 0;
    private static int o_i = 0;
    private static int p_i = 0;
    private static int q_i = 0;
    private static Vector3D a_LVector3D = new Vector3D();
    private static Vector3D b_LVector3D = new Vector3D();
    private static Vector3D c_LVector3D = new Vector3D();
    private static Vector3D d_LVector3D = new Vector3D();
    private static int[][] l_AAi = (int[][]) null;
    private static int r_i = 0;
    private static int[] v_Ai = null;
    private static int[] w_Ai = null;
    private static int[] x_Ai = new int[216];
    private static int[] y_Ai = new int[144];
    private static Image e_LImage = null;
    private static int[] z_Ai = null;
    private static int[] A_Ai = null;
    private static int[] B_Ai = null;
    private static int[] C_Ai = null;
    private static int s_i = 0;
    private static int t_i = 0;
    private static int u_i = 0;
    private static int v_i = 0;
    private static int w_i = 0;
    private static int x_i = 0;
    private static int y_i = 0;
    private static int z_i = 0;
    private static int A_i = 0;
    private static int B_i = 0;
    private static int C_i = -1;
    public static c a_Lc = null;
    public static int a_i = -1;
    private static boolean j_z = true;
    private static int[] D_Ai = null;
    private static int D_i = 0;
    private static int E_i = 0;
    private static byte[] l_Ab = null;
    static byte[] a_Ab = new byte[] {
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
    static short[] a_As = null;
    private static int[] E_Ai = null;
    private static int[] F_Ai = null;
    private static Vector3D[] a_ALVector3D = null;
    private static Vector3D[] b_ALVector3D = null;
    private static int F_i = 0;
    private static boolean k_z = true;
    private static int G_i = 64;
    private static int H_i = l.G_i * 2;
    private static int I_i = 0;
    private static int J_i = 0;
    private static int K_i = 0;
    private static int L_i = 0;
    private static int M_i = -1;
    private static int[] G_Ai = null;
    private static int[] H_Ai = null;
    private static int[] I_Ai = null;
    private static boolean[] b_Az = null;
    private static boolean l_z = false;
    private static boolean m_z = false;
    private static boolean n_z = false;
    private static int N_i = -1;
    private static Vector3D e_LVector3D = null;
    private static int O_i = 0;
    private static boolean o_z = false;
    private static byte d_b = 0;
    private static int P = 0;
    private static int Q = 0;
    private static int R = 0;
    private static int S = 0;
    private static int T = 0;
    private static int U = -1;
    private static int V = 0;
    private static boolean p_z = false;
    private static Vector3D f_LVector3D = null;
    private static int[][] m_AAi = (int[][]) null;
    private static int[] J_Ai = null;
    private static int[] K_Ai = null;
    private static int[] L_Ai = null;
    private static Vector3D[] c_ALVector3D = null;
    private static int[][] n_AAi = (int[][]) null;
    static int b_i = 0;
    private static Vector3D[] d_ALVector3D = null;
    private static int W = -1;
    private static int[][] o_AAi = (int[][]) null;
    private static int X = 0;
    private static int[][][] c_AAAi = (int[][][]) null;
    private static Vector3D g_LVector3D = null;
    private static int Y = 0;
    private static int Z = 0;
    private static int aa = 0;
    private static boolean q_z = false;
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
    private static boolean r_z = false;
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
    private static int[] M_Ai = null;
    private static String b_LString = "";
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
    private static boolean s_z = false;
    private static int aI = -1;
    private static int aJ = 0;
    private static int aK = 0;
    private static int aL = 0;
    private static boolean t_z = false;
    private static int aM = 0;
    private static int aN = 0;
    private static int aO = 0;
    private static int aP = 0;
    private static final int[] N_Ai = new int[] { 42, 49, 55, 56, 55, 52, 35 };

    public l() {
        super(false);
        this.a_Lh = new h(this);
        this.a_LFont = Font.getFont(Font.FACE_MONOSPACE, Font.STYLE_PLAIN, Font.SIZE_SMALL);
        this.a_LDisplayable = null;
        this.aS = 0;
        this.b_j = 0L;
        this.c_j = System.currentTimeMillis();
        this.c_i = 2;
        this.a_ALAffineTrans = null;
        this.a_Ai = new int[4];
        this.b_Ai = new int[4];
        this.a_AAi = new int[][] {
            { 5000, 20000, 999999 },
            { 5000, 20000, 999999 },
            { 5000, 20000, 999999 },
            { 5000, 20000, 999999 },
            { 5000, 20000, 999999 },
            { 5000, 20000, 999999 },
            { 10000, 20000, 30000, 40000, 50000, 60000, 70000, 80000, 90000, 999999 },
            { 10000, 20000, 30000, 40000, 50000, 60000, 70000, 80000, 90000, 999999 }
        };
        this.c_Ai = new int[] { 20000, 20000, 20000, 40000, 60000, 50000, 60000, 80000 };
        this.aT = 0;
        this.aU = 10;
        this.f_i = 1;
        this.g_i = 0;
        this.h_i = 0;
        this.i_i = 0;
        this.d_z = true;
        this.b_AAi = new int[][] {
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
        this.a_LString = "";
        this.c_AAi = new int[][] {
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
        this.d_AAi = new int[][] {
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
        this.e_AAi = new int[][] {
            { 1, 9, 1 },
            { 1, 24, 1 },
            { 2, 39, 5 },
            { 3, 54, 25 },
            { 4, 69, 100 },
            { 5, 84, 500 },
            { 7, 99, 1000 },
            { 10, 150, 2500 }
        };
        this.a_AAAi = new int[][][] {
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
        this.a_AAb = new byte[][] { { 4, 3, 2 }, { -56, 100, 2 }, { 2, 2, 2 } };
        this.f_AAi = new int[][] {
            { 1, 10000, 5000, 0, 0, 0 },
            { 1, 10000, 5000, 0, 1, 1 },
            { 1, 10000, 5000, 1, 0, 0 },
            { 1, 10000, 5000, 2, 0, 0 },
            { 1, 10000, 5000, 0, 0, 1 }
        };
        this.b_Ab = new byte[] { 2, 5, 7, 9, 14, 19 };
        this.b_AAb = new byte[][] { { 3, 3 }, { 1, 0 }, new byte[2] };
        this.a_AAAb = new byte[][][] {
            { { 11, 7, 1, 0, 0 }, { 11, 4, 1, 0, 0 }, { 11, 4, 0, 1, 0 } },
            { { 25, 0, 1, 0, 0 }, { 25, 0, 1, 0, 0 }, { 25, 0, 1, 0, 0 } }
        };
        this.c_AAb = new byte[][] { { 0, 10 }, { 3, 35 }, { 5, 10 }, { 4, 10 }, { 6, 10 }, { 25, 0 }, new byte[2] };
        this.g_AAi = new int[][] { { 0, 0, 0, 100, 300, 600 }, { 0, 0, 0, 400, 800, 1200 }, { 100, 100, 100, 90, 70, 50 } };
        this.d_Ai = new int[] { 15, 30, 45, 60, 75, 90, 105, 120, 135, 150 };
        this.h_AAi = new int[][] { { 0, 1024, 20 }, { 1280, 4096, -50 } };
        this.i_AAi = new int[][] { { 64, 64, 64, 64, 0, 200, 0, 300, 600 }, { 0, 0, 200, 80, 0, 160, 450, 200, 80 } };
        this.j_AAi = new int[][] {
            {
                4112, 16, 272, 4112, 16, 4112, 257, 4096, 4097, 272, 256, 16, 1, 256, 4097, 272, 1, 4096, 257, 4096, 257, 1, 4097,
                256
            },
            {
                4112, 16, 272, 4112, 16, 4112, 257, 4096, 4097, 272, 256, 16, 1, 256, 4097, 272, 1, 4096, 257, 4096, 257, 1, 4097,
                256
            }
        };
        this.d_AAb = new byte[][] {
            { 2, 3, 4, 2, 2, 3, 2, 3, 2, 2, 4, 3, 3, 4, 2, 5, 3, 2, 2, 3, 4, 2, 4, 3 },
            { 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4 }
        };
        this.a_ALString = new String[] {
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
        this.c_Ab = new byte[] { 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65 };
        this.d_Ab = new byte[] { 20, 21, 22, 23, 24, 25 };
        this.e_Ab = new byte[] { 44, 45 };
        this.f_Ab = new byte[] { 0, 11, 11, 11, 11, 46 };
        this.g_Ab = new byte[] { 1, 12, 14, 16, 18, 47, 49 };
        this.h_Ab = new byte[] { 2, 3, 4, 5, 6, 7, 8, 9, 10, 13, 15, 17, 19, 48, 50 };
        this.i_Ab = new byte[] { 51, 52 };
        this.k_AAi = new int[][] { { 64, 111 }, { 112, 159 }, { 160, 207 }, { 208, 254 }, { 0, 255 } };
        this.e_AAb = new byte[][] {
            new byte[0],
            { 2, 1, 5, 6, 7, 8, 3, 4, 0, -1, 11, 1, 4, 7, 8, 13, 12, 7 },
            { 2, 1, 5, 6, 7, 8, 3, 4, 0, -1, 12, 1, 4, 7, 8, 12, 12, 1 },
            { 2, 1, 5, 6, 7, 8, 3, 4, 0, -1, 18, 1, 4, 4, 5, 3, 8, 4 },
            { 2, 1, 5, 6, 7, 8, 3, 4, 0, 9, 8, 1, 4, 4, 5, 10, 30, 1 },
            { 0, 0, 0, 7, 0, 8, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 127 }
        };
        this.e_Ai = new int[] { 640, 480, 480 };
        this.b_AAAi = new int[][][] {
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
        this.j_Ab = new byte[4];
        this.m_Ab = new byte[5];
        this.e_b = 0;
        this.e_z = false;
        this.c_ALString = new String[] {
            "0: Easy Mode: ", "1: Invincible: ", "2: Super Power: ", "3: Clear Mission", "4: Clear All", "5: Play Last",
            "6: Get All Items", "7: Get Orbs", " ", "8: Exit cheat screen"
        };
        this.d_ALString = new String[] { "On", "Off" };
        this.a_Az = new boolean[3];
        this.f_Ai = new int[] { 0, 6291456, 6291456, 0, 0, 6316128, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
        this.j_i = 0;
        this.a_Lb = null;
        this.b_AALString = new String[][] {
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
        this.k_i = 0;
        this.a_b = 0;
        this.c_AALString = new String[53][5];
        this.g_z = false;
        this.setFullScreenMode(true);
        this.a_La = new a(this);
    }

    private void a_v(int p1, int p2) {
        this.aQ = p2;
        this.aR = p1;
    }

    public synchronized void paint(Graphics p1) {
        this.a(p1);
    }

    public void a_v() {
        this.z(0);
        System.gc();

        try {
            Thread.sleep(10L);
        } catch (InterruptedException e2) {
        }

        DevilMayCry_J.a_LDevilMayCry_J.a();
    }

    public void run() {
        try {
            a_Lj.a_v();
            a_Lj.c(this.getKeyStates());

            if (this.f_i != 0) {
                this.h_v();
                this.h_i = this.g_i;
                this.g_i = this.f_i;
                this.f_i = 0;
                this.j_i = 0;
                this.f_v();
                this.a_LDisplayable = null;
            }

            this.g_v();
            this.s();
            a_Lj.b_v();
            this.repaint();
            this.serviceRepaints();
            this.r();

            if (4000L <= Math.abs(this.e_j - this.a_j)) {
                System.gc();
                this.a_j = System.currentTimeMillis();
            }

            s_i++;
            Display.getDisplay(DevilMayCry_J.a_LDevilMayCry_J).callSerially(this);
        } catch (Exception e2) {
        }
    }

    private void r() {
        this.d_j = this.e_j;
        this.e_j = System.currentTimeMillis();
        long v1 = this.e_j - this.d_j;
        try {
            if (v1 < 66L) {
                Thread.sleep(66L - v1);
            } else {
                Thread.sleep(5L);
            }
        } catch (Exception e2) {
        }
    }

    public void b_v() {
        a_LGraphics3D = new Graphics3D();
        this.d_v();
        this.d_i = this.getWidth();
        this.e_i = this.getHeight();
    }

    public void c_v() {
        a_ALTexture = new Texture[2];
        c_ALTexture = new Texture[1];
        this.N();
        this.r(4);
        this.a_ALAffineTrans = new AffineTrans[2];
        for (int v1 = 0; v1 < 2; v1++) {
            this.a_ALAffineTrans[v1] = new AffineTrans();
        }
        g_Ai = new int[9];
        h_Ai = new int[9];
        i_Ai = new int[9];
        j_Ai = new int[9];
        k_Ai = new int[9];
        l_Ai = new int[9];
        m_Ai = new int[9];
        n_Ai = new int[9];
        o_Ai = new int[9];
        p_Ai = new int[9];
        q_Ai = new int[9];
        r_Ai = new int[9];

        for (int v2 = 0; v2 < 9; v2++) {
            g_Ai[v2] = 0;
            h_Ai[v2] = 0;
            i_Ai[v2] = 0;
            j_Ai[v2] = 0;
            k_Ai[v2] = 0;
            l_Ai[v2] = 0;
            m_Ai[v2] = 0;
            n_Ai[v2] = 0;
            o_Ai[v2] = 0;
            p_Ai[v2] = 4096;
            q_Ai[v2] = 4096;
            r_Ai[v2] = 4096;
        }

        if (b_LAffineTrans == null) {
            b_LAffineTrans = new AffineTrans();
        }

        Vector3D v3 = new Vector3D(0, 0, 1000);
        Vector3D v4 = new Vector3D(o_i, p_i, q_i - 1000);
        Vector3D v5 = new Vector3D(0, 4096, 0);

        b_LAffineTrans.setViewTrans(v3, v4, v5);
        b_LFigureLayout = new FigureLayout();
        b_LFigureLayout.setCenter(0, 0);
        b_LFigureLayout.setScale(4096, 4096);
        b_LEffect3D = new Effect3D();
        b_LEffect3D.setLight(null);
        b_LEffect3D.setSemiTransparentEnabled(false);
        b_LEffect3D.setShading(0);
        b_LEffect3D.setSphereMap(null);
        this.t();
        this.a_j = System.currentTimeMillis();
    }

    public void d_v() {
        try {
            this.a_LImage = Image.createImage("/capcom_logo.png");
            this.O_Ai = new int[this.a_LImage.getWidth() * this.a_LImage.getHeight()];
            this.a_LImage.getRGB(
                this.O_Ai,
                0,
                this.a_LImage.getWidth(),
                0,
                0,
                this.a_LImage.getWidth(),
                this.a_LImage.getHeight()
            );
            this.b_LImage = Image.createImage("/bar.png");
            this.c_LImage = Image.createImage("/logo.png");
        } catch (Exception e2) {
        }
    }

    public void e_v() {
        a_Lg = null;
        a_Lj = null;
    }

    public void a_v(int p1) {
        this.f_i = p1;
        a.a();
    }

    public void a_v(int p1, boolean p2) {
        this.f_i = p1;
        if (p2) {
            this.c_v(0);
        }
    }

    public int a_i() {
        return this.g_i;
    }

    public int b_i() {
        return this.h_i;
    }

    public int c_i() {
        return this.i_i;
    }

    public void b_v(int p1) {
        this.i_i = p1;
    }

    public void f_v() {
        switch (this.a_i()) {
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

    public void g_v() {
        try {
            switch (this.a_i()) {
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
                    this.a_v(1, 0);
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

    public void h_v() {
        switch (this.a_i()) {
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
        if (a_z || b_z) {
            return;
        }
        a_LGraphics3D.bind(p1);

        try {
            try {
                switch (this.a_i()) {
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
                    D_i = 2;
                    this.a_v(12);
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }

        if (this.a_i() != -3) {
            this.b(p1);
        }

        if (a_z || b_z) {
            p1.setClip(0, 0, 260, this.getHeight());
            p1.setColor(0xFFFFFF);
            p1.fillRect(0, 0, this.getWidth(), this.getHeight());
        }

        a_LGraphics3D.release(p1);
    }

    private void b(Graphics p1) {
        if (this.aQ != 0) {
            this.a_La.a(p1, this.f_ALString[this.aQ - 1], 2, this.e_i - 16 + 1, 0, 4, 1, 0);
        }
        if (this.aR != 0) {
            this.a_La.a(p1, this.f_ALString[this.aR - 1], this.d_i - 2, this.e_i - 16 + 1, 0, 8, 1, 0);
        }
    }

    private synchronized void s() {
        int v1 = a_Lj.a_i();
        int v2 = 0;
        Displayable v3 = this.a_LDisplayable;

        if (v1 == 131072) {
            v2 = this.aQ;
        } else if (v1 == 262144) {
            v2 = this.aR;
        } else if (v1 == 393216) {
            v2 = this.aQ;
        }

        if (this.a_i() == -1 && v1 == 262144) {
            DevilMayCry_J.a_LDevilMayCry_J.destroyApp(false);
            DevilMayCry_J.a_LDevilMayCry_J.notifyDestroyed();
            return;
        }

        if (v2 == 9 || v2 == 10 || v2 == 11) {
            this.w_z = true;
        }

        switch (this.a_i()) {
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

    private void d_v(int p1) {
        if (p1 < 0) {
            for (int v2 = 0; v2 < 2; v2++) {
                this.a_ALAffineTrans[v2].m00 = 0;
                this.a_ALAffineTrans[v2].m01 = 0;
                this.a_ALAffineTrans[v2].m02 = 0;
                this.a_ALAffineTrans[v2].m03 = 0;
                this.a_ALAffineTrans[v2].m10 = 0;
                this.a_ALAffineTrans[v2].m11 = 0;
                this.a_ALAffineTrans[v2].m12 = 0;
                this.a_ALAffineTrans[v2].m13 = 0;
                this.a_ALAffineTrans[v2].m20 = 0;
                this.a_ALAffineTrans[v2].m21 = 0;
                this.a_ALAffineTrans[v2].m22 = 0;
                this.a_ALAffineTrans[v2].m23 = 0;
            }

            return;
        }

        this.a_ALAffineTrans[p1].m00 = 0;
        this.a_ALAffineTrans[p1].m01 = 0;
        this.a_ALAffineTrans[p1].m02 = 0;
        this.a_ALAffineTrans[p1].m03 = 0;
        this.a_ALAffineTrans[p1].m10 = 0;
        this.a_ALAffineTrans[p1].m11 = 0;
        this.a_ALAffineTrans[p1].m12 = 0;
        this.a_ALAffineTrans[p1].m13 = 0;
        this.a_ALAffineTrans[p1].m20 = 0;
        this.a_ALAffineTrans[p1].m21 = 0;
        this.a_ALAffineTrans[p1].m22 = 0;
        this.a_ALAffineTrans[p1].m23 = 0;
    }

    private void a(Graphics p1, String p2, int p3, int p4, int p5) {
        if (p5 == 0) {
            this.a_La.a(p1, p2, p3, p4, this.d_i, 4, 1, 0);
        } else if (p5 == 1) {
            this.a_La.a(p1, p2, p3, p4, this.d_i, 1, 1, 0);
        } else {
            for (int v7 = 0; v7 < p2.length(); v7 += p5) {
                int v8 = p2.length() >= v7 + p5 ? v7 + p5 : p2.length();
                this.a_La.a(p1, p2.substring(v7, v8), p3, p4, this.d_i, 4, 1, 0);
                p4 += 20;
            }
        }
    }

    private void a(Graphics p1, String p2, int p3, int p4, int p5, boolean p6, boolean p7) {
        int v8 = p7 ? 0 : 3;
        if (p5 == 0) {
            this.a_La.a(p1, p2, p3, p4, this.d_i, 4, 1, v8);
        } else if (p5 == 1) {
            this.a_La.a(p1, p2, p3, p4, this.d_i, 1, 1, v8);
        } else {
            for (int v10 = 0; v10 < p2.length(); v10 += p5) {
                int v11 = p2.length() >= v10 + p5 ? v10 + p5 : p2.length();
                this.a_La.a(p1, p2.substring(v10, v11), p3, p4, this.d_i, 4, 1, v8);
                p4 += 20;
            }
        }
    }

    private void a(Graphics p1, int p2) {
        int[][] v3 = new int[][] {
            { (this.getWidth() - e_LImage.getWidth()) / 2, 28 },
            { (this.getWidth() - e_LImage.getWidth()) / 2, 48 },
            { 127, 120 },
            { 106, 40 },
            { 0, 98 },
            new int[2]
        };
        if (e_LImage != null) {
            p1.drawImage(e_LImage, v3[p2][0], v3[p2][1], Graphics.LEFT | Graphics.TOP);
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
                    this.f_ALString[214], this.f_ALString[215], this.f_ALString[166], this.f_ALString[216], this.f_ALString[217],
                    this.f_ALString[166], this.f_ALString[218], this.f_ALString[217], this.f_ALString[224], this.f_ALString[166],
                    this.f_ALString[220], this.f_ALString[221], this.f_ALString[166], this.f_ALString[222], this.f_ALString[223],
                    this.f_ALString[224], this.f_ALString[166], this.f_ALString[225], this.f_ALString[223], this.f_ALString[226],
                    this.f_ALString[166], this.f_ALString[227], this.f_ALString[223], this.f_ALString[228]
                },
                {
                    this.f_ALString[214], this.f_ALString[215], this.f_ALString[166], this.f_ALString[229], this.f_ALString[217],
                    this.f_ALString[166], this.f_ALString[230], this.f_ALString[217], this.f_ALString[224], this.f_ALString[166],
                    this.f_ALString[231], this.f_ALString[221], this.f_ALString[166], this.f_ALString[232], this.f_ALString[223],
                    this.f_ALString[224], this.f_ALString[166], this.f_ALString[233], this.f_ALString[223], this.f_ALString[226],
                    this.f_ALString[166], this.f_ALString[227], this.f_ALString[223], this.f_ALString[221]
                },
                {
                    this.f_ALString[214], this.f_ALString[215], this.f_ALString[166], this.f_ALString[234], this.f_ALString[217],
                    this.f_ALString[166], this.f_ALString[235], this.f_ALString[217], this.f_ALString[224], this.f_ALString[166],
                    this.f_ALString[236], this.f_ALString[221], this.f_ALString[166], this.f_ALString[237], this.f_ALString[223],
                    this.f_ALString[224], this.f_ALString[166], this.f_ALString[238], this.f_ALString[223], this.f_ALString[226],
                    this.f_ALString[166], this.f_ALString[227], this.f_ALString[223], this.f_ALString[221]
                }
            },
            {
                {
                    this.f_ALString[239], this.f_ALString[240], this.f_ALString[166], this.f_ALString[241], this.f_ALString[242],
                    this.f_ALString[166], this.f_ALString[243], this.f_ALString[244], this.f_ALString[166], this.f_ALString[245],
                    this.f_ALString[246], this.f_ALString[247], this.f_ALString[166], this.f_ALString[248], this.f_ALString[246],
                    this.f_ALString[228]
                },
                {
                    this.f_ALString[239], this.f_ALString[240], this.f_ALString[166], this.f_ALString[241], this.f_ALString[242],
                    this.f_ALString[166], this.f_ALString[243], this.f_ALString[244], this.f_ALString[166], this.f_ALString[245],
                    this.f_ALString[246], this.f_ALString[247], this.f_ALString[166], this.f_ALString[249], this.f_ALString[246],
                    this.f_ALString[226]
                },
                {
                    this.f_ALString[239], this.f_ALString[240], this.f_ALString[166], this.f_ALString[245], this.f_ALString[246],
                    this.f_ALString[247], this.f_ALString[166], this.f_ALString[250], this.f_ALString[246], this.f_ALString[226]
                }
            }
        };
        int v4 = p2 == 0 ? A_Ai[1] : A_Ai[2];

        this.a(p1, p2 == 0 ? this.f_ALString[12 + v4] : this.f_ALString[15 + v4], 0);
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
                        v7 += this.c_AAi[v14][2] - 2;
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
                        v11 += this.c_AAi[v18][2] - 2;
                    }
                }
            }

            this.n(a_LGraphics3D);
        } catch (Exception e2) {
        }

        a_LGraphics3D.flush();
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
            int v8 = this.c_AAi[p3 + v7][4];
            int v9 = this.c_AAi[p3 + v7][5];

            switch (p2) {
                case 1:
                    v6 = this.a_Lh.k[A_Ai[p2]];
                    v5[0] = this.f_ALString[12 + v7];
                    v5[1] = this.f_ALString[18 + A_Ai[p2]];
                    break;
                case 2:
                    v6 = this.a_Lh.l[A_Ai[p2]];
                    v5[0] = this.f_ALString[15 + v7];
                    v5[1] = this.f_ALString[21 + A_Ai[p2]];
                    break;
                case 0:
                    v6 = this.a_Lh.m[A_Ai[p2]];
                    v5[0] = this.f_ALString[24 + v7];
                    v5[1] = this.f_ALString[29 + A_Ai[p2]];
                    break;
                default:
                    break;
            }

            if (A_Ai[p2] == v7) {
                for (int v15 = v8 + this.c_AAi[p3 + v7][2] + 4; v15 < this.getWidth() - 9; v15++) {
                    int v16 = v15 - v8 + this.c_AAi[p3 + v7][2] + 4;
                    if (v16 > 255) {
                        v16 = 255;
                    }
                    p1.setColor(v16 << 16);
                    p1.fillRect(v15, v9, 1, this.c_AAi[p3 + v7][3]);
                }
            }

            p1.setColor(0xFFFFFF);

            if (this.b_z(p3 + v7 - 85)) {
                this.e_v(p3 + v7);
                this.a(
                    p1,
                    v5[0],
                    v8 + this.c_AAi[p3 + v7][2] + 10,
                    v9 + ((this.c_AAi[p3 + v7][3] - 18) >> 1),
                    0,
                    true,
                    true
                );
            } else {
                this.a(93, v8, v9);
                this.a(
                    p1,
                    "??????",
                    v8 + this.c_AAi[p3 + v7][2] + 10,
                    v9 + ((this.c_AAi[p3 + v7][3] - 18) >> 1),
                    0,
                    true,
                    true
                );
            }

            p1.setColor(A_Ai[p2] == v7 ? 0xFF0000 : 0xFFFFFF);
            p1.fillRect(9, v9 + this.c_AAi[p3 + v7][3], this.getWidth() - 18, 1);
        }

        this.a(
            p1,
            new String[] { this.f_ALString[148] + this.f_ALString[168] + (v6 + 1), v5[1] },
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
        String[] v3 = new String[] { "[scr]" + this.f_ALString[43 + p2] };
        a v4 = this.a_La;
        int v5 = a.a_i(this.f_ALString[43 + p2]) <= this.d_i - 2 ? 1 : 4;

        this.a_La.a(p1, 1, this.e_i - 18 - 18 - 3, this.d_i - 2, 1, v3, false, v5, 0);
    }

    private void d(Graphics p1) {
        p1.setColor(0xFFFFFF);

        String[] v2 = new String[2];
        int v3 = 0;

        try {
            for (; v3 < 3; v3++) {
                if ((a_ALf[z_i].b[v3 * 5 + 1] & 0xff) != G_Ai[0]) {
                    continue;
                }

                if (a_ALf[z_i].b[v3 * 5] == -1) {
                    v2[0] = this.f_ALString[31];
                    v2[1] = this.f_ALString[166] + this.f_ALString[37];
                    break;
                }

                if (a_ALf[z_i].b[v3 * 5 + 3] <= 0) {
                    continue;
                }
                v2[0] = this.f_ALString[31 + a_ALf[z_i].b[v3 * 5 + 3]];

                if (a_ALf[z_i].b[v3 * 5 + 3] == 3) {
                    v2[1] = a_ALf[z_i].b[v3 * 5 + 4] + this.f_ALString[166] + this.f_ALString[31 + a_ALf[z_i].b[v3 * 5 + 3] + 6];
                    break;
                }

                if (a_ALf[z_i].b[v3 * 5 + 3] == 1) {
                    v2[1] = a_ALf[z_i].b[v3 * 5 + 4] + this.f_ALString[166] + this.f_ALString[31 + a_ALf[z_i].b[v3 * 5 + 3] + 6];
                    break;
                }

                v2[1] = this.f_ALString[31 + a_ALf[z_i].b[v3 * 5 + 3] + 6];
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
                new String[] { this.f_ALString[52 + (W - 1)] + this.f_ALString[166] + this.f_ALString[157] },
                224,
                3,
                4,
                4
            );
        }
    }

    private void a(Graphics p1, int p2, int p3, boolean p4) {
        int v5 = this.c_AAi[42][2];
        int v6 = this.c_AAi[42][3];
        int[] v7 = new int[10];
        int[][] v8 = new int[2][50];

        for (int v9 = 0; v9 < 10; v9++) {
            v7[v9] = 0;
        }
        p1.setColor(0xFFFFFF);
        boolean v10 = true;
        for (int v11 = 0; v11 < 50; v11++) {
            if (this.a_Lh.a_Ab[v11] != 2) {
                v10 = false;
                break;
            }
        }

        for (int v13 = 0; v13 < 50; v13++) {
            v7[a_ALi[v13].a_Ab[0]]++;
        }

        for (int v15 = 0; v15 < 50; v15++) {
            v8[0][v15] = 15 + (a_ALi[v15].a_Ab[0] - a_ALi[0].a_Ab[0]) * 23;
            v8[1][v15] = 120 - (v7[a_ALi[v15].a_Ab[0]] + (v7[a_ALi[v15].a_Ab[0]] - 1)) * 6 / 2 + a_ALi[v15].a_Ab[1] * 2 * 6;
        }

        byte v16 = 0;
        for (int v17 = 9; v17 >= 0; v17--) {
            if (this.a_Lh.d_Ab[v17] != 0) {
                v16 = this.a_Lh.d_Ab[v17];
                break;
            }
        }

        for (int v19 = 0; v19 < 50; v19++) {
            int v24 = v10 ? 44 : 43;
            if (v16 == v19 && p3 < 0) {
                if (!v10) {
                    v24 = 43;
                }
            } else if (this.c_z(v19)) {
                if (!v10) {
                    v24 = 48;
                }
            } else if (this.a_Lh.a_Ab[v19] == 2) {
                v24 = 44;
            } else {
                v24 = 42 + this.a_Lh.a_Ab[v19];
                if (v24 == 46) {
                    v24 = 45;
                }
            }

            if (p2 >= 0 && v19 == a_ALi[x_i].a_Ab[2 + p2] && s_i % 15 < 10) {
                v24 = p2 == 1 && !p4 ? 46 : 43;
            }

            if (p3 >= 0) {
                if (a_ALi[p3].a_Ab[3] != -1) {
                    if ((v19 == p3 || v19 == a_ALi[p3].a_Ab[3]) && s_i % 15 < 10) {
                        v24 = 43;
                    }
                } else if ((v19 == p3 || v19 == a_ALi[p3].a_Ab[2]) && s_i % 15 < 10) {
                    v24 = 43;
                }
            }

            if (v24 == 44 && this.a_Lh.b_Ab[v19] <= 2) {
                v24 = 47;
            }
            this.a(v24, v8[0][v19] - (this.c_AAi[v24][2] >> 1), v8[1][v19] - (this.c_AAi[v24][3] >> 1));
        }

        this.n(a_LGraphics3D);
        a_LGraphics3D.flush();

        if (p3 >= 0) {
            byte v22 = a_ALi[p3].a_Ab[3];
            if (v22 == -1) {
                v22 = a_ALi[p3].a_Ab[2];
            }
            p1.setColor(s_i % 15 >= 10 ? 0x606060 : 0xE50000);
            p1.drawLine(v8[0][p3] + (v5 >> 1) - 1, v8[1][p3], v8[0][p3] + (v5 >> 1), v8[1][p3]);
            p1.drawLine(v8[0][p3] + (v5 >> 1), v8[1][p3], v8[0][v22] - (v5 >> 1) - 1, v8[1][v22]);
            p1.drawLine(v8[0][v22] - (v5 >> 1) - 1, v8[1][v22], v8[0][v22] - (v5 >> 1), v8[1][v22]);
        } else {
            for (int v21 = 0; v21 < 50; v21++) {
                if (this.a_Lh.a_Ab[v21] == 0) {
                    continue;
                }

                for (int v27 = 0; v27 < 2; v27++) {
                    byte v31 = a_ALi[v21].a_Ab[2 + v27];
                    if (v31 <= 0) {
                        continue;
                    }

                    if (this.c_z(v21) && this.c_z(v31) && this.a_Lh.a_Ab[v31] != 0) {
                        if (v10) {
                            continue;
                        }
                        p1.setColor(0xFFFFFF);
                    } else {
                        if (x_i != v21 || p2 != v27) {
                            continue;
                        }
                        p1.setColor(s_i % 15 >= 10 ? 0x606060 : 0xE50000);
                    }

                    p1.drawLine(v8[0][v21] + (v5 >> 1) - 2, v8[1][v21], v8[0][v21] + (v5 >> 1), v8[1][v21]);
                    p1.drawLine(v8[0][v21] + (v5 >> 1), v8[1][v21], v8[0][v31] - (v5 >> 1) - 1, v8[1][v31]);
                    p1.drawLine(v8[0][v31] - (v5 >> 1) - 1, v8[1][v31], v8[0][v31] - (v5 >> 1) + 1, v8[1][v31]);
                }
            }
        }

        if (p3 < 0) {
            this.a(49, v8[0][x_i] + this.c_AAi[49][4], v8[1][x_i] + this.c_AAi[49][5]);
        }

        for (int v26 = 2; v26 < 7; v26++) {
            if (this.a_Lh.n[v26] < 1) {
                continue;
            }
            this.a(50, this.c_AAi[50][4] + this.c_AAi[50][2] * v26, this.c_AAi[50][5] - 50);
            this.n(a_LGraphics3D);
            a_LGraphics3D.flush();
            if (this.a_Lh.n[v26] == 2) {
                this.a(97, this.c_AAi[50][4] + this.c_AAi[50][2] * v26, this.c_AAi[50][5] - 50);
            }
        }

        this.n(a_LGraphics3D);
        a_LGraphics3D.flush();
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

    private String[] a_ALString() {
        String[] v1 = new String[6];
        int v2;

        if (x_i >= 50) {
            v1[0] = a_Lm.b[0];
            v2 = 1;
        } else {
            v2 = 1;
            v1[0] = this.f_ALString[58 + a_Lm.a_Ab[6]];
            if (a_Lm.a_Ab[6] <= 0) {
            }

            byte v4 = 0;
            int v7;

            if (a_Lm.a_Ab[8] == 1) {
                v7 = a_Lm.a_Ab[9];
            } else if (a_Lm.a_Ab[8] != 3) {
                v7 = v4;
            } else {
                v7 = a_Lm.a_Ab[9] * 10;
            }

            String v9 = "";
            if (v7 > 0) {
                v9 = v9 + v7 + this.f_ALString[166];
            }

            if (a_Lm.a_Ab[8] == 1) {
                v1[v2++] = v9 + this.f_ALString[68 + a_Lm.a_Ab[8]];
            } else if (a_Lm.a_Ab[8] == 3) {
                v1[v2++] = v9 + this.f_ALString[68 + a_Lm.a_Ab[8]];
            } else {
                v1[v2++] = this.f_ALString[68 + a_Lm.a_Ab[8]];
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
        int v3 = m_AAi[0][2] * v2[0][2] / m_AAi[0][3];
        int v4 = Math.abs(s_i % 21 - 10);

        if (v3 < v2[0][2] * 2 / 10) {
            p1.setColor(a_Lm.a_Ab[6] == 7 ? this.a_i(11184810, 9578383, v4, 10) : 12267302);
            p1.fillRect(v2[0][0], v2[0][1], v3, v2[0][3]);
            p1.setColor(a_Lm.a_Ab[6] == 7 ? this.a_i(13421772, 11035816, v4, 10) : 15688547);
            p1.fillRect(v2[0][0], v2[0][1] + 1, v3, v2[0][4]);
            p1.setColor(a_Lm.a_Ab[6] == 7 ? this.a_i(16777215, 12422335, v4, 10) : 16759229);
            p1.fillRect(v2[0][0], v2[0][1] + 2, v3, v2[0][5]);
        } else {
            p1.setColor(a_Lm.a_Ab[6] == 7 ? this.a_i(11184810, 9578383, v4, 10) : 5483828);
            p1.fillRect(v2[0][0], v2[0][1], v3, v2[0][3]);
            p1.setColor(a_Lm.a_Ab[6] == 7 ? this.a_i(13421772, 11035816, v4, 10) : 9757296);
            p1.fillRect(v2[0][0], v2[0][1] + 1, v3, v2[0][4]);
            p1.setColor(a_Lm.a_Ab[6] == 7 ? this.a_i(16777215, 12422335, v4, 10) : 13893561);
            p1.fillRect(v2[0][0], v2[0][1] + 2, v3, v2[0][5]);
        }

        this.e_v(15);
        this.e_v(16);

        if (J_Ai[0] != -1) {
            int v17 = m_AAi[1][2] * v2[1][2] / m_AAi[1][3];
            p1.setColor(0xAA0000);
            p1.fillRect(v2[1][0], v2[1][1], v17, v2[1][3]);
            p1.setColor(0xDA0000);
            p1.fillRect(v2[1][0], v2[1][1] + 1, v17, v2[1][4]);
            this.e_v(33);
            this.e_v(34);
            this.a(34, (this.c_AAi[34][2] - 2) * 1 + this.c_AAi[34][4], this.c_AAi[34][5]);
            this.a(34, (this.c_AAi[34][2] - 2) * 2 + this.c_AAi[34][4], this.c_AAi[34][5]);
            this.e_v(35);
        }
    }

    private int a_i(int p1, int p2, int p3, int p4) {
        return (((((p1 & 0xff0000) >> 16) * p3 + ((p2 & 0xff0000) >> 16) * (p4 - p3)) / p4) << 16) | (((((p1 & 0xff00) >> 8) * p3 + ((p2 & 0xff00) >> 8) * (p4 - p3)) / p4) << 8) | ((((p1 & 0xff) >> 0) * p3 + ((p2 & 0xff) >> 0) * (p4 - p3)) / p4);
    }

    private void g(Graphics p1) {
        int[] v2 = new int[] { C_Ai[1] / 10000 % 10, C_Ai[1] / 1000 % 10, C_Ai[1] / 100 % 10, C_Ai[1] / 10 % 10, C_Ai[1] % 10 };
        boolean v3 = false;

        for (int v4 = 0; v4 < 5; v4++) {
            if (v2[v4] != 0 || v4 == 4) {
                v3 = true;
            }
            if (v3) {
                this.a(4 + v2[v4], (this.c_AAi[4][2] - 1) * v4 + this.c_AAi[4][4], this.c_AAi[4][5]);
            }
        }

        this.e_v(17);
    }

    private void h(Graphics p1) {
        if (a_Lm.a_Ab[8] == 1) {
            int v2 = a_Lm.a_Ab[9] - C_Ai[4];
            if (v2 < 0) {
                v2 = 0;
            }
            int[] v4 = new int[] { 35, 226 };
            for (int v5 = 0; v5 < (v2 < 100 ? 0 : 1) + (v2 < 10 ? 0 : 1) + 1; v5++) {
                if (v5 == 2) {
                    this.a(4 + v2 / 100, v4[0], v4[1]);
                }
                if (v5 == 1) {
                    this.a(4 + v2 % 100 / 10, v4[0] + this.c_AAi[4][2], v4[1]);
                }
                if (v5 == 0) {
                    this.a(4 + v2 % 10, v4[0] + this.c_AAi[4][2] + this.c_AAi[4][2], v4[1]);
                }
            }

            this.e_v(38);
        }
    }

    private void i(Graphics p1) {
        this.a(85 + this.a_Lh.e_Ab[1], 8, 262);
        this.a(88 + this.a_Lh.e_Ab[2], 48, 262);
        p1.drawRegion(
            f_LImage,
            0,
            this.a_Lh.e_Ab[0] * 40,
            100,
            40,
            Sprite.TRANS_NONE,
            this.d_i - 100,
            260,
            Graphics.LEFT | Graphics.TOP
        );
    }

    private void j(Graphics p1) {
        if (a_Lm.a_Ab[6] == 1) {
            int[][] v2 = new int[][] { { 19, 226 }, { 50, 226 }, { 83, 226 }, { 43, 229, 74, 229 }, { 115, 226 }, { 127, 226 } };
            int v3 = (a_Lm.a_Ab[7] & 0xff) * 10 * 10 - C_Ai[0];

            if (v3 < 0) {
                v3 = 0;
            }
            this.a(4 + v3 / 600 / 10, v2[0][0], v2[0][1]);
            this.a(4 + v3 / 600 % 10, v2[0][0] + this.c_AAi[4][2], v2[0][1]);
            this.a(4 + v3 / 10 % 60 / 10, v2[1][0], v2[1][1]);
            this.a(4 + v3 / 10 % 60 % 10, v2[1][0] + this.c_AAi[4][2], v2[1][1]);
            this.a(4 + v3 % 10, v2[2][0], v2[2][1]);

            if (J_Ai[0] == -1 || m_AAi[1][1] != 0) {
                if (v3 != 0 && b_b == 0) {
                    this.a(4 + (1 + 3 * (s_i % 3)), v2[2][0] + this.c_AAi[4][2], v2[2][1]);
                } else {
                    this.a(4, v2[2][0] + this.c_AAi[4][2], v2[2][1]);
                }
            } else {
                this.a(4, v2[2][0] + this.c_AAi[4][2], v2[2][1]);
            }

            this.a(14, v2[3][0], v2[3][1]);
            this.a(14, v2[3][2], v2[3][3]);
            this.e_v(v3 < 300 ? 37 : 36);
        }
    }

    private void k(Graphics p1) {
        int[] v2 = new int[] { 179, 68, 39, 2 };
        if (z_Ai[0] != 0) {
            int v3 = z_Ai[0] - 1;
            if (z_Ai[2] >= 8) {
                int v4 = (z_Ai[1] - this.e_AAi[v3][1]) * v2[2] / (this.e_AAi[z_Ai[0]][1] - this.e_AAi[v3][1]);
                if (v4 < v2[2] * 4 / 10) {
                    p1.setColor(0xE50000);
                } else {
                    p1.setColor(0xE5A700);
                }
                p1.fillRect(v2[0], v2[1], v4, v2[3]);
                this.e_v(18);
            }

            if (z_Ai[2] >= 0) {
                if (z_Ai[2] < 4) {
                    this.a(
                        19 + v3,
                        this.c_AAi[19 + v3][4] + (4 - z_Ai[2]) * 50,
                        this.c_AAi[19 + v3][5] - (4 - z_Ai[2]) * 2,
                        4,
                        0
                    );
                } else if (z_Ai[2] < 8) {
                    this.a(19 + v3, this.c_AAi[19 + v3][4], this.c_AAi[19 + v3][5], 8 - z_Ai[2], 0);
                } else {
                    this.e_v(19 + v3);
                }
            }

            if (z_Ai[2] >= 4) {
                if (z_Ai[2] < 8) {
                    this.a(
                        26 + v3,
                        this.c_AAi[26 + v3][4] + (8 - z_Ai[2]) * 50,
                        this.c_AAi[26 + v3][5] - (8 - z_Ai[2]) * 2,
                        8,
                        0
                    );
                } else if (z_Ai[2] < 12) {
                    this.a(26 + v3, this.c_AAi[26 + v3][4], this.c_AAi[26 + v3][5], 12 - z_Ai[2], 0);
                } else {
                    this.e_v(26 + v3);
                }
            }
        }
    }

    private AffineTrans a_LAffineTrans(int p1) {
        AffineTrans v2 = new AffineTrans();
        AffineTrans v3 = new AffineTrans();
        AffineTrans v4 = new AffineTrans();
        AffineTrans v5 = new AffineTrans();

        v5.m00 = p_Ai[p1];
        v5.m01 = 0;
        v5.m02 = 0;
        v5.m03 = g_Ai[p1];
        v5.m10 = 0;
        v5.m11 = q_Ai[p1];
        v5.m12 = 0;
        v5.m13 = h_Ai[p1];
        v5.m20 = 0;
        v5.m21 = 0;
        v5.m22 = r_Ai[p1];
        v5.m23 = -i_Ai[p1];
        v2.rotationX(m_Ai[p1]);
        v3.rotationY(n_Ai[p1]);
        v4.rotationZ(o_Ai[p1]);
        v2.multiply(v3, v2);
        v2.multiply(v2, v4);
        v5.multiply(v5, v2);
        return v5;
    }

    private void a_v(int p1, int p2, int p3, int p4) {
        c_LAffineTrans = this.a_LAffineTrans(p1);

        if (p2 != 0) {
            g_Ai[p1] += (c_LAffineTrans.m00 * p2) >> 12;
            h_Ai[p1] += (c_LAffineTrans.m10 * p2) >> 12;
            i_Ai[p1] -= (c_LAffineTrans.m20 * p2) >> 12;
        }

        if (p3 != 0) {
            g_Ai[p1] += (c_LAffineTrans.m01 * p3) >> 12;
            h_Ai[p1] += (c_LAffineTrans.m11 * p3) >> 12;
            i_Ai[p1] -= (c_LAffineTrans.m21 * p3) >> 12;
        }

        if (p4 != 0) {
            g_Ai[p1] += (c_LAffineTrans.m02 * p4) >> 12;
            h_Ai[p1] += (c_LAffineTrans.m12 * p4) >> 12;
            i_Ai[p1] -= (c_LAffineTrans.m22 * p4) >> 12;
        }
    }

    private void a(Graphics3D p1) {
        for (int v2 = 0; v2 < 4; v2++) {
            if (m_AAi[v2][0] < 0 || !b_Az[v2] || m_AAi[v2][13] == 1) {
                continue;
            }
            if (J_Ai[0] == -1) {
                a_ALFigure[m_AAi[v2][0]].setPosture(a_ALActionTable[m_AAi[v2][0]], s_Ai[v2], u_Ai[v2] * 65536);
            } else {
                a_ALFigure[v2].setPosture(a_ALActionTable[v2], s_Ai[v2], u_Ai[v2] * 65536);
            }
            this.d_v(0);
            c_LAffineTrans = this.a_LAffineTrans(v2);
            this.a_ALAffineTrans[0].multiply(a_LAffineTrans, c_LAffineTrans);
            a_LFigureLayout.setAffineTrans(this.a_ALAffineTrans[0]);
            if (J_Ai[0] == -1) {
                p1.renderFigure(a_ALFigure[m_AAi[v2][0]], 0, 0, a_LFigureLayout, a_LEffect3D);
            } else {
                p1.renderFigure(a_ALFigure[v2], 0, 0, a_LFigureLayout, a_LEffect3D);
            }
        }
    }

    private void b(Graphics3D p1) {
        try {
            if (K_Ai[1] == 1) {
                a_ALFigure[6].setPosture(a_ALActionTable[5], s_Ai[5], u_Ai[5] * 65536);
                c_LAffineTrans = this.a_LAffineTrans(7);
                this.d_v(0);
                this.a_ALAffineTrans[0].multiply(a_LAffineTrans, c_LAffineTrans);
                a_LFigureLayout.setAffineTrans(this.a_ALAffineTrans[0]);
                p1.renderFigure(a_ALFigure[6], 0, 0, a_LFigureLayout, a_LEffect3D);
                if (b_b == 0) {
                    u_Ai[5]++;
                }
                int v2 = a_ALActionTable[5].getNumFrame(s_Ai[5]);
                if (u_Ai[5] * 65536 > v2) {
                    K_Ai[1] = 0;
                }
            }
        } catch (Exception e2) {
        }
    }

    private void c(Graphics3D p1) {
        this.d_v(0);
        c_LAffineTrans = this.a_LAffineTrans(4);
        this.a_ALAffineTrans[0].multiply(a_LAffineTrans, c_LAffineTrans);
        a_LFigureLayout.setAffineTrans(this.a_ALAffineTrans[0]);
        p1.renderFigure(a_ALFigure[5], 0, 0, a_LFigureLayout, a_LEffect3D);
    }

    private void a(Graphics3D p1, int p2) {
        Vector3D v3 = new Vector3D(0, 0, 1000);
        Vector3D v4 = new Vector3D(0, 0, -1000);
        Vector3D v5 = new Vector3D(0, 4096, 0);

        a_LAffineTrans.setViewTrans(v3, v4, v5);
        this.d_v(0);
        this.d_v(1);
        this.a_ALAffineTrans[1].m00 = 4096;
        this.a_ALAffineTrans[1].m11 = 4096;
        this.a_ALAffineTrans[1].m22 = 4096;
        this.a_ALAffineTrans[0].multiply(a_LAffineTrans, this.a_ALAffineTrans[1]);
        a_LFigureLayout.setAffineTrans(this.a_ALAffineTrans[0]);

        int[] v7;
        Vector3D[] v6 = new Vector3D[] {
            new Vector3D((v7 = new int[] { -620, 620, -800, 800 })[0], v7[2], -50), new Vector3D(v7[1], v7[2], -50),
            new Vector3D(v7[1], v7[3], -50), new Vector3D(v7[0], v7[3], -50)
        };
        int[] v8 = new int[] { v6[0].x, v6[0].y, v6[0].z, v6[1].x, v6[1].y, v6[1].z, v6[2].x, v6[2].y, v6[2].z, v6[3].x, v6[3].y, v6[3].z };
        int[][] v9 = new int[][] { { 16711680 }, { 11141120 }, new int[1], { 16775065 }, { 16773632 }, { 7196662 }, { 44783 } };
        int[] v10 = new int[] { 67110944 };

        p1.renderPrimitives(null, 0, 0, a_LFigureLayout, a_LEffect3D, v10[0], 1, v8, this.a_Ai, this.a_Ai, v9[p2]);
    }

    private void a(Graphics3D p1, int p2, int p3, int p4, boolean p5, boolean p6, boolean p7) {
        this.d_v(0);
        this.d_v(1);
        this.a_ALAffineTrans[1].m00 = 4096;
        this.a_ALAffineTrans[1].m11 = 4096;
        this.a_ALAffineTrans[1].m22 = 4096;
        this.a_ALAffineTrans[0].multiply(a_LAffineTrans, this.a_ALAffineTrans[1]);
        a_LFigureLayout.setAffineTrans(this.a_ALAffineTrans[0]);

        Vector3D[] v8 = new Vector3D[4];
        int[] v9 = new int[] { 500, 1600, -50 };
        int v12;
        int[] v10 = new int[] { 0, 0, 0, (v12 = a_LAffineTrans.m03), 0, 0, 0, 0, 0, 0, 0, 0 };

        v10[0] = v12;
        int v13 = a_LAffineTrans.m13;
        v10[4] = v13;
        v10[1] = v13;
        int v14 = a_LAffineTrans.m23;
        v10[5] = v14;
        v10[2] = v14;
        v10[0] -= (a_LAffineTrans.m20 * v9[2]) >> 12;
        v10[1] -= (a_LAffineTrans.m21 * v9[2]) >> 12;
        v10[2] -= (a_LAffineTrans.m22 * v9[2]) >> 12;
        v10[3] = v10[0];
        v10[4] = v10[1];
        v10[5] = v10[2];
        v10[0] -= (a_LAffineTrans.m00 * v9[0]) >> 12;
        v10[1] -= (a_LAffineTrans.m01 * v9[0]) >> 12;
        v10[2] -= (a_LAffineTrans.m02 * v9[0]) >> 12;
        v10[3] += (a_LAffineTrans.m00 * v9[0]) >> 12;
        v10[4] += (a_LAffineTrans.m01 * v9[0]) >> 12;
        v10[5] += (a_LAffineTrans.m02 * v9[0]) >> 12;
        v10[6] = v10[3];
        v10[7] = v10[4];
        v10[8] = v10[5];
        v10[9] = v10[0];
        v10[10] = v10[1];
        v10[11] = v10[2];
        v10[0] += (a_LAffineTrans.m10 * v9[1]) >> 12;
        v10[1] += (a_LAffineTrans.m11 * v9[1]) >> 12;
        v10[2] += (a_LAffineTrans.m12 * v9[1]) >> 12;
        v10[3] += (a_LAffineTrans.m10 * v9[1]) >> 12;
        v10[4] += (a_LAffineTrans.m11 * v9[1]) >> 12;
        v10[5] += (a_LAffineTrans.m12 * v9[1]) >> 12;
        v10[6] -= (a_LAffineTrans.m10 * v9[1]) >> 12;
        v10[7] -= (a_LAffineTrans.m11 * v9[1]) >> 12;
        v10[8] -= (a_LAffineTrans.m12 * v9[1]) >> 12;
        v10[9] -= (a_LAffineTrans.m10 * v9[1]) >> 12;
        v10[10] -= (a_LAffineTrans.m11 * v9[1]) >> 12;
        v10[11] -= (a_LAffineTrans.m12 * v9[1]) >> 12;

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
        p1.renderPrimitives(null, 0, 0, a_LFigureLayout, a_LEffect3D, v17[p4], 1, v10, this.a_Ai, this.a_Ai, v16);
    }

    private void d(Graphics3D p1) {
        int[] v2 = new int[] { 0, 1, 2, 1 };
        int v3 = 0;

        for (int v4 = 0; v4 < 18; v4++) {
            if (n_AAi[v4][0] >= 3) {
                v3++;
            }
        }

        if (v3 > 0) {
            this.d_v(0);
            this.d_v(1);
            this.a_ALAffineTrans[1] = this.a_LAffineTrans(4);
            this.a_ALAffineTrans[0].multiply(a_LAffineTrans, this.a_ALAffineTrans[1]);
            a_LFigureLayout.setAffineTrans(this.a_ALAffineTrans[0]);
            int v6 = 0;
            for (int v7 = 0; v7 < 18; v7++) {
                if (n_AAi[v7][0] < 3) {
                    continue;
                }

                int v9 = v6 * 12;
                int v10 = v6 * 8;
                int v11 = 100;
                int v12 = 0;

                if (n_AAi[v7][1] == 0) {
                    if (n_AAi[v7][2] >= 10) {
                        v11 *= 3;
                    }
                } else if (n_AAi[v7][1] == 1) {
                    v12 = 1;
                    if (n_AAi[v7][2] >= 1000) {
                        v11 *= 3;
                    }
                }

                int[] v15 = x_Ai;
                int[] v16 = x_Ai;
                int v17 = c_ALVector3D[v7].x;

                v16[v9 + 3] = v17;
                v15[v9] = v17;

                int[] v18 = x_Ai;
                int[] v19 = x_Ai;
                int v20 = c_ALVector3D[v7].y;

                v19[v9 + 4] = v20;
                v18[v9 + 1] = v20;

                int[] v21 = x_Ai;
                int[] v22 = x_Ai;
                int v23 = c_ALVector3D[v7].z;

                v22[v9 + 5] = v23;
                v21[v9 + 2] = v23;
                x_Ai[v9] -= (a_LAffineTrans.m00 * (v11 >> 1)) >> 12;
                x_Ai[v9 + 1] -= (a_LAffineTrans.m01 * (v11 >> 1)) >> 12;
                x_Ai[v9 + 2] -= (a_LAffineTrans.m02 * (v11 >> 1)) >> 12;
                x_Ai[v9 + 3] += (a_LAffineTrans.m00 * (v11 >> 1)) >> 12;
                x_Ai[v9 + 4] += (a_LAffineTrans.m01 * (v11 >> 1)) >> 12;
                x_Ai[v9 + 5] += (a_LAffineTrans.m02 * (v11 >> 1)) >> 12;
                x_Ai[v9 + 6] = x_Ai[v9 + 3];
                x_Ai[v9 + 7] = x_Ai[v9 + 4];
                x_Ai[v9 + 8] = x_Ai[v9 + 5];
                x_Ai[v9 + 9] = x_Ai[v9];
                x_Ai[v9 + 10] = x_Ai[v9 + 1];
                x_Ai[v9 + 11] = x_Ai[v9 + 2];
                x_Ai[v9 + 6] -= (a_LAffineTrans.m10 * v11) >> 12;
                x_Ai[v9 + 7] -= (a_LAffineTrans.m11 * v11) >> 12;
                x_Ai[v9 + 8] -= (a_LAffineTrans.m12 * v11) >> 12;
                x_Ai[v9 + 9] -= (a_LAffineTrans.m10 * v11) >> 12;
                x_Ai[v9 + 10] -= (a_LAffineTrans.m11 * v11) >> 12;
                x_Ai[v9 + 11] -= (a_LAffineTrans.m12 * v11) >> 12;
                y_Ai[v10] = this.c_AAi[v12][0];
                y_Ai[v10 + 1] = this.c_AAi[v12][1] + this.c_AAi[v12][3];
                y_Ai[v10 + 2] = this.c_AAi[v12][0] + this.c_AAi[v12][2];
                y_Ai[v10 + 3] = y_Ai[v10 + 1];
                y_Ai[v10 + 4] = y_Ai[v10 + 2];
                y_Ai[v10 + 5] = this.c_AAi[v12][1];
                y_Ai[v10 + 6] = y_Ai[v10];
                y_Ai[v10 + 7] = y_Ai[v10 + 5];
                v6++;
            }

            p1.renderPrimitives(
                c_ALTexture[0],
                0,
                0,
                a_LFigureLayout,
                a_LEffect3D,
                67121344,
                v3,
                x_Ai,
                this.a_Ai,
                y_Ai,
                this.b_Ai
            );
        }
    }

    private void e(Graphics3D p1) {
        int[] v2 = new int[] { 0, 1, 2, 1 };
        int v3 = 0;

        for (int v4 = 0; v4 < 2; v4++) {
            if (o_AAi[v4][0] >= 1) {
                v3++;
            }
        }

        if (v3 > 0) {
            this.d_v(0);
            this.d_v(1);
            this.a_ALAffineTrans[1] = this.a_LAffineTrans(4);
            this.a_ALAffineTrans[0].multiply(a_LAffineTrans, this.a_ALAffineTrans[1]);
            a_LFigureLayout.setAffineTrans(this.a_ALAffineTrans[0]);

            int[] v6 = new int[v3 * 4 * 3];
            int[] v7 = new int[v3 * 4 * 2];
            int v8 = 0;

            for (int v9 = 0; v9 < 2; v9++) {
                if (o_AAi[v9][0] < 1) {
                    continue;
                }

                int v11 = v8 * 12;
                int v12 = v8 * 8;
                int v13 = d_ALVector3D[v9].x;

                v6[v11 + 3] = v13;
                v6[v11] = v13;
                int v14 = d_ALVector3D[v9].y;
                v6[v11 + 4] = v14;
                v6[v11 + 1] = v14;
                int v15 = d_ALVector3D[v9].z;
                v6[v11 + 5] = v15;
                v6[v11 + 2] = v15;
                v6[v11] -= (a_LAffineTrans.m00 * 150) >> 12;
                v6[v11 + 1] -= (a_LAffineTrans.m01 * 150) >> 12;
                v6[v11 + 2] -= (a_LAffineTrans.m02 * 150) >> 12;
                v6[v11 + 3] += (a_LAffineTrans.m00 * 150) >> 12;
                v6[v11 + 4] += (a_LAffineTrans.m01 * 150) >> 12;
                v6[v11 + 5] += (a_LAffineTrans.m02 * 150) >> 12;
                v6[v11 + 6] = v6[v11 + 3];
                v6[v11 + 7] = v6[v11 + 4];
                v6[v11 + 8] = v6[v11 + 5];
                v6[v11 + 9] = v6[v11];
                v6[v11 + 10] = v6[v11 + 1];
                v6[v11 + 11] = v6[v11 + 2];
                v6[v11 + 6] -= (a_LAffineTrans.m10 * 300) >> 12;
                v6[v11 + 7] -= (a_LAffineTrans.m11 * 300) >> 12;
                v6[v11 + 8] -= (a_LAffineTrans.m12 * 300) >> 12;
                v6[v11 + 9] -= (a_LAffineTrans.m10 * 300) >> 12;
                v6[v11 + 10] -= (a_LAffineTrans.m11 * 300) >> 12;
                v6[v11 + 11] -= (a_LAffineTrans.m12 * 300) >> 12;
                int v17 = 39 + (s_i % (10 + v2.length) >= v2.length ? 0 : v2[s_i % (10 + v2.length)]);
                v7[v12] = this.c_AAi[v17][0];
                v7[v12 + 1] = this.c_AAi[v17][1];
                v7[v12 + 2] = this.c_AAi[v17][0] + this.c_AAi[v17][2];
                v7[v12 + 3] = v7[v12 + 1];
                v7[v12 + 4] = v7[v12 + 2];
                v7[v12 + 5] = this.c_AAi[v17][1] + this.c_AAi[v17][3];
                v7[v12 + 6] = v7[v12];
                v7[v12 + 7] = v7[v12 + 5];
                v8++;
            }

            p1.renderPrimitives(
                c_ALTexture[0],
                0,
                0,
                a_LFigureLayout,
                a_LEffect3D,
                67121344,
                v3,
                v6,
                this.a_Ai,
                v7,
                this.b_Ai
            );
        }
    }

    private void f(Graphics3D p1) {
        this.d_v(0);
        this.d_v(1);
        this.a_ALAffineTrans[1] = this.a_LAffineTrans(4);
        this.a_ALAffineTrans[0].multiply(a_LAffineTrans, this.a_ALAffineTrans[1]);
        a_LFigureLayout.setAffineTrans(this.a_ALAffineTrans[0]);

        int[] v2 = new int[24];
        int[] v3 = new int[16];
        int[] v4 = new int[3];
        int v5 = 150;

        for (int v6 = 0; v6 < 4; v6++) {
            boolean v7 = false;
            switch (m_AAi[v6][0]) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                    if (m_AAi[v6][37] <= 0) {
                        break;
                    }
                    v7 = true;
                    v2[0] = m_AAi[v6][38];
                    v2[1] = m_AAi[v6][39];
                    v2[2] = -m_AAi[v6][40];
                    if (b_b != 0) {
                        break;
                    }
                    m_AAi[v6][37]--;
                    break;
                case 5:
                    if (J_Ai[6] > 0) {
                        v7 = true;
                        v2[0] = J_Ai[7];
                        v2[1] = J_Ai[8];
                        v2[2] = -J_Ai[9];
                        if (b_b == 0) {
                            J_Ai[6]--;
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
            v2[0] -= (a_LAffineTrans.m20 * v5) >> 12;
            v2[1] -= (a_LAffineTrans.m21 * v5) >> 12;
            v2[2] -= (a_LAffineTrans.m22 * v5) >> 12;

            switch (s_i % 3) {
                case 1:
                    v2[0] += (a_LAffineTrans.m00 * 20) >> 12;
                    v2[1] += (a_LAffineTrans.m01 * 20) >> 12;
                    v2[2] += (a_LAffineTrans.m02 * 20) >> 12;
                    break;
                case 2:
                    v2[0] -= (a_LAffineTrans.m00 * 20) >> 12;
                    v2[1] -= (a_LAffineTrans.m01 * 20) >> 12;
                    v2[2] -= (a_LAffineTrans.m02 * 20) >> 12;
                    break;
                default:
                    break;
            }

            v2[3] = v2[0];
            v2[4] = v2[1];
            v2[5] = v2[2];
            v4[0] = (a_LAffineTrans.m00 * v5) >> 12;
            v4[1] = (a_LAffineTrans.m01 * v5) >> 12;
            v4[2] = (a_LAffineTrans.m02 * v5) >> 12;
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
            v4[0] = (a_LAffineTrans.m10 * v5) >> 12;
            v4[1] = (a_LAffineTrans.m11 * v5) >> 12;
            v4[2] = (a_LAffineTrans.m12 * v5) >> 12;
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
            v3[0] = this.c_AAi[2][0];
            v3[1] = this.c_AAi[2][1];
            v3[2] = this.c_AAi[2][0] + this.c_AAi[2][2];
            v3[3] = v3[1];
            v3[4] = v3[2];
            v3[5] = this.c_AAi[2][1] + this.c_AAi[2][3];
            v3[6] = v3[0];
            v3[7] = v3[5];
            p1.renderPrimitives(
                c_ALTexture[0],
                0,
                0,
                a_LFigureLayout,
                a_LEffect3D,
                67121344,
                1,
                v2,
                this.a_Ai,
                v3,
                this.b_Ai
            );
        }
    }

    private void g(Graphics3D p1) {
        int[] v2 = new int[] { 600, 2500 };
        for (int v3 = 1; v3 < 4; v3++) {
            if (m_AAi[v3][0] != 1 || s_Ai[v3] != this.e_AAb[m_AAi[v3][0]][8] || m_AAi[v3][31] > 0) {
                continue;
            }
            int v4 = u_Ai[v3];
            this.d_v(0);
            this.d_v(1);
            this.a_ALAffineTrans[1] = this.a_LAffineTrans(4);
            this.a_ALAffineTrans[0].multiply(a_LAffineTrans, this.a_ALAffineTrans[1]);
            a_LFigureLayout.setAffineTrans(this.a_ALAffineTrans[0]);

            int[] v5 = new int[12];
            int[] v6 = new int[8];

            v5[0] = g_Ai[v3];
            v5[1] = h_Ai[v3];
            v5[2] = -i_Ai[v3];
            v5[3] = v5[0];
            v5[4] = v5[1];
            v5[5] = v5[2];
            v5[0] -= (a_LAffineTrans.m00 * (v2[0] >> 1)) >> 12;
            v5[1] -= (a_LAffineTrans.m01 * (v2[0] >> 1)) >> 12;
            v5[2] -= (a_LAffineTrans.m02 * (v2[0] >> 1)) >> 12;
            v5[3] += (a_LAffineTrans.m00 * (v2[0] >> 1)) >> 12;
            v5[4] += (a_LAffineTrans.m01 * (v2[0] >> 1)) >> 12;
            v5[5] += (a_LAffineTrans.m02 * (v2[0] >> 1)) >> 12;
            v5[6] = v5[3];
            v5[7] = v5[4] + v2[1];
            v5[8] = v5[5];
            v5[9] = v5[0];
            v5[10] = v5[1] + v2[1];
            v5[11] = v5[2];
            v6[0] = this.c_AAi[3][0];
            v6[1] = this.c_AAi[3][1] + this.c_AAi[3][3];
            v6[2] = this.c_AAi[3][0] + this.c_AAi[3][2];
            v6[3] = v6[1];
            v6[4] = v6[2];
            v6[5] = this.c_AAi[3][1] + v4 * 2;
            v6[6] = v6[0];
            v6[7] = v6[5];
            p1.renderPrimitives(
                a_ALTexture[1],
                0,
                0,
                a_LFigureLayout,
                a_LEffect3D,
                67121328,
                1,
                v5,
                this.a_Ai,
                v6,
                this.b_Ai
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

        this.d_v(0);
        this.d_v(1);
        this.a_ALAffineTrans[1] = this.a_LAffineTrans(6);
        this.a_ALAffineTrans[0].multiply(a_LAffineTrans, this.a_ALAffineTrans[1]);
        a_LFigureLayout.setAffineTrans(this.a_ALAffineTrans[0]);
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
            a_ALTexture[1],
            0,
            0,
            a_LFigureLayout,
            a_LEffect3D,
            67121344,
            2,
            v4,
            this.a_Ai,
            v5,
            this.b_Ai
        );
    }

    private void i(Graphics3D p1) {
        int v2 = Math.abs((this.i_AAi[0][7] >> 1) - (s_i << 2) % this.i_AAi[0][7]) * 2;
        int[] v3 = null;
        int[] v4 = null;

        for (int v5 = 0; v5 < 3; v5++) {
            if (a_ALf[z_i].b[v5 * 5] == -1) {
                continue;
            }
            boolean v8 = false;
            if (a_ALf[z_i].b[v5 * 5 + 3] <= 0) {
                continue;
            }

            for (int v10 = v5 - 1; v10 >= 0; v10--) {
                if (a_ALf[z_i].b[v5 * 5] == a_ALf[z_i].b[v10 * 5]
                        && a_ALf[z_i].b[v5 * 5 + 1] == a_ALf[z_i].b[v10 * 5 + 1]
                        && a_ALf[z_i].b[v5 * 5 + 3] == a_ALf[z_i].b[v10 * 5 + 3]) {
                    v8 = true;
                }
            }

            if (v8) {
                continue;
            }
            if (v3 == null) {
                v3 = new int[] {
                    -this.i_AAi[0][7] + this.i_AAi[0][4], this.i_AAi[0][8] + this.i_AAi[0][5], this.i_AAi[0][6],
                    this.i_AAi[0][4] + (v2 - (this.i_AAi[0][7] >> 1)), this.i_AAi[0][8] + this.i_AAi[0][5], this.i_AAi[0][6],
                    this.i_AAi[0][4] + (v2 - (this.i_AAi[0][7] >> 1)), -this.i_AAi[0][8] + this.i_AAi[0][5], this.i_AAi[0][6],
                    -this.i_AAi[0][7] + this.i_AAi[0][4], -this.i_AAi[0][8] + this.i_AAi[0][5], this.i_AAi[0][6],
                    this.i_AAi[0][4] + (v2 - (this.i_AAi[0][7] >> 1)), this.i_AAi[0][8] + this.i_AAi[0][5], this.i_AAi[0][6],
                    this.i_AAi[0][7] + this.i_AAi[0][4], this.i_AAi[0][8] + this.i_AAi[0][5], this.i_AAi[0][6],
                    this.i_AAi[0][7] + this.i_AAi[0][4], -this.i_AAi[0][8] + this.i_AAi[0][5], this.i_AAi[0][6],
                    this.i_AAi[0][4] + (v2 - (this.i_AAi[0][7] >> 1)), -this.i_AAi[0][8] + this.i_AAi[0][5], this.i_AAi[0][6]
                };
            }
            if (v4 == null) {
                v4 = new int[] {
                    this.i_AAi[0][0], this.i_AAi[0][1] + v2 / 10, this.i_AAi[0][0] + (this.i_AAi[0][2] >> 1), this.i_AAi[0][1],
                    this.i_AAi[0][0] + (this.i_AAi[0][2] >> 1), this.i_AAi[0][1] + this.i_AAi[0][3], this.i_AAi[0][0],
                    this.i_AAi[0][1] + this.i_AAi[0][3], this.i_AAi[0][0] + (this.i_AAi[0][2] >> 1), this.i_AAi[0][1],
                    this.i_AAi[0][0] + this.i_AAi[0][2], this.i_AAi[0][1], this.i_AAi[0][0] + this.i_AAi[0][2],
                    this.i_AAi[0][1] + this.i_AAi[0][3] - v2 / 10, this.i_AAi[0][0] + (this.i_AAi[0][2] >> 1),
                    this.i_AAi[0][1] + this.i_AAi[0][3]
                };
            }
            this.d_v(0);

            AffineTrans v15 = new AffineTrans();
            AffineTrans v16 = new AffineTrans();
            int v17 = 0;
            int v18 = a_ALf[z_i].b[v5 * 5 + 1] & 0xff;
            byte v19 = a_ALf[z_i].b[v5 * 5 + 2];
            int v20 = v18 % 16 * 400 - 3200 + 200;
            int v21 = (a_Lk.a_Ab[v18] & 0xff) * 150;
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

            this.a_ALAffineTrans[0].multiply(a_LAffineTrans, v16);
            a_LFigureLayout.setAffineTrans(this.a_ALAffineTrans[0]);
            p1.renderPrimitives(
                c_ALTexture[0],
                0,
                0,
                a_LFigureLayout,
                a_LEffect3D,
                67121344,
                2,
                v3,
                this.a_Ai,
                v4,
                this.b_Ai
            );
        }
    }

    private void j(Graphics3D p1) {
        if (M_i >= 0) {
            return;
        }

        int[] v2 = new int[] { 0, 800, 80, 80 };
        int[] v3 = null;
        int[] v4 = null;

        for (int v5 = 0; v5 < 3; v5++) {
            if (G_Ai[0] == (a_ALf[z_i].b[v5 * 5 + 1] & 0xff) && s_i % 10 < 5) {
                return;
            }
            if ((a_ALf[z_i].b[v5 * 5] == -1 || a_ALf[z_i].b[v5 * 5 + 3] != 0)
                    && a_ALf[z_i].b[v5 * 5 + 3] != -1) {
                continue;
            }
            boolean v8 = false;
            for (int v9 = v5 - 1; v9 >= 0; v9--) {
                if (a_ALf[z_i].b[v5 * 5] == a_ALf[z_i].b[v9 * 5]
                        && a_ALf[z_i].b[v5 * 5 + 1] == a_ALf[z_i].b[v9 * 5 + 1]
                        && a_ALf[z_i].b[v5 * 5 + 3] == a_ALf[z_i].b[v9 * 5 + 3]) {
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
            this.d_v(0);

            AffineTrans v14 = new AffineTrans();
            AffineTrans v15 = new AffineTrans();
            int v16 = 0;
            int v17 = a_ALf[z_i].b[v5 * 5 + 1] & 0xff;
            byte v18 = a_ALf[z_i].b[v5 * 5 + 2];
            int v19 = v17 % 16 * 400 - 3200 + 200;
            int v20 = (a_Lk.a_Ab[v17] & 0xff) * 150;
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

            this.a_ALAffineTrans[0].multiply(a_LAffineTrans, v15);
            a_LFigureLayout.setAffineTrans(this.a_ALAffineTrans[0]);
            p1.renderPrimitives(null, 0, 0, a_LFigureLayout, a_LEffect3D, 50333824, 1, v3, this.a_Ai, this.a_Ai, v4);
        }
    }

    private void k(Graphics3D p1) {
        if (J_Ai[1] != 3) {
            return;
        }
        if (b_b == 0) {
            J_Ai[11]++;
        }

        int v2 = J_Ai[11] > 5 ? 5 : J_Ai[11] / 1 + 1;
        int[] v3 = new int[] { h_Ai[2], 400, 500 };

        if (J_Ai[11] > 5) {
            v3[0] -= (J_Ai[11] - 5) * 300;
        }

        if (v3[0] <= 0) {
            if (v3[0] + 300 > 0) {
                this.c_v(5);
            }

            if (v3[0] <= -5000) {
                J_Ai[1] = -1;
                return;
            }
        }

        h_Ai[3] = v3[0];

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

        this.d_v(0);

        AffineTrans v8 = new AffineTrans();
        int v9 = g_Ai[2];
        int v10 = i_Ai[2];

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
        this.a_ALAffineTrans[0].multiply(a_LAffineTrans, v8);
        a_LFigureLayout.setAffineTrans(this.a_ALAffineTrans[0]);
        p1.renderPrimitives(
            a_ALTexture[1],
            0,
            0,
            a_LFigureLayout,
            a_LEffect3D,
            50344096,
            8 * v2,
            v6,
            this.a_Ai,
            v11,
            this.b_Ai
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
        AffineTrans v7 = this.a_LAffineTrans(4);
        v6.multiply(a_LAffineTrans, v7);
        a_LFigureLayout.setAffineTrans(v6);
        AffineTrans v8 = new AffineTrans();
        v8.m22 = 4096;
        v8.m11 = 4096;
        v8.m00 = 4096;
        v8.rotationY(s_i % 8 * 512);

        for (int v9 = 0; v9 < v2.length; v9++) {
            for (int v11 = 0; v11 < v2[v9].length; v11 += 3) {
                int v13 = v9 * 4 * 3 + v11;
                v4[v13] = g_Ai[0];
                v4[v13 + 1] = v2[v9][v11 + 1] + h_Ai[0];
                v4[v13 + 2] = -i_Ai[0];
                v4[v13] += (v8.m00 * v2[v9][v11]) >> 12;
                v4[v13 + 2] += (v8.m02 * v2[v9][v11]) >> 12;
                v4[v13] += (v8.m20 * v2[v9][v11 + 2]) >> 12;
                v4[v13 + 2] += (v8.m22 * v2[v9][v11 + 2]) >> 12;
                if (v4[v13 + 1] > h_Ai[0]) {
                    v4[v13 + 1] += B_Ai[0] / 3 * 3 * 40;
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
            c_ALTexture[0],
            0,
            0,
            a_LFigureLayout,
            a_LEffect3D,
            67121344,
            v2.length,
            v4,
            this.a_Ai,
            v5,
            this.b_Ai
        );
    }

    private void m(Graphics3D p1) {
        int[] v2 = new int[] { 0, 0, 240, 256 };
        int[] v3 = new int[] { 160, 0, 95, 95 };
        int[] v4 = new int[] { 0, 0, 0, this.getWidth(), 0, 0, this.getWidth(), -this.getHeight(), 0, 0, -this.getHeight(), 0 };
        int[] v5 = new int[] { v3[0], v3[1], v3[0] + v3[2], v3[1], v3[0] + v3[2], v3[1] + v3[3], v3[0], v3[1] + v3[3] };

        this.d_v(0);
        c_LAffineTrans = this.a_LAffineTrans(4);
        this.a_ALAffineTrans[0].multiply(b_LAffineTrans, c_LAffineTrans);
        b_LFigureLayout.setAffineTrans(this.a_ALAffineTrans[0]);
        p1.renderPrimitives(
            c_ALTexture[0],
            0,
            0,
            b_LFigureLayout,
            b_LEffect3D,
            67121280,
            1,
            v4,
            this.a_Ai,
            v5,
            this.b_Ai
        );
    }

    private void b(Graphics p1, int p2, int p3, int p4) {
        int[] v5 = new int[] { 180, 10 };
        String[] v6 = new String[5];

        v6[0] = this.f_ALString != null ? this.f_ALString[203] : this.a_AALString[this.a_b][0];
        v6[1] = "";
        v6[2] = "";
        v6[3] = this.f_ALString != null ? this.f_ALString[204] : "";
        v6[4] = this.f_ALString != null ? this.f_ALString[205] : "";

        int v7 = v5[0] / 2;
        int v8 = 510 / v5[0];

        try {
            p1.setColor(0x000000);
            p1.fillRect(0, 0, this.getWidth(), this.getHeight());
            if (p4 == 3 || (p3 != 1 && this.a_i() == 7)) {
                this.a(p1, 4);
            }
            int v9 = 0;
            if (p3 != 1) {
                v9 = this.a_i() == 7 ? 75 : 60;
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
                this.a(p1, v6[p4], 0, this.e_i / 2 - 8 + 50, 1);
            } else {
                this.a(p1, v6[p4], 0, this.e_i / 2 - 36 + v9, 1);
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

    int a_i(int p1, int p2) {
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
        l_AAi = new int[50][];
        for (int v1 = 0; v1 < 50; v1++) {
            l_AAi[v1] = new int[8];
        }
        v_Ai = new int[600];
        w_Ai = new int[400];
    }

    private void e_v(int p1) {
        if (r_i >= 50) {
            return;
        }
        l_AAi[r_i][0] = this.c_AAi[p1][0];
        l_AAi[r_i][1] = this.c_AAi[p1][1];
        l_AAi[r_i][2] = this.c_AAi[p1][2];
        l_AAi[r_i][3] = this.c_AAi[p1][3];
        l_AAi[r_i][4] = this.c_AAi[p1][4];
        l_AAi[r_i][5] = -this.c_AAi[p1][5];
        l_AAi[r_i][6] = 0;
        l_AAi[r_i][7] = 0;
        r_i++;
    }

    private void a(int p1, int p2, int p3) {
        if (r_i >= 50) {
            return;
        }
        l_AAi[r_i][0] = this.c_AAi[p1][0];
        l_AAi[r_i][1] = this.c_AAi[p1][1];
        l_AAi[r_i][2] = this.c_AAi[p1][2];
        l_AAi[r_i][3] = this.c_AAi[p1][3];
        l_AAi[r_i][4] = p2;
        l_AAi[r_i][5] = -p3;
        l_AAi[r_i][6] = 0;
        l_AAi[r_i][7] = 0;
        r_i++;
    }

    private void a(int p1, int p2, int p3, int p4, int p5) {
        if (r_i >= 50) {
            return;
        }
        l_AAi[r_i][0] = this.c_AAi[p1][0];
        l_AAi[r_i][1] = this.c_AAi[p1][1];
        l_AAi[r_i][2] = this.c_AAi[p1][2];
        l_AAi[r_i][3] = this.c_AAi[p1][3];
        l_AAi[r_i][4] = p2;
        l_AAi[r_i][5] = -p3;
        l_AAi[r_i][6] = p4;
        l_AAi[r_i][7] = p5;
        r_i++;
    }

    private void n(Graphics3D p1) {
        try {
            if (r_i == 0) {
                return;
            }

            int v3 = 0;
            int v4 = 0;

            for (; v3 < r_i; v3++) {
                v_Ai[v4++] = l_AAi[v3][4] - l_AAi[v3][6];
                v_Ai[v4++] = l_AAi[v3][5] + l_AAi[v3][7];
                v_Ai[v4++] = 0;
                v_Ai[v4++] = l_AAi[v3][4] + l_AAi[v3][2] + l_AAi[v3][6];
                v_Ai[v4++] = l_AAi[v3][5] + l_AAi[v3][7];
                v_Ai[v4++] = 0;
                v_Ai[v4++] = l_AAi[v3][4] + l_AAi[v3][2] + l_AAi[v3][6];
                v_Ai[v4++] = l_AAi[v3][5] - l_AAi[v3][3] - l_AAi[v3][7];
                v_Ai[v4++] = 0;
                v_Ai[v4++] = l_AAi[v3][4] - l_AAi[v3][6];
                v_Ai[v4++] = l_AAi[v3][5] - l_AAi[v3][3] - l_AAi[v3][7];
                v_Ai[v4++] = 0;
            }

            int v5 = 0;
            int v6 = 0;

            for (; v5 < r_i; v5++) {
                w_Ai[v6++] = l_AAi[v5][0];
                w_Ai[v6++] = l_AAi[v5][1];
                w_Ai[v6++] = l_AAi[v5][0] + l_AAi[v5][2];
                w_Ai[v6++] = l_AAi[v5][1];
                w_Ai[v6++] = l_AAi[v5][0] + l_AAi[v5][2];
                w_Ai[v6++] = l_AAi[v5][1] + l_AAi[v5][3];
                w_Ai[v6++] = l_AAi[v5][0];
                w_Ai[v6++] = l_AAi[v5][1] + l_AAi[v5][3];
            }

            this.d_v(0);
            c_LAffineTrans = this.a_LAffineTrans(4);
            this.a_ALAffineTrans[0].multiply(b_LAffineTrans, c_LAffineTrans);
            b_LFigureLayout.setAffineTrans(this.a_ALAffineTrans[0]);
            p1.renderPrimitives(
                c_ALTexture[0],
                0,
                0,
                b_LFigureLayout,
                b_LEffect3D,
                67121296,
                r_i,
                v_Ai,
                this.a_Ai,
                w_Ai,
                this.b_Ai
            );
            r_i = 0;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private int a_i(int p1) {
        return J_Ai[0] == -1 ? (int) a_Lk.b[p1] : a_Lk.b[p1] + 6;
    }

    private void u() {
        if (a_Lc == null) {
            a_Lc = new c();
            a_Lc.a(A_Ai[1], A_Ai[2]);
        }
    }

    private void v() {
        if (a_Lc != null) {
            a_Lc.c_v();
            a_Lc = null;
        }
    }

    public void c_v(int p1) {
        try {
            if (j_z) {
                if (this.d_AAi[p1][0] == 0) {
                    a_Lc.a(this.d_AAi[p1][3], this.d_AAi[p1][1], this.d_AAi[p1][4] != 0);
                } else if (this.d_AAi[p1][0] == 1) {
                    a_Lc.a(this.d_AAi[p1][3], this.d_AAi[p1][4] != 0);
                }
            }

            if (this.d_AAi[p1][4] == 1) {
                a_i = p1;
            }
        } catch (Throwable e2) {
            D_i = 3;
            this.a_v(12);
        }
    }

    public void i_v() {
        try {
            a_Lc.a();
        } catch (Throwable e2) {
            D_i = 3;
            this.a_v(12);
        }
    }

    public void j_v() {
        try {
            a_Lc.b(1);
            a_Lc.b(2);
            a_Lc.b(3);
            a_i = -1;
        } catch (Throwable e2) {
            D_i = 3;
            this.a_v(12);
        }
    }

    public void k_v() {
        try {
            a_Lc.b();
        } catch (Throwable e2) {
        }
    }

    private void w() {
        int v1 = a_Lj.a_i();
        a_Lj.b_i();

        if (a_Lm.a_Ab[6] == 3 || a_Lm.a_Ab[6] == 5) {
            v1 &= ~D_Ai[1];
            int v3 = D_Ai[1];
            if (A_Ai[0] == 0) {
                v1 &= ~D_Ai[3];
                int v6 = D_Ai[3];
            }
        }

        if (m_AAi[0][14] == 0) {
            if (h_Ai[0] >= I_Ai[0] * 150 + m_AAi[0][12]) {
                h_Ai[0] -= m_AAi[0][12];

                if (h_Ai[0] > I_Ai[0] * 150 && k_Ai[0] - h_Ai[0] >= 0) {
                    if (s_Ai[0] == 2) {
                        if (u_Ai[0] <= 4) {
                            u_Ai[0] = 5;
                        }
                    } else if ((6 > t_Ai[0] || t_Ai[0] > 7)
                            && (6 > s_Ai[0] || s_Ai[0] > 8)
                            && s_Ai[0] != 13
                            && s_Ai[0] != 24
                            && s_Ai[0] != 5
                            && m_AAi[0][5] <= 0
                            && (21 > s_Ai[0] || s_Ai[0] > 23)) {
                        s_Ai[0] = 2;
                        u_Ai[0] = 5;
                    }
                }

                if (s_Ai[0] == 6 && u_Ai[0] < this.a_AAAi[A_Ai[1]][0][2] + 1) {
                    if ((v1 & D_Ai[3]) != 0) {
                        t_Ai[0] = 7;
                    }
                } else if (s_Ai[0] == 7 && u_Ai[0] < this.a_AAAi[A_Ai[1]][1][2] + 1) {
                    if ((v1 & D_Ai[3]) != 0) {
                        t_Ai[0] = 6;
                    }
                } else if ((21 > s_Ai[0] || s_Ai[0] > 23)
                        && (s_Ai[0] != 24 || A_Ai[2] != 0)
                        && !l_z
                        && m_AAi[0][1] != 0
                        && ((v1 & D_Ai[1]) != 0 || m_z)) {
                    if (h_Ai[0] - I_Ai[0] * 150 <= 750 && m_AAi[0][8] > 0) {
                        m_z = true;
                    } else {
                        l_z = true;
                        if (m_AAi[0][32] == 0) {
                            this.j_i();
                        }
                        s_Ai[0] = 13;
                        u_Ai[0] = 0;
                        t_Ai[0] = -1;
                        m_AAi[0][8] = 0;

                        if (this.a_AAAi[A_Ai[1]][7][7] == 5) {
                            m_AAi[0][12] = 360;
                            e_LVector3D.x = 0;
                            e_LVector3D.y = 0;
                            e_LVector3D.z = 0;
                            m_AAi[0][32] = 1;
                        } else {
                            m_AAi[0][12] = 120;
                        }
                    }
                }
            } else {
                h_Ai[0] = I_Ai[0] * 150;
                m_AAi[0][7] = 0;
                m_AAi[0][8] = 0;
                m_AAi[0][32] = 0;
                l_z = false;
                m_z = false;
                m_AAi[0][12] = 120;

                if (s_Ai[0] == 2) {
                    if (u_Ai[0] <= 6) {
                        u_Ai[0] = 7;
                    }
                } else if (s_Ai[0] == 13) {
                    if (u_Ai[0] <= this.a_AAAi[A_Ai[1]][7][6]) {
                        u_Ai[0] = this.a_AAAi[A_Ai[1]][7][6] + 1;
                    }
                } else if (s_Ai[0] == 24 && this.a_AAAi[A_Ai[2]][11][1] == 1) {
                    s_Ai[0] = 2;
                    u_Ai[0] = 7;
                }

                if (s_Ai[0] != 10 && s_Ai[0] != 24) {
                    m_AAi[0][27] = 0;
                }
            }
        }

        for (int v7 = 0; v7 < 4; v7++) {
            j_Ai[v7] = g_Ai[v7];
            k_Ai[v7] = h_Ai[v7];
            l_Ai[v7] = i_Ai[v7];
        }
    }

    private void x() {
        int v1 = a_Lj.a_i();
        int v2 = a_Lj.b_i();

        if (a_Lm.a_Ab[6] == 3 || a_Lm.a_Ab[6] == 5) {
            v1 &= ~D_Ai[1];
            v2 &= ~D_Ai[1];

            if (A_Ai[0] == 0) {
                v1 &= ~D_Ai[3];
                v2 &= ~D_Ai[3];
            }
        }

        if (a_Lm.a_Ab[6] == 4 || a_Lm.a_Ab[6] == 5) {
            v1 &= ~D_Ai[0];
            v2 &= ~D_Ai[0];

            if (A_Ai[0] == 1) {
                v1 &= ~D_Ai[3];
                v2 &= ~D_Ai[3];
            }
        }

        if (m_AAi[0][24] >= 0) {
            if (s_Ai[0] == 6 && u_Ai[0] < this.a_AAAi[A_Ai[1]][0][2] + 1) {
                if ((v1 & D_Ai[1]) != 0 && h_Ai[0] == I_Ai[0] * 150) {
                    t_Ai[0] = 7;
                }
            } else if (s_Ai[0] == 7
                    && u_Ai[0] < this.a_AAAi[A_Ai[1]][1][2] + 1
                    && (v1 & D_Ai[1]) != 0
                    && h_Ai[0] == I_Ai[0] * 150) {
                t_Ai[0] = 8;
            }

            v1 = 0;
        }

        boolean v16 = false;
        if (m_AAi[0][1] == 0) {
            return;
        }

        if (m_AAi[0][5] > 0) {
            m_AAi[0][5]--;
            int v17 = 640 / (12 - m_AAi[0][5]);
            if (v17 > 400) {
                v17 = 400;
            }
            this.a_v(0, 0, 0, -v17);
            return;
        }

        if (s_Ai[0] == 4) {
            return;
        }

        if ((v2 & 0xf000) == 0) {
            if (d_b >= 0) {
                d_b = -1;
            }
        } else if (d_b > 0) {
            d_b--;
        } else if (d_b < 0) {
            d_b = 3;
        }

        if ((6 <= s_Ai[0] && s_Ai[0] <= 12)
                || (13 == s_Ai[0] && this.a_AAAi[A_Ai[1]][7][7] == 5)
                || s_Ai[0] == 25
                || (15 <= s_Ai[0] && s_Ai[0] <= 17)
                || (21 <= s_Ai[0] && s_Ai[0] <= 24)
                || (26 <= s_Ai[0] && s_Ai[0] <= 28)) {
            int v19 = this.d_i();
            if (v19 >= 0) {
                switch (this.a_AAAi[A_Ai[v19 >= 10 ? 2 : 1]][v19][7]) {
                    case 1:
                        if (u_Ai[0] != this.a_AAAi[A_Ai[v19 >= 10 ? 2 : 1]][v19][8]) {
                            break;
                        }
                        this.a_v(0, 0, 0, 80);
                        break;
                    case 2:
                        if (u_Ai[0] > this.a_AAAi[A_Ai[v19 >= 10 ? 2 : 1]][v19][8]) {
                            break;
                        }
                        this.a_v(0, 0, 0, 160);
                        break;
                    case 4:
                        if (u_Ai[0] > this.a_AAAi[A_Ai[v19 >= 10 ? 2 : 1]][v19][8]) {
                            break;
                        }
                        this.a_v(0, 0, 0, -160);
                        break;
                    case 6:
                        if (u_Ai[0] >= this.a_AAAi[A_Ai[v19 >= 10 ? 2 : 1]][v19][8]
                                && u_Ai[0] < this.a_AAAi[A_Ai[v19 >= 10 ? 2 : 1]][v19][2]) {
                            this.a_v(0, 0, 0, 160);
                        }
                        break;
                    default:
                        break;
                }
            }

            if (v19 == 5 && this.a_AAAb[0][A_Ai[1]][2] == 1 && u_Ai[0] == this.a_AAAi[A_Ai[1]][5][2]) {
                this.d_i(-1, 5);
            }
        } else if (s_Ai[0] == 3) {
            if (u_Ai[0] <= 5) {
                this.a_v(0, 0, 0, 320 / u_Ai[0]);
            }
        } else if ((v2 & 0xf000) != 0) {
            if (m_AAi[0][32] != 1) {
                if ((v2 & 0xf000) == O_i && (e_LVector3D.x != 0 || e_LVector3D.z != 0) && o_z) {
                    g_Ai[0] += e_LVector3D.x;
                    i_Ai[0] += e_LVector3D.z;
                } else {
                    o_z = false;
                    e_LVector3D.x = 0;
                    e_LVector3D.y = 0;
                    e_LVector3D.z = 0;
                    int v21 = 80;
                    if (18 <= s_Ai[0] && s_Ai[0] <= 20) {
                        this.j_i();
                        v21 /= 2;
                    }

                    if ((v2 & 0x1000) != 0) {
                        e_LVector3D.x += (a_LAffineTrans.m02 * v21) >> 12;
                        e_LVector3D.z -= (a_LAffineTrans.m22 * v21) >> 12;
                    }

                    if ((v2 & 0x8000) != 0) {
                        e_LVector3D.x -= (a_LAffineTrans.m02 * v21) >> 12;
                        e_LVector3D.z += (a_LAffineTrans.m22 * v21) >> 12;
                    }

                    if ((v2 & 0x2000) != 0) {
                        e_LVector3D.x -= (a_LAffineTrans.m00 * v21) >> 12;
                        e_LVector3D.z += (a_LAffineTrans.m20 * v21) >> 12;
                    }

                    if ((v2 & 0x4000) != 0) {
                        e_LVector3D.x += (a_LAffineTrans.m00 * v21) >> 12;
                        e_LVector3D.z -= (a_LAffineTrans.m20 * v21) >> 12;
                    }

                    g_Ai[0] += e_LVector3D.x;
                    i_Ai[0] += e_LVector3D.z;
                    O_i = v2 & 0xf000;
                }
            }

            if (h_Ai[0] == I_Ai[0] * 150 && (18 > s_Ai[0] || s_Ai[0] > 20)) {
                int v29 = l.b_i(l_Ai[0] - i_Ai[0], j_Ai[0] - g_Ai[0]);
                int v30 = this.a_i(n_Ai[0], -1024 + v29);

                if (v30 < -500) {
                    n_Ai[0] += 4596;
                    n_Ai[0] %= 4096;
                } else if (v30 > 500) {
                    n_Ai[0] += 3596;
                    n_Ai[0] %= 4096;
                } else {
                    n_Ai[0] = -1024 + v29 + 4096;
                    n_Ai[0] %= 4096;
                }
            }

            if (s_Ai[0] == 0) {
                s_Ai[0] = 1;
            }
        } else {
            O_i = 0;
            if (s_Ai[0] == 1) {
                s_Ai[0] = 0;
            }
        }

        if (s_Ai[0] != 9
                && s_Ai[0] != 13
                && (s_Ai[0] != 6 || u_Ai[0] >= this.a_AAAi[A_Ai[1]][0][2] + 1)
                && (s_Ai[0] != 7 || u_Ai[0] >= this.a_AAAi[A_Ai[1]][1][2] + 1)
                && (s_Ai[0] != 8 || u_Ai[0] >= this.a_AAAi[A_Ai[1]][2][2] + 1)
                && (s_Ai[0] != 10 || u_Ai[0] >= this.a_AAAi[A_Ai[1]][4][2] + 1)
                && (s_Ai[0] != 24 || (u_Ai[0] >= this.a_AAAi[A_Ai[1]][4][2] + 1 && A_Ai[2] == 1))
                && (s_Ai[0] != 12 || u_Ai[0] >= this.a_AAAi[A_Ai[1]][6][2] + 1)
                && (15 > s_Ai[0] || s_Ai[0] > 20)
                && (21 > s_Ai[0] || s_Ai[0] > 23)
                && (26 > s_Ai[0] || s_Ai[0] > 28)
                && (s_Ai[0] != 3 || u_Ai[0] > 5)) {
            if (s_Ai[0] == 12 && u_Ai[0] == this.a_AAAi[A_Ai[1]][6][2] + 1 && (v2 & D_Ai[1]) != 0) {
                v1 |= D_Ai[2];
                e_LVector3D.x = 0;
                e_LVector3D.y = 0;
                e_LVector3D.z = 0;
                m_AAi[0][32] = 1;
            }

            if (L_Ai[0] != 1 && (v1 & D_Ai[2]) != 0) {
                boolean v33 = false;
                m_AAi[0][24] = -1;

                if (h_Ai[0] == I_Ai[0] * 150) {
                    if (s_Ai[0] != 2) {
                        m_AAi[0][7] = 1;
                        m_AAi[0][8] += 600;
                        v33 = true;
                        s_Ai[0] = 2;
                        u_Ai[0] = 0;
                        t_Ai[0] = -1;
                    }
                } else if (m_AAi[0][7] == 1) {
                    if (2660 <= n_Ai[0] && n_Ai[0] < 3484) {
                        if (G_Ai[0] % 16 - 1 < 0) {
                            v33 = true;
                        } else if (h_Ai[0] <= (a_Lk.a_Ab[G_Ai[0] - 1] & 0xff) * 150) {
                            v33 = true;
                        }
                    }

                    if (612 <= n_Ai[0] && n_Ai[0] < 1636) {
                        if (G_Ai[0] % 16 + 1 >= 16) {
                            v33 = true;
                        } else if (h_Ai[0] <= (a_Lk.a_Ab[G_Ai[0] + 1] & 0xff) * 150) {
                            v33 = true;
                        }
                    }

                    if (1636 <= n_Ai[0] && n_Ai[0] < 2660) {
                        if (G_Ai[0] - 16 < 0) {
                            v33 = true;
                        } else if (h_Ai[0] <= (a_Lk.a_Ab[G_Ai[0] - 16] & 0xff) * 150) {
                            v33 = true;
                        }
                    }

                    if ((3484 <= n_Ai[0] && n_Ai[0] < 4096) || (0 <= n_Ai[0] && n_Ai[0] < 612)) {
                        if (G_Ai[0] + 16 >= 256) {
                            v33 = true;
                        } else if (h_Ai[0] <= (a_Lk.a_Ab[G_Ai[0] + 16] & 0xff) * 150) {
                            v33 = true;
                        }
                    }

                    if (v33) {
                        m_AAi[0][7] = 0;
                        m_AAi[0][8] = 600;
                        v33 = true;
                        s_Ai[0] = 2;
                        u_Ai[0] = 0;
                        t_Ai[0] = -1;
                        m_AAi[0][12] = 120;
                    }
                }

                if (v33 && !o_z && m_AAi[0][32] == 0) {
                    e_LVector3D.x = 0;
                    e_LVector3D.z = 0;

                    if ((v2 & 0x1000) != 0) {
                        e_LVector3D.x += (a_LAffineTrans.m02 * 80) >> 12;
                        e_LVector3D.z -= (a_LAffineTrans.m22 * 80) >> 12;
                    }

                    if ((v2 & 0x8000) != 0) {
                        e_LVector3D.x -= (a_LAffineTrans.m02 * 80) >> 12;
                        e_LVector3D.z += (a_LAffineTrans.m22 * 80) >> 12;
                    }

                    if ((v2 & 0x2000) != 0) {
                        e_LVector3D.x -= (a_LAffineTrans.m00 * 80) >> 12;
                        e_LVector3D.z += (a_LAffineTrans.m20 * 80) >> 12;
                    }

                    if ((v2 & 0x4000) != 0) {
                        e_LVector3D.x += (a_LAffineTrans.m00 * 80) >> 12;
                        e_LVector3D.z -= (a_LAffineTrans.m20 * 80) >> 12;
                    }
                }
            }

            if (m_AAi[0][8] > 0) {
                g_Ai[0] += e_LVector3D.x;
                i_Ai[0] += e_LVector3D.z;
                h_Ai[0] += m_AAi[0][8];
                m_AAi[0][8] -= m_AAi[0][12];
                if (m_AAi[0][8] <= 0) {
                    m_AAi[0][8] = 0;
                }
            }

            if (m_AAi[0][24] >= 0) {
                if (((v2 & D_Ai[1]) == 0 || A_Ai[0] != 0) && ((v2 & D_Ai[0]) == 0 || A_Ai[0] != 1)) {
                    m_AAi[0][25] = m_AAi[0][24];
                    m_AAi[0][25] *= this.a_AAAb[A_Ai[0]][A_Ai[1 + A_Ai[0]]][4];
                    v16 = true;

                    if (m_AAi[0][24] != 0) {
                        s_Ai[0] = this.a_AAAb[A_Ai[0]][A_Ai[1 + A_Ai[0]]][0];
                        u_Ai[0] = this.a_AAAb[A_Ai[0]][A_Ai[1 + A_Ai[0]]][1] + 2;
                    } else if (s_Ai[0] == this.a_AAAb[A_Ai[0]][A_Ai[1 + A_Ai[0]]][0]) {
                        m_AAi[0][24] = -1;
                        m_AAi[0][25] = 0;
                        s_Ai[0] = 0;
                        u_Ai[0] = 0;
                    }
                } else if (m_AAi[0][24] != 0) {
                    m_AAi[0][24]++;
                    s_Ai[0] = this.a_AAAb[A_Ai[0]][A_Ai[1 + A_Ai[0]]][0];
                    u_Ai[0] = this.a_AAAb[A_Ai[0]][A_Ai[1 + A_Ai[0]]][1] + m_AAi[0][24] % 2;

                    if (m_AAi[0][24] >= 50) {
                        v16 = true;
                        u_Ai[0] = this.a_AAAb[A_Ai[0]][A_Ai[1 + A_Ai[0]]][1] + 2;
                    }
                }
            }

            if (m_AAi[0][25] > 0) {
                if ((v1 & D_Ai[0]) != 0
                        && A_Ai[0] == 1
                        && !v16
                        && L_Ai[0] == 0
                        && (26 > s_Ai[0] || s_Ai[0] > 28)) {
                    int v57 = n_Ai[0];
                    int v58 = this.d_i(this.j_i(), 12);

                    n_Ai[0] = v57;
                    s_Ai[0] = 26 + v58;
                    u_Ai[0] = 0;
                    t_Ai[0] = -1;
                    if (A_Ai[0] == 1) {
                        n_z = true;
                    }
                    v1 = 0;
                }

                m_AAi[0][25]--;
                if (2 <= s_Ai[0] && s_Ai[0] <= 13) {
                    m_AAi[0][25] = 0;
                }
            }

            if (s_Ai[0] != 2 || u_Ai[0] != 0) {
                if ((v1 & D_Ai[0]) != 0) {
                    if (L_Ai[0] == 0 && !l_z) {
                        int v49 = 15;
                        if ((v2 & 0xf000) != 0) {
                            v49 = 18;
                            if (A_Ai[2] == 2) {
                                v49 = 15;
                            }
                        }

                        if (h_Ai[0] > I_Ai[0] * 150) {
                            v49 = A_Ai[2] == 2 ? s_Ai[0] : 21;
                            m_AAi[0][32] = 1;
                        }

                        if ((v49 > s_Ai[0] || s_Ai[0] > v49 + 2) && (26 > s_Ai[0] || s_Ai[0] > 28)) {
                            if (v49 == 21) {
                                if (m_AAi[0][12] == 120) {
                                    m_AAi[0][12] = 3;
                                } else if (m_AAi[0][12] < 120) {
                                    m_AAi[0][12] = m_AAi[0][12] * 3;
                                    if (m_AAi[0][12] >= 120) {
                                        m_AAi[0][12] = 119;
                                    }
                                }
                            }

                            int v76 = this.d_i(this.j_i(), 10);
                            s_Ai[0] = v49 + v76;
                            u_Ai[0] = 0;
                            t_Ai[0] = -1;
                            if (A_Ai[0] == 1) {
                                n_z = true;
                            }
                        }
                    }
                } else if ((v1 & D_Ai[1]) != 0) {
                    if ((v2 & 0xf000) != 0) {
                        if (s_Ai[0] != 13 && !m_z) {
                            int v64 = n_Ai[0];
                            this.j_i();
                            int v65 = 9;
                            if ((v1 & 0xf000) != 0) {
                                v65 = 12;
                            } else if (d_b > 0) {
                                v65 = 12;
                            }

                            if (s_Ai[0] != v65) {
                                s_Ai[0] = v65;
                                u_Ai[0] = 0;
                            } else {
                                n_Ai[0] = v64;
                            }
                        }
                    } else if (s_Ai[0] != 8 && s_Ai[0] != 13 && !m_z) {
                        this.j_i();

                        if (s_Ai[0] == 6) {
                            t_Ai[0] = 7;
                        } else if (s_Ai[0] == 7) {
                            t_Ai[0] = 8;
                        } else {
                            s_Ai[0] = 6;
                            u_Ai[0] = 0;
                            Y = 2;
                        }

                        if (A_Ai[0] == 0) {
                            m_AAi[0][24] = 0;
                        }
                    }
                } else if ((v1 & D_Ai[3]) != 0) {
                    if (h_Ai[0] > I_Ai[0] * 150) {
                        boolean v54 = false;
                        m_AAi[0][32] = 1;

                        if (A_Ai[0] == 0) {
                            if (s_Ai[0] != 13 && !m_z) {
                                if (s_Ai[0] == 6) {
                                    t_Ai[0] = 7;
                                } else if (s_Ai[0] == 7) {
                                    t_Ai[0] = 6;
                                } else {
                                    s_Ai[0] = 6;
                                    u_Ai[0] = 0;
                                }

                                v54 = true;
                            }
                        } else if (A_Ai[0] == 1
                                && this.a_AAAi[A_Ai[2]][11][1] == 1
                                && m_AAi[0][27] < this.a_AAAi[A_Ai[2]][11][4]
                                && s_Ai[0] != 24) {
                            s_Ai[0] = 24;
                            u_Ai[0] = 0;
                            t_Ai[0] = -1;
                            this.d_i(-1, 11);
                            v54 = true;
                        }

                        if (v54) {
                            if (m_AAi[0][12] == 120) {
                                m_AAi[0][12] = 3;
                            } else if (m_AAi[0][12] < 120) {
                                m_AAi[0][12] = m_AAi[0][12] * 3;
                                if (m_AAi[0][12] >= 120) {
                                    m_AAi[0][12] = 119;
                                }
                            }

                            m_AAi[0][8] = 0;
                        }
                    } else {
                        int v53 = A_Ai[A_Ai[0] + 1];
                        int v62 = A_Ai[0] == 0 ? 4 : 11;

                        if (this.a_AAAi[v53][v62][1] == 0) {
                            int v75 = A_Ai[0] == 0 ? 10 : 24;
                            if (s_Ai[0] != v75) {
                                s_Ai[0] = v75;
                                u_Ai[0] = 0;
                                t_Ai[0] = -1;
                                int v79 = this.j_i();
                                m_AAi[0][27] = 0;

                                if (v75 == 24) {
                                    int v80 = this.d_i(v79, 11);
                                    if (A_Ai[2] == 2) {
                                        s_Ai[0] = 15 + v80;
                                    }
                                }
                            } else if (this.a_AAAi[v53][v62][4] > 0
                                    && this.b_AAb[v53][A_Ai[0]] <= m_AAi[0][27]
                                    && m_AAi[0][27] < 6) {
                                t_Ai[0] = v75;
                            }
                        }
                    }
                } else if (h_Ai[0] <= I_Ai[0] * 150 + m_AAi[0][12]
                        && L_Ai[0] != 1
                        && (v1 & D_Ai[4]) != 0
                        && s_Ai[0] != 3) {
                    s_Ai[0] = 3;
                    u_Ai[0] = 0;
                    t_Ai[0] = -1;

                    if ((v2 & 0xf000) != 0) {
                        int v73 = l.b_i(l_Ai[0] - i_Ai[0], j_Ai[0] - g_Ai[0]);
                        int v74 = this.a_i(n_Ai[0], -1024 + v73);

                        if (v74 < -500) {
                            n_Ai[0] += 4596;
                            n_Ai[0] %= 4096;
                        } else if (v74 > 500) {
                            n_Ai[0] += 3596;
                            n_Ai[0] %= 4096;
                        } else {
                            n_Ai[0] = -1024 + v73 + 4096;
                            n_Ai[0] %= 4096;
                        }
                    }
                }
            }
        }

        if (v16 && A_Ai[0] == 1 && m_AAi[0][24] > 0) {
            int v25 = n_Ai[0];
            int v26 = this.j_i();

            n_Ai[0] = v25;
            int v28 = this.d_i(v26, 12);
            s_Ai[0] = 26 + v28;
            u_Ai[0] = 0;
            t_Ai[0] = -1;
            if (A_Ai[0] == 1) {
                n_z = true;
            }
        }

        if (L_Ai[0] == 1) {
            this.e_i();
            m_AAi[0][26] = -1;
        }

        this.f_i();

        if (s_Ai[0] != 3 || u_Ai[0] > 6) {
            int v23 = this.h_i();
            if (v23 == -1 && U >= 0) {
                v23 = this.i_i();
            }
            if (v23 >= 0) {
                this.b(v23, true);
            }
        }

        if (v16) {
            if (s_Ai[0] == 11 && this.a_AAAb[0][A_Ai[1]][2] == 1) {
                m_AAi[0][26] = m_AAi[0][24];
            }
            m_AAi[0][24] = -1;

            if (s_Ai[0] == 11 && this.a_AAAb[A_Ai[0]][A_Ai[1 + A_Ai[0]]][3] == 1) {
                m_AAi[0][7] = 1;
                m_AAi[0][8] += 600;
                h_Ai[0] += m_AAi[0][8];
                m_AAi[0][8] -= m_AAi[0][12];
            }
        }

        if ((J_Ai[0] != 5 || m_AAi[1][2] > 0) && a_Lm.a_Ab[6] == 7 && s_i % 2 == 0) {
            m_AAi[0][2] -= a_Lm.a_Ab[7] & 0xff;
        }
    }

    private void y() {
        this.am();
        this.aj();

        for (int v1 = 1; v1 <= 3; v1++) {
            if (m_AAi[v1][0] < 0) {
                continue;
            }

            if (m_AAi[v1][31] > 0) {
                if ((m_AAi[v1][31] & (1 << X)) <= 0) {
                    continue;
                }
                m_AAi[v1][31] = 0;
            }

            if (J_Ai[0] != -1 && v1 > 1) {
                continue;
            }

            if (m_AAi[v1][14] == 0) {
                if (h_Ai[v1] >= (a_Lk.a_Ab[G_Ai[v1]] & 0xff) * 150 + m_AAi[v1][12]) {
                    h_Ai[v1] -= m_AAi[v1][12];
                } else if (m_AAi[v1][8] <= 0) {
                    h_Ai[v1] = (a_Lk.a_Ab[G_Ai[v1]] & 0xff) * 150;

                    if (s_Ai[v1] == this.e_AAb[m_AAi[v1][0]][6] && u_Ai[v1] <= this.e_AAb[m_AAi[v1][0]][14]) {
                        u_Ai[v1] = this.e_AAb[m_AAi[v1][0]][14] + 1;
                        m_AAi[v1][7] = 0;
                    }
                }
            }

            if (m_AAi[v1][14] == 0) {
                if (h_Ai[v1] >= (a_Lk.a_Ab[G_Ai[v1]] & 0xff) * 150 + m_AAi[v1][12]) {
                    h_Ai[v1] -= m_AAi[v1][12];
                }

                if (h_Ai[v1] >= (a_Lk.a_Ab[G_Ai[v1]] & 0xff) * 150 + m_AAi[v1][12]) {
                    h_Ai[v1] -= m_AAi[v1][12];

                    if (m_AAi[v1][8] <= 0
                            && s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][6]
                            && s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][2]) {
                        m_AAi[v1][12] = 120;
                        m_AAi[v1][7] = 1;
                        if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                            s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][6];
                        }
                        u_Ai[v1] = this.e_AAb[m_AAi[v1][0]][14];
                    }
                } else if (m_AAi[v1][8] <= 0) {
                    h_Ai[v1] = (a_Lk.a_Ab[G_Ai[v1]] & 0xff) * 150;

                    if (s_Ai[v1] == this.e_AAb[m_AAi[v1][0]][6] && u_Ai[v1] <= this.e_AAb[m_AAi[v1][0]][14]) {
                        u_Ai[v1] = this.e_AAb[m_AAi[v1][0]][14] + 1;
                        m_AAi[v1][7] = 0;
                    }
                }
            }

            if (m_AAi[v1][6] <= 0) {
                if (m_AAi[v1][7] > 0) {
                    if (s_Ai[v1] == this.e_AAb[m_AAi[v1][0]][6] && u_Ai[v1] == this.e_AAb[m_AAi[v1][0]][13]) {
                        if (m_AAi[v1][9] != 1) {
                            this.a_v(v1, 0, 0, 240);
                        }
                        h_Ai[v1] += m_AAi[v1][8];
                        m_AAi[v1][8] -= 120;

                        if (m_AAi[v1][8] <= 0) {
                            m_AAi[v1][8] = 0;
                            m_AAi[v1][7] = 0;
                            u_Ai[v1] = this.e_AAb[m_AAi[v1][0]][14];
                        }
                    }
                } else if (m_AAi[v1][11] > 0) {
                    m_AAi[v1][11]--;

                    if (m_AAi[v1][11] <= 0) {
                        m_AAi[v1][10] = 0;
                        m_AAi[v1][11] = 0;
                        m_AAi[v1][8] = 0;
                    }
                } else if (m_AAi[v1][10] > 0) {
                    h_Ai[v1] += m_AAi[v1][8];
                    m_AAi[v1][8] -= 120;

                    if (m_AAi[v1][8] <= 0) {
                        m_AAi[v1][11] = 3;
                        m_AAi[v1][8] = 1;
                        m_AAi[v1][12] = 0;
                    }
                } else if (m_AAi[v1][5] > 0) {
                    this.c_v(v1, 0);
                    this.a_v(v1, 0, 0, -320);
                    m_AAi[v1][5]--;
                } else if (s_Ai[v1] == this.e_AAb[m_AAi[v1][0]][3]) {
                    if (m_AAi[v1][41] == 3 && u_Ai[v1] >= this.e_AAb[m_AAi[v1][0]][17]) {
                        this.a_v(v1, 0, 0, -40);
                    }
                } else if (s_Ai[v1] == this.e_AAb[m_AAi[v1][0]][9]) {
                    if (m_AAi[v1][24] > 0) {
                        this.j(v1);
                    } else if (m_AAi[v1][17] > 0) {
                        this.a_v(v1, 0, 0, 320);
                    }
                } else if (m_AAi[v1][1] == 1) {
                    boolean v2 = false;
                    if (s_Ai[v1] == this.e_AAb[m_AAi[v1][0]][0] || s_Ai[v1] == this.e_AAb[m_AAi[v1][0]][1]) {
                        Vector3D v3 = new Vector3D(g_Ai[v1], h_Ai[v1], i_Ai[v1]);
                        c_LAffineTrans = this.a_LAffineTrans(v1);

                        if (J_Ai[0] == -1) {
                            v3.x += (c_LAffineTrans.m02 * m_AAi[v1][4]) >> 12;
                            v3.z -= (c_LAffineTrans.m22 * m_AAi[v1][4]) >> 12;
                        } else {
                            v3.x += (c_LAffineTrans.m02 * 1800) >> 12;
                            v3.z -= (c_LAffineTrans.m22 * 1800) >> 12;
                        }

                        v3.x -= g_Ai[0];
                        v3.y -= h_Ai[0];
                        v3.z -= i_Ai[0];
                        int v5 = this.a(v3);
                        if (J_Ai[0] == -1) {
                            if (v5 < m_AAi[0][4] + m_AAi[v1][4]) {
                                if ((a_LRandom.nextInt() >>> 1) % 1000 < 20) {
                                    switch (m_AAi[v1][0]) {
                                        case 1:
                                        case 2:
                                            if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                                                s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][7];
                                            }
                                            u_Ai[v1] = 0;
                                            break;
                                        case 4:
                                            if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                                                s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][7];
                                            }
                                            u_Ai[v1] = 0;
                                            if ((a_LRandom.nextInt() >>> 1) % 1000 < 800 && s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                                                s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][9];
                                            }
                                            break;
                                        default:
                                            break;
                                    }
                                } else if (m_AAi[v1][0] == 3) {
                                    if (m_AAi[v1][29] == 0) {
                                        m_AAi[v1][29] = 1;
                                        m_AAi[v1][30] = 10;
                                        if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                                            s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][0];
                                        }
                                        u_Ai[v1] = 0;
                                    }
                                } else {
                                    v2 = true;
                                }
                            } else if (v5 < (m_AAi[0][4] + m_AAi[v1][4]) << 1) {
                                switch (m_AAi[v1][0]) {
                                    case 1:
                                    case 2:
                                        if ((a_LRandom.nextInt() >>> 1) % 1000 >= 5) {
                                            break;
                                        }
                                        if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                                            s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][7];
                                        }
                                        u_Ai[v1] = 0;
                                        break;
                                    case 4:
                                        if ((a_LRandom.nextInt() >>> 1) % 1000 >= 5) {
                                            break;
                                        }
                                        if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                                            s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][7];
                                        }
                                        u_Ai[v1] = 0;
                                        if ((a_LRandom.nextInt() >>> 1) % 1000 >= 800 || s_Ai[v1] == this.e_AAb[m_AAi[v1][0]][5]) {
                                            break;
                                        }
                                        s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][9];
                                        break;
                                    case 3:
                                        if (m_AAi[v1][29] == 0 && m_AAi[v1][42] == 0) {
                                            m_AAi[v1][29] = s_i % 2 == 0 ? 2 : 3;
                                            m_AAi[v1][30] = 20;
                                            if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                                                s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][0];
                                            }
                                            u_Ai[v1] = 0;
                                        }
                                        break;
                                    default:
                                        break;
                                }
                            } else {
                                switch (m_AAi[v1][0]) {
                                    case 1:
                                    case 2:
                                        if ((a_LRandom.nextInt() >>> 1) % 1000 >= 5) {
                                            break;
                                        }
                                        if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                                            s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][7];
                                        }
                                        u_Ai[v1] = 0;
                                        break;
                                    case 4:
                                        if ((a_LRandom.nextInt() >>> 1) % 1000 >= 5) {
                                            break;
                                        }
                                        if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                                            s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][7];
                                        }
                                        u_Ai[v1] = 0;
                                        if ((a_LRandom.nextInt() >>> 1) % 1000 >= 800 || s_Ai[v1] == this.e_AAb[m_AAi[v1][0]][5]) {
                                            break;
                                        }
                                        s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][9];
                                        break;
                                    case 3:
                                        if (U < 0 && h_Ai[v1] > h_Ai[0] - 300 && (a_LRandom.nextInt() >>> 1) % 1000 < 20) {
                                            if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                                                s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][7];
                                            }
                                            u_Ai[v1] = 0;
                                        }
                                        break;
                                    default:
                                        break;
                                }
                            }
                        } else if (J_Ai[1] != 3) {
                            if (v5 < 2200) {
                                if ((a_LRandom.nextInt() >>> 1) % 1000 < (J_Ai[6] <= 0 ? 20 : 80)) {
                                    int v9 = (a_LRandom.nextInt() >>> 1) % 2;
                                    t_Ai[v1] = 3 + v9 * 2 + (G_Ai[0] % 16 >= 8 ? 1 : 0);
                                    if ((a_LRandom.nextInt() >>> 1) % 1000 < 250) {
                                        t_Ai[v1] = 1 + (G_Ai[0] % 16 >= 8 ? 1 : 0);
                                    }

                                    if (t_Ai[v1] >= 3 && (a_LRandom.nextInt() >>> 1) % 1000 < 700) {
                                        int v11 = G_Ai[0] % 16 - 8;
                                        if (Math.abs(v11) < 2) {
                                            t_Ai[v1] = 5 + v9;
                                        } else if (v11 < 0) {
                                            t_Ai[v1] = 3;
                                        } else {
                                            t_Ai[v1] = 4;
                                        }
                                    }

                                    if (t_Ai[v1] == 1 || t_Ai[v1] == 2) {
                                        J_Ai[13] = 1;
                                    }
                                }
                            } else {
                                t_Ai[v1] = 1 + (G_Ai[0] % 16 >= 8 ? 1 : 0);

                                if (t_Ai[v1] == 1 || t_Ai[v1] == 2) {
                                    if (G_Ai[0] / 16 <= 10) {
                                        J_Ai[13] = 1;
                                    } else if ((a_LRandom.nextInt() >>> 1) % 1000 < 250) {
                                        J_Ai[13] = 1;
                                    } else {
                                        J_Ai[13] = 0;
                                    }
                                }
                            }
                        }
                    }

                    if (J_Ai[0] == -1) {
                        if (m_AAi[v1][0] == 2) {
                            if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][0] && s_Ai[v1] == this.e_AAb[m_AAi[v1][0]][1]) {
                                this.j(v1);

                                if ((a_LRandom.nextInt() >>> 1) % 1000 < 20) {
                                    if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                                        s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][0];
                                    }
                                    u_Ai[v1] = 0;
                                    m_AAi[v1][6] = 1;
                                }
                            }
                        } else if (m_AAi[v1][29] > 0) {
                            switch (m_AAi[v1][29]) {
                                case 1:
                                    this.j(v1);
                                    this.a_v(v1, 0, 0, -40);
                                    break;
                                case 2:
                                case 3:
                                    if (m_AAi[v1][30] < 8) {
                                        n_Ai[v1] += 512 * (m_AAi[v1][29] == 2 ? 1 : -1);
                                        n_Ai[v1] += 4096;
                                        n_Ai[v1] %= 4096;
                                        this.a_v(v1, 0, 0, -40);
                                    } else {
                                        this.a_v(v1, 40 * (s_i / 100 % 2 == 0 ? 1 : -1), 0, 0);
                                        this.j(v1);
                                    }
                                    break;
                                default:
                                    break;
                            }

                            if (m_AAi[v1][30]-- <= 0) {
                                m_AAi[v1][29] = 0;

                                if (m_AAi[v1][16] == 1
                                        && h_Ai[v1] == (a_Lk.a_Ab[G_Ai[v1]] & 0xff) * 150
                                        && (a_LRandom.nextInt() >>> 1) % 1000 < 20) {
                                    m_AAi[v1][7] = 1;
                                    m_AAi[v1][8] += 500;
                                    if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                                        s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][6];
                                    }
                                    u_Ai[v1] = 0;
                                    m_AAi[v1][33] = 1;
                                }
                            }
                        } else if (s_Ai[v1] == this.e_AAb[m_AAi[v1][0]][0] || s_Ai[v1] == this.e_AAb[m_AAi[v1][0]][1]) {
                            if (u_Ai[v1] == 0) {
                                int v7 = (a_LRandom.nextInt() >>> 1) % 100;
                                if (v7 < 30) {
                                    if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                                        s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][1];
                                    }
                                    m_AAi[v1][33] = 0;
                                } else if (v7 < 60) {
                                    if (m_AAi[v1][16] == 1 && h_Ai[v1] == (a_Lk.a_Ab[G_Ai[v1]] & 0xff) * 150) {
                                        int v10 = l.b_i(i_Ai[0] - i_Ai[v1], g_Ai[0] - g_Ai[v1]);
                                        if (Math.abs(this.a_i(n_Ai[0], -1024 + v10)) <= 1000) {
                                            m_AAi[v1][7] = 1;
                                            m_AAi[v1][8] += 500;
                                            m_AAi[v1][9] = 0;
                                            if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                                                s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][6];
                                            }
                                            m_AAi[v1][33] = 1;
                                            if ((a_LRandom.nextInt() >>> 1) % 1000 < 100) {
                                                m_AAi[v1][9] = 1;
                                            }
                                        }
                                    }
                                } else {
                                    if (s_Ai[v1] != this.e_AAb[m_AAi[v1][0]][5]) {
                                        s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][0];
                                    }

                                    if (v7 < 95) {
                                        if (v2) {
                                            m_AAi[v1][33] = 2;
                                        } else {
                                            m_AAi[v1][33] = 3;
                                        }
                                    } else {
                                        m_AAi[v1][33] = 2;
                                    }
                                }
                            }

                            if (m_AAi[v1][42] <= 0) {
                                if (m_AAi[v1][33] == 3) {
                                    if (g_Ai[v1] < g_Ai[0]) {
                                        g_Ai[v1] += 10;
                                    } else if (g_Ai[v1] > g_Ai[0]) {
                                        g_Ai[v1] -= 10;
                                    }

                                    if (i_Ai[v1] < i_Ai[0]) {
                                        i_Ai[v1] += 10;
                                    } else if (i_Ai[v1] > i_Ai[0]) {
                                        i_Ai[v1] -= 10;
                                    }
                                } else if (m_AAi[v1][33] == 2) {
                                    this.a_v(v1, 20 * (s_i / 1000 % 2 == 0 ? 1 : -1), 0, 0);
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
        if (this.a_Az[1]) {
            return;
        }
        if (m_AAi[0][1] == 0) {
            return;
        }
        int v3 = m_AAi[p1][18];
        if (this.u_z) {
            v3 /= 2;
        }
        m_AAi[0][2] -= v3;
        C_Ai[3] += v3;
        if (C_Ai[3] > 99999) {
            C_Ai[3] = 99999;
        }
        if (a_Lm.a_Ab[6] == 6) {
            m_AAi[0][2] = 0;
        }
        z_Ai[0] = 0;
        z_Ai[1] = 0;
        z_Ai[2] = -1;
        z_Ai[3] = -1;
        z_Ai[4] = -1;
        z_Ai[5] = -1;
        z_Ai[6] = -1;
        z_Ai[7] = -1;
        m_AAi[0][24] = -1;
        if (K_Ai[0] == 0) {
            K_Ai[1] = 0;
        }

        if (m_AAi[0][5] <= 0) {
            s_Ai[0] = 4;
            u_Ai[0] = 0;
            t_Ai[0] = -1;
        } else if (m_AAi[0][2] <= 0) {
            m_AAi[0][5] = 0;
        } else {
            int v8;
            if (J_Ai[0] == -1) {
                v8 = l.b_i(i_Ai[0] - i_Ai[p1], g_Ai[0] - g_Ai[p1]);
            } else {
                int v5 = this.b_AAAi[0][0][1 + 3 * p1];
                int v6 = this.b_AAAi[0][0][3 + 3 * p1];

                v8 = l.b_i(i_Ai[0] - v6, g_Ai[0] - v5);
            }

            n_Ai[0] = -1024 + v8 + 4096;
            n_Ai[0] %= 4096;
            s_Ai[0] = 3;
            u_Ai[0] = 4;
            t_Ai[0] = -1;
            m_AAi[0][12] = 120;
        }

        m_AAi[0][37] = 3;
        m_AAi[0][38] = g_Ai[0];
        m_AAi[0][39] = h_Ai[0] + 400;
        m_AAi[0][40] = i_Ai[0];
        this.c_v(1);
    }

    private void f(int p1) {
        int v2 = this.d_i();
        if (v2 == -1) {
            return;
        }

        int v3 = v2 >= 10 ? A_Ai[2] : A_Ai[1];
        int v4 = 0;

        if (v2 < 10 && A_Ai[0] == 0) {
            v4 = B_Ai[0];
        } else if (v2 >= 10 && A_Ai[0] == 1) {
            v4 = B_Ai[0];
        }

        int v7 = v2 >= 10 ? B_Ai[2] : B_Ai[1];
        if (C_i == 1) {
            v4 = 0;
            v7 = 0;
        }

        int v10 = this.a_AAAi[v3][v2][10] * ((v4 + 1) * 5 + 100) * (v7 * 10 + 100) / 10000 - m_AAi[p1 + 1][19];
        if (this.a_AAAi[v3][v2][11] == m_AAi[p1 + 1][20]) {
            v10 /= 2;
        } else if (this.a_AAAi[v3][v2][11] == m_AAi[p1 + 1][21]) {
            v10 *= 2;
        }

        if (J_Ai[0] != -1 && J_Ai[5] != 0) {
            v10 /= 3;
        }

        if (v2 >= 10) {
            Vector3D v15 = new Vector3D(0, 0, 0);
            v15.x = g_Ai[p1 + 1] - g_Ai[0];
            v15.z = i_Ai[p1 + 1] - i_Ai[0];
            int v16 = this.a(v15);
            if (v16 <= 400) {
                v10 = v10 * (this.a_AAb[A_Ai[2]][0] & 0xff) / 2;
            } else if (v16 <= 1200) {
                v10 = v10 * (this.a_AAb[A_Ai[2]][1] & 0xff) / 2;
            } else {
                v10 = v10 * (this.a_AAb[A_Ai[2]][2] & 0xff) / 2;
            }
        }

        int v14 = 0;
        if (m_AAi[0][24] > 0) {
            v14 = m_AAi[0][24];
        } else if (m_AAi[0][26] > 0) {
            v14 = m_AAi[0][26];
        }

        if (v14 > 0) {
            v10 = v14 > 30 ? v10 * 2 : v10 * (v14 / 3 + 10) / 10;
        }
        if (this.a_Az[2]) {
            v10 *= 100;
        }
        if (this.u_z) {
            v10 *= 2;
        }

        if (v10 > 0) {
            if (a_Lm.a_Ab[6] != 9) {
                m_AAi[p1 + 1][2] -= v10;
            } else if (v2 == 8 || v2 == 9 || v2 == 5 || v2 == 12 || v2 == 4 || v2 == 11) {
                m_AAi[p1 + 1][2] -= v10;
            }

            int v29 = 0;
            if (v2 >= 10) {
                if (A_Ai[0] == 1) {
                    v29 = B_Ai[0] / 3 * 5;
                }
            } else if (A_Ai[0] == 0) {
                v29 = B_Ai[0] / 3 * 5;
            }

            if (s_i - m_AAi[p1 + 1][36] >= 20) {
                m_AAi[p1 + 1][34] = this.a_AAAi[v3][v2][15] + v29;
            } else {
                m_AAi[p1 + 1][34] += this.a_AAAi[v3][v2][15] + v29;
            }
            m_AAi[p1 + 1][36] = s_i;
            m_AAi[p1 + 1][41] = this.a_AAAi[v3][v2][16];
            m_AAi[p1 + 1][37] = 3;
            m_AAi[p1 + 1][38] = g_Ai[p1 + 1];
            m_AAi[p1 + 1][39] = h_Ai[p1 + 1] + 400;
            m_AAi[p1 + 1][40] = i_Ai[p1 + 1];
        }

        int v26 = m_AAi[0][24] < 50 ? 1 : 6;
        int v27 = 1;

        for (int v28 = 0; v28 < 5; v28++) {
            if (v2 == z_Ai[3 + v28]) {
                v27++;
            }
        }

        z_Ai[1] += this.a_AAAi[v3][v2][13] * v26 / v27;
        if (z_Ai[2] < 0) {
            z_Ai[2] = 0;
        }
        if (v2 == 10 && h_Ai[0] == (a_Lk.a_Ab[G_Ai[0]] & 0xff) * 150) {
            z_Ai[1] -= this.a_AAAi[v3][v2][13] / v27;
        }
        z_Ai[3 + s_i % 5] = v2;

        if (a_Lm.a_Ab[6] != 9) {
            m_AAi[p1 + 1][23] += this.e_i(3, 0);
        } else if (v2 == 8 || v2 == 9 || v2 == 5 || v2 == 12 || v2 == 4 || v2 == 11) {
            m_AAi[p1 + 1][23] += this.e_i(3, 0);
        }

        if (v2 < 10) {
            this.c_v(2);
        }
        m_AAi[p1 + 1][7] = 0;
        m_AAi[p1 + 1][8] = 0;
    }

    private void g(int p1) {
        this.f(p1);

        if (J_Ai[0] == -1) {
            if (h_Ai[p1 + 1] >= (a_Lk.a_Ab[G_Ai[p1 + 1]] & 0xff) * 150 + m_AAi[p1 + 1][12]) {
                s_Ai[p1 + 1] = this.e_AAb[m_AAi[p1 + 1][0]][2];
                u_Ai[p1 + 1] = this.e_AAb[m_AAi[p1 + 1][0]][11];
                m_AAi[p1 + 1][12] = -20;
                m_AAi[p1 + 1][34] = 0;
            } else if (m_AAi[p1 + 1][34] >= m_AAi[p1 + 1][35]) {
                if (m_AAi[p1 + 1][41] == 0) {
                    m_AAi[p1 + 1][5] = 1;
                    s_Ai[p1 + 1] = this.e_AAb[m_AAi[p1 + 1][0]][4];
                } else if (m_AAi[p1 + 1][41] == 1) {
                    m_AAi[p1 + 1][5] = 3;
                    s_Ai[p1 + 1] = this.e_AAb[m_AAi[p1 + 1][0]][4];
                } else {
                    s_Ai[p1 + 1] = this.e_AAb[m_AAi[p1 + 1][0]][3];
                }

                u_Ai[p1 + 1] = 0;
                m_AAi[p1 + 1][34] = 0;

                if (m_AAi[p1 + 1][42] > 0) {
                    m_AAi[p1 + 1][42] = 0;
                } else if (m_AAi[p1 + 1][24] > 0) {
                    m_AAi[p1 + 1][24] = 0;
                    m_AAi[p1 + 1][17] = 0;
                }
            }
        } else if (m_AAi[p1 + 1][34] >= m_AAi[p1 + 1][35]) {
            s_Ai[p1 + 1] = 7;
            u_Ai[p1 + 1] = 0;
            m_AAi[p1 + 1][34] = 0;
            if (J_Ai[1] == 2) {
                J_Ai[1] = -1;
            }
        }

        if (m_AAi[p1 + 1][41] == 4 && J_Ai[0] == -1) {
            s_Ai[p1 + 1] = this.e_AAb[m_AAi[p1 + 1][0]][2];
            u_Ai[p1 + 1] = 0;
            m_AAi[p1 + 1][7] = 0;
            m_AAi[p1 + 1][8] = 800;
            m_AAi[p1 + 1][10] = 1;
            m_AAi[p1 + 1][34] = 0;
        }

        if (A_Ai[1] == 2) {
            m_AAi[0][43] = 2;
        }
    }

    private void h(int p1) {
        this.f(p1);

        if (J_Ai[0] == -1) {
            if (h_Ai[p1 + 1] >= (a_Lk.a_Ab[G_Ai[p1 + 1]] & 0xff) * 150 + m_AAi[p1 + 1][12]) {
                s_Ai[p1 + 1] = this.e_AAb[m_AAi[p1 + 1][0]][2];
                u_Ai[p1 + 1] = this.e_AAb[m_AAi[p1 + 1][0]][11];
                m_AAi[p1 + 1][12] = -20;
                m_AAi[p1 + 1][34] = 0;
            } else if (m_AAi[p1 + 1][34] >= m_AAi[p1 + 1][35]) {
                if (m_AAi[p1 + 1][41] == 0) {
                    m_AAi[p1 + 1][5] = 1;
                    s_Ai[p1 + 1] = this.e_AAb[m_AAi[p1 + 1][0]][4];
                } else if (m_AAi[p1 + 1][41] == 1) {
                    m_AAi[p1 + 1][5] = 3;
                    s_Ai[p1 + 1] = this.e_AAb[m_AAi[p1 + 1][0]][4];
                } else {
                    s_Ai[p1 + 1] = this.e_AAb[m_AAi[p1 + 1][0]][3];
                }

                u_Ai[p1 + 1] = 0;
                m_AAi[p1 + 1][34] = 0;

                if (m_AAi[p1 + 1][42] > 0) {
                    m_AAi[p1 + 1][42] = 0;
                } else if (m_AAi[p1 + 1][24] > 0) {
                    m_AAi[p1 + 1][24] = 0;
                    m_AAi[p1 + 1][17] = 0;
                }
            }
        } else if (m_AAi[p1 + 1][34] >= m_AAi[p1 + 1][35]) {
            s_Ai[p1 + 1] = 7;
            u_Ai[p1 + 1] = 0;
            m_AAi[p1 + 1][34] = 0;
            if (J_Ai[1] == 2) {
                J_Ai[1] = -1;
            }
        }
    }

    private int d_i() {
        switch (s_Ai[0]) {
            case 6:
                return h_Ai[0] > (a_Lk.a_Ab[G_Ai[0]] & 0xff) * 150 ? 8 : 0;
            case 7:
                return h_Ai[0] > (a_Lk.a_Ab[G_Ai[0]] & 0xff) * 150 ? 9 : 1;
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
        switch (J_Ai[0]) {
            case 5:
                J_Ai[1] = p1;
                J_Ai[3] = 0;
                J_Ai[2] = G_Ai[0];
                J_Ai[4] = 0;

                if (J_Ai[1] == 0) {
                    m_AAi[2][13] = 0;
                    s_Ai[2] = 0;
                    u_Ai[2] = 0;
                    g_Ai[2] = s_Ai[1] == 1 ? -1044 : 1044;
                    h_Ai[2] = 0;
                    i_Ai[2] = -440;
                    this.c_v(2, 0);
                    this.c_v(4);
                } else if (J_Ai[1] != 2 && J_Ai[1] == 3) {
                    g_Ai[2] = g_Ai[0];
                    h_Ai[2] = I_Ai[0] * 150 + 1500;
                    i_Ai[2] = i_Ai[0];
                    g_Ai[3] = g_Ai[2];
                    h_Ai[3] = h_Ai[2];
                    i_Ai[3] = i_Ai[2];
                    J_Ai[11] = 0;
                }
            default:
                return;
        }
    }

    private void z() {
        if (J_Ai[0] != -1 && s_Ai[0] != 4) {
            J_Ai[12]--;

            if (J_Ai[12] <= 0) {
                J_Ai[12] = 0;

                if (m_AAi[0][1] == 1) {
                    if (J_Ai[1] == 0) {
                        g_Ai[3] = g_Ai[2];
                        h_Ai[3] = h_Ai[2];
                        i_Ai[3] = i_Ai[2];
                        m_Ai[3] = m_Ai[2];
                        n_Ai[3] = n_Ai[2];
                        o_Ai[3] = o_Ai[2];
                        p_Ai[3] = p_Ai[2];
                        q_Ai[3] = q_Ai[2];
                        r_Ai[3] = r_Ai[2];
                        this.a_v(3, 0, 0, u_Ai[2] * 260);
                        Vector3D v1 = new Vector3D();
                        v1.x = g_Ai[3] - g_Ai[0];
                        v1.y = h_Ai[3] - h_Ai[0];
                        v1.z = i_Ai[3] - i_Ai[0];

                        if (this.a(v1) < 400) {
                            this.b(2, true);
                            J_Ai[12] = 10;
                        }
                    } else if (J_Ai[1] == 2) {
                        g_Ai[3] = g_Ai[1];
                        h_Ai[3] = h_Ai[1];
                        i_Ai[3] = i_Ai[1];
                        m_Ai[3] = m_Ai[1];
                        n_Ai[3] = n_Ai[1];
                        o_Ai[3] = o_Ai[1];
                        p_Ai[3] = p_Ai[1];
                        q_Ai[3] = q_Ai[1];
                        r_Ai[3] = r_Ai[1];
                        Vector3D[] v2 = new Vector3D[] { new Vector3D(), new Vector3D(), new Vector3D(), new Vector3D() };
                        v2[0].x = g_Ai[0];
                        v2[0].y = h_Ai[0];
                        v2[0].z = i_Ai[0];
                        v2[1].x = g_Ai[0];
                        v2[1].y = h_Ai[0] + 800;
                        v2[1].z = i_Ai[0];
                        this.a_v(3, 0, 0, 2500);
                        v2[2].x = g_Ai[3];
                        v2[2].y = h_Ai[3] + 500;
                        v2[2].z = i_Ai[3];
                        n_Ai[3] += s_Ai[1] == 5 ? -600 : 600;
                        n_Ai[3] += (u_Ai[1] - 17) * (s_Ai[1] == 5 ? 100 : -100);
                        this.a_v(3, 0, 0, 1800);
                        v2[3].x = g_Ai[3];
                        v2[3].y = h_Ai[3] + 400;
                        v2[3].z = i_Ai[3];

                        if (this.a(v2[0], v2[1], v2[2], v2[3], 500) >= 0 && (s_Ai[0] != 3 || u_Ai[0] > 6)) {
                            m_AAi[0][5] = 12;
                            this.b(2, true);
                            J_Ai[12] = 10;
                        }

                        if (u_Ai[1] >= 28) {
                            J_Ai[1] = -1;
                        }
                    } else if (J_Ai[1] == 3
                            && J_Ai[11] > 5
                            && h_Ai[2] - (J_Ai[11] - 5) * 300 > 0
                            && Math.abs(h_Ai[0] - h_Ai[3]) <= 450) {
                        Vector3D v5 = new Vector3D();
                        v5.x = g_Ai[3] - g_Ai[0];
                        v5.y = h_Ai[3] - h_Ai[0];
                        v5.z = i_Ai[3] - i_Ai[0];

                        if (this.a(v5) < 600) {
                            this.b(2, true);
                            J_Ai[12] = 10;
                        }
                    }
                }
            }
        }
    }

    private void A() {
        int v1 = a_Lj.b_i();
        for (int v2 = 0; v2 < 4; v2++) {
            if (m_AAi[v2][0] < 0 || m_AAi[v2][31] > 0) {
                continue;
            }

            if (v2 == 0) {
                if (m_AAi[v2][5] > 0) {
                    u_Ai[v2] = m_AAi[v2][5] - 1;
                    if (u_Ai[v2] >= 4) {
                        u_Ai[v2] = 4;
                    }
                    if (u_Ai[v2] != 0) {
                        continue;
                    }
                    s_Ai[v2] = 0;
                    continue;
                }

                if (s_Ai[v2] == 2) {
                    if (u_Ai[v2] == 4 || u_Ai[v2] == 6) {
                        continue;
                    }
                } else if (s_Ai[v2] == 6 && u_Ai[v2] == this.a_AAAi[A_Ai[1]][0][6]) {
                    if (t_Ai[v2] == 7) {
                        s_Ai[v2] = t_Ai[v2];
                        t_Ai[v2] = 0;
                        u_Ai[v2] = 0;
                        if (h_Ai[0] <= (a_Lk.a_Ab[G_Ai[0]] & 0xff) * 150 + m_AAi[0][12]) {
                            Y = 2;
                        }
                    } else if (Y > 0 && m_AAi[0][24] == -1) {
                        Y--;
                        continue;
                    }
                } else if (s_Ai[v2] == 7 && u_Ai[v2] == this.a_AAAi[A_Ai[1]][1][6]) {
                    if (t_Ai[v2] == 8 || t_Ai[v2] == 6) {
                        s_Ai[v2] = t_Ai[v2];
                        t_Ai[v2] = 0;
                        u_Ai[v2] = 0;
                    } else if (Y > 0) {
                        Y--;
                        continue;
                    }
                } else if (s_Ai[v2] == 13) {
                    if (this.a_AAAi[A_Ai[1]][7][7] == 5 && u_Ai[v2] == this.a_AAAi[A_Ai[1]][7][6]) {
                        continue;
                    }
                } else if (s_Ai[v2] == 10) {
                    if (u_Ai[v2] == this.a_AAAi[A_Ai[1]][4][6]) {
                        if (m_AAi[0][27] < this.b_AAb[A_Ai[1]][0] || t_Ai[v2] == 10) {
                            t_Ai[v2] = 0;
                            u_Ai[v2] = this.a_AAAi[A_Ai[1]][4][5];
                        }

                        m_AAi[0][27]++;
                    } else if (this.a_AAAi[A_Ai[1]][4][14] >= 0 && u_Ai[v2] == 5) {
                        this.b_v(0, 0);
                    }
                } else if (s_Ai[v2] == 24) {
                    if (u_Ai[v2] == this.a_AAAi[A_Ai[2]][11][6]) {
                        if (m_AAi[0][27] < this.b_AAb[A_Ai[2]][1]) {
                            u_Ai[v2] = this.a_AAAi[A_Ai[2]][11][5];
                            this.d_i(-1, 11);
                        }

                        m_AAi[0][27]++;
                    }

                    if (this.f_AAi[this.a_AAAi[A_Ai[2]][11][9]][3] == 2) {
                        int v6 = u_Ai[v2] - this.a_AAAi[A_Ai[2]][11][5];
                        if (v6 / 3 < 6 && v6 % 3 == 0) {
                            this.d_i(-1, 11);
                        }
                    }
                } else if (s_Ai[v2] == 11 || s_Ai[v2] == 25) {
                    if (u_Ai[v2] == this.a_AAAb[A_Ai[0]][A_Ai[1 + A_Ai[0]]][1] - 1) {
                        if (m_AAi[0][24] == 0 && (v1 & D_Ai[1]) != 0) {
                            m_AAi[0][24]++;
                        }
                    } else if (u_Ai[v2] == this.a_AAAb[A_Ai[0]][A_Ai[1 + A_Ai[0]]][1] + 2 - 1
                            && this.a_AAAb[A_Ai[0]][A_Ai[1 + A_Ai[0]]][3] == 1) {
                        continue;
                    }
                }
            } else {
                switch (m_AAi[v2][0]) {
                    case 1:
                    case 2:
                    case 3:
                        if (s_Ai[v2] == this.e_AAb[m_AAi[v2][0]][0]
                                && m_AAi[v2][29] > 0
                                && u_Ai[v2] == this.e_AAb[m_AAi[v2][0]][15]) {
                            u_Ai[v2]--;
                            continue;
                        }
                    case 4:
                        if (m_AAi[v2][7] > 0) {
                            if (s_Ai[v2] != this.e_AAb[m_AAi[v2][0]][6]
                                    || (u_Ai[v2] != this.e_AAb[m_AAi[v2][0]][13] && u_Ai[v2] != this.e_AAb[m_AAi[v2][0]][14])) {
                                break;
                            }
                            continue;
                        }

                        if (m_AAi[v2][10] > 0) {
                            if (s_Ai[v2] != this.e_AAb[m_AAi[v2][0]][2] || u_Ai[v2] != this.e_AAb[m_AAi[v2][0]][12]) {
                                break;
                            }
                            u_Ai[v2] = this.e_AAb[m_AAi[v2][0]][11];
                            break;
                        }

                        if (s_Ai[v2] != this.e_AAb[m_AAi[v2][0]][9]) {
                            break;
                        }

                        if (u_Ai[v2] == 5) {
                            m_AAi[v2][24] = 15;
                            break;
                        }

                        if (u_Ai[v2] < 6) {
                            break;
                        }

                        if (m_AAi[v2][24] > 0) {
                            u_Ai[v2] = 6 + m_AAi[v2][24] % 2;
                            m_AAi[v2][24]--;
                            if (m_AAi[v2][24] > 0) {
                                continue;
                            }
                            if (m_AAi[v2][24] != 0) {
                                break;
                            }
                            m_AAi[v2][17] = 7;
                            u_Ai[v2] = 8;
                            continue;
                        }

                        if (m_AAi[v2][17] <= 0) {
                            break;
                        }
                        u_Ai[v2] = 8 + m_AAi[v2][17] % 2;
                        m_AAi[v2][17]--;
                        if (m_AAi[v2][17] != 0) {
                            continue;
                        }
                        m_AAi[v2][24] = 0;
                        m_AAi[v2][17] = 0;
                        break;
                    case 5:
                        if (s_Ai[v2] == 1 || s_Ai[v2] == 2) {
                            if (J_Ai[1] == -1) {
                                if (u_Ai[v2] != 0) {
                                }

                                if (u_Ai[v2] == 18) {
                                    if (J_Ai[13] == 1) {
                                        this.i(3);
                                    }
                                    if (J_Ai[13] == 0) {
                                        this.i(0);
                                    }
                                }
                            }
                        } else if (s_Ai[v2] == 5 || s_Ai[v2] == 6) {
                            if (u_Ai[v2] == 17 && J_Ai[1] == -1) {
                                this.i(2);
                            }
                        } else if (s_Ai[v2] == 8 && u_Ai[v2] >= 80) {
                            m_AAi[v2][28] = 1;
                            continue;
                        }
                        break;
                    default:
                        break;
                }
            }

            u_Ai[v2]++;
            int v4 = J_Ai[0] == -1
                ? a_ALActionTable[m_AAi[v2][0]].getNumFrame(s_Ai[v2])
                : a_ALActionTable[v2].getNumFrame(s_Ai[v2]);
            if (u_Ai[v2] * 65536 <= v4) {
                continue;
            }

            if (v2 == 0) {
                if (s_Ai[v2] == 5) {
                    u_Ai[v2] = v4 / 65536;
                    m_AAi[v2][28] = 1;
                    continue;
                }

                if (s_Ai[v2] == 2) {
                    s_Ai[v2] = 0;
                } else if (6 <= t_Ai[v2] && t_Ai[v2] <= 8) {
                    s_Ai[v2] = t_Ai[v2];
                    t_Ai[v2] = 0;
                } else if (6 <= s_Ai[v2] && s_Ai[v2] <= 8) {
                    s_Ai[v2] = 0;
                    if (m_AAi[0][24] == 0) {
                        s_Ai[v2] = 11;
                    }
                } else if (15 <= s_Ai[v2] && s_Ai[v2] <= 17) {
                    s_Ai[v2] = 14;
                } else if (26 <= s_Ai[v2] && s_Ai[v2] <= 28) {
                    s_Ai[v2] = 14;
                    if (m_AAi[0][24] == 0 && (v1 & D_Ai[0]) != 0) {
                        m_AAi[0][24]++;
                    }
                } else {
                    if (21 <= s_Ai[v2] && s_Ai[v2] <= 23) {
                        s_Ai[v2] = 2;
                        u_Ai[v2] = 6;
                        continue;
                    }

                    if (s_Ai[v2] == 24) {
                        if (this.a_AAAi[A_Ai[2]][11][1] == 1) {
                            s_Ai[v2] = 2;
                            u_Ai[v2] = 6;
                            m_AAi[0][27] = this.a_AAAi[A_Ai[2]][11][4];
                            continue;
                        }

                        s_Ai[v2] = 0;
                    } else if (18 <= s_Ai[v2] && s_Ai[v2] <= 20) {
                        s_Ai[v2] = 14;
                        if (m_AAi[0][24] == 0 && (v1 & D_Ai[0]) != 0) {
                            m_AAi[0][24]++;
                        }
                    } else if (s_Ai[v2] == 14) {
                        s_Ai[v2] = 0;

                        if (A_Ai[0] == 1) {
                            if (n_z) {
                                m_AAi[0][24] = 0;
                                n_z = false;
                            }

                            if (m_AAi[0][24] == 0 && (v1 & D_Ai[0]) != 0) {
                                m_AAi[0][24]++;
                            }
                        }
                    } else if (s_Ai[v2] == 4) {
                        s_Ai[v2] = 0;
                    } else if (s_Ai[v2] == 12) {
                        s_Ai[v2] = 0;
                    } else if (s_Ai[v2] == 13) {
                        s_Ai[v2] = 0;
                    } else if (s_Ai[v2] == 10) {
                        s_Ai[v2] = 0;
                    } else if (s_Ai[v2] == 9) {
                        s_Ai[v2] = 0;
                    } else if (s_Ai[v2] == 11) {
                        if (h_Ai[0] > I_Ai[0] * 150) {
                            s_Ai[v2] = 2;
                            u_Ai[v2] = 6;
                            continue;
                        }

                        s_Ai[v2] = 0;
                    } else if (26 <= s_Ai[v2] && s_Ai[v2] <= 28) {
                        s_Ai[v2] = 0;
                    } else if (s_Ai[v2] == 3) {
                        s_Ai[v2] = 0;
                    }
                }
            } else {
                switch (m_AAi[v2][0]) {
                    case 4:
                        if (s_Ai[v2] == this.e_AAb[m_AAi[v2][0]][9]) {
                            s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][1];
                        }
                    case 1:
                    case 2:
                    case 3:
                        if (s_Ai[v2] == this.e_AAb[m_AAi[v2][0]][1]) {
                            break;
                        }

                        if (s_Ai[v2] == this.e_AAb[m_AAi[v2][0]][0]) {
                            if (m_AAi[v2][0] == 2) {
                                this.k(v2);
                                s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][8];
                            }

                            if (m_AAi[v2][0] != 3) {
                                break;
                            }
                            s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][1];
                            break;
                        }

                        if (s_Ai[v2] == this.e_AAb[m_AAi[v2][0]][2]) {
                            s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][4];
                            break;
                        }

                        if (s_Ai[v2] == this.e_AAb[m_AAi[v2][0]][3]) {
                            s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][1];
                            break;
                        }

                        if (s_Ai[v2] == this.e_AAb[m_AAi[v2][0]][4]) {
                            s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][1];
                            break;
                        }

                        if (s_Ai[v2] == this.e_AAb[m_AAi[v2][0]][6]) {
                            s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][1];
                            break;
                        }

                        if (s_Ai[v2] == this.e_AAb[m_AAi[v2][0]][7]) {
                            s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][1];
                            if (m_AAi[v2][0] == 3 || (a_LRandom.nextInt() >>> 1) % 1000 >= 100) {
                                break;
                            }
                            s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][7];
                            break;
                        }

                        if (s_Ai[v2] == this.e_AAb[m_AAi[v2][0]][8]) {
                            s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][1];
                            m_AAi[v2][6] = 0;

                            if (m_AAi[v2][0] == 2) {
                                Vector3D v8 = new Vector3D(g_Ai[v2], h_Ai[v2], i_Ai[v2]);
                                c_LAffineTrans = this.a_LAffineTrans(v2);
                                v8.x += (c_LAffineTrans.m02 * m_AAi[v2][4]) >> 12;
                                v8.z -= (c_LAffineTrans.m22 * m_AAi[v2][4]) >> 12;
                                v8.x -= g_Ai[0];
                                v8.y -= h_Ai[0];
                                v8.z -= i_Ai[0];
                                if (this.a(v8) < m_AAi[0][4] + m_AAi[v2][4] && (a_LRandom.nextInt() >>> 1) % 1000 < 800) {
                                    s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][7];
                                }
                            }

                            if (m_AAi[v2][0] != 3 || h_Ai[v2] <= 0) {
                                break;
                            }
                            m_AAi[v2][42] = 1;
                            break;
                        }

                        if (s_Ai[v2] != this.e_AAb[m_AAi[v2][0]][5] || m_AAi[v2][13] != 0) {
                            break;
                        }
                        m_AAi[v2][13] = 1;
                        this.l(v2);
                        if (C_i == 0 || C_i == 1) {
                            m_AAi[v2][15] = 1;
                        }

                        if (m_AAi[v2][15] > 0) {
                            m_AAi[v2][6] = 20;
                            break;
                        }

                        m_AAi[v2][28] = 1;
                        break;
                    case 5:
                        if (s_Ai[v2] == this.e_AAb[m_AAi[v2][0]][1]) {
                            if (J_Ai[1] == 3 || t_Ai[v2] < 0) {
                                break;
                            }
                            s_Ai[v2] = t_Ai[v2];
                            t_Ai[v2] = -1;
                            break;
                        }

                        if (s_Ai[v2] == 1) {
                            s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][1];
                            break;
                        }

                        if (s_Ai[v2] == 2) {
                            s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][1];
                            break;
                        }

                        if (s_Ai[v2] == 3) {
                            s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][1];
                            break;
                        }

                        if (s_Ai[v2] == 4) {
                            s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][1];
                            break;
                        }

                        if (s_Ai[v2] == 5) {
                            s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][1];
                            J_Ai[1] = -1;
                            break;
                        }

                        if (s_Ai[v2] == 6) {
                            s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][1];
                            J_Ai[1] = -1;
                            break;
                        }

                        if (s_Ai[v2] != this.e_AAb[m_AAi[v2][0]][3]) {
                            break;
                        }
                        int v7 = a_LRandom.nextInt();
                        s_Ai[v2] = 3 + (v7 >>> 1) % 2 * 2 + (G_Ai[0] % 16 >= 8 ? 1 : 0);
                        break;
                    case 6:
                        if (m_AAi[2][13] == 0) {
                            m_AAi[2][13] = 1;
                            J_Ai[1] = -1;
                        }
                        break;
                    default:
                        break;
                }
            }

            u_Ai[v2] = 0;
        }
    }

    private void j(int p1) {
        int v2 = l.b_i(i_Ai[0] - i_Ai[p1], g_Ai[0] - g_Ai[p1]);
        int v3 = this.a_i(n_Ai[p1], 1024 + v2);

        if (v3 < -500) {
            n_Ai[p1] += 500;
            n_Ai[p1] %= 4096;
        } else if (v3 > 500) {
            n_Ai[p1] -= 500;
            n_Ai[p1] %= 4096;
        } else {
            n_Ai[p1] = 1024 + v2 + 4096;
            n_Ai[p1] %= 4096;
        }
    }

    private void k(int p1) {
        Vector3D v2 = new Vector3D();
        int v3 = n_Ai[p1];

        v2.x = g_Ai[p1] - g_Ai[0];
        v2.y = h_Ai[p1] - h_Ai[0];
        v2.z = i_Ai[p1] - i_Ai[0];
        int v4 = this.a(v2);
        if (v4 == 0) {
            v4 = 1;
        }

        for (int v7 = 0; v7 < 3; v7++) {
            if (v4 < 1000) {
                g_Ai[p1] = g_Ai[0];
                h_Ai[p1] = h_Ai[0];
                i_Ai[p1] = i_Ai[0];
                n_Ai[p1] = (v3 + (a_LRandom.nextInt() >>> 1) % 2048 + 1024) % 4096;
                this.a_v(p1, 0, 0, m_AAi[0][4] + m_AAi[p1][4] - 1);
                this.c_v(p1, 0);
            } else {
                this.a_v(p1, 0, 0, 1000);
            }

            G_Ai[p1] = this.c_i(g_Ai[p1], i_Ai[p1]);

            if (G_Ai[p1] != -1 && a_Lk.a_Ab[G_Ai[p1]] < 31) {
                h_Ai[p1] = (a_Lk.a_Ab[G_Ai[p1]] & 0xff) * 150;
                H_Ai[p1] = h_Ai[p1] / 150;
            } else {
                g_Ai[p1] = j_Ai[p1];
                i_Ai[p1] = l_Ai[p1];
                G_Ai[p1] = this.c_i(g_Ai[p1], i_Ai[p1]);
            }

            for (int v9 = 1; v9 <= 3; v9++) {
                if (v9 == p1 || m_AAi[v9][1] == 0) {
                    continue;
                }
                v2.x = g_Ai[p1] - g_Ai[v9];
                v2.y = h_Ai[p1] - h_Ai[v9];
                v2.z = i_Ai[p1] - i_Ai[v9];
                v4 = this.a(v2);
                if (v4 == 0) {
                    v4 = 1;
                }

                if (v4 < m_AAi[v9][4] + m_AAi[p1][4]) {
                    g_Ai[p1] = j_Ai[p1];
                    i_Ai[p1] = l_Ai[p1];
                    n_Ai[p1] = v3;
                    break;
                }
            }

            if (v4 >= 1000 || n_Ai[p1] != v3) {
                return;
            }
        }
    }

    private void l(int p1) {
        c_ALVector3D[p1 - 1].x = g_Ai[p1];
        c_ALVector3D[p1 - 1].y = h_Ai[p1] + 300;
        c_ALVector3D[p1 - 1].z = -i_Ai[p1];
        n_AAi[p1 - 1][0] = 3;
        n_AAi[p1 - 1][1] = this.e_i(0, p1);
        n_AAi[p1 - 1][3] = 300;

        if (n_AAi[p1 - 1][1] == 0) {
            n_AAi[p1 - 1][2] = this.e_i(4, p1);
        } else if (n_AAi[p1 - 1][1] == 1) {
            n_AAi[p1 - 1][2] = this.e_i(1, -1);
        }

        m_AAi[p1][23] = 0;
    }

    static int b_i(int p0, int p1) {
        int v2 = Math.abs(p1);
        int v3 = Math.abs(p0);

        if (a_As == null) {
            a_As = new short[(a_Ab.length << 3) + 1];
            a_As[0] = 0;
            short v4 = 0;
            for (int v5 = 0; v5 < a_As.length - 1; v5++) {
                v4 += (short) ((a_Ab[v5 >> 3] >> (v5 & 7)) & 1);
                a_As[v5 + 1] = v4;
            }

            a_Ab = null;
        }

        if (v2 > v3) {
            if (p1 == 0) {
                return 0;
            }
        } else if (p0 == 0) {
            return 0;
        }

        short v8 = v2 > v3 ? a_As[v3 * (a_As.length - 1) / v2] : a_As[v2 * (a_As.length - 1) / v3];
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

    private boolean a_z(int p1, int p2) {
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
        this.a_Lh.b_b = 0;
        this.a_Lh.a_Ai[0] = 640;
        this.a_Lh.a_Ai[1] = 65600;
        this.a_Lh.a_Ai[2] = 3072;
        this.a_Lh.a_Ai[3] = 10;
        this.a_Lh.a_Ai[4] = 1;
        this.a_Lh.a_Ab[0] = 1;
        for (int v1 = 1; v1 < 50; v1++) {
            this.a_Lh.a_Ab[v1] = 0;
        }
        for (int v2 = 0; v2 < 50; v2++) {
            this.a_Lh.b_Ab[v2] = -1;
        }
        for (int v3 = 0; v3 < 50; v3++) {
            this.a_Lh.c_Ab[v3] = 0;
        }
        for (int v4 = 0; v4 < 10; v4++) {
            this.a_Lh.d_Ab[v4] = 0;
        }
        y_i = 0;
        x_i = 0;
        for (int v5 = 0; v5 < 4; v5++) {
            this.a_Lh.e_Ab[v5] = 0;
        }
        for (int v6 = 0; v6 < 11; v6++) {
            this.a_Lh.f[v6] = 0;
        }
        for (int v7 = 0; v7 < 5; v7++) {
        }
        this.a_Lh.f[0] = 1;
        this.a_Lh.f[3] = 1;
        this.a_Lh.f[6] = 1;
        this.a_Lh.f[7] = 1;
        for (int v8 = 0; v8 < 3; v8++) {
            this.a_Lh.h_Ab[v8] = 0;
        }
        this.a_Lh.h_Ab[0] = 1;
        for (int v9 = 0; v9 < 8; v9++) {
            this.a_Lh.i[v9] = 0;
        }
        for (int v10 = 0; v10 < 5; v10++) {
            this.a_Lh.j[v10] = 0;
        }
        for (int v11 = 0; v11 < 3; v11++) {
            this.a_Lh.k[v11] = 0;
        }
        for (int v12 = 0; v12 < 3; v12++) {
            this.a_Lh.l[v12] = 0;
        }
        for (int v13 = 0; v13 < 2; v13++) {
            this.a_Lh.m[v13] = 0;
        }
        for (int v14 = 0; v14 < 7; v14++) {
            this.a_Lh.n[v14] = 0;
        }
        for (int v15 = 0; v15 < 12; v15++) {
            this.a_Lh.b_Ai[v15] = 0;
        }
        this.a_Lh.a_i = 0;
        for (int v16 = 0; v16 < 2; v16++) {
            this.a_Lh.c_Ai[v16] = 0;
        }
        this.a_Lh.d_b = 0;
    }

    private void C() {
        this.a_Lh.a_Ab[0] = 1;
        for (int v1 = 1; v1 < 50; v1++) {
            this.a_Lh.a_Ab[v1] = 0;
        }
        for (int v2 = 0; v2 < 50; v2++) {
            this.a_Lh.b_Ab[v2] = -1;
        }
        for (int v3 = 0; v3 < 50; v3++) {
            this.a_Lh.c_Ab[v3] = 0;
        }
        for (int v4 = 0; v4 < 10; v4++) {
            this.a_Lh.d_Ab[v4] = 0;
        }
        y_i = 0;
        x_i = 0;
        for (int v5 = 0; v5 < 7; v5++) {
            this.a_Lh.n[v5] = 0;
        }
        this.a(false);
    }

    private void m(int p1) {
        if (p1 >= 2) {
            for (int v2 = 0; v2 < 4; v2++) {
                this.a_Lh.e_Ab[v2] = 1;
            }
            for (int v4 = 0; v4 < 11; v4++) {
                this.a_Lh.f[v4] = 1;
            }
            for (int v5 = 0; v5 < 3; v5++) {
                this.a_Lh.h_Ab[v5] = 1;
            }
            for (int v7 = 0; v7 < 8; v7++) {
                this.a_Lh.i[v7] = 1;
            }
            for (int v9 = 0; v9 < 5; v9++) {
                this.a_Lh.j[v9] = 1;
            }
            for (int v11 = 0; v11 < 3; v11++) {
                this.a_Lh.k[v11] = 1;
            }
            for (int v12 = 0; v12 < 3; v12++) {
                this.a_Lh.l[v12] = 1;
            }
            for (int v13 = 0; v13 < 2; v13++) {
                this.a_Lh.m[v13] = 1;
            }
            for (int v14 = 0; v14 < 7; v14++) {
                this.a_Lh.n[v14] = 2;
            }
            return;
        }

        for (int v3 = 0; v3 < 50 - (p1 == 1 ? 1 : 0); v3++) {
            this.a_Lh.a_Ab[v3] = 2;
        }
        for (int v6 = 0; v6 < 50; v6++) {
            this.a_Lh.b_Ab[v6] = 1;
        }
        for (int v8 = 0; v8 < 50; v8++) {
            this.a_Lh.c_Ab[v8] = 1;
        }
        for (int v10 = 0; v10 < 10; v10++) {
            this.a_Lh.d_Ab[v10] = 1;
        }

        if (p1 == 1) {
            y_i = 49;
            x_i = 49;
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
                            this.a_Lh.a_b = v4[0];
                            continue;
                        case 1:
                            this.a_Lh.b_b = v4[0];
                            continue;
                        case 2:
                            this.a_Lh.a_Ai[v3] = Integer.parseInt(new String(v4));
                            continue;
                        case 3:
                            this.a_Lh.c_b = v4[0];
                            continue;
                        case 4:
                            this.a_Lh.a_Ab[v3] = v4[0];
                            continue;
                        case 5:
                            this.a_Lh.b_Ab[v3] = v4[0];
                            continue;
                        case 6:
                            this.a_Lh.c_Ab[v3] = v4[0];
                            continue;
                        case 7:
                            this.a_Lh.d_Ab[v3] = v4[0];
                            continue;
                        case 8:
                            this.a_Lh.e_Ab[v3] = v4[0];
                            continue;
                        case 9:
                            this.a_Lh.f[v3] = v4[0];
                            continue;
                        case 10:
                            this.a_Lh.g[v3] = v4[0];
                            continue;
                        case 11:
                            this.a_Lh.h_Ab[v3] = v4[0];
                            continue;
                        case 12:
                            this.a_Lh.i[v3] = v4[0];
                            continue;
                        case 13:
                            this.a_Lh.j[v3] = v4[0];
                            continue;
                        case 14:
                            this.a_Lh.k[v3] = v4[0];
                            continue;
                        case 15:
                            this.a_Lh.l[v3] = v4[0];
                            continue;
                        case 16:
                            this.a_Lh.m[v3] = v4[0];
                            continue;
                        case 17:
                            this.a_Lh.n[v3] = v4[0];
                            continue;
                        case 18:
                            this.a_Lh.b_Ai[v3] = Integer.parseInt(new String(v4));
                            continue;
                        case 19:
                            this.a_Lh.a_i = Integer.parseInt(new String(v4));
                            continue;
                        case 20:
                            this.a_Lh.c_Ai[v3] = Integer.parseInt(new String(v4));
                            continue;
                        case 21:
                            this.a_Lh.d_b = v4[0];
                            continue;
                        case 22:
                            this.a_Lh.e_b = v4[0];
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
                                this.a_Lh.a_b = 1;
                            } else {
                                this.a_Lh.a_b = 0;
                            }
                            v2[0] = this.a_Lh.a_b;
                            break;
                        case 1:
                            v2[0] = this.a_Lh.b_b;
                            break;
                        case 2:
                            v8 = true;
                            v9 = this.a_Lh.a_Ai[v7];
                            break;
                        case 3:
                            v2[0] = this.a_Lh.c_b;
                            break;
                        case 4:
                            v2[0] = this.a_Lh.a_Ab[v7];
                            break;
                        case 5:
                            v2[0] = this.a_Lh.b_Ab[v7];
                            break;
                        case 6:
                            v2[0] = this.a_Lh.c_Ab[v7];
                            break;
                        case 7:
                            v2[0] = this.a_Lh.d_Ab[v7];
                            break;
                        case 8:
                            v2[0] = this.a_Lh.e_Ab[v7];
                            break;
                        case 9:
                            v2[0] = this.a_Lh.f[v7];
                            break;
                        case 10:
                            v2[0] = this.a_Lh.g[v7];
                            break;
                        case 11:
                            v2[0] = this.a_Lh.h_Ab[v7];
                            break;
                        case 12:
                            v2[0] = this.a_Lh.i[v7];
                            break;
                        case 13:
                            v2[0] = this.a_Lh.j[v7];
                            break;
                        case 14:
                            v2[0] = this.a_Lh.k[v7];
                            break;
                        case 15:
                            v2[0] = this.a_Lh.l[v7];
                            break;
                        case 16:
                            v2[0] = this.a_Lh.m[v7];
                            break;
                        case 17:
                            v2[0] = this.a_Lh.n[v7];
                            break;
                        case 18:
                            v8 = true;
                            v9 = this.a_Lh.b_Ai[v7];
                            break;
                        case 19:
                            v8 = true;
                            v9 = this.a_Lh.a_i;
                            break;
                        case 20:
                            v8 = true;
                            v9 = this.a_Lh.c_Ai[v7];
                            break;
                        case 21:
                            v2[0] = this.a_Lh.d_b;
                            break;
                        case 22:
                            v2[0] = this.a_Lh.e_b;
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

    public void l_v() {
        RecordStore v1 = null;
        try {
            v1 = RecordStore.openRecordStore("lgm", true);

            if (v1.getNumRecords() != 0) {
                byte[] v6 = v1.getRecord(1);
                DataInputStream v7 = new DataInputStream(new ByteArrayInputStream(v6));

                this.a_b = v7.readByte();
                this.u_z = v7.readBoolean();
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

    public void m_v() {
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

                v6.writeByte(this.a_b);
                v6.writeBoolean(this.u_z);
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
        this.a_Lh.b_b = (byte) (j_z ? 0 : 1);

        if (D_Ai != null) {
            for (int v1 = 0; v1 < 5; v1++) {
                this.a_Lh.a_Ai[v1] = D_Ai[v1];
            }
        }

        if (A_Ai != null) {
            this.a_Lh.e_Ab[1] = (byte) A_Ai[1];
            this.a_Lh.e_Ab[2] = (byte) A_Ai[2];
            this.a_Lh.e_Ab[3] = (byte) A_Ai[3];
        }
    }

    public byte[] a_Ab(String p1) {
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
                                String v14 = DevilMayCry_J.a_LDevilMayCry_J.getAppProperty("DMC-URL") + p1;
                                if (c_z) {
                                    return null;
                                }
                                v4 = (HttpConnection) Connector.open(v14, Connector.READ, true);
                                v4.setRequestMethod(HttpConnection.GET);

                                if (!c_z) {
                                    int v17 = v4.getResponseCode();
                                    if (c_z) {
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
                                        if (!c_z) {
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

    public int a_i(String p1) {
        HttpConnection v2 = null;
        int v3 = -1;

        try {
            label0: {
                try {
                    v2 = (HttpConnection) Connector.open(DevilMayCry_J.a_LDevilMayCry_J.getAppProperty("DMC-URL") + p1, Connector.READ, true);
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

    public boolean a_z(String p1) {
        return true;
    }

    private void n(int p1) {
        k_z = true;
        E_Ai = new int[180];
        a_ALVector3D = new Vector3D[24];

        for (int v2 = 0; v2 < 6; v2++) {
            a_ALVector3D[v2] = new Vector3D();
            a_ALVector3D[v2].x = -this.i_AAi[p1][7] + this.i_AAi[p1][4] + this.i_AAi[p1][7] * 2 / 5 * v2;
            a_ALVector3D[v2].y = this.i_AAi[p1][8] + this.i_AAi[p1][5];
            a_ALVector3D[v2].z = this.i_AAi[p1][6];
        }

        for (int v3 = 6; v3 < 12; v3++) {
            a_ALVector3D[v3] = new Vector3D();
            a_ALVector3D[v3].x = -this.i_AAi[p1][7] + this.i_AAi[p1][4];
            a_ALVector3D[v3].y = this.i_AAi[p1][8] + this.i_AAi[p1][5] - this.i_AAi[p1][8] * 2 / 5 * (v3 - 6);
            a_ALVector3D[v3].z = this.i_AAi[p1][6];
        }

        for (int v4 = 12; v4 < 18; v4++) {
            a_ALVector3D[v4] = new Vector3D();
            a_ALVector3D[v4].x = this.i_AAi[p1][7] + this.i_AAi[p1][4];
            a_ALVector3D[v4].y = this.i_AAi[p1][8] + this.i_AAi[p1][5] - this.i_AAi[p1][8] * 2 / 5 * (v4 - 12);
            a_ALVector3D[v4].z = this.i_AAi[p1][6];
        }

        for (int v5 = 18; v5 < 24; v5++) {
            a_ALVector3D[v5] = new Vector3D();
            a_ALVector3D[v5].x = -this.i_AAi[p1][7] + this.i_AAi[p1][4] + this.i_AAi[p1][7] * 2 / 5 * (v5 - 18);
            a_ALVector3D[v5].y = -this.i_AAi[p1][8] + this.i_AAi[p1][5];
            a_ALVector3D[v5].z = this.i_AAi[p1][6];
        }

        F_Ai = new int[120];
        b_ALVector3D = new Vector3D[24];

        for (int v6 = 0; v6 < 6; v6++) {
            b_ALVector3D[v6] = new Vector3D();
            b_ALVector3D[v6].x = this.i_AAi[p1][2] / 5 * v6;
            b_ALVector3D[v6].y = 0;
        }

        for (int v7 = 6; v7 < 12; v7++) {
            b_ALVector3D[v7] = new Vector3D();
            b_ALVector3D[v7].x = 0;
            b_ALVector3D[v7].y = this.i_AAi[p1][3] / 5 * (v7 - 6);
        }

        for (int v8 = 12; v8 < 18; v8++) {
            b_ALVector3D[v8] = new Vector3D();
            b_ALVector3D[v8].x = this.i_AAi[p1][2];
            b_ALVector3D[v8].y = this.i_AAi[p1][3] / 5 * (v8 - 12);
        }

        for (int v9 = 18; v9 < 24; v9++) {
            b_ALVector3D[v9] = new Vector3D();
            b_ALVector3D[v9].x = this.i_AAi[p1][2] / 5 * (v9 - 18);
            b_ALVector3D[v9].y = this.i_AAi[p1][3];
        }

        int v10 = 0;
        for (int v11 = 0; v11 < 4; v11++) {
            for (int v13 = 6 * v11; v13 < 6 * (v11 + 1) - 1; v13++) {
                F_Ai[v10++] = this.i_AAi[p1][0] + b_ALVector3D[v13].x;
                F_Ai[v10++] = this.i_AAi[p1][1] + b_ALVector3D[v13].y;
                F_Ai[v10++] = this.i_AAi[p1][0] + b_ALVector3D[v13 + 1].x;
                F_Ai[v10++] = this.i_AAi[p1][1] + b_ALVector3D[v13 + 1].y;
                F_Ai[v10++] = this.i_AAi[p1][0] + (this.i_AAi[p1][2] >> 1);
                F_Ai[v10++] = this.i_AAi[p1][1] + (this.i_AAi[p1][3] >> 1);
            }
        }

        F_i = this.h_AAi[p1][0];
    }

    private void F() {
        F_Ai = null;
        E_Ai = null;

        if (a_ALVector3D != null) {
            for (int v1 = 0; v1 < 24; v1++) {
                a_ALVector3D[v1] = null;
            }
            a_ALVector3D = null;
        }

        if (b_ALVector3D != null) {
            for (int v2 = 0; v2 < 24; v2++) {
                b_ALVector3D[v2] = null;
            }
            b_ALVector3D = null;
        }
    }

    private void o(int p1) {
        int v2 = 0;
        int v3 = 0;
        int v4 = 0;

        if (k_z) {
            F_i += this.h_AAi[p1][2];

            switch (p1) {
                case 1:
                    if (F_i > 0) {
                        break;
                    }
                    F_i = 4096;
                    k_z = false;
                    break;
                case 0:
                    if (F_i > 512) {
                        k_z = false;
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
                        v13 = F_i % 4096 / this.d_AAb[p1][v12];
                        break;
                    case 0:
                        v13 = F_i * this.d_AAb[p1][v12];
                        break;
                    default:
                        break;
                }

                this.d_v(0);
                this.a_ALAffineTrans[0] = this.b_LAffineTrans(v12 % 2 == 0 ? F_i : -F_i);

                if ((this.j_AAi[p1][v12] & 0xff00) == 0) {
                    if (v12 % 6 == 2) {
                        v3 = 0;
                    } else if (v12 % 6 < 2) {
                        v3 = -v13;
                    } else {
                        v3 = v13;
                    }
                } else if ((this.j_AAi[p1][v12] & 0xff00) == 256) {
                    v3 = -v13;
                } else if ((this.j_AAi[p1][v12] & 0xff00) == 4096) {
                    v3 = v13;
                }

                if ((this.j_AAi[p1][v12] & 0xff) == 0) {
                    if (v12 / 6 == 2) {
                        v4 = 0;
                    } else if (v12 / 6 < 2) {
                        v4 = v13;
                    } else {
                        v4 = -v13;
                    }
                } else if ((this.j_AAi[p1][v12] & 0xff) == 16) {
                    v4 = v13;
                } else if ((this.j_AAi[p1][v12] & 0xff) == 1) {
                    v4 = -v13;
                }

                int v21 = this.a_ALAffineTrans[0].m00;
                int v22 = a_ALVector3D[v12].x;
                int v23 = this.a_ALAffineTrans[0].m10;
                int v24 = a_ALVector3D[v12].x;
                int v25 = this.a_ALAffineTrans[0].m20;
                int v26 = a_ALVector3D[v12].x;
                int v27 = this.a_ALAffineTrans[0].m01;
                int v28 = a_ALVector3D[v12].y;
                int v29 = this.a_ALAffineTrans[0].m11;
                int v30 = a_ALVector3D[v12].y;
                int v31 = this.a_ALAffineTrans[0].m21;
                int v32 = a_ALVector3D[v12].y;
                int v33 = this.a_ALAffineTrans[0].m02;
                int v34 = a_ALVector3D[v12].z;
                int v35 = this.a_ALAffineTrans[0].m12;
                int v36 = a_ALVector3D[v12].z;
                int v37 = this.a_ALAffineTrans[0].m22;
                int v38 = a_ALVector3D[v12].z;

                E_Ai[v2++] = ((v21 * v22) >> 12) + ((v27 * v28) >> 12) + ((v33 * v34) >> 12) + v3;
                E_Ai[v2++] = ((v23 * v24) >> 12) + ((v29 * v30) >> 12) + ((v35 * v36) >> 12) + v4;
                E_Ai[v2++] = ((v25 * v26) >> 12) + ((v31 * v32) >> 12) + ((v37 * v38) >> 12) + v13;

                int v42 = this.a_ALAffineTrans[0].m00;
                int v43 = a_ALVector3D[v12 + 1].x;
                int v44 = this.a_ALAffineTrans[0].m10;
                int v45 = a_ALVector3D[v12 + 1].x;
                int v46 = this.a_ALAffineTrans[0].m20;
                int v47 = a_ALVector3D[v12 + 1].x;
                int v48 = this.a_ALAffineTrans[0].m01;
                int v49 = a_ALVector3D[v12 + 1].y;
                int v50 = this.a_ALAffineTrans[0].m11;
                int v51 = a_ALVector3D[v12 + 1].y;
                int v52 = this.a_ALAffineTrans[0].m21;
                int v53 = a_ALVector3D[v12 + 1].y;
                int v54 = this.a_ALAffineTrans[0].m02;
                int v55 = a_ALVector3D[v12 + 1].z;
                int v56 = this.a_ALAffineTrans[0].m12;
                int v57 = a_ALVector3D[v12 + 1].z;
                int v58 = this.a_ALAffineTrans[0].m22;
                int v59 = a_ALVector3D[v12 + 1].z;

                E_Ai[v2++] = ((v42 * v43) >> 12) + ((v48 * v49) >> 12) + ((v54 * v55) >> 12) + v3;
                E_Ai[v2++] = ((v44 * v45) >> 12) + ((v50 * v51) >> 12) + ((v56 * v57) >> 12) + v4;
                E_Ai[v2++] = ((v46 * v47) >> 12) + ((v52 * v53) >> 12) + ((v58 * v59) >> 12) + v13;
                E_Ai[v2++] = this.i_AAi[p1][4] + v3;
                E_Ai[v2++] = this.i_AAi[p1][5] + v4;
                E_Ai[v2++] = this.i_AAi[p1][6] + v13;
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
                int v14 = a_ALf[z_i].b[M_i * 5 + 1] & 0xff;
                byte v15 = a_ALf[z_i].b[M_i * 5 + 2];

                v6 = v14 % 16 * 400 - 3200 + 200;
                v7 = (a_Lk.a_Ab[v14] & 0xff) * 150;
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

        v3.multiply(a_LAffineTrans, v5);
        a_LFigureLayout.setAffineTrans(v3);
        p1.renderPrimitives(
            c_ALTexture[0],
            0,
            0,
            a_LFigureLayout,
            a_LEffect3D,
            50344128,
            20,
            E_Ai,
            this.a_Ai,
            F_Ai,
            this.b_Ai
        );
    }

    private boolean a_z() {
        return k_z;
    }

    private AffineTrans b_LAffineTrans(int p1) {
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
        int v1 = a_ALf[z_i].b[M_i * 5 + 1] & 0xff;
        byte v2 = a_ALf[z_i].b[M_i * 5 + 2];
        int v3 = v1 % 16 * 400 - 3200 + 200;
        int v4 = (v1 / 16 * 400 - 3200 + 200) * -1;
        int v5 = (a_Lk.a_Ab[v1] & 0xff) * 150 + 200;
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

        a_LAffineTrans.setViewTrans(v10, v11, v12);
    }

    private void H() {
    }

    private void I() {
        this.aT += this.aU;

        if (this.aT >= 255) {
            this.aT = 255;
            this.a_La.b();
            this.c_v();
            this.q();
            this.l_v();
            this.m_Ab[this.a_b] = 25;
            this.aU *= -2;
            this.aV++;
        } else if (this.aT < 0) {
            this.aT = 0;
            this.a_v(-1);
        }
    }

    private void J() {
        int v1 = a_Lj.a_i();
        if ((v1 & 0x1000) != 0) {
            this.a_b--;
            this.a_b += 5;
            this.a_b %= 5;
            this.f_b = 1;
        } else if ((v1 & 0x8000) != 0) {
            this.a_b++;
            this.a_b %= 5;
            this.f_b = 1;
        }

        if (v1 == 262144) {
            this.a_v();
        }

        if ((v1 & 0x10000) != 0 || v1 == 131072) {
            this.m_v();
            this.a_v(0, 0);
            this.a_v(6);
        }
    }

    private void p(int p1) {
        switch (p1) {
            case 0:
                this.be();
                k_Ab = new byte[4];
                for (int v2 = 0; v2 < 4; v2++) {
                    k_Ab[v2] = -1;
                }
                g_Ai = new int[9];
                h_Ai = new int[9];
                i_Ai = new int[9];
                j_Ai = new int[9];
                k_Ai = new int[9];
                l_Ai = new int[9];
                m_Ai = new int[9];
                n_Ai = new int[9];
                o_Ai = new int[9];
                p_Ai = new int[9];
                q_Ai = new int[9];
                r_Ai = new int[9];

                for (int v3 = 0; v3 < 9; v3++) {
                    g_Ai[v3] = 0;
                    h_Ai[v3] = 0;
                    i_Ai[v3] = 0;
                    j_Ai[v3] = 0;
                    k_Ai[v3] = 0;
                    l_Ai[v3] = 0;
                    m_Ai[v3] = 0;
                    n_Ai[v3] = 0;
                    o_Ai[v3] = 0;
                    p_Ai[v3] = 4096;
                    q_Ai[v3] = 4096;
                    r_Ai[v3] = 4096;
                }

                this.a_ALAffineTrans = new AffineTrans[2];
                for (int v5 = 0; v5 < 2; v5++) {
                    this.a_ALAffineTrans[v5] = new AffineTrans();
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
                c_LAffineTrans = new AffineTrans();
                a_ALTexture = new Texture[2];
                b_ALTexture = new Texture[2];
                c_ALTexture = new Texture[1];
                a_ALActionTable = new ActionTable[6];
                s_Ai = new int[6];
                t_Ai = new int[6];
                u_Ai = new int[6];
                a_ALFigure = new Figure[7];
                this.t();
                this.S();
                this.a_Lh.a();
                return;
            case 1:
                h_z = this.a_z(0, 25);
                return;
            case 2:
                if (h_z) {
                    this.D();
                }
                if (!h_z) {
                    this.B();
                }

                for (int v4 = 0; v4 < 10; v4++) {
                    if (this.a_Lh.d_Ab[v4] != 0) {
                        byte v7 = this.a_Lh.d_Ab[v4];
                        y_i = v7;
                        x_i = v7;
                    }
                }

                this.T();
                this.U();

                for (int v6 = 0; v6 < 50; v6++) {
                    if (a_ALi[v6].a_Ab[3] != -1 && this.a_Lh.a_Ab[a_ALi[v6].a_Ab[3]] != 2) {
                        this.a_Lh.a_Ab[a_ALi[v6].a_Ab[3]] = 4;
                    }
                }

                this.a_v(0, -1, true);
                this.m_i();
                j_z = this.a_Lh.b_b == 0;
                D_Ai = new int[5];
                D_Ai[0] = this.a_Lh.a_Ai[0];
                D_Ai[1] = this.a_Lh.a_Ai[1];
                D_Ai[2] = this.a_Lh.a_Ai[2];
                D_Ai[4] = this.a_Lh.a_Ai[4];
                D_Ai[3] = this.a_Lh.a_Ai[3];

                if (this.a_Lh.a_b == 1) {
                    this.B();
                    this.E();
                }

                A_Ai = new int[4];
                A_Ai[0] = this.a_Lh.e_Ab[0];
                A_Ai[1] = this.a_Lh.e_Ab[1];
                A_Ai[2] = this.a_Lh.e_Ab[2];
                A_Ai[3] = this.a_Lh.e_Ab[3];
                B_Ai = new int[4];
                B_Ai[1] = this.a_Lh.k[A_Ai[1]];
                B_Ai[2] = this.a_Lh.l[A_Ai[2]];
                B_Ai[0] = this.a_Lh.m[A_Ai[0]];
                C_Ai = new int[8];
                for (int v10 = 0; v10 < 8; v10++) {
                    C_Ai[v10] = 0;
                }

                if (a_Ld == null) {
                    a_Ld = new d(this);
                    a_Ld.a();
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

    private byte[] a_Ab(int p1) {
        try {
            String v3 = this.a_LString(p1, 0);
            this.a_LString(p1, 1);
            a_Lg.a(20060129);
            a_Lg.a(this.a_Lh.c_b & 0xff, "DMCData");
            byte[] v4 = a_Lg.a_Ab(v3);
            if (v4 != null) {
            }
            return v4;
        } catch (Exception e3) {
            return null;
        } catch (Throwable e2) {
            throw $sf$rethrow0(e2);
        }
    }

    private String a_LString(int p1, int p2) {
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
            : this.a_ALString[p1];
        return v4;
    }

    private void L() {
        try {
            a_LFigureLayout = new FigureLayout();
            a_LFigureLayout.setCenter(this.getWidth() / 2, this.getHeight() / 2);
            a_LFigureLayout.setPerspective(50, 25000, 512);
            a_LLight = new Light();
            a_LLight.setAmbIntensity(1536);
            a_LLight.setDirection(new Vector3D(2048, 2048, 0));
            a_LLight.setDirIntensity(4096);
            a_LEffect3D = new Effect3D();
            a_LEffect3D.setLight(a_LLight);
            a_LEffect3D.setSemiTransparentEnabled(true);
            a_LEffect3D.setShading(0);
            a_LEffect3D.setSphereMap(null);
            b_LFigureLayout = new FigureLayout();
            b_LFigureLayout.setCenter(0, 0);
            b_LFigureLayout.setScale(4096, 4096);
            b_LEffect3D = new Effect3D();
            b_LEffect3D.setLight(null);
            b_LEffect3D.setSemiTransparentEnabled(false);
            b_LEffect3D.setShading(0);
            b_LEffect3D.setSphereMap(null);
        } catch (Exception e2) {
        }
    }

    private void M() {
        Vector3D v1 = new Vector3D(0, 0, 1000);
        Vector3D v2 = new Vector3D(0, 0, -1000);
        Vector3D v3 = new Vector3D(0, 4096, 0);

        if (a_LAffineTrans == null) {
            a_LAffineTrans = new AffineTrans();
        }
        a_LAffineTrans.setViewTrans(v1, v2, v3);
        if (b_LAffineTrans == null) {
            b_LAffineTrans = new AffineTrans();
        }
        b_LAffineTrans.setViewTrans(v1, v2, v3);
    }

    private void b(boolean p1) {
        try {
            if (!p1 || e_LImage == null) {
                e_LImage = Image.createImage("/logo.png");
            }
        } catch (Exception e2) {
        }
    }

    private void q(int p1) {
        a_Lg.a(20060129);
        a_Lg.a(this.a_Lh.c_b & 0xff, "DMCData");

        for (int v2 = 0; true; v2++) {
            try {
                label1: {
                    if (v2 < 100) {
                        e_LImage = null;
                        System.gc();

                        try {
                            Thread.sleep(10L);
                        } catch (Exception e3) {
                        }

                        if (e_LImage != null) {
                            break label1;
                        }
                        E_i = this.c_Ab[p1];
                        byte[] v4 = a_Lg.a_Ab(this.a_ALString[E_i]);
                        if (v4 != null) {
                        }
                        e_LImage = Image.createImage(v4, 0, v4.length);
                    }

                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void n_v() {
        int v1 = (a_LRandom.nextInt() >>> 1) % 5 + 1;
        if (v1 == 4) {
            v1 = 5;
        }
        this.q(v1);
    }

    private void N() {
        try {
            if (c_ALTexture[0] == null) {
                E_i = 44;
                byte[] v1 = this.a_Ab(E_i);
                c_ALTexture[0] = new Texture(v1, true);
            }
        } catch (Exception e2) {
            this.a_v(12);
        }
    }

    private void r(int p1) {
        int v2 = p1 == -1 ? 0 : p1;
        int v3 = p1 == -1 ? 3 : p1;

        try {
            for (; v2 <= v3; v2++) {
                if (v2 < 2) {
                    a_ALTexture[v2] = null;
                } else if (v2 < 4) {
                    b_ALTexture[v2 - 2] = null;
                }

                System.gc();

                try {
                    Thread.sleep(10L);
                } catch (Exception e4) {
                }

                if (v2 < 2) {
                    if (v2 == 0) {
                        E_i = 0;
                    } else if (a_ALf[z_i].e[0] >= 5) {
                        E_i = 46;
                    } else {
                        E_i = 11;
                    }
                } else if (v2 < 4) {
                    E_i = this.d_Ab[v2 - 2 + a_Lm.a_Ab[3] * 2];
                }

                byte[] v5 = this.a_Ab(E_i);
                if (v5 == null) {
                    return;
                }

                if (v2 < 2 && v2 != 0) {
                    boolean v6 = a_ALf[z_i].e[0] >= 5;
                    for (int v7 = 0; v7 < (v6 ? 1 : 4); v7++) {
                        int v8 = (a_Lm.a_Ab[15] & (3 << ((3 - v7) << 1))) >> ((3 - v7) << 1);
                        if (v8 <= 0) {
                            continue;
                        }
                        InputStream v9 = this.getClass().getResourceAsStream("pallet_" + (v6 ? 1 : 0) + "_" + (v8 - 1) + ".act");
                        try {
                            byte[] v11 = new byte[769];
                            v9.read(v11);

                            for (int v13 = this.k_AAi[v7 + (v6 ? 4 : 0)][0]; v13 < this.k_AAi[v7 + (v6 ? 4 : 0)][1]; v13++) {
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
                    a_ALTexture[v2] = new Texture(v5, true);
                } else if (v2 < 4) {
                    b_ALTexture[v2 - 2] = new Texture(v5, true);
                }
            }
        } catch (Exception e3) {
            this.a_v(12);
        }
    }

    private void s(int p1) {
        int v2 = p1 == -1 ? 0 : p1;
        int v3 = p1 == -1 ? 4 : p1;
        int v4 = A_Ai[1] * 3 + A_Ai[2];
        int v6 = v2;

        try {
            for (; v6 <= v3; v6++) {
                if (v6 > 0) {
                    v4 = v6 + 9 - 1;
                }
                if (J_Ai != null && J_Ai[0] != -1) {
                    v4 = (a_ALf[z_i].e[15 * (v6 - 1)] & 0xff) + 9 - 1;
                }
                E_i = this.h_Ab[v4];
                byte[] v10 = this.a_Ab(E_i);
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

                a_ALActionTable[v6] = null;
                a_ALActionTable[v6] = new ActionTable(v10);
            }
        } catch (Exception e2) {
            if (aa != 0) {
                throw new OutOfMemoryError();
            }
            this.a_v(12);
        }

        for (; v2 <= v3; v2++) {
            if (v2 == 0) {
                s_Ai[v2] = 0;
                t_Ai[v2] = -1;
            } else {
                s_Ai[v2] = 0;
                t_Ai[v2] = -1;
            }

            u_Ai[v2] = 0;
        }
    }

    private void t(int p1) {
        int v2 = p1 == -1 ? 0 : p1;
        int v3 = p1 == -1 ? 4 : p1;

        try {
            for (; v2 <= v3; v2++) {
                int v5 = v2;
                if (J_Ai != null && J_Ai[0] != -1) {
                    v5 = a_ALf[z_i].e[15 * (v2 - 1)] & 0xff;
                }
                if (a_ALFigure[v2] != null) {
                    a_ALFigure[v2].setTexture(c_ALTexture[0]);
                }
                a_ALFigure[v2] = null;
                E_i = this.g_Ab[v5];
                a_ALFigure[v2] = new Figure("/" + this.a_ALString[E_i]);

                if (v2 == 0) {
                    a_ALFigure[v2].setTexture(a_ALTexture[0]);
                    a_ALFigure[v2].setPosture(a_ALActionTable[v2], 0, 0);
                } else {
                    a_ALFigure[v2].setTexture(a_ALTexture[1]);
                    a_ALFigure[v2].setPosture(a_ALActionTable[v2], 0, 0);
                }
            }
        } catch (Exception e2) {
            this.a_v(12);
        }
    }

    private void O() {
        for (int v1 = 1; v1 < 5; v1++) {
            if (a_ALFigure[v1] != null) {
                a_ALFigure[v1].setTexture(c_ALTexture[0]);
            }
        }

        a_ALTexture[1] = null;
    }

    private void P() {
        for (int v1 = 1; v1 < 5; v1++) {
            if (a_ALFigure[v1] != null) {
                a_ALFigure[v1].setTexture(c_ALTexture[0]);
            }
            a_ALFigure[v1] = null;
            a_ALActionTable[v1] = null;
        }
    }

    private void Q() {
        for (int v1 = 0; v1 < 1; v1++) {
            if (a_ALFigure[5 + v1] != null) {
                a_ALFigure[5 + v1].setTexture(c_ALTexture[0]);
            }
            a_ALFigure[5 + v1] = null;
        }
    }

    private void u(int p1) {
        int v2 = 0;
        try {
            for (; v2 < 1; v2++) {
                E_i = 26 + a_Lm.a_Ab[3] * 6 + p1;
                byte[] v3 = this.a_Ab(E_i);
                if (v3 == null) {
                    return;
                }
                a_ALFigure[5 + v2] = new Figure(v3);
                a_ALFigure[5 + v2].setTexture(b_ALTexture);
            }
        } catch (Exception e2) {
            this.a_v(12);
        }
    }

    private void R() {
        int v1 = 0;
        try {
            for (; v1 < 1; v1++) {
                E_i = this.i_Ab[1];
                a_ALActionTable[5 + v1] = null;
                a_ALActionTable[5 + v1] = new ActionTable(this.a_ALString[E_i]);
            }
        } catch (Exception e2) {
        }

        int v2 = 0;
        try {
            for (; v2 < 1; v2++) {
                E_i = this.i_Ab[0];
                a_ALFigure[6 + v2] = null;
                a_ALFigure[6 + v2] = new Figure(this.a_ALString[E_i]);
                a_ALFigure[6 + v2].setTexture(c_ALTexture[0]);
                a_ALFigure[6 + v2].setPosture(a_ALActionTable[5 + v2], 0, 0);
            }
        } catch (Exception e3) {
        }
    }

    private void S() {
        if (a_ALi == null) {
            a_ALi = new i[50];

            for (int v1 = 0; v1 < 50; v1++) {
                a_ALi[v1] = new i(this);
                a_ALi[v1].a();
            }
        }

        if (a_Lk == null) {
            a_Lk = new k(this);
            a_Lk.a();
        }

        if (a_Lm == null) {
            a_Lm = new m(this);
            a_Lm.a();
        }

        if (a_ALf == null) {
            a_ALf = new f[10];

            for (int v2 = 0; v2 < 10; v2++) {
                a_ALf[v2] = new f(this);
                a_ALf[v2].a();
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
                a_Lk.a_Ab[v9] = v2[v9];
                a_Lk.b[v9] = v2[256 + v9];
                a_Lk.c[v9] = v2[512 + v9];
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

        if (l_Ab == null) {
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

                l_Ab = v2.toByteArray();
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
            a_Lm.a_ALString[0] = this.c_AALString[p1][0];
        } catch (Exception e2) {
        }
    }

    private void x(int p1) {
        int v2 = 2068 + 4 * p1;
        int v3 = ((l_Ab[v2] & 0xff) << 0) + ((l_Ab[v2 + 1] & 0xff) << 8) + ((l_Ab[v2 + 2] & 0xff) << 16) + ((l_Ab[v2 + 3] & 0xff) << 24);

        try {
            a_Lm.b[0] = this.c_AALString[p1][1];
            a_Lm.b[1] = this.c_AALString[p1][2];
            int v4 = v3 + 512 + 152;
            a_Lm.c[0] = this.c_AALString[p1][3];
            a_Lm.c[1] = this.c_AALString[p1][4];
            for (int v5 = 0; v5 < 17; v5++) {
                a_Lm.a_Ab[v5] = l_Ab[v5 + v4];
            }
        } catch (Exception e2) {
        }
    }

    private void y(int p1) {
        int v2 = 2068 + 4 * p1;
        int v3 = ((l_Ab[v2] & 0xff) << 0) + ((l_Ab[v2 + 1] & 0xff) << 8) + ((l_Ab[v2 + 2] & 0xff) << 16) + ((l_Ab[v2 + 3] & 0xff) << 24) + 664;
        byte v4 = l_Ab[v3 + 2];
        int v5 = v3 + 17;
        int v7 = 0;

        try {
            for (; v7 < v4; v7++) {
                for (int v8 = 0; v8 < 3; v8++) {
                    a_ALf[v7].a_Ab[v8] = l_Ab[v8 + v5];
                }
                int v9 = v5 + 3;
                for (int v10 = 0; v10 < 3; v10++) {
                    for (int v13 = 0; v13 < 5; v13++) {
                        a_ALf[v7].b[v10 * 5 + v13] = l_Ab[v10 + 3 * v13 + v9];
                    }
                    a_ALf[v7].f_Ab[v10] = a_ALf[v7].b[v10 * 5 + 3];
                }

                int v11 = v9 + 15;
                for (int v12 = 0; v12 < 18; v12++) {
                    for (int v16 = 0; v16 < 2; v16++) {
                        a_ALf[v7].c[v12 * 2 + v16] = l_Ab[v12 + 18 * v16 + v11];
                    }
                    a_ALf[v7].g[v12] = a_ALf[v7].c[v12 * 2];
                }

                int v14 = v11 + 36;
                for (int v15 = 0; v15 < 2; v15++) {
                    for (int v19 = 0; v19 < 2; v19++) {
                        a_ALf[v7].d[v15 * 2 + v19] = l_Ab[v15 + 2 * v19 + v14];
                    }
                    a_ALf[v7].h[v15] = a_ALf[v7].d[v15 * 2];
                }

                v5 = v14 + 4;

                for (int v18 = 0; v18 < 3; v18++) {
                    for (int v20 = 0; v20 < 15; v20++) {
                        a_ALf[v7].e[15 * v18 + v20] = l_Ab[v20 + v5];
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
                byte v5 = l_Ab[v4 + 2];
                a_ALi[v3].a_Ab[2] = l_Ab[v4];
                a_ALi[v3].a_Ab[3] = l_Ab[v4 + 1];
                a_ALi[v3].a_Ab[5] = l_Ab[v4 + 10];
                a_ALi[v3].a_Ab[6] = l_Ab[v4 + 11];

                for (int v6 = 0; v6 < 2; v6++) {
                    if (a_ALi[v3].a_Ab[2 + v6] >= 0 && a_ALi[a_ALi[v3].a_Ab[2 + v6]].a_Ab[4] == -1) {
                        a_ALi[a_ALi[v3].a_Ab[2 + v6]].a_Ab[4] = (byte) v3;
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
        G_Ai = new int[4];
        H_Ai = new int[4];
        I_Ai = new int[4];
        b_Az = new boolean[4];
        e_LVector3D = new Vector3D();
        f_LVector3D = new Vector3D();
        m_AAi = new int[4][44];
        J_Ai = new int[15];
        J_Ai[0] = -1;
        K_Ai = new int[2];
        L_Ai = new int[6];
        n_AAi = new int[21][];
        for (int v1 = 0; v1 < 21; v1++) {
            n_AAi[v1] = new int[4];
        }
        c_ALVector3D = new Vector3D[21];
        for (int v2 = 0; v2 < 21; v2++) {
            c_ALVector3D[v2] = new Vector3D();
        }
        o_AAi = new int[2][];
        for (int v3 = 0; v3 < 2; v3++) {
            o_AAi[v3] = new int[2];
        }
        d_ALVector3D = new Vector3D[2];
        for (int v4 = 0; v4 < 2; v4++) {
            d_ALVector3D[v4] = new Vector3D();
        }
        z_Ai = new int[8];
        c_AAAi = new int[6][10][7];
        g_LVector3D = new Vector3D();
    }

    private void W() {
        g_LVector3D = null;

        if (c_AAAi != null) {
            for (int v1 = 0; v1 < 6; v1++) {
                for (int v4 = 0; v4 < 10; v4++) {
                    c_AAAi[v1][v4] = null;
                }
                c_AAAi[v1] = (int[][]) null;
            }

            c_AAAi = (int[][][]) null;
        }

        z_Ai = null;

        if (d_ALVector3D != null) {
            for (int v2 = 0; v2 < 2; v2++) {
                d_ALVector3D[v2] = null;
            }
            d_ALVector3D = null;
        }

        if (o_AAi != null) {
            for (int v3 = 0; v3 < 2; v3++) {
                o_AAi[v3] = null;
            }
            o_AAi = (int[][]) null;
        }

        if (c_ALVector3D != null) {
            for (int v5 = 0; v5 < 21; v5++) {
                c_ALVector3D[v5] = null;
            }
            c_ALVector3D = null;
        }

        if (n_AAi != null) {
            for (int v6 = 0; v6 < 21; v6++) {
                n_AAi[v6] = null;
            }
            n_AAi = (int[][]) null;
        }

        L_Ai = null;
        K_Ai = null;
        J_Ai = null;

        if (m_AAi != null) {
            for (int v7 = 0; v7 < 4; v7++) {
                m_AAi[v7] = null;
            }
            m_AAi = (int[][]) null;
        }

        f_LVector3D = null;
        e_LVector3D = null;
        b_Az = null;
        I_Ai = null;
        H_Ai = null;
        G_Ai = null;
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
                if (a_ALFigure[5 + v2] != null) {
                    a_ALFigure[5 + v2].setTexture(c_ALTexture[0]);
                }
            }

            for (int v4 = 0; v4 < 2; v4++) {
                b_ALTexture[v4] = null;
            }
        }

        if (p1 <= 0) {
            this.v();

            for (int v3 = 0; v3 < 1; v3++) {
                a_ALFigure[6 + v3] = null;
                a_ALActionTable[5 + v3] = null;
            }

            a_ALFigure[0] = null;
            a_ALActionTable[0] = null;
        }
    }

    private void c(boolean p1) {
        for (int v2 = 0; v2 < 4; v2++) {
            if (!p1 && v2 == 0) {
                continue;
            }
            for (int v4 = 0; v4 < 44; v4++) {
                m_AAi[v2][v4] = 0;
            }
        }

        if (p1) {
            m_AAi[0][0] = 0;
            m_AAi[0][1] = 1;
            m_AAi[0][2] = 2000;
            m_AAi[0][3] = 2000;
            m_AAi[0][12] = 120;
            m_AAi[0][4] = 200;
            m_AAi[0][31] = 0;
            m_AAi[0][24] = -1;
            if (a_Lm.a_Ab[6] == 2) {
                m_AAi[0][2] = 2000 * (a_Lm.a_Ab[7] & 0xff) / 100;
            }
        }

        for (int v3 = 0; v3 < 3; v3++) {
            m_AAi[v3 + 1][0] = -1;
            m_AAi[v3 + 1][28] = 1;
            if ((a_ALf[z_i].e[15 * v3 + 5] & 0xff) <= 0) {
                continue;
            }
            m_AAi[v3 + 1][1] = 1;
            m_AAi[v3 + 1][12] = 120;
            m_AAi[v3 + 1][0] = a_ALf[z_i].e[15 * v3] & 0xff;
            m_AAi[v3 + 1][13] = a_ALf[z_i].e[15 * v3 + 7];
            m_AAi[v3 + 1][14] = a_ALf[z_i].e[15 * v3 + 4];
            m_AAi[v3 + 1][16] = a_ALf[z_i].e[15 * v3 + 13];
            m_AAi[v3 + 1][15] = a_ALf[z_i].e[15 * v3 + 1] & 0xff;
            m_AAi[v3 + 1][22] = a_ALf[z_i].e[15 * v3 + 12] & 0xff;
            m_AAi[v3 + 1][28] = 0;
            m_AAi[v3 + 1][18] = (a_ALf[z_i].e[15 * v3 + 8] & 0xff) * 10;
            m_AAi[v3 + 1][19] = a_ALf[z_i].e[15 * v3 + 9] & 0xff;
            m_AAi[v3 + 1][20] = a_ALf[z_i].e[15 * v3 + 10] & 0xff;
            m_AAi[v3 + 1][21] = a_ALf[z_i].e[15 * v3 + 11] & 0xff;
            m_AAi[v3 + 1][31] = a_ALf[z_i].e[15 * v3 + 14];
            m_AAi[v3 + 1][2] = (a_ALf[z_i].e[15 * v3 + 5] & 0xff) * 100;
            m_AAi[v3 + 1][3] = (a_ALf[z_i].e[15 * v3 + 5] & 0xff) * 100;
            m_AAi[v3 + 1][4] = (a_ALf[z_i].e[15 * v3 + 6] & 0xff) * 10;
            m_AAi[v3 + 1][35] = a_ALf[z_i].e[15 * v3 + 3] & 0xff;

            if (C_i == 2) {
                m_AAi[v3 + 1][18] += 5 * a_Ld.a_Ai[4] / 5;
                m_AAi[v3 + 1][2] += 10 * a_Ld.a_Ai[4] / 5;
                m_AAi[v3 + 1][3] += 10 * a_Ld.a_Ai[4] / 5;
            }
        }

        for (int v5 = 0; v5 < 15; v5++) {
            J_Ai[v5] = 0;
        }
        J_Ai[0] = -1;
        J_Ai[1] = -1;

        if (m_AAi[1][0] > 4) {
            J_Ai[0] = a_ALf[z_i].e[0] & 0xff;

            if (C_i == 2) {
                m_AAi[1][18] += 5 * a_Ld.a_Ai[4] / 5;
                m_AAi[1][2] += 10 * a_Ld.a_Ai[4] / 5;
                m_AAi[1][3] += 10 * a_Ld.a_Ai[4] / 5;
            }

            int v6 = 0;
            for (int v7 = 0; v7 < 3; v7++) {
                if (m_AAi[v7 + 1][2] > 0) {
                    v6++;
                }
            }

            J_Ai[10] = v6;
        }
    }

    private void A(int p1) {
        for (int v2 = 0; v2 < 4; v2++) {
            if ((p1 != -1 && p1 != v2) || m_AAi[v2][0] < 0) {
                continue;
            }
            int v3;
            if (v2 == 0) {
                v3 = a_ALf[z_i].a_Ab[1] & 0xff;
                n_Ai[v2] = (a_ALf[z_i].a_Ab[2] * 1024 + 2048) % 4096;

                if (z_i != B_i) {
                    for (int v7 = 0; v7 < 3; v7++) {
                        if (a_ALf[z_i].b[v7 * 5] == B_i) {
                            v3 = a_ALf[z_i].b[v7 * 5 + 1] & 0xff;
                            n_Ai[v2] = a_ALf[z_i].b[v7 * 5 + 2] * 1024 % 4096;
                            break;
                        }
                    }
                }

                s_Ai[v2] = 0;
                t_Ai[v2] = -1;
            } else {
                v3 = a_ALf[z_i].e[15 * (v2 - 1) + 2] & 0xff;

                if (J_Ai[0] == 5) {
                    s_Ai[v2] = 0;
                    t_Ai[v2] = -1;
                    m_Ai[v2] = 4096;
                    n_Ai[v2] = 4096;
                    o_Ai[v2] = 4096;
                } else {
                    s_Ai[v2] = this.e_AAb[m_AAi[v2][0]][8];
                    t_Ai[v2] = -1;
                }
            }

            int[] v8 = g_Ai;
            int v9 = v3 % 16 * 400 - 3200 + 200;

            j_Ai[v2] = v9;
            v8[v2] = v9;

            int[] v10 = h_Ai;
            int[] v11 = k_Ai;
            int v12 = (a_Lk.a_Ab[v3] & 0xff) * 150;

            v11[v2] = v12;
            v10[v2] = v12;

            int[] v13 = i_Ai;
            int v14 = (v3 / 16 * 400 - 3200 + 200) * -1;

            l_Ai[v2] = v14;
            v13[v2] = v14;
            if (J_Ai[0] == 5) {
                g_Ai[v2] -= 200;
            }
            G_Ai[v2] = this.c_i(g_Ai[v2], i_Ai[v2]);
            H_Ai[v2] = h_Ai[v2] / 150;
            I_Ai[v2] = this.b_i(v2);
            b_Az[v2] = true;
            u_Ai[v2] = 0;
        }
    }

    private void X() {
        this.d(true);
    }

    private void d(boolean p1) {
        System.gc();
        B_i = 0;
        this.aa();
        this.p();
        X = -1;
        P = 0;
        a_LFigureLayout.setPerspective(50, 25000, 682);

        for (int v2 = 0; v2 < a_Lm.a_Ab[2]; v2++) {
            for (int v4 = 0; v4 < 3; v4++) {
                a_ALf[v2].b[v4 * 5 + 3] = a_ALf[v2].f_Ab[v4];
            }
            for (int v5 = 0; v5 < 18; v5++) {
                a_ALf[v2].c[v5 * 2] = a_ALf[v2].g[v5];
            }
            for (int v6 = 0; v6 < 2; v6++) {
                a_ALf[v2].d[v6 * 2] = a_ALf[v2].h[v6];
            }
        }

        b_i = this.e_i(2, -1);
        this.ae();
        this.ag();
        a_Ld.b();
        for (int v3 = 0; v3 < 8; v3++) {
            C_Ai[v3] = 0;
        }
        B_Ai[1] = this.a_Lh.k[A_Ai[1]];
        B_Ai[2] = this.a_Lh.l[A_Ai[2]];
        B_Ai[0] = this.a_Lh.m[A_Ai[0]];
        z_Ai[0] = 0;
        z_Ai[1] = 0;
        z_Ai[3] = -1;
        z_Ai[4] = -1;
        z_Ai[5] = -1;
        z_Ai[6] = -1;
        z_Ai[7] = -1;
        t_i = 0;
        w_i = 0;
        v_i = 6;
        M_i = -1;
        l_z = false;
        m_z = false;
        n_z = false;
        N_i = -1;
        O_i = 0;
        d_b = 3;
        Y = 0;
        U = -1;
        V = 0;
        W = -1;
        e_LVector3D.x = 0;
        e_LVector3D.y = 0;
        e_LVector3D.z = 0;
        b_b = 3;
        this.b_z();

        if (p1) {
            this.c_v(8);
            this.a_v(2, 11);
        }
    }

    private void Y() {
        this.a_v(0, 0);
        this.F();
        this.z(4);
        b_b = 3;
        c_b = 3;
        t_i = 0;
        w_i = 0;
        v_i = 6;
        System.gc();

        try {
            Thread.sleep(10L);
        } catch (Exception e2) {
        }
    }

    private void Z() {
        int v1 = a_Lj.a_i();
        a_Lj.b_i();

        if (N_i >= 0) {
            this.e(N_i == 1);
            if (a_Ld.a_Ai[4] == 1) {
                this.c_v(8);
            }
            if (N_i == 1) {
                b_b = 9;
            }
            N_i = -1;
            return;
        }

        if (a_Lm.a_Ab[6] == 8) {
            a_LLight.setDirIntensity(16 * (a_Lm.a_Ab[7] & 0xff));
            a_LLight.setAmbIntensity(16 * (a_Lm.a_Ab[7] & 0xff));
        } else {
            a_LLight.setDirIntensity(4096);
            a_LLight.setAmbIntensity(1536);
        }

        if (m_AAi[0][43] > 0) {
            a_LLight.setDirIntensity(4096);
            a_LLight.setAmbIntensity(4096);
            if (b_b == 0) {
                m_AAi[0][43]--;
            }
        }

        if (b_b >= 3) {
            if (b_b == 3) {
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;
                    b_b = 5;
                    this.a_v(2, 3);
                    v_i = 6;
                }
            } else if (b_b == 5) {
                if (v_i <= -20) {
                    v_i = 0;
                    b_b = 0;
                }
            } else if (b_b == 6) {
                if (v_i == 0 && w_i == 0) {
                    w_i = 1;
                    this.a_v(0, 0);
                }
            } else if (b_b == 8) {
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;

                    switch (L_i) {
                        case 0:
                            w_i = 0;
                            this.j_v();
                            b_b = 10;
                            break;
                        case 1:
                            this.a_v(2);
                            this.j_v();
                            break;
                        default:
                            break;
                    }
                } else if ((v1 & 0x1000) != 0) {
                    L_i--;
                    L_i += 2;
                    L_i %= 2;
                } else if ((v1 & 0x8000) != 0) {
                    L_i++;
                    L_i %= 2;
                }
            } else if (b_b == 7) {
                if (v_i == -20 && w_i == 0) {
                    if (C_i == -1) {
                        w_i = 1;
                    } else {
                        this.j_v();
                        this.a_v(4);
                    }
                }
            } else if (b_b == 9) {
                b_b = 3;
            } else if (b_b == 10) {
                B_i = 0;
                z_i = 0;
                this.d(false);
                a_Ld.a_Ai[4] = 0;
                N_i = 1;
            } else if (b_b == 11 || b_b == 12) {
                if ((v1 & 0x1000) != 0) {
                    this.j_i--;
                } else if ((v1 & 0x8000) != 0) {
                    this.j_i++;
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
                    this.a_v(2, 3);
                    b_b = 0;
                }
            }

            if (v_i > 0) {
                v_i--;
            }
            if (b_b == 0 && w_i == 0) {
                this.ao();
            }
            return;
        }

        if (M_i >= 0) {
            if (this.a_z()) {
                this.o(0);
                return;
            }

            M_i = -1;
            this.F();
        }

        if (b_b == 2) {
            this.aH();
            return;
        }

        if (t_i <= 0 && this.a_z(v1)) {
            this.a_v(1, 0);
            return;
        }

        this.A();
        this.w();
        if (t_i <= 0) {
            this.x();
        }
        if (s_Ai[0] == 2 && u_Ai[0] == 6) {
            m_AAi[0][12] = 120;
        }
        if (b_b == 0) {
            this.y();
        }

        for (int v2 = 1; v2 < 4; v2++) {
            if (m_AAi[v2][0] >= 0
                    && J_Ai[0] == -1
                    && s_Ai[v2] == this.e_AAb[m_AAi[v2][0]][2]
                    && this.e_AAb[m_AAi[v2][0]][12] < u_Ai[v2]) {
                m_AAi[v2][12] = 120;
            }
        }

        this.ac();
        if (J_Ai[0] == -1) {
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
        I_Ai[0] = this.b_i(0);

        if (b_b == 0 && w_i == 0) {
            this.ao();

            if (this.c_z()) {
                if (a_Ld.a_Ai[0] == 0) {
                    w_i = 1;
                } else if (a_Ld.a_Ai[0] == 1) {
                    v_i = 48;
                    b_b = 7;
                } else {
                    v_i = 48;
                    b_b = 6;
                }

                this.a_v(0, 0);
            }
        }
    }

    private void m(Graphics p1) {
        p1.fillRect(0, 0, this.getWidth(), this.getHeight());
        if (N_i >= 0) {
            return;
        }

        if (b_b == 2) {
            this.v(p1);
            return;
        }

        if (M_i >= 0) {
            this.G();
        } else if (this.b_z()) {
            return;
        }

        p1.setColor(0x000000);

        if (b_b == 9) {
            this.b(p1, 1, 1, 0);
            return;
        }

        if (b_b == 10) {
            this.b(p1, 0, 1, 0);
            return;
        }

        if (t_i == 0 && w_i == 0) {
            if (b_b == 0) {
                if (M_i < 0) {
                    this.f(p1);
                    this.g(p1);
                    this.h(p1);
                    this.j(p1);
                    this.i(p1);
                    this.n(a_LGraphics3D);
                    a_LGraphics3D.flush();
                }
            } else if (b_b == 3) {
                if (s_i % 15 < 10) {
                    this.a(p1, this.f_ALString[44], 0, 342, 1, true, true);
                }
            } else if (b_b == 11) {
                this.d(p1);
            } else if (b_b == 12) {
                this.e(p1);
            }
        }

        a_LGraphics3D.release(p1);
        p1.setClip(0, 40, 260, 180);
        a_LGraphics3D.bind(p1);
        this.m(a_LGraphics3D);
        a_LGraphics3D.flush();

        if (M_i >= 0) {
            this.b(a_LGraphics3D, 0);
        } else {
            this.a(a_LGraphics3D);
            this.b(a_LGraphics3D);
            this.d(a_LGraphics3D);
            this.e(a_LGraphics3D);
            if (b_b == 0) {
                this.f(a_LGraphics3D);
            }
            this.g(a_LGraphics3D);
            this.h(a_LGraphics3D);
            this.k(a_LGraphics3D);
            if (m_AAi[0][24] > 0) {
                this.l(a_LGraphics3D);
            }
        }

        this.c(a_LGraphics3D);
        this.i(a_LGraphics3D);
        this.j(a_LGraphics3D);
        a_LGraphics3D.flush();

        if (t_i == 0 && w_i == 0) {
            this.k(p1);
            this.n(a_LGraphics3D);
            a_LGraphics3D.flush();
        }

        p1.setClip(0, 0, this.d_i, this.e_i);

        if (b_b >= 5) {
            if (b_b == 5) {
                if (v_i < this.c_AAi[51][3] >> 1 && v_i > 0) {
                    this.b(
                        p1,
                        (C_i == -1 ? this.f_ALString[101] : this.f_ALString[88])
                            + this.f_ALString[166]
                            + this.f_ALString[117],
                        0,
                        101,
                        -v_i
                    );
                }

                if (v_i <= 0) {
                    this.b(
                        p1,
                        (C_i == -1 ? this.f_ALString[101] : this.f_ALString[88])
                            + this.f_ALString[166]
                            + this.f_ALString[117],
                        0,
                        101,
                        0
                    );
                    v_i--;
                }
            } else if (b_b == 6) {
                if (48 - v_i < this.c_AAi[51][3] >> 1) {
                    int v2 = this.c_AAi[51][3];
                    int v3 = v_i;

                    this.b(p1, this.f_ALString[102], 0, 101, -((v2 >> 1) - (48 - v3)));
                } else {
                    this.b(p1, this.f_ALString[102], 0, 101, 0);
                }

                if (v_i == 0) {
                    this.b(p1, this.f_ALString[102], 0, 101, 0);
                } else {
                    v_i--;
                }
            } else if (b_b == 7) {
                if (48 - v_i < this.c_AAi[51][3] >> 1) {
                    int v4 = this.c_AAi[51][3];
                    int v5 = v_i;

                    this.b(p1, this.f_ALString[119], 0, 101, -((v4 >> 1) - (48 - v5)));
                } else if (w_i == 0) {
                    this.b(p1, this.f_ALString[119], 0, 101, 0);
                    v_i--;
                }
            }

            this.n(a_LGraphics3D);
            a_LGraphics3D.flush();
        } else if (b_b == 3 || b_b == 4) {
            this.a(a_LGraphics3D, 2);
            a_LGraphics3D.flush();

            if (x_i < 50) {
                this.a(p1, this.f_ALString[101] + this.f_ALString[166] + (x_i + 1), 9, 70, 0, true, true);
                this.a(p1, a_Lm.a_ALString[0], 9, 90, 0, true, true);
            } else {
                this.a(p1, this.f_ALString[26 + C_i], 9, 70, 0, true, true);
            }

            if (x_i < 50) {
                this.a(p1, this.f_ALString[158], 7, 130, 0, true, true);
            }
            this.a(p1, this.a_ALString(), 150, 17, 4, true, 0);
        }

        if (t_i > 0) {
            this.M();
            this.a(a_LGraphics3D, t_i, 20, 0, true, true, true);
            a_LGraphics3D.flush();
            this.b_z();
            if (w_i >= 18) {
                return;
            }
        } else if (w_i > 0) {
            this.M();
            if (a_Ld.a_Ai[0] == 0 || a_Ld.a_Ai[0] == 1) {
                this.a(a_LGraphics3D, w_i, 20, 1, false, true, true);
            } else {
                this.a(a_LGraphics3D, w_i, 20, 0, true, true, true);
            }
            a_LGraphics3D.flush();
            this.b_z();

            if (b_b == 8) {
                String[] v6 = new String[] { this.f_ALString[146], this.f_ALString[147] };
                p1.setColor(0xFFFFFF);
                this.b(p1, this.f_ALString[106], 0, 101, 0);
                this.n(a_LGraphics3D);
                a_LGraphics3D.flush();
                this.a(p1, this.f_ALString[159], 9, 234, 1, true, true);

                for (int v7 = 0; v7 < v6.length; v7++) {
                    boolean v8 = L_i == v7;
                    this.a(p1, v6[v7], 0, 18 * (15 + v7), 1, v8, v8);
                }
            }

            if (w_i >= 18) {
                return;
            }
        } else if (M_i < 0) {
            if (m_AAi[0][37] > 0 && b_b != 4) {
                this.a(a_LGraphics3D, m_AAi[0][37] != 1 ? 1 : 0);
                a_LGraphics3D.flush();
            }

            if (b_b == 0 && (J_Ai[0] == -1 || m_AAi[1][1] != 0)) {
                C_Ai[0]++;
                if (C_Ai[0] > 99999) {
                    C_Ai[0] = 99999;
                }
            }
        }
    }

    private void a(int p1, Displayable p2) {
        if (p1 == 2) {
            if (b_b != 2 && b_b != 4) {
                c_b = b_b;
                b_b = 2;
                this.i_v();
                this.j_v();
                this.aC();
            }
        } else if (p1 == 1) {
            if (b_b == 2) {
                if (ao == 0) {
                    this.g(11, ap);
                } else if (ao == 2) {
                    this.a_v(1, 9);
                    ao = 0;
                    ap = aq;
                    this.c_v(0);
                } else {
                    this.a_v(1, 9);
                    ao = 0;
                    ap = aq;
                    this.c_v(0);
                }
            } else if (b_b == 11 || b_b == 12) {
                this.a_v(2, 3);
                b_b = 0;
            }
        } else if (p1 == 4) {
            if (b_b == 4) {
                b_b = c_b;
                if (b_b == 3) {
                    this.a_v(2, 0);
                } else {
                    this.a_v(2, 3);
                }
                this.c_v(8);
            }
        } else if (p1 == 3) {
            if (b_b != 2 && b_b != 4) {
                c_b = b_b;
                b_b = 4;
                this.i_v();
                this.a_v(4, 0);
            }
        } else if (p1 == 7 && ao == 2) {
            D_Ai[0] = 640;
            D_Ai[1] = 65600;
            D_Ai[2] = 3072;
            D_Ai[3] = 10;
            D_Ai[4] = 1;
            this.c_v(0);
        }
    }

    private boolean b_z() {
        boolean v1 = false;
        boolean v2 = false;
        int v3 = this.a_i(G_Ai[0]);

        if ((v3 != -1 || X == -1) && X != v3) {
            X = v3;
            v2 = true;
            g_LVector3D.x = c_AAAi[a_ALf[z_i].a_Ab[0]][X][0];
            g_LVector3D.y = c_AAAi[a_ALf[z_i].a_Ab[0]][X][1] + (((a_Lk.a_Ab[G_Ai[0]] & 0xff) * 150) >> 1);
            g_LVector3D.z = c_AAAi[a_ALf[z_i].a_Ab[0]][X][2];

            if (c_AAAi[a_ALf[z_i].a_Ab[0]][X][6] != 3) {
                f_LVector3D.x = g_Ai[0];
                f_LVector3D.y = h_Ai[0];
                f_LVector3D.z = -i_Ai[0];
            } else {
                f_LVector3D.x = c_AAAi[a_ALf[z_i].a_Ab[0]][X][3];
                f_LVector3D.y = c_AAAi[a_ALf[z_i].a_Ab[0]][X][4];
                f_LVector3D.z = c_AAAi[a_ALf[z_i].a_Ab[0]][X][5];
            }

            o_z = true;
            l_i = g_LVector3D.x;
            m_i = g_LVector3D.y;
            n_i = g_LVector3D.z;
            o_i = f_LVector3D.x;
            p_i = f_LVector3D.y + 100;
            q_i = f_LVector3D.z;
            a_LVector3D.x = l_i;
            a_LVector3D.y = m_i;
            a_LVector3D.z = n_i;
            b_LVector3D.x = o_i - l_i;
            b_LVector3D.y = p_i - m_i;
            b_LVector3D.z = q_i - n_i;
            c_LVector3D.x = 0;
            c_LVector3D.y = 4096;
            c_LVector3D.z = 0;

            try {
                a_LAffineTrans.setViewTrans(a_LVector3D, b_LVector3D, c_LVector3D);
            } catch (Exception e2) {
            }
        }

        if (c_AAAi[a_ALf[z_i].a_Ab[0]][X][6] == 2 && b_b == 0) {
            if (P > 0) {
                P--;
                g_LVector3D.x -= Q / (4 - P);
                g_LVector3D.z += R / (4 - P);
            } else {
                int v8 = g_LVector3D.x;
                int v9 = g_LVector3D.z;

                d_LVector3D.x = g_LVector3D.x - g_Ai[0];
                d_LVector3D.y = 0;
                d_LVector3D.z = -g_LVector3D.z - i_Ai[0];
                int v10 = this.a(d_LVector3D);
                if (v10 > 1800) {
                    g_LVector3D.x += (a_LAffineTrans.m02 * (v10 - 1800)) >> 12;
                    g_LVector3D.z += (a_LAffineTrans.m22 * (v10 - 1800)) >> 12;
                } else if (v10 < 850) {
                    P = 4;
                    Q = g_LVector3D.x - g_Ai[0];
                    R = -g_LVector3D.z - i_Ai[0];
                    if (Math.abs(g_LVector3D.x - Q * 3) >= 3200) {
                        Q *= -1;
                    }
                    if (Math.abs(g_LVector3D.z + R * 3) >= 3200) {
                        R *= -1;
                    }
                    g_LVector3D.x -= Q;
                    g_LVector3D.z += R;
                } else if (v10 < 1300) {
                    g_LVector3D.x += (a_LAffineTrans.m02 * (v10 - 1300)) >> 12;
                    g_LVector3D.z += (a_LAffineTrans.m22 * (v10 - 1300)) >> 12;
                }

                int v11 = this.c_i(g_LVector3D.x, -g_LVector3D.z);
                if (P <= 0) {
                    boolean v12 = false;
                    if (v11 == -1) {
                        v12 = true;
                    } else if (v3 == -1) {
                        v12 = true;
                    } else if (g_LVector3D.y <= (a_Lk.a_Ab[v11] & 0xff) * 150) {
                        v12 = true;
                    }

                    if (v12) {
                        g_LVector3D.x = v8;
                        g_LVector3D.z = v9;
                    }
                }
            }
        }

        l_i = g_LVector3D.x;
        m_i = g_LVector3D.y;
        n_i = g_LVector3D.z;

        if (c_AAAi[a_ALf[z_i].a_Ab[0]][X][6] != 3 && b_b == 0) {
            int[] v6 = new int[3];
            for (int v7 = 0; v7 < 3; v7++) {
                if (v7 == 0) {
                    v6[v7] = f_LVector3D.x - g_Ai[0];
                }
                if (v7 == 1) {
                    v6[v7] = f_LVector3D.y - h_Ai[0];
                }
                if (v7 == 2) {
                    v6[v7] = f_LVector3D.z + i_Ai[0];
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

            f_LVector3D.x -= v6[0];
            f_LVector3D.y -= v6[1];
            f_LVector3D.z -= v6[2];
        }

        o_i = f_LVector3D.x;
        p_i = f_LVector3D.y + 100;
        q_i = f_LVector3D.z;

        if (c_AAAi[a_ALf[z_i].a_Ab[0]][X][6] == 1) {
            l_i += f_LVector3D.x - c_AAAi[a_ALf[z_i].a_Ab[0]][X][3];
            m_i += f_LVector3D.y - c_AAAi[a_ALf[z_i].a_Ab[0]][X][4];
            n_i += f_LVector3D.z - c_AAAi[a_ALf[z_i].a_Ab[0]][X][5];
        }

        a_LVector3D.x = l_i;
        a_LVector3D.y = m_i;
        a_LVector3D.z = n_i;
        b_LVector3D.x = o_i - l_i;
        b_LVector3D.y = p_i - m_i;
        b_LVector3D.z = q_i - n_i;
        c_LVector3D.x = 0;
        c_LVector3D.y = 4096;
        c_LVector3D.z = 0;

        try {
            a_LAffineTrans.setViewTrans(a_LVector3D, b_LVector3D, c_LVector3D);
        } catch (Exception e3) {
        }

        if (c_AAAi[a_ALf[z_i].a_Ab[0]][X][6] == 2) {
            if (v2) {
                int v20 = g_LVector3D.x;
                int v21 = g_LVector3D.z;

                d_LVector3D.x = 0;
                d_LVector3D.y = 0;
                d_LVector3D.z = 0;
                d_LVector3D.x = g_LVector3D.x - g_Ai[0];
                d_LVector3D.z = -g_LVector3D.z - i_Ai[0];
                int v22 = this.a(d_LVector3D);
                if (v22 > 1800) {
                    g_LVector3D.x += (a_LAffineTrans.m02 * (v22 - 1800)) >> 12;
                    g_LVector3D.z += (a_LAffineTrans.m22 * (v22 - 1800)) >> 12;
                } else if (v22 < 1300) {
                    g_LVector3D.x += (a_LAffineTrans.m02 * (v22 - 1300)) >> 12;
                    g_LVector3D.z += (a_LAffineTrans.m22 * (v22 - 1300)) >> 12;
                }
            }

            Vector3D v16 = a_LVector3D;
            int v17 = g_LVector3D.x;

            l_i = v17;
            v16.x = v17;

            Vector3D v18 = a_LVector3D;
            int v19 = g_LVector3D.z;

            n_i = v19;
            v18.z = v19;

            try {
                a_LAffineTrans.setViewTrans(a_LVector3D, b_LVector3D, c_LVector3D);
            } catch (Exception e4) {
            }
        }

        if (t_i > 0) {
            a_LAffineTrans.m23 -= u_i * t_i;

            if (t_i <= 20) {
                a_LFigureLayout.setPerspective(50, 25000, 682 + t_i * 25);
                t_i++;
            } else {
                z_i = A_i;
                N_i = 0;
                t_i = 0;
                a_LFigureLayout.setPerspective(50, 25000, 682);
                v1 = true;
            }
        } else if (w_i > 0) {
            if (w_i <= 20) {
                w_i++;
            } else if (a_Ld.a_Ai[0] == 0 || a_Ld.a_Ai[0] == 1) {
                if (C_i == -1) {
                    if (b_b < 8) {
                        L_i = 0;
                        b_b = 8;
                    }
                } else {
                    this.a_v(4);
                    this.j_v();
                }
            } else if (C_i == -1) {
                this.a_v(10);
                this.j_v();
            } else {
                this.a_v(4);
                this.j_v();
            }
        }

        return v1;
    }

    private void aa() {
        for (int v1 = 0; v1 < 4; v1++) {
            G_Ai[v1] = this.c_i(g_Ai[v1], i_Ai[v1]);
            H_Ai[v1] = h_Ai[v1] / 150;
        }
    }

    private int c_i(int p1, int p2) {
        if (Math.abs(p1) >= 3200 || Math.abs(p2) >= 3200) {
            return -1;
        }
        return (-p2 + 3200) / 400 * 16 + (p1 + 3200) / 400;
    }

    private int b_i(int p1) {
        if (G_Ai[p1] < 0) {
            return 0;
        }
        int v2 = (this.c_AAb[m_AAi[p1][0]][1] & 0xff) * 10;
        if (v2 <= 0) {
            return a_Lk.a_Ab[G_Ai[p1]] & 0xff;
        }

        int v3 = (g_Ai[p1] + 3200) % 400 - 200;
        int v4 = (-i_Ai[p1] + 3200) % 400 - 200;
        int v5 = 0;

        if (Math.abs(v3) + v2 >= 200) {
            if (v3 >= 0) {
                if (G_Ai[p1] % 16 + 1 < 16) {
                    v5 |= 1;
                    if (a_Lk.a_Ab[G_Ai[p1] + 1] > a_Lk.a_Ab[G_Ai[p1]]) {
                        return a_Lk.a_Ab[G_Ai[p1] + 1] & 0xff;
                    }
                }
            } else if (G_Ai[p1] % 16 - 1 >= 0) {
                v5 |= 0x10;
                if (a_Lk.a_Ab[G_Ai[p1] - 1] > a_Lk.a_Ab[G_Ai[p1]]) {
                    return a_Lk.a_Ab[G_Ai[p1] - 1] & 0xff;
                }
            }
        }

        if (Math.abs(v4) + v2 >= 200) {
            if (v4 < 0) {
                if (G_Ai[p1] / 16 - 1 >= 0) {
                    v5 |= 0x100;
                    if (a_Lk.a_Ab[G_Ai[p1] - 16] > a_Lk.a_Ab[G_Ai[p1]]) {
                        return a_Lk.a_Ab[G_Ai[p1] - 16] & 0xff;
                    }
                }
            } else if (G_Ai[p1] / 16 + 1 < 16) {
                v5 |= 0x1000;
                if (a_Lk.a_Ab[G_Ai[p1] + 16] > a_Lk.a_Ab[G_Ai[p1]]) {
                    return a_Lk.a_Ab[G_Ai[p1] + 16] & 0xff;
                }
            }
        }

        switch (v5) {
            case 257:
                if (a_Lk.a_Ab[G_Ai[p1] - 16 + 1] <= a_Lk.a_Ab[G_Ai[p1]]) {
                    break;
                }
                return a_Lk.a_Ab[G_Ai[p1] - 16 + 1] & 0xff;
            case 4097:
                if (a_Lk.a_Ab[G_Ai[p1] + 16 + 1] <= a_Lk.a_Ab[G_Ai[p1]]) {
                    break;
                }
                return a_Lk.a_Ab[G_Ai[p1] + 16 + 1] & 0xff;
            case 272:
                if (a_Lk.a_Ab[G_Ai[p1] - 16 - 1] <= a_Lk.a_Ab[G_Ai[p1]]) {
                    break;
                }
                return a_Lk.a_Ab[G_Ai[p1] - 16 - 1] & 0xff;
            case 4112:
                if (a_Lk.a_Ab[G_Ai[p1] + 16 - 1] > a_Lk.a_Ab[G_Ai[p1]]) {
                    return a_Lk.a_Ab[G_Ai[p1] + 16 - 1] & 0xff;
                }
                break;
            default:
                break;
        }

        return a_Lk.a_Ab[G_Ai[p1]] & 0xff;
    }

    private void ab() {
        for (int v1 = 0; v1 < 4; v1++) {
            if ((J_Ai[0] != -1 && v1 > 1) || m_AAi[v1][0] < 0) {
                continue;
            }

            int v2 = v1 == 0 ? 80 : 10;
            boolean v3 = n_Ai[v1] < 2048;
            boolean v4 = n_Ai[v1] < 1024 || (2048 <= n_Ai[v1] && n_Ai[v1] < 3072);

            if (this.a_z(v1, 0, false)) {
                boolean v5 = g_Ai[v1] > j_Ai[v1];
                g_Ai[v1] = j_Ai[v1];
                i_Ai[v1] = l_Ai[v1];

                if (Math.abs(g_Ai[v1]) >= Math.abs(i_Ai[v1])) {
                    if (v4) {
                        i_Ai[v1] -= v2 * (v5 ? 1 : -1);
                    } else {
                        i_Ai[v1] += v2 * (v5 ? 1 : -1);
                    }
                } else if (v3) {
                    int[] v11 = g_Ai;
                    v11[v1] = v11[v1] - v2 * -1;
                } else {
                    int[] v9 = g_Ai;
                    v9[v1] = v9[v1] + v2 * -1;
                }

                G_Ai[v1] = this.c_i(g_Ai[v1], i_Ai[v1]);
                if (v1 >= 1) {
                    this.B(v1);
                }
            }

            if (this.a_z(v1, 0, false)) {
                g_Ai[v1] = j_Ai[v1];
                i_Ai[v1] = l_Ai[v1];
                G_Ai[v1] = this.c_i(g_Ai[v1], i_Ai[v1]);
            }

            if (m_AAi[v1][14] == 1) {
                continue;
            }

            if (this.a_z(v1, 1, false)) {
                int v6 = l_Ai[v1];
                int v7 = j_Ai[v1];
                boolean v8 = g_Ai[v1] > j_Ai[v1];

                g_Ai[v1] = j_Ai[v1];
                i_Ai[v1] = l_Ai[v1];
                if (v4) {
                    i_Ai[v1] -= v2 * (v8 ? 1 : -1);
                } else {
                    i_Ai[v1] += v2 * (v8 ? 1 : -1);
                }
                G_Ai[v1] = this.c_i(g_Ai[v1], i_Ai[v1]);

                if (this.a_z(v1, 0, false)) {
                    g_Ai[v1] = j_Ai[v1];
                    i_Ai[v1] = l_Ai[v1];
                    G_Ai[v1] = this.c_i(g_Ai[v1], i_Ai[v1]);
                } else if (this.a_z(v1, 1, false)) {
                    g_Ai[v1] = j_Ai[v1];
                    i_Ai[v1] = l_Ai[v1];

                    if (v3) {
                        int[] v19 = g_Ai;
                        v19[v1] = v19[v1] - v2 * -1;
                    } else {
                        int[] v17 = g_Ai;
                        v17[v1] = v17[v1] + v2 * -1;
                    }

                    G_Ai[v1] = this.c_i(g_Ai[v1], i_Ai[v1]);

                    if (this.a_z(v1, 0, false)) {
                        g_Ai[v1] = j_Ai[v1];
                        i_Ai[v1] = l_Ai[v1];
                        G_Ai[v1] = this.c_i(g_Ai[v1], i_Ai[v1]);
                    } else if (this.a_z(v1, 1, false)) {
                        g_Ai[v1] = j_Ai[v1];
                        i_Ai[v1] = l_Ai[v1];
                        G_Ai[v1] = this.c_i(g_Ai[v1], i_Ai[v1]);
                    }
                }
            }

            if (m_AAi[v1][8] <= 0 && (a_Lk.a_Ab[G_Ai[v1]] & 0xff) == H_Ai[v1] + 1) {
                h_Ai[v1] = (a_Lk.a_Ab[G_Ai[v1]] & 0xff) * 150;
            }
        }
    }

    private boolean a_z(int p1, int p2, boolean p3) {
        byte v4 = this.c_AAb[m_AAi[p1][0]][1];
        if (p2 == 0) {
            if (G_Ai[p1] < 0) {
                return true;
            }
        } else if (p2 == 1) {
            int v6 = p1 == 0 ? this.b_i(p1) : a_Lk.a_Ab[G_Ai[p1]] & 0xff;
            if (v6 >= 0 && v6 > H_Ai[p1] + 1) {
                return true;
            }
        }

        return false;
    }

    private void ac() {
        if (m_AAi[0][1] == 0) {
            return;
        }
        Vector3D v1 = new Vector3D();
        for (int v2 = 1; v2 <= 3; v2++) {
            if (m_AAi[v2][1] == 0 || m_AAi[v2][14] == 1) {
                continue;
            }
            v1.x = g_Ai[0] - g_Ai[v2];
            v1.y = h_Ai[0] - h_Ai[v2];
            v1.z = i_Ai[0] - i_Ai[v2];
            int v3 = this.a(v1);
            if (v3 == 0) {
                v3 = 1;
            }
            int v5 = m_AAi[0][4] + m_AAi[v2][4];
            if (v3 >= v5) {
                continue;
            }

            if (J_Ai[0] == -1) {
                int v6 = (g_Ai[0] + g_Ai[v2]) >> 1;
                int v7 = (i_Ai[0] + i_Ai[v2]) >> 1;

                g_Ai[0] = v6 + v1.x * (v5 >> 1) / v3;
                i_Ai[0] = v7 + v1.z * (v5 >> 1) / v3;
                g_Ai[v2] = v6 - v1.x * (v5 >> 1) / v3;
                i_Ai[v2] = v7 - v1.z * (v5 >> 1) / v3;
                if (m_AAi[v2][42] > 0) {
                    m_AAi[v2][42] = 0;
                }
            } else {
                g_Ai[0] = j_Ai[0];
                i_Ai[0] = l_Ai[0];
                i_Ai[0] -= 100;
                G_Ai[0] = this.c_i(g_Ai[0], i_Ai[0]);
            }
        }
    }

    private void B(int p1) {
        if (m_AAi[p1][1] == 0) {
            return;
        }
        Vector3D v2 = new Vector3D();
        v2.x = g_Ai[p1] - g_Ai[0];
        v2.y = h_Ai[p1] - h_Ai[0];
        v2.z = i_Ai[p1] - i_Ai[0];
        int v3 = this.a(v2);
        if (v3 == 0) {
            v3 = 1;
        }

        if (v3 < m_AAi[0][4] + m_AAi[p1][4]) {
            g_Ai[p1] = j_Ai[p1];
            i_Ai[p1] = l_Ai[p1];
            G_Ai[p1] = this.c_i(g_Ai[p1], i_Ai[p1]);
            if (m_AAi[p1][42] > 0) {
                m_AAi[p1][42] = 0;
            }
        }
    }

    private void ad() {
        Vector3D v1 = new Vector3D();
        for (int v2 = 1; v2 <= 3; v2++) {
            if (m_AAi[v2][1] == 0) {
                continue;
            }

            for (int v3 = v2 + 1; v3 <= 3; v3++) {
                if (m_AAi[v3][1] == 0) {
                    continue;
                }
                v1.x = g_Ai[v3] - g_Ai[v2];
                v1.y = h_Ai[v3] - h_Ai[v2];
                v1.z = i_Ai[v3] - i_Ai[v2];
                int v4 = this.a(v1);
                if (v4 == 0) {
                    v4 = 1;
                }
                int v6 = m_AAi[v2][4] + m_AAi[v3][4];
                if (v4 >= v6) {
                    continue;
                }
                g_Ai[v2] = j_Ai[v2] - v1.x * (v6 >> 2) / v4;
                i_Ai[v2] = l_Ai[v2] - v1.z * (v6 >> 2) / v4;
                if (m_AAi[v2][42] > 0) {
                    m_AAi[v2][42] = 0;
                }
            }
        }
    }

    private void ae() {
        for (int v1 = 0; v1 < 18; v1++) {
            c_ALVector3D[v1].x = 0;
            c_ALVector3D[v1].y = 0;
            c_ALVector3D[v1].z = 0;
            n_AAi[v1][0] = 0;
            n_AAi[v1][1] = 0;
            n_AAi[v1][2] = 0;
            n_AAi[v1][3] = -1;
        }

        for (int v2 = 0; v2 < 18; v2++) {
            if (a_ALf[z_i].c[v2 * 2] == 0) {
                continue;
            }

            int v3 = 1;
            int v4 = a_ALf[z_i].c[v2 * 2 + 1] & 0xff;

            switch (a_ALf[z_i].c[v2 * 2]) {
                case 1:
                    v4 = (a_LRandom.nextInt() >>> 1) % 256;
                    n_AAi[v2 + 3][0] = 3;
                    n_AAi[v2 + 3][2] = 1;
                    break;
                case 2:
                    n_AAi[v2 + 3][0] = 3;
                    n_AAi[v2 + 3][2] = 5;
                    break;
                case 3:
                    v3 = 3;
                    n_AAi[v2 + 3][0] = 2;
                    n_AAi[v2 + 3][2] = 10;
                    break;
                default:
                    break;
            }

            n_AAi[v2 + 3][1] = 0;
            c_ALVector3D[v2 + 3].x = v4 % 16 * 400 - 3200 + 200;
            c_ALVector3D[v2 + 3].y = (a_Lk.a_Ab[v4] & 0xff) * 150 + 300 * v3;
            c_ALVector3D[v2 + 3].z = v4 / 16 * 400 - 3200 + 200;
        }
    }

    private void af() {
        Vector3D v1 = new Vector3D();
        if (m_AAi[0][1] == 0) {
            return;
        }

        for (int v2 = 0; v2 < 21; v2++) {
            label1: {
                if (n_AAi[v2][0] < 2) {
                    break label1;
                }

                if (n_AAi[v2][3] > 0) {
                    n_AAi[v2][3]--;

                    if (n_AAi[v2][3] <= 0) {
                        n_AAi[v2][0] = 1;
                        break label1;
                    }
                }

                if (n_AAi[v2][0] == 4) {
                    v1.x = c_ALVector3D[v2].x - g_Ai[0];
                    v1.y = c_ALVector3D[v2].y - h_Ai[0] - 300;
                    v1.z = c_ALVector3D[v2].z + i_Ai[0];
                }

                if (n_AAi[v2][0] == 2) {
                    if (this.c_i(c_ALVector3D[v2].x, -c_ALVector3D[v2].z) != G_Ai[0] || s_Ai[0] != 0) {
                        break label1;
                    }
                    n_AAi[v2][0] = 3;
                    break label1;
                }

                if (n_AAi[v2][0] == 3) {
                    v1.x = c_ALVector3D[v2].x - g_Ai[0];
                    v1.y = c_ALVector3D[v2].y - h_Ai[0] - 300;
                    v1.z = c_ALVector3D[v2].z + i_Ai[0];
                    if (this.a(v1) >= 750) {
                        break label1;
                    }
                    n_AAi[v2][0] = 4;
                    break label1;
                }

                if (n_AAi[v2][0] != 4) {
                    break label1;
                }

                int v3 = (v1.x <= 0 ? v1.x * -1 : v1.x) + (v1.y <= 0 ? v1.y * -1 : v1.y) + (v1.z <= 0 ? v1.z * -1 : v1.z);
                int v4 = ((750 - v3) >> 1) + 120;

                if (v4 < 120) {
                    v4 = 120;
                }

                if (v3 > v4) {
                    c_ALVector3D[v2].x -= v4 * v1.x / v3;
                    c_ALVector3D[v2].y -= v4 * v1.y / v3;
                    c_ALVector3D[v2].z -= v4 * v1.z / v3;
                    break label1;
                }

                if (n_AAi[v2][1] == 0) {
                    C_Ai[1] += n_AAi[v2][2];
                    C_Ai[5] += n_AAi[v2][2];
                    if (C_Ai[1] > 99999) {
                        C_Ai[1] = 99999;
                    }
                    if (C_Ai[5] > 99999) {
                        C_Ai[5] = 99999;
                    }
                } else if (n_AAi[v2][1] == 1 && m_AAi[0][2] > 0 && m_AAi[0][2] < 2000) {
                    C_Ai[2]++;
                    m_AAi[0][2] += n_AAi[v2][2];
                    if (m_AAi[0][2] > 2000) {
                        m_AAi[0][2] = 2000;
                    }
                }

                n_AAi[v2][0] = 1;
                if (v2 < 3) {
                    break label1;
                }
                a_ALf[z_i].c[(v2 - 3) * 2] = 0;
            }
        }
    }

    private void ag() {
        for (int v1 = 0; v1 < 2; v1++) {
            d_ALVector3D[v1].x = 0;
            d_ALVector3D[v1].y = 0;
            d_ALVector3D[v1].z = 0;
            o_AAi[v1][0] = 0;
            o_AAi[v1][1] = 1;
        }

        for (int v2 = 0; v2 < 2; v2++) {
            if (a_ALf[z_i].d[v2 * 2] == 0
                    || (a_ALf[z_i].d[v2 * 2] >= 2 && this.a_Lh.n[a_ALf[z_i].d[v2 * 2]] > 0)) {
                continue;
            }
            int v3 = a_ALf[z_i].d[v2 * 2 + 1] & 0xff;
            o_AAi[v2][0] = 1;
            o_AAi[v2][1] = a_ALf[z_i].d[v2 * 2];
            d_ALVector3D[v2].x = v3 % 16 * 400 - 3200 + 200;
            d_ALVector3D[v2].y = (a_Lk.a_Ab[v3] & 0xff) * 150 + 300;
            d_ALVector3D[v2].z = v3 / 16 * 400 - 3200 + 200;
        }
    }

    private void ah() {
        if (m_AAi[0][1] == 0) {
            return;
        }
        Vector3D v1 = new Vector3D();
        for (int v2 = 0; v2 < 2; v2++) {
            if (o_AAi[v2][0] == 0) {
                continue;
            }
            v1.x = d_ALVector3D[v2].x - g_Ai[0];
            v1.y = d_ALVector3D[v2].y - h_Ai[0] - 300;
            v1.z = d_ALVector3D[v2].z + i_Ai[0];
            if (this.a(v1) >= 200) {
                continue;
            }
            o_AAi[v2][0] = 0;
            a_ALf[z_i].d[v2 * 2] = 0;
            W = o_AAi[v2][1];
            b_b = 12;
            this.a_v(1, 0);
        }
    }

    private void ai() {
        if (s_i % 10 == 0 && z_Ai[1] > 0 && z_Ai[2] >= 8) {
            z_Ai[1]--;
        }

        do {
            if (z_Ai[1] > this.e_AAi[z_Ai[0]][1]) {
                if (z_Ai[0] < 7) {
                    z_Ai[0]++;
                    z_Ai[2] = 0;
                } else {
                    z_Ai[1] = this.e_AAi[z_Ai[0]][1];
                }
            } else {
                if (z_Ai[0] == 0) {
                    break;
                }
                if (z_Ai[2] >= 0) {
                    z_Ai[2]++;
                }
                if (z_Ai[1] > this.e_AAi[z_Ai[0] - 1][1]) {
                    break;
                }
                z_Ai[0]--;
                z_Ai[2] = -1;

                if (z_Ai[1] <= 0 || z_Ai[0] <= 0) {
                    z_Ai[0] = 0;
                    z_Ai[1] = 0;
                    z_Ai[3] = -1;
                    z_Ai[4] = -1;
                    z_Ai[5] = -1;
                    z_Ai[6] = -1;
                    z_Ai[7] = -1;
                    break;
                }
            }
        } while (z_Ai[0] != 0);
    }

    private void b_v(int p1, int p2) {
        K_Ai[0] = p1;

        switch (p1) {
            case 0:
                g_Ai[7] = g_Ai[p2];
                h_Ai[7] = h_Ai[p2];
                i_Ai[7] = i_Ai[p2];
                m_Ai[7] = 4096;
                n_Ai[7] = 4096;
                o_Ai[7] = 4096;
                this.c_v(4);
                break;
            case 1:
                if (J_Ai[0] == -1) {
                    g_Ai[7] = g_Ai[p2];
                    h_Ai[7] = h_Ai[p2] + 450;
                    i_Ai[7] = i_Ai[p2];
                } else {
                    int v3 = this.g_i();
                    g_Ai[7] = this.b_AAAi[s_Ai[1]][v3][1 + 3 * p2];
                    h_Ai[7] = this.b_AAAi[s_Ai[1]][v3][2 + 3 * p2];
                    i_Ai[7] = this.b_AAAi[s_Ai[1]][v3][3 + 3 * p2];
                }

                m_Ai[7] = (m_Ai[0] + 3072) % 4096;
                n_Ai[7] = n_Ai[0];
                o_Ai[7] = o_Ai[0];
                break;
            default:
                break;
        }

        K_Ai[1] = 1;
        s_Ai[5] = p1;
        u_Ai[5] = 0;
    }

    private void C(int p1) {
        U = p1;
        V = 20;
        this.j(p1);

        int[] v2 = g_Ai;
        int[] v3 = j_Ai;
        int v4 = g_Ai[p1];

        v3[6] = v4;
        v2[6] = v4;

        int[] v5 = h_Ai;
        int[] v6 = k_Ai;
        int v7 = h_Ai[p1] + 200;

        v6[6] = v7;
        v5[6] = v7;

        int[] v8 = i_Ai;
        int[] v9 = l_Ai;
        int v10 = i_Ai[p1];

        v9[6] = v10;
        v8[6] = v10;
        m_Ai[6] = -512;
        n_Ai[6] = n_Ai[p1];
        o_Ai[6] = o_Ai[p1];
        this.a_v(6, 0, 0, 400);
        Vector3D v11 = new Vector3D();
        v11.x = g_Ai[p1] - g_Ai[0];
        v11.y = h_Ai[p1] - h_Ai[0];
        v11.z = i_Ai[p1] - i_Ai[0];
        S = this.a(v11);
        T = 0;
        p_z = false;
    }

    private void aj() {
        if (U >= 0) {
            T += 150;
            this.a_v(6, 0, 0, 150);

            if (T <= S >> 1) {
                m_Ai[6] = -512 + 512 * T / (S >> 1);
            } else if (T < S) {
                m_Ai[6] = 1536 * T / S - 768;
            } else {
                m_Ai[6] = 768;
            }

            if (U >= 0) {
                int v1 = this.c_i(g_Ai[6], i_Ai[6]);
                if (v1 < 0 || h_Ai[6] <= (a_Lk.a_Ab[v1] & 0xff) * 150) {
                    U = -1;
                }
            }
        } else if (V > 0) {
            V--;
        }
    }

    private int d_i(int p1, int p2) {
        int v3 = 0;
        int v4 = this.a_AAAi[A_Ai[2]][p2][9];

        L_Ai[0] = this.f_AAi[v4][0];
        L_Ai[1] = this.f_AAi[v4][1];
        L_Ai[2] = this.f_AAi[v4][2];
        L_Ai[3] = this.f_AAi[v4][3];
        L_Ai[5] = this.f_AAi[v4][5];
        L_Ai[4] = this.f_AAi[v4][4];
        g_Ai[5] = g_Ai[0];
        h_Ai[5] = h_Ai[0] + 450;
        i_Ai[5] = i_Ai[0];
        m_Ai[5] = m_Ai[0];
        n_Ai[5] = n_Ai[0];
        o_Ai[5] = o_Ai[0];

        if (L_Ai[3] == 1) {
            h_Ai[5] = h_Ai[0];
            m_Ai[5] = 1024;
        } else if (L_Ai[3] == 2) {
            for (int v6 = 0; v6 < this.b_Ab.length; v6++) {
                if (u_Ai[0] != this.b_Ab[v6]) {
                    continue;
                }

                if (v6 < 4) {
                    n_Ai[5] = v6 * 1024;
                    break;
                }

                n_Ai[5] = (v6 - 4) * 2048;
                m_Ai[5] = -512;
                break;
            }
        }

        if (p1 != -1) {
            Vector3D v7 = new Vector3D();
            int v10;

            if (J_Ai[0] == -1) {
                v7.x = g_Ai[5] - g_Ai[p1 + 1];
                v7.y = 0;
                v7.z = i_Ai[5] - i_Ai[p1 + 1];
                v10 = l.b_i(this.a(v7), h_Ai[5] - h_Ai[p1 + 1] - 450);
            } else {
                int v8 = this.g_i();
                v7.x = g_Ai[5] - this.b_AAAi[s_Ai[1]][v8][1 + 3 * p1];
                v7.y = 0;
                v7.z = i_Ai[5] - this.b_AAAi[s_Ai[1]][v8][3 + 3 * p1];
                v10 = l.b_i(this.a(v7), h_Ai[5] - this.b_AAAi[s_Ai[1]][v8][2 + 3 * p1]);
            }

            this.a_i(m_Ai[5], 1024 - v10);
            m_Ai[5] = 1024 - v10;
            m_Ai[5] %= 4096;

            if (m_Ai[5] > 200) {
                h_Ai[5] -= 450;
                v3 = 2;
            } else if (m_Ai[5] < -200) {
                v3 = 1;
            }
        }

        a_LLight.setAmbIntensity(3072);
        m_AAi[0][8] = 0;
        if (p2 != 5) {
            this.c_v(3);
        }
        return v3;
    }

    private int e_i() {
        int v1 = 0;
        byte[] v2 = new byte[3];

        for (int v3 = 0; v3 < 3; v3++) {
            v2[v3] = 0;
        }

        if (L_Ai[0] == 1) {
            this.c_i(g_Ai[5], i_Ai[5]);

            do {
                v1 += 200;

                if (v1 >= L_Ai[2]) {
                    this.a_v(5, 0, 0, L_Ai[2] - v1);
                    v1 = L_Ai[2];
                } else {
                    this.a_v(5, 0, 0, 200);
                }

                int v8 = h_Ai[5] / 150;
                if (v8 <= 0) {
                    L_Ai[0] = 0;
                    return -1;
                }

                int v9 = this.c_i(g_Ai[5], i_Ai[5]);
                if (v9 < 0 || (a_Lk.a_Ab[v9] & 0xff) > v8) {
                    L_Ai[0] = 0;
                    return -1;
                }

                for (int v10 = 0; v10 < 3; v10++) {
                    if (m_AAi[v10 + 1][1] == 0 || m_AAi[v10 + 1][6] > 0) {
                        continue;
                    }
                    Vector3D v11 = new Vector3D();
                    if (J_Ai[0] == -1) {
                        v11.x = g_Ai[5] - g_Ai[1 + v10];
                        v11.y = 0;
                        v11.z = i_Ai[5] - i_Ai[1 + v10];
                        if (this.a(v11) >= m_AAi[v10 + 1][4] + 400) {
                            continue;
                        }
                        int v15 = Math.abs(h_Ai[5] - h_Ai[1 + v10]);
                        if (L_Ai[3] == 1) {
                            v15 = h_Ai[5] - h_Ai[1 + v10];
                        }
                        if (v15 < 0 || v15 > 450) {
                            continue;
                        }

                        int v18 = l.b_i(i_Ai[5] - i_Ai[v10 + 1], g_Ai[5] - g_Ai[v10 + 1]);
                        int v19 = this.a_i(n_Ai[5], -1024 + v18);

                        if (L_Ai[3] == 1) {
                            v19 = 0;
                        }
                        if (Math.abs(v19) > 768) {
                            continue;
                        }
                        L_Ai[0] = 0;
                        if (L_Ai[5] > 0 && (K_Ai[1] == 0 || K_Ai[0] == 0)) {
                            this.b_v(1, v10 + 1);
                        }

                        if (L_Ai[4] != 1) {
                            this.h(v10);
                            return v10;
                        }

                        if (v2[v10] != 0) {
                            continue;
                        }
                        int v21 = s_Ai[0];
                        s_Ai[0] = 24;
                        this.h(v10);
                        s_Ai[0] = v21;
                        v2[v10] = 1;
                        continue;
                    }

                    int v12 = this.g_i();
                    int v13 = s_Ai[1];

                    if (v12 < 0) {
                        continue;
                    }

                    for (int v14 = 0; v14 < 3; v14++) {
                        v11.x = g_Ai[5] - this.b_AAAi[v13][v12][1 + 3 * v14];
                        v11.y = 0;
                        v11.z = i_Ai[5] - this.b_AAAi[v13][v12][3 + 3 * v14];
                        if (this.a(v11) >= this.e_Ai[v14] + 400
                                || Math.abs(h_Ai[5] - this.b_AAAi[v13][v12][2 + 3 * v14]) > 450) {
                            continue;
                        }
                        L_Ai[0] = 0;
                        this.h(v10);
                        J_Ai[5] = v14;
                        J_Ai[6] = 3;
                        J_Ai[7] = this.b_AAAi[v13][v12][1 + 3 * v14];
                        J_Ai[8] = this.b_AAAi[v13][v12][2 + 3 * v14];
                        J_Ai[9] = this.b_AAAi[v13][v12][3 + 3 * v14];
                        if (J_Ai[5] == 0) {
                            J_Ai[8] -= 500;
                        }
                        if (L_Ai[5] > 0 && (K_Ai[1] == 0 || K_Ai[0] == 0)) {
                            this.b_v(1, v14);
                        }
                        return v10;
                    }
                }

                if (v1 >= L_Ai[2]) {
                    L_Ai[0] = 0;
                    break;
                }
            } while (v1 < L_Ai[1]);
        }

        return -2;
    }

    private int f_i() {
        boolean v1 = false;
        boolean v2 = false;
        int v3 = this.d_i();

        if (v3 >= 0
                && v3 < 10
                && (v3 != 5 || this.a_AAAb[0][A_Ai[1]][2] != 1)
                && u_Ai[0] >= this.a_AAAi[A_Ai[1]][v3][2]
                && u_Ai[0] <= this.a_AAAi[A_Ai[1]][v3][3]) {
            v1 = true;
            if (this.a_AAAi[A_Ai[1]][v3][14] >= 0) {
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
                if (v6 >= (J_Ai[0] == -1 ? 3 : 1)) {
                    return -1;
                }

                if (m_AAi[v6 + 1][1] != 0
                        && m_AAi[v6 + 1][6] <= 0
                        && (J_Ai[0] == -1 ? m_AAi[v6 + 1][37] <= 0 : J_Ai[6] <= 0)) {
                    v9 = new Vector3D(g_Ai[0], h_Ai[0], i_Ai[0]);

                    if (!v2) {
                        c_LAffineTrans = this.a_LAffineTrans(0);
                        v9.x += (c_LAffineTrans.m02 * m_AAi[0][4]) >> 12;
                        v9.z -= (c_LAffineTrans.m22 * m_AAi[0][4]) >> 12;
                        v10 = m_AAi[0][4];
                    } else {
                        v10 = 750;
                    }

                    int v12 = this.c_i(v9.x, v9.z);
                    int v13 = (h_Ai[0] + 450) / 150;

                    if (v12 >= 0 && (a_Lk.a_Ab[v12] & 0xff) <= v13) {
                        v14 = new Vector3D();
                        if (J_Ai[0] != -1) {
                            break label0;
                        }
                        v14.x = v9.x - g_Ai[1 + v6];
                        v14.y = 0;
                        v14.z = v9.z - i_Ai[1 + v6];
                        if (this.a(v14) < v10 + m_AAi[v6 + 1][4] && Math.abs(v9.y - h_Ai[1 + v6]) <= 450) {
                            break;
                        }
                    }
                }

                v6++;
            }

            this.g(v6);
            return v6;
        }

        int v15 = this.g_i();
        if (v15 < 0) {
            return -1;
        }
        int v16 = 0;
        while (true) {
            if (v16 >= 3) {
                return -1;
            }
            v14.x = v9.x - this.b_AAAi[s_Ai[1]][v15][1 + 3 * v16];
            v14.y = 0;
            v14.z = v9.z - this.b_AAAi[s_Ai[1]][v15][3 + 3 * v16];
            if (this.a(v14) < v10 + this.e_Ai[v16] && Math.abs(v9.y - h_Ai[1 + v6]) <= 450) {
                break;
            }
            v16++;
        }

        J_Ai[5] = v16;
        J_Ai[6] = 3;
        J_Ai[7] = this.b_AAAi[s_Ai[1]][v15][1 + 3 * v16];
        J_Ai[8] = this.b_AAAi[s_Ai[1]][v15][2 + 3 * v16];
        J_Ai[9] = this.b_AAAi[s_Ai[1]][v15][3 + 3 * v16];
        if (J_Ai[5] == 0) {
            J_Ai[8] -= 500;
        }
        this.g(v6);
        return v6;
    }

    private int g_i() {
        int v1 = 0;
        try {
            for (; v1 < this.b_AAAi[s_Ai[1]].length; v1++) {
                if (u_Ai[1] <= this.b_AAAi[s_Ai[1]][v1][0]) {
                    return v1;
                }
            }
        } catch (Exception e2) {
        }

        return -1;
    }

    private int h_i() {
        int v1 = -1;
        if (m_AAi[0][1] == 0) {
            return -1;
        }
        if (s_Ai[0] == 4) {
            return -1;
        }

        for (int v3 = 1; v3 <= 3; v3++) {
            if (m_AAi[v3][1] == 0) {
                continue;
            }

            switch (m_AAi[v3][0]) {
                case 1:
                case 2:
                    if (s_Ai[v3] != this.e_AAb[m_AAi[v3][0]][7] || u_Ai[v3] != this.e_AAb[m_AAi[v3][0]][10]) {
                        break;
                    }
                    v1 = this.c_i(v3);
                    break;
                case 4:
                    if (s_Ai[v3] == this.e_AAb[m_AAi[v3][0]][7]) {
                        if (u_Ai[v3] == this.e_AAb[m_AAi[v3][0]][10]) {
                            v1 = this.c_i(v3);
                        }
                    } else if (s_Ai[v3] == this.e_AAb[m_AAi[v3][0]][9] && u_Ai[v3] == 8) {
                        v1 = this.c_i(v3);

                        if (v1 != -1) {
                            u_Ai[v3] = 9;
                            m_AAi[v3][17] = 0;
                            m_AAi[0][5] = 12;
                        }
                    }
                    break;
                case 3:
                    if (s_Ai[v3] != this.e_AAb[m_AAi[v3][0]][7] || u_Ai[v3] != this.e_AAb[m_AAi[v3][0]][10]) {
                        break;
                    }
                    if (U < 0) {
                        this.C(v3);
                    } else {
                        u_Ai[v3] = 24;
                    }
                    break;
                case 5:
                    if ((s_Ai[v3] != 3 || G_Ai[0] % 16 > 7) && (s_Ai[v3] != 4 || G_Ai[0] % 16 < 8)) {
                        break;
                    }

                    if (h_Ai[0] - h_Ai[v3] <= 800) {
                        if (u_Ai[v3] == 11) {
                            v1 = this.c_i(v3);
                        }
                        if (v1 != -1) {
                            m_AAi[0][5] = 12;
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

    private int c_i(int p1) {
        Vector3D v2 = new Vector3D(g_Ai[p1], h_Ai[p1], i_Ai[p1]);
        c_LAffineTrans = this.a_LAffineTrans(p1);
        v2.x += (c_LAffineTrans.m02 * m_AAi[p1][4]) >> 12;
        v2.z -= (c_LAffineTrans.m22 * m_AAi[p1][4]) >> 12;
        int v3 = this.c_i(v2.x, v2.z);
        v2.x -= g_Ai[0];
        v2.y -= h_Ai[0];
        v2.z -= i_Ai[0];

        if (this.a(v2) < m_AAi[0][4] + m_AAi[p1][4]) {
            int v4 = (h_Ai[0] + 450) / 150;
            if (v3 >= 0 && (a_Lk.a_Ab[v3] & 0xff) <= v4) {
                return p1;
            }
            if (s_Ai[p1] == this.e_AAb[m_AAi[p1][0]][9]) {
                u_Ai[p1] = 9;
            }
        }

        return -1;
    }

    private int i_i() {
        if (p_z) {
            return -2;
        }
        Vector3D v1 = new Vector3D();
        v1.x = g_Ai[6] - g_Ai[0];
        v1.y = h_Ai[6] - h_Ai[0] - 400;
        v1.z = i_Ai[6] - i_Ai[0];

        if (this.a(v1) < m_AAi[0][4]) {
            p_z = true;
            return U;
        }

        return -2;
    }

    private void ak() {
        if (m_AAi[0][1] == 1 && m_AAi[0][2] <= 0) {
            m_AAi[0][1] = 0;
            s_Ai[0] = 5;
            u_Ai[0] = 0;
            m_z = false;
            l_z = false;
            m_AAi[0][12] = 120;
            m_AAi[0][5] = 0;
            m_AAi[0][24] = -1;
        }
    }

    private void al() {
        int v1 = 1;
        try {
            for (; v1 < 4; v1++) {
                if (m_AAi[v1][1] != 1 || m_AAi[v1][2] > 0) {
                    continue;
                }

                if (J_Ai[0] == -1) {
                    m_AAi[v1][1] = 0;
                    m_AAi[v1][7] = 0;
                    m_AAi[v1][8] = 0;
                    m_AAi[v1][10] = 0;
                    m_AAi[v1][11] = 0;
                    m_AAi[v1][5] = 3;
                    m_AAi[v1][12] = 120;
                    m_AAi[v1][24] = 0;
                    m_AAi[v1][17] = 0;
                    m_AAi[v1][42] = 0;
                    s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][5];
                    u_Ai[v1] = 0;
                } else if (v1 <= 1) {
                    m_AAi[v1][1] = 0;
                    s_Ai[v1] = 8;
                    u_Ai[v1] = 0;
                    J_Ai[1] = -1;
                }

                C_Ai[4]++;
                if (C_Ai[4] > 99999) {
                    C_Ai[4] = 99999;
                }
                C_Ai[6]++;
                if (C_Ai[6] > 99999) {
                    C_Ai[6] = 99999;
                }
                C_Ai[7] = C_Ai[0];
            }
        } catch (Exception e2) {
        }
    }

    private void am() {
        for (int v1 = 1; v1 < 4; v1++) {
            if (this.j_Ab[v1] == 0 && m_AAi[v1][6] == 1) {
                this.j_Ab[v1] = 30;
            }
            if (this.j_Ab[v1] <= 0) {
                continue;
            }
            this.j_Ab[v1]--;

            if (this.j_Ab[v1] == 1 && m_AAi[v1][6] == 1) {
                m_AAi[v1][6] = 0;
                this.j_Ab[v1] = 0;
            }
        }
    }

    private void an() {
        for (int v1 = 1; v1 < 4; v1++) {
            if (m_AAi[v1][1] != 0 || m_AAi[v1][6] <= 1) {
                continue;
            }
            m_AAi[v1][6]--;
            if (m_AAi[v1][6] != 1 || m_AAi[v1][15] <= 0) {
                continue;
            }
            s_Ai[v1] = this.e_AAb[m_AAi[v1][0]][8];
            u_Ai[v1] = 0;
            m_AAi[v1][2] = m_AAi[v1][3];
            m_AAi[v1][13] = 0;
            m_AAi[v1][14] = 0;
            m_AAi[v1][1] = 1;
            m_AAi[v1][15]--;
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

            if (a_ALf[z_i].b[v2 * 5] != -1) {
                switch (a_ALf[z_i].b[v2 * 5 + 3] & 0xff) {
                    case 2:
                        if (m_AAi[1][28] != 1 || m_AAi[2][28] != 1 || m_AAi[3][28] != 1) {
                            break;
                        }
                        v1 = true;
                        break;
                    case 3:
                        if (C_Ai[5] < (a_ALf[z_i].b[v2 * 5 + 4] & 0xff)) {
                            break;
                        }
                        v1 = true;
                        break;
                    case 4:
                        if (a_ALf[z_i].d[0] != 0) {
                            break;
                        }
                        v1 = true;
                        break;
                    case 1:
                        if (C_Ai[6] < (a_ALf[z_i].b[v2 * 5 + 4] & 0xff)) {
                            break;
                        }
                        v1 = true;
                        break;
                    case 5:
                        byte v5 = a_ALf[z_i].b[v2 * 5 + 4];
                        int v6 = (((a_ALf[z_i].b[v2 * 5 + 4] & 0xff) / 16 - 8) * 400 + 200) * -1;
                        int v7 = (a_Lk.a_Ab[a_ALf[z_i].b[v2 * 5 + 4] & 0xff] & 0xff) * 150;

                        if (Math.abs(g_Ai[0] - (((v5 & 0xff) % 16 - 8) * 400 + 200)) <= 300
                                && Math.abs(i_Ai[0] - v6) <= 300
                                && h_Ai[0] == v7) {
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

        M_i = v2;
        this.n(0);
        this.c_v(5);

        for (int v4 = v2 + 1; v4 < 3; v4++) {
            if (a_ALf[z_i].b[v2 * 5] == a_ALf[z_i].b[v4 * 5]
                    && a_ALf[z_i].b[v2 * 5 + 1] == a_ALf[z_i].b[v4 * 5 + 1]
                    && a_ALf[z_i].b[v2 * 5 + 3] == a_ALf[z_i].b[v4 * 5 + 3]) {
                a_ALf[z_i].b[v4 * 5 + 3] = -1;
            }
        }

        a_ALf[z_i].b[v2 * 5 + 3] = -1;
    }

    private boolean a_z(int p1) {
        if (((p1 & D_Ai[1]) != 0 || (p1 & D_Ai[0]) != 0) && (s_Ai[0] == 0 || s_Ai[0] == 1)) {
            for (int v2 = 0; v2 < 3; v2++) {
                if ((a_ALf[z_i].b[v2 * 5 + 1] & 0xff) != G_Ai[0]) {
                    continue;
                }
                boolean v3 = false;
                switch (a_ALf[z_i].b[v2 * 5 + 2]) {
                    case 0:
                        if (1024 > n_Ai[0] || n_Ai[0] > 3072) {
                            break;
                        }
                        v3 = true;
                        break;
                    case 1:
                        if (2048 > n_Ai[0] || n_Ai[0] > 4096) {
                            break;
                        }
                        v3 = true;
                        break;
                    case 2:
                        if (3072 > n_Ai[0] && n_Ai[0] > 1024) {
                            break;
                        }
                        v3 = true;
                        break;
                    case 3:
                        if (0 <= n_Ai[0] && n_Ai[0] <= 2048) {
                            v3 = true;
                        }
                        break;
                    default:
                        break;
                }

                if (!v3) {
                    continue;
                }

                if (a_ALf[z_i].b[v2 * 5] == -1) {
                    b_b = 11;
                    return true;
                }

                if (a_ALf[z_i].b[v2 * 5 + 3] <= 0) {
                    t_i = 1;
                    Vector3D v9 = new Vector3D();
                    v9.x = g_LVector3D.x - g_Ai[0];
                    v9.y = g_LVector3D.y - h_Ai[0];
                    v9.z = g_LVector3D.z + i_Ai[0];
                    u_i = this.a(v9) / 20;
                    A_i = a_ALf[z_i].b[v2 * 5];
                    return true;
                }

                b_b = 11;
                return true;
            }

            return false;
        }

        return false;
    }

    private boolean c_z() {
        boolean v1 = false;
        int[] v2 = new int[] { 500, 500, 500, 400, 300, 200, 100 };
        int[] v3 = new int[] { 3000, 2000, 1500, 1200, 900, 600, 0 };
        int[] v4 = new int[] { 11, 9, 7, 5, 3, 2, 1 };

        if (this.f_z) {
            this.f_z = false;
            a_Ld.a_Ai[0] = 2;
            a_Ld.a_i = a_Lm.a_Ab[4];
            a_Ld.b = (a_Lm.a_Ab[5] & 0xff) * 100 + C_Ai[1];
            a_Ld.c = v4[a_Ld.a_Ai[5]];
            a_Ld.a_Ai[0] = 2;
            a_Ld.a_Ai[1] = this.g_AAi[0].length;
            a_Ld.a_Ai[3] = this.g_AAi[2].length;
            a_Ld.a_Ai[2] = this.g_AAi[1].length;
            int v5 = v2[v2.length - 1];
            for (int v6 = 0; v6 < this.g_AAi[0].length; v6++) {
                if (C_Ai[0] <= a_Lm.a_Ab[12] * 100 + this.g_AAi[0][v6]) {
                    a_Ld.a_Ai[1] = v6;
                    v5 = v2[v6];
                    break;
                }
            }

            int v8 = v5;
            int v9 = v2[v2.length - 1];

            for (int v10 = 0; v10 < this.g_AAi[2].length; v10++) {
                if (C_Ai[1] >= this.g_AAi[2][v10] * a_Lm.a_Ab[13]) {
                    a_Ld.a_Ai[3] = v10;
                    v9 = v2[v10];
                    break;
                }
            }

            int v17 = v8 + v9;
            int v18 = v2[v2.length - 1];

            for (int v19 = 0; v19 < this.g_AAi[1].length; v19++) {
                if (C_Ai[3] <= this.g_AAi[1][v19]) {
                    a_Ld.a_Ai[2] = v19;
                    v18 = v2[v19];
                    break;
                }
            }

            int v30 = v17 + v18;
            for (int v31 = 0; v31 < v3.length; v31++) {
                if (v30 >= v3[v31]) {
                    a_Ld.a_Ai[5] = v31;
                    break;
                }
            }

            a_Ld.a_i = a_Lm.a_Ab[4];
            a_Ld.b = (a_Lm.a_Ab[5] & 0xff) * 100 + C_Ai[1];
            a_Ld.c = v4[a_Ld.a_Ai[5]];

            if (this.u_z) {
                a_Ld.a_Ai[1] = 0;
                a_Ld.a_Ai[3] = 0;
                a_Ld.a_Ai[2] = 0;
                a_Ld.a_Ai[5] = 0;
            }

            return true;
        }

        if (m_AAi[0][2] <= 0 && m_AAi[0][28] == 0) {
            return v1;
        }

        if (m_AAi[0][28] == 1
                || (a_Lm.a_Ab[6] == 1 && (a_Lm.a_Ab[7] & 0xff) * 10 * 10 - C_Ai[0] <= -1)) {
            if (m_AAi[0][28] == 1) {
                m_AAi[0][2] = 0;
                a_Ld.a_Ai[0] = 0;
            } else {
                a_Ld.a_Ai[0] = 1;
            }

            if (C_i != -1) {
                switch (C_i) {
                    case 0:
                    case 1:
                        a_Ld.a_Ai[5] = C_Ai[1];
                        break;
                    case 2:
                        a_Ld.a_Ai[1] = C_Ai[0] / 10;
                        a_Ld.a_Ai[3] = C_Ai[1];
                        a_Ld.a_Ai[5] = (a_Lm.a_Ab[12] & 0xff) * 10;
                        a_Ld.a_Ai[5] += a_Ld.a_Ai[4] * 5 / 5;
                        a_Ld.a_Ai[5] -= a_Ld.a_Ai[1] / a_Ld.a_Ai[4];
                        a_Ld.a_Ai[5] *= a_Ld.a_Ai[4];
                        a_Ld.a_Ai[5] += a_Ld.a_Ai[3];
                        if (a_Ld.a_Ai[5] < 0) {
                            a_Ld.a_Ai[5] = 0;
                        }
                        if (a_Ld.a_Ai[5] > 99999) {
                            a_Ld.a_Ai[5] = 99999;
                        }
                        break;
                    default:
                        break;
                }

                if (a_Ld.a_Ai[5] < 0) {
                    a_Ld.a_Ai[5] = 0;
                } else if (a_Ld.a_Ai[5] > 9999) {
                    a_Ld.a_Ai[5] = a_Ld.a_Ai[5];
                }
            }

            return true;
        }

        switch (a_Lm.a_Ab[8] & 0xff) {
            case 1:
                if (C_Ai[4] < (a_Lm.a_Ab[9] & 0xff)) {
                    break;
                }
                v1 = true;
                break;
            case 2:
                if (z_i != (a_Lm.a_Ab[9] & 0xff)
                        || m_AAi[1][28] != 1
                        || m_AAi[2][28] != 1
                        || m_AAi[3][28] != 1) {
                    break;
                }
                v1 = true;
                break;
            case 7:
                if (J_Ai[0] != 5 || m_AAi[1][28] != 1) {
                    break;
                }
                v1 = true;
                break;
            case 6:
                if (z_i != (a_Lm.a_Ab[9] & 0xff)) {
                    break;
                }
                v1 = true;
                break;
            case 4:
                if (a_ALf[a_Lm.a_Ab[9]].d[0] != 0) {
                    break;
                }
                v1 = true;
                break;
            case 3:
                if (C_Ai[1] < (a_Lm.a_Ab[9] & 0xff) * 10) {
                    break;
                }
                v1 = true;
                break;
            case 5:
                byte v14 = a_Lm.a_Ab[9];
                int v15 = (((a_Lm.a_Ab[9] & 0xff) / 16 - 8) * 400 + 200) * -1;
                int v16 = (a_Lk.a_Ab[a_Lm.a_Ab[9] & 0xff] & 0xff) * 150;

                if (Math.abs(g_Ai[0] - (((v14 & 0xff) % 16 - 8) * 400 + 200)) <= 300
                        && Math.abs(i_Ai[0] - v15) <= 300
                        && h_Ai[0] == v16) {
                    v1 = true;
                }
                break;
            default:
                break;
        }

        if (v1) {
            a_Ld.a_Ai[0] = 2;
            a_Ld.a_Ai[1] = this.g_AAi[0].length;
            a_Ld.a_Ai[3] = this.g_AAi[2].length;
            a_Ld.a_Ai[2] = this.g_AAi[1].length;
            int v20 = v2[v2.length - 1];
            for (int v21 = 0; v21 < this.g_AAi[0].length; v21++) {
                if (C_Ai[0] <= a_Lm.a_Ab[12] * 100 + this.g_AAi[0][v21]) {
                    a_Ld.a_Ai[1] = v21;
                    v20 = v2[v21];
                    break;
                }
            }

            int v32 = v20;
            int v33 = v2[v2.length - 1];

            for (int v34 = 0; v34 < this.g_AAi[2].length; v34++) {
                if (C_Ai[1] >= this.g_AAi[2][v34] * a_Lm.a_Ab[13]) {
                    a_Ld.a_Ai[3] = v34;
                    v33 = v2[v34];
                    break;
                }
            }

            int v40 = v32 + v33;
            int v41 = v2[v2.length - 1];

            for (int v42 = 0; v42 < this.g_AAi[1].length; v42++) {
                if (C_Ai[3] <= this.g_AAi[1][v42]) {
                    a_Ld.a_Ai[2] = v42;
                    v41 = v2[v42];
                    break;
                }
            }

            int v45 = v40 + v41;
            for (int v46 = 0; v46 < v3.length; v46++) {
                if (v45 >= v3[v46]) {
                    a_Ld.a_Ai[5] = v46;
                    break;
                }
            }

            a_Ld.a_i = a_Lm.a_Ab[4];
            a_Ld.b = (a_Lm.a_Ab[5] & 0xff) * 100 + C_Ai[1];
            a_Ld.c = v4[a_Ld.a_Ai[5]];

            if (this.u_z) {
                a_Ld.a_Ai[1] = a_Ld.a_Ai[1] - 1 >= 0 ? a_Ld.a_Ai[1] - 1 : 0;
                a_Ld.a_Ai[3] = a_Ld.a_Ai[3] - 1 >= 0 ? a_Ld.a_Ai[3] - 1 : 0;
                a_Ld.a_Ai[2] = a_Ld.a_Ai[2] - 1 >= 0 ? a_Ld.a_Ai[2] - 1 : 0;
                a_Ld.a_Ai[5] = a_Ld.a_Ai[5] - 1 >= 0 ? a_Ld.a_Ai[5] - 1 : 0;
            }
        }

        return v1;
    }

    private int j_i() {
        return J_Ai[0] == -1 ? this.k_i() : this.l_i();
    }

    private int k_i() {
        int v1 = -1;
        int v2 = -1;
        int v3 = 0;

        for (int v4 = 0; v4 < 3; v4++) {
            if (m_AAi[v4 + 1][1] == 0 || m_AAi[v4 + 1][6] > 0) {
                continue;
            }
            Vector3D v8 = new Vector3D(g_Ai[v4 + 1], 0, i_Ai[v4 + 1]);
            v8.x -= g_Ai[0];
            v8.y = 0;
            v8.z -= i_Ai[0];
            int v9 = this.a(v8);
            if ((v1 != -1 && v9 >= v1) || v9 >= 1800) {
                continue;
            }
            int v10 = l.b_i(i_Ai[0] - i_Ai[v4 + 1], g_Ai[0] - g_Ai[v4 + 1]);
            if (Math.abs(this.a_i(n_Ai[0], -1024 + v10)) <= 768) {
                v1 = v9;
                v2 = v4;
                v3 = v10;
            }
        }

        if (0 <= v2) {
            n_Ai[0] = -1024 + v3 + 4096;
            n_Ai[0] %= 4096;
        }

        return v2;
    }

    private int l_i() {
        int v1 = -1;
        int v2 = -1;
        int v3 = this.g_i();

        if (v3 < 0) {
            return v2;
        }

        for (int v6 = 0; v6 < 3; v6++) {
            Vector3D v7 = new Vector3D();
            v7.x = this.b_AAAi[s_Ai[1]][v3][1 + 3 * v6];
            v7.z = this.b_AAAi[s_Ai[1]][v3][3 + 3 * v6];
            v7.x -= g_Ai[0];
            v7.y = 0;
            v7.z -= i_Ai[0];
            int v8 = this.a(v7);
            if ((v1 == -1 || v8 < v1) && v8 < 1800) {
                v1 = v8;
                v2 = v6;
            }
        }

        if (0 <= v2) {
            int v9 = l.b_i(
                i_Ai[0] - this.b_AAAi[s_Ai[1]][v3][3 + 3 * v2],
                g_Ai[0] - this.b_AAAi[s_Ai[1]][v3][1 + 3 * v2]
            );
            n_Ai[0] = -1024 + v9 + 4096;
            n_Ai[0] %= 4096;
        }

        return v2;
    }

    private void c_v(int p1, int p2) {
        int v3 = l.b_i(i_Ai[p1] - i_Ai[p2], g_Ai[p1] - g_Ai[p2]);
        n_Ai[p1] = -1024 + v3 + 4096;
        n_Ai[p1] %= 4096;
    }

    private void e(boolean p1) {
        this.a_v(0, 0);
        boolean v2 = J_Ai[0] == 5;
        if (C_i == 2) {
            if ((a_Ld.a_Ai[4] + 1) % 5 == 0) {
                A_i = 9;
                z_i = 9;
            } else if (a_Ld.a_Ai[4] == 0) {
                A_i = 0;
                z_i = 0;
            } else {
                A_i = (a_LRandom.nextInt() >>> 1) % 8;
                if (A_i >= z_i) {
                    A_i++;
                }
                z_i = A_i;
            }

            for (int v3 = 0; v3 < a_Lm.a_Ab[2]; v3++) {
                for (int v4 = 0; v4 < 3; v4++) {
                    a_ALf[v3].b[v4 * 5 + 3] = a_ALf[v3].f_Ab[v4];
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

                this.v(a_ALf[z_i].a_Ab[0] & 0xff);
                break;
            } catch (Throwable e2) {
            }
        }

        this.c(p1);
        this.A(-1);
        X = -1;
        this.b_z();
        P = 0;
        if (J_Ai[0] == 5) {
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

                    for (int v8 = 1; v8 <= (J_Ai[0] == 5 ? 2 : 4); v8++) {
                        this.s(v8);
                        this.t(v8);
                    }

                    k_Ab[3] = (byte) (a_ALf[z_i].e[0] < 5 ? 0 : 1);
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

                this.u(a_ALf[z_i].a_Ab[0] & 0xff);
                v7 = 0;
                break;
            } catch (Throwable e6) {
            }
        }

        for (; v7 < 2; v7++) {
            K_Ai[v7] = 0;
        }
        this.ae();
        this.ag();
        z_Ai[2] = -1;
        C_Ai[5] = 0;
        C_Ai[6] = 0;
        U = -1;
        V = 0;
        a_Ld.a_Ai[4]++;
        if (a_Ld.a_Ai[4] > 99999) {
            a_Ld.a_Ai[4] = 99999;
        }
        B_i = z_i;
        if (b_b == 3) {
            this.a_v(2, 0);
        } else {
            this.a_v(2, 3);
        }
    }

    private int e_i(int p1, int p2) {
        int v3 = 0;
        switch (p1) {
            case 0:
                b_i -= this.c_AAb[m_AAi[p2][0]][0];
                if (a_Lm.a_Ab[6] == 6 || b_i > 0) {
                    return v3;
                }
                b_i = this.e_i(2, -1);
                return 1;
            case 1:
                return (a_LRandom.nextInt() >>> 1) % 6 == 0 ? 1000 : 500;
            case 2:
                return 20 + (a_LRandom.nextInt() >>> 1) % 3;
            case 3:
                int v6 = this.d_i();
                int v10 = v6 >= 10 ? A_Ai[2] : A_Ai[1];

                return C_i == 1
                    ? this.a_AAAi[v10][v6][12] * this.e_AAi[z_Ai[0]][2]
                    : this.a_AAAi[v10][v6][12] * this.e_AAi[z_Ai[0]][0];
            case 4:
                int v7 = m_AAi[p2][23] + m_AAi[p2][22];
                if (C_i != 1) {
                    v3 = v7 + (C_Ai[4] < 5 ? C_Ai[4] : 5) * (B_Ai[0] + B_Ai[A_Ai[0] + 1] * 2);
                } else {
                    v3 = v7 - (C_Ai[0] - C_Ai[7]) * 10;
                    if (v3 < m_AAi[p2][22]) {
                        v3 = m_AAi[p2][22];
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
                    f_LImage = Image.createImage("/style.png");
                    break;
                case 7:
                    this.a_v(2);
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
        e.a(this.O_Ai, this.aT);
        Image v2 = Image.createRGBImage(this.O_Ai, this.a_LImage.getWidth(), this.a_LImage.getHeight(), true);
        p1.setColor(0x000000);
        p1.fillRect(0, 0, this.d_i, this.e_i);
        p1.drawImage(
            v2,
            (this.d_i - this.a_LImage.getWidth()) / 2 + 6,
            (this.e_i - this.a_LImage.getHeight()) / 2,
            0
        );
    }

    private void o(Graphics p1) {
        p1.setColor(0x000000);
        p1.fillRect(0, 0, this.d_i, this.e_i);
        p1.drawImage(
            this.d_LImage,
            (this.d_i - this.d_LImage.getWidth()) / 2 + 6,
            (this.e_i - this.d_LImage.getHeight()) / 2,
            0
        );
        this.a(p1, "PEGI & USK 16+ / 15+ (BBFC)", 0, this.e_i - 18 - 20, 1, true, true);
        this.a(p1, this.a_AALString[this.a_b][4], 0, 12, 1, true, true);
        this.g_z = true;
    }

    private void p(Graphics p1) {
        if (this.f_b == 1) {
            this.e_b -= 2;

            if (this.e_b <= -10) {
                this.e_b = -10;
                this.f_b = 2;
                this.g_b = this.a_b;
            }
        } else if (this.f_b == 2) {
            this.e_b += 2;

            if (this.e_b >= 0) {
                this.e_b = 0;
                this.f_b = 0;
            }
        }

        p1.setColor(0x000000);
        p1.fillRect(0, 0, this.d_i, this.e_i);
        this.a(p1, this.a_AALString[this.g_b][3], this.e_b);

        for (int v2 = 0; v2 < 5; v2++) {
            if (v2 == this.a_b) {
                this.m_Ab[v2] += 5;
                if (this.m_Ab[v2] > 25) {
                    this.m_Ab[v2] = 25;
                }
            } else {
                this.m_Ab[v2] -= 3;
                if (this.m_Ab[v2] < 0) {
                    this.m_Ab[v2] = 0;
                }
            }

            int v3 = this.e_i / 8 * (v2 + 2) - 8;
            p1.drawImage(this.b_LImage, 15 + this.m_Ab[v2], v3 + 16, Graphics.LEFT | Graphics.TOP);
            this.a(p1, this.b_ALString[v2], 40 + this.m_Ab[v2], v3, 0, false, v2 == this.a_b);
        }

        this.a_La.a(p1, this.a_AALString[this.a_b][2], 2, this.e_i - 16, 0, 4, 1, 0);
        this.a_La.a(p1, this.a_AALString[this.a_b][1], this.d_i - 2, this.e_i - 16, 0, 8, 1, 0);
    }

    private void q(Graphics p1) {
        this.b(p1, Z - 1, 6, 0);
        p1.drawImage(this.c_LImage, 0, 0, Graphics.LEFT | Graphics.TOP);
        this.a(p1, " " + this.a_AALString[this.a_b][5], 0, this.e_i - 18 - 20, 1, true, true);
    }

    private void as() {
        this.j_v();
        Z = 0;
        aa = 5;
        B_i = 0;
        A_i = 0;
        z_i = 0;
        this.n_v();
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
                    this.x(x_i);
                    this.y(x_i);
                    int v5;
                    if (k_Ab[0] != A_Ai[1] * 3 + A_Ai[2]) {
                        v5 = 0;
                    } else if (k_Ab[1] != a_Lm.a_Ab[3]) {
                        v5 = 1;
                    } else if (k_Ab[2] == a_Lm.a_Ab[15] && k_Ab[3] == (a_ALf[z_i].e[0] < 5 ? 0 : 1)) {
                        if (k_Ab[3] == (a_ALf[z_i].e[0] < 5 ? 0 : 1)) {
                            break;
                        }
                        v5 = 3;
                    } else {
                        v5 = 2;
                    }

                    this.z(v5);
                    break;
                case 2:
                    this.y(x_i);

                    if (k_Ab[0] != A_Ai[1] * 3 + A_Ai[2]) {
                        Z = 3;
                        q_z = true;
                    } else if (k_Ab[1] != a_Lm.a_Ab[3]) {
                        Z = 7;
                        q_z = true;
                    } else {
                        Z = 9;
                        q_z = false;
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
                    if (A_Ai[1] != 2 && A_Ai[2] != 2) {
                        break;
                    }
                    this.R();
                    break;
                case 6:
                    this.u();
                    k_Ab[0] = (byte) (A_Ai[1] * 3 + A_Ai[2]);
                    break;
                case 7:
                    this.r(2);
                    break;
                case 8:
                    this.r(3);
                    k_Ab[1] = a_Lm.a_Ab[3];
                    break;
                case 9:
                    this.V();
                    this.v(a_ALf[z_i].a_Ab[0]);
                    this.c(true);
                    this.A(-1);
                    for (int v3 = 0; v3 < 2; v3++) {
                        K_Ai[v3] = 0;
                    }

                    if (q_z) {
                        Z = 10;
                    } else if (k_Ab[2] != a_Lm.a_Ab[15] || k_Ab[3] != (a_ALf[z_i].e[0] < 5 ? 0 : 1)) {
                        Z = 10;
                    } else if (k_Ab[3] != (a_ALf[z_i].e[0] < 5 ? 0 : 1)) {
                        Z = 11;
                    } else {
                        Z = 12;
                    }

                    Z--;
                    break;
                case 10:
                    this.r(1);
                    k_Ab[2] = a_Lm.a_Ab[15];
                    break;
                case 11:
                    for (int v4 = 1; v4 <= (J_Ai[0] == 5 ? 2 : 4); v4++) {
                        this.s(v4);
                        this.t(v4);
                    }

                    k_Ab[3] = (byte) (a_ALf[z_i].e[0] < 5 ? 0 : 1);
                    break;
                case 12:
                    this.Q();
                    this.u(a_ALf[z_i].a_Ab[0]);
                    this.a_v(5);
                    break;
                default:
                    break;
            }

            Z++;
        } catch (Throwable e2) {
            if (aa-- == 0) {
                D_i = 1;
                this.a_v(12);
            } else {
                Z = 0;
                for (int v1 = 0; v1 < 4; v1++) {
                    k_Ab[v1] = -1;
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
        this.c_LImage = null;
        this.b(false);
        ae = 0;
        if (this.b_i() == 6) {
            af = -1;
        } else {
            af = 1;
        }

        if (this.b_i() == 3 || (this.b_i() == 4 && av == 0)) {
            ab = 3;
            ac = this.b_i() - 3;
            if (this.a_Lh.d_b == 0) {
                ad = 0;
            } else {
                ad = 1;
            }
            this.a_v(1, 9);
        } else if (this.b_i() == 5 || this.b_i() == 4) {
            ab = 0;
            if (this.a_Lh.d_b == 0) {
                ac = 0;
            } else {
                ac = 1;
            }
            this.a_v(5, 9);
        } else {
            ab = 0;
            if (this.b_i() != 6) {
                this.a_v(5, 9);
            }
            if (this.b_i() == 8) {
                ac = 2;
            }

            if (this.b_i() == 16) {
                ac = 3;
            } else if (this.b_i() == 11) {
                ac = 3;
            } else if (this.a_Lh.d_b == 0) {
                ac = 0;
            } else {
                ac = 1;
            }

            ad = ac;
        }

        a_LFigureLayout.setPerspective(50, 25000, 512);
        this.M();
    }

    private void aw() {
        e_LImage = null;
        this.a_v(0, 0);
    }

    private void ax() {
        int v1 = a_Lj.a_i();
        a_Lj.b_i();

        if (af == 1) {
            switch (ab) {
                case 0:
                    if ((v1 & 0x10000) != 0 || this.w_z) {
                        this.w_z = false;

                        if (ac == 0) {
                            if (this.a_Lh.d_b == 1) {
                                this.d_v(1, 1);
                            } else {
                                this.d_v(6, this.u_z ? 0 : 1);
                            }
                            this.a_v(1, 9);
                            this.c_v(6);
                        } else if (ac == 1) {
                            if (this.a_Lh.d_b == 1) {
                                this.d_v(3, C_i == -1 ? 0 : 1);
                                this.c_v(6);
                                this.a_v(1, 9);
                            }
                        } else if (ac == 2) {
                            a_Ld.a_Ai[5] = 15;
                            this.a_v(8, true);
                        } else if (ac == 3) {
                            aM = 0;
                            this.a_v(16, true);
                        } else if (ac == 4) {
                            this.o();
                        }
                    } else if ((v1 & 0x1000) != 0) {
                        ac--;
                        if (ac == 1 && this.a_Lh.d_b == 0) {
                            ac--;
                        }
                        ac += 4;
                        ac %= 4;
                    } else if ((v1 & 0x8000) != 0) {
                        ac++;
                        if (ac == 1 && this.a_Lh.d_b == 0) {
                            ac++;
                        }
                        ac %= 4;
                    }

                    return;
                case 6:
                    if ((v1 & 0x10000) != 0 || this.w_z) {
                        this.w_z = false;
                        if (ac == 0) {
                            this.u_z = true;
                        } else {
                            this.u_z = false;
                        }
                        this.m_v();
                        this.d_v(3, 0);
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
                    if ((v1 & 0x10000) != 0 || this.w_z) {
                        this.w_z = false;

                        if (ac == 0) {
                            this.d_v(2, 0);
                            this.a_v(0, 0);
                        } else if (ac == 1) {
                            this.d_v(0, 0);
                            this.a_v(5, 9);
                            this.j_v();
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
                    A_Ai[0] = this.a_Lh.e_Ab[0];
                    A_Ai[1] = this.a_Lh.e_Ab[1];
                    A_Ai[2] = this.a_Lh.e_Ab[2];
                    A_Ai[3] = this.a_Lh.e_Ab[3];
                    B_Ai[1] = this.a_Lh.k[A_Ai[1]];
                    B_Ai[2] = this.a_Lh.l[A_Ai[2]];
                    B_Ai[0] = this.a_Lh.m[A_Ai[0]];
                    this.a(true);
                    this.d_v(6, 0);
                    this.a_v(1, 9);
                    return;
                case 3:
                    if ((v1 & 0x10000) != 0 || this.w_z) {
                        this.w_z = false;

                        if (ac == 0) {
                            if (y_i != 0) {
                                this.d_v(4, 0);
                            } else {
                                C_i = -1;
                                this.a_v(3, true);
                            }
                        } else if (ac == 1) {
                            this.a_v(4, true);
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
                    if ((v1 & 0x10000) != 0 || this.w_z) {
                        this.w_z = false;

                        if (ac != 0 && ac == 1) {
                            x_i = 0;
                            y_i = 0;
                            this.f_v(x_i, y_i);
                        }

                        this.a_v(3, true);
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
                    if ((v1 & 0x10000) != 0 || this.w_z) {
                        this.w_z = false;

                        if (ac == 0) {
                            this.a_v(17, true);
                        } else if (ac == 1) {
                            this.d_v(0, ad);
                            this.a_v(5, 9);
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
            DevilMayCry_J.a_LDevilMayCry_J.platformRequest("http://bango.capcom-mobile.com");
        } catch (Exception e2) {
            v1 = false;
        }

        if (v1) {
            this.a_v();
        } else {
            this.a_v(15);
        }
    }

    private void s(Graphics p1) {
        String[][] v2 = new String[][] {
            new String[0],
            { this.f_ALString[251], this.f_ALString[252] },
            { this.f_ALString[253] },
            null,
            null,
            null,
            null
        };
        String[] v3 = new String[2];

        v3[0] = ac == 0 ? this.f_ALString[254] : this.f_ALString[255];
        v3[1] = ac == 0 ? this.f_ALString[256] : this.f_ALString[257];
        v2[3] = v3;
        v2[4] = new String[] { this.f_ALString[258] };
        v2[5] = new String[] { this.f_ALString[259] };
        v2[6] = new String[] { this.f_ALString[175] };
        String[][] v4 = new String[][] {
            { this.f_ALString[109], this.f_ALString[90], this.f_ALString[111], this.f_ALString[96], this.f_ALString[266] },
            { this.f_ALString[146], this.f_ALString[147] },
            { this.f_ALString[260] },
            { this.f_ALString[101], this.f_ALString[88] },
            { this.f_ALString[146], this.f_ALString[147] },
            { this.f_ALString[146], this.f_ALString[147] },
            { this.f_ALString[142], this.f_ALString[143] }
        };
        this.c(p1);
        this.a(p1, 5);
        if (af == -1) {
            af = 0;
        }

        if (af == 0) {
            this.a(a_LGraphics3D, ae++, 10, 0, true, true, true);

            if (ae >= 10) {
                af = 1;
                this.a_v(5, 9);
            }
        }

        a_LGraphics3D.flush();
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
                    if (ac == 1 && this.a_Lh.d_b == 0) {
                        v7 = false;
                    }
                    this.a(p1, v4[ab][v6], 0, 176 + 22 * v6, 1, v7, v7);
                } else {
                    this.a(p1, v4[ab][v6], 0, 22 * (8 + v6), 1, v7, v7);
                }
            }

            if (ab == 0) {
                this.a(p1, this.f_ALString[166] + this.f_ALString[140], 0, this.e_i - 18 - 20, 1, true, true);
            }
        }

        a_LGraphics3D.flush();
    }

    private void t(Graphics p1) {
        this.c(p1);
        this.a_Az[0] = this.u_z;
        int v2 = 40;
        for (int v3 = 0; v3 < 3; v3++) {
            this.a_La.a(
                p1,
                this.c_ALString[v3] + (this.a_Az[v3] ? this.d_ALString[0] : this.d_ALString[1]),
                20,
                v2,
                0,
                4,
                1,
                0
            );
            v2 += 18;
        }

        for (int v5 = 3; v5 < this.c_ALString.length; v5++) {
            this.a_La.a(p1, this.c_ALString[v5], 20, v2, 0, 4, 1, 0);
            v2 += 18;
        }
    }

    private void D(int p1) {
        if (p1 == 48) {
            this.u_z = !this.u_z;
            this.a_Az[0] = this.u_z;
        } else if (p1 == 49) {
            this.a_Az[1] = !this.a_Az[1];
        } else if (p1 == 50) {
            this.a_Az[2] = !this.a_Az[2];
        } else if (p1 == 51) {
            this.f_z = true;
        } else if (p1 == 52) {
            this.m(0);
        } else if (p1 == 53) {
            this.m(1);
        } else if (p1 == 54) {
            this.m(2);
        } else if (p1 == 55) {
            this.a_Lh.a_i = 999899;
        }
    }

    private void a(Graphics p1, String[] p2, int p3, int p4, int p5, boolean p6, int p7) {
        String[] v8 = p6 ? a.a(p2, this.d_i - 14, 1) : p2;
        this.a(p1, 1, p3, this.d_i - 2, (p7 <= 0 ? v8.length : p7) * 18 + 2 + 4, this.f_Ai[p4]);

        for (int v9 = 0; v9 < v8.length; v9++) {
            if (v8[v9].startsWith("[alt]")) {
                this.a(p1, 4, p3 + 1 + 3 + v9 * 18, this.d_i - 12 + 7, 16);
            }
        }

        this.a_La.a(p1, 1, p3 + 1, this.d_i, v8.length, v8, false, p5, 0);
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
        String[] v7 = a.a(p2, this.d_i - 14 - 7, 1);
        this.a(p1, 1, p3, this.d_i - 2, p5 * 18 + 2 + 4, this.f_Ai[p4]);

        if (this.j_i < 0) {
            this.j_i = 0;
        } else if (v7.length <= p5) {
            this.j_i = 0;
        } else if (this.j_i > v7.length - p5) {
            this.j_i = v7.length - p5;
        }

        int v9 = this.j_i;
        for (int v10 = 0; v9 < v7.length && v10 < p5; v10++) {
            if (v7[v9].startsWith("[alt]")) {
                this.a(p1, 2, p3 + 1 + 3 + v10 * 18, this.d_i - 2 - 4 - 7, 18);
            }
            v9++;
        }

        this.a_La.a(p1, 1, p3 + 1, this.d_i, p5, v7, true, p6, this.j_i);
        if (this.j_i != 0) {
            a.a(p1, this.d_i - 1 - 7 - 2, p3 + 3, 0, 4, 16777215);
        }
        if (v7.length - this.j_i > p5) {
            a.a(p1, this.d_i - 1 - 7 - 2, p3 + p5 * 18 + 2 - 5, 1, 4, 16777215);
        }
    }

    private void b(int p1, Displayable p2) {
        if (p1 == 1) {
            if (ab == 1) {
                this.d_v(0, 0);
                this.a_v(5, 9);
                this.j_v();
            } else if (ab == 3) {
                if (this.a_Lh.d_b == 0) {
                    this.d_v(0, 0);
                } else {
                    this.d_v(0, 1);
                }
                this.a_v(5, 9);
                this.j_v();
            } else if (ab == 4) {
                this.d_v(3, 0);
            } else if (ab == 6) {
                this.d_v(0, 0);
                this.a_v(5, 9);
            }
        } else if (p1 == 5 && ab == 0) {
            this.d_v(5, 1);
            this.a_v(0, 9);
        }
    }

    private void d_v(int p1, int p2) {
        ad = ac;
        ab = p1;
        ac = p2;
        this.c_v(0);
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

            if (this.c_i() == 8) {
                this.b_v(0);
                ag = 3;
                ah = 5;
                this.c_v(7);
            }

            if (this.c_i() == 10) {
                this.b_v(0);
                this.x(x_i);
                this.q((a_Lm.a_Ab[16] & 0xf0) >> 4);
                ag = 1;
                ah = 5;
                this.c_v(7);
            }

            ai = ah;
            B_Ai[1] = this.a_Lh.k[A_Ai[1]];
            B_Ai[2] = this.a_Lh.l[A_Ai[2]];
            B_Ai[0] = this.a_Lh.m[A_Ai[0]];
            ak = -1;
            al = 0;
            am = -1;
            x_i = y_i;
            C_i = -1;
            an = -1;
            r_z = true;

            for (int v1 = 0; v1 < 50; v1++) {
                if (this.a_Lh.a_Ab[v1] != 2) {
                    r_z = false;
                }
            }

            int v2 = 0;
            int v3 = 0;

            for (int v4 = 1; v4 < 50; v4++) {
                if (a_ALi[v4].a_Ab[0] == 0) {
                    a_ALi[v4].a_Ab[0] = (byte) (v2 + 1);
                    if (a_ALi[v4 - 1].a_Ab[0] < a_ALi[v4].a_Ab[0]) {
                        v3 = 0;
                    }
                } else if (v2 != a_ALi[v4].a_Ab[0]) {
                    v2++;
                    v3 = 0;
                }

                a_ALi[v4].a_Ab[1] = (byte) v3++;
            }

            this.w(x_i);
            if (ag == 3) {
                this.a_v(1, 9);
            } else {
                this.a_v(1, 10);
            }
        } catch (Throwable e2) {
        }
    }

    private void az() {
        y_i = x_i;
        e_LImage = null;
        this.a_v(0, 0);
    }

    private void aA() {
        if ((ag == 1 || ag == 2) && e_LImage == null) {
            this.a_v(12);
            return;
        }

        int v1 = a_Lj.a_i();
        a_Lj.b_i();

        switch (ag) {
            case 0:
                int v2 = x_i;
                if (r_z) {
                    if ((v1 & 0x1000) != 0) {
                        if (x_i > 0 && a_ALi[x_i - 1].a_Ab[0] == a_ALi[x_i].a_Ab[0]) {
                            x_i--;
                        }
                    } else if ((v1 & 0x8000) != 0) {
                        if (x_i < 49 && a_ALi[x_i + 1].a_Ab[0] == a_ALi[x_i].a_Ab[0]) {
                            x_i++;
                        }
                    } else if ((v1 & 0x2000) != 0) {
                        int v3 = -1;
                        int v4 = -1;

                        if (a_ALi[x_i].a_Ab[0] == 0) {
                            v4 = 47;
                        } else if (a_ALi[x_i].a_Ab[0] == 9) {
                            v4 = 38 + a_ALi[x_i].a_Ab[1];
                        } else {
                            for (int v13 = x_i - 1; v13 >= 0; v13--) {
                                if (a_ALi[v13].a_Ab[0] == a_ALi[x_i].a_Ab[0] - 1 && v3 == -1) {
                                    v3 = v13;
                                }

                                if (a_ALi[v13].a_Ab[1] == a_ALi[x_i].a_Ab[1]) {
                                    v4 = v13;
                                    break;
                                }
                            }
                        }

                        if (v4 != -1) {
                            x_i = v4;
                        } else if (v3 != -1) {
                            x_i = v3;
                        }
                    } else if ((v1 & 0x4000) != 0) {
                        int v5 = -1;
                        int v6 = -1;

                        if (a_ALi[x_i].a_Ab[0] >= 9) {
                            v6 = 0;
                        } else if (a_ALi[x_i].a_Ab[0] == 8) {
                            if (a_ALi[x_i].a_Ab[1] < 2) {
                                v6 = 45;
                            } else if (a_ALi[x_i].a_Ab[1] > 6) {
                                v6 = 49;
                            } else {
                                v6 = 45 + a_ALi[x_i].a_Ab[1] - 2;
                            }
                        } else {
                            for (int v17 = x_i + 1; v17 < 50; v17++) {
                                if (a_ALi[v17].a_Ab[0] == a_ALi[x_i].a_Ab[0] + 1 && v5 == -1) {
                                    v5 = v17;
                                }

                                if (a_ALi[v17].a_Ab[1] == a_ALi[x_i].a_Ab[1]) {
                                    v6 = v17;
                                    break;
                                }
                            }
                        }

                        if (v6 != -1) {
                            x_i = v6;
                        } else if (v5 != -1) {
                            x_i = v5;
                        }
                    }
                }

                if (x_i != v2) {
                    this.w(x_i);
                }
                if ((v1 & 0x10000) == 0 && !this.w_z) {
                    return;
                }
                this.w_z = false;
                this.a_v(1, 10);
                this.j_v();
                this.e_v(ag + 1, 5);
                this.x(x_i);
                this.q((a_Lm.a_Ab[16] & 0xf0) >> 4);
                this.c_v(7);
                return;
            case 1:
                if ((v1 & 0x1000) != 0) {
                    this.j_i--;
                } else if ((v1 & 0x8000) != 0) {
                    this.j_i++;
                }

                if ((v1 & 0x10000) == 0 && !this.w_z) {
                    return;
                }
                this.w_z = false;
                this.e_v(ag + 1, ai);
                return;
            case 2:
                if ((v1 & 0x10000) == 0 && !this.w_z) {
                    return;
                }
                this.w_z = false;
                this.e_v(ag + 1, 5);
                this.a_v(1, 9);
                return;
            case 3:
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;

                    switch (ah) {
                        case 0:
                            this.e_v(4, ai);
                            this.a_v(1, 8);
                            break;
                        case 1:
                            this.e_v(5, ai);
                            this.a_v(1, 8);
                            break;
                        case 2:
                            this.e_v(6, ai);
                            break;
                        case 3:
                            this.e_v(7, ai);
                            break;
                        case 5:
                            this.a_v(7);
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
            this.f_ALString[107], this.f_ALString[112], this.f_ALString[98], this.f_ALString[115], this.f_ALString[84],
            this.f_ALString[85], this.f_ALString[86], this.f_ALString[87]
        };
        String[][] v3 = new String[][] {
            new String[0],
            new String[0],
            new String[0],
            { this.f_ALString[83], this.f_ALString[95], this.f_ALString[118], this.f_ALString[87], "", this.f_ALString[108] },
            new String[0],
            new String[0],
            new String[0],
            new String[0]
        };

        p1.setFont(this.a_LFont);
        this.c(p1);

        switch (ag) {
            case 0:
                this.a(p1, -1, -1, false);
                if (r_z && s_i % 15 < 10) {
                    this.a(p1, this.f_ALString[94], 9, 40, 0);
                }

                if (this.a_Lh.b_Ab[x_i] >= 0) {
                    this.a(
                        p1,
                        new String[] { "[alt]" + this.f_ALString[101] + this.f_ALString[166] + (x_i + 1), "", "[scr]" + a_Lm.a_ALString[0] },
                        200,
                        17,
                        4,
                        false,
                        0
                    );
                    this.a(78 + this.a_Lh.b_Ab[x_i], 196, 205);
                } else {
                    this.a(
                        p1,
                        new String[] { "[alt]" + this.f_ALString[101] + this.f_ALString[166] + (x_i + 1), "[scr]" + a_Lm.a_ALString[0] },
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
                if (a_Lm.a_ALString[0] != null) {
                    this.a(
                        p1,
                        new String[] { "[alt]" + this.f_ALString[101] + this.f_ALString[166] + (x_i + 1), "[scr]" + a_Lm.a_ALString[0] },
                        4,
                        0,
                        4,
                        false,
                        0
                    );
                }
                if (a_Lm.b[0] == null) {
                    break;
                }
                this.a(p1, new String[] { a_Lm.b[0] }, 144, 3, 8, 4);
                break;
            case 2:
                this.a(p1, 1);
                this.a(
                    p1,
                    new String[] { "[alt]" + this.f_ALString[101] + this.f_ALString[166] + (x_i + 1), "[scr]" + a_Lm.a_ALString[0] },
                    4,
                    0,
                    4,
                    false,
                    0
                );
                if (x_i < 50) {
                    this.a(p1, this.f_ALString[158], 7, 166, 0, true, true);
                }
                this.a(p1, this.a_ALString(), 186, 17, 4, true, 0);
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
                        this.f_ALString[83]
                            + this.f_ALString[168]
                            + this.f_ALString[12 + A_Ai[1]]
                            + this.f_ALString[166]
                            + this.f_ALString[148]
                            + (B_Ai[1] + 1),
                        this.f_ALString[95]
                            + this.f_ALString[168]
                            + this.f_ALString[15 + A_Ai[2]]
                            + this.f_ALString[166]
                            + this.f_ALString[148]
                            + (B_Ai[2] + 1),
                        this.f_ALString[118]
                            + this.f_ALString[168]
                            + this.f_ALString[24 + A_Ai[0]]
                            + this.f_ALString[166]
                            + this.f_ALString[148]
                            + (B_Ai[0] + 1)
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

        this.n(a_LGraphics3D);
        a_LGraphics3D.flush();
    }

    private void c(int p1, Displayable p2) {
        if (p1 == 1) {
            if (an >= 0) {
                an = -1;
                am = -1;
                this.a_v(1, 8);
                this.c_v(0);
            } else if (am == 0) {
                am = -1;
            } else if (ag == 0) {
                this.a_v(2, true);
            } else if (ag == 1) {
                this.e_v(0, 0);
                this.a_v(1, 9);
                this.c_v(6);
            } else if (ag == 2) {
                this.e_v(1, 0);
            } else if (ag == 3) {
                e_LImage = null;
                this.a_v(1, 10);
                this.e_v(2, 0);
                this.q((a_Lm.a_Ab[16] & 0xf0) >> 4);
            } else if (ag == 4 || ag == 5 || ag == 6 || ag == 7) {
                A_Ai[0] = this.a_Lh.e_Ab[0];
                A_Ai[1] = this.a_Lh.e_Ab[1];
                A_Ai[2] = this.a_Lh.e_Ab[2];
                A_Ai[3] = this.a_Lh.e_Ab[3];
                B_Ai[1] = this.a_Lh.k[A_Ai[1]];
                B_Ai[2] = this.a_Lh.l[A_Ai[2]];
                B_Ai[0] = this.a_Lh.m[A_Ai[0]];
                ak = -1;
                am = -1;
                this.e_v(3, ai);
                this.a_v(1, 9);
            }
        } else if (p1 == 8) {
            this.j_i = 0;
            this.c_v(0);
            e_LImage = null;
            an = 0;
            this.a_v(1, 0);
        }
    }

    private void e_v(int p1, int p2) {
        ai = ah;
        ag = p1;
        ah = p2;
        this.c_v(0);
    }

    private void a_v(int p1, int p2, boolean p3) {
        if (p3) {
            a_ALi[p1].a_Ab[0] = 0;
        } else {
            a_ALi[p1].a_Ab[0] = (byte) (a_ALi[p2].a_Ab[0] + 1);
        }

        for (int v4 = 0; v4 < 2; v4++) {
            byte v5 = a_ALi[p1].a_Ab[2 + v4];
            if (v5 > 0) {
                this.a_v(v5, p1, false);
            }
        }
    }

    private int d_i(int p1) {
        switch (p1 / 3) {
            case 0:
                return this.a_Lh.k[p1 % 3];
            case 1:
                return this.a_Lh.l[p1 % 3];
            case 2:
                return this.a_Lh.m[p1 % 3];
            default:
                return -1;
        }
    }

    private void E(int p1) {
        int v2 = a_Lj.a_i();
        a_Lj.b_i();

        if (an >= 0) {
            if (p1 == 0) {
                int v4 = A_Ai[1];
            } else {
                int v3 = A_Ai[2];
            }

            if (p1 != 1 || A_Ai[2] != 2) {
                if ((v2 & 0x1000) != 0) {
                    this.j_i -= 13;
                } else if ((v2 & 0x8000) != 0) {
                    this.j_i += 13;
                }
            }

            return;
        }

        if (am >= 0) {
            if (am == 0) {
                if ((v2 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;
                    am = -1;
                    if (p1 == 0 || p1 == 1) {
                        this.a_v(1, 8);
                    } else {
                        this.a_v(1, 9);
                    }
                }
            } else {
                am -= 7;
            }

            return;
        }

        switch (p1) {
            case 0:
                if ((v2 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;
                    this.a_Lh.e_Ab[1] = (byte) A_Ai[1];
                    am = 21;
                    this.a_v(0, 0);
                    a.a();
                    this.c_v(0);
                } else if ((v2 & 0x8000) != 0) {
                    int v7 = -1;
                    for (int v9 = A_Ai[1] + 1; v9 < 3; v9++) {
                        if (this.b_z(v9)) {
                            v7 = v9;
                            break;
                        }
                    }

                    if (v7 < 0) {
                        for (int v29 = 0; v29 < A_Ai[1]; v29++) {
                            if (this.b_z(v29)) {
                                v7 = v29;
                                break;
                            }
                        }
                    }

                    if (v7 >= 0) {
                        A_Ai[1] = v7;
                    }
                } else if ((v2 & 0x1000) != 0) {
                    int v13 = -1;
                    for (int v15 = A_Ai[1] - 1; v15 >= 0; v15--) {
                        if (this.b_z(v15)) {
                            v13 = v15;
                            break;
                        }
                    }

                    if (v13 < 0) {
                        for (int v36 = 2; v36 >= A_Ai[1] + 1; v36--) {
                            if (this.b_z(v36)) {
                                v13 = v36;
                                break;
                            }
                        }
                    }

                    if (v13 >= 0) {
                        A_Ai[1] = v13;
                    }
                }

                return;
            case 1:
                if ((v2 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;
                    this.a_Lh.e_Ab[2] = (byte) A_Ai[2];
                    am = 21;
                    this.a_v(0, 0);
                    a.a();
                    this.c_v(0);
                } else if ((v2 & 0x8000) != 0) {
                    int v10 = -1;
                    for (int v12 = A_Ai[2] + 1; v12 < 3; v12++) {
                        if (this.b_z(3 + v12)) {
                            v10 = v12;
                            break;
                        }
                    }

                    if (v10 < 0) {
                        for (int v31 = 0; v31 < A_Ai[2]; v31++) {
                            if (this.b_z(3 + v31)) {
                                v10 = v31;
                                break;
                            }
                        }
                    }

                    if (v10 >= 0) {
                        A_Ai[2] = v10;
                    }
                } else if ((v2 & 0x1000) != 0) {
                    int v17 = -1;
                    for (int v19 = A_Ai[2] - 1; v19 >= 0; v19--) {
                        if (this.b_z(3 + v19)) {
                            v17 = v19;
                            break;
                        }
                    }

                    if (v17 < 0) {
                        for (int v37 = 2; v37 >= A_Ai[2] + 1; v37--) {
                            if (this.b_z(3 + v37)) {
                                v17 = v37;
                                break;
                            }
                        }
                    }

                    if (v17 >= 0) {
                        A_Ai[2] = v17;
                    }
                }

                return;
            case 2:
                if ((v2 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;
                    this.a_Lh.e_Ab[0] = (byte) A_Ai[0];
                    am = 21;
                    this.a_v(0, 0);
                    a.a();
                    this.c_v(0);
                } else if ((v2 & 0x8000) != 0) {
                    A_Ai[0]++;
                    A_Ai[0] %= 2;
                } else if ((v2 & 0x1000) != 0) {
                    A_Ai[0]--;
                    A_Ai[0] += 2;
                    A_Ai[0] %= 2;
                }

                return;
            case 3:
                int[] v5 = new int[] { 3, 3, 2 };
                if ((v2 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;
                    int v6 = this.d_i(aj);
                    if (v6 < this.a_AAi[aj].length - 1 && this.a_AAi[aj][v6] <= this.a_Lh.a_i && this.b_z(aj)) {
                        this.a_Lh.a_i -= this.a_AAi[aj][v6];
                        am = 21;
                        this.a_v(0, 0);
                        a.a();

                        switch (aj / 3) {
                            case 0:
                                this.a_Lh.k[aj % 3]++;
                                break;
                            case 1:
                                this.a_Lh.l[aj % 3]++;
                                break;
                            case 2:
                                this.a_Lh.m[aj % 3]++;
                                this.a_Lh.c_Ai[aj % 3] = 0;
                                break;
                            default:
                                break;
                        }

                        this.c_v(0);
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

                if (this.a_b == 1) {
                    this.a(p1, this.f_ALString[83].substring(0, 5), 9, v5 + 10, 0, true, true);
                } else if (this.a_b == 3) {
                    this.a(p1, this.f_ALString[83].substring(0, 8) + ".", 9, v5 + 10, 0, true, true);
                } else {
                    this.a(p1, this.f_ALString[83], 9, v5 + 10, 0, true, true);
                }

                int v10 = this.a(p1, 11, true);
                if (this.a_b == 3) {
                    this.a(p1, this.f_ALString[95].substring(0, 7) + ".", 9, v10 + 10, 0, true, true);
                } else {
                    this.a(p1, this.f_ALString[95], 9, v10 + 10, 0, true, true);
                }
                int v15 = this.a(p1, 12, true);
                this.a(p1, this.f_ALString[118], 9, v15 + 10, 0, true, true);

                for (int v16 = 0; v16 < 8; v16++) {
                    int v18 = v4[0] + (v4[2] + this.c_AAi[85 + v16][2]) * (v16 % v4[4]) + 8;
                    int v19 = v4[1] + (v4[3] + this.c_AAi[85 + v16][3]) * (v16 / v4[5]);

                    if (v16 == aj) {
                        int v20 = Math.abs(s_i % 14 - 7) * 32;
                        p1.setColor(0xff0000 | ((255 - v20) << 8) | (255 - v20));
                        p1.fillRect(v18 - 2, v19 - 2, this.c_AAi[85 + v16][2] + 4, this.c_AAi[85][3] + 4);
                        p1.setColor(0x000000);
                        p1.fillRect(v18, v19, this.c_AAi[85 + v16][2], this.c_AAi[85][3]);
                    }

                    if (this.b_z(v16)) {
                        this.a(85 + v16, v18, v19);
                    } else {
                        this.a(93, v18, v19);
                    }
                }

                this.a(77, 160, 164);
                int v17 = this.d_i(aj);
                if (v17 < this.a_AAi[aj].length - 1) {
                    if (this.a_AAi[aj][v17] <= this.a_Lh.a_i && this.b_z(aj)) {
                        this.a(p1, "" + this.a_Lh.a_i, 234 - a.a_i("" + this.a_Lh.a_i), 166, 0, true, true);
                    } else {
                        this.a(p1, "" + this.a_Lh.a_i, 234 - a.a_i("" + this.a_Lh.a_i), 166, 0, true, false);
                    }
                } else {
                    this.a(p1, "" + this.a_Lh.a_i, 234 - a.a_i("" + this.a_Lh.a_i), 166, 0, true, false);
                }

                String[] v22;
                if (this.b_z(aj)) {
                    if (aj < 3) {
                        v3[0] = this.f_ALString[12 + aj];
                        v3[1] = "" + (this.a_Lh.k[aj] + 1);
                        v3[2] = this.f_ALString[12 + aj];
                    } else if (aj < 6) {
                        v3[0] = this.f_ALString[15 + aj - 3];
                        v3[1] = "" + (this.a_Lh.l[aj - 3] + 1);
                        v3[2] = this.f_ALString[15 + aj - 3];
                    } else {
                        v3[0] = this.f_ALString[24 + aj - 3 - 3];
                        v3[1] = "" + (this.a_Lh.m[aj - 3 - 3] + 1);
                        v3[2] = aj - 3 - 3 == 0 ? this.f_ALString[197] : this.f_ALString[196];
                    }

                    v22 = new String[] { v3[0] + this.f_ALString[166] + this.f_ALString[148] + v3[1], null, null };
                    v22[1] = v17 >= this.a_AAi[aj].length - 1
                        ? this.f_ALString[123] + this.f_ALString[168] + this.f_ALString[170]
                        : this.f_ALString[123] + this.f_ALString[168] + this.a_AAi[aj][v17];
                    v22[2] = v3[2] + this.f_ALString[166] + this.f_ALString[174];
                } else {
                    v22 = new String[] { this.f_ALString[162] };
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

        this.n(a_LGraphics3D);
        a_LGraphics3D.flush();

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
                            this.f_ALString[12 + A_Ai[1]] + this.f_ALString[166] + this.f_ALString[163],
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
                            this.f_ALString[15 + A_Ai[2]] + this.f_ALString[166] + this.f_ALString[163],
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
                            this.f_ALString[24 + A_Ai[0]] + this.f_ALString[166] + this.f_ALString[164],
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
                                this.f_ALString[12 + aj] + this.f_ALString[166] + this.f_ALString[161],
                                0,
                                v11 + 2,
                                1,
                                true,
                                true
                            );
                        } else if (aj < 6) {
                            this.a(
                                p1,
                                this.f_ALString[15 + aj - 3] + this.f_ALString[166] + this.f_ALString[161],
                                0,
                                v11 + 2,
                                1,
                                true,
                                true
                            );
                        } else {
                            this.a(
                                p1,
                                this.f_ALString[24 + aj - 3 - 3] + this.f_ALString[166] + this.f_ALString[152],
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

        this.a(p1, this.f_ALString[84 + p2], 0);
    }

    private boolean b_z(int p1) {
        return this.a_Lh.f[p1] != 0;
    }

    private void aB() {
        y_i = 0;
        for (int v1 = 0; v1 < 10; v1++) {
            this.a_Lh.d_Ab[v1] = 0;
        }
    }

    private void f_v(int p1, int p2) {
        int v3;
        for (v3 = 0; true; v3++) {
            if (v3 >= 10) {
                return;
            }
            if (this.a_Lh.d_Ab[v3] == p1 && v3 < 9) {
                break;
            }
        }

        this.a_Lh.d_Ab[v3 + 1] = (byte) p2;
        for (int v4 = v3 + 2; v4 < 10; v4++) {
            this.a_Lh.d_Ab[v4] = 0;
        }
    }

    private boolean c_z(int p1) {
        for (int v2 = 0; v2 < 10; v2++) {
            if (this.a_Lh.d_Ab[v2] == p1) {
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

        if (this.a_i() != 5) {
            ar = 0;
            as = 0;
            at = 0;
            a_Lg.a(20060129);
            a_Lg.a(this.a_Lh.c_b & 0xff, "DMCData");
        } else {
            ar = 1;
        }

        this.a_v(1, 9);
    }

    private void aD() {
        this.a_v(1, 0);
    }

    private void aE() {
        this.a_v(1, 9);
    }

    private void aF() {
        try {
            this.d_LImage = Image.createImage("/advert.png");
        } catch (Exception e2) {
        }
    }

    private void aG() {
        this.a_v(0, 0);
    }

    private void aH() {
        int v1 = a_Lj.a_i();
        a_Lj.b_i();
        int v2 = 3;
        if (ar != 0) {
            v2++;
        }
        if (a_Lg.a_i() != 0) {
            return;
        }

        switch (ao) {
            case 0:
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;

                    switch (ap) {
                        case 0:
                            this.g(ap + 1, j_z ? 0 : 1);
                            this.a_v(0, 9);
                            return;
                        case 1:
                            this.g(ap + 1, 0);
                            this.a_v(1, 7);
                            return;
                        case 2:
                            if (ar == 0) {
                                this.g(ap + 1, 0);
                                ap = this.u_z ? 0 : 1;
                            } else {
                                this.g(8, 0);
                            }

                            this.a_v(1, 9);
                            return;
                        case 3:
                            if (ar != 0) {
                                this.a_v(1, 9);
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
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;
                    this.g(0, 0);
                    this.a_v(1, 9);
                }

                if ((v1 & 0x1000) != 0) {
                    ap--;
                    ap += 2;
                    ap %= 2;
                    j_z = ap == 0;
                } else if ((v1 & 0x8000) != 0) {
                    ap++;
                    ap %= 2;
                    j_z = ap == 0;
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
                        if (((D_Ai[ap] >> v5) & 1) != 0) {
                            v4++;
                        }
                    }

                    if (v4 >= 2) {
                        D_Ai[ap] = 0;
                    }

                    for (int v9 = 0; v9 < 5; v9++) {
                        if ((v1 & D_Ai[v9]) != 0) {
                            D_Ai[v9] &= ~v1;
                        }
                    }

                    D_Ai[ap] |= v1;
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
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;
                    if (ap == 0) {
                        this.v_z = true;
                    } else {
                        this.v_z = false;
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
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;

                    if (ap == 0) {
                        this.a_v(0, 0);
                        this.x_z = false;
                        this.u_z = this.v_z;
                        this.n_v();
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
                if (!this.x_z) {
                    return;
                }
                this.C();
                this.g(0, 0);
                this.a_v(1, 9);
                return;
            case 8:
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;

                    if (ap == 0) {
                        this.b_v(8);

                        if (this.d_z()) {
                            this.n_v();
                            ao = 13;
                        } else if (C_i == -1) {
                            this.a_v(3);
                        } else {
                            this.a_v(4);
                        }

                        this.a_v(0, 0);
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
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;

                    if (ap == 0) {
                        if (this.d_z()) {
                            this.b_v(2);
                            this.n_v();
                            ao = 13;
                        } else {
                            this.a_v(2);
                        }

                        this.a_v(0, 9);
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
                B_i = 0;
                z_i = 0;
                this.d(false);
                a_Ld.a_Ai[4] = 0;
                N_i = 1;
                ao++;
                return;
            case 11:
                if (this.d_z()) {
                    this.n_v();
                    ao = 13;
                    this.a_v(0, 0);
                } else if (this.a_i() == 8) {
                    this.a_v(2);
                } else if (this.a_i() == 5) {
                    b_b = c_b;
                    this.c_v(8);
                    if (b_b == 3) {
                        this.a_v(2, 11);
                    } else {
                        this.a_v(2, 3);
                    }
                }

                return;
            case 12:
                if (this.c_i() == 8) {
                    if (C_i == -1) {
                        this.a_v(3);
                    } else {
                        this.a_v(4);
                    }
                } else if (this.c_i() == 2) {
                    this.b_v(0);
                    this.a_v(2);
                } else if (this.a_i() == 8) {
                    this.a_v(2);
                } else if (this.a_i() == 5) {
                    b_b = c_b;
                    this.c_v(8);
                    if (b_b == 3) {
                        this.a_v(2, 9);
                    } else {
                        this.a_v(2, 3);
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
        int v1 = a_Lj.a_i();
        a_Lj.b_i();

        if ((v1 & 0x1000) != 0) {
            this.j_i -= 13;
        } else if ((v1 & 0x8000) != 0) {
            this.j_i += 13;
        }
    }

    private void aJ() {
        int v1 = a_Lj.a_i();
        a_Lj.b_i();

        if ((v1 & 0x10000) != 0 || this.w_z) {
            this.w_z = false;

            switch (aN) {
                case 0:
                    this.a_v(14, true);
                    return;
                case 1:
                    aM = 1;
                    this.a_v(1, 0);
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
        if (this.g_z) {
            try {
                Thread.sleep(5000L);
            } catch (Exception e2) {
            }

            this.a_v();
        }
    }

    private void v(Graphics p1) {
        try {
            String[] v2 = new String[] {
                "", this.f_ALString[182], this.f_ALString[183], this.f_ALString[180], this.f_ALString[181], "", "", "",
                this.f_ALString[184], this.f_ALString[185], "", "", "", "", ""
            };
            String[][] v3 = new String[][] { { this.f_ALString[116], this.f_ALString[100], this.f_ALString[141] }, null };
            String[] v4 = new String[] { this.f_ALString[116], this.f_ALString[100], this.f_ALString[113], null };

            v4[3] = (C_i == -1 ? this.f_ALString[101] : this.f_ALString[88])
                + this.f_ALString[166]
                + this.f_ALString[93];
            v3[1] = v4;

            String[] v5 = new String[] { "", "" };
            String[][] v6 = new String[][] { { this.f_ALString[187] }, { this.f_ALString[188] }, null, null };
            String[] v7 = new String[1];

            v7[0] = ar == 0 ? this.f_ALString[177] : this.f_ALString[191];
            v6[2] = v7;
            String[] v8 = new String[1];
            v8[0] = ar == 0 ? this.f_ALString[265] : this.f_ALString[192];
            v6[3] = v8;

            String[][] v9 = new String[][] {
                new String[0],
                { this.f_ALString[187] },
                { this.f_ALString[193], this.f_ALString[194] },
                { this.f_ALString[178] },
                { this.f_ALString[179] },
                new String[0],
                { " " },
                { " ", "DMCData ", " ", " " },
                { this.f_ALString[191], this.f_ALString[195] },
                { this.f_ALString[192], this.f_ALString[195] },
                new String[0],
                new String[0],
                new String[0],
                new String[0],
                new String[0]
            };
            String[] v10 = new String[] {
                this.f_ALString[196], this.f_ALString[197], this.f_ALString[198], this.f_ALString[199], this.f_ALString[200]
            };
            String[] v11 = new String[] { this.f_ALString[201], this.f_ALString[202] };
            String[] v12 = new String[] { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "*", "#", "^", "<", ">", "v", "OK" };
            String[] v13 = new String[] { this.f_ALString[146], this.f_ALString[147] };
            String[] v14 = new String[] { this.f_ALString[142], this.f_ALString[143] };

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
                            if (((D_Ai[v17] >> v28) & 1) != 0) {
                                this.a(p1, v12[v28], 165, 22 * (4 + v17), 0, v23, v23);
                                v27 = v28;
                                break;
                            }
                        }

                        for (int v30 = 16; v30 >= 0; v30--) {
                            if (((D_Ai[v17] >> v30) & 1) == 0) {
                                continue;
                            }
                            if (v30 == v27) {
                                break;
                            }
                            this.a(p1, v12[v30], 199, 22 * (4 + v17), 0, v23, v23);
                            break;
                        }

                        if (v27 == -1) {
                            this.a(p1, this.f_ALString[170], 165, 22 * (4 + v17), 0, v23, v23);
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
                    this.x_z = true;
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
                this.a(p1, this.f_ALString[111], 0);
            }
        } catch (Exception e2) {
        }
    }

    private void w(Graphics p1) {
        this.c(p1);
        this.a(p1, this.f_ALString[144], 0);
        this.a(p1, new String[] { this.f_ALString[176] }, 37, 17, 14, 4);
    }

    private void x(Graphics p1) {
        switch (aM) {
            case 0:
                this.c(p1);
                this.a(p1, this.f_ALString[96], 0);
                String[] v2 = new String[] { this.f_ALString[144], this.f_ALString[145] };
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
        this.a(p1, this.f_ALString[2], 0);
        this.a(p1, new String[] { "Go to the video games section of the portal" }, 37, 17, 14, 4);
    }

    private void z(Graphics p1) {
        this.c(p1);
        this.a(p1, this.f_ALString[145], 0);
        this.a(p1, this.e_ALString, 37, 17, 14, 4);
    }

    private void aL() {
        this.e_ALString = new String[6];
        this.e_ALString[0] = DevilMayCry_J.a_LDevilMayCry_J.getAppProperty("MIDlet-Name");
        this.e_ALString[1] = this.f_ALString[261] + " " + DevilMayCry_J.a_LDevilMayCry_J.getAppProperty("MIDlet-Version");
        this.e_ALString[2] = this.f_ALString[262];
        this.e_ALString[3] = " ";
        this.e_ALString[4] = this.f_ALString[263];
        this.e_ALString[5] = this.f_ALString[264];
    }

    private void d(int p1, Displayable p2) {
        if (p1 == 1) {
            if (a_Lg.a_i() != 0) {
                if (a_Lg.a_i() != 1) {
                    this.g(0, 2);
                } else {
                    this.a_v(0, 9);
                }
                a_Lg.a_v();
                return;
            }

            if (ao == 0) {
                this.g(11, ap);
            } else {
                if (ao == 2) {
                    this.a_v(1, 9);
                } else {
                    this.a_v(1, 9);
                }
                ao = 0;
                ap = aq;
                this.c_v(0);
            }
        }

        if (p1 == 7 && ao == 2) {
            D_Ai[0] = 640;
            D_Ai[1] = 65600;
            D_Ai[2] = 3072;
            D_Ai[3] = 10;
            D_Ai[4] = 1;
            this.c_v(0);
        }
    }

    private void e(int p1, Displayable p2) {
        if (p1 == 1) {
            this.a_v(16);
        }
    }

    private void f(int p1, Displayable p2) {
        if (p1 == 1) {
            switch (aM) {
                case 0:
                    ac = 3;
                    this.a_v(2, true);
                    break;
                case 1:
                    aM = 0;
                    this.a_v(16, true);
                    break;
                default:
                    break;
            }
        }

        if (p1 == 9) {
            switch (aN) {
                case 0:
                    this.a_v(14, true);
                    return;
                case 1:
                    aM = 1;
                    this.a_v(1, 0);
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
        this.c_v(0);
    }

    private boolean d_z() {
        boolean v1 = false;
        if (this.a_Lh.b_b != (j_z ? 0 : 1)) {
            v1 = true;
        }

        if (D_Ai != null) {
            for (int v6 = 0; v6 < 5; v6++) {
                if (this.a_Lh.a_Ai[v6] != D_Ai[v6]) {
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

        if (C_i < 0) {
            C_i = 0;
        }
        av = 0;
        aw = C_i;
        ax = C_i;
        an = -1;

        if (this.b_i() == 2) {
            aw = 0;
            ax = 0;
            this.x(aw + 50);
            this.a_v(1, 9);
        } else if (this.c_i() == 8) {
            this.b_v(0);
            av = 1;
            aw = 4;
            this.c_v(7);
            this.a_v(1, 9);
        } else {
            if (C_i != 2) {
                av = 5;
            } else {
                av = 9;
                this.q(7);
            }

            this.c_v(6);
            this.a_v(0, 10);
        }
    }

    private void aN() {
        e_LImage = null;
        this.a_v(0, 0);
    }

    private void aO() {
        if (av == 9 && e_LImage == null) {
            this.a_v(12);
            return;
        }

        int v1 = a_Lj.a_i();
        a_Lj.b_i();

        switch (av) {
            case 0:
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;
                    this.j_v();
                    C_i = aw;
                    x_i = C_i + 50;
                    this.h(1, 4);
                    this.x(x_i);
                    this.c_v(7);
                } else if ((v1 & 0x1000) != 0) {
                    int v2 = -1;
                    for (int v4 = aw - 1; v4 >= 0; v4--) {
                        if (this.a_Lh.h_Ab[v4] > 0) {
                            v2 = v4;
                            break;
                        }
                    }

                    if (v2 < 0) {
                        for (int v12 = 2; v12 >= aw + 1; v12--) {
                            if (this.a_Lh.h_Ab[v12] > 0) {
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
                        if (this.a_Lh.h_Ab[v7] > 0) {
                            v5 = v7;
                            break;
                        }
                    }

                    if (v5 < 0) {
                        for (int v13 = 0; v13 < aw - 1; v13++) {
                            if (this.a_Lh.h_Ab[v13] > 0) {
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
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;

                    switch (aw) {
                        case 0:
                            this.h(2, ax);
                            this.a_v(1, 8);
                            return;
                        case 1:
                            this.h(3, ax);
                            this.a_v(1, 8);
                            return;
                        case 2:
                            this.h(4, ax);
                            return;
                        case 4:
                            this.a_v(7);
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
                if ((v1 & 0x10000) == 0 && !this.w_z) {
                    return;
                }
                this.w_z = false;

                if (this.a_Lh.b_Ai[C_i] < a_Ld.a_Ai[5]) {
                    av = 8;
                    this.a_v(0, 0);
                } else {
                    av = 6;
                    this.a_v(0, 9);
                }

                aw = 0;
                return;
            case 6:
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;

                    switch (aw) {
                        case 0:
                            av = 1;
                            aw = 4;
                            ax = 0;
                            this.c_v(0);
                            this.c_v(7);
                            this.a_v(1, 9);
                            return;
                        case 1:
                            this.a_v(2, true);
                            this.j_v();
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
                this.a_Lh.d_b = 1;
                this.a_Lh.b_Ai[C_i] = a_Ld.a_Ai[5];
                this.a(false);
                av = 7;
                return;
            case 9:
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;
                    this.h(5, 0);
                }
            default:
                return;
        }
    }

    private void A(Graphics p1) {
        try {
            String[] v2 = new String[] {
                this.f_ALString[88], this.f_ALString[115], this.f_ALString[84], this.f_ALString[85], this.f_ALString[86],
                this.f_ALString[114], this.f_ALString[114], "", "", this.f_ALString[114]
            };
            String[][] v3 = new String[10][];
            String[] v4 = new String[3];

            v4[0] = this.a_Lh.h_Ab[0] == 0 ? "???? ???" : this.f_ALString[26];
            v4[1] = this.a_Lh.h_Ab[1] == 0 ? "????? ????" : this.f_ALString[27];
            v4[2] = this.a_Lh.h_Ab[2] == 0 ? "?????? ??????" : this.f_ALString[28];
            v3[0] = v4;
            v3[1] = new String[] { this.f_ALString[83], this.f_ALString[95], this.f_ALString[118], "", this.f_ALString[89] };
            v3[2] = new String[0];
            v3[3] = new String[0];
            v3[4] = new String[0];
            v3[5] = new String[0];
            v3[6] = new String[] { this.f_ALString[113], this.f_ALString[93] };
            v3[7] = new String[0];
            v3[8] = new String[0];
            v3[9] = new String[0];
            String[] v5 = new String[] { this.f_ALString[146], this.f_ALString[147] };
            this.c(p1);

            switch (av) {
                case 6:
                    this.a(p1, new String[] { this.f_ALString[165] }, 202, 6, 1, true, 0);
                    this.d(p1, 18 * (15 + aw) - 4);
                case 5:
                    this.a(p1, this.f_ALString[114], 40, 108, 0, false, true);
                    this.a(p1, this.f_ALString[97], 40, 144, 0, false, true);

                    int v6 = a_Ld.a_Ai[5];
                    int v7 = this.a_Lh.b_Ai[C_i];

                    switch (C_i) {
                        case 0:
                        case 1:
                            this.a(p1, "" + v6, 180 - a.a_i("" + v6), 108, 0, false, true);
                            this.a(p1, "" + v7, 180 - a.a_i("" + v6), 144, 0, false, true);
                            this.a(77, 180 - a.a_i("" + v6) - this.c_AAi[77][2] - 6, 106);
                            this.a(77, 180 - a.a_i("" + v6) - this.c_AAi[77][2] - 6, 142);
                            break;
                        case 2:
                            this.a(p1, "" + v6, 150 - a.a_i("" + v6), 108, 0, false, true);
                            this.a(p1, "" + v7, 150 - a.a_i("" + v6), 144, 0, false, true);
                            break;
                        default:
                            break;
                    }

                    if (this.a_Lh.b_Ai[C_i] < a_Ld.a_Ai[5] && s_i % 15 < 10) {
                        this.b(p1, this.f_ALString[110], 0, 182, 0);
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

                    this.a(p1, this.f_ALString[97], 6, 18 * 7, 0, false, true);
                    p1.setColor(0xB2B2B2);
                    p1.drawLine(1, 122, 120, 122);
                    p1.drawLine(1, 144, 120, 144);

                    String v11 = "" + this.a_Lh.b_Ai[aw];
                    a v12 = this.a_La;

                    this.a(p1, v11, 6 + a.a_i(this.f_ALString[97]) + 10, 18 * 7, 0, false, true);
                    this.a(p1, new String[] { this.f_ALString[211 + aw] }, 150, 18, 4, true, 8);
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
                            this.f_ALString[83]
                                + this.f_ALString[168]
                                + this.f_ALString[12 + A_Ai[1]]
                                + this.f_ALString[166]
                                + this.f_ALString[148]
                                + (B_Ai[1] + 1),
                            this.f_ALString[95]
                                + this.f_ALString[168]
                                + this.f_ALString[15 + A_Ai[2]]
                                + this.f_ALString[166]
                                + this.f_ALString[148]
                                + (B_Ai[2] + 1),
                            this.f_ALString[118]
                                + this.f_ALString[168]
                                + this.f_ALString[24 + A_Ai[0]]
                                + this.f_ALString[166]
                                + this.f_ALString[148]
                                + (B_Ai[0] + 1)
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
                        this.f_ALString[125] + this.f_ALString[168] + a_Ld.a_Ai[4],
                        8,
                        18 * 10 + 6,
                        0,
                        true,
                        true
                    );
                    this.a(
                        p1,
                        this.f_ALString[121] + this.f_ALString[168] + a_Ld.a_Ai[1],
                        8,
                        18 * 11 + 6,
                        0,
                        true,
                        true
                    );
                    this.a(
                        p1,
                        this.f_ALString[123] + this.f_ALString[168] + a_Ld.a_Ai[3],
                        8,
                        18 * 12 + 6,
                        0,
                        true,
                        true
                    );
                    p1.drawLine(8, 242, this.getWidth() - 8, 242);
                    this.a(
                        p1,
                        this.f_ALString[120],
                        this.getWidth() - 8 - a.a_i(this.f_ALString[120]),
                        18 * 14,
                        0,
                        true,
                        true
                    );
                    this.a(
                        p1,
                        "" + a_Ld.a_Ai[5],
                        this.getWidth() - 8 - a.a_i("" + a_Ld.a_Ai[5]),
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

            this.n(a_LGraphics3D);
            a_LGraphics3D.flush();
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
                this.a_v(1, 8);
                this.c_v(0);
            } else if (am == 0) {
                am = -1;
            } else if (av == 0) {
                this.a_v(2, true);
            } else if (av == 1) {
                this.h(0, C_i);
                this.c_v(6);
            } else if (av == 2 || av == 3 || av == 4) {
                A_Ai[0] = this.a_Lh.e_Ab[0];
                A_Ai[1] = this.a_Lh.e_Ab[1];
                A_Ai[2] = this.a_Lh.e_Ab[2];
                B_Ai[1] = this.a_Lh.k[A_Ai[1]];
                B_Ai[2] = this.a_Lh.l[A_Ai[2]];
                B_Ai[0] = this.a_Lh.m[A_Ai[0]];
                ak = -1;
                am = -1;
                this.h(1, ax);
                this.a_v(1, 9);
            }
        } else if (p1 == 8) {
            this.c_v(0);
            e_LImage = null;
            an = 0;
            this.a_v(1, 0);
        }
    }

    private void h(int p1, int p2) {
        ax = aw;
        av = p1;
        aw = p2;
        this.c_v(0);
    }

    private void aP() {
        M_Ai = new int[8];
        M_Ai[0] = 0;
        M_Ai[1] = 0;
        M_Ai[2] = 0;
        M_Ai[3] = 0;
        M_Ai[4] = 0;
        M_Ai[5] = 0;
        M_Ai[6] = 0;
        M_Ai[7] = 0;
        b_LString = "";
        ay = 0;
        az = 0;
        a_Lg.a(20060129);
        a_Lg.a(this.a_Lh.c_b & 0xff, "DMCData");

        if (!a_Lg.b("")) {
            this.a_Lh.e_b = -1;
            this.a(false);
        }

        if (this.a_Lh.e_b >= 0) {
            ay = 10;
            az = 0;
        }

        this.F(-1);
        this.a_v(0, 0);
    }

    private void aQ() {
        M_Ai = null;
        c_z = false;
    }

    private void aR() {
        int v1 = a_Lj.a_i();
        a_Lj.b_i();
        if (a_Lg.a_i() != 0) {
            return;
        }

        switch (ay) {
            case 0:
                this.a_v(6);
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
                                DevilMayCry_J.a_LDevilMayCry_J.destroyApp(false);
                                DevilMayCry_J.a_LDevilMayCry_J.notifyDestroyed();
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
                a_Lg.a((this.a_Lh.c_b & 0xff) != 0 ? 1 : 0, "DMCData");

                if (a_Lg.b("")) {
                    ay = 6;
                    az = 0;
                } else {
                    a_Lg.a_z();

                    if (a_Lg.a_i() != 0) {
                        if (a_Lg.a_i() == 4 || a_Lg.a_i() == 7 || a_Lg.a_i() == 8) {
                            this.a_v(5, 0);
                        } else {
                            this.a_v(1, 0);
                        }
                    }
                }

                return;
            case 6:
                c_z = false;

                if (this.a_z(-1, true)) {
                    if (M_Ai[4] > 0) {
                        ay = 2;
                    }
                } else if (M_Ai[5] >= M_Ai[6]) {
                    ay = 8;
                    this.a_v(6);
                }

                return;
            case 7:
                if (c_z) {
                    c_z = false;
                } else {
                    c_z = false;

                    if (this.a_z(-1, true)) {
                        if (M_Ai[4] > 0) {
                            ay = 2;
                        }
                    } else if (M_Ai[5] >= M_Ai[6]) {
                        ay = 8;
                    }
                }

                return;
            case 2:
                if (this.e_i(-1) == -1) {
                    if (this.a_Lb != null) {
                        this.a_Lb.close();
                        this.a_Lb = null;
                    }

                    ay = 4;
                    az = 0;
                    this.a_v(0, 0);
                } else {
                    ay = 3;
                }

                return;
            case 3:
                if (!this.e_z()) {
                    ay = 4;
                    az = 0;
                    this.a_v(0, 0);
                } else if (a_Lg.a_i() != 0) {
                    if (a_Lg.a_i() == 4 || a_Lg.a_i() == 7 || a_Lg.a_i() == 8) {
                        this.a_v(5, 0);
                    } else {
                        this.a_v(1, 0);
                    }
                } else {
                    if (this.a_Lb != null) {
                        this.a_Lb.close();
                        this.a_Lb = null;
                    }

                    M_Ai[0]++;
                    M_Ai[5]++;
                    ay = 7;
                }

                return;
            case 8:
                ay = 9;
                return;
            case 9:
                this.a(false);
                this.a_v(6);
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

                for (; v2 < this.b_AALString.length; v2++) {
                    int v5 = 0;
                    while (v5 < this.b_AALString[v2].length) {
                        if (this.a_Lh.e_b != v4) {
                            v5++;
                            v4++;
                            continue;
                        }

                        if (a_Lg.b(this.b_AALString[v2][v5])) {
                            a_Lg.a_z(this.b_AALString[v2][v5]);
                        }

                        if (a_Lg.a_i() != 0) {
                            ay = 10;
                            az = 0;
                            this.a_v(1, 0);
                        } else {
                            this.a_Lh.e_b = -1;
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
            DevilMayCry_J.a_LDevilMayCry_J.destroyApp(false);
            DevilMayCry_J.a_LDevilMayCry_J.notifyDestroyed();
        }

        if (p1 == 1) {
            if (a_Lg.a_i() != 0) {
                if (a_Lg.a_i() == 9) {
                    this.a_v(13);
                }
                a_Lg.a_v();
                c_z = false;
                this.a_v(0, 0);
            } else if (ay == 0) {
                this.a_v(6);
            }
        }
    }

    private int e_i(int p1) {
        System.gc();

        try {
            Thread.sleep(10L);
        } catch (Exception e3) {
        }

        byte[] v2 = this.a_Ab(b_LString);
        if (v2 != null) {
            try {
                if (this.a_Lb != null) {
                    this.a_Lb.close();
                    this.a_Lb = null;
                }

                this.a_Lb = new b(v2);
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

        if (this.a_Lb != null) {
            this.a_Lb.close();
            this.a_Lb = null;
        }

        return -1;
    }

    private boolean e_z() {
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
                                String[] v9 = this.a_Lb.a_ALString();
                                int v10 = v9.length;
                                int v14 = 0;

                                while (true) {
                                    if (v14 < v10) {
                                        this.a_Lb.a_i(v9[v14]);
                                        v2 = this.a_Lb.a_LInputStream(v9[v14]);
                                        byte[] v17 = new byte[256];
                                        v3 = new ByteArrayOutputStream();

                                        while (true) {
                                            int v19 = v2.read(v17);
                                            if (v19 == -1) {
                                                break;
                                            }
                                            v3.write(v17, 0, v19);
                                            if (!c_z) {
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

                                            if (this.a_Lb != null) {
                                                this.a_Lb.close();
                                                this.a_Lb = null;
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
                                        if (!a_Lg.a(v9[v14], v4)) {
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

                                if (a_Lg.a_i() != 1) {
                                    boolean v23 = false;
                                    int v24 = 0;

                                    for (int v25 = 0; v25 < this.b_AALString.length; v25++) {
                                        for (int v32 = 0; v32 < this.b_AALString[v25].length; v32++) {
                                            if (v9[v14].equals(this.b_AALString[v25][v32])) {
                                                this.a_Lh.e_b = (byte) v24;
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

        if (this.a_Lb != null) {
            this.a_Lb.close();
            this.a_Lb = null;
        }

        return v1;
    }

    private String b_LString(int p1, int p2) {
        int v3 = this.f_i(p1, p2);
        return "DL_FILE" + (v3 / 10 == 0 ? "0" : "") + v3 + ".jar";
    }

    private int f_i(int p1, int p2) {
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

        for (int v6 = 0; v6 < this.b_AALString.length; v6++) {
            for (int v9 = 0; v9 < this.b_AALString[v6].length; v9++) {
                if ((p1 != -1 && p1 != v6) || this.d_z(v6)) {
                    continue;
                }

                for (int v10 = 0; v10 < v3.length; v10++) {
                    int v12 = this.f_i(v6, v9);
                    if (v3[v10] == v12) {
                        break;
                    }
                    if (v3[v10] != -1) {
                        continue;
                    }
                    v3[v10] = v12;
                    if (v6 <= M_Ai[1] && v9 <= M_Ai[2]) {
                        M_Ai[5] = v2;
                    }
                    v2++;
                    break;
                }
            }
        }

        for (int v7 = 0; v7 < v3.length; v7++) {
            if (v3[v7] == -1) {
                M_Ai[6] = v7;
                return;
            }
        }
    }

    private boolean a_z(int p1, boolean p2) {
        int v3 = 0;
        M_Ai[3] = 0;
        System.gc();
        for (int v4 = 0; v4 < this.b_AALString.length; v4++) {
            M_Ai[3] += this.b_AALString[v4].length;
        }

        for (int v6 = 0; v6 < this.b_AALString.length; v6++) {
            for (int v8 = 0; v8 < this.b_AALString[v6].length; v8++) {
                if (v3++ < M_Ai[0]) {
                    continue;
                }

                if (p1 != -1 && p1 != v6) {
                    M_Ai[0]++;
                    return false;
                }

                M_Ai[1] = v6;
                M_Ai[2] = v8;

                if (this.d_z(v6)) {
                    M_Ai[0]++;
                    return false;
                }

                if (a_Lg.b(this.b_AALString[v6][v8])) {
                    M_Ai[0]++;
                    return false;
                }

                if (p2) {
                    b_LString = this.b_LString(v6, v8);
                    M_Ai[4] = this.a_i(b_LString);
                    M_Ai[7] = v6;

                    if (M_Ai[4] <= 0) {
                        ay = 4;
                        az = 0;
                        aJ = 4;
                        aK = 0;
                        this.a_v(0, 0);
                    }
                }

                return true;
            }
        }

        M_Ai[0] = M_Ai[3] + 1;
        M_Ai[5] = M_Ai[6];
        return false;
    }

    private boolean d_z(int p1) {
        switch (p1) {
            case 0:
                return false;
            case 1:
            case 2:
            case 3:
            case 4:
                if (this.a_Lh.g[p1] == 1) {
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
        e_LImage = null;
        this.q(11);
        this.c_v(6);
        this.a_v(0, 10);
    }

    private void aT() {
        e_LImage = null;
        aA = 1;
        this.a_v(0, 0);
    }

    private void aU() {
        if (e_LImage == null) {
            this.a_v(12);
            return;
        }

        int v1 = a_Lj.a_i();
        a_Lj.b_i();

        switch (aA) {
            case 1:
                if ((v1 & 0x10000) == 0 && !this.w_z) {
                    return;
                }
                this.w_z = false;

                if (aH < 2) {
                    boolean v2 = false;
                    if (aH == 1) {
                        if (a_Ld.a_i < 0) {
                            v2 = true;
                        } else if (a_Ld.a_i < 8) {
                            if (this.a_Lh.f[a_Ld.a_i] == 1) {
                                v2 = true;
                            } else {
                                this.a_Lh.f[a_Ld.a_i] = 1;
                            }
                        } else if (a_Ld.a_i < 11) {
                            int v5 = a_Ld.a_i - 8;
                            if (this.a_Lh.h_Ab[v5] == 1) {
                                v2 = true;
                            } else {
                                this.a_Lh.h_Ab[v5] = 1;
                            }
                        } else if (a_Ld.a_i < 19) {
                            int v8 = a_Ld.a_i - 11;
                            if (this.a_Lh.i[v8] == 1) {
                                v2 = true;
                            } else {
                                this.a_Lh.a_i += this.c_Ai[v8];
                                if (this.a_Lh.a_i > 999999) {
                                    this.a_Lh.a_i = 999999;
                                }
                                this.a_Lh.i[v8] = 1;
                            }
                        } else {
                            v2 = true;
                        }
                    }

                    if (v2) {
                        e_LImage = null;
                        this.b(2, 0, true);
                        this.q(a_Lm.a_Ab[16] & 0xf);
                    } else {
                        aH++;
                    }
                } else {
                    e_LImage = null;
                    this.q(a_Lm.a_Ab[16] & 0xf);
                    this.b(2, 0, true);
                }

                return;
            case 2:
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;
                    this.a_Lh.a_Ab[x_i] = 2;
                    if (W != -1 && this.a_Lh.n[W] == 0) {
                        this.a_Lh.n[W] = 1;
                    }
                    if (this.a_Lh.b_Ab[x_i] == -1 || this.a_Lh.b_Ab[x_i] > a_Ld.a_Ai[5]) {
                        this.a_Lh.b_Ab[x_i] = (byte) a_Ld.a_Ai[5];
                    }

                    if ((a_Lm.a_Ab[0] == -1 && a_Lm.a_Ab[1] == -1)
                            || (a_Lm.a_Ab[10] == 3 && this.f_z() && this.a_Lh.c_Ab[x_i] == 0)) {
                        aI = this.m_i();
                        aH = aI < 0 ? 0 : this.getWidth() >> 1;

                        if (aI >= 0) {
                            aE = 5;
                            this.b(3, aD, true);
                        } else {
                            this.b(5, aD, true);
                            this.a_v(6, 10);
                        }
                    } else {
                        aI = this.m_i();
                        s_z = this.f_z();
                        if (a_Lm.a_Ab[10] == 3) {
                            s_z = true;
                        }
                        aH = aI < 0 ? 0 : this.getWidth() >> 1;

                        if (aI >= 0) {
                            aE = 4;
                            this.b(3, aD, true);
                        } else {
                            this.b(4, aD, true);
                            this.a_v(6, 9);
                        }
                    }

                    a.a();
                }

                if ((v1 & 0x1000) != 0) {
                    this.j_i--;
                } else if ((v1 & 0x8000) != 0) {
                    this.j_i++;
                }

                return;
            case 3:
                if ((v1 & 0x10000) == 0 && !this.w_z) {
                    return;
                }
                this.w_z = false;
                this.b(aE, 0, true);
                this.a_v(6, 9);
                return;
            case 4:
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;

                    if (aC == 0) {
                        if (a_Lm.a_Ab[0] != -1) {
                            if (this.a_Lh.a_Ab[a_Lm.a_Ab[0]] == 0) {
                                this.a_Lh.a_Ab[a_Lm.a_Ab[0]] = 3;
                            }
                            y_i = a_Lm.a_Ab[0];
                            this.f_v(x_i, y_i);
                            this.b(8, 0, false);
                            this.a_v(0, 0);
                        }
                    } else if (!s_z && a_Lm.a_Ab[1] != -1) {
                        if (this.a_Lh.a_Ab[a_Lm.a_Ab[1]] == 0) {
                            this.a_Lh.a_Ab[a_Lm.a_Ab[1]] = 3;
                        }
                        y_i = a_Lm.a_Ab[1];
                        this.f_v(x_i, y_i);
                        this.b(8, 0, false);
                        this.a_v(0, 0);
                    }

                    a.a();
                } else if ((v1 & 0x1000) != 0) {
                    if (a_Lm.a_Ab[1] != -1) {
                        aC--;
                        aC += 2;
                        aC %= 2;
                    }

                    if (aC == 1 && (a_Lm.a_Ab[10] == 1 || a_Lm.a_Ab[10] == 2)) {
                        if (s_z) {
                            this.a_v(6, 0);
                        } else {
                            this.a_v(6, 9);
                        }
                        return;
                    }

                    this.a_v(6, 9);
                } else if ((v1 & 0x8000) != 0) {
                    if (a_Lm.a_Ab[1] != -1) {
                        aC++;
                        aC %= 2;
                    }

                    if (aC == 1 && (a_Lm.a_Ab[10] == 1 || a_Lm.a_Ab[10] == 2)) {
                        if (s_z) {
                            this.a_v(6, 0);
                        } else {
                            this.a_v(6, 9);
                        }
                        return;
                    }

                    this.a_v(6, 9);
                }

                return;
            case 5:
                if ((v1 & 0x10000) == 0 && !this.w_z) {
                    return;
                }
                this.w_z = false;

                if (aH == 0) {
                    this.aB();
                    this.b(8, 0, false);
                    this.a_v(0, 0);
                } else {
                    aH = 0;
                }

                return;
            case 6:
                if ((v1 & 0x10000) != 0 || this.w_z) {
                    this.w_z = false;

                    switch (aC) {
                        case 0:
                            this.b_v(10);
                            this.j_v();
                            this.b(8, 0, false);
                            this.a_v(0, 0);
                            return;
                        case 1:
                            aA = aB;
                            aC = aD;
                            this.c_v(0);
                            this.a_v(6, 9);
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
                this.a_v(3, false);
                return;
            case 8:
                this.a_Lh.c_Ai[A_Ai[0]] += a_Ld.c;
                if (this.a_Lh.c_Ai[A_Ai[0]] > this.d_Ai[B_Ai[0]]) {
                    this.a_Lh.c_Ai[A_Ai[0]] = this.d_Ai[B_Ai[0]];
                }

                if (B_Ai[0] < this.d_Ai.length - 1 && this.a_Lh.c_Ai[A_Ai[0]] == this.d_Ai[B_Ai[0]]) {
                    this.a_Lh.c_Ai[A_Ai[0]] = 0;
                    this.a_Lh.m[A_Ai[0]]++;
                }

                this.a_Lh.a_i += a_Ld.b;
                if (this.a_Lh.a_i > 999999) {
                    this.a_Lh.a_i = 999999;
                }
                this.a_Lh.d_b = 1;
                this.a(false);
                this.b(7, 0, false);
            default:
                return;
        }
    }

    private void C(Graphics p1) {
        int v2 = 0;
        String[] v3 = new String[] {
            this.f_ALString[104], this.f_ALString[102], this.f_ALString[105], this.f_ALString[105], this.f_ALString[105],
            this.f_ALString[105], this.f_ALString[105], "", ""
        };
        String[] v4 = new String[] { this.f_ALString[146], this.f_ALString[147] };

        this.c(p1);

        switch (aA) {
            case 1:
                if (aH < 2) {
                    String[] v10 = new String[] {
                        this.f_ALString[121] + this.f_ALString[169], this.f_ALString[122] + this.f_ALString[169],
                        this.f_ALString[123] + this.f_ALString[169]
                    };
                    this.a(p1, 3);
                    v2 = this.a(p1, 5, true);

                    a v12 = this.a_La;
                    int v13 = a.a_i(this.f_ALString[124]);

                    this.a(p1, this.f_ALString[124], 172 - v13 / 2, v2 - 23, 0, true, true);
                    int v14 = C_Ai[0] / 10 + 1;
                    v10[0] = v10[0] + "" + v14 / 60 / 10 + v14 / 60 % 10 + this.f_ALString[167] + v14 % 60 / 10 + v14 % 60 % 10;
                    v10[1] = v10[1] + "" + C_Ai[3];
                    v10[2] = v10[2] + "" + C_Ai[1];
                    this.a(
                        p1,
                        v10[0] + this.f_ALString[169] + this.f_ALString[76 + a_Ld.a_Ai[1]],
                        9,
                        v2,
                        0,
                        true,
                        true
                    );
                    this.a(
                        p1,
                        v10[1] + this.f_ALString[169] + this.f_ALString[76 + a_Ld.a_Ai[2]],
                        9,
                        v2 + 20,
                        0,
                        true,
                        true
                    );
                    this.a(
                        p1,
                        v10[2] + this.f_ALString[169] + this.f_ALString[76 + a_Ld.a_Ai[3]],
                        9,
                        v2 + 40,
                        0,
                        true,
                        true
                    );
                    int v15 = 78 + a_Ld.a_Ai[5];
                    this.a(v15, 146 + ((52 - this.c_AAi[v15][2]) >> 1), 54 + ((52 - this.c_AAi[v15][3]) >> 1));
                    this.a(
                        p1,
                        this.f_ALString[126] + this.f_ALString[169] + (a_Lm.a_Ab[5] & 0xff) * 100,
                        9,
                        v2 + 100 - 6,
                        0,
                        true,
                        true
                    );
                    this.a(p1, this.f_ALString[127] + this.f_ALString[169] + a_Ld.c, 9, v2 + 120 - 6, 0, true, true);
                    int[] v16 = new int[] { 9 + a.a_i(this.f_ALString[128] + this.f_ALString[168]), v2 + 160 + 1, 100, 16 };
                    this.a(
                        p1,
                        this.f_ALString[172] + this.f_ALString[24 + A_Ai[0]] + this.f_ALString[173],
                        9,
                        v2 + 140,
                        0,
                        true,
                        true
                    );
                    this.a(p1, this.f_ALString[128] + this.f_ALString[169], 9, v2 + 160, 0, true, true);

                    if (B_Ai[0] >= this.d_Ai.length - 1) {
                        p1.setColor(0xE50000);
                        this.a(p1, this.f_ALString[129], v16[0], v2 + 160, 0);
                        aH = 1;
                    } else {
                        int v21 = this.a_Lh.c_Ai[A_Ai[0]];
                        int v28 = aH == 0 ? v21 + aG : v21 + a_Ld.c;
                        int v32 = B_Ai[0];

                        if (v28 >= this.d_Ai[B_Ai[0]]) {
                            v28 = this.d_Ai[B_Ai[0]];
                            v32++;
                        }

                        this.a(p1, "" + v28, v16[0] + v16[2] + 18, v2 + 160, 0, true, true);
                        p1.fillRect(v16[0], v16[1] - 1, v16[2], v16[3]);
                        p1.setColor(0x000000);
                        p1.fillRect(v16[0] + 1, v16[1], v16[2] - 2, v16[3] - 2);
                        p1.setColor(0xE50000);
                        int v41 = v28 * (v16[2] - 2) / this.d_Ai[B_Ai[0]];
                        p1.fillRect(v16[0] + 1, v16[1], v41, v16[3] - 2);

                        if (v32 > B_Ai[0]) {
                            p1.setColor(0xFFFF00);
                            this.a(p1, this.f_ALString[130], v16[0], v2 + 180, 0);
                            this.a_La.b(
                                p1,
                                this.f_ALString[24 + A_Ai[0]] + this.f_ALString[166] + this.f_ALString[152],
                                0,
                                v2 + 200,
                                this.d_i,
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
                                    this.d_Ai[B_Ai[0]] - v28 + this.f_ALString[166] + this.f_ALString[131],
                                    v16[0],
                                    v2 + 180,
                                    1
                                );
                            }
                        }

                        if (aG < a_Ld.c) {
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

                    if (8 <= a_Ld.a_i && a_Ld.a_i < 11) {
                        v19 = a_Ld.a_i - 3 - 3 - 2;
                    }
                    String[][] v26 = new String[][] {
                        { this.f_ALString[149] },
                        { this.f_ALString[26 + v19] + this.f_ALString[166] + this.f_ALString[150] },
                        { this.f_ALString[151] },
                        { "N/A", "N/A", "N/A", "N/A" }
                    };
                    if (a_Ld.a_i >= 0) {
                        if (a_Ld.a_i < 3) {
                            v2 = this.a(p1, 7, false);
                            this.a(p1, this.f_ALString[132], 0, v2 - 5, 1, true, true);
                            this.a(
                                p1,
                                this.f_ALString[171] + this.f_ALString[12 + a_Ld.a_i] + this.f_ALString[171],
                                0,
                                v2 + 20 - 5,
                                1,
                                true,
                                true
                            );
                            this.a_La.b(p1, this.f_ALString[18 + a_Ld.a_i], 7, v2 + 80 + 2, this.d_i - 8, 4, 1, 0);
                            this.a(85 + a_Ld.a_i, (this.getWidth() - this.c_AAi[85 + a_Ld.a_i][2]) / 2, v2 + 32);
                            v18 = 7;
                        } else if (a_Ld.a_i < 6) {
                            v2 = this.a(p1, 7, false);
                            this.a(p1, this.f_ALString[133], 0, v2 - 5, 1, true, true);
                            this.a(
                                p1,
                                this.f_ALString[171] + this.f_ALString[15 + a_Ld.a_i - 3] + this.f_ALString[171],
                                0,
                                v2 + 20 - 5,
                                1,
                                true,
                                true
                            );
                            this.a_La.b(p1, this.f_ALString[21 + a_Ld.a_i - 3], 7, v2 + 80 + 2, this.d_i - 8, 4, 1, 0);
                            this.a(85 + a_Ld.a_i, (this.getWidth() - this.c_AAi[85 + a_Ld.a_i][2]) / 2, v2 + 32);
                            v18 = 7;
                        } else if (a_Ld.a_i >= 8) {
                            if (a_Ld.a_i < 11) {
                                v2 = this.a(p1, 8, false);
                                this.a(p1, this.f_ALString[134], 0, v2, 1, true, true);
                                this.a(
                                    p1,
                                    this.f_ALString[171] + this.f_ALString[26 + a_Ld.a_i - 3 - 3 - 2] + this.f_ALString[171],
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
                                this.a(p1, this.f_ALString[135], 0, v2, 1, true, true);
                                int v50 = (this.getWidth() - a.a_i("" + this.c_Ai[a_Ld.a_i - 3 - 3 - 2 - 3]) - this.c_AAi[17][2]) / 2;
                                this.a(
                                    p1,
                                    "" + this.c_Ai[a_Ld.a_i - 3 - 3 - 2 - 3],
                                    v50 + this.c_AAi[17][2],
                                    v2 + 20 + 8,
                                    0,
                                    true,
                                    true
                                );
                                this.a(17, v50 - 9, v2 + 20 + 6 + (18 - this.c_AAi[17][3]) / 2);
                                v17 = 2;
                                v18 = 3;
                            }
                        }

                        p1.drawLine(6, v2 + 20 * v18 + 8 + 18, this.getWidth() - 6, v2 + 20 * v18 + 8 + 18);
                        this.a_La.b(p1, v26[v17][0], 6, v2 + 20 * (v18 + 1) + 4 + 18, this.d_i - 10, 4, 1, 0);
                    }
                }

                p1.fillRect(9, 340, this.getWidth() - 18, 1);
                break;
            case 2:
                this.a(p1, 1);
                if (a_Lm.b[1] == null) {
                    break;
                }
                this.a(p1, new String[] { a_Lm.b[1] }, 144, 3, 8, 4);
                break;
            case 3:
                this.a(p1, -1, aI, false);

                if (s_i % 15 < 10) {
                    if (a_Lm.a_Ab[10] == 3) {
                        this.b(p1, this.f_ALString[136], 0, 184, 0);
                    } else {
                        this.b(p1, this.f_ALString[137], 0, 184, 0);
                    }
                }

                aH -= 5;
                if (aH > 0) {
                    break;
                }
                aH = 1;
                break;
            case 4:
                this.a(p1, aC, -1, !s_z);

                int[][] v22 = new int[][] { { 2, 183, 236, 38, 1 }, { 2, 225, 236, 38, 1 } };
                int v23 = 0;

                for (int v24 = 0; v24 < a_Lm.c.length; v24++) {
                    if (v24 == aC) {
                        int v43 = Math.abs(s_i % 14 - 7) * 32;
                        p1.setColor(0xff0000 | ((255 - v43) << 8) | (255 - v43));
                    } else {
                        p1.setColor(0xFFFFFF);
                    }

                    if (a_Lm.a_Ab[v24] != -1) {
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
                    if (a_Lm.a_Ab[v24] != -1) {
                        if (v24 == 1 && s_z) {
                            if (aC == 0) {
                                p1.setColor(0x606060);
                                String[] v57 = new String[] { this.f_ALString[138] };
                                if (v23 > 0) {
                                    a.a_i -= 2 * v23;
                                }
                                this.a_La.a(p1, 1, v47 + 6, this.d_i - 14, 1, v57, false, 4, 0);
                                v23++;
                            } else {
                                p1.setColor(0xE50000);

                                if (a_Lm.a_Ab[10] == 1) {
                                    String[] v58 = new String[] {
                                        "[scr]"
                                            + this.f_ALString[101]
                                            + this.f_ALString[166]
                                            + a_Lm.a_Ab[11]
                                            + this.f_ALString[166]
                                            + this.f_ALString[153]
                                    };
                                    if (v23 > 0) {
                                        a.a_i -= 2 * v23;
                                    }
                                    this.a_La.a(p1, 1, v47 + 6, this.d_i - 14, 1, v58, false, 4, 0);
                                    v23++;
                                } else if (a_Lm.a_Ab[10] == 2) {
                                    String[] v59 = new String[] {
                                        this.f_ALString[124]
                                            + this.f_ALString[166]
                                            + this.f_ALString[76 + a_Lm.a_Ab[11]]
                                            + this.f_ALString[166]
                                            + this.f_ALString[154]
                                    };
                                    if (v23 > 0) {
                                        a.a_i -= 2 * v23;
                                    }
                                    this.a_La.a(p1, 1, v47 + 6, this.d_i - 14, 1, v59, false, 4, 0);
                                    v23++;
                                }
                            }
                        } else {
                            String[] v56 = new String[] { "[scr]" + a_Lm.c[v24] };
                            if (v23 > 0) {
                                a.a_i -= 2 * v23;
                            }
                            this.a_La.a(p1, 1, v47 + 6, this.d_i - 14, 1, v56, false, 4, 0);
                            v23++;
                        }
                    }

                    if (v24 == 0) {
                        this.a(p1, this.f_ALString[139], 9, v47 - 28, 0, true, true);
                    }
                }
                break;
            case 5:
                String[][] v6 = new String[][] {
                    { this.f_ALString[206], this.f_ALString[207], "", this.f_ALString[208] },
                    { "", "", this.f_ALString[209], this.f_ALString[210] }
                };
                boolean v7 = true;

                for (int v8 = 0; v8 < 50; v8++) {
                    if (this.a_Lh.a_Ab[v8] != 2) {
                        v7 = false;
                    }
                }

                this.a(p1, 1);
                this.a(p1, v6[v7 ? 1 : 0], 150, 0, 1, true, 0);
                break;
            case 6:
                this.a(
                    p1,
                    new String[] { "[alt]" + this.f_ALString[101] + this.f_ALString[166] + (x_i + 1), "[scr]" + a_Lm.a_ALString[0] },
                    65,
                    17,
                    4,
                    false,
                    0
                );
                this.a(p1, this.f_ALString[155], 0, 144, 1, true, true);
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

        this.n(a_LGraphics3D);
        a_LGraphics3D.flush();
        if (aA != 0) {
            this.a(p1, v3[aA], 0);
        }
    }

    private void i(int p1, Displayable p2) {
        if (p1 == 6 && aA != 6) {
            this.b(6, 0, true);
            this.a_v(0, 9);
        }
    }

    private void b(int p1, int p2, boolean p3) {
        if (p1 == 8) {
            this.n_v();
        }
        aB = aA;
        aD = aC;
        aA = p1;
        aC = p2;
        if (p3) {
            this.c_v(0);
        }
    }

    private int m_i() {
        int v1 = -1;
        if (a_Lm.a_Ab[10] != 0 && this.a_Lh.c_Ab[x_i] == 0 && !this.f_z()) {
            v1 = x_i;
            this.a_Lh.c_Ab[x_i] = 1;
        }

        return v1;
    }

    private boolean f_z() {
        boolean v1 = false;
        if (a_Lm.a_Ab[10] != 0) {
            v1 = true;

            if (a_Lm.a_Ab[10] == 1) {
                if (this.a_Lh.a_Ab[a_Lm.a_Ab[11]] != 0 && this.a_Lh.a_Ab[a_Lm.a_Ab[11]] < 3) {
                    v1 = false;
                }
            } else if (a_Lm.a_Ab[10] == 2) {
                if (this.a_Lh.b_Ab[x_i] != -1 && a_Lm.a_Ab[11] >= this.a_Lh.b_Ab[x_i]) {
                    v1 = false;
                }
            } else if (a_Lm.a_Ab[10] == 3 && this.a_Lh.n[a_Lm.a_Ab[11]] >= 1) {
                this.a_Lh.n[a_Lm.a_Ab[11]] = 2;
                v1 = false;
            }
        }

        return v1;
    }

    private void aV() {
        M_Ai = new int[8];
        M_Ai[0] = 0;
        M_Ai[1] = 0;
        M_Ai[2] = 0;
        M_Ai[3] = 0;
        M_Ai[4] = 0;
        M_Ai[5] = 0;
        M_Ai[6] = 0;
        M_Ai[7] = 0;
        b_LString = "";
        aJ = 0;
        aK = 0;
        aL = 0;
        a_Lg.a(20060129);
        a_Lg.a(this.a_Lh.c_b & 0xff, "DMCData");
        this.c_v(6);
        this.a_v(1, 0);
    }

    private void aW() {
        M_Ai = null;
        c_z = false;
    }

    private void aX() {
        try {
            int v1 = a_Lj.a_i();
            a_Lj.b_i();
            if (a_Lg.a_i() != 0) {
                return;
            }

            switch (aJ) {
                case 0:
                    if ((v1 & 0x10000) != 0) {
                        if (!t_z) {
                            boolean v2 = false;
                            if (aL < 2) {
                                if (this.a_Lh.f[aL + 1] > 0) {
                                    v2 = true;
                                }
                            } else if (this.a_Lh.f[aL + 2] > 0) {
                                v2 = true;
                            }

                            if (v2 && this.a_Lh.g[this.n_i()] == 0) {
                                this.c_v(0);
                                M_Ai[0] = 0;
                                M_Ai[1] = 0;
                                M_Ai[2] = 0;
                                M_Ai[3] = 0;
                                M_Ai[4] = 0;
                                M_Ai[5] = 0;
                                M_Ai[6] = 0;
                                M_Ai[7] = 0;
                                this.a_Lh.g[this.n_i()] = 1;
                                this.F(this.n_i());

                                for (int v7 = 0; v7 < 100; v7++) {
                                    if (this.a_z(this.n_i(), false)) {
                                        aJ = 1;
                                        this.a_Lh.g[this.n_i()] = 0;
                                        break;
                                    }

                                    if (M_Ai[0] >= M_Ai[3] + 1) {
                                        aJ = 9;
                                        this.j_v();
                                        this.a_v(0, 0);
                                        break;
                                    }
                                }
                            }
                        } else if (this.a_Lh.j[aL] == 1) {
                            this.c_v(0);
                            aJ = 10;
                        }
                    } else if ((v1 & 0x4000) != 0) {
                        aL++;

                        if (!t_z) {
                            if (aL % 2 == 0) {
                                aL -= 2;
                            }
                        } else {
                            aL %= 5;
                        }
                    } else if ((v1 & 0x2000) != 0) {
                        if (!t_z) {
                            if (aL % 2 == 0) {
                                aL += 2;
                            }
                        } else if (aL % 5 == 0) {
                            aL += 5;
                        }

                        aL--;
                    } else if ((v1 & 0x8000) != 0) {
                        if (!t_z) {
                            aL += 2;

                            if (aL >= 4) {
                                aL = 0;
                                t_z = true;
                            } else {
                                aL %= 4;
                            }
                        } else {
                            aL = 0;
                            t_z = false;
                        }
                    } else if ((v1 & 0x1000) != 0) {
                        if (!t_z) {
                            aL -= 2;

                            if (aL < 0) {
                                aL = 0;
                                t_z = true;
                            }

                            aL += 4;
                            aL %= 4;
                        } else {
                            aL = 2;
                            t_z = false;
                        }
                    }
                    break;
                case 1:
                case 4:
                    if ((v1 & 0x10000) != 0) {
                        switch (aK) {
                            case 0:
                                aJ = 5;
                                this.j_v();
                                this.a_v(0, 0);
                                this.z(0);
                                for (int v3 = 0; v3 < 4; v3++) {
                                    k_Ab[v3] = -1;
                                }
                                this.u();
                                break;
                            case 1:
                                this.a_Lh.g[this.n_i()] = 0;
                                this.c_v(0);
                                if (aJ == 4) {
                                    this.c_v(6);
                                }
                                aJ = 0;
                                aK = 0;
                                this.a_v(1, 0);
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
                    a_Lg.a((this.a_Lh.c_b & 0xff) != 0 ? 1 : 0, "DMCData");

                    if (a_Lg.b("")) {
                        aJ = 6;
                        aK = 0;
                    } else {
                        a_Lg.a_z();

                        if (a_Lg.a_i() != 0) {
                            if (a_Lg.a_i() == 4 || a_Lg.a_i() == 7 || a_Lg.a_i() == 8) {
                                this.a_v(5, 0);
                            } else {
                                this.a_v(1, 0);
                            }
                        }
                    }
                    break;
                case 6:
                    c_z = false;
                    this.a_Lh.g[this.n_i()] = 1;

                    if (this.a_z(this.n_i(), true)) {
                        if (M_Ai[4] > 0) {
                            aJ = 2;
                        }
                    } else {
                        aJ = 9;
                        this.a_v(0, 0);
                    }
                    break;
                case 7:
                    if (c_z) {
                        c_z = false;
                    } else {
                        c_z = false;
                        this.a_Lh.g[this.n_i()] = 1;

                        if (this.a_z(this.n_i(), true)) {
                            if (M_Ai[4] > 0) {
                                aJ = 2;
                            }
                        } else {
                            M_Ai[5]++;
                            if (M_Ai[0] >= M_Ai[3] + 1) {
                                aJ = 9;
                            }
                        }
                    }
                    break;
                case 2:
                    if (this.e_i(this.n_i()) == -1) {
                        aJ = 4;
                        aK = 0;
                        this.a_v(0, 0);
                    } else {
                        aJ = 3;
                    }
                    break;
                case 3:
                    this.a_Lh.g[this.n_i()] = 0;

                    if (!this.e_z()) {
                        aJ = 4;
                        aK = 0;
                        this.a_v(0, 0);
                    } else if (a_Lg.a_i() != 0) {
                        if (a_Lg.a_i() == 4 || a_Lg.a_i() == 7 || a_Lg.a_i() == 8) {
                            this.a_v(5, 0);
                        } else {
                            this.a_v(1, 0);
                        }
                    } else {
                        M_Ai[0]++;
                        M_Ai[5]++;
                        aJ = 7;
                    }
                    break;
                case 8:
                    this.c_v(6);
                    this.a_v(1, 0);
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
                                this.c_v(0);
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
                    if (this.a_z(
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
                                this.c_v(0);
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
            DevilMayCry_J.a_LDevilMayCry_J.destroyApp(false);
            DevilMayCry_J.a_LDevilMayCry_J.notifyDestroyed();
        }

        if (p1 == 1) {
            if (a_Lg.a_i() != 0) {
                a_Lg.a_v();
                c_z = false;
                this.a_v(0, 0);
            } else if (aJ == 0) {
                this.j_v();
                this.a_v(2, true);
            } else {
                aJ = 0;
                aK = 0;
                this.c_v(0);
            }
        }
    }

    private int n_i() {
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

        if (a_Lc != null) {
            this.i_v();
            this.j_v();
        }

        this.a_v(5, 0);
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
            DevilMayCry_J.a_LDevilMayCry_J.destroyApp(false);
            DevilMayCry_J.a_LDevilMayCry_J.notifyDestroyed();
        }
    }

    private void bb() {
    }

    private void bc() {
        int v1 = a_Lj.a_i();
        a_Lj.b_i();

        if ((v1 & 0x10000) != 0) {
            this.a_v(9);
        } else if ((v1 & 0x4000) != 0) {
            this.a_Lh.c_b = (byte) (((this.a_Lh.c_b & 0xff) + 1) % 2);
        } else if ((v1 & 0x2000) != 0) {
            this.a_Lh.c_b = (byte) (((this.a_Lh.c_b & 0xff) - 1 + 2) % 2);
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
                    c_AAAi[v14][v17][v20] = Integer.parseInt(new String(v23));
                    v1 = v2;
                }
            }
        }
    }

    protected void keyPressed(int p1) {
        if (this.e_z) {
            if (p1 == Canvas.KEY_NUM8) {
                if (this.g_i != -3) {
                    this.aW = this.g_i;
                    this.g_i = -3;
                } else {
                    this.g_i = this.aW;
                }

                return;
            }

            if (this.g_i == -3) {
                this.D(p1);
                return;
            }
        }

        a_Lj.a_v(p1);
    }

    protected void keyReleased(int p1) {
        if (a_Lj != null) {
            a_Lj.b(p1);
        }
    }

    protected void hideNotify() {
        if (this.a_i() == 5 && (b_b == 5 || b_b == 0)) {
            c_b = b_b;
            b_b = 4;
            this.a_v(4, 0);
        }

        if (a_Lc != null) {
            this.k_v();
        }
    }

    protected void showNotify() {
        if (2 == this.a_i() || 10 == this.a_i() || 4 == this.a_i()) {
            this.c_v(6);
        } else if (3 == this.a_i()) {
            this.c_v(7);
        }
    }

    private void be() {
        this.f_ALString = new String[268];
        this.a(this.f_ALString, "all.txt", 5, 268);
        this.aL();
    }

    private final void a(String[] p1, String p2, int p3, int p4) {
        DataInputStream v5 = null;
        try {
            v5 = new DataInputStream(this.getClass().getResourceAsStream("/" + p2));
            for (int v10 = 0; v10 < p3; v10++) {
                v5.readUTF();
            }
            for (int v11 = 0; v11 < p4 * this.a_b; v11++) {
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
            for (int v5 = 0; v5 < 270 * this.a_b; v5++) {
                v1.readUTF();
            }

            for (int v6 = 0; v6 < 53; v6++) {
                this.c_AALString[v6][0] = v1.readUTF();
                this.c_AALString[v6][1] = v1.readUTF();
                this.c_AALString[v6][2] = v1.readUTF();
                this.c_AALString[v6][3] = v1.readUTF();
                this.c_AALString[v6][4] = v1.readUTF();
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
        this.b_ALString = new String[5];
        this.a_AALString = new String[5][6];

        try {
            v1 = new DataInputStream(this.getClass().getResourceAsStream("/boot.txt"));
            for (int v6 = 0; v6 < 5; v6++) {
                this.b_ALString[v6] = v1.readUTF();
            }

            for (int v7 = 0; v7 < 5; v7++) {
                for (int v8 = 0; v8 < 6; v8++) {
                    this.a_AALString[v7][v8] = v1.readUTF();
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

        this.g_b = this.a_b;
    }

    private static java.lang.RuntimeException $sf$rethrow0(java.lang.Throwable value) {
        if (value instanceof java.lang.Error) throw (java.lang.Error) value;
        return (java.lang.RuntimeException) value;
    }
}
