// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.w6 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class w6 implements Runnable {

    public final Object X;
    public final Object Y;
    public final Object Z;
    public final byte q;

    public w6(Object p0, Object p1, Object p2, byte p3) {
        this.q = p3;
        this.X = p1;
        this.Y = p2;
        this.Z = p0;
        new Object();
        return;
    }

    public final void run() {
        AlertController.b(this.Z.f, this.X, this.Y);
        return;
        d3.k(this.Z.q.n0);
        l4 var4 = this.Z.q.n0.p();
        boolean var5 = var4.i(k4.Y);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 35]
        }
        d3.m(this.Z.q.o0);
        this.Z.q.o0.t0.a("Analytics storage consent denied; will not get app instance id");
        d3.l(this.Z.q.v0);
        this.Z.q.v0.p0.set(0);
        d3.k(this.Z.q.n0);
        this.Z.q.n0.p0.b(0);
        if ("Analytics storage consent denied; will not get app instance id".Z != null && "Analytics storage consent denied; will not get app instance id".Z != 0) {
            // jump to target [offset 19]
        }
        d3.m(this.Z.q.o0);
        this.Z.q.o0.o0.a("Failed to get app instance id");
        d3.k(this.Z.q.r0);
        this.Z.q.r0.S(0, this.Y);
        String var22 = "Analytics storage consent denied; will not get app instance id".Z.f1(this.Z.q.o0.o0);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 20]
        }
        d3.l(this.Z.q.v0);
        this.Z.q.v0.p0.set(var22);
        d3.k(this.Z.q.n0);
        this.Z.q.n0.p0.b(var22);
        "Analytics storage consent denied; will not get app instance id".v();
        d3.m(this.Z.q.o0);
        this.Z.q.o0.o0.b(this.Z.q.n0.p0, this.Z.q.r0);
        return;
        d3.k(this.Z.q.r0);
        this.Z.q.r0.S(var22, this.Y);
        throw this.Z.q.r0;
    }
}
