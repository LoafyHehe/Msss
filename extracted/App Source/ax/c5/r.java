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
        new GestureDetector$SimpleOnGestureListener();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 3]
        }
        t0.b(1);
        new GestureDetector$SimpleOnGestureListener().q = p0;
        new GestureDetector$SimpleOnGestureListener().X = p1;
        new GestureDetector$SimpleOnGestureListener().Y = p2;
        return;
    }

    public static boolean c(o$a p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 11]
        }
        int var4 = p0.a();
        if (var4 == -1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean d(o$a p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 10]
        }
        Object var4 = p0.b();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final void a(o$a p0) {
        boolean var1 = this.X.c(0);
        t0.f(0, var1);
        boolean var3 = r.c(p0);
        t0.b(var3);
        boolean var5 = r.d(p0);
        t0.b(var5);
        int var7 = p0.a();
        this.q.g(var7);
        this.Y.b(p0);
        return;
    }

    public final boolean b(o$a p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        boolean var5 = r.d(p0);
        t0.b(var5);
        boolean var7 = this.q.d();
        this.Y.b(p0);
        return 1;
    }

    public final boolean e(o$a p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        boolean var5 = r.c(p0);
        t0.b(var5);
        boolean var7 = r.d(p0);
        t0.b(var7);
        Object var9 = p0.b();
        boolean var10 = this.q.n(var9);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 11]
        }
        int var14 = p0.a();
        this.q.c(var14);
        d0 var16 = this.q.i();
        int var17 = var16.size();
        if (var17 != 1) {
            // jump to target [offset 6]
        }
        this.Y.b(p0);
        this.Y.a();
        return 1;
    }

    public boolean f(MotionEvent p0, o$a p1) {
        boolean var1 = q.j(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 22]
        }
        boolean var5 = p1.e(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 16]
        }
        Object var9 = p1.b();
        boolean var10 = this.q.l(var9);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final boolean g(MotionEvent p0) {
        boolean var1 = q.o(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 20]
        }
        boolean var5 = this.q.k();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 12]
        }
        boolean var9 = this.X.c(0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
