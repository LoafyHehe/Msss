// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

final class i implements RecyclerView$s, c0 {

    private final l0 a;
    private boolean b;

    public i() {
        new Object();
        new k0();
        new l0(new k0());
        new Object().a = new l0(new k0());
        return;
    }

    public void a(RecyclerView p0, MotionEvent p1) {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 13]
        }
        Object var4 = this.a.a(p1);
        var4.a(p0, p1);
        return;
    }

    public boolean b() {
        return this.b;
    }

    public boolean c(RecyclerView p0, MotionEvent p1) {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 10]
        }
        boolean var4 = q.e(p1);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        this.b = 0;
        if (this.b != null && this.b != 0) {
            // jump to target [offset 18]
        }
        Object var12 = this.a.a(p1);
        boolean var13 = var12.c(p0, p1);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void d(boolean p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.b = p0;
        return;
    }

    public void e(int p0, RecyclerView$s p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        this.a.b(p0, p1);
        return;
    }

    public void reset() {
        this.b = 0;
        return;
    }
}
