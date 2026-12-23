// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import java.util.concurrent.Callable;

public final class g implements Callable {

    public final h a;
    public final short b;
    public final int c;

    public g(h p0, int p1, int p2) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        return;
    }

    public final Object call() {
        f var1 = this.a.a.p();
        Long var2 = var1.c("next_job_scheduler_id");
        if (var2 == null || var2 == 0) {
            // jump to target [offset 8]
        }
        long var6 = var2.longValue();
        if (0 != 2147483647) {
            // jump to target [offset 3]
        }
        f var10 = this.a.a.p();
        Long var11 = Long.valueOf(r6, r7);
        new e("next_job_scheduler_id", var11);
        var10.b(new e("next_job_scheduler_id", var11));
        if (this.b > 0) {
            // jump to target [offset 7]
        }
        if (0 > this.c) {
            // jump to target [offset 3]
        }
        f var20 = this.a.a.p();
        Long var21 = Long.valueOf(new e("next_job_scheduler_id", var11), r6);
        new e("next_job_scheduler_id", var21);
        var20.b(new e("next_job_scheduler_id", var21));
        Integer var24 = Integer.valueOf(this.b);
        return var24;
    }
}
