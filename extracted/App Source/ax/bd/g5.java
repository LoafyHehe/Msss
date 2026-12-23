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
        new Object();
        new Object().Y = p0;
        new Object().X = p1;
        new Object().Z = p2;
        new Object().n0 = p3;
        return;
    }

    public g5(z5 p0, AtomicReference p1, String p2, String p3) {
        this.q = 0;
        new Object();
        new Object().X = p1;
        new Object().Y = p2;
        new Object().Z = p3;
        Object var6 = Objects.requireNonNull(p0);
        new Object().n0 = p0;
        return;
    }

    public final void run() {
        if (this.Y.Z != null && this.Y.Z != 0) {
            // jump to target [offset 24]
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.a("[sgtm] Failed to get upload batches; not connected to service");
        new t6(this.Y, this.X);
        this.Y.Z.I(this.Y.q.o0.o0, "[sgtm] Failed to get upload batches; not connected to service", new t6(this.Y, this.X));
        this.Y.v();
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.b(this.Y.q.o0.o0, "[sgtm] Failed to get upload batches; remote exception");
        this.X.notifyAll();
        return;
        throw this.Y.q.o0.o0;
        k7 var14 = this.n0.q.o();
        var14.i();
        var14.j();
        l9 var17 = var14.y(0);
        new y3(var14, this.X, this.Y, this.Z, var17);
        var14.w(new y3(var14, this.X, this.Y, this.Z, var17));
        return;
    }
}
