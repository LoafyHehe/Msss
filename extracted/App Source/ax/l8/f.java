// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l8.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l8;

import ax.f8.e;
import ax.f8.g;
import ax.h9.b;
import ax.i8.a;
import ax.i8.h;
import ax.i8.j;
import ax.j8.b;
import ax.x0.d;
import java.util.List;
import java.util.Map;

class f implements d$a, Runnable, Comparable, a$f {

    private f$h A0;
    private f$g B0;
    private long C0;
    private boolean D0;
    private Thread E0;
    h F0;
    private h G0;
    private Object H0;
    private a I0;
    private b J0;
    private d K0;
    private boolean L0;
    private boolean M0;
    private final List X;
    private final b Y;
    private final f$e Z;
    private final d n0;
    final f$d o0;
    private final f$f p0;
    final e q;
    private e q0;
    h r0;
    private g s0;
    private l t0;
    int u0;
    int v0;
    h w0;
    j x0;
    private f$b y0;
    private int z0;

    public f(f$e p0, d p1) {
        new Object();
        new e();
        new Object().q = new e();
        new ArrayList();
        new Object().X = new ArrayList();
        b var6 = b.a();
        new Object().Y = var6;
        new f$d();
        new Object().o0 = new f$d();
        new f$f();
        new Object().p0 = new f$f();
        new Object().Z = p0;
        new Object().n0 = p1;
        return;
    }

    private void A() {
        boolean var1 = this.p0.c();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        this.C();
        return;
    }

    private void C() {
        this.p0.e();
        this.o0.a();
        this.q.a();
        this.L0 = 0;
        this.q0 = 0;
        this.r0 = 0;
        this.x0 = 0;
        this.s0 = 0;
        this.t0 = 0;
        this.y0 = 0;
        this.A0 = 0;
        this.K0 = 0;
        this.E0 = 0;
        this.F0 = 0;
        this.H0 = 0;
        this.I0 = 0;
        this.J0 = 0;
        this.C0 = 0L;
        this.M0 = 0;
        this.X.clear();
        boolean var21 = this.n0.a(this);
        return;
    }

    private void D() {
        Thread var1 = Thread.currentThread();
        this.E0 = var1;
        long var3 = d.b();
        this.C0 = var3;
        if (this.M0 != null && this.M0 != 0) {
            // jump to target [offset 38]
        }
        if (this.K0 == null || this.K0 == 0) {
            // jump to target [offset 34]
        }
        boolean var11 = this.K0.a();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 26]
        }
        f$h var15 = this.q(this.A0);
        this.A0 = var15;
        d var17 = this.p();
        this.K0 = var17;
        if (this.A0 != f$h.Z) {
            // jump to target [offset -34]
        }
        this.h();
        return;
        if (this.A0 == f$h.o0) {
            // jump to target [offset 6]
        }
        if (this.M0 == null || this.M0 == 0) {
            // jump to target [offset 7]
        }
        if (var11 != null && var11 != 0) {
            // jump to target [offset 5]
        }
        this.y();
        return;
    }

    private s E(Object p0, a p1, q p2) {
        j var1 = this.r(p1);
        h var2 = this.q0.f();
        c var3 = var2.i(p0);
        new f$c(this, p1);
        s var5 = p2.a(var3, var1, this.u0, this.v0, new f$c(this, p1));
        var3.b();
        return var5;
        var3.b();
        throw p2;
    }

    private void F() {
        int var1 = this.B0.ordinal();
        if (f$a.a[idx] == 1) {
            // jump to target [offset 24]
        }
        if (f$a.a[idx] == 2) {
            // jump to target [offset 17]
        }
        if (f$a.a[idx] != 3) {
            // jump to target [offset 6]
        }
        this.o();
        return;
        d.t(this.B0, "Unrecognized run reason: ");
        return;
        this.D();
        return;
        f$h var17 = this.q(f$h.q);
        this.A0 = var17;
        d var19 = this.p();
        this.K0 = var19;
        this.D();
        return;
    }

    private void G() {
        this.Y.c();
        if (this.L0 != null && this.L0 != 0) {
            // jump to target [offset 6]
        }
        this.L0 = 1;
        return;
        d.u("Already notified");
        return;
    }

    public static e c(f p0) {
        return p0.q0;
    }

    private s m(b p0, Object p1, a p2) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 7]
        }
        p0.b();
        return 0;
        long var6 = d.b();
        s var7 = this.n(p1, p2);
        boolean var8 = Log.isLoggable("DecodeJob", 2);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 20]
        }
        new StringBuilder("Decoded result ");
        StringBuilder var13 = new StringBuilder("Decoded result ").append(var7);
        String var14 = new StringBuilder("Decoded result ").toString();
        this.u(var14, var6, r2);
        0.b();
        return var7;
        0.b();
        throw var7;
    }

    private s n(Object p0, a p1) {
        Class var1 = p0.getClass();
        q var2 = this.q.g(var1);
        s var3 = this.E(p0, p1, var2);
        return var3;
    }

    private void o() {
        boolean var1 = Log.isLoggable("DecodeJob", 2);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 45]
        }
        new StringBuilder("data: ");
        StringBuilder var6 = new StringBuilder("data: ").append(this.H0);
        StringBuilder var7 = new StringBuilder("data: ").append(", cache key: ");
        StringBuilder var8 = new StringBuilder("data: ").append(this.F0);
        StringBuilder var9 = new StringBuilder("data: ").append(", fetcher: ");
        StringBuilder var10 = new StringBuilder("data: ").append(this.J0);
        String var11 = new StringBuilder("data: ").toString();
        this.v("Retrieved data", this.C0, 2, var11);
        s var13 = this.m(this.J0, this.H0, this.I0);
        var13.i(this.G0, this.I0);
        boolean var15 = this.X.add(var13);
        if (0 == null || 0 == 0) {
            // jump to target [offset 8]
        }
        this.x(0, this.I0);
        this.D();
        return;
    }

    private d p() {
        int var1 = this.A0.ordinal();
        if (f$a.b[idx] == 1) {
            // jump to target [offset 38]
        }
        if (f$a.b[idx] == 2) {
            // jump to target [offset 27]
        }
        if (f$a.b[idx] == 3) {
            // jump to target [offset 16]
        }
        if (f$a.b[idx] != 4) {
            // jump to target [offset 4]
        }
        return 0;
        d.t(this.A0, "Unrecognized stage: ");
        return 0;
        new w(this.q, this);
        return new w(this.q, this);
        new a(this.q, this);
        return new a(this.q, this);
        new t(this.q, this);
        return new t(this.q, this);
    }

    private f$h q(f$h p0) {
        int var1 = p0.ordinal();
        if (f$a.b[idx] == 1) {
            // jump to target [offset 52]
        }
        if (f$a.b[idx] == 2) {
            // jump to target [offset 39]
        }
        if (f$a.b[idx] == 3) {
            // jump to target [offset 33]
        }
        if (f$a.b[idx] == 4) {
            // jump to target [offset 30]
        }
        if (f$a.b[idx] != 5) {
            // jump to target [offset 20]
        }
        boolean var17 = this.w0.b();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 5]
        }
        return f$h.X;
        f$h var22 = this.q(f$h.X);
        return var22;
        u.o(var22, "Unrecognized stage: ");
        return 0;
        return f$h.o0;
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 5]
        }
        return f$h.o0;
        return f$h.Z;
        boolean var32 = this.w0.a();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 5]
        }
        return f$h.Y;
        f$h var37 = this.q(f$h.Y);
        return var37;
    }

    private j r(a p0) {
        if (Build$VERSION.SDK_INT >= 26) {
            // jump to target [offset 3]
        }
        return this.x0;
        Object var5 = this.x0.c(i.i);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        if (p0 == a.Z) {
            // jump to target [offset 12]
        }
        boolean var12 = this.q.t();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        return this.x0;
        new j();
        new j().d(this.x0);
        j var19 = new j().e(i.i, Boolean.TRUE);
        return new j();
    }

    private int s() {
        int var1 = this.s0.ordinal();
        return var1;
    }

    private void u(String p0, long p1) {
        this.v(p0, p1, r4, 0);
        return;
    }

    private void v(String p0, long p1, String p2) {
        StringBuilder var1 = g.k(p0, " in ");
        double var2 = d.a(p1, r4);
        StringBuilder var3 = var1.append(var2, r4);
        StringBuilder var4 = var1.append(", load key: ");
        StringBuilder var5 = var1.append(this.t0);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 9]
        }
        String var9 = ", ".concat(p2);
        StringBuilder var10 = var1.append("");
        StringBuilder var11 = var1.append(", thread: ");
        Thread var12 = Thread.currentThread();
        String var13 = var12.getName();
        StringBuilder var14 = var1.append(var13);
        String var15 = var1.toString();
        int var16 = Log.v("DecodeJob", var15);
        return;
    }

    private void w(s p0, a p1) {
        this.G();
        this.y0.a(p0, p1);
        return;
    }

    private void x(s p0, a p1) {
        if ((p0 instanceof p) == null || (p0 instanceof p) == 0) {
            // jump to target [offset 8]
        }
        p0.a();
        boolean var5 = this.o0.c();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 8]
        }
        r var9 = r.c(p0);
        this.w(var9, p1);
        this.A0 = f$h.n0;
        boolean var12 = this.o0.c();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 14]
        }
        this.o0.b(this.Z, this.x0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.e();
        this.z();
        return;
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.e();
        this.z();
        throw this.o0;
    }

    private void y() {
        this.G();
        new ArrayList(this.X);
        new o("Failed to load resource", new ArrayList(this.X));
        this.y0.b(new o("Failed to load resource", new ArrayList(this.X)));
        this.A();
        return;
    }

    private void z() {
        boolean var1 = this.p0.b();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        this.C();
        return;
    }

    public void B(boolean p0) {
        boolean var1 = this.p0.d(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        this.C();
        return;
    }

    public boolean H() {
        f$h var1 = this.q(f$h.q);
        if (var1 == f$h.X) {
            // jump to target [offset 9]
        }
        if (var1 != f$h.Y) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public int compareTo(Object p0) {
        int var1 = this.k(p0);
        return var1;
    }

    public void f(h p0, Object p1, b p2, a p3, h p4) {
        this.F0 = p0;
        this.H0 = p1;
        this.J0 = p2;
        this.I0 = p3;
        this.G0 = p4;
        Thread var6 = Thread.currentThread();
        if (var6 == this.E0) {
            // jump to target [offset 12]
        }
        this.B0 = f$g.Y;
        this.y0.c(this);
        return;
        Trace.beginSection("DecodeJob.decodeFromRetrievedData");
        this.o();
        Trace.endSection();
        return;
        Trace.endSection();
        throw "DecodeJob.decodeFromRetrievedData";
    }

    public void g(h p0, Exception p1, b p2, a p3) {
        p2.b();
        new o("Fetching data failed", p1);
        Class var3 = p2.a();
        new o("Fetching data failed", p1).j(p0, p3, var3);
        boolean var5 = this.X.add(new o("Fetching data failed", p1));
        Thread var6 = Thread.currentThread();
        if (var6 == this.E0) {
            // jump to target [offset 12]
        }
        this.B0 = f$g.X;
        this.y0.c(this);
        return;
        this.D();
        return;
    }

    public void h() {
        this.B0 = f$g.X;
        this.y0.c(this);
        return;
    }

    public b i() {
        return this.Y;
    }

    public void j() {
        this.M0 = 1;
        if (this.K0 == null || this.K0 == 0) {
            // jump to target [offset 5]
        }
        this.K0.cancel();
        return;
    }

    public int k(f p0) {
        int var1 = this.s();
        int var2 = p0.s();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        return this.z0;
    }

    public void run() {
        Trace.beginSection("DecodeJob#run");
        if (this.M0 == null || this.M0 == 0) {
            // jump to target [offset 20]
        }
        this.y();
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 5]
        }
        this.J0.b();
        Trace.endSection();
        return;
        this.F();
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 5]
        }
        this.J0.b();
        Trace.endSection();
        return;
        boolean var19 = Log.isLoggable(this.J0, 3);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 29]
        }
        new StringBuilder("DecodeJob threw unexpectedly, isCancelled: ");
        StringBuilder var24 = new StringBuilder("DecodeJob threw unexpectedly, isCancelled: ").append(this.M0);
        StringBuilder var25 = new StringBuilder("DecodeJob threw unexpectedly, isCancelled: ").append(", stage: ");
        StringBuilder var26 = new StringBuilder("DecodeJob threw unexpectedly, isCancelled: ").append(this.A0);
        String var27 = new StringBuilder("DecodeJob threw unexpectedly, isCancelled: ").toString();
        int var28 = Log.d(this.J0, var27, this.M0);
        if (this.A0 == f$h.n0) {
            // jump to target [offset 5]
        }
        this.y();
        if (this.M0 == null || this.M0 == 0) {
            // jump to target [offset 13]
        }
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 5]
        }
        this.J0.b();
        Trace.endSection();
        return;
        throw this.M0;
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 5]
        }
        this.J0.b();
        Trace.endSection();
        throw this.J0;
    }

    public f t(e p0, Object p1, l p2, h p3, int p4, int p5, Class p6, Class p7, g p8, h p9, Map p10, boolean p11, boolean p12, boolean p13, j p14, f$b p15, int p16) {
        e var1 = this.q.r(p0, p1, p3, p4, p5, p9, p6, p7, p8, p14, p10, p11, p12, this.Z);
        this.q0 = p0;
        this.r0 = p3;
        this.s0 = p8;
        this.t0 = p2;
        this.u0 = p4;
        this.v0 = p5;
        this.w0 = p9;
        this.D0 = p13;
        this.x0 = p14;
        this.y0 = p15;
        this.z0 = p16;
        this.B0 = f$g.q;
        return this;
    }
}
