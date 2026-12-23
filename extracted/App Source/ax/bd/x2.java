// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.x2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public final class x2 extends FutureTask implements Comparable {

    public final boolean X;
    public final String Y;
    public final z2 Z;
    public final long q;

    public x2(z2 p0, Runnable p1, boolean p2, String p3) {
        this.Z = p0;
        super(p1, null);
        long var1 = z2.t0.getAndIncrement();
        this.q = var1;
        this.Y = p3;
        this.X = p2;
        if (Long.compare(var1, 9223372036854775807L) == 0) {
            d3.m(p0.q.o0);
            p0.q.o0.o0.a("Tasks index overflow");
        }
        return;
    }

    public x2(z2 p0, Callable p1, boolean p2) {
        this.Z = p0;
        super(p1);
        long var1 = z2.t0.getAndIncrement();
        this.q = var1;
        this.Y = "Task exception on worker thread";
        this.X = p2;
        if (Long.compare(var1, 9223372036854775807L) == 0) {
            d3.m(p0.q.o0);
            p0.q.o0.o0.a("Tasks index overflow");
        }
        return;
    }

    public final int compareTo(Object p0) {
        if (this.X != p0.X) {
            if (this.X) { break; }
        } else {
            if (Long.compare(this.q, p0.q) < 0) {
                return -1;
            }
            if (Long.compare(this.q, p0.q) <= 0) { break; }
        }
        return 1;
        d3.m(this.Z.q.o0);
        Long var1 = Long.valueOf(this.q);
        this.Z.q.o0.p0.b(var1, "Two tasks share the same index. index");
        return 0;
    }

    public final void setException(Throwable p0) {
        d3.m(this.Z.q.o0);
        this.Z.q.o0.o0.b(p0, this.Y);
        super.setException(p0);
        return;
    }
}
