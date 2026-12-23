// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

final class k implements RecyclerView$s, c0 {

    private final GestureDetector a;
    private boolean b;

    public k(GestureDetector p0) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        new Object().a = p0;
        return;
    }

    private void e() {
        MotionEvent var1 = q.a();
        boolean var2 = this.a.onTouchEvent(var1);
        return;
    }

    public void a(RecyclerView p0, MotionEvent p1) {
        return;
    }

    public boolean b() {
        return 1;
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
        boolean var12 = this.a.onTouchEvent(p1);
        if (var12 == null || var12 == 0) {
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
        this.e();
        return;
    }

    public void reset() {
        this.b = 0;
        this.e();
        return;
    }
}
