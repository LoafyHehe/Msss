// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

final class y implements RecyclerView$s {

    private final o a;
    private final v b;
    private RecyclerView$s c;

    public y(o p0, v p1, RecyclerView$s p2) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 3]
        }
        t0.b(1);
        new Object().a = p0;
        new Object().b = p1;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 5]
        }
        new Object().c = p2;
        return;
        new k0();
        new Object().c = new k0();
        return;
    }

    public void a(RecyclerView p0, MotionEvent p1) {
        this.c.a(p0, p1);
        return;
    }

    public boolean c(RecyclerView p0, MotionEvent p1) {
        boolean var1 = q.l(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 17]
        }
        boolean var5 = this.a.d(p1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 9]
        }
        boolean var9 = this.b.a(p1);
        return var9;
        boolean var11 = this.c.c(var9, p1);
        return var11;
    }

    public void d(boolean p0) {
        this.c.d(p0);
        return;
    }
}
