// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.m0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;

final class m0 extends r {

    private final o Z;
    private final i0$c n0;
    private final w o0;
    private final v p0;
    private final Runnable q0;
    private final Runnable r0;
    private final Runnable s0;

    public m0(i0 p0, p p1, o p2, i0$c p3, Runnable p4, v p5, w p6, j p7, Runnable p8, Runnable p9) {
        new r(p0, p1, p7);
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
        if (p6 == null || p6 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p5 == null || p5 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p8 == null || p8 == 0) {
            // jump to target [offset 3]
        }
        t0.b(1);
        new r(p0, p1, p7).Z = p2;
        new r(p0, p1, p7).n0 = p3;
        new r(p0, p1, p7).q0 = p4;
        new r(p0, p1, p7).o0 = p6;
        new r(p0, p1, p7).p0 = p5;
        new r(p0, p1, p7).r0 = p8;
        new r(p0, p1, p7).s0 = p9;
        return;
    }

    public boolean onDoubleTapEvent(MotionEvent p0) {
        boolean var1 = q.g(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        boolean var5 = this.onSingleTapUp(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void onLongPress(MotionEvent p0) {
        boolean var1 = this.Z.f(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        o$a var5 = this.Z.a(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        this.s0.run();
        boolean var10 = this.g(p0);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 11]
        }
        this.a(var5);
        this.r0.run();
        return;
        Object var17 = var5.b();
        boolean var18 = this.q.l(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 16]
        }
        boolean var22 = this.p0.a(this.r0);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 53]
        }
        this.r0.run();
        return;
        Object var28 = this.p0.b();
        boolean var29 = this.n0.c(var28, 1);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 34]
        }
        boolean var33 = this.e(this.p0);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 28]
        }
        boolean var37 = this.n0.a();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 15]
        }
        boolean var41 = this.q.k();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 7]
        }
        this.q0.run();
        this.r0.run();
        return;
    }

    public boolean onSingleTapUp(MotionEvent p0) {
        o$a var1 = this.Z.a(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 72]
        }
        boolean var5 = var1.c();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        boolean var9 = this.q.j();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 39]
        }
        boolean var13 = this.g(p0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 6]
        }
        this.a(var1);
        Object var18 = var1.b();
        boolean var19 = this.q.l(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 12]
        }
        Object var23 = var1.b();
        boolean var24 = this.q.e(var23);
        boolean var25 = this.e(var23);
        return 1;
        boolean var27 = var23.e(1);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 7]
        }
        boolean var31 = this.e(var23);
        return var31;
        boolean var33 = this.o0.a(var23, var31);
        return var33;
        boolean var35 = this.q.d();
        return var35;
    }
}
