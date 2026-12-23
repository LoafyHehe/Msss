// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.i7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.fc.c;

public final class i7 implements Runnable {

    public final j7 X;
    public final c q;

    public i7(j7 p0, c p1) {
        super();
        this.q = p1;
        this.X = p0;
        return;
    }

    public final void run() {
        this.X.Y.Z = null;
        if (this.q.X == 7777) {
            if (this.X.Y.p0 == null) {
                ScheduledExecutorService var1 = Executors.newScheduledThreadPool(1);
                this.X.Y.p0 = var1;
            }
            g7 var2 = new g7(this, 0);
            Object var3 = a1.a0.a(null);
            long var4 = var3.longValue();
            ScheduledFuture var5 = var1.schedule(var2, var4, r4, TimeUnit.MILLISECONDS);
            return;
        }
        this.X.Y.x();
        return;
    }
}
