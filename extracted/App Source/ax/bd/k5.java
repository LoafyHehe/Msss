// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.k5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.atomic.AtomicReference;

public final class k5 implements Runnable {

    public final z5 X;
    public final AtomicReference q;

    public k5(z5 p0, AtomicReference p1) {
        new Object();
        new Object().q = p1;
        Object var3 = Objects.requireNonNull(p0);
        new Object().X = p0;
        return;
    }

    public final void run() {
        l1 var1 = this.X.q.q();
        String var2 = var1.o();
        double var3 = this.X.q.Z.r(var2, a1.f0);
        Double var4 = Double.valueOf(var3, this.X.q.Z);
        this.q.set(var4);
        this.q.notify();
        return;
        this.q.notify();
        throw this.q;
        throw this.q;
    }
}
