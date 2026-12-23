// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;

abstract class r extends GestureDetector$SimpleOnGestureListener {

    private final p X;
    private final j Y;
    protected final i0 q;

    public r(i0 p0, p p1, j p2) {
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
        }
        t0.b(true);
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        return;
    }

    public static boolean c(o$a p0) {
        if (p0 != null) {
            int var1 = p0.a();
            if (var1 != -1) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(o$a p0) {
        if (p0 != null) {
            Object var1 = p0.b();
            if (var1 != null) {
                return true;
            }
        }
        return false;
    }

    public final void a(o$a p0) {
        boolean var1 = this.X.c(0);
        t0.f(null, var1);
        boolean var2 = r.c(p0);
        t0.b(var2);
        boolean var3 = r.d(p0);
        t0.b(var3);
        int var4 = p0.a();
        this.q.g(var4);
        this.Y.b(p0);
        return;
    }

    public final boolean b(o$a p0) {
        if (p0 != null) {
        } else {
        }
        t0.b(false);
        boolean var1 = r.d(p0);
        t0.b(var1);
        boolean var2 = this.q.d();
        this.Y.b(p0);
        return true;
    }

    public final boolean e(o$a p0) {
        if (p0 != null) {
        } else {
        }
        t0.b(false);
        boolean var1 = r.c(p0);
        t0.b(var1);
        boolean var2 = r.d(p0);
        t0.b(var2);
        Object var3 = p0.b();
        boolean var4 = this.q.n(var3);
        if (var4) {
            int var5 = p0.a();
            this.q.c(var5);
        }
        d0 var6 = this.q.i();
        int var7 = var6.size();
        if (var7 == 1) {
            this.Y.b(p0);
        } else {
            this.Y.a();
        }
        return true;
    }

    public boolean f(MotionEvent p0, o$a p1) {
        boolean var1 = q.j(p0);
        if (!var1) {
            boolean var2 = p1.e(p0);
            if (!var2) {
                Object var3 = p1.b();
                boolean var4 = this.q.l(var3);
                if (!var4) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean g(MotionEvent p0) {
        boolean var1 = q.o(p0);
        if (var1) {
            boolean var2 = this.q.k();
            if (var2) {
                boolean var3 = this.X.c(0);
                if (var3) {
                    return true;
                }
            }
        }
        return false;
    }
}
