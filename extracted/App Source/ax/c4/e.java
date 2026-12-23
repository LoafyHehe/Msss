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
        d var1 = new d(0);
        e.f0 = var1;
        e.g0 = new byte[32];
        byte[] var2 = l0.x0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
        e.h0 = var2;
        e.i0 = new byte[32];
        e.j0 = new byte[38];
        UUID var3 = new UUID(72057594037932032L, -9223371306706625679L);
        e.k0 = var3;
        HashMap var4 = new HashMap();
        Integer var5 = Integer.valueOf(0);
        Object var6 = var4.put("htc_video_rotA-000", var5);
        Integer var7 = Integer.valueOf(90);
        Object var8 = var4.put("htc_video_rotA-090", var7);
        Integer var9 = Integer.valueOf(180);
        Object var10 = var4.put("htc_video_rotA-180", var9);
        Integer var11 = Integer.valueOf(270);
        Object var12 = var4.put("htc_video_rotA-270", var11);
        Map var13 = DesugarCollections.unmodifiableMap(var4);
        e.l0 = var13;
        return;
    }

    public e(c p0, int p1, q$a p2) {
        super();
        this.s = -1L;
        this.t = -9223372036854775807L;
        this.u = -9223372036854775807L;
        this.v = -9223372036854775807L;
        this.C = -1L;
        this.D = -1L;
        this.E = -9223372036854775807L;
        this.a = p0;
        e$b var1 = new e$b(this, null);
        p0.b(var1);
        this.f = p2;
        if ((p1 & 1) != 0) {
        }
        this.d = false;
        if ((p1 & 2) == 0) {
        }
        this.e = true;
        g var2 = new g();
        this.b = var2;
        SparseArray var3 = new SparseArray();
        this.c = var3;
        a0 var4 = new a0(4);
        this.i = var4;
        ByteBuffer var5 = ByteBuffer.allocate(4);
        ByteBuffer var6 = var5.putInt(-1);
        byte[] var7 = var6.array();
        a0 var8 = new a0(var7);
        this.j = var8;
        a0 var9 = new a0(4);
        this.k = var9;
        a0 var10 = new a0(g.a);
        this.g = var10;
        a0 var11 = new a0(4);
        this.h = var11;
        a0 var12 = new a0();
        this.l = var12;
        a0 var13 = new a0();
        this.m = var13;
        a0 var14 = new a0(8);
        this.n = var14;
        a0 var15 = new a0();
        this.o = var15;
        a0 var16 = new a0();
        this.p = var16;
        this.O = new int[1];
        return;
    }

    public e(q$a p0, int p1) {
        a var1 = new a();
        this(var1, p1, p0);
        return;
    }

    private static boolean B(String p0) {
        Class var1 = p0.getClass();
        int var2 = p0.hashCode();
        switch (var2) { /* cases omitted */ }
        boolean var3 = p0.equals("A_OPUS");
        if (var3) {
            boolean var4 = var3.equals("A_FLAC");
            if (var4) {
                boolean var5 = var4.equals("A_EAC3");
                if (var5) {
                    boolean var6 = var5.equals("V_MPEG2");
                    if (var6) {
                        boolean var7 = var6.equals("S_TEXT/UTF8");
                        if (var7) {
                            boolean var8 = var7.equals("S_TEXT/WEBVTT");
                            if (var8) {
                                boolean var9 = var8.equals("V_MPEGH/ISO/HEVC");
                                if (var9) { break; }
                                boolean var10 = var9.equals("S_TEXT/SSA");
                                if (var10) { break; }
                                boolean var11 = var10.equals("S_TEXT/ASS");
                                if (var11) { break; }
                                boolean var12 = var11.equals("A_PCM/INT/LIT");
                                if (var12) { break; }
                                boolean var13 = var12.equals("A_PCM/INT/BIG");
                                if (var13) { break; }
                                boolean var14 = var13.equals("A_PCM/FLOAT/IEEE");
                                if (var14) { break; }
                                boolean var15 = var14.equals("A_DTS/EXPRESS");
                                if (var15) { break; }
                                boolean var16 = var15.equals("V_THEORA");
                                if (var16) { break; }
                                boolean var17 = var16.equals("S_HDMV/PGS");
                                if (var17) { break; }
                                boolean var18 = var17.equals("V_VP9");
                                if (var18) { break; }
                                boolean var19 = var18.equals("V_VP8");
                                if (var19) { break; }
                                boolean var20 = var19.equals("V_AV1");
                                if (var20) { break; }
                                boolean var21 = var20.equals("A_DTS");
                                if (var21) { break; }
                                boolean var22 = var21.equals("A_AC3");
                                if (var22) { break; }
                                boolean var23 = var22.equals("A_AAC");
                                if (var23) { break; }
                                boolean var24 = var23.equals("A_DTS/LOSSLESS");
                                if (var24) { break; }
                                boolean var25 = var24.equals("S_VOBSUB");
                                if (var25) { break; }
                                boolean var26 = var25.equals("V_MPEG4/ISO/AVC");
                                if (var26) { break; }
                                boolean var27 = var26.equals("V_MPEG4/ISO/ASP");
                                if (var27) { break; }
                                boolean var28 = var27.equals("S_DVBSUB");
                                if (var28) { break; }
                                boolean var29 = var28.equals("V_MS/VFW/FOURCC");
                                if (var29) { break; }
                                boolean var30 = var29.equals("A_MPEG/L3");
                                if (var30) { break; }
                                boolean var31 = var30.equals("A_MPEG/L2");
                                if (var31) { break; }
                                boolean var32 = var31.equals("A_VORBIS");
                                if (var32) { break; }
                                boolean var33 = var32.equals("A_TRUEHD");
                                if (var33) { break; }
                                boolean var34 = var33.equals("A_MS/ACM");
                                if (var34) { break; }
                                boolean var35 = var34.equals("V_MPEG4/ISO/SP");
                                if (var35) { break; }
                                boolean var36 = var35.equals("V_MPEG4/ISO/AP");
                                if (var36) { break; }
                            }
                        }
                    }
                }
            }
        }
        switch (0) { /* cases omitted */ }
        return false;
        return true;
    }

    private static n[] D() {
        e var1 = new e(q$a.a, 2);
        new n[1][0] = var1;
        return new n[1];
    }

    private boolean E(g0 p0, long p1) {
        if (this.B) {
            this.D = p1;
            p0.a = this.C;
            this.B = false;
            return true;
        }
        if (this.y) {
            if (Long.compare(this.D, -1L) != 0) {
                p0.a = this.D;
                this.D = -1L;
                return true;
            }
        }
        return false;
    }

    private void F(o p0, int p1) {
        int var1 = this.i.j();
        if (var1 >= p1) {
            return;
        }
        int var2 = this.i.b();
        if (var2 < p1) {
            int var3 = this.i.b();
            int var4 = Math.max((var3 * 2), p1);
            this.i.d(var4);
        }
        byte[] var5 = this.i.f();
        int var6 = this.i.j();
        int var7 = this.i.j();
        p0.readFully(var5, var6, (p1 - var7));
        this.i.a0(p1);
        return;
    }

    private void G() {
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = false;
        this.Z = false;
        this.a0 = false;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = false;
        this.l.X(0);
        return;
    }

    private long H(long p0) {
        if (Long.compare(this.t, -9223372036854775807L) != 0) {
            long var1 = l0.r1(p0, this.t, 1000L);
            return var1;
        }
        a0 var2 = a0.a("Can't scale timecode prior to timecodeScale being set.", null);
        throw var2;
    }

    private static void I(String p0, long p1, byte[] p2) {
        Class var1 = p0.getClass();
        int var2 = p0.hashCode();
        switch (var2) { /* cases omitted */ }
        boolean var3 = p0.equals("S_TEXT/UTF8");
        if (var3) {
            boolean var4 = var3.equals("S_TEXT/WEBVTT");
            if (var4) {
                boolean var5 = var4.equals("S_TEXT/SSA");
                if (var5) {
                    boolean var6 = var5.equals("S_TEXT/ASS");
                    if (var6) {
                    }
                }
            }
        }
        switch (0) { /* cases omitted */ }
        l.n();
        return;
        byte[] var7 = e.v(p1, "%02d:%02d:%02d,%03d", 1000L);
        byte[] var8 = e.v(19, "%02d:%02d:%02d.%03d", 1000L);
        byte[] var9 = e.v(25, "%01d:%02d:%02d:%02d", 10000L);
        System.arraycopy(var7, 0, p2, 19, var7.length);
        return;
    }

    private int L(o p0, e$c p1, int p2, boolean p3) {
        boolean var1 = "S_TEXT/UTF8".equals(p1.c);
        if (var1) {
            this.M(p0, e.g0, p2);
            int var2 = this.t();
            return var2;
        }
        boolean var3 = "S_TEXT/ASS".equals(p1.c);
        if (!var3) {
            boolean var4 = "S_TEXT/SSA".equals(p1.c);
            if (!(var4)) {
                boolean var5 = "S_TEXT/WEBVTT".equals(p1.c);
                if (var5) {
                    this.M(p0, e.j0, p2);
                    int var6 = this.t();
                    return var6;
                }
                if (!this.Y) {
                    if (p1.i) {
                        this.R = (this.R & -1073741825);
                        if (!this.Z) {
                            byte[] var7 = this.i.f();
                            p0.readFully(var7, 0, 1);
                            this.V = (this.V + 1);
                            byte[] var8 = this.i.f();
                            if ((var8[0] & 128) != 128) {
                                byte[] var9 = this.i.f();
                                this.c0 = var9[0];
                                this.Z = true;
                            } else {
                                a0 var10 = a0.a("Extension bit is set in signal byte", null);
                                throw var10;
                            }
                        }
                        if ((this.c0 & 1) != 1) { break; }
                        if ((this.c0 & 2) != 2) {
                        }
                        this.R = (this.R | 1073741824);
                        if (!this.d0) {
                            byte[] var11 = this.n.f();
                            p0.readFully(var11, 0, 8);
                            this.V = (this.V + 8);
                            this.d0 = true;
                            byte[] var12 = this.i.f();
                            if (!(false)) {
                            }
                            var12[0] = ((byte) (0 | 8));
                            this.i.b0(0);
                            p1.Z.f(this.i, 1, 1);
                            this.W = (this.W + 1);
                            this.n.b0(0);
                            p1.Z.f(this.n, 8, 1);
                            this.W = (this.W + 8);
                        }
                        if (true) { break; }
                        if (!this.a0) {
                            byte[] var13 = this.i.f();
                            p0.readFully(var13, 0, 1);
                            this.V = (this.V + 1);
                            this.i.b0(0);
                            int var14 = this.i.M();
                            this.b0 = var14;
                            this.a0 = true;
                        }
                        this.i.X((this.b0 * 4));
                        byte[] var15 = this.i.f();
                        p0.readFully(var15, 0, (this.b0 * 4));
                        this.V = (this.V + (this.b0 * 4));
                        if (this.q != null) {
                            int var16 = this.q.capacity();
                            if (var16 >= ((((short) ((this.b0 / 2) + 1)) * 6) + 2)) { break; }
                        }
                        ByteBuffer var17 = ByteBuffer.allocate(((((short) ((this.b0 / 2) + 1)) * 6) + 2));
                        this.q = var17;
                        Buffer var18 = this.q.position(0);
                        ByteBuffer var19 = this.q.putShort(((short) ((this.b0 / 2) + 1)));
                        if (0 < this.b0) {
                            int var20 = this.i.Q();
                            if ((0 % 2) == 0) {
                                ByteBuffer var21 = this.q.putShort(((short) (var20 - 0)));
                            } else {
                                ByteBuffer var22 = this.q.putInt((var20 - 0));
                            }
                            continue;
                        }
                        if ((this.b0 % 2) == 1) {
                            ByteBuffer var23 = this.q.putInt(((p2 - this.V) - 0));
                        } else {
                            ByteBuffer var24 = this.q.putShort(((short) ((p2 - this.V) - 0)));
                            ByteBuffer var25 = this.q.putInt(0);
                        }
                        byte[] var26 = this.q.array();
                        this.o.Z(var26, ((((short) ((this.b0 / 2) + 1)) * 6) + 2));
                        p1.Z.f(this.o, ((((short) ((this.b0 / 2) + 1)) * 6) + 2), 1);
                        this.W = (this.W + ((((short) ((this.b0 / 2) + 1)) * 6) + 2));
                    } else {
                        if (p1.j != null) {
                            this.l.Z(p1.j, p1.j.length);
                        }
                    }
                    boolean var27 = e$c.e(p1, p3);
                    if (var27) {
                        this.R = (this.R | 268435456);
                        this.p.X(0);
                        int var28 = this.l.j();
                        this.i.X(4);
                        byte[] var29 = this.i.f();
                        var29[0] = ((byte) ((((var28 + p2) - this.V) >> 24) & 255));
                        byte[] var30 = this.i.f();
                        var30[1] = ((byte) ((((var28 + p2) - this.V) >> 16) & 255));
                        byte[] var31 = this.i.f();
                        var31[2] = ((byte) ((((var28 + p2) - this.V) >> 8) & 255));
                        byte[] var32 = this.i.f();
                        var32[3] = ((byte) (((var28 + p2) - this.V) & 255));
                        p1.Z.f(this.i, 4, 2);
                        this.W = (this.W + 4);
                    }
                    this.Y = true;
                }
                int var33 = this.l.j();
                boolean var34 = "V_MPEG4/ISO/AVC".equals(p1.c);
                if (!var34) {
                    boolean var35 = "V_MPEGH/ISO/HEVC".equals(p1.c);
                    if (!(var35)) {
                        if (p1.V != null) {
                            int var36 = this.l.j();
                            if (var36 != 0) {
                            }
                            a.g(false);
                            p1.V.d(p0);
                        }
                        if (this.V >= (var33 + p2)) { break; }
                        int var37 = this.N(p0, p1.Z, ((var33 + p2) - this.V));
                        this.V = (this.V + var37);
                        this.W = (this.W + var37);
                        continue;
                    }
                }
                byte[] var38 = this.h.f();
                var38[0] = 0;
                var38[1] = 0;
                var38[2] = 0;
                if (this.V < (var33 + p2)) {
                    if (this.X == 0) {
                        this.O(p0, var38, (4 - p1.a0), p1.a0);
                        this.V = (this.V + p1.a0);
                        this.h.b0(0);
                        int var39 = this.h.Q();
                        this.X = var39;
                        this.g.b0(0);
                        p1.Z.g(this.g, 4);
                        this.W = (this.W + 4);
                        continue;
                    }
                    int var40 = this.N(p0, p1.Z, this.X);
                    this.V = (this.V + var40);
                    this.W = (this.W + var40);
                    this.X = (this.X - var40);
                    continue;
                }
                boolean var41 = "A_VORBIS".equals(p1.c);
                if (var41) {
                    this.j.b0(0);
                    p1.Z.g(this.j, 4);
                    this.W = (this.W + 4);
                }
                int var42 = this.t();
                return var42;
            }
        }
        this.M(p0, e.i0, p2);
        int var43 = this.t();
        return var43;
    }

    private void M(o p0, byte[] p1, int p2) {
        int var1 = this.m.b();
        if (var1 < (p1.length + p2)) {
            byte[] var2 = Arrays.copyOf(p1, ((p1.length + p2) + p2));
            this.m.Y(var2);
        } else {
            byte[] var3 = this.m.f();
            System.arraycopy(p1, 0, var3, 0, p1.length);
        }
        byte[] var4 = this.m.f();
        p0.readFully(var4, p1.length, p2);
        this.m.b0(0);
        this.m.a0((p1.length + p2));
        return;
    }

    private int N(o p0, m0 p1, int p2) {
        int var1 = this.l.a();
        if (var1 > 0) {
            int var2 = Math.min(p2, var1);
            p1.g(this.l, var2);
            return var2;
        }
        int var3 = p1.e(p0, p2, false);
        return var3;
    }

    private void O(o p0, byte[] p1, int p2, int p3) {
        int var1 = this.l.a();
        int var2 = Math.min(p3, var1);
        p0.readFully(p1, (p2 + var2), (p3 - var2));
        if (var2 > 0) {
            this.l.q(p1, p2, var2);
        }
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
        if (this.F != null) {
            if (this.G != null) {
                return;
            }
        }
        StringBuilder var1 = new StringBuilder("Element ");
        var1.append(p0);
        var1.append(" must be in a Cues");
        String var2 = var1.toString();
        a0 var3 = a0.a(var2, null);
        throw var3;
    }

    private void m(int p0) {
        if (this.x != null) {
            return;
        }
        StringBuilder var1 = new StringBuilder("Element ");
        var1.append(p0);
        var1.append(" must be in a TrackEntry");
        String var2 = var1.toString();
        a0 var3 = a0.a(var2, null);
        throw var3;
    }

    private void n() {
        Object var1 = a.i(this.e0);
        return;
    }

    private h0 p(t p0, t p1) {
        if (Long.compare(this.s, -1L) != 0) {
            if (Long.compare(this.v, -9223372036854775807L) != 0) {
                if (p0 != null) {
                    int var1 = p0.d();
                    if (var1 != 0) {
                        if (p1 != null) {
                            int var2 = p1.d();
                            int var3 = p0.d();
                            if (var2 == var3) {
                                int var4 = p0.d();
                                if (0 >= var4) { break; }
                                long var5 = p0.c(0);
                                new long[var4][0] = var5;
                                long var6 = p1.c(0);
                                new long[var4][0] = (var6 + this.s);
                                continue;
                                if (0 >= (var4 + -1)) { break; }
                                new int[var4][0] = ((int) (new long[var4][(0 + 1)] - new long[var4][0]));
                                new long[var4][0] = (new long[var4][(0 + 1)] - new long[var4][0]);
                                continue;
                                if ((var4 + -1) <= 0) { break; }
                                if (Long.compare(new long[var4][(var4 + -1)], this.v) <= 0) { break; }
                                continue;
                                new int[var4][(var4 + -1)] = ((int) ((this.s + this.r) - new long[var4][(var4 + -1)]));
                                new long[var4][(var4 + -1)] = (this.v - new long[var4][(var4 + -1)]);
                                if ((var4 + -1) >= (var4 + -1)) { break; }
                                s.h("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration");
                                int[] var7 = Arrays.copyOf(new int[var4], ((var4 + -1) + 1));
                                long[] var8 = Arrays.copyOf(new long[var4], ((var4 + -1) + 1));
                                long[] var9 = Arrays.copyOf(new long[var4], ((var4 + -1) + 1));
                                long[] var10 = Arrays.copyOf(new long[var4], ((var4 + -1) + 1));
                                g var11 = new g(var7, var8, var9, var10);
                                return var11;
                            }
                        }
                    }
                }
            }
        }
        h0$b var12 = new h0$b(this.v);
        return var12;
    }

    private void q(e$c p0, long p1, int p2, int p3, int p4) {
        if (p0.V != null) {
            p0.V.c(p0.Z, p1, p2, p3, p4, p0.k);
        } else {
            boolean var1 = "S_TEXT/UTF8".equals(p0.c);
            if (!var1) {
                boolean var2 = "S_TEXT/ASS".equals(p0.c);
                if (!var2) {
                    boolean var3 = "S_TEXT/SSA".equals(p0.c);
                    if (!var3) {
                        boolean var4 = "S_TEXT/WEBVTT".equals(p0.c);
                        if (!var4) { break; }
                    }
                }
            }
            if (this.N > 1) {
                s.h("MatroskaExtractor", "Skipping subtitle sample in laced block.");
            } else {
                if (Long.compare(this.L, -9223372036854775807L) != 0) { break; }
                s.h("MatroskaExtractor", "Skipping subtitle sample with no duration.");
            }
            byte[] var5 = this.m.f();
            e.I(p0.c, this.L, var5);
            int var6 = this.m.g();
            int var7 = this.m.j();
            if (var6 < var7) {
                byte[] var8 = this.m.f();
                if (var8[var6] == 0) {
                    this.m.a0(var6);
                } else {
                    continue;
                }
            }
            int var9 = this.m.j();
            p0.Z.g(this.m, var9);
            int var10 = this.m.j();
            if ((p2 & 268435456) != 0) {
                if (this.N > 1) {
                    this.p.X(0);
                } else {
                    int var11 = this.p.j();
                    p0.Z.f(this.p, var11, 2);
                }
            }
            p0.Z.d(p1, p2, ((var10 + p3) + var11), p4, p0.k);
        }
        this.I = true;
        return;
    }

    private static int[] s(int[] p0, int p1) {
        if (p0 == null) {
            return new int[p1];
        }
        if (p0.length >= p1) {
            return p0;
        }
        int var1 = Math.max((p0.length * 2), p1);
        return new int[var1];
    }

    private int t() {
        this.G();
        return this.W;
    }

    private static byte[] v(long p0, String p1, long p2) {
        if (Long.compare(p0, -9223372036854775807L) == 0) {
        }
        a.a(false);
        Integer var1 = Integer.valueOf(((int) (p0 / 3600000000L)));
        Integer var2 = Integer.valueOf(((int) ((p0 - (((long) ((int) (p0 / 3600000000L))) * 3600000000L)) / 60000000L)));
        Integer var3 = Integer.valueOf(((int) (((p0 - (((long) ((int) (p0 / 3600000000L))) * 3600000000L)) - (((long) ((int) ((p0 - (((long) ((int) (p0 / 3600000000L))) * 3600000000L)) / 60000000L))) * 60000000L)) / 1000000L)));
        Integer var4 = Integer.valueOf(((int) ((((p0 - (((long) ((int) (p0 / 3600000000L))) * 3600000000L)) - (((long) ((int) ((p0 - (((long) ((int) (p0 / 3600000000L))) * 3600000000L)) / 60000000L))) * 60000000L)) - (((long) ((int) (((p0 - (((long) ((int) (p0 / 3600000000L))) * 3600000000L)) - (((long) ((int) ((p0 - (((long) ((int) (p0 / 3600000000L))) * 3600000000L)) / 60000000L))) * 60000000L)) / 1000000L))) * 1000000L)) / p2)));
        new Object[4][0] = var1;
        new Object[4][1] = var2;
        new Object[4][2] = var3;
        new Object[4][3] = var4;
        String var5 = String.format(Locale.US, p1, new Object[4]);
        byte[] var6 = l0.x0(var5);
        return var6;
    }

    public void A(int p0, long p1) {
        if (p0 != 20529) {
            if (p0 != 20530) {
                switch (p0) { /* cases omitted */ }
                switch (p0) { /* cases omitted */ }
                e$c var1 = this.w(p0);
                var1.E = ((int) p1);
                return;
                e$c var2 = this.w(var1);
                var2.D = ((int) p1);
                return;
                this.m(var2);
                this.x.z = true;
                int var3 = g.k(((int) p1));
                if (var3 == -1) { break; }
                this.x.A = var3;
                return;
                this.m(var3);
                int var4 = g.l(((int) this.x));
                if (var4 == -1) { break; }
                this.x.B = var4;
                return;
                this.m(var4);
                if (((int) this.x) != 1) {
                    if (((int) this.x) == 2) {
                        this.x.C = 1;
                        return;
                        this.x.C = 2;
                        return;
                        this.t = this.x;
                        return;
                        e$c var5 = this.w(this.x);
                        var5.f = ((int) this.x);
                        return;
                        this.m(var5);
                        if (((int) this.x) != 0) {
                            if (((int) this.x) != 1) {
                                if (((int) this.x) == 2) { break; }
                                if (((int) this.x) == 3) { break; }
                                this.x.t = 3;
                                return;
                                this.x.t = 2;
                                return;
                            }
                            this.x.t = 1;
                            return;
                        }
                        this.x.t = -1;
                        return;
                        this.U = this.x;
                        return;
                        e$c var6 = this.w(this.x);
                        var6.R = ((int) this.x);
                        return;
                        e$c var7 = this.w(var6);
                        var7.U = this.x;
                        return;
                        e$c var8 = this.w(var7);
                        var8.T = this.x;
                        return;
                        e$c var9 = this.w(var8);
                        var9.g = ((int) this.x);
                        return;
                        this.m(var9);
                        this.x.z = true;
                        this.x.p = ((int) this.x);
                        return;
                        e$c var10 = this.w(this.x);
                        if (Long.compare(this.x, 1L) == 0) {
                        }
                        var10.W = -1;
                        return;
                        e$c var11 = this.w(var10);
                        var11.r = ((int) this.x);
                        return;
                        e$c var12 = this.w(var11);
                        var12.s = ((int) this.x);
                        return;
                        e$c var13 = this.w(var12);
                        var13.q = ((int) this.x);
                        return;
                        this.m(var13);
                        if (((int) this.x) != 0) {
                            if (((int) this.x) != 1) {
                                if (((int) this.x) == 3) { break; }
                                if (((int) this.x) == 15) { break; }
                                this.x.y = 3;
                                return;
                                this.x.y = 1;
                                return;
                            }
                            this.x.y = 2;
                            return;
                        }
                        this.x.y = -1;
                        return;
                        this.A = (this.x + this.s);
                        return;
                        if (Long.compare((this.x + this.s), 1L) != 0) {
                            StringBuilder var14 = new StringBuilder("AESSettingsCipherMode ");
                            var14.append((this.x + this.s));
                            var14.append(" not supported");
                            String var15 = var14.toString();
                            a0 var16 = a0.a(var15, Long.compare(this.x, 1L));
                            throw var16;
                            if (Long.compare((this.x + this.s), 5L) != 0) {
                                StringBuilder var17 = new StringBuilder("ContentEncAlgo ");
                                var17.append((this.x + this.s));
                                var17.append(" not supported");
                                String var18 = var17.toString();
                                a0 var19 = a0.a(var18, Long.compare(this.x, 1L));
                                throw var19;
                                if (Long.compare((this.x + this.s), 5L) != 0) { break; }
                                StringBuilder var20 = new StringBuilder("EBMLReadVersion ");
                                var20.append((this.x + this.s));
                                var20.append(" not supported");
                                String var21 = var20.toString();
                                a0 var22 = a0.a(var21, Long.compare(this.x, 1L));
                                throw var22;
                                if (Long.compare((this.x + this.s), 5L) < 0) { break; }
                                if (Long.compare((this.x + this.s), 2L) > 0) { break; }
                                StringBuilder var23 = new StringBuilder("DocTypeReadVersion ");
                                var23.append((this.x + this.s));
                                var23.append(" not supported");
                                String var24 = var23.toString();
                                a0 var25 = a0.a(var24, Long.compare(this.x, 1L));
                                throw var25;
                                if (Long.compare((this.x + this.s), 3L) != 0) { break; }
                                StringBuilder var26 = new StringBuilder("ContentCompAlgo ");
                                var26.append((this.x + this.s));
                                var26.append(" not supported");
                                String var27 = var26.toString();
                                a0 var28 = a0.a(var27, Long.compare(this.x, 1L));
                                throw var28;
                                e$c var29 = this.w(var28);
                                int var30 = e$c.c(var29, ((int) (this.x + this.s)));
                                return;
                                this.T = true;
                                return;
                                if (this.H) { break; }
                                this.l(var29);
                                this.G.a((this.x + this.s));
                                this.H = true;
                                return;
                                this.S = ((int) (this.x + this.s));
                                return;
                                long var31 = this.H((this.x + this.s));
                                this.E = var31;
                                return;
                                e$c var32 = this.w(var31);
                                var32.d = ((int) (this.x + this.s));
                                return;
                                e$c var33 = this.w(var32);
                                var33.o = ((int) (this.x + this.s));
                                return;
                                this.l(var33);
                                long var34 = this.H((this.x + this.s));
                                this.F.a(var34);
                                return;
                                e$c var35 = this.w(this.F);
                                var35.n = ((int) var34);
                                return;
                                e$c var36 = this.w(var35);
                                var36.Q = ((int) var34);
                                return;
                                long var37 = this.H(var34);
                                this.L = var37;
                                return;
                                e$c var38 = this.w(var37);
                                if (Long.compare(var34, 3L) != 0) { break; }
                                var38.X = this.H;
                                return;
                                e$c var39 = this.w(var38);
                                var39.e = ((int) var34);
                                return;
                                if (Long.compare(p1, 1L) != 0) { break; }
                                StringBuilder var40 = new StringBuilder("ContentEncodingScope ");
                                var40.append(p1);
                                var40.append(" not supported");
                                String var41 = var40.toString();
                                a0 var42 = a0.a(var41, null);
                                throw var42;
                                if (Long.compare(p1, 0L) != 0) { break; }
                            }
                        }
                    }
                }
            }
        }
        return;
        StringBuilder var43 = new StringBuilder("ContentEncodingOrder ");
        var43.append(p1);
        var43.append(" not supported");
        String var44 = var43.toString();
        a0 var45 = a0.a(var44, null);
        throw var45;
    }

    public boolean C(int p0) {
        if (p0 != 357149030) {
            if (p0 != 524531317) {
                if (p0 != 475249515) {
                    if (p0 != 374648427) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public void J(int p0, long p1, long p2) {
        this.n();
        if (p0 != 160) {
            if (p0 != 174) {
                if (p0 != 187) {
                    if (p0 != 19899) {
                        if (p0 != 20533) {
                            if (p0 != 21968) {
                                if (p0 == 408125543) { break; }
                                if (p0 == 475249515) { break; }
                                if (p0 == 524531317) { break; }
                                if (this.y) { break; }
                                if (!this.d) { break; }
                                if (Long.compare(this.C, -1L) == 0) { break; }
                                this.B = true;
                                return;
                                h0$b var1 = new h0$b(this.v);
                                this.e0.h(var1);
                                this.y = true;
                                return;
                                t var2 = new t();
                                this.F = var2;
                                t var3 = new t();
                                this.G = var3;
                                return;
                                if (Long.compare(this.s, -1L) == 0) { break; }
                                if (Long.compare(this.s, p1) != 0) { break; }
                                a0 var4 = a0.a("Multiple Segment elements not supported", null);
                                throw var4;
                                this.s = p1;
                                this.r = p2;
                                return;
                            }
                            e$c var5 = this.w(p0);
                            var5.z = true;
                            return;
                        }
                        e$c var6 = this.w(p0);
                        var6.i = true;
                        return;
                    }
                    this.z = -1;
                    this.A = -1L;
                    return;
                }
                this.H = false;
                return;
            }
            e$c var7 = new e$c();
            this.x = var7;
            var7.a = this.w;
            return;
        }
        this.T = false;
        this.U = 0L;
        return;
    }

    public void K(int p0, String p1) {
        if (p0 != 134) {
            if (p0 != 17026) {
                if (p0 != 21358) {
                    if (p0 != 2274716) {
                        return;
                    }
                    e$c var1 = this.w(p0);
                    String var2 = e$c.d(var1, p1);
                    return;
                }
                e$c var3 = this.w(p0);
                var3.b = p1;
                return;
            }
            boolean var4 = "webm".equals(p1);
            if (!var4) {
                boolean var5 = "matroska".equals(p1);
                if (!(var5)) {
                    StringBuilder var6 = new StringBuilder("DocType ");
                    var6.append(p1);
                    var6.append(" not supported");
                    String var7 = var6.toString();
                    a0 var8 = a0.a(var7, null);
                    throw var8;
                }
            }
            boolean var9 = Objects.equals(p1, "webm");
            this.w = var9;
            return;
        }
        e$c var10 = this.w(p0);
        var10.c = p1;
        return;
    }

    public void a(long p0, long p1) {
        this.E = -9223372036854775807L;
        this.J = 0;
        this.a.reset();
        this.b.e();
        this.G();
        int var1 = this.c.size();
        if (0 < var1) {
            Object var2 = this.c.valueAt(0);
            var2.n();
            continue;
        }
        return;
    }

    public final void b(p p0) {
        if (this.e) {
            r var1 = new r(p0, this.f);
        }
        this.e0 = var1;
        return;
    }

    public final void c() {
        return;
    }

    public final n d() {
        return this;
    }

    public final boolean g(o p0) {
        f var1 = new f();
        boolean var2 = var1.b(p0);
        return var2;
    }

    public final int j(o p0, g0 p1) {
        this.I = false;
        if (true) {
            if (!this.I) {
                boolean var1 = this.a.a(p0);
                if (!var1) { continue; }
                long var2 = p0.getPosition();
                boolean var3 = this.E(p1, var2);
                if (!var3) { continue; }
                return 1;
            }
        }
        if (false) {
            int var4 = this.c.size();
            if (0 < var4) {
                Object var5 = this.c.valueAt(0);
                e$c.a(var5);
                var5.j();
                continue;
            }
            return -1;
        }
        return 0;
    }

    public final List k() {
        x var1 = x.z();
        return var1;
    }

    public void o(int p0, int p1, o p2) {
        if (p0 != 161) {
            if (p0 != 163) {
                if (p0 != 165) {
                    if (p0 != 16877) {
                        if (p0 != 16981) {
                            if (p0 != 18402) {
                                if (p0 == 21419) { break; }
                                if (p0 == 25506) { break; }
                                if (p0 != 30322) { break; }
                                this.m(p0);
                                this.x.x = new byte[p1];
                                p2.readFully(new byte[p1], 0, p1);
                                return;
                                StringBuilder var1 = new StringBuilder("Unexpected id: ");
                                var1.append(p0);
                                String var2 = var1.toString();
                                a0 var3 = a0.a(var2, null);
                                throw var3;
                                this.m(p0);
                                this.x.l = new byte[p1];
                                p2.readFully(new byte[p1], 0, p1);
                                return;
                                byte[] var4 = this.k.f();
                                Arrays.fill(var4, 0);
                                byte[] var5 = this.k.f();
                                p2.readFully(var5, (4 - p1), p1);
                                this.k.b0(0);
                                long var6 = this.k.O();
                                this.z = ((int) var6);
                                return;
                            }
                            p2.readFully(new byte[p1], 0, p1);
                            e$c var7 = this.w(p0);
                            m0$a var8 = new m0$a(1, new byte[p1], 0, 0);
                            var7.k = var8;
                            return;
                        }
                        this.m(p0);
                        this.x.j = new byte[p1];
                        p2.readFully(new byte[p1], 0, p1);
                        return;
                    }
                    e$c var9 = this.w(p0);
                    this.y(var9, p2, p1);
                    return;
                }
                if (this.J == 2) {
                    Object var10 = this.c.get(this.P);
                    this.z(var10, this.S, p2, p1);
                    return;
                    if (this.J == 0) {
                        long var11 = this.b.d(p2, false, true, 8);
                        this.P = ((int) var11);
                        int var12 = this.b.b();
                        this.Q = var12;
                        this.L = -9223372036854775807L;
                        this.J = 1;
                        this.i.X(0);
                    }
                    Object var13 = this.c.get(this.P);
                    if (var13 == null) {
                        p2.k((p1 - this.Q));
                        this.J = 0;
                        return;
                    }
                    e$c.a(var13);
                    if (this.J == 1) {
                        this.F(p2, 3);
                        byte[] var14 = this.i.f();
                        if (((var14[2] & 6) >> 1) == 0) {
                            this.N = 1;
                            int[] var15 = e.s(this.O, 1);
                            this.O = var15;
                            var15[0] = ((p1 - this.Q) - 3);
                        } else {
                            this.F(p2, 4);
                            byte[] var16 = this.i.f();
                            this.N = ((var16[3] & 255) + 1);
                            int[] var17 = e.s(this.O, ((var16[3] & 255) + 1));
                            this.O = var17;
                            if (((var14[2] & 6) >> 1) == 2) {
                                Arrays.fill(var17, 0, this.N, (((p1 - this.Q) + -4) / this.N));
                                continue;
                            }
                            if (((var14[2] & 6) >> 1) == 1) {
                                if (0 >= (this.N + -1)) { break; }
                                this.O[0] = 0;
                                this.F(p2, (4 + 1));
                                byte[] var18 = this.i.f();
                                this.O[0] = (this.O[0] + (var18[4] & 255));
                                if ((var18[4] & 255) == 255) { break; }
                                continue;
                                continue;
                                this.O[(this.N + -1)] = (((p1 - this.Q) - 4) - 0);
                                continue;
                            }
                            if (((var14[2] & 6) >> 1) != 3) { break; }
                            if (0 < (this.N + -1)) {
                                this.O[0] = 0;
                                this.F(p2, (4 + 1));
                                byte[] var19 = this.i.f();
                                if (var19[4] == 0) { break; }
                                if (0 >= 8) { break; }
                                byte[] var20 = this.i.f();
                                if ((var20[4] & (1 << (7 - 0))) == 0) { break; }
                                this.F(p2, ((4 + 1) + 0));
                                byte[] var21 = this.i.f();
                                if ((4 + 1) >= ((4 + 1) + 0)) { break; }
                                byte[] var22 = this.i.f();
                                continue;
                                if (0 <= 0) { break; }
                                continue;
                                if (Long.compare(0L, -2147483648L) < 0) { break; }
                                if (Long.compare(0L, 2147483647L) > 0) { break; }
                                if (false) { break; }
                                this.O[0] = (((int) 0L) + this.O[(0 + -1)]);
                                continue;
                                a0 var23 = a0.a("EBML lacing sample size out of range.", null);
                                throw var23;
                                a0 var24 = a0.a("No valid varint length mask found", null);
                                throw var24;
                            }
                            this.O[(this.N + -1)] = (((p1 - this.Q) - 4) - 0);
                        }
                        byte[] var25 = this.i.f();
                        byte[] var26 = this.i.f();
                        long var27 = this.H(((long) ((var25[0] << 8) | (var26[1] & 255))));
                        this.K = (this.E + var27);
                        if (var13.e != 2) {
                            if (p0 == 163) {
                                byte[] var28 = this.i.f();
                                if ((var28[2] & 128) != 128) { break; }
                            }
                        }
                        this.R = 1;
                        this.J = 2;
                        this.M = 0;
                        StringBuilder var29 = new StringBuilder("Unexpected lacing value: ");
                        var29.append(((var14[2] & 6) >> 1));
                        String var30 = var29.toString();
                        a0 var31 = a0.a(var30, null);
                        throw var31;
                    }
                    continue;
                    if (p0 == 163) {
                        if (this.M < this.N) {
                            int var32 = this.L(p2, var13, this.O[this.M], false);
                            this.q(var13, (this.K + ((long) ((this.M * var13.f) / 1000))), this.R, var32, 0);
                            this.M = (this.M + 1);
                            continue;
                        }
                        this.J = 0;
                        return;
                    }
                    if (this.M < this.N) {
                        int var33 = this.L(p2, var13, this.O[this.M], true);
                        this.O[this.M] = var33;
                        this.M = (this.M + 1);
                        continue;
                    }
                }
            }
        }
        return;
    }

    public void r(int p0) {
        this.n();
        if (p0 != 160) {
            if (p0 != 174) {
                if (p0 != 19899) {
                    if (p0 != 25152) {
                        if (p0 != 28032) {
                            if (p0 != 357149030) {
                                if (p0 == 374648427) { break; }
                                if (p0 == 475249515) { break; }
                                if (this.y) { break; }
                                h0 var1 = this.p(this.F, this.G);
                                this.e0.h(var1);
                                this.y = true;
                                this.F = null;
                                this.G = null;
                                return;
                                int var2 = this.c.size();
                                if (var2 == 0) { break; }
                                this.e0.o();
                                return;
                                a0 var3 = a0.a("No valid tracks were found", null);
                                throw var3;
                            }
                            if (Long.compare(this.t, -9223372036854775807L) == 0) {
                                this.t = 1000000L;
                            }
                            if (Long.compare(this.u, -9223372036854775807L) == 0) { break; }
                            long var4 = this.H(this.u);
                            this.v = var4;
                            return;
                        }
                        this.m(p0);
                        if (!this.x.i) { break; }
                        if (this.x.j != null) {
                            a0 var5 = a0.a("Combining encryption and compression is not supported", null);
                            throw var5;
                            this.m(p0);
                            if (this.x.i) {
                                if (this.x.k == null) { break; }
                                k$b var6 = new k$b(f.a, "video/webm", this.x.k.b);
                                new k$b[1][0] = var6;
                                k var7 = new k(new k$b[1]);
                                this.x.m = var7;
                                return;
                                a0 var8 = a0.a("Encrypted Track found but ContentEncKeyID was not found", null);
                                throw var8;
                                if (this.z == -1) { break; }
                                if (Long.compare(this.A, -1L) == 0) { break; }
                                if (this.z != 475249515) { break; }
                                this.C = this.A;
                                return;
                                a0 var9 = a0.a("Mandatory element SeekID or SeekPosition not found", null);
                                throw var9;
                                Object var10 = a.i(this.x);
                                if (var10.c == null) { break; }
                                boolean var11 = e.B(var10.c);
                                if (!var11) { break; }
                                var10.i(this.e0, var10.d);
                                this.c.put(var10.d, var10);
                                this.x = null;
                                return;
                                a0 var12 = a0.a("CodecId is missing in TrackEntry element", null);
                                throw var12;
                                if (this.J == 2) { break; }
                            }
                        }
                    }
                }
            }
        }
        return;
        Object var13 = this.c.get(this.P);
        e$c.a(var13);
        if (Long.compare(this.U, 0L) > 0) {
            boolean var14 = "A_OPUS".equals(var13.c);
            if (var14) {
                ByteBuffer var15 = ByteBuffer.allocate(8);
                ByteBuffer var16 = var15.order(ByteOrder.LITTLE_ENDIAN);
                ByteBuffer var17 = var16.putLong(this.U);
                byte[] var18 = var17.array();
                this.p.Y(var18);
            }
        }
        if (0 < this.N) {
            continue;
        }
        if (0 < this.N) {
            if (true) {
                if (!this.T) {
                }
            }
            this.q(var13, (this.K + ((long) ((var13.f * 0) / 1000))), (this.R | 1), this.O[0], (0 - this.O[0]));
            continue;
        }
        this.J = 0;
        return;
    }

    public void u(int p0, double p1) {
        if (p0 != 181) {
            if (p0 != 17545) {
                switch (p0) { /* cases omitted */ }
                switch (p0) { /* cases omitted */ }
                return;
                e$c var1 = this.w(p0);
                var1.w = ((float) p1);
                return;
                e$c var2 = this.w(var1);
                var2.v = ((float) ((float) p1));
                return;
                e$c var3 = this.w(var2);
                var3.u = ((float) ((float) ((float) p1)));
                return;
                e$c var4 = this.w(var3);
                var4.O = ((float) ((float) ((float) ((float) p1))));
                return;
                e$c var5 = this.w(var4);
                var5.N = ((float) ((float) ((float) ((float) ((float) p1)))));
                return;
                e$c var6 = this.w(var5);
                var6.M = ((float) ((float) ((float) ((float) ((float) ((float) p1))))));
                return;
                e$c var7 = this.w(var6);
                var7.L = ((float) ((float) ((float) ((float) ((float) ((float) ((float) p1)))))));
                return;
                e$c var8 = this.w(var7);
                var8.K = ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) p1))))))));
                return;
                e$c var9 = this.w(var8);
                var9.J = ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) p1)))))))));
                return;
                e$c var10 = this.w(var9);
                var10.I = ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) p1))))))))));
                return;
                e$c var11 = this.w(var10);
                var11.H = ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) p1)))))))))));
                return;
                e$c var12 = this.w(var11);
                var12.G = ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) p1))))))))))));
                return;
                e$c var13 = this.w(var12);
                var13.F = ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) ((float) p1)))))))))))));
                return;
            }
            this.u = ((long) p1);
            return;
        }
        e$c var14 = this.w(p0);
        var14.S = ((int) p1);
        return;
    }

    public e$c w(int p0) {
        this.m(p0);
        return this.x;
    }

    public int x(int p0) {
        switch (p0) { /* cases omitted */ }
        return 0;
        return 5;
        return 4;
        return 1;
        return 3;
        return 2;
    }

    public void y(e$c p0, o p1, int p2) {
        int var1 = e$c.b(p0);
        if (var1 != 1685485123) {
            int var2 = e$c.b(p0);
            if (var2 != 1685480259) {
                p1.k(p2);
                return;
            }
        }
        p0.P = new byte[p2];
        p1.readFully(new byte[p2], 0, p2);
        return;
    }

    public void z(e$c p0, int p1, o p2, int p3) {
        if (p1 == 4) {
            boolean var1 = "V_VP9".equals(p0.c);
            if (var1) {
                this.p.X(p3);
                byte[] var2 = this.p.f();
                p2.readFully(var2, 0, p3);
                return;
            }
        }
        p2.k(p3);
        return;
    }
}
