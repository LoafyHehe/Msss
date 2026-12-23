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
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        Object var1 = Objects.requireNonNull(p0);
        this.n0 = p0;
        return;
    }

    public final void run() {
        k7 var1 = this.n0.q.o();
        var1.i();
        var1.j();
        l9 var2 = var1.y(false);
        e7 var3 = new e7(var1, this.q, this.X, this.Y, var2, this.Z);
        var1.w(var3);
        return;
    }
}
