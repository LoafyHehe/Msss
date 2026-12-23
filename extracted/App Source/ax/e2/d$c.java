// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e2.d$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e2;

public final class d$c implements Runnable {

    public final d X;
    public final Object q;

    public d$c(d p0, Object p1) {
        new Object();
        new Object().X = p0;
        new Object().q = p1;
        return;
    }

    public final void run() {
        boolean var1 = this.X.Y.get();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        this.X.b(this.q);
        this.X.c(this.q);
        this.X.X = d$d.Y;
        return;
    }
}
