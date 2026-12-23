// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ac.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ac;

import java.util.concurrent.CountDownLatch;

public final class c extends Thread {

    public final long X;
    public final CountDownLatch Y;
    public boolean Z;
    public final WeakReference q;

    public c(a p0, long p1) {
        new Thread();
        new WeakReference(p0);
        new Thread().q = new WeakReference(p0);
        new Thread().X = p1;
        new CountDownLatch(1);
        new Thread().Y = new CountDownLatch(1);
        new Thread().Z = 0;
        new Thread().start();
        return;
    }

    public final void run() {
        boolean var1 = this.Y.await(this.X, r4, TimeUnit.MILLISECONDS);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 30]
        }
        Object var5 = this.q.get();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 22]
        }
        var5.b();
        this.Z = 1;
        return;
        Object var12 = this.q.get();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 7]
        }
        var12.b();
        this.Z = 1;
        return;
    }
}
