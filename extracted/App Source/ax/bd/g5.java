// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.g5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.atomic.AtomicReference;

public final class g5 implements Runnable {

    public final AtomicReference X;
    public final Object Y;
    public final Object Z;
    public final Object n0;
    public final byte q;

    public g5(k7 p0, AtomicReference p1, l9 p2, j8 p3) {
        this.q = 1;
        super();
        this.Y = p0;
        this.X = p1;
        this.Z = p2;
        this.n0 = p3;
        return;
    }

    public g5(z5 p0, AtomicReference p1, String p2, String p3) {
        this.q = 0;
        super();
        this.X = p1;
        this.Y = p2;
        this.Z = p3;
        Object var1 = Objects.requireNonNull(p0);
        this.n0 = p0;
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        if (this.Y.Z == null) {
            d3.m(this.Y.q.o0);
            this.Y.q.o0.o0.a("[sgtm] Failed to get upload batches; not connected to service");
        } else {
            t6 var3 = new t6(this.Y, this.X);
            this.Y.Z.I(this.Z, this.n0, var3);
            this.Y.v();
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.b(var2, "[sgtm] Failed to get upload batches; remote exception");
        this.X.notifyAll();
        return;
        throw var1;
        k7 var4 = this.n0.q.o();
        var4.i();
        var4.j();
        l9 var5 = var4.y(false);
        y3 var6 = new y3(var4, this.X, this.Y, this.Z, var5);
        var4.w(var6);
        return;
    }
}
