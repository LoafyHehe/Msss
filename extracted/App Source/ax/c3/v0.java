// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.v0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.exoplayer.d1;
import ax.g3.k;
import ax.g3.m;
import ax.h3.d;
import ax.j2.s;
import ax.k3.h0;
import ax.k3.m0;
import ax.m2.i;
import ax.o2.f;
import ax.p2.g;
import ax.s2.w;
import ax.v2.l;
import java.io.IOException;
import java.util.Map;

final class v0 implements c0, ax.k3.p, m$b, m$f, a1$d {

    private static final Map a1;
    private static final s b1;
    private final Runnable A0;
    private final Handler B0;
    private c0$a C0;
    private ax.x3.b D0;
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
    private final ax.g3.b q0;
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
        s$b var2 = new s$b();
        s$b var3 = var2.j0("icy");
        s$b var4 = var3.y0("application/x-icy");
        s var5 = var4.P();
        v0.b1 = var5;
        return;
    }

    public v0(Uri p0, f p1, q0 p2, l p3, k$a p4, k p5, l0$a p6, v0$c p7, ax.g3.b p8, String p9, int p10, int p11, s p12, long p13, d p14) {
        super();
        this.q = p0;
        this.X = p1;
        this.Y = p3;
        this.o0 = p4;
        this.Z = p5;
        this.n0 = p6;
        this.p0 = p7;
        this.q0 = p8;
        this.r0 = p9;
        this.s0 = p0;
        this.t0 = p11;
        this.u0 = p12;
        if (p14 != null) {
            m var1 = new m(p14);
        } else {
            m var2 = new m("ProgressiveMediaPeriod");
        }
        this.w0 = var2;
        this.x0 = p2;
        this.v0 = p13;
        i var3 = new i();
        this.y0 = var3;
        s0 var4 = new s0(this);
        this.z0 = var4;
        t0 var5 = new t0(this);
        this.A0 = var5;
        Handler var6 = l0.A();
        this.B0 = var6;
        this.F0 = new v0$e[0];
        this.E0 = new a1[0];
        this.V0 = -9223372036854775807L;
        this.O0 = 1;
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

    public static ax.x3.b I(v0 p0) {
        return p0.D0;
    }

    public static ax.x3.b J(v0 p0, ax.x3.b p1) {
        p0.D0 = p1;
        return p1;
    }

    public static s K() {
        return v0.b1;
    }

    private void L() {
        a.g(this.H0);
        Object var1 = a.e(this.K0);
        Object var2 = a.e(this.L0);
        return;
    }

    private boolean M(v0$b p0, int p1) {
        if (!this.T0) {
            if (this.L0 != null) {
                long var1 = this.L0.n();
                if (this.L0 != null) {
                } else {
                    if (this.H0) {
                        boolean var2 = this.n0();
                        if (!var2) {
                            this.W0 = true;
                            return false;
                        }
                    }
                    this.Q0 = this.H0;
                    this.U0 = 0L;
                    this.X0 = 0;
                    if (0 < this.E0.length) {
                        this.E0[0].T();
                        continue;
                    }
                    v0$b.h(p0, 0L, r3, 0L, r3);
                    return true;
                }
            }
        }
        this.X0 = p1;
        return true;
    }

    private static Map N() {
        HashMap var1 = new HashMap();
        Object var2 = var1.put("Icy-MetaData", "1");
        Map var3 = DesugarCollections.unmodifiableMap(var1);
        return var3;
    }

    private int O() {
        if (0 < this.E0.length) {
            int var1 = this.E0[0].E();
            continue;
        }
        return 0;
    }

    private long P(boolean p0) {
        if (0 < this.E0.length) {
            if (!p0) {
                Object var1 = a.e(this.K0);
                if (!var1.c[0]) { break; }
            }
            long var2 = this.E0[0].x();
            long var3 = Math.max(-9223372036854775808L, r1, var2, r4);
            continue;
        }
        return -9223372036854775808L;
    }

    private boolean R() {
        if (r4 != 0) {
            return true;
        }
        return false;
    }

    private void T() {
        if (!this.Z0) {
            Object var1 = a.e(this.C0);
            var1.f(this);
        }
        return;
    }

    private void U() {
        this.T0 = true;
        return;
    }

    private void V(h0 p0) {
        this.k0(p0);
        return;
    }

    private void W() {
        if (!this.Z0) {
            if (!this.H0) {
                if (this.G0) {
                    if (this.L0 == null) {
                    } else {
                        if (0 < this.E0.length) {
                            s var1 = this.E0[0].D();
                            if (var1 == null) {
                            } else {
                                continue;
                                boolean var2 = this.y0.d();
                                if (0 >= this.E0.length) { break; }
                                s var3 = this.E0[0].D();
                                Object var4 = a.e(var3);
                                boolean var5 = z.o(var4.o);
                                if (var5) { break; }
                                boolean var6 = z.s(var4.o);
                                if (!var6) { break; }
                                new boolean[this.E0.length][0] = 1;
                                this.I0 = (1 | this.I0);
                                boolean var7 = z.q(var4.o);
                                if (r13 == 0) { break; }
                                if (this.E0.length != 1) { break; }
                                if (!var7) { break; }
                                this.J0 = false;
                                if (this.D0 == null) { break; }
                                if (var5) { break; }
                                if (!this.F0[0].b) { break; }
                                if (var4.l != null) { break; }
                                new y$a[1][0] = this.D0;
                                y var8 = new y(new y$a[1]);
                                new y$a[1][0] = this.D0;
                                y var9 = var4.l.a(new y$a[1]);
                                s$b var10 = var4.b();
                                s$b var11 = var10.r0(var9);
                                s var12 = var11.P();
                                if (!var5) { break; }
                                if (var12.h != -1) { break; }
                                if (var12.i != -1) { break; }
                                if (this.D0.a == -1) { break; }
                                s$b var13 = var12.b();
                                s$b var14 = var13.S(this.D0.a);
                                s var15 = var14.P();
                                int var16 = this.Y.b(var15);
                                s var17 = var15.c(var16);
                                String var18 = Integer.toString(0);
                                new s[1][0] = var17;
                                k0 var19 = new k0(var18, new s[1]);
                                new k0[this.E0.length][0] = var19;
                                this.R0 = (var17.u | this.R0);
                                continue;
                                n1 var20 = new n1(new k0[this.E0.length]);
                                v0$f var21 = new v0$f(var20, new boolean[this.E0.length]);
                                this.K0 = var21;
                                if (!this.J0) { break; }
                                if (var20 != null) { break; }
                                this.M0 = this.v0;
                                v0$a var22 = new v0$a(this, this.L0);
                                this.L0 = var22;
                                this.p0.e(this.M0, var20, this.L0, this.N0);
                                this.H0 = true;
                                Object var23 = a.e(this.C0);
                                var23.h(this);
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    private void X(int p0) {
        this.L();
        if (!this.K0.d[p0]) {
            k0 var1 = this.K0.a.c(p0);
            s var2 = var1.b(0);
            int var3 = z.k(var2.o);
            this.n0.j(var3, var2, 0, null, this.U0, r9);
            this.K0.d[p0] = 1;
        }
        return;
    }

    private void Y(int p0) {
        this.L();
        if (this.W0) {
            if (this.I0) {
                if (!this.K0.b[p0]) { break; }
            }
            boolean var1 = this.E0[p0].I(false);
            if (var1) {
            } else {
                this.V0 = 0L;
                this.W0 = false;
                this.Q0 = true;
                this.U0 = 0L;
                this.X0 = 0;
                if (0 < this.E0.length) {
                    this.E0[0].T();
                    continue;
                }
                Object var2 = a.e(this.C0);
                var2.f(this);
            }
        }
        return;
    }

    private void b0() {
        r0 var1 = new r0(this);
        boolean var2 = this.B0.post(var1);
        return;
    }

    private m0 g0(v0$e p0) {
        if (0 < this.E0.length) {
            boolean var1 = p0.equals(this.F0[0]);
            if (var1) {
                return this.E0[0];
            }
            continue;
        }
        if (this.G0) {
            StringBuilder var2 = new StringBuilder("Extractor added new track (id=");
            var2.append(p0.a);
            var2.append(") after finishing tracks.");
            String var3 = var2.toString();
            s.h("ProgressiveMediaPeriod", var3);
            l var4 = new l();
            return var4;
        }
        a1 var5 = a1.l(this.q0, this.Y, this.o0);
        var5.b0(this);
        Object[] var6 = Arrays.copyOf(this.F0, (this.o0 + this.E0.length));
        var6[this.E0.length] = p0;
        Object[] var7 = l0.j(var6);
        this.F0 = var7;
        Object[] var8 = Arrays.copyOf(this.E0, (this.o0 + this.E0.length));
        var8[this.E0.length] = var5;
        Object[] var9 = l0.j(var8);
        this.E0 = var9;
        return var5;
    }

    private boolean j0(boolean[] p0, long p1, boolean p2) {
        if (0 < this.E0.length) {
            int var1 = this.E0[0].A();
            if (var1 == 0) {
                if (p2) {
                } else {
                    if (this.J0) {
                        int var2 = this.E0[0].w();
                        boolean var3 = this.E0[0].W(var2);
                    } else {
                        boolean var4 = this.E0[0].X(p1, r8, this.Y0);
                    }
                    if (!var4) {
                        if (!p0[0]) {
                            if (this.I0) { break; }
                        }
                        return false;
                    }
                }
            }
            continue;
        }
        return true;
    }

    private void k0(h0 p0) {
        if (this.D0 == null) {
        } else {
            h0$b var1 = new h0$b(-9223372036854775807L, r2);
        }
        this.L0 = var1;
        long var2 = p0.n();
        this.M0 = var2;
        if (!this.T0) {
            long var3 = p0.n();
            if (!this.T0) {
            } else {
            }
        }
        this.N0 = false;
        if (0 != 0) {
        }
        this.O0 = 7;
        if (this.H0) {
            this.p0.e(this.M0, 7, p0, 0);
            return;
        }
        this.W();
        return;
    }

    private void m0() {
        v0$b var1 = new v0$b(this, this.q, this.X, this.x0, this, this.y0);
        if (this.H0) {
            boolean var2 = this.R();
            a.g(var2);
            if (this != null) {
                if (r7 > 0) {
                    this.Y0 = true;
                    this.V0 = -9223372036854775807L;
                    return;
                }
            }
            Object var3 = a.e(this.L0);
            h0$a var4 = var3.l(this.V0, this.y0);
            v0$b.h(var1, var4.a.b, this.q, this.V0, this.y0);
            if (0 < this.E0.length) {
                this.E0[0].Z(this.V0, r8);
                continue;
            }
            this.V0 = -9223372036854775807L;
        }
        int var5 = this.O();
        this.X0 = var5;
        int var6 = this.Z.d(this.O0);
        long var7 = this.w0.n(var1, this, var6);
        return;
    }

    private boolean n0() {
        if (!this.Q0) {
            boolean var1 = this.R();
            if (var1) {
            } else {
                return false;
            }
        }
        return true;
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
        v0$e var1 = new v0$e(0, true);
        m0 var2 = this.g0(var1);
        return var2;
    }

    public boolean S(int p0) {
        boolean var1 = this.n0();
        if (!var1) {
            boolean var2 = this.E0[p0].I(this.Y0);
            if (var2) {
                return true;
            }
        }
        return false;
    }

    public void Z() {
        int var1 = this.Z.d(this.O0);
        this.w0.k(var1);
        return;
    }

    public boolean a(d1 p0) {
        if (!this.Y0) {
            boolean var1 = this.w0.h();
            if (!var1) {
                if (!this.W0) {
                    if (!this.H0) {
                        if (this.u0 == null) { break; }
                    }
                    if (this.S0 == 0) {
                    } else {
                        boolean var2 = this.y0.f();
                        boolean var3 = this.w0.i();
                        if (!var3) {
                            this.m0();
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void a0(int p0) {
        this.E0[p0].L();
        this.Z();
        return;
    }

    public long b() {
        long var1 = this.d();
        return var1;
    }

    public boolean c() {
        boolean var1 = this.w0.i();
        if (var1) {
            boolean var2 = this.y0.e();
            if (var2) {
                return true;
            }
        }
        return false;
    }

    public void c0(v0$b p0, long p1, long p2, boolean p3) {
        x var1 = v0$b.d(p0);
        long var2 = v0$b.e(p0);
        j var3 = v0$b.f(p0);
        Uri var4 = var1.p();
        Map var5 = var1.q();
        long var6 = var1.o();
        y var7 = new y(var2, r3, var3, var4, var5, p1, r8, p2, r10, var6, r12);
        long var8 = v0$b.e(p0);
        this.Z.c(var8, r3);
        long var9 = v0$b.g(p0);
        this.n0.t(var7, 1, -1, null, 0, null, var9, p2, this.M0, var6);
        if (!p3) {
            if (0 < this.E0.length) {
                this.E0[0].T();
                continue;
            }
            if (this.S0 > 0) {
                Object var10 = a.e(this.C0);
                var10.f(this);
            }
        }
        return;
    }

    public long d() {
        this.L();
        if (!this.Y0) {
            if (this.S0 == 0) {
            } else {
                boolean var1 = this.R();
                if (var1) {
                    return this.V0;
                }
                if (this.I0) {
                    if (0 >= this.E0.length) { break; }
                    if (this.K0.b[0]) {
                        if (this.K0.c[0]) {
                            boolean var2 = this.E0[0].H();
                            if (!var2) {
                                long var3 = this.E0[0].x();
                                long var4 = Math.min(9223372036854775807L, r8, var3, this.K0.b[0]);
                            }
                        }
                    }
                    continue;
                }
                if (!this.I0) {
                    long var5 = this.P(false);
                }
                if (!this.I0) {
                    return this.U0;
                }
                return var5;
            }
        }
        return -9223372036854775808L;
    }

    public void d0(v0$b p0, long p1, long p2) {
        if (r6 == 0) {
            if (this.L0 != null) {
                long var1 = this.P(true);
                if (r6 == 0) {
                } else {
                }
                this.M0 = (var1 + 10000L);
                this.p0.e((var1 + 10000L), r2, this.L0, this.N0);
            }
        }
        x var2 = v0$b.d(p0);
        long var3 = v0$b.e(p0);
        j var4 = v0$b.f(p0);
        Uri var5 = var2.p();
        Map var6 = var2.q();
        long var7 = var2.o();
        y var8 = new y(var3, r8, var4, var5, var6, p1, r13, p2, r15, var7, r17);
        long var9 = v0$b.e(p0);
        this.Z.c(var9, this.p0);
        long var10 = v0$b.g(p0);
        this.n0.w(var8, 1, -1, null, 0, null, var10, p2, this.M0, var7);
        this.Y0 = true;
        Object var11 = a.e(this.C0);
        var11.f(this);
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
        y var7 = new y(var2, r4, var3, var4, var5, p1, r9, p2, r11, var6, r13);
        long var8 = v0$b.g(p0);
        long var9 = l0.G1(var8, var3);
        long var10 = l0.G1(this.M0, var3);
        b0 var11 = new b0(1, -1, null, 0, null, var9, p2, var10, var6);
        k$c var12 = new k$c(var7, var11, p3, p4);
        long var13 = this.Z.a(var12);
        if (this.Z == null) {
        } else {
            int var14 = this.O();
            if (var14 > this.X0) {
            } else {
                continue;
            }
            boolean var15 = this.M(p0, var14);
            if (var15) {
                m$c var16 = m.g(true, var13, var12);
            } else {
            }
        }
        boolean var17 = m.f.c();
        long var18 = v0$b.g(p0);
        this.n0.y(var7, 1, -1, null, 0, null, var18, p2, this.M0, var6, p3, (r14 ^ var17));
        if (!var17) {
            long var19 = v0$b.e(p0);
            this.Z.c(var19, 1);
        }
        return m.f;
    }

    public void f(m$e p0, long p1, long p2, boolean p3) {
        this.c0(p0, p1, r3, p2, r5, p3);
        return;
    }

    public void f0(v0$b p0, long p1, long p2, int p3) {
        x var1 = v0$b.d(p0);
        if (p3 == 0) {
            long var2 = v0$b.e(p0);
            j var3 = v0$b.f(p0);
            y var4 = new y(var2, r4, var3, p1, r7);
        } else {
            long var5 = v0$b.e(p0);
            j var6 = v0$b.f(p0);
            Uri var7 = var1.p();
            Map var8 = var1.q();
            long var9 = var1.o();
            y var10 = new y(var5, r5, var6, var7, var8, p1, r10, p2, r12, var9, r14);
        }
        long var11 = v0$b.g(p0);
        this.n0.C(var10, 1, -1, null, 0, null, var11, r12, this.M0, r14, p3);
        return;
    }

    public void g() {
        if (0 < this.E0.length) {
            this.E0[0].R();
            continue;
        }
        this.x0.c();
        return;
    }

    public void h(h0 p0) {
        u0 var1 = new u0(this, p0);
        boolean var2 = this.B0.post(var1);
        return;
    }

    public int h0(int p0, ax.s2.p p1, g p2, int p3) {
        boolean var1 = this.n0();
        if (var1) {
            return -3;
        }
        this.X(p0);
        int var2 = this.E0[p0].Q(p1, p2, p3, this.Y0);
        if (var2 == -3) {
            this.Y(p0);
        }
        return var2;
    }

    public void i(c0$a p0, long p1) {
        this.C0 = p0;
        if (this.u0 != null) {
            m0 var1 = this.t(this.t0, 3);
            var1.a(this.u0);
            new long[1][0] = 0L;
            new long[1][0] = 0L;
            c0 var2 = new c0(new long[1], new long[1], -9223372036854775807L, 0L);
            this.k0(var2);
            this.o();
            this.V0 = p1;
            return;
        }
        boolean var3 = this.y0.f();
        this.m0();
        return;
    }

    public void i0() {
        if (this.H0) {
            if (0 < this.E0.length) {
                this.E0[0].P();
                continue;
            }
        }
        this.w0.m(this);
        this.B0.removeCallbacksAndMessages(null);
        this.C0 = null;
        this.Z0 = true;
        return;
    }

    public m$c j(m$e p0, long p1, long p2, IOException p3, int p4) {
        m$c var1 = this.e0(p0, p1, r3, p2, r5, p3, p4);
        return var1;
    }

    public void k() {
        this.Z();
        if (this.Y0) {
            if (this.H0) {
            } else {
                a0 var1 = a0.a("Loading finished before preparation is complete.", null);
                throw var1;
            }
        }
        return;
    }

    public long l(long p0) {
        this.L();
        boolean var1 = this.L0.h();
        if (var1) {
        } else {
        }
        this.Q0 = false;
        if (r4 == 0) {
        } else {
        }
        this.U0 = 0L;
        boolean var2 = this.R();
        if (var2) {
            this.V0 = 0L;
            return 0L;
        }
        if (this.O0 != 7) {
            if (!this.Y0) {
                boolean var3 = this.w0.i();
                if (!var3) { break; }
            }
            boolean var4 = this.j0(this.K0.b, 0L, r7, 0);
            if (var4) {
            } else {
                this.W0 = false;
                this.V0 = 0L;
                this.Y0 = false;
                this.R0 = false;
                boolean var5 = this.w0.i();
                if (var5) {
                    if (0 < this.E0.length) {
                        this.E0[0].q();
                        continue;
                    }
                    this.w0.e();
                    return 0L;
                }
                this.w0.f();
                if (0 < this.E0.length) {
                    this.E0[0].T();
                    continue;
                }
            }
        }
        return 0L;
    }

    public int l0(int p0, long p1) {
        boolean var1 = this.n0();
        if (var1) {
            return 0;
        }
        this.X(p0);
        int var2 = this.E0[p0].C(p1, r5, this.Y0);
        this.E0[p0].c0(var2);
        if (var2 == 0) {
            this.Y(p0);
        }
        return var2;
    }

    public long m(long p0, w p1) {
        this.L();
        boolean var1 = this.L0.h();
        if (!var1) {
            return 0L;
        }
        h0$a var2 = this.L0.l(p0, r11);
        long var3 = p1.a(p0, r4, var2.a.a, r6, var2.b.a, r8);
        return var3;
    }

    public long n(ax.f3.p[] p0, boolean[] p1, b1[] p2, boolean[] p3, long p4) {
        this.L();
        if (0 < p0.length) {
            if (p2[0] != null) {
                if (p0[0] != null) {
                    if (p1[0]) { break; }
                }
                int var1 = v0$d.d(p2[0]);
                a.g(this.K0.c[var1]);
                this.S0 = (this.S0 - 1);
                this.K0.c[var1] = 0;
                p2[0] = 0;
            }
            continue;
        }
        if (this.P0) {
            if (this.S0 == 0) {
            } else {
                if (!this.P0) { continue; }
                if (this.J0) { continue; }
                continue;
            }
        }
        if (0 < p0.length) {
            if (p2[0] == null) {
                if (p0[0] != null) {
                    int var2 = p0[0].length();
                    if (var2 == 1) {
                    } else {
                    }
                    a.g(false);
                    int var3 = p0[0].h(0);
                    if (var3 == 0) {
                    } else {
                    }
                    a.g(false);
                    k0 var4 = p0[0].b();
                    int var5 = this.K0.a.e(var4);
                    a.g((this.K0.c[var5] ^ 1));
                    this.S0 = (this.S0 + 1);
                    this.K0.c[var5] = 1;
                    s var6 = p0[0].m();
                    this.R0 = (var6.u | this.R0);
                    v0$d var7 = new v0$d(this, var5);
                    p2[0] = var7;
                    p3[0] = 1;
                    if (1 == 0) {
                        int var8 = this.E0[var5].A();
                        if (var8 != 0) {
                            boolean var9 = this.E0[var5].X(p4, r14, 1);
                            if (!var9) {
                            } else {
                            }
                        }
                    }
                }
            }
            continue;
        }
        if (this.S0 == 0) {
            this.W0 = false;
            this.Q0 = false;
            this.R0 = false;
            boolean var10 = this.w0.i();
            if (var10) {
                if (0 < this.E0.length) {
                    this.E0[0].q();
                    continue;
                }
                this.w0.e();
            } else {
                this.Y0 = false;
                if (0 < this.E0.length) {
                    this.E0[0].T();
                    continue;
                    if (1 != 0) {
                        long var11 = this.l(p4, r14);
                        if (0 < p2.length) {
                            if (p2[0] != null) {
                                p3[0] = 1;
                            }
                            continue;
                        }
                    }
                }
            }
        }
        this.P0 = true;
        return p4;
    }

    public void o() {
        this.G0 = true;
        boolean var1 = this.B0.post(this.z0);
        return;
    }

    public void p(s p0) {
        boolean var1 = this.B0.post(this.z0);
        return;
    }

    public long q() {
        if (this.R0) {
            this.R0 = false;
            return this.U0;
        }
        if (this.Q0) {
            if (!this.Y0) {
                int var1 = this.O();
                if (var1 <= this.X0) { break; }
            }
            this.Q0 = false;
            return this.U0;
        }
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
        v0$e var1 = new v0$e(p0, false);
        m0 var2 = this.g0(var1);
        return var2;
    }

    public void u(m$e p0, long p1, long p2, int p3) {
        this.f0(p0, p1, r3, p2, r5, p3);
        return;
    }

    public void v(long p0, boolean p1) {
        if (this.J0) {
        } else {
            this.L();
            boolean var1 = this.R();
            if (var1) {
            } else {
                if (0 < this.E0.length) {
                    this.E0[0].p(p0, r7, p1, this.K0.c[0]);
                    continue;
                }
            }
        }
        return;
    }
}
