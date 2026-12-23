// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import java.util.concurrent.Callable;

public final class f implements Callable {

    public final byte a;
    public final Object b;

    public f(Object p0, byte p1) {
        this.a = p1;
        this.b = p0;
        new Object();
        return;
    }

    public final Object call() {
        Object var1 = this.b.a.get();
        long var2 = System.currentTimeMillis();
        Object var3 = this.b.c.get();
        String var4 = var3.a();
        var1.g(var2, r3, var4);
        return 0;
        throw var1;
        f var8 = this.b.a.p();
        Long var9 = var8.c("next_alarm_manager_id");
        if (var9 == null || var9 == 0) {
            // jump to target [offset 8]
        }
        long var13 = var9.longValue();
        if (0 != 2147483647) {
            // jump to target [offset 3]
        }
        f var17 = this.b.a.p();
        Long var18 = Long.valueOf(r5, r6);
        new e("next_alarm_manager_id", var18);
        var17.b(new e("next_alarm_manager_id", var18));
        Integer var21 = Integer.valueOf(0);
        return var21;
    }
}
