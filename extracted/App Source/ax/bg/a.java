// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bg.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bg;

public final class a implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public a(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p0;
        this.Y = p1;
        new Object();
        return;
    }

    public final void run() {
        i$a.k(this.X, this.Y);
        return;
        f0$a.i(this.X, this.Y);
        return;
        Process.setThreadPriority(this.X.c);
        if (this.X.d == null || this.X.d == 0) {
            // jump to target [offset 5]
        }
        StrictMode.setThreadPolicy(this.X.d);
        this.Y.run();
        return;
    }
}
