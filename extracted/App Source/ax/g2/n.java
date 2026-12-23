// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

public final class n implements Runnable {

    public final c$n X;
    public final c$p q;

    public n(c$n p0, c$p p1) {
        new Object();
        new Object().X = p0;
        new Object().q = p1;
        return;
    }

    public final void run() {
        IBinder var1 = this.q.a.getBinder();
        Object var2 = this.X.a.n0.remove(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 6]
        }
        boolean var6 = var1.unlinkToDeath(var2, 0);
        return;
    }
}
