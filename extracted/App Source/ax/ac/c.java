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
        super();
        WeakReference var1 = new WeakReference(p0);
        this.q = var1;
        this.X = p1;
        CountDownLatch var2 = new CountDownLatch(1);
        this.Y = var2;
        this.Z = false;
        this.start();
        return;
    }

    public final void run() {
        boolean var1 = this.Y.await(this.X, r4, TimeUnit.MILLISECONDS);
        if (!var1) {
            Object var2 = this.q.get();
            if (var2 != null) {
                var2.b();
                this.Z = true;
                return;
                Object var3 = this.q.get();
                if (var3 != null) {
                    var3.b();
                    this.Z = true;
                }
            }
        }
        return;
    }
}
