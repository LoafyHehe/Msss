// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.x3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.atomic.AtomicReference;

public final class x3 implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public x3(z5 p0, AtomicReference p1) {
        this.q = 1;
        super();
        this.X = p1;
        Object var1 = Objects.requireNonNull(p0);
        this.Y = p0;
        return;
    }

    public x3(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p0;
        this.Y = p1;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        l1 var1 = this.X.q.q();
        if (var1.z0 != null) {
            boolean var2 = var1.z0.equals(this.Y);
            if (!var2) {
            }
        }
        var1.z0 = this.Y;
        if (1 != 0) {
            l1 var3 = this.X.q.q();
            var3.n();
        }
        return;
        l1 var4 = this.Y.q.q();
        String var5 = var4.o();
        String var6 = this.Y.q.Z.o(var5, a1.c0);
        this.X.set(var6);
        this.X.notify();
        return;
        this.X.notify();
        throw var8;
        throw var7;
        this.X.e.A();
        this.X.e.n0(this.Y);
        return;
    }
}
