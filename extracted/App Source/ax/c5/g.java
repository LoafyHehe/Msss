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
        super();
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
        if (var1) {
            if (this.a) {
                this.a = false;
                return true;
            }
        }
        boolean var2 = q.e(p1);
        if (var2) {
            boolean var3 = this.b();
            if (var3) {
                this.reset();
            }
        }
        return false;
    }

    public void d(boolean p0) {
        UnsupportedOperationException var1 = new UnsupportedOperationException("Wrap me in an InterceptFilter.");
        throw var1;
    }

    public void e() {
        this.a = true;
        return;
    }

    public void reset() {
        this.a = false;
        return;
    }
}
