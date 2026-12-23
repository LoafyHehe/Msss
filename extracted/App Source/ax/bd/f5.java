// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.f5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class f5 implements Runnable {

    public final z5 X;
    public final long q;

    public f5(z5 p0, long p1) {
        new Object();
        new Object().q = p1;
        Object var3 = Objects.requireNonNull(p0);
        new Object().X = p0;
        return;
    }

    public final void run() {
        this.X.i();
        this.X.j();
        d3.m(this.X.q.o0);
        this.X.q.o0.v0.a("Resetting analytics data (FE)");
        d3.l(this.X.q.q0);
        this.X.q.q0.i();
        this.X.q.q0.o0.c.c();
        Class var8 = this.X.q.q0.o0.d.q.t0.getClass();
        long var9 = SystemClock.elapsedRealtime();
        this.X.q.q0.o0.a = var9;
        this.X.q.q0.o0.b = var9;
        l1 var12 = this.X.q.q();
        var12.n();
        boolean var14 = this.X.q.a();
        d3.k(this.X.q.n0);
        this.X.q.n0.o0.b(this.q, r7);
        d3.k(this.X.q.n0.q.n0);
        String var18 = this.X.q.n0.q.n0.E0.a();
        boolean var19 = TextUtils.isEmpty(var18);
        if (var19 != null && var19 != 0) {
            // jump to target [offset 7]
        }
        this.X.q.n0.E0.b(0);
        this.X.q.n0.y0.b(0L, r9);
        this.X.q.n0.z0.b(0L, r9);
        boolean var26 = this.X.q.n0.q.Z.v();
        if (var26 != null && var26 != 0) {
            // jump to target [offset 5]
        }
        this.X.q.n0.r(var14);
        this.X.q.n0.F0.b(0);
        this.X.q.n0.G0.b(0L, r9);
        this.X.q.n0.H0.b(0);
        k7 var34 = this.X.q.o();
        var34.i();
        var34.j();
        l9 var37 = var34.y(0);
        var34.u();
        o1 var39 = var34.q.n();
        var39.m();
        new x(var34, var37, 2);
        var34.w(new x(var34, var37, 2));
        d3.l(this.X.q.q0);
        this.X.q.q0.n0.a();
        this.X.B0 = var14;
        k7 var46 = this.X.q.o();
        new AtomicReference();
        var46.m(new AtomicReference());
        return;
    }
}
