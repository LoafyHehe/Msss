// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bg.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bg;

import ax.eo.b;

public final class e implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public e(b p0, Runnable p1) {
        this.q = 1;
        super();
        this.Y = p0;
        this.X = p1;
        return;
    }

    public e(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p0;
        this.Y = p1;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        k$a.b(this.X, this.Y);
        return;
        w.a(this.X, this.Y);
        return;
        f0$a.e(this.X, this.Y);
        return;
        b.h(this.Y, this.X);
        return;
        this.X.run();
        return;
        boolean var2 = this.Y.a.p(var1);
        throw var1;
    }
}
