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
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        AlertController.b(this.Z.f, this.X, this.Y);
        return;
        d3.k(this.Z.q.n0);
        l4 var1 = this.Z.q.n0.p();
        boolean var2 = var1.i(k4.Y);
        if (!var2) {
            d3.m(this.Z.q.o0);
            this.Z.q.o0.t0.a("Analytics storage consent denied; will not get app instance id");
            d3.l(this.Z.q.v0);
            this.Z.q.v0.p0.set(null);
            d3.k(this.Z.q.n0);
            this.Z.q.n0.p0.b(null);
        } else {
            if (this.Z.Z == null) {
                d3.m(this.Z.q.o0);
                this.Z.q.o0.o0.a("Failed to get app instance id");
                d3.k(this.Z.q.r0);
                this.Z.q.r0.S(null, this.Y);
            } else {
                String var5 = this.Z.Z.f1(this.X);
                if (var5 != null) {
                    d3.l(this.Z.q.v0);
                    this.Z.q.v0.p0.set(var5);
                    d3.k(this.Z.q.n0);
                    this.Z.q.n0.p0.b(var5);
                }
                this.Z.v();
                d3.m(this.Z.q.o0);
                this.Z.q.o0.o0.b(var4, var3);
                continue;
            }
        }
        return;
        d3.k(this.Z.q.r0);
        this.Z.q.r0.S(null, this.Y);
        throw var3;
    }
}
