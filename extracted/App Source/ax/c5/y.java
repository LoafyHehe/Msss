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
        super();
        if (p0 != null) {
        } else {
        }
        t0.b(false);
        if (p1 != null) {
        }
        t0.b(true);
        this.a = p0;
        this.b = p1;
        if (p2 != null) {
            this.c = p2;
            return;
        }
        k0 var1 = new k0();
        this.c = var1;
        return;
    }

    public void a(RecyclerView p0, MotionEvent p1) {
        this.c.a(p0, p1);
        return;
    }

    public boolean c(RecyclerView p0, MotionEvent p1) {
        boolean var1 = q.l(p1);
        if (var1) {
            boolean var2 = this.a.d(p1);
            if (var2) {
                boolean var3 = this.b.a(p1);
                return var3;
            }
        }
        boolean var4 = this.c.c(p0, p1);
        return var4;
    }

    public void d(boolean p0) {
        this.c.d(p0);
        return;
    }
}
