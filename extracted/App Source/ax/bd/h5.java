// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.h5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.atomic.AtomicReference;

public final class h5 implements Runnable {

    public final String X;
    public final String Y;
    public final boolean Z;
    public final z5 n0;
    public final AtomicReference q;

    public h5(z5 p0, AtomicReference p1, String p2, String p3, boolean p4) {
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p3;
        new Object().Z = p4;
        Object var6 = Objects.requireNonNull(p0);
        new Object().n0 = p0;
        return;
    }

    public final void run() {
        k7 var1 = this.n0.q.o();
        var1.i();
        var1.j();
        l9 var4 = var1.y(0);
        new e7(var1, this.q, this.X, this.Y, var4, this.Z);
        var1.w(new e7(var1, this.q, this.X, this.Y, var4, this.Z));
        return;
    }
}
