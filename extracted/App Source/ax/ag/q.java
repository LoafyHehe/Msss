// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ag.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ag;

public final class q implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public q(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p0;
        this.Y = p1;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        i$a.d(this.X, this.Y);
        return;
        y0.B0(this.X, this.Y);
        return;
        Object var1 = this.X.getKey();
        var1.a(this.Y);
        throw 0;
    }
}
