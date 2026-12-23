// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.s7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class s7 implements Runnable {

    public final t7 q;

    public s7(t7 p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final void run() {
        this.q.Y.b.i();
        d3.m(this.q.Y.b.q.o0);
        this.q.Y.b.q.o0.v0.a("Application going to the background");
        d3.k(this.q.Y.b.q.n0);
        this.q.Y.b.q.n0.B0.b(1);
        this.q.Y.b.i();
        this.q.Y.b.Z = 1;
        boolean var8 = this.q.Y.b.q.Z.w();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 15]
        }
        boolean var12 = this.q.Y.b.o0.a(this.q.X, r8, 0, 0);
        this.q.Y.b.o0.c.c();
        d3.m(this.q.Y.b.q.o0);
        Long var15 = Long.valueOf(this.q.q, this.q.Y.b.o0.c);
        this.q.Y.b.q.o0.u0.b(var15, "Application backgrounded at: timestamp_millis");
        d3.l(this.q.Y.b.q.v0);
        this.q.Y.b.q.v0.i();
        this.q.Y.b.q.v0.j();
        k7 var20 = this.q.Y.b.q.v0.q.o();
        var20.i();
        var20.j();
        boolean var23 = var20.p();
        if (var23 != null && var23 != 0) {
            // jump to target [offset 3]
        }
        d3.k(var20.q.r0);
        int var28 = var20.q.r0.Q();
        if (var28 < 242600) {
            // jump to target [offset 25]
        }
        k7 var32 = this.q.Y.b.q.v0.q.o();
        var32.i();
        var32.j();
        l9 var35 = var32.y(1);
        new o3(var32, var35, 2);
        var32.w(new o3(var32, var35, 2));
        boolean var38 = this.q.Y.b.q.Z.s(0, a1.O0);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 56]
        }
        d3.k(this.q.Y.b.q.r0);
        String var43 = this.q.Y.b.q.q.getPackageName();
        boolean var44 = this.q.Y.b.q.r0.K(var43, this.q.Y.b.q.Z.Y);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 5]
        }
        String var48 = this.q.Y.b.q.q.getPackageName();
        long var49 = this.q.Y.b.q.Z.p(var48, a1.E);
        d3.m(this.q.Y.b.q.o0);
        Long var51 = Long.valueOf(var49, a1.E);
        this.q.Y.b.q.o0.w0.b(var51, "[sgtm] Scheduling batch upload with minimum latency in millis");
        d3.j(this.q.Y.b.q.D0);
        this.q.Y.b.q.D0.m(var49, a1.E);
        return;
    }
}
