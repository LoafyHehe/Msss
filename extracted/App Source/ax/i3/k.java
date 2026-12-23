// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.media3.exoplayer.s;
import ax.j2.s;
import ax.j2.s0;
import ax.m2.c0;
import ax.p2.g;
import ax.s2.c;
import ax.s2.p;
import ax.s2.v;
import ax.z2.l;
import ax.z2.o;
import ax.z2.p;
import ax.z2.t;
import ax.z2.w;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.PriorityQueue;

public class k extends t implements w$b {

    private static final int[] L2;
    private static boolean M2;
    private static boolean N2;
    private s0 A2;
    private s0 B2;
    private int C2;
    private boolean D2;
    private int E2;
    k$f F2;
    private v G2;
    private long H2;
    private long I2;
    private boolean J2;
    private int K2;
    private final Context S1;
    private final boolean T1;
    private final f0$a U1;
    private final int V1;
    private final boolean W1;
    private final w X1;
    private final w$a Y1;
    private final a Z1;
    private final long a2;
    private final x b2;
    private final PriorityQueue c2;
    private final boolean d2;
    private k$e e2;
    private boolean f2;
    private boolean g2;
    private g0 h2;
    private boolean i2;
    private int j2;
    private List k2;
    private Surface l2;
    private l m2;
    private c0 n2;
    private boolean o2;
    private int p2;
    private int q2;
    private long r2;
    private int s2;
    private int t2;
    private int u2;
    private v v2;
    private boolean w2;
    private long x2;
    private int y2;
    private long z2;

    static {
        k.L2 = new int[9];
        return;
    }

    public k(k$d p0) {
        l$b var1 = k$d.a(p0);
        w var2 = k$d.b(p0);
        boolean var3 = k$d.f(p0);
        float var4 = k$d.g(p0);
        new t(2, var1, var2, var3, var4);
        Context var6 = k$d.h(p0);
        Context var7 = var6.getApplicationContext();
        this.S1 = var7;
        int var9 = k$d.i(p0);
        this.V1 = var9;
        g0 var11 = k$d.j(p0);
        this.h2 = var11;
        Handler var13 = k$d.k(p0);
        f0 var14 = k$d.l(p0);
        new f0$a(var13, var14);
        this.U1 = new f0$a(var13, var14);
        if (this.h2 != null && this.h2 != 0) {
            // jump to target [offset 4]
        }
        this.T1 = 0;
        long var21 = k$d.m(p0);
        new w(var7, this, var21, var4);
        this.X1 = new w(var7, this, var21, var4);
        new w$a();
        this.Y1 = new w$a();
        boolean var26 = k.i2();
        this.W1 = var26;
        this.n2 = c0.c;
        this.p2 = 1;
        this.q2 = 0;
        this.A2 = s0.e;
        this.E2 = 0;
        this.B2 = 0;
        this.C2 = -1000;
        this.H2 = -9223372036854775807L;
        this.I2 = -9223372036854775807L;
        boolean var37 = k$d.c(p0);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 8]
        }
        new a();
        this.Z1 = 0;
        new PriorityQueue();
        this.c2 = new PriorityQueue();
        long var45 = k$d.d(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 19]
        }
        long var49 = k$d.d(p0);
        this.a2 = var49;
        new x(1065353216);
        this.b2 = new x(1065353216);
        this.a2 = new x(1065353216);
        this.b2 = 0;
        boolean var55 = k$d.e(p0);
        this.d2 = var55;
        this.v2 = 0;
        return;
    }

    private void A2() {
        if (this.y2 == null || this.y2 == 0) {
            // jump to target [offset 16]
        }
        this.U1.B(this.x2, r3, this.y2);
        this.x2 = 0L;
        this.y2 = 0;
        return;
    }

    private void B2(s0 p0) {
        boolean var1 = p0.equals(s0.e);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 17]
        }
        boolean var5 = p0.equals(this.B2);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 9]
        }
        this.B2 = p0;
        this.U1.D(p0);
        return;
    }

    private void C2() {
        if (this.l2 == null || this.l2 == 0) {
            // jump to target [offset 11]
        }
        if (this.o2 == null || this.o2 == 0) {
            // jump to target [offset 7]
        }
        this.U1.A(this.l2);
        return;
    }

    private void D2() {
        if (this.B2 == null || this.B2 == 0) {
            // jump to target [offset 7]
        }
        this.U1.D(this.B2);
        return;
    }

    private void E2(MediaFormat p0) {
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 16]
        }
        boolean var4 = l0.M0(this.S1);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 8]
        }
        p0.setInteger("allow-frame-drop", 0);
        return;
    }

    private void F2() {
        if (this.D2 == null || this.D2 == 0) {
            // jump to target [offset 41]
        }
        if (Build$VERSION.SDK_INT >= 23) {
            // jump to target [offset 3]
        }
        l var7 = this.D0();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        new k$f(this, var7);
        this.F2 = new k$f(this, var7);
        if (Build$VERSION.SDK_INT < 33) {
            // jump to target [offset 16]
        }
        new Bundle();
        new Bundle().putInt("tunnel-peek", 1);
        var7.b(new Bundle());
        return;
    }

    private void G2(long p0, long p1, s p2) {
        if (this.G2 == null || this.G2 == 0) {
            // jump to target [offset 12]
        }
        MediaFormat var4 = this.J0();
        this.G2.i(p0, r2, p1, r4, p2, var4);
        return;
    }

    private void H2() {
        this.U1.A(this.l2);
        this.o2 = 1;
        return;
    }

    private void J2() {
        this.F1();
        return;
    }

    private void K2(l p0, int p1, long p2, s p3) {
        long var1 = this.Y1.g();
        long var2 = this.Y1.f();
        boolean var3 = this.W2();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 12]
        }
        if (r2 != null && r2 != 0) {
            // jump to target [offset 6]
        }
        this.Z2(p0, p1, p2, r14);
        this.G2(p2, r3, var1, r5, p3);
        this.N2(p0, p1, p2, r5, var1, r7);
        this.f3(var2, r9);
        this.z2 = var1;
        return;
    }

    private void L2() {
        if (this.m2 == null || this.m2 == 0) {
            // jump to target [offset 8]
        }
        this.m2.release();
        this.m2 = 0;
        return;
    }

    private void M2(l p0, int p1, long p2, long p3) {
        this.N2(p0, p1, p2, r4, p3, r6);
        return;
    }

    private static void O2(l p0, byte[] p1) {
        new Bundle();
        new Bundle().putByteArray("hdr10-plus-info", p1);
        p0.b(new Bundle());
        return;
    }

    private void P2(Object p0) {
        if ((p0 instanceof Surface) == null || (p0 instanceof Surface) == 0) {
            // jump to target [offset 5]
        }
        if (this.l2 == 0) {
            // jump to target [offset 106]
        }
        this.l2 = 0;
        if (this.h2 != null && this.h2 != 0) {
            // jump to target [offset 7]
        }
        this.X1.o(0);
        this.o2 = 0;
        int var13 = this.getState();
        l var14 = this.D0();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 46]
        }
        if (this.h2 != null && this.h2 != 0) {
            // jump to target [offset 42]
        }
        p var21 = this.F0();
        Object var22 = a.e(var21);
        boolean var23 = this.u2(var22);
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 16]
        }
        if (var23 == null || var23 == 0) {
            // jump to target [offset 14]
        }
        if (this.f2 != null && this.f2 != 0) {
            // jump to target [offset 10]
        }
        Surface var33 = this.t2(var22);
        this.Q2(var14, var33);
        this.v1();
        this.d1();
        if (0 == null || 0 == 0) {
            // jump to target [offset 6]
        }
        this.D2();
        this.B2 = 0;
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 5]
        }
        this.h2.s();
        if (var13 != 2) {
            // jump to target [offset 16]
        }
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 6]
        }
        this.h2.w(1);
        this.X1.e(1);
        this.F2();
        return;
        if (this.X1 == null || this.X1 == 0) {
            // jump to target [offset 8]
        }
        this.D2();
        this.C2();
        return;
    }

    private void Q2(l p0, Surface p1) {
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 8]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 6]
        }
        this.R2(p0, p1);
        return;
        if (Build$VERSION.SDK_INT < 35) {
            // jump to target [offset 6]
        }
        this.h2(p0);
        return;
        u.k();
        return;
    }

    public static z1$a W1(k p0) {
        z1$a var1 = p0.R0();
        return var1;
    }

    public static Surface X1(k p0) {
        return p0.l2;
    }

    public static void Y1(k p0) {
        p0.H2();
        return;
    }

    public static void Z1(k p0, l p1, int p2, long p3, long p4) {
        p0.M2(p1, p2, p3, r4, p4, r6);
        return;
    }

    public static l a2(k p0) {
        l var1 = p0.D0();
        return var1;
    }

    private static int a3(Context p0, w p1, s p2) {
        boolean var1 = z.s(p2.o);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        int var5 = c.k(0, 0, 0, 0);
        return var5;
        if (p2.s == null || p2.s == 0) {
            // jump to target [offset 4]
        }
        List var10 = k.p2(var5, p1, p2, 0, 0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 12]
        }
        boolean var14 = var10.isEmpty();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 6]
        }
        List var18 = k.p2(var5, p1, p2, 0, 0);
        boolean var19 = var18.isEmpty();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 7]
        }
        int var23 = c.k(1, 0, 0, 0);
        return var23;
        boolean var25 = t.R1(p2);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 8]
        }
        int var29 = c.k(2, 0, 0, 0);
        return var29;
        Object var31 = var18.get(0);
        boolean var32 = var31.q(p2);
        if (var32 != null && var32 != 0) {
            // jump to target [offset 28]
        }
        int var36 = var18.size();
        if (1 >= var36) {
            // jump to target [offset 21]
        }
        Object var40 = var18.get(1);
        boolean var41 = var40.q(p2);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 6]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 4]
        }
        boolean var48 = var40.t(p2);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 5]
        }
        if (var40.h == null || var40.h == 0) {
            // jump to target [offset 5]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 5]
        }
        if (Build$VERSION.SDK_INT < 26) {
            // jump to target [offset 20]
        }
        boolean var61 = "video/dolby-vision".equals(p2.o);
        if (var61 == null || var61 == 0) {
            // jump to target [offset 10]
        }
        boolean var65 = k$c.a(var29);
        if (var65 != null && var65 != 0) {
            // jump to target [offset 4]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 36]
        }
        List var72 = k.p2(var29, p1, p2, 0, 1);
        boolean var73 = var72.isEmpty();
        if (var73 != null && var73 != 0) {
            // jump to target [offset 26]
        }
        List var77 = b0.o(var72, p2);
        Object var78 = var77.get(0);
        boolean var79 = var78.q(p2);
        if (var79 == null || var79 == 0) {
            // jump to target [offset 10]
        }
        boolean var83 = var78.t(p2);
        if (var83 == null || var83 == 0) {
            // jump to target [offset 4]
        }
        return var83;
    }

    public static void b2(k p0) {
        p0.J2();
        return;
    }

    private void b3() {
        l var1 = this.D0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        if (Build$VERSION.SDK_INT < 35) {
            // jump to target [offset 23]
        }
        new Bundle();
        int var9 = Math.max(0, this.C2);
        new Bundle().putInt("importance", var9);
        var1.b(new Bundle());
        return;
    }

    public static void c2(k p0, s p1) {
        p0.G1(p1);
        return;
    }

    private void d3(long p0) {
        Object var1 = this.c2.peek();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 18]
        }
        long var5 = var1.longValue();
        if (r4 >= 0) {
            // jump to target [offset 10]
        }
        Object var9 = this.c2.poll();
        this.c3(0, 0);
        return;
    }

    private void e3(d0$b p0) {
        i0 var1 = this.R();
        boolean var2 = var1.q();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 10]
        }
        this.I2 = -9223372036854775807L;
        return;
        Object var8 = a.e(p0);
        new i0$b();
        i0$b var10 = -9223372036854775807L.h(var8.a, new i0$b());
        long var11 = var10.k();
        this.I2 = var11;
        return;
    }

    private void f2() {
        new k$a(this);
        Executor var2 = f.a();
        this.h2.p(new k$a(this), var2);
        if (this.G2 == null || this.G2 == 0) {
            // jump to target [offset 7]
        }
        this.h2.y(this.G2);
        if (this.l2 == null || this.l2 == 0) {
            // jump to target [offset 21]
        }
        boolean var11 = this.n2.equals(c0.c);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 11]
        }
        this.h2.t(this.l2, this.n2);
        this.h2.r(this.q2);
        float var17 = this.Q0();
        this.h2.h(var17);
        if (this.k2 == null || this.k2 == 0) {
            // jump to target [offset 7]
        }
        this.h2.v(this.k2);
        return;
    }

    private static boolean i2() {
        boolean var1 = "NVIDIA".equals(Build.MANUFACTURER);
        return var1;
    }

    private static boolean k2() {
        if (Build$VERSION.SDK_INT > 28) {
            // jump to target [offset 109]
        }
        Class var4 = Build.DEVICE.getClass();
        int var5 = Build.DEVICE.hashCode();
        boolean var6 = -1.equals("machuca");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        boolean var10 = 7.equals("once");
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        boolean var14 = 6.equals("magnolia");
        if (var14 != null && var14 != 0) {
            // jump to target [offset 3]
        }
        boolean var18 = 5.equals("aquaman");
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        boolean var22 = 4.equals("oneday");
        if (var22 != null && var22 != 0) {
            // jump to target [offset 3]
        }
        boolean var26 = 3.equals("dangalUHD");
        if (var26 != null && var26 != 0) {
            // jump to target [offset 3]
        }
        boolean var30 = 2.equals("dangalFHD");
        if (var30 != null && var30 != 0) {
            // jump to target [offset 3]
        }
        boolean var34 = 1.equals("dangal");
        if (var34 != null && var34 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (Build$VERSION.SDK_INT > 27) {
            // jump to target [offset 13]
        }
        boolean var42 = "HWEML".equals(Build.DEVICE);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        Class var47 = Build.MODEL.getClass();
        int var48 = Build.MODEL.hashCode();
        boolean var49 = Build.MODEL.equals("AFTEUFF014");
        if (var49 != null && var49 != 0) {
            // jump to target [offset 3]
        }
        boolean var53 = Build.MODEL.equals("AFTSO001");
        if (var53 != null && var53 != 0) {
            // jump to target [offset 3]
        }
        boolean var57 = Build.MODEL.equals("AFTEU014");
        if (var57 != null && var57 != 0) {
            // jump to target [offset 3]
        }
        boolean var61 = Build.MODEL.equals("AFTEU011");
        if (var61 != null && var61 != 0) {
            // jump to target [offset 3]
        }
        boolean var65 = Build.MODEL.equals("AFTR");
        if (var65 != null && var65 != 0) {
            // jump to target [offset 3]
        }
        boolean var69 = Build.MODEL.equals("AFTN");
        if (var69 != null && var69 != 0) {
            // jump to target [offset 3]
        }
        boolean var73 = Build.MODEL.equals("AFTA");
        if (var73 != null && var73 != 0) {
            // jump to target [offset 3]
        }
        boolean var77 = Build.MODEL.equals("AFTKMST12");
        if (var77 != null && var77 != 0) {
            // jump to target [offset 3]
        }
        boolean var81 = Build.MODEL.equals("AFTJMST12");
        if (var81 != null && var81 != 0) {
            // jump to target [offset 3]
        }
        if (Build$VERSION.SDK_INT > 26) {
            // jump to target [offset 1964]
        }
        Class var88 = Build.DEVICE.getClass();
        int var89 = Build.DEVICE.hashCode();
        boolean var90 = Build.DEVICE.equals("HWWAS-H");
        if (var90 != null && var90 != 0) {
            // jump to target [offset 3]
        }
        boolean var94 = var90.equals("HWVNS-H");
        if (var94 != null && var94 != 0) {
            // jump to target [offset 3]
        }
        boolean var98 = var94.equals("ELUGA_Prim");
        if (var98 != null && var98 != 0) {
            // jump to target [offset 3]
        }
        boolean var102 = var98.equals("ELUGA_Note");
        if (var102 != null && var102 != 0) {
            // jump to target [offset 3]
        }
        boolean var106 = var102.equals("ASUS_X00AD_2");
        if (var106 != null && var106 != 0) {
            // jump to target [offset 3]
        }
        boolean var110 = var106.equals("HWCAM-H");
        if (var110 != null && var110 != 0) {
            // jump to target [offset 3]
        }
        boolean var114 = var110.equals("HWBLN-H");
        if (var114 != null && var114 != 0) {
            // jump to target [offset 3]
        }
        boolean var118 = var114.equals("DM-01K");
        if (var118 != null && var118 != 0) {
            // jump to target [offset 3]
        }
        // ... (941 additional opcodes)
    }

    public static int m2(p p0, s p1) {
        if (p1.v == -1) {
            // jump to target [offset 235]
        }
        if (p1.w != -1) {
            // jump to target [offset 4]
        }
        Object var7 = a.e(p1.o);
        boolean var8 = "video/dolby-vision".equals(var7);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 34]
        }
        Pair var12 = b0.j(p1);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 27]
        }
        int var16 = var12.first.intValue();
        if (var16 == 512) {
            // jump to target [offset 13]
        }
        if (var16 == 1) {
            // jump to target [offset 11]
        }
        if (var16 != 2) {
            // jump to target [offset 3]
        }
        if (var16 != 1024) {
            // jump to target [offset 6]
        }
        Class var29 = "video/hevc".getClass();
        int var30 = "video/hevc".hashCode();
        boolean var31 = "video/hevc".equals("video/x-vnd.on2.vp9");
        if (var31 != null && var31 != 0) {
            // jump to target [offset 3]
        }
        boolean var35 = "video/hevc".equals("video/x-vnd.on2.vp8");
        if (var35 != null && var35 != 0) {
            // jump to target [offset 3]
        }
        boolean var39 = "video/hevc".equals("video/avc");
        if (var39 != null && var39 != 0) {
            // jump to target [offset 3]
        }
        boolean var43 = "video/hevc".equals("video/mp4v-es");
        if (var43 != null && var43 != 0) {
            // jump to target [offset 3]
        }
        boolean var47 = "video/hevc".equals("video/hevc");
        if (var47 != null && var47 != 0) {
            // jump to target [offset 3]
        }
        boolean var51 = "video/hevc".equals("video/av01");
        if (var51 != null && var51 != 0) {
            // jump to target [offset 13]
        }
        boolean var55 = "video/hevc".equals("video/3gpp");
        if (var55 != null && var55 != 0) {
            // jump to target [offset 3]
        }
        return -1;
        int var60 = k.r2(p1.v, 4);
        return var60;
        boolean var62 = "BRAVIA 4K 2015".equals(Build.MODEL);
        if (var62 != null && var62 != 0) {
            // jump to target [offset 52]
        }
        boolean var66 = "Amazon".equals(Build.MANUFACTURER);
        if (var66 == null || var66 == 0) {
            // jump to target [offset 23]
        }
        boolean var70 = "KFSOWI".equals(Build.MODEL);
        if (var70 != null && var70 != 0) {
            // jump to target [offset 34]
        }
        boolean var74 = "AFTS".equals(Build.MODEL);
        if (var74 == null || var74 == 0) {
            // jump to target [offset 7]
        }
        if (var60.g == null || var60.g == 0) {
            // jump to target [offset 3]
        }
        int var81 = l0.k(p1.v, 16);
        int var82 = l0.k(p1.w, 16);
        int var83 = k.r2(var82, 2);
        return var83;
        return -1;
        int var86 = k.r2(p1.v, 2);
        int var87 = Math.max(2097152, var86);
        return var87;
        int var89 = k.r2(p1.v, 2);
        return var89;
        return -1;
    }

    private static Point n2(p p0, s p1) {
        if (p1.w <= p1.v) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        if (0 >= r6) {
            // jump to target [offset 45]
        }
        if (k.L2[idx] <= p1.v) {
            // jump to target [offset 37]
        }
        if (r9 > p1.v) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        Point var25 = p0.c(k.L2[idx], r9);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 14]
        }
        boolean var29 = p0.w(var25.x, var25.y, r11, r12);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 3]
        }
        return var25;
        return var25;
    }

    private static List p2(Context p0, w p1, s p2, boolean p3, boolean p4) {
        if (p2.o != null && p2.o != 0) {
            // jump to target [offset 7]
        }
        x var4 = x.z();
        return var4;
        if (Build$VERSION.SDK_INT < 26) {
            // jump to target [offset 27]
        }
        boolean var9 = "video/dolby-vision".equals(p2.o);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 19]
        }
        boolean var13 = k$c.a(var4);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 13]
        }
        List var17 = b0.h(p1, p2, p3, p4);
        boolean var18 = var17.isEmpty();
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        return var17;
        List var23 = b0.n(p1, p2, p3, p4);
        return var23;
    }

    public static int q2(p p0, s p1) {
        if (p1.p == -1) {
            // jump to target [offset 29]
        }
        int var4 = p1.r.size();
        if (0 >= var4) {
            // jump to target [offset 15]
        }
        Object var8 = p1.r.get(0);
        return p1.p;
        int var10 = k.m2(p1.p, p1);
        return var10;
    }

    private static int r2(int p0, int p1) {
        return p0;
    }

    private Surface t2(p p0) {
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 7]
        }
        Surface var4 = this.h2.i();
        return var4;
        if (this.l2 == null || this.l2 == 0) {
            // jump to target [offset 3]
        }
        return this.l2;
        boolean var10 = this.X2(var4);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var15 = this.Y2(0);
        a.g(var15);
        if (this.m2 == null || this.m2 == 0) {
            // jump to target [offset 11]
        }
        if (this.m2.q == 0.g) {
            // jump to target [offset 5]
        }
        this.L2();
        if (this.m2 != null && this.m2 != 0) {
            // jump to target [offset 13]
        }
        l var27 = l.c(this.S1, 0.g);
        this.m2 = var27;
        return var27;
        return this.S1;
    }

    private boolean u2(p p0) {
        if (this.h2 != null && this.h2 != 0) {
            // jump to target [offset 27]
        }
        if (this.l2 == null || this.l2 == 0) {
            // jump to target [offset 8]
        }
        boolean var7 = this.l2.isValid();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 17]
        }
        boolean var11 = this.X2(p0);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 11]
        }
        boolean var15 = this.Y2(p0);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private boolean v2(g p0) {
        long var1 = this.N();
        if (p0 >= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean w2(g p0) {
        boolean var1 = this.k();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 41]
        }
        boolean var5 = p0.q();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        long var13 = this.O0();
        if (p0 > 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        return 1;
    }

    private void y2() {
        if (this.s2 <= 0) {
            // jump to target [offset 26]
        }
        f var4 = this.J();
        long var5 = var4.e();
        this.U1.n(this.s2, this.r2, r3);
        this.s2 = 0;
        this.r2 = var5;
        return;
    }

    private void z2() {
        boolean var1 = this.X1.g();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        if (this.l2 == null || this.l2 == 0) {
            // jump to target [offset 5]
        }
        this.H2();
        return;
    }

    public boolean D(long p0, long p1) {
        boolean var1 = this.V2(p0, r2, p1, r4);
        return var1;
    }

    public int E0(g p0) {
        if (Build$VERSION.SDK_INT < 34) {
            // jump to target [offset 33]
        }
        if (this.d2 != null && this.d2 != 0) {
            // jump to target [offset 14]
        }
        if (this.v2 == null || this.v2 == 0) {
            // jump to target [offset 6]
        }
        if (this.v2.h != null && this.v2.h != 0) {
            // jump to target [offset 6]
        }
        if (this.D2 == null || this.D2 == 0) {
            // jump to target [offset 17]
        }
        boolean var16 = this.v2(p0);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 11]
        }
        boolean var20 = this.w2(p0);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 5]
        }
        return 32;
        return 0;
    }

    public boolean H0() {
        if (this.D2 == null || this.D2 == 0) {
            // jump to target [offset 10]
        }
        if (Build$VERSION.SDK_INT >= 23) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public float I0(float p0, s p1, s[] p2) {
        if (0 >= r0) {
            // jump to target [offset 17]
        }
        if (r5 == null || r5 == 0) {
            // jump to target [offset 6]
        }
        float var7 = Math.max(-1082130432, p2[idx].z);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        if (this.v2 == null || this.v2 == 0) {
            // jump to target [offset 25]
        }
        p var14 = this.F0();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 19]
        }
        float var18 = var14.h(p1.v, p1.w);
        if (p1.w == null || p1.w == 0) {
            // jump to target [offset 6]
        }
        float var22 = Math.max(-1082130432, var18);
        return var22;
        return -1082130432;
    }

    public void I2(long p0) {
        this.V1(p0, r4);
        this.B2(this.A2);
        this.J1.e = this.J1.e;
        this.z2();
        this.m1(p0, r4);
        return;
    }

    public boolean J1(g p0) {
        boolean var1 = this.w2(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = this.v2(p0);
        if (this.b2 == null || this.b2 == 0) {
            // jump to target [offset 25]
        }
        long var10 = this.b2.c(p0.o0, r5);
        if (this.b2 == null || this.b2 == 0) {
            // jump to target [offset 10]
        }
        if (this.b2 >= 0) {
            // jump to target [offset 4]
        }
        if (var6 != null && var6 != 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var24 = p0.m();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var29 = p0.r();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 7]
        }
        p0.j();
        if (this.Z1 == null || this.Z1 == 0) {
            // jump to target [offset 96]
        }
        p var37 = this.F0();
        Object var38 = a.e(var37);
        boolean var39 = var38.b.equals("video/av01");
        if (var39 == null || var39 == 0) {
            // jump to target [offset 76]
        }
        if (p0.Z == null || p0.Z == 0) {
            // jump to target [offset 72]
        }
        if (var6 != null && var6 != 0) {
            // jump to target [offset 9]
        }
        if (this.K2 > 0) {
            // jump to target [offset 3]
        }
        ByteBuffer var52 = p0.Z.asReadOnlyBuffer();
        Buffer var53 = var52.flip();
        int var54 = this.Z1.d(var52, 1);
        if (var54 != null && var54 != 0) {
            // jump to target [offset 6]
        }
        p0.j();
        int var59 = var52.limit();
        if (var54 == var59) {
            // jump to target [offset 37]
        }
        Object var63 = a.e(this.e2);
        int var64 = var52.capacity();
        if (var63.c >= var64) {
            // jump to target [offset 20]
        }
        boolean var68 = p0.w();
        if (var68 != null && var68 != 0) {
            // jump to target [offset 14]
        }
        Object var72 = a.e(p0.Z);
        Buffer var73 = var72.position(var54);
        if (var72 == null || var72 == 0) {
            // jump to target [offset 28]
        }
        if (var6 == null || var6 == 0) {
            // jump to target [offset 10]
        }
        this.J1.d = this.J1.d;
        return var72;
        Long var82 = Long.valueOf(this.J1.o0, var63.c);
        boolean var83 = this.c2.add(var82);
        this.K2 = this.K2;
        return var72;
    }

    public List K0(w p0, s p1, boolean p2) {
        List var1 = k.p2(this.S1, p0, p1, p2, this.D2);
        List var2 = b0.o(var1, p1);
        return var2;
    }

    public final boolean K1() {
        s var1 = this.G0();
        if (this.v2 != null && this.v2 != 0) {
            // jump to target [offset 7]
        }
        boolean var5 = super.K1();
        return var5;
        if (this.v2.f == null || this.v2.f == 0) {
            // jump to target [offset 38]
        }
        if (this.w2 != null && this.w2 != 0) {
            // jump to target [offset 34]
        }
        if (this.D2 != null && this.D2 != 0) {
            // jump to target [offset 30]
        }
        if (var5 == null || var5 == 0) {
            // jump to target [offset 6]
        }
        if (var5.q > 0) {
            // jump to target [offset 24]
        }
        boolean var22 = this.U0();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 18]
        }
        long var26 = this.M0();
        if (r4 == null || r4 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public boolean L1(p p0) {
        boolean var1 = this.u2(p0);
        return var1;
    }

    public l$a N0(p p0, s p1, MediaCrypto p2, float p3) {
        s[] var1 = this.P();
        k$e var2 = this.o2(p0, p1, var1);
        this.e2 = var2;
        if (this.D2 == null || this.D2 == 0) {
            // jump to target [offset 9]
        }
        MediaFormat var7 = this.s2(p1, p0.c, var2, p3, this.W1, 0);
        Surface var8 = this.t2(p0);
        this.E2(var7);
        l$a var10 = l$a.b(p0, var7, p1, var8, p2);
        return var10;
    }

    public final boolean N1() {
        p var1 = this.F0();
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 26]
        }
        if (var1 == null || var1 == 0) {
            // jump to target [offset 24]
        }
        boolean var8 = var1.a.equals("c2.mtk.avc.decoder");
        if (var8 != null && var8 != 0) {
            // jump to target [offset 12]
        }
        boolean var12 = var1.a.equals("c2.mtk.hevc.decoder");
        if (var12 == null || var12 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        boolean var17 = super.N1();
        return var17;
    }

    public void N2(l p0, int p1, long p2, long p3) {
        h0.a("releaseOutputBuffer");
        p0.i(p1, p3, r6);
        h0.b();
        this.J1.e = this.J1.e;
        this.t2 = 0;
        if (this.h2 != null && this.h2 != 0) {
            // jump to target [offset 10]
        }
        this.B2(this.A2);
        this.z2();
        return;
    }

    public int Q1(w p0, s p1) {
        int var1 = k.a3(this.S1, p0, p1);
        return var1;
    }

    public void R2(l p0, Surface p1) {
        p0.p(p1);
        return;
    }

    public void S0(g p0) {
        if (this.g2 != null && this.g2 != 0) {
            // jump to target [offset 3]
        }
        Object var4 = a.e(p0.p0);
        int var5 = var4.remaining();
        if (var5 < 7) {
            // jump to target [offset 69]
        }
        byte var9 = var4.get();
        short var10 = var4.getShort();
        short var11 = var4.getShort();
        byte var12 = var4.get();
        byte var13 = var4.get();
        Buffer var14 = var4.position(0);
        if (var9 != -75) {
            // jump to target [offset 41]
        }
        if (var10 != 60) {
            // jump to target [offset 37]
        }
        if (var11 != 1) {
            // jump to target [offset 34]
        }
        if (var12 != 4) {
            // jump to target [offset 31]
        }
        if (var13 == null || var13 == 0) {
            // jump to target [offset 4]
        }
        if (var13 != 1) {
            // jump to target [offset 27]
        }
        int var33 = var4.remaining();
        ByteBuffer var34 = var4.get(new byte[var33]);
        Buffer var35 = var4.position(0);
        l var36 = this.D0();
        Object var37 = a.e(var36);
        k.O2(var37, new byte[var33]);
        return;
    }

    public void S2(List p0) {
        boolean var1 = p0.equals(q0.a);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 19]
        }
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 24]
        }
        boolean var8 = this.h2.z();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        this.h2.g();
        return;
        this.k2 = this.h2;
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 5]
        }
        this.h2.v(this.h2);
        return;
    }

    public void T() {
        this.B2 = 0;
        this.I2 = -9223372036854775807L;
        this.F2();
        this.o2 = 0;
        this.F2 = 0;
        this.w2 = 1;
        super.T();
        this.U1.m(this.J1);
        this.U1.D(s0.e);
        return;
        this.U1.m(this.J1);
        this.U1.D(s0.e);
        throw this.U1;
    }

    public boolean T2(long p0, long p1, boolean p2) {
        if (r0 >= 0) {
            // jump to target [offset 6]
        }
        if (p2 != null && p2 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void U(boolean p0, boolean p1) {
        super.U(p0, p1);
        t var2 = this.K();
        if (var2.b == null || var2.b == 0) {
            // jump to target [offset 9]
        }
        if (this.E2 == null || this.E2 == 0) {
            // jump to target [offset 3]
        }
        a.g(1);
        if (this.D2 == var2.b) {
            // jump to target [offset 7]
        }
        this.D2 = var2.b;
        this.v1();
        this.U1.o(this.J1);
        if (this.i2 != null && this.i2 != 0) {
            // jump to target [offset 29]
        }
        if (this.k2 == null || this.k2 == 0) {
            // jump to target [offset 23]
        }
        if (this.h2 != null && this.h2 != 0) {
            // jump to target [offset 19]
        }
        p var25 = this.g2(this.S1, this.X1);
        var25.U(1);
        g0 var27 = var25.F(0);
        this.h2 = var27;
        this.i2 = 1;
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 13]
        }
        this.f2();
        this.j2 = this.h2;
        this.x0();
        return;
        f var37 = this.J();
        this.X1.m(var37);
        this.X1.j(this.X1);
        return;
    }

    public boolean U2(long p0, long p1, boolean p2) {
        if (r0 >= 0) {
            // jump to target [offset 6]
        }
        if (p2 != null && p2 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void V() {
        super.V();
        return;
    }

    public boolean V2(long p0, long p1) {
        if (r2 >= 0) {
            // jump to target [offset 11]
        }
        if (-30000L <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void W(long p0, boolean p1) {
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 8]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 6]
        }
        this.h2.u(1);
        super.W(p0, r4, p1);
        if (this.h2 != null && this.h2 != 0) {
            // jump to target [offset 7]
        }
        this.X1.k();
        if (this.b2 == null || this.b2 == 0) {
            // jump to target [offset 5]
        }
        this.b2.d();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 15]
        }
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 6]
        }
        this.h2.w(0);
        this.X1.e(0);
        this.F2();
        this.t2 = 0;
        return;
    }

    public boolean W2() {
        return 1;
    }

    public void X() {
        super.X();
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 9]
        }
        if (this.T1 == null || this.T1 == 0) {
            // jump to target [offset 5]
        }
        this.h2.c();
        return;
    }

    public boolean X2(p p0) {
        if (Build$VERSION.SDK_INT < 35) {
            // jump to target [offset 8]
        }
        if (p0.k == null || p0.k == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean Y2(p p0) {
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 28]
        }
        if (this.D2 != null && this.D2 != 0) {
            // jump to target [offset 24]
        }
        boolean var7 = this.e2(p0.a);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 16]
        }
        if (p0.g == null || p0.g == 0) {
            // jump to target [offset 10]
        }
        boolean var14 = l.b(this.S1);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void Z() {
        super.Z();
        this.i2 = 0;
        this.H2 = -9223372036854775807L;
        this.L2();
        return;
        this.i2 = 0;
        this.H2 = -9223372036854775807L;
        this.L2();
        throw r3;
    }

    public void Z2(l p0, int p1, long p2) {
        h0.a("skipVideoBuffer");
        p0.l(p1, 0);
        h0.b();
        this.J1.f = this.J1.f;
        return;
    }

    public void a0() {
        super.a0();
        this.s2 = 0;
        f var3 = this.J();
        long var4 = var3.e();
        this.r2 = var4;
        this.x2 = 0L;
        this.y2 = 0;
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 6]
        }
        this.h2.l();
        return;
        this.X1.h();
        return;
    }

    public boolean b() {
        boolean var1 = super.b();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 8]
        }
        boolean var8 = this.h2.b();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void b0() {
        this.y2();
        this.A2();
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 6]
        }
        this.h2.k();
        this.X1.i();
        if (this.b2 == null || this.b2 == 0) {
            // jump to target [offset 5]
        }
        this.b2.d();
        super.b0();
        return;
    }

    public void c0(s[] p0, long p1, long p2, d0$b p3) {
        super.c0(p0, p1, r3, p2, r5, p3);
        this.e3(p3);
        if (this.b2 == null || this.b2 == 0) {
            // jump to target [offset 5]
        }
        this.b2.d();
        return;
    }

    public void c3(int p0, int p1) {
        this.J1.h = this.J1.h;
        this.J1.g = this.J1.g;
        this.s2 = this.s2;
        this.t2 = this.t2;
        int var5 = Math.max(this.t2, this.J1.i);
        this.J1.i = var5;
        if (this.V1 <= 0) {
            // jump to target [offset 9]
        }
        if (this.s2 < this.V1) {
            // jump to target [offset 5]
        }
        this.y2();
        return;
    }

    public void d2(g0 p0, int p1, s p2, int p3) {
        if (this.k2 == null || this.k2 == 0) {
            // jump to target [offset 4]
        }
        x var4 = x.z();
        long var5 = this.P0();
        p0.j(p1, p2, var5, r5, p3, this.k2);
        return;
    }

    public boolean e2(String p0) {
        boolean var1 = p0.startsWith("OMX.google");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        if (k.M2 != null && k.M2 != 0) {
            // jump to target [offset 14]
        }
        boolean var9 = k.k2();
        k.N2 = var9;
        k.M2 = 1;
        return k.N2;
        throw 1;
    }

    public void f(long p0, long p1) {
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 16]
        }
        this.h2.f(p0, r3, p1, r5);
        s var5 = this.H(p0, p0.q, 7001);
        throw var5;
        super.f(var5, p0.q, 7001, r5);
        return;
    }

    public boolean f1(s p0) {
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 23]
        }
        boolean var4 = this.h2.z();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 17]
        }
        boolean var8 = this.h2.m(p0);
        return var8;
        s var10 = this.H(this.h2, var8, 7000);
        throw var10;
        return 1;
    }

    public void f3(long p0) {
        this.J1.a(p0, r4);
        this.x2 = this.x2;
        this.y2 = this.y2;
        return;
    }

    public void g1(Exception p0) {
        s.d("MediaCodecVideoRenderer", "Video codec error", p0);
        this.U1.C(p0);
        return;
    }

    public p g2(Context p0, w p1) {
        new p$b(p0, p1);
        p$b var2 = new p$b(p0, p1).h(1);
        f var3 = this.J();
        p$b var4 = var2.g(var3);
        p var5 = var4.f();
        return var5;
    }

    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    public void h1(String p0, l$a p1, long p2, long p3) {
        this.U1.k(p0, p2, r4, p3, r6);
        boolean var2 = this.e2(p0);
        this.f2 = var2;
        p var4 = this.F0();
        Object var5 = a.e(var4);
        boolean var6 = var5.r();
        this.g2 = var6;
        this.F2();
        return;
    }

    public void h2(l p0) {
        p0.h();
        return;
    }

    public boolean i(long p0, long p1, long p2, boolean p3, boolean p4) {
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 11]
        }
        if (this.T1 == null || this.T1 == 0) {
            // jump to target [offset 7]
        }
        long var7 = this.l2();
        boolean var8 = this.T2(p0, r2, p2, r4, p3);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 10]
        }
        boolean var12 = this.x2(p1, r10, p4);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void i1(String p0) {
        this.U1.l(p0);
        return;
    }

    public boolean isReady() {
        boolean var1 = super.isReady();
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 7]
        }
        boolean var5 = this.h2.x(var1);
        return var5;
        if (var5 == null || var5 == 0) {
            // jump to target [offset 14]
        }
        l var10 = this.D0();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 6]
        }
        if (this.D2 == null || this.D2 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        boolean var18 = this.X1.d(1);
        return var18;
    }

    public c j1(p p0) {
        c var1 = super.j1(p0);
        Object var2 = a.e(p0.b);
        this.U1.p(var2, var1);
        if (this.b2 == null || this.b2 == 0) {
            // jump to target [offset 5]
        }
        this.b2.d();
        return var1;
    }

    public void j2(l p0, int p1, long p2) {
        h0.a("dropVideoBuffer");
        p0.l(p1, 0);
        h0.b();
        this.c3(0, 1);
        return;
    }

    public c k0(p p0, s p1, s p2) {
        c var1 = p0.e(p1, p2);
        Object var2 = a.e(this.e2);
        if (p2.v > var2.a) {
            // jump to target [offset 8]
        }
        if (p2.w <= var2.b) {
            // jump to target [offset 4]
        }
        int var9 = k.q2(p0, p2);
        if (var9 <= var2.c) {
            // jump to target [offset 4]
        }
        if (var1.e == null || var1.e == 0) {
            // jump to target [offset 7]
        }
        new c(p0.a, p1, p2, var1.d, var1.e);
        return new c(p0.a, p1, p2, var1.d, var1.e);
    }

    public void k1(s p0, MediaFormat p1) {
        l var1 = this.D0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        var1.n(this.p2);
        if (this.D2 == null || this.D2 == 0) {
            // jump to target [offset 7]
        }
        Object var9 = a.e(p0.v);
        boolean var10 = p0.v.containsKey("crop-right");
        if (var10 == null || var10 == 0) {
            // jump to target [offset 22]
        }
        boolean var14 = p0.v.containsKey("crop-left");
        if (var14 == null || var14 == 0) {
            // jump to target [offset 16]
        }
        boolean var18 = p0.v.containsKey("crop-bottom");
        if (var18 == null || var18 == 0) {
            // jump to target [offset 10]
        }
        boolean var22 = p0.v.containsKey("crop-top");
        if (var22 == null || var22 == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 13]
        }
        int var29 = p0.v.getInteger("crop-right");
        int var30 = p0.v.getInteger("crop-left");
        int var31 = p0.v.getInteger("width");
        if (0 == null || 0 == 0) {
            // jump to target [offset 14]
        }
        int var35 = p0.v.getInteger("crop-bottom");
        int var36 = p0.v.getInteger("crop-top");
        int var37 = var35.getInteger("height");
        if (p0.A == 90) {
            // jump to target [offset 6]
        }
        if (p0.A != 270) {
            // jump to target [offset 9]
        }
        new s0(var37, var31, p0.B);
        this.A2 = new s0(var37, var31, p0.B);
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 35]
        }
        if (this.J2 == null || this.J2 == 0) {
            // jump to target [offset 31]
        }
        s$b var52 = p0.b();
        s$b var53 = var52.F0(var37);
        s$b var54 = var53.h0(var31);
        s$b var55 = var54.u0(p0.B);
        s var56 = var55.P();
        this.d2(this.h2, 1, var56, this.j2);
        this.j2 = 2;
        this.X1.n(2.z);
        this.J2 = 0;
        return;
    }

    public long l2() {
        return this.H2;
    }

    public void m() {
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 18]
        }
        if (this.j2 == null || this.j2 == 0) {
            // jump to target [offset 10]
        }
        if (this.j2 != 1) {
            // jump to target [offset 3]
        }
        this.h2.A();
        return;
        this.j2 = 0;
        return;
        this.X1.a();
        return;
    }

    public void m1(long p0) {
        super.m1(p0, r2);
        if (this.D2 != null && this.D2 != 0) {
            // jump to target [offset 8]
        }
        this.u2 = this.u2;
        return;
    }

    public void n1() {
        super.n1();
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 32]
        }
        this.h2.q();
        if (r4 != null && r4 != 0) {
            // jump to target [offset 8]
        }
        long var9 = this.P0();
        this.H2 = var9;
        long var11 = this.l2();
        this.h2.o(var11, -9223372036854775807L);
        this.X1.j(2);
        this.J2 = 1;
        this.F2();
        return;
    }

    public void o1(g p0) {
        if (this.Z1 == null || this.Z1 == 0) {
            // jump to target [offset 31]
        }
        p var4 = this.F0();
        Object var5 = a.e(var4);
        boolean var6 = var5.b.equals("video/av01");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 11]
        }
        if (p0.Z == null || p0.Z == 0) {
            // jump to target [offset 7]
        }
        this.Z1.b(p0.Z);
        this.K2 = 0;
        int var15 = this.E0(p0);
        if (Build$VERSION.SDK_INT < 34) {
            // jump to target [offset 6]
        }
        if (var15 != null && var15 != 0) {
            // jump to target [offset 12]
        }
        if (this.D2 != null && this.D2 != 0) {
            // jump to target [offset 8]
        }
        this.u2 = this.u2;
        if (Build$VERSION.SDK_INT >= 23) {
            // jump to target [offset 11]
        }
        if (this.D2 == null || this.D2 == 0) {
            // jump to target [offset 7]
        }
        this.I2(p0.o0, Build$VERSION.SDK_INT);
        return;
    }

    public k$e o2(p p0, s p1, s[] p2) {
        int var1 = k.q2(p0, p1);
        if (r3 != 1) {
            // jump to target [offset 26]
        }
        if (var1 == -1) {
            // jump to target [offset 18]
        }
        int var8 = k.m2(p0, p1);
        if (var8 == -1) {
            // jump to target [offset 12]
        }
        int var12 = Math.min(p1, var8);
        new k$e(p1.v, p1.w, var12);
        return new k$e(p1.v, p1.w, var12);
        if (0 >= r3) {
            // jump to target [offset 68]
        }
        if (p1.E == null || p1.E == 0) {
            // jump to target [offset 20]
        }
        if (1069547520[idx].E != null && 1069547520[idx].E != 0) {
            // jump to target [offset 16]
        }
        s$b var24 = 1069547520[idx].b();
        s$b var25 = var24.V(p1.E);
        s var26 = var25.P();
        c var27 = new k$e(p1.v, p1.w, var12).e(p1, var26);
        if (var27.d == null || var27.d == 0) {
            // jump to target [offset 33]
        }
        if (var26.v == -1) {
            // jump to target [offset 9]
        }
        if (var26.w != -1) {
            // jump to target [offset 3]
        }
        int var37 = Math.max(p1.v, var26.v);
        int var38 = Math.max(p1.w, var26.w);
        int var39 = k.q2(new k$e(p1.v, p1.w, var12), var26);
        int var40 = Math.max(var12, var39);
        if (0 == null || 0 == 0) {
            // jump to target [offset 94]
        }
        new StringBuilder("Resolutions unknown. Codec max resolution: ");
        StringBuilder var45 = new StringBuilder("Resolutions unknown. Codec max resolution: ").append(var37);
        StringBuilder var46 = new StringBuilder("Resolutions unknown. Codec max resolution: ").append("x");
        StringBuilder var47 = new StringBuilder("Resolutions unknown. Codec max resolution: ").append(var38);
        String var48 = new StringBuilder("Resolutions unknown. Codec max resolution: ").toString();
        s.h("MediaCodecVideoRenderer", var48);
        Point var50 = k.n2(new k$e(p1.v, p1.w, var12), p1);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 61]
        }
        int var54 = Math.max(var37, var50.x);
        int var55 = Math.max(var38, var50.y);
        s$b var56 = p1.b();
        s$b var57 = var56.F0(var54);
        s$b var58 = var57.h0(var55);
        s var59 = var58.P();
        int var60 = k.m2(new k$e(p1.v, p1.w, var12), var59);
        int var61 = Math.max(var40, var60);
        new StringBuilder("Codec max resolution adjusted to: ");
        StringBuilder var63 = new StringBuilder("Codec max resolution adjusted to: ").append(var54);
        StringBuilder var64 = new StringBuilder("Codec max resolution adjusted to: ").append("x");
        StringBuilder var65 = new StringBuilder("Codec max resolution adjusted to: ").append(var55);
        String var66 = new StringBuilder("Codec max resolution adjusted to: ").toString();
        s.h("MediaCodecVideoRenderer", var66);
        new k$e(var54, var55, var61);
        return new k$e(var54, var55, var61);
    }

    public o q0(Throwable p0, p p1) {
        new j(p0, p1, this.l2);
        return new j(p0, p1, this.l2);
    }

    public boolean r1(long p0, long p1, l p2, ByteBuffer p3, int p4, int p5, int p6, long p7, boolean p8, boolean p9, s p10) {
        Object var1 = a.e(p2);
        long var2 = this.O0();
        this.d3(p7, r7);
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 21]
        }
        if (p8 == null || p8 == 0) {
            // jump to target [offset 8]
        }
        if (p9 != null && p9 != 0) {
            // jump to target [offset 6]
        }
        this.Z2(p2, p4, var2, r5);
        return 1;
        new k$b(this, p2, p4, var2, r5);
        boolean var16 = this.h2.n(p7, r7, new k$b(this, p2, p4, var2, r5));
        return var16;
        long var18 = this.P0();
        int var19 = this.X1.c(p7, p2, p0, var2, p1, p7, var18, this.h2, p8, p9, this.Y1);
        if (this.b2 == null || this.b2 == 0) {
            // jump to target [offset 15]
        }
        if (var19 == 5) {
            // jump to target [offset 13]
        }
        if (var19 == 4) {
            // jump to target [offset 11]
        }
        long var29 = this.Y1.f();
        this.b2.b(p7, p2, var29, var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 78]
        }
        if (var19 == 1) {
            // jump to target [offset 54]
        }
        if (var19 == 2) {
            // jump to target [offset 36]
        }
        if (var19 == 3) {
            // jump to target [offset 18]
        }
        if (var19 == 4) {
            // jump to target [offset 14]
        }
        if (var19 != 5) {
            // jump to target [offset 3]
        }
        String var49 = String.valueOf(var19);
        d.u(var49);
        return 0;
        return 0;
        this.Z2(p2, p4, var2, 5);
        long var54 = this.Y1.f();
        this.f3(var54, 3);
        return 1;
        this.j2(p2, p4, var2, 5);
        long var58 = this.Y1.f();
        this.f3(var58, 3);
        return 1;
        Object var61 = a.i(p2);
        this.K2(var61, p4, var2, p2, p10);
        return 1;
        f var64 = this.J();
        long var65 = var64.nanoTime();
        this.G2(var2, p7, var65, p8, p10);
        this.M2(p2, p4, var2, p8, var65, p10);
        long var68 = this.Y1.f();
        this.f3(var68, this.b2);
        return 1;
    }

    public MediaFormat s2(s p0, String p1, k$e p2, float p3, boolean p4, int p5) {
        new MediaFormat();
        new MediaFormat().setString("mime", p1);
        new MediaFormat().setInteger("width", p0.v);
        new MediaFormat().setInteger("height", p0.w);
        v.e(new MediaFormat(), p0.r);
        v.c(new MediaFormat(), "frame-rate", p0.z);
        v.d(new MediaFormat(), "rotation-degrees", p0.A);
        v.b(new MediaFormat(), p0.E);
        boolean var9 = "video/dolby-vision".equals(p0.o);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 21]
        }
        Pair var13 = b0.j(p0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 15]
        }
        int var17 = var13.first.intValue();
        v.d(new MediaFormat(), "profile", var17);
        new MediaFormat().setInteger("max-width", p2.a);
        new MediaFormat().setInteger("max-height", p2.b);
        v.d(new MediaFormat(), "max-input-size", p2.c);
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 18]
        }
        new MediaFormat().setInteger("priority", 0);
        if (-1082130432 == null || -1082130432 == 0) {
            // jump to target [offset 7]
        }
        new MediaFormat().setFloat("operating-rate", p3);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 12]
        }
        new MediaFormat().setInteger("no-post-process", 1);
        new MediaFormat().setInteger("auto-frc", 0);
        if (p5 == null || p5 == 0) {
            // jump to target [offset 12]
        }
        new MediaFormat().setFeatureEnabled("tunneled-playback", 1);
        new MediaFormat().setInteger("audio-session-id", p5);
        if (Build$VERSION.SDK_INT < 35) {
            // jump to target [offset 14]
        }
        int var43 = Math.max(0, this.C2);
        new MediaFormat().setInteger("importance", var43);
        return new MediaFormat();
    }

    public void v(float p0, float p1) {
        super.v(p0, p1);
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 6]
        }
        this.h2.h(p0);
        this.X1.p(p0);
        if (this.b2 == null || this.b2 == 0) {
            // jump to target [offset 5]
        }
        this.b2.e(p0);
        return;
    }

    public boolean w(long p0, long p1, boolean p2) {
        boolean var1 = this.U2(p0, r2, p1, r4, p2);
        return var1;
    }

    public void w1() {
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 5]
        }
        this.h2.q();
        return;
    }

    public boolean x2(long p0, boolean p1) {
        int var1 = this.g0(p0, r5);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 24]
        }
        this.J1.d = this.J1.d;
        this.J1.f = this.J1.f;
        int var11 = this.c2.size();
        this.J1.d = var11;
        this.J1.j = this.J1.j;
        int var14 = this.c2.size();
        this.c3(var14, this.u2);
        boolean var16 = this.A0();
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 5]
        }
        this.h2.u(0);
        return 1;
    }

    public void y1() {
        super.y1();
        this.c2.clear();
        this.u2 = 0;
        this.K2 = 0;
        this.w2 = 0;
        if (this.Z1 == null || this.Z1 == 0) {
            // jump to target [offset 5]
        }
        this.Z1.c();
        return;
    }

    public void z(int p0, Object p1) {
        if (p0 == 1) {
            // jump to target [offset 228]
        }
        if (p0 == 7) {
            // jump to target [offset 209]
        }
        if (p0 == 10) {
            // jump to target [offset 181]
        }
        if (p0 == 4) {
            // jump to target [offset 154]
        }
        if (p0 == 5) {
            // jump to target [offset 125]
        }
        if (p0 == 13) {
            // jump to target [offset 111]
        }
        if (p0 == 14) {
            // jump to target [offset 71]
        }
        super.z(p0, p1);
        return;
        if (this.v2 == null || this.v2 == 0) {
            // jump to target [offset 8]
        }
        if (this.v2.d == null || this.v2.d == 0) {
            // jump to target [offset 4]
        }
        this.v2 = p1;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        if (p1.d == null || p1.d == 0) {
            // jump to target [offset 3]
        }
        if (0 == 0) {
            // jump to target [offset 173]
        }
        boolean var40 = this.S1();
        return;
        this.P2(0);
        Object var43 = a.e(p1.d);
        var43.z(0, this.l2);
        return;
        Object var46 = a.e(var43);
        int var47 = var46.intValue();
        this.C2 = var47;
        this.b3();
        return;
        Object var51 = a.e(var43);
        int var52 = var51.b();
        if (var52 == null || var52 == 0) {
            // jump to target [offset 125]
        }
        int var56 = var51.a();
        if (var56 == null || var56 == 0) {
            // jump to target [offset 119]
        }
        this.n2 = var51;
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 113]
        }
        Object var64 = a.i(this.l2);
        this.h2.t(var64, var51);
        return;
        Object var67 = a.e(this.h2);
        this.S2(var67);
        return;
        Object var70 = a.e(this.h2);
        int var71 = var70.intValue();
        this.q2 = var71;
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 6]
        }
        this.h2.r(var71);
        return;
        this.X1.l(var71);
        return;
        Object var80 = a.e(this.X1);
        int var81 = var80.intValue();
        this.p2 = var81;
        l var83 = this.D0();
        if (var83 == null || var83 == 0) {
            // jump to target [offset 47]
        }
        var83.n(this.p2);
        return;
        Object var89 = a.e(this.p2);
        int var90 = var89.intValue();
        if (this.E2 == var90) {
            // jump to target [offset 27]
        }
        this.E2 = var90;
        if (this.D2 == null || this.D2 == 0) {
            // jump to target [offset 21]
        }
        this.v1();
        return;
        Object var100 = a.e(this.E2);
        this.G2 = var100;
        if (this.h2 == null || this.h2 == 0) {
            // jump to target [offset 5]
        }
        this.h2.y(var100);
        return;
        this.P2(this.h2);
        return;
    }
}
