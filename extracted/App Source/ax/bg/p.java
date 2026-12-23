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
        new a();
        new p$a(new a());
        ScheduledFuture var3 = p0.a(new p$a(new a()));
        new a().q0 = var3;
        return;
    }

    public final int compareTo(Object p0) {
        int var1 = this.q0.compareTo(p0);
        return var1;
    }

    public final void g() {
        if ((this.q instanceof a$b) == null || (this.q instanceof a$b) == 0) {
            // jump to target [offset 10]
        }
        if (this.q.a == null || this.q.a == 0) {
            // jump to target [offset 4]
        }
        boolean var7 = this.q0.cancel(0);
        return;
    }

    public final long getDelay(TimeUnit p0) {
        long var1 = this.q0.getDelay(p0);
        return var1;
    }
}
