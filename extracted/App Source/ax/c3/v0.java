// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.v0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.exoplayer.d1;
import ax.f3.p;
import ax.g3.b;
import ax.g3.k;
import ax.g3.m;
import ax.h3.d;
import ax.j2.s;
import ax.k3.h0;
import ax.k3.m0;
import ax.k3.p;
import ax.m2.i;
import ax.o2.f;
import ax.p2.g;
import ax.s2.p;
import ax.s2.w;
import ax.v2.l;
import ax.x3.b;
import java.io.IOException;
import java.util.Map;

final class v0 implements c0, p, m$b, m$f, a1$d {

    private static final Map a1;
    private static final s b1;
    private final Runnable A0;
    private final Handler B0;
    private c0$a C0;
    private b D0;
    private a1[] E0;
    private v0$e[] F0;
    private boolean G0;
    private boolean H0;
    private boolean I0;
    private boolean J0;
    private v0$f K0;
    private h0 L0;
    private long M0;
    private boolean N0;
    private int O0;
    private boolean P0;
    private boolean Q0;
    private boolean R0;
    private int S0;
    private boolean T0;
    private long U0;
    private long V0;
    private boolean W0;
    private final f X;
    private int X0;
    private final l Y;
    private boolean Y0;
    private final k Z;
    private boolean Z0;
    private final l0$a n0;
    private final k$a o0;
    private final v0$c p0;
    private final Uri q;
    private final b q0;
    private final String r0;
    private final long s0;
    private final int t0;
    private final s u0;
    private final long v0;
    private final m w0;
    private final q0 x0;
    private final i y0;
    private final Runnable z0;

    static {
        Map var1 = v0.N();
        v0.a1 = var1;
        new s$b();
        s$b var4 = new s$b().j0("icy");
        s$b var5 = var4.y0("application/x-icy");
        s var6 = var5.P();
        v0.b1 = var6;
        return;
    }

    public v0(Uri p0, f p1, q0 p2, l p3, k$a p4, k p5, l0$a p6, v0$c p7, b p8, String p9, int p10, int p11, s p12, long p13, d p14) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p3;
        new Object().o0 = p4;
        new Object().Z = p5;
        new Object().n0 = p6;
        new Object().p0 = p7;
        new Object().q0 = p8;
        new Object().r0 = p9;
        new Object().s0 = p0;
        new Object().t0 = p11;
        new Object().u0 = p12;
        if (p14 == null || p14 == 0) {
            // jump to target [offset 8]
        }
        new m(p14);
        new m("ProgressiveMediaPeriod");
        new Object().w0 = new m("ProgressiveMediaPeriod");
        new Object().x0 = p2;
        new Object().v0 = p13;
        new i();
        new Object().y0 = new i();
        new s0(new Object());
        new Object().z0 = new s0(new Object());
        new t0(new Object());
        new Object().A0 = new t0(new Object());
        Handler var28 = l0.A();
        new Object().B0 = var28;
        new Object().F0 = new v0$e[0];
        new Object().E0 = new a1[0];
        new Object().V0 = -9223372036854775807L;
        new Object().O0 = 1;
        return;
    }

    public static long A(v0 p0) {
        return p0.s0;
    }

    public static Runnable B(v0 p0) {
        return p0.A0;
    }

    public static Handler C(v0 p0) {
        return p0.B0;
    }

    public static long D(v0 p0, boolean p1) {
        long var1 = p0.P(p1);
        return var1;
    }

    public static Map E() {
        return v0.a1;
    }

    public static String F(v0 p0) {
        return p0.r0;
    }

    public static long G(v0 p0) {
        return p0.M0;
    }

    public static void H(v0 p0) {
        p0.b0();
        return;
    }

    public static b I(v0 p0) {
        return p0.D0;
    }

    public static b J(v0 p0, b p1) {
        p0.D0 = p1;
        return p1;
    }

    public static s K() {
        return v0.b1;
    }

    private void L() {
        a.g(this.H0);
        Object var2 = a.e(this.K0);
        Object var3 = a.e(this.L0);
        return;
    }

    private boolean M(v0$b p0, int p1) {
        if (this.T0 != null && this.T0 != 0) {
            // jump to target [offset 61]
        }
        if (this.L0 == null || this.L0 == 0) {
            // jump to target [offset 16]
        }
        long var7 = this.L0.n();
        if (this.L0 == null || this.L0 == 0) {
            // jump to target [offset 3]
        }
        if (this.H0 == null || this.H0 == 0) {
            // jump to target [offset 11]
        }
        boolean var14 = this.n0();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 5]
        }
        this.W0 = 1;
        return 0;
        this.Q0 = this.H0;
        this.U0 = 0L;
        this.X0 = 0;
        if (0 >= -9223372036854775807L) {
            // jump to target [offset 10]
        }
        this.E0[idx].T();
        v0$b.h(p0, 0L, r3, 0L, r3);
        return 1;
        this.X0 = this.E0;
        return 1;
    }

    private static Map N() {
        new HashMap();
        Object var2 = new HashMap().put("Icy-MetaData", "1");
        Map var3 = DesugarCollections.unmodifiableMap(new HashMap());
        return var3;
    }

    private int O() {
        if (0 >= r1) {
            // jump to target [offset 12]
        }
        int var4 = this.E0[idx].E();
        return 0;
    }

    private long P(boolean p0) {
        if (0 >= this.E0) {
            // jump to target [offset 33]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 16]
        }
        Object var7 = a.e(this.K0);
        if (var7.c[idx] == null || var7.c[idx] == 0) {
            // jump to target [offset 14]
        }
        long var11 = this.E0[idx].x();
        long var12 = Math.max(-9223372036854775808L, r1, var11, r4);
        return var12;
    }

    private boolean R() {
        if (r4 == null || r4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void T() {
        if (this.Z0 != null && this.Z0 != 0) {
            // jump to target [offset 13]
        }
        Object var4 = a.e(this.C0);
        var4.f(this);
        return;
    }

    private void U() {
        this.T0 = 1;
        return;
    }

    private void V(h0 p0) {
        this.k0(p0);
        return;
    }

    private void W() {
        if (this.Z0 != null && this.Z0 != 0) {
            // jump to target [offset 287]
        }
        if (this.H0 != null && this.H0 != 0) {
            // jump to target [offset 283]
        }
        if (this.G0 == null || this.G0 == 0) {
            // jump to target [offset 279]
        }
        if (this.L0 != null && this.L0 != 0) {
            // jump to target [offset 4]
        }
        if (0 >= r1) {
            // jump to target [offset 15]
        }
        s var16 = this.E0[idx].D();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 4]
        }
        boolean var20 = this.y0.d();
        if (0 >= this.E0) {
            // jump to target [offset 173]
        }
        s var24 = this.E0[idx].D();
        Object var25 = a.e(var24);
        boolean var26 = z.o(var25.o);
        if (var26 != null && var26 != 0) {
            // jump to target [offset 11]
        }
        boolean var30 = z.s(var25.o);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 3]
        }
        array[idx] = 1;
        this.I0 = 1;
        boolean var36 = z.q(var25.o);
        if (r13 == null || r13 == 0) {
            // jump to target [offset 8]
        }
        if (this.E0 != 1) {
            // jump to target [offset 6]
        }
        if (var36 == null || var36 == 0) {
            // jump to target [offset 4]
        }
        this.J0 = 0;
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 75]
        }
        if (var26 != null && var26 != 0) {
            // jump to target [offset 10]
        }
        if (this.F0[idx].b == null || this.F0[idx].b == 0) {
            // jump to target [offset 36]
        }
        if (var25.l != null && var25.l != 0) {
            // jump to target [offset 12]
        }
        array[idx] = this.D0;
        new y(new y$a[1]);
        array[idx] = this.D0;
        y var62 = new y(new y$a[1]).a(new y$a[1]);
        s$b var63 = var25.b();
        s$b var64 = var63.r0(var62);
        s var65 = var64.P();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 29]
        }
        if (var65.h != -1) {
            // jump to target [offset 24]
        }
        if (var65.i != -1) {
            // jump to target [offset 20]
        }
        if (this.D0.a == -1) {
            // jump to target [offset 16]
        }
        s$b var78 = var65.b();
        s$b var79 = var78.S(this.D0.a);
        s var80 = var79.P();
        int var81 = this.Y.b(var80);
        s var82 = var80.c(var81);
        String var83 = Integer.toString(0);
        array[idx] = var82;
        new k0(var83, new s[1]);
        array[idx] = new k0(var83, new s[1]);
        this.R0 = var82.u;
        new n1(new k0[this.E0]);
        new v0$f(new n1(new k0[this.E0]), new boolean[this.E0]);
        this.K0 = new v0$f(new n1(new k0[this.E0]), new boolean[this.E0]);
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 21]
        }
        if (new n1(new k0[this.E0]) != null && new n1(new k0[this.E0]) != 0) {
            // jump to target [offset 15]
        }
        this.M0 = this.v0;
        new v0$a(this, this.L0);
        this.L0 = new v0$a(this, this.L0);
        this.p0.e(this.M0, new n1(new k0[this.E0]), this.L0, this.N0);
        this.H0 = new s[1];
        Object var102 = a.e(this.C0);
        var102.h(this);
        return;
    }

    private void X(int p0) {
        this.L();
        if (this.K0.d[idx] != null && this.K0.d[idx] != 0) {
            // jump to target [offset 31]
        }
        k0 var5 = this.K0.a.c(p0);
        s var6 = var5.b(0);
        int var7 = z.k(var6.o);
        this.n0.j(var7, var6, 0, 0, this.U0, r9);
        array[idx] = 1;
        return;
    }

    private void Y(int p0) {
        this.L();
        if (this.W0 == null || this.W0 == 0) {
            // jump to target [offset 63]
        }
        if (this.I0 == null || this.I0 == 0) {
            // jump to target [offset 10]
        }
        if (this.K0.b[idx] == null || this.K0.b[idx] == 0) {
            // jump to target [offset 51]
        }
        boolean var11 = this.E0[idx].I(0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        this.V0 = 0L;
        this.W0 = 0;
        this.Q0 = 1;
        this.U0 = 0L;
        this.X0 = 0;
        if (0 >= 0L) {
            // jump to target [offset 10]
        }
        this.E0[idx].T();
        Object var24 = a.e(this.C0);
        var24.f(this);
        return;
    }

    private void b0() {
        new r0(this);
        boolean var2 = this.B0.post(new r0(this));
        return;
    }

    private m0 g0(v0$e p0) {
        if (0 >= this.E0) {
            // jump to target [offset 20]
        }
        boolean var4 = p0.equals(this.F0[idx]);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 7]
        }
        return this.E0[idx];
        if (this.G0 == null || this.G0 == 0) {
            // jump to target [offset 34]
        }
        new StringBuilder("Extractor added new track (id=");
        StringBuilder var13 = new StringBuilder("Extractor added new track (id=").append(this.E0[idx].a);
        StringBuilder var14 = new StringBuilder("Extractor added new track (id=").append(") after finishing tracks.");
        String var15 = new StringBuilder("Extractor added new track (id=").toString();
        s.h("ProgressiveMediaPeriod", var15);
        new l();
        return new l();
        a1 var19 = a1.l(this.q0, this.Y, this.o0);
        var19.b0(this);
        Object[] var21 = Arrays.copyOf(this.F0, this.o0);
        array[idx] = new l();
        Object[] var23 = l0.j(var21);
        this.F0 = var23;
        Object[] var25 = Arrays.copyOf(this.E0, this.o0);
        array[idx] = var19;
        Object[] var27 = l0.j(var25);
        this.E0 = var27;
        return var19;
    }

    private boolean j0(boolean[] p0, long p1, boolean p2) {
        if (0 >= this.E0) {
            // jump to target [offset 48]
        }
        int var4 = this.E0[idx].A();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 5]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 3]
        }
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 11]
        }
        int var14 = this.E0[idx].w();
        boolean var15 = this.E0[idx].W(var14);
        boolean var16 = var15.X(p1, r8, this.Y0);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 11]
        }
        if (p0[idx] != null && p0[idx] != 0) {
            // jump to target [offset 6]
        }
        if (this.I0 != null && this.I0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private void k0(h0 p0) {
        if (this.D0 != null && this.D0 != 0) {
            // jump to target [offset 4]
        }
        new h0$b(-9223372036854775807L, r2);
        this.L0 = new h0$b(-9223372036854775807L, r2);
        long var6 = p0.n();
        this.M0 = var6;
        if (this.T0 != null && this.T0 != 0) {
            // jump to target [offset 12]
        }
        long var11 = p0.n();
        if (this.T0 != null && this.T0 != 0) {
            // jump to target [offset 4]
        }
        this.N0 = 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        this.O0 = 7;
        if (this.H0 == null || this.H0 == 0) {
            // jump to target [offset 10]
        }
        this.p0.e(this.M0, 7, p0, 0);
        return;
        this.W();
        return;
    }

    private void m0() {
        new v0$b(this, this.q, this.X, this.x0, this, this.y0);
        if (this.H0 == null || this.H0 == 0) {
            // jump to target [offset 73]
        }
        boolean var5 = this.R();
        a.g(var5);
        if (this == null || this == 0) {
            // jump to target [offset 14]
        }
        if (r7 <= 0) {
            // jump to target [offset 8]
        }
        this.Y0 = 1;
        this.V0 = -9223372036854775807L;
        return;
        Object var16 = a.e(this.L0);
        h0$a var17 = var16.l(this.V0, this.y0);
        v0$b.h(1, var17.a.b, this.q, this.V0, this.y0);
        if (0 >= this.q) {
            // jump to target [offset 12]
        }
        this.E0[idx].Z(this.V0, r8);
        this.V0 = -9223372036854775807L;
        int var24 = this.O();
        this.X0 = var24;
        int var26 = this.Z.d(this.O0);
        long var27 = this.w0.n(1, this, var26);
        return;
    }

    private boolean n0() {
        if (this.Q0 != null && this.Q0 != 0) {
            // jump to target [offset 11]
        }
        boolean var4 = this.R();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static void w(v0 p0, h0 p1) {
        p0.V(p1);
        return;
    }

    public static void x(v0 p0) {
        p0.W();
        return;
    }

    public static void y(v0 p0) {
        p0.T();
        return;
    }

    public static void z(v0 p0) {
        p0.U();
        return;
    }

    public m0 Q() {
        new v0$e(0, 1);
        m0 var2 = this.g0(new v0$e(0, 1));
        return var2;
    }

    public boolean S(int p0) {
        boolean var1 = this.n0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 16]
        }
        boolean var5 = this.E0[idx].I(this.Y0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void Z() {
        int var1 = this.Z.d(this.O0);
        this.w0.k(var1);
        return;
    }

    public boolean a(d1 p0) {
        if (this.Y0 != null && this.Y0 != 0) {
            // jump to target [offset 46]
        }
        boolean var4 = this.w0.h();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 38]
        }
        if (this.W0 != null && this.W0 != 0) {
            // jump to target [offset 34]
        }
        if (this.H0 != null && this.H0 != 0) {
            // jump to target [offset 6]
        }
        if (this.u0 == null || this.u0 == 0) {
            // jump to target [offset 7]
        }
        if (this.S0 != null && this.S0 != 0) {
            // jump to target [offset 3]
        }
        boolean var20 = this.y0.f();
        boolean var21 = this.w0.i();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 6]
        }
        this.m0();
        return 1;
        return 0;
    }

    public void a0(int p0) {
        this.E0[idx].L();
        this.Z();
        return;
    }

    public long b() {
        long var1 = this.d();
        return var1;
    }

    public boolean c() {
        boolean var1 = this.w0.i();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        boolean var5 = this.y0.e();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void c0(v0$b p0, long p1, long p2, boolean p3) {
        x var1 = v0$b.d(p0);
        long var2 = v0$b.e(p0);
        j var3 = v0$b.f(p0);
        Uri var4 = var1.p();
        Map var5 = var1.q();
        long var6 = var1.o();
        new y(var2, r3, var3, var4, var5, p1, r8, p2, r10, var6, r12);
        long var8 = v0$b.e(p0);
        this.Z.c(var8, r3);
        long var10 = v0$b.g(p0);
        this.n0.t(new y(var2, r3, var3, var4, var5, p1, r8, p2, r10, var6, r12), 1, -1, 0, 0, 0, var10, p2, this.M0, var6);
        if (p3 != null && p3 != 0) {
            // jump to target [offset 31]
        }
        if (0 >= this.Z) {
            // jump to target [offset 10]
        }
        this.E0[idx].T();
        if (this.S0 <= 0) {
            // jump to target [offset 13]
        }
        Object var22 = a.e(this.C0);
        var22.f(this);
        return;
    }

    public long d() {
        this.L();
        if (this.Y0 != null && this.Y0 != 0) {
            // jump to target [offset 89]
        }
        if (this.S0 != null && this.S0 != 0) {
            // jump to target [offset 3]
        }
        boolean var8 = this.R();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 5]
        }
        return this.V0;
        if (this.I0 == null || this.I0 == 0) {
            // jump to target [offset 48]
        }
        if (0 >= this.E0) {
            // jump to target [offset 42]
        }
        if (this.K0.b[idx] == null || this.K0.b[idx] == 0) {
            // jump to target [offset 30]
        }
        if (this.K0.c[idx] == null || this.K0.c[idx] == 0) {
            // jump to target [offset 24]
        }
        boolean var25 = this.E0[idx].H();
        if (var25 != null && var25 != 0) {
            // jump to target [offset 14]
        }
        long var29 = this.E0[idx].x();
        long var30 = Math.min(9223372036854775807L, r8, var29, this.K0.b[idx]);
        if (this.E0 != null && this.E0 != 0) {
            // jump to target [offset 6]
        }
        long var34 = this.P(0);
        if (this.E0 != null && this.E0 != 0) {
            // jump to target [offset 5]
        }
        return this.U0;
        return var34;
        return -9223372036854775808L;
    }

    public void d0(v0$b p0, long p1, long p2) {
        if (r6 != null && r6 != 0) {
            // jump to target [offset 33]
        }
        if (this.L0 == null || this.L0 == 0) {
            // jump to target [offset 29]
        }
        long var7 = this.P(1);
        if (r6 != null && r6 != 0) {
            // jump to target [offset 5]
        }
        this.M0 = 0L;
        this.p0.e(0L, r2, this.L0, this.N0);
        x var13 = v0$b.d(p0);
        long var14 = v0$b.e(p0);
        j var15 = v0$b.f(p0);
        Uri var16 = var13.p();
        Map var17 = var13.q();
        long var18 = var13.o();
        new y(var14, r8, var15, var16, var17, p1, r13, p2, r15, var18, r17);
        long var20 = v0$b.e(p0);
        this.Z.c(var20, this.p0);
        long var22 = v0$b.g(p0);
        this.n0.w(new y(var14, r8, var15, var16, var17, p1, r13, p2, r15, var18, r17), 1, -1, 0, 0, 0, var22, p2, this.M0, var18);
        this.Y0 = 1;
        Object var25 = a.e(this.C0);
        var25.f(this);
        return;
    }

    public void e(long p0) {
        return;
    }

    public m$c e0(v0$b p0, long p1, long p2, IOException p3, int p4) {
        x var1 = v0$b.d(p0);
        long var2 = v0$b.e(p0);
        j var3 = v0$b.f(p0);
        Uri var4 = var1.p();
        Map var5 = var1.q();
        long var6 = var1.o();
        new y(var2, r4, var3, var4, var5, p1, r9, p2, r11, var6, r13);
        long var8 = v0$b.g(p0);
        long var9 = l0.G1(var8, var3);
        long var10 = l0.G1(this.M0, var3);
        new b0(1, -1, 0, 0, 0, var9, p2, var10, var6);
        new k$c(new y(var2, r4, var3, var4, var5, p1, r9, p2, r11, var6, r13), new b0(1, -1, 0, 0, 0, var9, p2, var10, var6), p3, p4);
        long var13 = this.Z.a(new k$c(new y(var2, r4, var3, var4, var5, p1, r9, p2, r11, var6, r13), new b0(1, -1, 0, 0, 0, var9, p2, var10, var6), p3, p4));
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 7]
        }
        int var17 = this.O();
        if (var17 <= this.X0) {
            // jump to target [offset 6]
        }
        boolean var21 = this.M(p0, var17);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 7]
        }
        m$c var25 = m.g(0, var13, new k$c(new y(var2, r4, var3, var4, var5, p1, r9, p2, r11, var6, r13), new b0(1, -1, 0, 0, 0, var9, p2, var10, var6), p3, p4));
        boolean var26 = m.f.c();
        long var27 = v0$b.g(p0);
        this.n0.y(new y(var2, r4, var3, var4, var5, p1, r9, p2, r11, var6, r13), 1, -1, 0, 0, 0, var27, p2, this.M0, var6, p3, r14);
        if (var26 != null && var26 != 0) {
            // jump to target [offset 11]
        }
        long var32 = v0$b.e(p0);
        this.Z.c(var32, 1);
        return m.f;
    }

    public void f(m$e p0, long p1, long p2, boolean p3) {
        this.c0(p0, p1, r3, p2, r5, p3);
        return;
    }

    public void f0(v0$b p0, long p1, long p2, int p3) {
        x var1 = v0$b.d(p0);
        if (p3 != null && p3 != 0) {
            // jump to target [offset 19]
        }
        long var5 = v0$b.e(p0);
        j var6 = v0$b.f(p0);
        new y(var5, r4, var6, p1, r7);
        long var8 = v0$b.e(p0);
        j var9 = v0$b.f(p0);
        Uri var10 = var1.p();
        Map var11 = var1.q();
        long var12 = var1.o();
        new y(var8, new y(var5, r4, var6, p1, r7), var9, var10, var11, p1, r10, p2, r12, var12, r14);
        long var14 = v0$b.g(p0);
        this.n0.C(new y(var8, new y(var5, r4, var6, p1, r7), var9, var10, var11, p1, r10, p2, r12, var12, r14), 1, -1, 0, 0, 0, var14, r12, this.M0, r14, p3);
        return;
    }

    public void g() {
        if (0 >= r1) {
            // jump to target [offset 10]
        }
        this.E0[idx].R();
        this.x0.c();
        return;
    }

    public void h(h0 p0) {
        new u0(this, p0);
        boolean var2 = this.B0.post(new u0(this, p0));
        return;
    }

    public int h0(int p0, p p1, g p2, int p3) {
        boolean var1 = this.n0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return -3;
        this.X(p0);
        int var7 = this.E0[idx].Q(p1, p2, p3, this.Y0);
        if (var7 != -3) {
            // jump to target [offset 5]
        }
        this.Y(p0);
        return var7;
    }

    public void i(c0$a p0, long p1) {
        this.C0 = p0;
        if (this.u0 == null || this.u0 == 0) {
            // jump to target [offset 45]
        }
        m0 var5 = this.t(this.t0, 3);
        var5.a(this.u0);
        array[idx] = 0L;
        array[idx] = 0L;
        new c0(new long[1], new long[1], -9223372036854775807L, 0L);
        this.k0(new c0(new long[1], new long[1], -9223372036854775807L, 0L));
        this.o();
        this.V0 = p1;
        return;
        boolean var14 = this.y0.f();
        this.m0();
        return;
    }

    public void i0() {
        if (this.H0 == null || this.H0 == 0) {
            // jump to target [offset 16]
        }
        if (0 >= r1) {
            // jump to target [offset 10]
        }
        this.E0[idx].P();
        this.w0.m(this);
        this.B0.removeCallbacksAndMessages(0);
        this.C0 = 0;
        this.Z0 = 1;
        return;
    }

    public m$c j(m$e p0, long p1, long p2, IOException p3, int p4) {
        m$c var1 = this.e0(p0, p1, r3, p2, r5, p3, p4);
        return var1;
    }

    public void k() {
        this.Z();
        if (this.Y0 == null || this.Y0 == 0) {
            // jump to target [offset 15]
        }
        if (this.H0 == null || this.H0 == 0) {
            // jump to target [offset 3]
        }
        a0 var8 = a0.a("Loading finished before preparation is complete.", 0);
        throw var8;
        return;
    }

    public long l(long p0) {
        this.L();
        boolean var2 = this.L0.h();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        this.Q0 = 0;
        if (r4 != null && r4 != 0) {
            // jump to target [offset 4]
        }
        this.U0 = 0L;
        boolean var11 = this.R();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        this.V0 = 0L;
        return 0L;
        if (this.O0 == 7) {
            // jump to target [offset 21]
        }
        if (this.Y0 != null && this.Y0 != 0) {
            // jump to target [offset 10]
        }
        boolean var23 = this.w0.i();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 9]
        }
        boolean var27 = this.j0(this.K0.b, 0L, r7, 0);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 3]
        }
        this.W0 = 0;
        this.V0 = 0L;
        this.Y0 = 0;
        this.R0 = 0;
        boolean var35 = this.w0.i();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 21]
        }
        if (0 >= 0) {
            // jump to target [offset 10]
        }
        this.E0[idx].q();
        this.w0.e();
        return 0L;
        this.w0.f();
        if (0 >= 0) {
            // jump to target [offset 10]
        }
        this.E0[idx].T();
        return 0L;
    }

    public int l0(int p0, long p1) {
        boolean var1 = this.n0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        this.X(0);
        int var7 = this.E0[idx].C(p1, r5, this.Y0);
        this.E0[idx].c0(var7);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 5]
        }
        this.Y(0);
        return var7;
    }

    public long m(long p0, w p1) {
        this.L();
        boolean var2 = this.L0.h();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 5]
        }
        return 0L;
        h0$a var7 = this.L0.l(0L, r11);
        long var8 = p1.a(0L, r4, var7.a.a, r6, var7.b.a, r8);
        return var8;
    }

    public long n(p[] p0, boolean[] p1, b1[] p2, boolean[] p3, long p4) {
        this.L();
        if (0 >= r5) {
            // jump to target [offset 38]
        }
        if (p2[idx] == null || p2[idx] == 0) {
            // jump to target [offset 31]
        }
        if (p0[idx] == null || p0[idx] == 0) {
            // jump to target [offset 6]
        }
        if (p1[idx] != null && p1[idx] != 0) {
            // jump to target [offset 23]
        }
        int var14 = v0$d.d(p2[idx]);
        a.g(this.K0.c[idx]);
        this.S0 = this.S0;
        array[idx] = 0;
        array[idx] = 0;
        if (this.P0 == null || this.P0 == 0) {
            // jump to target [offset 8]
        }
        if (this.S0 != null && this.S0 != 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset -6]
        }
        if (this.J0 != null && this.J0 != 0) {
            // jump to target [offset -10]
        }
        if (0 >= 0L) {
            // jump to target [offset 99]
        }
        if (p2[idx] != null && p2[idx] != 0) {
            // jump to target [offset 92]
        }
        if (p0[idx] == null || p0[idx] == 0) {
            // jump to target [offset 88]
        }
        int var40 = p0[idx].length();
        if (var40 != 1) {
            // jump to target [offset 4]
        }
        a.g(0);
        int var45 = p0[idx].h(0);
        if (var45 != null && var45 != 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        k0 var50 = p0[idx].b();
        int var51 = this.K0.a.e(var50);
        a.g(this.K0.c[idx]);
        this.S0 = this.S0;
        array[idx] = 1;
        s var55 = p0[idx].m();
        this.R0 = var55.u;
        new v0$d(this, var51);
        array[idx] = new v0$d(this, var51);
        array[idx] = 1;
        if (this.J0 != null && this.J0 != 0) {
            // jump to target [offset 21]
        }
        int var63 = this.E0[idx].A();
        if (var63 == null || var63 == 0) {
            // jump to target [offset 10]
        }
        boolean var67 = this.E0[idx].X(p4, r14, 1);
        if (var67 != null && var67 != 0) {
            // jump to target [offset 4]
        }
        if (this.S0 != null && this.S0 != 0) {
            // jump to target [offset 50]
        }
        this.W0 = 0;
        this.Q0 = 0;
        this.R0 = 0;
        boolean var77 = this.w0.i();
        if (var77 == null || var77 == 0) {
            // jump to target [offset 21]
        }
        if (0 >= 0) {
            // jump to target [offset 10]
        }
        this.E0[idx].q();
        this.w0.e();
        this.Y0 = 0;
        if (0 >= 0) {
            // jump to target [offset 28]
        }
        this.E0[idx].T();
        if (0 == null || 0 == 0) {
            // jump to target [offset 18]
        }
        long var94 = this.l(p4, r14);
        if (0 >= this.E0) {
            // jump to target [offset 11]
        }
        if (this.E0[idx][idx] == null || this.E0[idx][idx] == 0) {
            // jump to target [offset 4]
        }
        array[idx] = 1;
        this.P0 = 1;
        return var94;
    }

    public void o() {
        this.G0 = 1;
        boolean var2 = this.B0.post(this.z0);
        return;
    }

    public void p(s p0) {
        boolean var1 = this.B0.post(this.z0);
        return;
    }

    public long q() {
        if (this.R0 == null || this.R0 == 0) {
            // jump to target [offset 7]
        }
        this.R0 = 0;
        return this.U0;
        if (this.Q0 == null || this.Q0 == 0) {
            // jump to target [offset 19]
        }
        if (this.Y0 != null && this.Y0 != 0) {
            // jump to target [offset 10]
        }
        int var12 = this.O();
        if (var12 <= this.X0) {
            // jump to target [offset 7]
        }
        this.Q0 = 0;
        return this.U0;
        return -9223372036854775807L;
    }

    public n1 r() {
        this.L();
        return this.K0.a;
    }

    public void s(m$e p0, long p1, long p2) {
        this.d0(p0, p1, r3, p2, r5);
        return;
    }

    public m0 t(int p0, int p1) {
        new v0$e(p0, 0);
        m0 var2 = this.g0(new v0$e(p0, 0));
        return var2;
    }

    public void u(m$e p0, long p1, long p2, int p3) {
        this.f0(p0, p1, r3, p2, r5, p3);
        return;
    }

    public void v(long p0, boolean p1) {
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 3]
        }
        this.L();
        boolean var5 = this.R();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        if (0 >= this.E0) {
            // jump to target [offset 14]
        }
        this.E0[idx].p(p0, r7, p1, this.K0.c[idx]);
        return;
    }
}
