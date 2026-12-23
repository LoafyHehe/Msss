// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c7.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c7;

import android.view.View;
import java.util.Map;

public abstract class c implements View$OnClickListener {

    private Map X;
    private final long q;

    public c() {
        new c(200L, r1);
        return;
    }

    public c(long p0) {
        new Object();
        new Object().q = p0;
        new WeakHashMap();
        new Object().X = new WeakHashMap();
        return;
    }

    public abstract void a(View p0);

    public final void onClick(View p0) {
        Object var1 = this.X.get(p0);
        long var2 = SystemClock.uptimeMillis();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 16]
        }
        long var6 = var1.longValue();
        if (var1 <= 0) {
            // jump to target [offset 3]
        }
        return;
        this.a(p0);
        Long var12 = Long.valueOf(var2, r2);
        Object var13 = this.X.put(p0, var12);
        return;
    }
}
