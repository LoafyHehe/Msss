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
        this(200L);
        return;
    }

    public c(long p0) {
        super();
        this.q = p0;
        WeakHashMap var1 = new WeakHashMap();
        this.X = var1;
        return;
    }

    public abstract void a(View p0);

    public final void onClick(View p0) {
        Object var1 = this.X.get(p0);
        long var2 = SystemClock.uptimeMillis();
        if (var1 != null) {
            long var3 = var1.longValue();
            if (Long.compare((var2 - var3), this.q) <= 0) {
                return;
            }
        }
        this.a(p0);
        Long var4 = Long.valueOf(var2);
        Object var5 = this.X.put(p0, var4);
        return;
    }
}
