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
        new Object();
        new Object().f = 0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 3]
        }
        t0.b(1);
        new Object().a = p0;
        new Object().b = p1;
        new Object().d = p2;
        new Object().c = p3;
        new Object().e = p4;
        return;
    }

    public static m e(i0 p0, i0$c p1, RecyclerView p2, a p3, x p4) {
        new m$a(p2);
        new m(p0, p1, new m$a(p2), p3, p4);
        return new m(p0, p1, new m$a(p2), p3, p4);
    }

    private void f() {
        this.f = 0;
        this.c.a();
        this.e.g();
        return;
    }

    private void g(int p0) {
        this.a.f(p0);
        return;
    }

    public static float h(float p0, float p1) {
        if (r1 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (0 <= 0) {
            // jump to target [offset 3]
        }
        return p0;
        return p1;
    }

    private void i(MotionEvent p0) {
        if (this.f != null && this.f != 0) {
            // jump to target [offset 9]
        }
        int var4 = Log.e("GestureSelectionHelper", "Received event while not started.");
        int var5 = this.d.a(p0);
        boolean var6 = this.b.b(var5, 1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        this.g(var5);
        Point var11 = q.b(p0);
        this.c.b(var11);
        return;
    }

    private void j() {
        this.a.m();
        this.f();
        return;
    }

    public void a(RecyclerView p0, MotionEvent p1) {
        if (this.f != null && this.f != 0) {
            // jump to target [offset 3]
        }
        boolean var4 = this.a.k();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 12]
        }
        int var8 = Log.e("GestureSelectionHelper", "Internal state of GestureSelectionHelper out of sync w/ SelectionTracker (isRangeActive is false). Ignoring event and resetting state.");
        this.f();
        int var10 = p1.getActionMasked();
        if (var10 == 1) {
            // jump to target [offset 10]
        }
        if (var10 == 2) {
            // jump to target [offset 3]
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
        if (this.f == null || this.f == 0) {
            // jump to target [offset 5]
        }
        this.a(p0, p1);
        int var5 = p1.getActionMasked();
        if (var5 == 1) {
            // jump to target [offset 7]
        }
        if (var5 == 2) {
            // jump to target [offset 4]
        }
        return 0;
        return this.f;
    }

    public void d(boolean p0) {
        return;
    }

    public void k() {
        if (this.f == null || this.f == 0) {
            // jump to target [offset 3]
        }
        return;
        this.f = 1;
        this.e.f();
        return;
    }

    public void reset() {
        this.f = 0;
        this.c.a();
        return;
    }
}
