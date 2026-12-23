// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.graphics.Point;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

class c implements RecyclerView$s, c0 {

    private final c$c a;
    private final p b;
    final i0 c;
    private final b d;
    private final j e;
    private final x f;
    private final a g;
    private final n$f h;
    private Point i;
    private Point j;
    private n k;

    public c(c$c p0, a p1, p p2, i0 p3, b p4, j p5, x p6) {
        new Object();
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
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p5 == null || p5 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p6 == null || p6 == 0) {
            // jump to target [offset 3]
        }
        t0.b(1);
        new Object().a = p0;
        new Object().b = p2;
        new Object().c = p3;
        new Object().d = p4;
        new Object().e = p5;
        new Object().f = p6;
        new c$a(new Object());
        p0.a(new c$a(new Object()));
        new Object().g = p1;
        new c$b(new Object());
        new Object().h = new c$b(new Object());
        return;
    }

    public static c e(RecyclerView p0, a p1, int p2, p p3, i0 p4, i0$c p5, b p6, j p7, x p8) {
        new d(p0, p2, p3, p5);
        new c(new d(p0, p2, p3, p5), p1, p3, p4, p6, p7, p8);
        return new c(new d(p0, p2, p3, p5), p1, p3, p4, p6, p7, p8);
    }

    private void f() {
        int var1 = this.k.j();
        if (var1 == -1) {
            // jump to target [offset 21]
        }
        Object var5 = this.b.a(var1);
        boolean var6 = this.c.l(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 7]
        }
        this.c.c(var1);
        this.c.m();
        this.f.g();
        this.a.c();
        if (this.k == null || this.k == 0) {
            // jump to target [offset 10]
        }
        this.k.w();
        this.k.p();
        this.k = 0;
        this.j = 0;
        this.g.a();
        return;
    }

    private boolean g() {
        if (this.k == null || this.k == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void i() {
        if (this.j == null || this.j == 0) {
            // jump to target [offset 65]
        }
        if (this.i != null && this.i != 0) {
            // jump to target [offset 3]
        }
        int var7 = Math.min(this.j.x, this.i.x);
        int var8 = Math.min(this.j.y, this.i.y);
        int var9 = Math.max(this.j.x, this.i.x);
        int var10 = Math.max(this.j.y, this.i.y);
        new Rect(var7, var8, var9, var10);
        this.a.d(new Rect(var7, var8, var9, var10));
        return;
    }

    private boolean j(MotionEvent p0) {
        boolean var1 = q.m(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 24]
        }
        boolean var5 = q.f(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 18]
        }
        boolean var9 = this.d.a(p0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 10]
        }
        boolean var13 = this.g();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean k(MotionEvent p0) {
        boolean var1 = this.g();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        boolean var5 = q.g(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void l(MotionEvent p0) {
        boolean var1 = q.j(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        boolean var5 = this.c.d();
        Point var6 = q.b(p0);
        n var7 = this.a.b();
        this.k = var7;
        var7.a(this.h);
        this.f.f();
        this.e.a();
        this.j = var6;
        this.i = var6;
        this.k.v(var6);
        return;
    }

    public void a(RecyclerView p0, MotionEvent p1) {
        boolean var1 = this.k(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        this.f();
        return;
        boolean var7 = this.g();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        return;
        Point var12 = q.b(p1);
        this.i = var12;
        this.k.u(var12);
        this.i();
        this.g.b(this.i);
        return;
    }

    public boolean b() {
        boolean var1 = this.g();
        return var1;
    }

    public boolean c(RecyclerView p0, MotionEvent p1) {
        boolean var1 = this.j(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        this.l(p1);
        boolean var6 = this.k(p1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        this.f();
        boolean var11 = this.g();
        return var11;
    }

    public void d(boolean p0) {
        return;
    }

    public void h(RecyclerView p0, int p1, int p2) {
        boolean var1 = this.g();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (this.j != null && this.j != 0) {
            // jump to target [offset 8]
        }
        int var9 = Log.e("BandSelectionHelper", "onScrolled called while mOrigin null.");
        return;
        if (this.i != null && this.i != 0) {
            // jump to target [offset 8]
        }
        int var14 = Log.e("BandSelectionHelper", "onScrolled called while mCurrentPosition null.");
        return;
        "onScrolled called while mCurrentPosition null.".y = "onScrolled called while mCurrentPosition null.".y;
        this.i();
        return;
    }

    public void reset() {
        boolean var1 = this.g();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.a.c();
        if (this.k == null || this.k == 0) {
            // jump to target [offset 10]
        }
        this.k.w();
        this.k.p();
        this.k = 0;
        this.j = 0;
        this.g.a();
        return;
    }
}
