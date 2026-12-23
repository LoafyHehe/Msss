// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

class g implements RecyclerView$s, c0 {

    private boolean a;

    public g() {
        new Object();
        return;
    }

    public void a(RecyclerView p0, MotionEvent p1) {
        return;
    }

    public boolean b() {
        return this.a;
    }

    public boolean c(RecyclerView p0, MotionEvent p1) {
        boolean var1 = q.g(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        if (this.a == null || this.a == 0) {
            // jump to target [offset 6]
        }
        this.a = 0;
        return 1;
        boolean var10 = q.e(p1);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 11]
        }
        boolean var14 = this.b();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 5]
        }
        this.reset();
        return 0;
    }

    public void d(boolean p0) {
        new UnsupportedOperationException("Wrap me in an InterceptFilter.");
        throw new UnsupportedOperationException("Wrap me in an InterceptFilter.");
    }

    public void e() {
        this.a = 1;
        return;
    }

    public void reset() {
        this.a = 0;
        return;
    }
}
