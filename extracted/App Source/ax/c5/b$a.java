// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

public final class b$a extends b {

    private final RecyclerView a;
    private final o b;

    public b$a(RecyclerView p0, o p1) {
        new b();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 3]
        }
        t0.b(1);
        new b().a = p0;
        new b().b = p1;
        return;
    }

    public boolean a(MotionEvent p0) {
        boolean var1 = b.b(this.a);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 29]
        }
        boolean var5 = this.a.R();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        o$a var9 = this.b.a(p0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 10]
        }
        boolean var13 = var9.d(p0);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }
}
