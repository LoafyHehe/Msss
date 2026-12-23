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
        super();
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
        } else {
        }
        t0.b(false);
        if (p5 != null) {
        } else {
        }
        t0.b(false);
        if (p6 != null) {
        }
        t0.b(true);
        this.a = p0;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        c$a var1 = new c$a(this);
        p0.a(var1);
        this.g = p1;
        c$b var2 = new c$b(this);
        this.h = var2;
        return;
    }

    public static c e(RecyclerView p0, a p1, int p2, p p3, i0 p4, i0$c p5, b p6, j p7, x p8) {
        d var1 = new d(p0, p2, p3, p5);
        c var2 = new c(var1, p1, p3, p4, p6, p7, p8);
        return var2;
    }

    private void f() {
        int var1 = this.k.j();
        if (var1 != -1) {
            Object var2 = this.b.a(var1);
            boolean var3 = this.c.l(var2);
            if (var3) {
                this.c.c(var1);
            }
        }
        this.c.m();
        this.f.g();
        this.a.c();
        if (this.k != null) {
            this.k.w();
            this.k.p();
        }
        this.k = null;
        this.j = null;
        this.g.a();
        return;
    }

    private boolean g() {
        if (this.k != null) {
            return true;
        }
        return false;
    }

    private void i() {
        if (this.j != null) {
            if (this.i == null) {
            } else {
                int var1 = Math.min(this.j.x, this.i.x);
                int var2 = Math.min(this.j.y, this.i.y);
                int var3 = Math.max(this.j.x, this.i.x);
                int var4 = Math.max(this.j.y, this.i.y);
                Rect var5 = new Rect(var1, var2, var3, var4);
                this.a.d(var5);
            }
        }
        return;
    }

    private boolean j(MotionEvent p0) {
        boolean var1 = q.m(p0);
        if (var1) {
            boolean var2 = q.f(p0);
            if (var2) {
                boolean var3 = this.d.a(p0);
                if (var3) {
                    boolean var4 = this.g();
                    if (!var4) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean k(MotionEvent p0) {
        boolean var1 = this.g();
        if (var1) {
            boolean var2 = q.g(p0);
            if (var2) {
                return true;
            }
        }
        return false;
    }

    private void l(MotionEvent p0) {
        boolean var1 = q.j(p0);
        if (!var1) {
            boolean var2 = this.c.d();
        }
        Point var3 = q.b(p0);
        n var4 = this.a.b();
        this.k = var4;
        var4.a(this.h);
        this.f.f();
        this.e.a();
        this.j = var3;
        this.i = var3;
        this.k.v(var3);
        return;
    }

    public void a(RecyclerView p0, MotionEvent p1) {
        boolean var1 = this.k(p1);
        if (var1) {
            this.f();
            return;
        }
        boolean var2 = this.g();
        if (!var2) {
            return;
        }
        Point var3 = q.b(p1);
        this.i = var3;
        this.k.u(var3);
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
        if (var1) {
            this.l(p1);
        } else {
            boolean var2 = this.k(p1);
            if (var2) {
                this.f();
            }
        }
        boolean var3 = this.g();
        return var3;
    }

    public void d(boolean p0) {
        return;
    }

    public void h(RecyclerView p0, int p1, int p2) {
        boolean var1 = this.g();
        if (!var1) {
            return;
        }
        if (this.j == null) {
            int var2 = Log.e("BandSelectionHelper", "onScrolled called while mOrigin null.");
            return;
        }
        if (this.i == null) {
            int var3 = Log.e("BandSelectionHelper", "onScrolled called while mCurrentPosition null.");
            return;
        }
        this.j.y = (this.j.y - p2);
        this.i();
        return;
    }

    public void reset() {
        boolean var1 = this.g();
        if (!var1) {
            return;
        }
        this.a.c();
        if (this.k != null) {
            this.k.w();
            this.k.p();
        }
        this.k = null;
        this.j = null;
        this.g.a();
        return;
    }
}
