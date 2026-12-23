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
        super();
        if (p0 != null) {
        } else {
        }
        t0.b(false);
        this.a = p0;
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
        return true;
    }

    public boolean c(RecyclerView p0, MotionEvent p1) {
        if (this.b) {
            boolean var1 = q.e(p1);
            if (var1) {
                this.b = false;
            }
        }
        if (!this.b) {
            boolean var2 = this.a.onTouchEvent(p1);
            if (var2) {
                return true;
            }
        }
        return false;
    }

    public void d(boolean p0) {
        if (!p0) {
            return;
        }
        this.b = p0;
        this.e();
        return;
    }

    public void reset() {
        this.b = false;
        this.e();
        return;
    }
}
