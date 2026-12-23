// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c4.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c4;

import android.util.SparseArray;
import ax.k3.g0;
import ax.k3.h0;
import ax.k3.m0;
import ax.k3.n;
import ax.k3.o;
import ax.k3.p;
import ax.k3.r;
import ax.m2.a0;
import ax.m2.t;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class e implements n {

    @Deprecated
    public static final r f0;
    private static final byte[] g0;
    private static final byte[] h0;
    private static final byte[] i0;
    private static final byte[] j0;
    private static final UUID k0;
    private static final Map l0;
    private long A;
    private boolean B;
    private long C;
    private long D;
    private long E;
    private t F;
    private t G;
    private boolean H;
    private boolean I;
    private int J;
    private long K;
    private long L;
    private int M;
    private int N;
    private int[] O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private boolean T;
    private long U;
    private int V;
    private int W;
    private int X;
    private boolean Y;
    private boolean Z;
    private final c a;
    private boolean a0;
    private final g b;
    private int b0;
    private final SparseArray c;
    private byte c0;
    private final boolean d;
    private boolean d0;
    private final boolean e;
    private p e0;
    private final q$a f;
    private final a0 g;
    private final a0 h;
    private final a0 i;
    private final a0 j;
    private final a0 k;
    private final a0 l;
    private final a0 m;
    private final a0 n;
    private final a0 o;
    private final a0 p;
    private ByteBuffer q;
    private long r;
    private long s;
    private long t;
    private long u;
    private long v;
    private boolean w;
    private e$c x;
    private boolean y;
    private int z;

    static {
        new d(0);
        e.f0 = new d(0);
        e.g0 = new byte[32];
        byte[] var4 = l0.x0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
        e.h0 = var4;
        e.i0 = new byte[32];
        e.j0 = new byte[38];
        new UUID(72057594037932032L, r3, -9223371306706625679L, r5);
        e.k0 = new UUID(72057594037932032L, r3, -9223371306706625679L, r5);
        new HashMap();
        Integer var11 = Integer.valueOf(0);
        Object var12 = new HashMap().put("htc_video_rotA-000", var11);
        Integer var13 = Integer.valueOf(90);
        Object var14 = new HashMap().put("htc_video_rotA-090", var13);
        Integer var15 = Integer.valueOf(180);
        Object var16 = new HashMap().put("htc_video_rotA-180", var15);
        Integer var17 = Integer.valueOf(270);
        Object var18 = new HashMap().put("htc_video_rotA-270", var17);
        Map var19 = DesugarCollections.unmodifiableMap(new HashMap());
        e.l0 = var19;
        return;
    }

    public e(c p0, int p1, q$a p2) {
        new Object();
        new Object().s = -1L;
        new Object().t = -9223372036854775807L;
        new Object().u = -9223372036854775807L;
        new Object().v = -9223372036854775807L;
        new Object().C = -1L;
        new Object().D = -1L;
        new Object().E = -9223372036854775807L;
        new Object().a = p0;
        new e$b(new Object(), 0);
        p0.b(new e$b(new Object(), 0));
        new Object().f = p2;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        new Object().d = 0;
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        new Object().e = 1;
        new g();
        new Object().b = new g();
        new SparseArray();
        new Object().c = new SparseArray();
        new a0(4);
        new Object().i = new a0(4);
        ByteBuffer var27 = ByteBuffer.allocate(4);
        ByteBuffer var28 = var27.putInt(-1);
        byte[] var29 = var28.array();
        new a0(var29);
        new Object().j = new a0(var29);
        new a0(4);
        new Object().k = new a0(4);
        new a0(g.a);
        new Object().g = new a0(g.a);
        new a0(4);
        new Object().h = new a0(4);
        new a0();
        new Object().l = new a0();
        new a0();
        new Object().m = new a0();
        new a0(8);
        new Object().n = new a0(8);
        new a0();
        new Object().o = new a0();
        new a0();
        new Object().p = new a0();
        new Object().O = new int[1];
        return;
    }

    public e(q$a p0, int p1) {
        new a();
        new e(new a(), p1, p0);
        return;
    }

    private static boolean B(String p0) {
        Class var1 = p0.getClass();
        int var2 = p0.hashCode();
        boolean var3 = p0.equals("A_OPUS");
        if (var3 != null && var3 != 0) {
            // jump to target [offset 4]
        }
        boolean var7 = var3.equals("A_FLAC");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        boolean var11 = var7.equals("A_EAC3");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 4]
        }
        boolean var15 = var11.equals("V_MPEG2");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 4]
        }
        boolean var19 = var15.equals("S_TEXT/UTF8");
        if (var19 != null && var19 != 0) {
            // jump to target [offset 4]
        }
        boolean var23 = var19.equals("S_TEXT/WEBVTT");
        if (var23 != null && var23 != 0) {
            // jump to target [offset 4]
        }
        boolean var27 = var23.equals("V_MPEGH/ISO/HEVC");
        if (var27 != null && var27 != 0) {
            // jump to target [offset 4]
        }
        boolean var31 = var27.equals("S_TEXT/SSA");
        if (var31 != null && var31 != 0) {
            // jump to target [offset 4]
        }
        boolean var35 = var31.equals("S_TEXT/ASS");
        if (var35 != null && var35 != 0) {
            // jump to target [offset 4]
        }
        boolean var39 = var35.equals("A_PCM/INT/LIT");
        if (var39 != null && var39 != 0) {
            // jump to target [offset 4]
        }
        boolean var43 = var39.equals("A_PCM/INT/BIG");
        if (var43 != null && var43 != 0) {
            // jump to target [offset 4]
        }
        boolean var47 = var43.equals("A_PCM/FLOAT/IEEE");
        if (var47 != null && var47 != 0) {
            // jump to target [offset 4]
        }
        boolean var51 = var47.equals("A_DTS/EXPRESS");
        if (var51 != null && var51 != 0) {
            // jump to target [offset 4]
        }
        boolean var55 = var51.equals("V_THEORA");
        if (var55 != null && var55 != 0) {
            // jump to target [offset 4]
        }
        boolean var59 = var55.equals("S_HDMV/PGS");
        if (var59 != null && var59 != 0) {
            // jump to target [offset 4]
        }
        boolean var63 = var59.equals("V_VP9");
        if (var63 != null && var63 != 0) {
            // jump to target [offset 4]
        }
        boolean var67 = var63.equals("V_VP8");
        if (var67 != null && var67 != 0) {
            // jump to target [offset 4]
        }
        boolean var71 = var67.equals("V_AV1");
        if (var71 != null && var71 != 0) {
            // jump to target [offset 4]
        }
        boolean var75 = var71.equals("A_DTS");
        if (var75 != null && var75 != 0) {
            // jump to target [offset 4]
        }
        boolean var79 = var75.equals("A_AC3");
        if (var79 != null && var79 != 0) {
            // jump to target [offset 4]
        }
        boolean var83 = var79.equals("A_AAC");
        if (var83 != null && var83 != 0) {
            // jump to target [offset 4]
        }
        boolean var87 = var83.equals("A_DTS/LOSSLESS");
        if (var87 != null && var87 != 0) {
            // jump to target [offset 4]
        }
        boolean var91 = var87.equals("S_VOBSUB");
        if (var91 != null && var91 != 0) {
            // jump to target [offset 4]
        }
        boolean var95 = var91.equals("V_MPEG4/ISO/AVC");
        if (var95 != null && var95 != 0) {
            // jump to target [offset 4]
        }
        boolean var99 = var95.equals("V_MPEG4/ISO/ASP");
        if (var99 != null && var99 != 0) {
            // jump to target [offset 4]
        }
        boolean var103 = var99.equals("S_DVBSUB");
        if (var103 != null && var103 != 0) {
            // jump to target [offset 4]
        }
        boolean var107 = var103.equals("V_MS/VFW/FOURCC");
        if (var107 != null && var107 != 0) {
            // jump to target [offset 3]
        }
        boolean var111 = var107.equals("A_MPEG/L3");
        if (var111 != null && var111 != 0) {
            // jump to target [offset 3]
        }
        boolean var115 = var111.equals("A_MPEG/L2");
        if (var115 != null && var115 != 0) {
            // jump to target [offset 3]
        }
        boolean var119 = var115.equals("A_VORBIS");
        if (var119 != null && var119 != 0) {
            // jump to target [offset 3]
        }
        // ... (36 additional opcodes)
    }

    private static n[] D() {
        new e(q$a.a, 2);
        array[idx] = new e(q$a.a, 2);
        return new n[1];
    }

    private boolean E(g0 p0, long p1) {
        if (this.B == null || this.B == 0) {
            // jump to target [offset 11]
        }
        this.D = p1;
        p0.a = this.C;
        this.B = 0;
        return 1;
        if (this.y == null || this.y == 0) {
            // jump to target [offset 15]
        }
        if (this.B == null || this.B == 0) {
            // jump to target [offset 7]
        }
        p0.a = this.D;
        this.D = -1L;
        return 1;
        return 0;
    }

    private void F(o p0, int p1) {
        int var1 = this.i.j();
        if (var1 < p1) {
            // jump to target [offset 3]
        }
        return;
        int var6 = this.i.b();
        if (var6 >= p1) {
            // jump to target [offset 17]
        }
        int var10 = this.i.b();
        int var11 = Math.max(var10, p1);
        this.i.d(var11);
        byte[] var13 = this.i.f();
        int var14 = this.i.j();
        int var15 = this.i.j();
        p0.readFully(var13, var14, var15);
        this.i.a0(p1);
        return;
    }

    private void G() {
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0;
        this.l.X(0);
        return;
    }

    private long H(long p0) {
        if (r4 == null || r4 == 0) {
            // jump to target [offset 10]
        }
        long var4 = l0.r1(p0, r1, this.t, r3, 1000L, r5);
        return var4;
        a0 var6 = a0.a("Can't scale timecode prior to timecodeScale being set.", 0);
        throw var6;
    }

    private static void I(String p0, long p1, byte[] p2) {
        Class var1 = p0.getClass();
        int var2 = p0.hashCode();
        boolean var3 = p0.equals("S_TEXT/UTF8");
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        boolean var7 = var3.equals("S_TEXT/WEBVTT");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        boolean var11 = var7.equals("S_TEXT/SSA");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        boolean var15 = var11.equals("S_TEXT/ASS");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        l.n();
        return;
        byte[] var21 = e.v(p1, r7, "%02d:%02d:%02d,%03d", 1000L, r4);
        byte[] var22 = e.v(19, r7, "%02d:%02d:%02d.%03d", 1000L, r4);
        byte[] var23 = e.v(25, r7, "%01d:%02d:%02d:%02d", 10000L, 1000L);
        System.arraycopy(var23, 0, p2, 21, r7);
        return;
    }

    private int L(o p0, e$c p1, int p2, boolean p3) {
        boolean var1 = "S_TEXT/UTF8".equals(p1.c);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        this.M(p0, e.g0, p2);
        int var6 = this.t();
        return var6;
        boolean var8 = "S_TEXT/ASS".equals(e.g0.c);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 652]
        }
        boolean var12 = "S_TEXT/SSA".equals(e.g0.c);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 4]
        }
        boolean var16 = "S_TEXT/WEBVTT".equals(e.g0.c);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 12]
        }
        this.M(var6, e.j0, p2);
        int var21 = this.t();
        return var21;
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 428]
        }
        if (e.j0.i == null || e.j0.i == 0) {
            // jump to target [offset 318]
        }
        this.R = this.R;
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 48]
        }
        byte[] var33 = this.i.f();
        var21.readFully(var33, 0, 1);
        this.V = this.V;
        byte[] var36 = this.i.f();
        if (var36[idx] == 128) {
            // jump to target [offset 15]
        }
        byte[] var40 = this.i.f();
        this.c0 = var40[idx];
        this.Z = 1;
        a0 var43 = a0.a("Extension bit is set in signal byte", 0);
        throw var43;
        if (r7 != 1) {
            // jump to target [offset 262]
        }
        if (this.c0 != 2) {
            // jump to target [offset 4]
        }
        this.R = this.R;
        if (this.d0 != null && this.d0 != 0) {
            // jump to target [offset 64]
        }
        byte[] var55 = this.n.f();
        var43.readFully(var55, 0, 8);
        this.V = this.V;
        this.d0 = 1;
        byte[] var59 = this.i.f();
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        array[idx] = 0;
        this.i.b0(0);
        e.j0.Z.f(this.i, 1, 1);
        this.W = this.W;
        this.n.b0(0);
        e.j0.Z.f(this.n, 8, 1);
        this.W = this.W;
        if (0 == null || 0 == 0) {
            // jump to target [offset 181]
        }
        if (this.a0 != null && this.a0 != 0) {
            // jump to target [offset 31]
        }
        byte[] var76 = this.i.f();
        var43.readFully(var76, 0, 1);
        this.V = this.V;
        this.i.b0(0);
        int var80 = this.i.M();
        this.b0 = var80;
        this.a0 = 1;
        this.i.X(this.b0);
        byte[] var84 = this.i.f();
        var43.readFully(var84, 0, this.b0);
        this.V = this.V;
        if (this.q == null || this.q == 0) {
            // jump to target [offset 8]
        }
        int var90 = this.q.capacity();
        if (var90 >= this.V) {
            // jump to target [offset 8]
        }
        ByteBuffer var94 = ByteBuffer.allocate(this.V);
        this.q = var94;
        Buffer var96 = this.q.position(0);
        ByteBuffer var97 = this.q.putShort(this.b0);
        if (0 >= this.b0) {
            // jump to target [offset 30]
        }
        int var101 = this.i.Q();
        if (r9 != null && r9 != 0) {
            // jump to target [offset 9]
        }
        ByteBuffer var105 = this.q.putShort(0);
        ByteBuffer var106 = this.q.putInt(0);
        if (var101 != 1) {
            // jump to target [offset 6]
        }
        ByteBuffer var110 = this.q.putInt(this.V);
        ByteBuffer var111 = this.q.putShort(this.V);
        ByteBuffer var112 = this.q.putInt(0);
        byte[] var113 = this.q.array();
        this.o.Z(var113, this.V);
        e.j0.Z.f(this.o, this.V, 1);
        this.W = this.W;
        if (0.j == null || 0.j == 0) {
            // jump to target [offset 8]
        }
        this.l.Z(0.j, var113);
        // ... (151 additional opcodes)
    }

    private void M(o p0, byte[] p1, int p2) {
        int var1 = this.m.b();
        if (var1 >= r0) {
            // jump to target [offset 12]
        }
        byte[] var5 = Arrays.copyOf(p1, var1);
        this.m.Y(var5);
        byte[] var7 = this.m.f();
        System.arraycopy(p1, 0, var7, 0, this.m);
        byte[] var9 = this.m.f();
        p0.readFully(var9, p1, p2);
        this.m.b0(0);
        this.m.a0(r0);
        return;
    }

    private int N(o p0, m0 p1, int p2) {
        int var1 = this.l.a();
        if (var1 <= 0) {
            // jump to target [offset 12]
        }
        int var5 = Math.min(p2, var1);
        p1.g(this.l, var5);
        return var5;
        int var8 = p1.e(var5, this.l, 0);
        return var8;
    }

    private void O(o p0, byte[] p1, int p2, int p3) {
        int var1 = this.l.a();
        int var2 = Math.min(p3, var1);
        p0.readFully(p1, r1, p3);
        if (var2 <= 0) {
            // jump to target [offset 7]
        }
        this.l.q(p1, p2, var2);
        return;
    }

    public static n[] e() {
        n[] var1 = e.D();
        return var1;
    }

    public static byte[] f() {
        return e.h0;
    }

    public static Map h() {
        return e.l0;
    }

    public static UUID i() {
        return e.k0;
    }

    private void l(int p0) {
        if (this.F == null || this.F == 0) {
            // jump to target [offset 7]
        }
        if (this.G == null || this.G == 0) {
            // jump to target [offset 3]
        }
        return;
        new StringBuilder("Element ");
        StringBuilder var9 = new StringBuilder("Element ").append(p0);
        StringBuilder var10 = new StringBuilder("Element ").append(" must be in a Cues");
        String var11 = new StringBuilder("Element ").toString();
        a0 var12 = a0.a(var11, 0);
        throw var12;
    }

    private void m(int p0) {
        if (this.x == null || this.x == 0) {
            // jump to target [offset 3]
        }
        return;
        new StringBuilder("Element ");
        StringBuilder var6 = new StringBuilder("Element ").append(p0);
        StringBuilder var7 = new StringBuilder("Element ").append(" must be in a TrackEntry");
        String var8 = new StringBuilder("Element ").toString();
        a0 var9 = a0.a(var8, 0);
        throw var9;
    }

    private void n() {
        Object var1 = a.i(this.e0);
        return;
    }

    private h0 p(t p0, t p1) {
        if (r4 == null || r4 == 0) {
            // jump to target [offset 157]
        }
        if (r4 == null || r4 == 0) {
            // jump to target [offset 146]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 144]
        }
        int var10 = p0.d();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 138]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 136]
        }
        int var17 = p1.d();
        int var18 = p0.d();
        if (var17 == var18) {
            // jump to target [offset 4]
        }
        int var22 = p0.d();
        if (0 >= var22) {
            // jump to target [offset 20]
        }
        long var26 = p0.c(0);
        array[idx] = var26;
        long var28 = p1.c(0);
        array[idx] = var28;
        if (0 >= p0) {
            // jump to target [offset 21]
        }
        array[idx] = p1;
        array[idx] = new long[var22][idx];
        if (p0 <= 0) {
            // jump to target [offset 13]
        }
        if (var22 <= 0) {
            // jump to target [offset 5]
        }
        array[idx] = var22;
        array[idx] = this.v;
        if (p0 >= p0) {
            // jump to target [offset 27]
        }
        s.h("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration");
        int[] var47 = Arrays.copyOf(new int[var22], p0);
        long[] var48 = Arrays.copyOf(new long[var22], p0);
        long[] var49 = Arrays.copyOf(new long[var22], p0);
        long[] var50 = Arrays.copyOf(new long[var22], p0);
        new g(var47, var48, var49, var50);
        return new g(var47, var48, var49, var50);
        new h0$b(this.v, var47);
        return new h0$b(this.v, var47);
    }

    private void q(e$c p0, long p1, int p2, int p3, int p4) {
        if (p0.V == null || p0.V == 0) {
            // jump to target [offset 21]
        }
        p0.V.c(p0.Z, p1, r4, p2, p3, p4, p0.k);
        boolean var5 = "S_TEXT/UTF8".equals(p0.V.c);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 32]
        }
        boolean var9 = "S_TEXT/ASS".equals(p0.V.c);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 22]
        }
        boolean var13 = "S_TEXT/SSA".equals(p0.V.c);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 12]
        }
        boolean var17 = "S_TEXT/WEBVTT".equals(p0.V.c);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 30]
        }
        if (this.N <= 1) {
            // jump to target [offset 8]
        }
        s.h("MatroskaExtractor", "Skipping subtitle sample in laced block.");
        if ("Skipping subtitle sample in laced block." != null && "Skipping subtitle sample in laced block." != 0) {
            // jump to target [offset 10]
        }
        s.h("MatroskaExtractor", "Skipping subtitle sample with no duration.");
        byte[] var29 = this.m.f();
        e.I(p0.V.c, this.L, p2, var29);
        int var31 = this.m.g();
        int var32 = this.m.j();
        if (var31 >= var32) {
            // jump to target [offset 21]
        }
        byte[] var36 = this.m.f();
        if (var36[idx] != null && var36[idx] != 0) {
            // jump to target [offset 8]
        }
        this.m.a0(var31);
        int var41 = this.m.j();
        p0.V.Z.g(this.m, var41);
        int var43 = this.m.j();
        if (268435456 == null || 268435456 == 0) {
            // jump to target [offset 26]
        }
        if (this.N <= 1) {
            // jump to target [offset 7]
        }
        this.p.X(0);
        int var51 = this.p.j();
        p0.V.Z.f(this.p, var51, 2);
        p0.V.Z.d(p1, r12, p2, var43, p4, p0.V.k);
        this.I = 1;
        return;
    }

    private static int[] s(int[] p0, int p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 5]
        }
        return new int[p1];
        if (r0 < p1) {
            // jump to target [offset 3]
        }
        return new int[p1];
        int var9 = Math.max(new int[p1], p1);
        return new int[var9];
    }

    private int t() {
        this.G();
        return this.W;
    }

    private static byte[] v(long p0, String p1, long p2) {
        if (r4 == null || r4 == 0) {
            // jump to target [offset 4]
        }
        a.a(0);
        Integer var5 = Integer.valueOf(r5);
        Integer var6 = Integer.valueOf(r4);
        Integer var7 = Integer.valueOf(r7);
        Integer var8 = Integer.valueOf(r11);
        array[idx] = var5;
        array[idx] = var6;
        array[idx] = var7;
        array[idx] = var8;
        String var13 = String.format(Locale.US, p1, new Object[4]);
        byte[] var14 = l0.x0(var13);
        return var14;
    }

    public void A(int p0, long p1) {
        if (p0 == 20529) {
            // jump to target [offset 545]
        }
        if (p0 == 20530) {
            // jump to target [offset 512]
        }
        e$c var7 = this.w(p0);
        var7.E = r11;
        return;
        e$c var10 = this.w(var7);
        var10.D = r11;
        return;
        this.m(var10);
        this.x.z = 1;
        int var15 = g.k(this.x);
        if (var15 == -1) {
            // jump to target [offset 502]
        }
        this.x.A = var15;
        return;
        this.m(var15);
        int var22 = g.l(var15);
        if (var22 == -1) {
            // jump to target [offset 487]
        }
        this.x.B = var22;
        return;
        this.m(var22);
        if (var22 == 1) {
            // jump to target [offset 11]
        }
        if (var22 == 2) {
            // jump to target [offset 4]
        }
        this.x.C = 1;
        return;
        this.x.C = 2;
        return;
        this.t = this.x;
        return;
        e$c var41 = this.w(this.x);
        var41.f = r11;
        return;
        this.m(var41);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 25]
        }
        if (var41 == 1) {
            // jump to target [offset 18]
        }
        if (var41 == 2) {
            // jump to target [offset 11]
        }
        if (var41 == 3) {
            // jump to target [offset 4]
        }
        this.x.t = 3;
        return;
        this.x.t = 2;
        return;
        this.x.t = 1;
        return;
        this.x.t = -1;
        return;
        this.U = this.x;
        return;
        e$c var67 = this.w(this.x);
        var67.R = r11;
        return;
        e$c var70 = this.w(var67);
        var70.U = this.x;
        return;
        e$c var73 = this.w(var70);
        var73.T = this.x;
        return;
        e$c var76 = this.w(var73);
        var76.g = r11;
        return;
        this.m(var76);
        this.x.z = 1;
        this.x.p = r11;
        return;
        e$c var83 = this.w(this.x);
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        var83.W = 1;
        return;
        e$c var89 = this.w(var83);
        var89.r = r11;
        return;
        e$c var92 = this.w(var89);
        var92.s = r11;
        return;
        e$c var95 = this.w(var92);
        var95.q = r11;
        return;
        this.m(var95);
        if (r11 == null || r11 == 0) {
            // jump to target [offset 27]
        }
        if (r11 == 1) {
            // jump to target [offset 20]
        }
        if (r11 == 3) {
            // jump to target [offset 13]
        }
        if (r11 == 15) {
            // jump to target [offset 4]
        }
        this.x.y = 3;
        return;
        this.x.y = 1;
        return;
        this.x.y = 2;
        return;
        this.x.y = 1;
        return;
        this.A = this.x;
        return;
        // ... (163 additional opcodes)
    }

    public boolean C(int p0) {
        if (p0 == 357149030) {
            // jump to target [offset 20]
        }
        if (p0 == 524531317) {
            // jump to target [offset 15]
        }
        if (p0 == 475249515) {
            // jump to target [offset 10]
        }
        if (p0 != 374648427) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public void J(int p0, long p1, long p2) {
        this.n();
        if (p0 == 160) {
            // jump to target [offset 147]
        }
        if (p0 == 174) {
            // jump to target [offset 131]
        }
        if (p0 == 187) {
            // jump to target [offset 124]
        }
        if (p0 == 19899) {
            // jump to target [offset 112]
        }
        if (p0 == 20533) {
            // jump to target [offset 100]
        }
        if (p0 == 21968) {
            // jump to target [offset 89]
        }
        if (p0 == 408125543) {
            // jump to target [offset 60]
        }
        if (p0 == 475249515) {
            // jump to target [offset 40]
        }
        if (p0 == 524531317) {
            // jump to target [offset 3]
        }
        if (this.y != null && this.y != 0) {
            // jump to target [offset 29]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 11]
        }
        if (r8 == null || r8 == 0) {
            // jump to target [offset 5]
        }
        this.B = 1;
        return;
        new h0$b(this.v, p2);
        this.e0.h(new h0$b(this.v, p2));
        this.y = 1;
        return;
        new t();
        this.F = new t();
        new t();
        this.G = new t();
        return;
        if (new t() == null || new t() == 0) {
            // jump to target [offset 15]
        }
        if (new t() != null && new t() != 0) {
            // jump to target [offset 3]
        }
        a0 var55 = a0.a("Multiple Segment elements not supported", 0);
        throw var55;
        this.s = 0;
        this.r = p2;
        return;
        e$c var60 = this.w(var55);
        var60.z = this.s;
        return;
        e$c var63 = this.w(var60);
        var63.i = this.s;
        return;
        this.z = -1;
        this.A = -1L;
        return;
        this.H = -1L;
        return;
        new e$c();
        this.x = new e$c();
        new e$c().a = this.w;
        return;
        this.T = -1L;
        this.U = 0L;
        return;
    }

    public void K(int p0, String p1) {
        if (p0 == 134) {
            // jump to target [offset 80]
        }
        if (p0 == 17026) {
            // jump to target [offset 27]
        }
        if (p0 == 21358) {
            // jump to target [offset 16]
        }
        if (p0 == 2274716) {
            // jump to target [offset 3]
        }
        return;
        e$c var14 = this.w(p0);
        String var15 = e$c.d(var14, p1);
        return;
        e$c var17 = this.w(var14);
        var17.b = p1;
        return;
        boolean var20 = "webm".equals(p1);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 36]
        }
        boolean var24 = "matroska".equals(p1);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 3]
        }
        new StringBuilder("DocType ");
        StringBuilder var29 = new StringBuilder("DocType ").append(p1);
        StringBuilder var30 = new StringBuilder("DocType ").append(" not supported");
        String var31 = new StringBuilder("DocType ").toString();
        a0 var32 = a0.a(var31, 0);
        throw var32;
        boolean var34 = Objects.equals(0, var32);
        this.w = var34;
        return;
        e$c var37 = this.w(var34);
        var37.c = 0;
        return;
    }

    public void a(long p0, long p1) {
        this.E = -9223372036854775807L;
        this.J = 0;
        this.a.reset();
        this.b.e();
        this.G();
        int var6 = this.c.size();
        if (0 >= var6) {
            // jump to target [offset 16]
        }
        Object var10 = this.c.valueAt(0);
        var10.n();
        return;
    }

    public final void b(p p0) {
        if (this.e == null || this.e == 0) {
            // jump to target [offset 10]
        }
        new r(p0, this.f);
        this.e0 = new r(p0, this.f);
        return;
    }

    public final void c() {
        return;
    }

    public final n d() {
        return this;
    }

    public final boolean g(o p0) {
        new f();
        boolean var2 = new f().b(p0);
        return var2;
    }

    public final int j(o p0, g0 p1) {
        this.I = 0;
        if (1 == null || 1 == 0) {
            // jump to target [offset 25]
        }
        if (this.I != null && this.I != 0) {
            // jump to target [offset 21]
        }
        boolean var8 = this.a.a(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset -12]
        }
        long var12 = p0.getPosition();
        boolean var13 = this.E(p1, var12, r4);
        if (var13 == null || var13 == 0) {
            // jump to target [offset -22]
        }
        return 1;
        if (var8 != null && var8 != 0) {
            // jump to target [offset 29]
        }
        int var21 = this.c.size();
        if (0 >= var21) {
            // jump to target [offset 19]
        }
        Object var25 = this.c.valueAt(0);
        e$c.a(var25);
        var25.j();
        return -1;
        return 0;
    }

    public final List k() {
        x var1 = x.z();
        return var1;
    }

    public void o(int p0, int p1, o p2) {
        if (p0 == 161) {
            // jump to target [offset 172]
        }
        if (p0 == 163) {
            // jump to target [offset 170]
        }
        if (p0 == 165) {
            // jump to target [offset 144]
        }
        if (p0 == 16877) {
            // jump to target [offset 132]
        }
        if (p0 == 16981) {
            // jump to target [offset 115]
        }
        if (p0 == 18402) {
            // jump to target [offset 94]
        }
        if (p0 == 21419) {
            // jump to target [offset 55]
        }
        if (p0 == 25506) {
            // jump to target [offset 38]
        }
        if (p0 != 30322) {
            // jump to target [offset 15]
        }
        this.m(p0);
        this.x.x = new byte[p1];
        p2.readFully(new byte[p1], 0, p1);
        return;
        new StringBuilder("Unexpected id: ");
        StringBuilder var33 = new StringBuilder("Unexpected id: ").append(this.x);
        String var34 = new StringBuilder("Unexpected id: ").toString();
        a0 var35 = a0.a(var34, 0);
        throw var35;
        this.m(p0);
        this.x.l = new byte[new StringBuilder("Unexpected id: ")];
        p2.readFully(new byte[new StringBuilder("Unexpected id: ")], 0, new StringBuilder("Unexpected id: "));
        return;
        byte[] var41 = this.k.f();
        Arrays.fill(var41, 0);
        byte[] var43 = this.k.f();
        p2.readFully(var43, new byte[new StringBuilder("Unexpected id: ")], new StringBuilder("Unexpected id: "));
        this.k.b0(0);
        long var46 = this.k.O();
        this.z = new StringBuilder("Unexpected id: ");
        return;
        p2.readFully(new byte[new StringBuilder("Unexpected id: ")], 0, new StringBuilder("Unexpected id: "));
        e$c var50 = this.w(p0);
        new m0$a(1, new byte[new StringBuilder("Unexpected id: ")], 0, 0);
        var50.k = new m0$a(1, new byte[new StringBuilder("Unexpected id: ")], 0, 0);
        return;
        this.m(p0);
        this.x.j = new byte[new m0$a(1, new byte[new StringBuilder("Unexpected id: ")], 0, 0)];
        p2.readFully(new byte[new m0$a(1, new byte[new StringBuilder("Unexpected id: ")], 0, 0)], 0, new m0$a(1, new byte[new StringBuilder("Unexpected id: ")], 0, 0));
        return;
        e$c var58 = this.w(p0);
        this.y(var58, p2, new m0$a(1, new byte[new StringBuilder("Unexpected id: ")], 0, 0));
        return;
        if (this.J == 2) {
            // jump to target [offset 4]
        }
        Object var64 = this.c.get(this.P);
        this.z(var64, this.S, p2, new m0$a(1, new byte[new StringBuilder("Unexpected id: ")], 0, 0));
        return;
        if (this.J != null && this.J != 0) {
            // jump to target [offset 33]
        }
        long var70 = this.b.d(p2, 0, 1, 8);
        this.P = this.b;
        int var72 = this.b.b();
        this.Q = var72;
        this.L = -9223372036854775807L;
        this.J = 1;
        this.i.X(0);
        Object var77 = this.c.get(this.P);
        if (var77 != null && var77 != 0) {
            // jump to target [offset 12]
        }
        p2.k(this.Q);
        this.J = 0;
        return;
        e$c.a(var77);
        if (this.J != 1) {
            // jump to target [offset 424]
        }
        this.F(p2, 3);
        byte[] var89 = this.i.f();
        if (var89[idx] != null && var89[idx] != 0) {
            // jump to target [offset 26]
        }
        this.N = 1;
        int[] var94 = e.s(this.O, 1);
        this.O = var94;
        array[idx] = new m0$a(1, new byte[new StringBuilder("Unexpected id: ")], 0, 0);
        this.F(p2, 4);
        byte[] var98 = this.i.f();
        this.N = var98[idx];
        int[] var100 = e.s(this.O, var98[idx]);
        this.O = var100;
        if (this.Q != 2) {
            // jump to target [offset 14]
        }
        Arrays.fill(var100, 0, this.N, new m0$a(1, new byte[new StringBuilder("Unexpected id: ")], 0, 0));
        if (this.Q != 1) {
            // jump to target [offset 60]
        }
        if (0 >= var98[idx]) {
            // jump to target [offset 35]
        }
        array[idx] = 0;
        this.F(p2, this.O);
        byte[] var114 = this.i.f();
        array[idx] = this.O[idx];
        if (var114[idx] == 255) {
            // jump to target [offset 8]
        }
        array[idx] = new m0$a(1, new byte[new StringBuilder("Unexpected id: ")], 0, 0);
        if (var114[idx] != 0) {
            // jump to target [offset 258]
        }
        // ... (206 additional opcodes)
    }

    public void r(int p0) {
        this.n();
        if (p0 == 160) {
            // jump to target [offset 247]
        }
        if (p0 == 174) {
            // jump to target [offset 200]
        }
        if (p0 == 19899) {
            // jump to target [offset 168]
        }
        if (p0 == 25152) {
            // jump to target [offset 116]
        }
        if (p0 == 28032) {
            // jump to target [offset 90]
        }
        if (p0 == 357149030) {
            // jump to target [offset 56]
        }
        if (p0 == 374648427) {
            // jump to target [offset 30]
        }
        if (p0 == 475249515) {
            // jump to target [offset 4]
        }
        if (this.y != null && this.y != 0) {
            // jump to target [offset 17]
        }
        h0 var29 = this.p(this.F, this.G);
        this.e0.h(var29);
        this.y = 1;
        this.F = 0;
        this.G = 0;
        return;
        int var35 = this.c.size();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 8]
        }
        this.e0.o();
        return;
        a0 var41 = a0.a("No valid tracks were found", 0);
        throw var41;
        if (var41 != null && var41 != 0) {
            // jump to target [offset 7]
        }
        this.t = 1000000L;
        if (var41 == null || var41 == 0) {
            // jump to target [offset 150]
        }
        long var50 = this.H(this.u, this.G);
        this.v = var50;
        return;
        this.m(var41);
        if (this.x.i == null || this.x.i == 0) {
            // jump to target [offset 134]
        }
        if (this.x.j != null && this.x.j != 0) {
            // jump to target [offset 4]
        }
        a0 var60 = a0.a("Combining encryption and compression is not supported", -9223372036854775807L);
        throw var60;
        this.m(var60);
        if (this.x.i == null || this.x.i == 0) {
            // jump to target [offset 112]
        }
        if (this.x.k == null || this.x.k == 0) {
            // jump to target [offset 29]
        }
        new k$b(f.a, "video/webm", this.x.k.b);
        array[idx] = new k$b(f.a, "video/webm", this.x.k.b);
        new k(new k$b[1]);
        this.x.m = new k(new k$b[1]);
        return;
        a0 var74 = a0.a("Encrypted Track found but ContentEncKeyID was not found", new k$b(f.a, "video/webm", this.x.k.b));
        throw var74;
        if (this.z == -1) {
            // jump to target [offset 15]
        }
        if ("video/webm" == null || "video/webm" == 0) {
            // jump to target [offset 7]
        }
        if (this.z != new k$b[1]) {
            // jump to target [offset 59]
        }
        this.C = this.A;
        return;
        a0 var87 = a0.a("Mandatory element SeekID or SeekPosition not found", new k$b(f.a, "video/webm", this.x.k.b));
        throw var87;
        Object var89 = a.i(this.x);
        if (var89.c == null || var89.c == 0) {
            // jump to target [offset 25]
        }
        boolean var93 = e.B(var89.c);
        if (var93 == null || var93 == 0) {
            // jump to target [offset 16]
        }
        var89.i(this.e0, var89.d);
        this.c.put(var89.d, var89);
        this.x = new k$b(f.a, "video/webm", this.x.k.b);
        return;
        a0 var101 = a0.a("CodecId is missing in TrackEntry element", new k$b(f.a, "video/webm", this.x.k.b));
        throw var101;
        if (this.J == 2) {
            // jump to target [offset 3]
        }
        return;
        Object var107 = this.c.get(this.P);
        e$c.a(var107);
        if (var107 <= 0) {
            // jump to target [offset 39]
        }
        boolean var112 = "A_OPUS".equals(var107.c);
        if (var112 == null || var112 == 0) {
            // jump to target [offset 29]
        }
        ByteBuffer var116 = ByteBuffer.allocate(8);
        ByteBuffer var117 = var116.order(ByteOrder.LITTLE_ENDIAN);
        ByteBuffer var118 = var117.putLong(this.U, this.x.k.b);
        byte[] var119 = var118.array();
        this.p.Y(var119);
        // ... (34 additional opcodes)
    }

    public void u(int p0, double p1) {
        if (p0 == 181) {
            // jump to target [offset 121]
        }
        if (p0 == 17545) {
            // jump to target [offset 113]
        }
        return;
        e$c var8 = this.w(p0);
        var8.w = p1;
        return;
        e$c var11 = this.w(var8);
        var11.v = p1;
        return;
        e$c var14 = this.w(var11);
        var14.u = p1;
        return;
        e$c var17 = this.w(var14);
        var17.O = p1;
        return;
        e$c var20 = this.w(var17);
        var20.N = p1;
        return;
        e$c var23 = this.w(var20);
        var23.M = p1;
        return;
        e$c var26 = this.w(var23);
        var26.L = p1;
        return;
        e$c var29 = this.w(var26);
        var29.K = p1;
        return;
        e$c var32 = this.w(var29);
        var32.J = p1;
        return;
        e$c var35 = this.w(var32);
        var35.I = p1;
        return;
        e$c var38 = this.w(var35);
        var38.H = p1;
        return;
        e$c var41 = this.w(var38);
        var41.G = p1;
        return;
        e$c var44 = this.w(var41);
        var44.F = p1;
        return;
        this.u = var44;
        return;
        e$c var49 = this.w(var44);
        var49.S = p1;
        return;
    }

    public e$c w(int p0) {
        this.m(p0);
        return this.x;
    }

    public int x(int p0) {
        return 0;
        return 5;
        return 4;
        return 1;
        return 3;
        return 2;
    }

    public void y(e$c p0, o p1, int p2) {
        int var1 = e$c.b(p0);
        if (var1 == 1685485123) {
            // jump to target [offset 16]
        }
        int var5 = e$c.b(p0);
        if (var5 != 1685480259) {
            // jump to target [offset 3]
        }
        p1.k(p2);
        return;
        p0.P = new byte[p2];
        p1.readFully(new byte[p2], 0, p2);
        return;
    }

    public void z(e$c p0, int p1, o p2, int p3) {
        if (p1 != 4) {
            // jump to target [offset 28]
        }
        boolean var4 = "V_VP9".equals(p0.c);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 18]
        }
        this.p.X(p3);
        byte[] var9 = this.p.f();
        p2.readFully(var9, 0, p3);
        return;
        p2.k(p3);
        return;
    }
}
