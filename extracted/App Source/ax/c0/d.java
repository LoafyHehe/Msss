// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c0.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c0;

import ax.rf.e;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

public final class d implements e {

    public final d$a X;
    public final WeakReference q;

    public d(b p0) {
        new Object();
        new d$a(new Object());
        new Object().X = new d$a(new Object());
        new WeakReference(p0);
        new Object().q = new WeakReference(p0);
        return;
    }

    public final void c(Runnable p0, Executor p1) {
        this.X.c(p0, p1);
        return;
    }

    public final boolean cancel(boolean p0) {
        Object var1 = this.q.get();
        boolean var2 = this.X.cancel(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 14]
        }
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        var1.a = 0;
        var1.b = 0;
        boolean var11 = var1.c.o(0);
        return var2;
    }

    public final Object get() {
        Object var1 = this.X.get();
        return var1;
    }

    public final Object get(long p0, TimeUnit p1) {
        Object var1 = this.X.get(p0, r3, p1);
        return var1;
    }

    public final boolean isCancelled() {
        return (this.X.q instanceof a$b);
    }

    public final boolean isDone() {
        boolean var1 = this.X.isDone();
        return var1;
    }

    public final String toString() {
        String var1 = this.X.toString();
        return var1;
    }
}
