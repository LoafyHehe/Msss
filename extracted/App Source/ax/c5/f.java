// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

class f implements RecyclerView$s, c0 {

    private final RecyclerView$s a;
    private boolean b;

    public f(RecyclerView$s p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public void a(RecyclerView p0, MotionEvent p1) {
        boolean var1 = this.a.c(p0, p1);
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
            // jump to target [offset 12]
        }
        boolean var12 = this.a.c(p0, p1);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void d(boolean p0) {
        this.b = 1;
        return;
    }

    public void reset() {
        this.b = 0;
        return;
    }
}
