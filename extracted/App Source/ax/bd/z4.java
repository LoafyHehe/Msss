// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.z4 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class z4 implements Runnable {

    public final long X;
    public final d1 Y;
    public final byte q;

    public z4(x7 p0, long p1) {
        this.q = 1;
        new Object();
        new Object().X = p1;
        Object var4 = Objects.requireNonNull(p0);
        new Object().Y = p0;
        return;
    }

    public z4(z5 p0, long p1) {
        this.q = 0;
        new Object();
        new Object().X = p1;
        Object var4 = Objects.requireNonNull(p0);
        new Object().Y = p0;
        return;
    }

    public final void run() {
        this.Y.i();
        this.Y.m();
        d3.m(this.Y.q.o0);
        Long var4 = Long.valueOf(this.X, r2);
        this.Y.q.o0.w0.b(var4, "Activity resumed, time");
        boolean var6 = this.Y.q.Z.s(0, a1.V0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 27]
        }
        boolean var10 = this.Y.q.Z.w();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 6]
        }
        if (this.Y.Z == null || this.Y.Z == 0) {
            // jump to target [offset 50]
        }
        this.Y.o0.d.i();
        this.Y.o0.c.c();
        this.Y.o0.a = this.X;
        this.Y.o0.b = this.X;
        boolean var21 = this.Y.q.Z.w();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 15]
        }
        d3.k(this.Y.o0.c.n0);
        boolean var26 = this.Y.o0.c.n0.B0.a();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 16]
        }
        this.Y.o0.d.i();
        this.Y.o0.c.c();
        this.Y.o0.a = this.X;
        this.Y.o0.b = this.X;
        this.Y.p0.b.i();
        if (this.Y.p0.a == null || this.Y.p0.a == 0) {
            // jump to target [offset 7]
        }
        this.Y.p0.b.Y.removeCallbacks(this.Y.p0.a);
        d3.k(this.Y.p0.b.q.n0);
        this.Y.p0.b.q.n0.B0.b(0);
        this.Y.p0.b.i();
        this.Y.p0.b.Z = 0;
        boolean var43 = this.Y.p0.b.q.Z.s(0, a1.U0);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 27]
        }
        d3.l(this.Y.p0.b.q.v0);
        if (this.Y.p0.b.q.v0.w0 == null || this.Y.p0.b.q.v0.w0 == 0) {
            // jump to target [offset 20]
        }
        d3.m(this.Y.p0.b.q.o0);
        this.Y.p0.b.q.o0.w0.a("Retrying trigger URI registration in foreground");
        d3.l(this.Y.p0.b.q.v0);
        this.Y.p0.b.q.v0.G();
        this.Y.n0.a.i();
        boolean var56 = this.Y.n0.a.q.a();
        if (var56 != null && var56 != 0) {
            // jump to target [offset 3]
        }
        Class var60 = this.Y.n0.a.q.t0.getClass();
        long var61 = System.currentTimeMillis();
        this.Y.n0.b(var61, var56);
        return;
        d3.k(this.Y.q.n0);
        this.Y.q.n0.t0.b(var61, var56);
        d3.m(this.Y.q.o0);
        Long var67 = Long.valueOf(var61, var56);
        this.Y.q.o0.v0.b(var67, "Session timeout duration set");
        return;
    }
}
