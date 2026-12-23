// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.r5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.atomic.AtomicReference;

public final class r5 implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public r5(k7 p0, j6 p1) {
        this.q = 1;
        super();
        this.X = p1;
        Object var1 = Objects.requireNonNull(p0);
        this.Y = p0;
        return;
    }

    public r5(z5 p0, AtomicReference p1) {
        this.q = 0;
        super();
        this.X = p0;
        this.Y = p1;
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        if (this.Y.Z == null) {
            d3.m(this.Y.q.o0);
            this.Y.q.o0.o0.a("Failed to send current screen to service");
        } else {
            if (this.X == null) {
                String var1 = this.Y.q.q.getPackageName();
                this.Y.Z.Y(0L, r5, null, null, var1);
            } else {
                String var3 = this.Y.q.q.getPackageName();
                this.Y.Z.Y(this.X.c, r5, this.X.a, this.X.b, var3);
                this.Y.v();
            }
            d3.m(this.Y.q.o0);
            this.Y.q.o0.o0.b(var2, "Failed to send current screen to the service");
        }
        return;
        d3.k(this.Y.q.o0.o0.q.n0);
        Bundle var4 = this.Y.q.o0.o0.q.n0.w0.a();
        k7 var5 = this.Y.q.o0.o0.q.o();
        var5.i();
        var5.j();
        l9 var6 = var5.y(false);
        y6 var7 = new y6(var5, "Failed to send current screen to the service", var6, var4, 1);
        var5.w(var7);
        return;
    }
}
