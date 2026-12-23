// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c7.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c7;

import android.view.View;
import android.widget.AdapterView;

public abstract class d implements AdapterView$OnItemClickListener {

    private Long X;
    private final long q;

    public d() {
        new d(200L, r1);
        return;
    }

    public d(long p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public abstract void a(AdapterView p0, View p1, int p2, long p3);

    public void onItemClick(AdapterView p0, View p1, int p2, long p3) {
        long var1 = SystemClock.uptimeMillis();
        if (this.X == null || this.X == 0) {
            // jump to target [offset 16]
        }
        long var5 = this.X.longValue();
        if (r6 <= 0) {
            // jump to target [offset 3]
        }
        return;
        this.a(p0, p1, p2, p3, r12);
        Long var11 = Long.valueOf(var1, r1);
        this.X = var11;
        return;
    }
}
