// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d6.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d6;

public final class h implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public h(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p0;
        this.Y = p1;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        k$a.d(this.X, this.Y);
        return;
        y0.D0(this.X, this.Y);
        return;
        this.X.a(this.Y);
        return;
        Iterator var1 = this.X.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            var3.a(this.Y.e);
            continue;
        }
        return;
    }
}
