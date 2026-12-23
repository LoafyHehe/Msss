// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.f5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class f5 implements Runnable {

    public final z5 X;
    public final long q;

    public f5(z5 p0, long p1) {
        super();
        this.q = p1;
        Object var1 = Objects.requireNonNull(p0);
        this.X = p0;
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
        Class var1 = this.X.q.q0.o0.d.q.t0.getClass();
        long var2 = SystemClock.elapsedRealtime();
        this.X.q.q0.o0.a = var2;
        this.X.q.q0.o0.b = var2;
        l1 var3 = this.X.q.q();
        var3.n();
        boolean var4 = this.X.q.a();
        d3.k(this.X.q.n0);
        this.X.q.n0.o0.b(this.q, r7);
        d3.k(this.X.q.n0.q.n0);
        String var5 = this.X.q.n0.q.n0.E0.a();
        boolean var6 = TextUtils.isEmpty(var5);
        if (!var6) {
            this.X.q.n0.E0.b(null);
        }
        this.X.q.n0.y0.b(0L, r9);
        this.X.q.n0.z0.b(0L, r9);
        boolean var7 = this.X.q.n0.q.Z.v();
        if (!var7) {
            this.X.q.n0.r((var4 ^ var4));
        }
        this.X.q.n0.F0.b(null);
        this.X.q.n0.G0.b(0L, r9);
        this.X.q.n0.H0.b(null);
        k7 var8 = this.X.q.o();
        var8.i();
        var8.j();
        l9 var9 = var8.y(false);
        var8.u();
        o1 var10 = var8.q.n();
        var10.m();
        x var11 = new x(var8, var9, 2);
        var8.w(var11);
        d3.l(this.X.q.q0);
        this.X.q.q0.n0.a();
        this.X.B0 = (var4 ^ var4);
        k7 var12 = this.X.q.o();
        AtomicReference var13 = new AtomicReference();
        var12.m(var13);
        return;
    }
}
