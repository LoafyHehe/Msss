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
        new FutureTask(p1, 0);
        long var3 = z2.t0.getAndIncrement();
        new FutureTask(p1, 0).q = var3;
        new FutureTask(p1, 0).Y = p3;
        new FutureTask(p1, 0).X = p2;
        if (p3 != null && p3 != 0) {
            // jump to target [offset 18]
        }
        d3.m(p0.q.o0);
        p0.q.o0.o0.a("Tasks index overflow");
        return;
    }

    public x2(z2 p0, Callable p1, boolean p2) {
        this.Z = p0;
        new FutureTask(p1);
        long var3 = z2.t0.getAndIncrement();
        new FutureTask(p1).q = var3;
        new FutureTask(p1).Y = "Task exception on worker thread";
        new FutureTask(p1).X = p2;
        if (r2 != null && r2 != 0) {
            // jump to target [offset 18]
        }
        d3.m(p0.q.o0);
        p0.q.o0.o0.a("Tasks index overflow");
        return;
    }

    public final int compareTo(Object p0) {
        if (this.X == p0.X) {
            // jump to target [offset 5]
        }
        if (this.X != null && this.X != 0) {
            // jump to target [offset 11]
        }
        if (p0 >= 0) {
            // jump to target [offset 4]
        }
        return -1;
        if (-1 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        d3.m(this.Z.q.o0);
        Long var16 = Long.valueOf(this.q, r3);
        this.Z.q.o0.p0.b(var16, "Two tasks share the same index. index");
        return 0;
    }

    public final void setException(Throwable p0) {
        d3.m(this.Z.q.o0);
        this.Z.q.o0.o0.b(p0, this.Y);
        super.setException(p0);
        return;
    }
}
