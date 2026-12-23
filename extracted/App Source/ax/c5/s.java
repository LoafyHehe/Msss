// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;

final class s extends r {

    private final o Z;
    private final u n0;
    private final w o0;
    private final j p0;
    private boolean q0;
    private boolean r0;

    public s(i0 p0, p p1, o p2, u p3, w p4, j p5) {
        new r(p0, p1, p5);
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
        new r(p0, p1, p5).Z = p2;
        new r(p0, p1, p5).n0 = p3;
        new r(p0, p1, p5).o0 = p4;
        new r(p0, p1, p5).p0 = p5;
        return;
    }

    private void h(MotionEvent p0, o$a p1) {
        boolean var1 = this.q.j();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 10]
        }
        int var5 = Log.e("MouseInputHandler", "Call to onItemClick w/o selection.");
        return;
        if ("Call to onItemClick w/o selection." == null || "Call to onItemClick w/o selection." == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        boolean var11 = this.g("MouseInputHandler");
        if (var11 == null || var11 == 0) {
            // jump to target [offset 6]
        }
        this.a("Call to onItemClick w/o selection.");
        return;
        boolean var17 = this.f("MouseInputHandler", "Call to onItemClick w/o selection.");
        if (var17 == null || var17 == 0) {
            // jump to target [offset 7]
        }
        boolean var21 = this.q.d();
        Object var22 = "Call to onItemClick w/o selection.".b();
        boolean var23 = this.q.l(var22);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 20]
        }
        Object var27 = "Call to onItemClick w/o selection.".b();
        boolean var28 = this.q.e(var27);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 7]
        }
        this.p0.a();
        return;
        this.j(var27, this.p0);
        return;
    }

    private boolean i(MotionEvent p0) {
        boolean var1 = this.Z.f(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 30]
        }
        o$a var5 = this.Z.a(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 22]
        }
        Object var9 = var5.b();
        boolean var10 = this.q.l(var9);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 10]
        }
        boolean var14 = this.q.d();
        boolean var15 = this.e(var5);
        boolean var16 = this.n0.onContextClick(p0);
        return var16;
    }

    private void j(o$a p0, MotionEvent p1) {
        boolean var1 = p0.e(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 13]
        }
        boolean var5 = q.j(p1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        boolean var9 = this.b(p0);
        return;
        boolean var11 = this.e(p0);
        return;
    }

    public boolean onDoubleTap(MotionEvent p0) {
        this.q0 = 0;
        boolean var2 = this.Z.f(p0);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var7 = q.p(p0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        o$a var12 = this.Z.a(p0);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 12]
        }
        boolean var16 = this.o0.a(var12, p0);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean onDown(MotionEvent p0) {
        boolean var1 = q.h(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        boolean var5 = q.m(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 8]
        }
        boolean var9 = q.n(p0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 10]
        }
        this.r0 = 1;
        boolean var14 = this.i(p0);
        return var14;
        return 0;
    }

    public boolean onScroll(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        boolean var1 = q.q(p1);
        return var1;
    }

    public boolean onSingleTapConfirmed(MotionEvent p0) {
        if (this.q0 == null || this.q0 == 0) {
            // jump to target [offset 5]
        }
        this.q0 = 0;
        return 0;
        boolean var6 = this.q.j();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var11 = this.Z.e(p0);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var16 = q.p(p0);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        o$a var21 = this.Z.a(p0);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 49]
        }
        boolean var25 = var21.c();
        if (var25 != null && var25 != 0) {
            // jump to target [offset 3]
        }
        boolean var29 = this.p0.d();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 29]
        }
        boolean var33 = q.o(p0);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 23]
        }
        int var37 = this.p0.c();
        this.q.q(var37);
        int var39 = var21.a();
        this.q.g(var39);
        this.j(var39, this.q);
        return 1;
        return var37;
    }

    public boolean onSingleTapUp(MotionEvent p0) {
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 5]
        }
        this.r0 = 0;
        return 0;
        boolean var6 = this.Z.f(p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 13]
        }
        boolean var10 = this.q.d();
        this.p0.a();
        return 0;
        boolean var13 = q.p(this.p0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var18 = this.q.j();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 15]
        }
        o$a var22 = this.Z.a(this.p0);
        this.h(this.p0, var22);
        this.q0 = 1;
        return 1;
        return 0;
    }
}
