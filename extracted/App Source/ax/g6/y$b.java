// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.y$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import ax.f6.p;

public final class y$b implements Runnable {

    public final p X;
    public final y q;

    public y$b(y p0, p p1) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        return;
    }

    public final void run() {
        Object var1 = this.q.b.remove(this.X);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 24]
        }
        Object var5 = this.q.c.remove(this.X);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 38]
        }
        var5.a(this.X);
        g var10 = g.e();
        new StringBuilder(var5);
        StringBuilder var12 = new StringBuilder(var5).append(this.X);
        StringBuilder var13 = new StringBuilder(var5).append(" is already marked as complete.");
        String var14 = new StringBuilder(var5).toString();
        var10.a("WrkTimerRunnable", var14);
        return;
        throw var14;
    }
}
