// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.g7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class g7 implements Runnable {

    public final Object X;
    public final byte q;

    public g7(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public final void run() {
        new c2(this.X, 2);
        this.X.d.execute(new c2(this.X, 2));
        return;
        this.X.Y.c();
        return;
        throw this.X.Y;
        d3.k(this.X.r0);
        this.X.r0.i();
        long var9 = this.X.r0.F();
        if (this.X.r0 != null && this.X.r0 != 0) {
            // jump to target [offset 33]
        }
        d3.l(this.X.v0);
        this.X.v0.i();
        if (this.X.v0.u0 == null || this.X.v0.u0 == 0) {
            // jump to target [offset 5]
        }
        this.X.v0.u0.c();
        d3.l(this.X.v0);
        new h7(this.X.v0, 1);
        new Thread(new h7(this.X.v0, 1));
        new Thread(new h7(this.X.v0, 1)).start();
        d3.m(new Thread(new h7(this.X.v0, 1)).o0);
        new Thread(new h7(this.X.v0, 1)).o0.r0.a("registerTrigger called but app not eligible");
        return;
        d3.m(this.X.X.Y.q.p0);
        new h7(this.X.X.Y, 0);
        this.X.X.Y.q.p0.r(new h7(this.X.X.Y, 0));
        return;
    }
}
