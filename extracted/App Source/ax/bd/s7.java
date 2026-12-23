// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.s7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class s7 implements Runnable {

    public final t7 q;

    public s7(t7 p0) {
        super();
        this.q = p0;
        return;
    }

    public final void run() {
        this.q.Y.b.i();
        d3.m(this.q.Y.b.q.o0);
        this.q.Y.b.q.o0.v0.a("Application going to the background");
        d3.k(this.q.Y.b.q.n0);
        this.q.Y.b.q.n0.B0.b(true);
        this.q.Y.b.i();
        this.q.Y.b.Z = true;
        boolean var1 = this.q.Y.b.q.Z.w();
        if (!var1) {
            boolean var2 = this.q.Y.b.o0.a(this.q.X, r8, false, 0);
            this.q.Y.b.o0.c.c();
        }
        d3.m(this.q.Y.b.q.o0);
        Long var3 = Long.valueOf(this.q.q, this.q.Y.b.o0.c);
        this.q.Y.b.q.o0.u0.b(var3, "Application backgrounded at: timestamp_millis");
        d3.l(this.q.Y.b.q.v0);
        this.q.Y.b.q.v0.i();
        this.q.Y.b.q.v0.j();
        k7 var4 = this.q.Y.b.q.v0.q.o();
        var4.i();
        var4.j();
        boolean var5 = var4.p();
        if (!var5) {
        } else {
            d3.k(var4.q.r0);
            int var6 = var4.q.r0.Q();
            if (var6 < 242600) { break; }
        }
        k7 var7 = this.q.Y.b.q.v0.q.o();
        var7.i();
        var7.j();
        l9 var8 = var7.y(true);
        o3 var9 = new o3(var7, var8, 2);
        var7.w(var9);
        boolean var10 = this.q.Y.b.q.Z.s(null, a1.O0);
        if (var10) {
            d3.k(this.q.Y.b.q.r0);
            String var11 = this.q.Y.b.q.q.getPackageName();
            boolean var12 = this.q.Y.b.q.r0.K(var11, this.q.Y.b.q.Z.Y);
            if (var12) {
            } else {
                String var13 = this.q.Y.b.q.q.getPackageName();
                long var14 = this.q.Y.b.q.Z.p(var13, a1.E);
            }
            d3.m(this.q.Y.b.q.o0);
            Long var15 = Long.valueOf(var14, a1.E);
            this.q.Y.b.q.o0.w0.b(var15, "[sgtm] Scheduling batch upload with minimum latency in millis");
            d3.j(this.q.Y.b.q.D0);
            this.q.Y.b.q.D0.m(var14, a1.E);
        }
        return;
    }
}
