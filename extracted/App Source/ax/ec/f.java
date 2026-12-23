// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ec.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ec;

import android.content.Context;
import ax.e2.a;
import java.util.Set;
import java.util.concurrent.Semaphore;

public final class f extends a {

    public final Semaphore o;
    public final Set p;

    public f(Context p0, Set p1) {
        new a(p0);
        new Semaphore(0);
        new a(p0).o = new Semaphore(0);
        new a(p0).p = p1;
        return;
    }

    public final Object I() {
        Iterator var1 = this.p.iterator();
        boolean var2 = var1.hasNext();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 29]
        }
        boolean var6 = this.o.tryAcquire(0, 5L, r5, TimeUnit.SECONDS);
        int var7 = Log.i("GACSignInLoader", "Unexpected InterruptedException", this.o);
        Thread var8 = Thread.currentThread();
        var8.interrupt();
        return 0;
        Object var11 = var8.next();
        Class var12 = var11.getClass();
        d.k();
        return 0;
    }

    public final void t() {
        int var1 = this.o.drainPermits();
        this.a();
        return;
    }
}
