// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i;

public final class j implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public j(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p0;
        this.Y = p1;
        new Object();
        return;
    }

    public final void run() {
        i$a.c(this.X, this.Y);
        return;
        this.X.c(this.Y);
        return;
        l.a(this.X.h, e.Y);
        this.Y.countDown();
        return;
        f0$a.f(e.Y, this.Y);
        return;
        ComponentActivity.access$addObserverForBackInvoker(e.Y, this.Y);
        return;
    }
}
