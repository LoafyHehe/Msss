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
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        c2 var1 = new c2(this.X, 2);
        this.X.d.execute(var1);
        return;
        this.X.Y.c();
        return;
        throw var2;
        d3.k(this.X.r0);
        this.X.r0.i();
        long var3 = this.X.r0.F();
        if (Long.compare(var3, 1L) == 0) {
            d3.l(this.X.v0);
            this.X.v0.i();
            if (this.X.v0.u0 != null) {
                this.X.v0.u0.c();
            }
            d3.l(this.X.v0);
            h7 var4 = new h7(this.X.v0, 1);
            Thread var5 = new Thread(var4);
            var5.start();
        } else {
            d3.m(this.X.o0);
            this.X.o0.r0.a("registerTrigger called but app not eligible");
        }
        return;
        d3.m(this.X.X.Y.q.p0);
        h7 var6 = new h7(this.X.X.Y, 0);
        this.X.X.Y.q.p0.r(var6);
        return;
    }
}
