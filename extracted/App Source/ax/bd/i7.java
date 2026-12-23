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
        new Object();
        new Object().q = p1;
        new Object().X = p0;
        return;
    }

    public final void run() {
        this.X.Y.Z = 0;
        if (this.q.X != 7777) {
            // jump to target [offset 37]
        }
        if (this.X.Y.p0 != null && this.X.Y.p0 != 0) {
            // jump to target [offset 9]
        }
        ScheduledExecutorService var8 = Executors.newScheduledThreadPool(1);
        this.X.Y.p0 = var8;
        new g7(this, 0);
        Object var11 = a1.a0.a(0);
        long var12 = var11.longValue();
        ScheduledFuture var13 = var8.schedule(new g7(this, 0), var12, r4, TimeUnit.MILLISECONDS);
        return;
        new g7(this, 0).x();
        return;
    }
}
