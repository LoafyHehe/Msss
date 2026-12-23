// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

final class m implements RecyclerView$s, c0 {

    private final i0 a;
    private final i0$c b;
    private final a c;
    private final m$b d;
    private final x e;
    private boolean f;

    public m(i0 p0, i0$c p1, m$b p2, a p3, x p4) {
        super();
        this.f = false;
        if (p0 != null) {
        } else {
        }
        t0.b(false);
        if (p1 != null) {
        } else {
        }
        t0.b(false);
        if (p2 != null) {
        } else {
        }
        t0.b(false);
        if (p3 != null) {
        } else {
        }
        t0.b(false);
        if (p4 != null) {
        }
        t0.b(true);
        this.a = p0;
        this.b = p1;
        this.d = p2;
        this.c = p3;
        this.e = p4;
        return;
    }

    public static m e(i0 p0, i0$c p1, RecyclerView p2, a p3, x p4) {
        m$a var1 = new m$a(p2);
        m var2 = new m(p0, p1, var1, p3, p4);
        return var2;
    }

    private void f() {
        this.f = false;
        this.c.a();
        this.e.g();
        return;
    }

    private void g(int p0) {
        this.a.f(p0);
        return;
    }

    public static float h(float p0, float p1) {
        if (r1 < 0) {
            return 0;
        }
        if (0 > 0) {
            return p0;
        }
        return p1;
    }

    private void i(MotionEvent p0) {
        if (!this.f) {
            int var1 = Log.e("GestureSelectionHelper", "Received event while not started.");
        }
        int var2 = this.d.a(p0);
        boolean var3 = this.b.b(var2, true);
        if (var3) {
            this.g(var2);
        }
        Point var4 = q.b(p0);
        this.c.b(var4);
        return;
    }

    private void j() {
        this.a.m();
        this.f();
        return;
    }

    public void a(RecyclerView p0, MotionEvent p1) {
        if (!this.f) {
        } else {
            boolean var1 = this.a.k();
            if (!var1) {
                int var2 = Log.e("GestureSelectionHelper", "Internal state of GestureSelectionHelper out of sync w/ SelectionTracker (isRangeActive is false). Ignoring event and resetting state.");
                this.f();
            }
            int var3 = p1.getActionMasked();
            if (var3 == 1) { break; }
            if (var3 == 2) { break; }
        }
        return;
        this.i(p1);
        return;
        this.j();
        return;
    }

    public boolean b() {
        return this.f;
    }

    public boolean c(RecyclerView p0, MotionEvent p1) {
        if (this.f) {
            this.a(p0, p1);
        }
        int var1 = p1.getActionMasked();
        if (var1 != 1) {
            if (var1 != 2) {
                return false;
            }
        }
        return this.f;
    }

    public void d(boolean p0) {
        return;
    }

    public void k() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.e.f();
        return;
    }

    public void reset() {
        this.f = false;
        this.c.a();
        return;
    }
}
