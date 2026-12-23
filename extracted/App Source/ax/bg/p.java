// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bg.p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bg;

import ax.c0.a;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class p extends a implements ScheduledFuture {

    public final ScheduledFuture q0;

    public p(p$b p0) {
        super();
        p$a var1 = new p$a(this);
        ScheduledFuture var2 = p0.a(var1);
        this.q0 = var2;
        return;
    }

    public final int compareTo(Object p0) {
        int var1 = this.q0.compareTo(p0);
        return var1;
    }

    public final void g() {
        if ((this.q instanceof a$b)) {
            if (this.q.a) {
            } else {
            }
        }
        boolean var1 = this.q0.cancel(false);
        return;
    }

    public final long getDelay(TimeUnit p0) {
        long var1 = this.q0.getDelay(p0);
        return var1;
    }
}
