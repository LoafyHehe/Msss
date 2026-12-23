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
        super();
        k0 var1 = new k0();
        l0 var2 = new l0(var1);
        this.a = var2;
        return;
    }

    public void a(RecyclerView p0, MotionEvent p1) {
        if (!this.b) {
            Object var1 = this.a.a(p1);
            var1.a(p0, p1);
        }
        return;
    }

    public boolean b() {
        return this.b;
    }

    public boolean c(RecyclerView p0, MotionEvent p1) {
        if (this.b) {
            boolean var1 = q.e(p1);
            if (var1) {
                this.b = false;
            }
        }
        if (!this.b) {
            Object var2 = this.a.a(p1);
            boolean var3 = var2.c(p0, p1);
            if (var3) {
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
        return;
    }

    public void e(int p0, RecyclerView$s p1) {
        if (p1 != null) {
        } else {
        }
        t0.b(false);
        this.a.b(p0, p1);
        return;
    }

    public void reset() {
        this.b = false;
        return;
    }
}
