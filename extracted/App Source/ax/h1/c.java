// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h1.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h1;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.OverScroller;

public final class c {

    public static final c$a x;
    public byte a;
    public int b;
    public int c;
    public float[] d;
    public float[] e;
    public float[] f;
    public float[] g;
    public int[] h;
    public int[] i;
    public int[] j;
    public int k;
    public VelocityTracker l;
    public final float m;
    public float n;
    public int o;
    public final int p;
    public byte q;
    public final OverScroller r;
    public final c$c s;
    public View t;
    public boolean u;
    public final ViewGroup v;
    public final c$b w;

    static {
        new Object();
        c.x = new Object();
        return;
    }

    public c(Context p0, ViewGroup p1, c$c p2) {
        new Object();
        new Object().c = -1;
        new c$b(new Object());
        new Object().w = new c$b(new Object());
        if (p1 == null || p1 == 0) {
            // jump to target [offset 70]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 62]
        }
        new Object().v = p1;
        new Object().s = p2;
        ViewConfiguration var13 = ViewConfiguration.get(p0);
        Resources var14 = p0.getResources();
        DisplayMetrics var15 = var14.getDisplayMetrics();
        new Object().p = var15.density;
        new Object().o = var15.density;
        int var18 = var13.getScaledTouchSlop();
        new Object().b = var18;
        int var20 = var13.getScaledMaximumFlingVelocity();
        new Object().m = var20;
        int var22 = var13.getScaledMinimumFlingVelocity();
        new Object().n = var22;
        new OverScroller(p0, c.x);
        new Object().r = new OverScroller(p0, c.x);
        return;
        g.l("Callback may not be null");
        throw 1056964608;
        g.l("Parent view may not be null");
        throw 1056964608;
    }

    public final void a() {
        this.c = -1;
        if (this.d != null && this.d != 0) {
            // jump to target [offset 3]
        }
        Arrays.fill(this.d, 0);
        Arrays.fill(this.e, 0);
        Arrays.fill(this.f, 0);
        Arrays.fill(this.g, 0);
        Arrays.fill(this.h, 0);
        Arrays.fill(this.i, 0);
        Arrays.fill(this.j, 0);
        this.k = 0;
        if (this.l == null || this.l == 0) {
            // jump to target [offset 8]
        }
        this.l.recycle();
        this.l = 0;
        return;
    }

    public final void b(int p0, View p1) {
        ViewParent var1 = p1.getParent();
        if (var1 != this.v) {
            // jump to target [offset 16]
        }
        this.t = p1;
        this.c = p0;
        this.s.g(p0, p1);
        this.p(1);
        return;
        e.h("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (", this.v, ")");
        return;
    }

    public final boolean c(float p0, float p1, int p2, int p3) {
        float var1 = Math.abs(p0);
        float var2 = Math.abs(p1);
        if (this.h[idx] != p3) {
            // jump to target [offset 62]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 57]
        }
        if (this.j[idx] == p3) {
            // jump to target [offset 50]
        }
        if (this.i[idx] == p3) {
            // jump to target [offset 43]
        }
        if (r1 > 0) {
            // jump to target [offset 7]
        }
        if (this.b > 0) {
            // jump to target [offset 3]
        }
        if (var2 >= 0) {
            // jump to target [offset 7]
        }
        Class var24 = this.s.getClass();
        if (this.i[idx] != null && this.i[idx] != 0) {
            // jump to target [offset 11]
        }
        if (var1 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final boolean d(View p0, float p1, float p2) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        int var4 = this.s.c(p0);
        if (var4 <= 0) {
            // jump to target [offset 4]
        }
        int var8 = this.s.d();
        if (var8 <= 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 19]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 17]
        }
        if (this.b <= 0) {
            // jump to target [offset 31]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 14]
        }
        float var24 = Math.abs(p1);
        if (var24 <= 0) {
            // jump to target [offset 17]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 14]
        }
        float var31 = Math.abs(p2);
        if (var31 <= 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public final void e(int p0) {
        if (this.d == null || this.d == 0) {
            // jump to target [offset 42]
        }
        if (r3 == null || r3 == 0) {
            // jump to target [offset 34]
        }
        array[idx] = 0;
        array[idx] = 0;
        array[idx] = 0;
        array[idx] = 0;
        array[idx] = 0;
        array[idx] = 0;
        array[idx] = 0;
        this.k = p0;
        return;
    }

    public final int f(int p0, int p1, int p2) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        int var5 = this.v.getWidth();
        int var6 = Math.abs(0);
        float var7 = Math.min(1065353216, var6);
        double var8 = Math.sin(var7, 1055999547);
        int var9 = Math.abs(p1);
        if (var9 <= 0) {
            // jump to target [offset 19]
        }
        float var13 = Math.abs(var8);
        int var14 = Math.round(var13);
        int var15 = Math.abs(var14);
        int var16 = Math.min(var15, 600);
        return var16;
    }

    public final boolean g() {
        if (this.a != 2) {
            // jump to target [offset 84]
        }
        boolean var4 = this.r.computeScrollOffset();
        int var5 = this.r.getCurrX();
        int var6 = this.r.getCurrY();
        int var7 = this.t.getLeft();
        int var8 = this.t.getTop();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 7]
        }
        l0.l(var7, this.t);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 7]
        }
        l0.m(var8, this.t);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        if (var8 == null || var8 == 0) {
            // jump to target [offset 9]
        }
        this.s.i(this.t, var5, var6);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 18]
        }
        int var27 = this.r.getFinalX();
        if (var5 != var27) {
            // jump to target [offset 12]
        }
        int var31 = this.r.getFinalY();
        if (var6 != var31) {
            // jump to target [offset 6]
        }
        this.r.abortAnimation();
        if (0 != null && 0 != 0) {
            // jump to target [offset 9]
        }
        boolean var39 = this.v.post(this.w);
        if (this.a != 2) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final View h(int p0, int p1) {
        int var1 = this.v.getChildCount();
        if (var1 < 0) {
            // jump to target [offset 39]
        }
        Class var5 = this.s.getClass();
        View var6 = this.v.getChildAt(var1);
        int var7 = var6.getLeft();
        if (p0 < var7) {
            // jump to target [offset 21]
        }
        int var11 = var6.getRight();
        if (p0 >= var11) {
            // jump to target [offset 15]
        }
        int var15 = var6.getTop();
        if (p1 < var15) {
            // jump to target [offset 9]
        }
        int var19 = var6.getBottom();
        if (p1 >= var19) {
            // jump to target [offset 3]
        }
        return var6;
        return 0;
    }

    public final boolean i(int p0, int p1, int p2, int p3) {
        int var1 = this.t.getLeft();
        int var2 = this.t.getTop();
        if (r4 != null && r4 != 0) {
            // jump to target [offset 11]
        }
        if (r5 != null && r5 != 0) {
            // jump to target [offset 9]
        }
        this.r.abortAnimation();
        this.p(0);
        return 0;
        int var12 = Math.abs(p2);
        if (var12 >= this.n) {
            // jump to target [offset 4]
        }
        if (var12 <= this.m) {
            // jump to target [offset 7]
        }
        if (0 <= 0) {
            // jump to target [offset 4]
        }
        int var22 = Math.abs(p3);
        if (var22 >= this.n) {
            // jump to target [offset 4]
        }
        if (var22 <= this.m) {
            // jump to target [offset 7]
        }
        if (0 <= 0) {
            // jump to target [offset 4]
        }
        int var32 = Math.abs(r4);
        int var33 = Math.abs(r5);
        int var34 = Math.abs(this.m);
        int var35 = Math.abs(this.m);
        if (this.m == null || this.m == 0) {
            // jump to target [offset 6]
        }
        if (this.m == null || this.m == 0) {
            // jump to target [offset 6]
        }
        int var42 = this.s.c(this.t);
        int var43 = this.f(r4, this.m, var42);
        int var44 = this.s.d();
        int var45 = this.f(r5, this.m, var44);
        this.r.startScroll(var1, var2, r4, r5, this.s);
        this.p(2);
        return 1;
    }

    public final boolean j(int p0) {
        if (this.k == null || this.k == 0) {
            // jump to target [offset 3]
        }
        return 1;
        new StringBuilder("Ignoring pointerId=");
        StringBuilder var6 = new StringBuilder("Ignoring pointerId=").append(p0);
        StringBuilder var7 = new StringBuilder("Ignoring pointerId=").append(" because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        String var8 = new StringBuilder("Ignoring pointerId=").toString();
        int var9 = Log.e("ViewDragHelper", var8);
        return 0;
    }

    public final void k(MotionEvent p0) {
        int var1 = p0.getActionMasked();
        int var2 = p0.getActionIndex();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 5]
        }
        this.a();
        if (this.l != null && this.l != 0) {
            // jump to target [offset 8]
        }
        VelocityTracker var10 = VelocityTracker.obtain();
        this.l = var10;
        var10.addMovement(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 384]
        }
        if (var1 == 1) {
            // jump to target [offset 370]
        }
        if (var1 == 2) {
            // jump to target [offset 185]
        }
        if (var1 == 3) {
            // jump to target [offset 157]
        }
        if (var1 == 5) {
            // jump to target [offset 75]
        }
        if (var1 == 6) {
            // jump to target [offset 4]
        }
        int var31 = p0.getPointerId(var2);
        if (this.a != 1) {
            // jump to target [offset 58]
        }
        if (var31 != this.c) {
            // jump to target [offset 54]
        }
        int var38 = p0.getPointerCount();
        if (0 >= var38) {
            // jump to target [offset 41]
        }
        int var42 = p0.getPointerId(0);
        if (var42 != this.c) {
            // jump to target [offset 3]
        }
        float var46 = p0.getX(0);
        float var47 = p0.getY(0);
        View var48 = this.h(var46, var47);
        if (var48 != this.t) {
            // jump to target [offset 11]
        }
        boolean var52 = this.t(var42, this.t);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 5]
        }
        if (-1 != -1) {
            // jump to target [offset 5]
        }
        this.l();
        this.e(var31);
        return;
        int var62 = -1.getPointerId(var38);
        float var63 = -1.getX(var38);
        float var64 = -1.getY(var38);
        this.n(var63, var64, var62);
        if (this.a != null && this.a != 0) {
            // jump to target [offset 24]
        }
        View var69 = this.h(this.a, var64);
        boolean var70 = this.t(var62, var69);
        if (this.h[idx] == null || this.h[idx] == 0) {
            // jump to target [offset 298]
        }
        -1.f();
        return;
        if (this.t != null && this.t != 0) {
            // jump to target [offset 4]
        }
        int var79 = this.t.getLeft();
        if (this.a < var79) {
            // jump to target [offset 280]
        }
        int var83 = this.t.getRight();
        if (this.a >= var83) {
            // jump to target [offset 274]
        }
        int var87 = this.t.getTop();
        if (this.h[idx] < var87) {
            // jump to target [offset 268]
        }
        int var91 = this.t.getBottom();
        if (this.h[idx] >= var91) {
            // jump to target [offset 262]
        }
        boolean var95 = this.t(this.q, this.t);
        return;
        if (this.a != var52) {
            // jump to target [offset 19]
        }
        this.u = var52;
        this.t.j(this.t, 0, 0);
        this.u = var83;
        if (this.a != var52) {
            // jump to target [offset 5]
        }
        this.p(var83);
        this.a();
        return;
        if (this.a != var52) {
            // jump to target [offset 109]
        }
        boolean var112 = this.j(this.c);
        if (var112 != null && var112 != 0) {
            // jump to target [offset 4]
        }
        int var116 = this.a.findPointerIndex(this.c);
        float var117 = this.a.getX(var116);
        float var118 = this.a.getY(var116);
        int var119 = this.t.getLeft();
        int var120 = this.t.getTop();
        // ... (90 additional opcodes)
    }

    public final void l() {
        this.l.computeCurrentVelocity(1000, this.m);
        float var2 = this.l.getXVelocity(this.c);
        float var3 = Math.abs(var2);
        if (this.n >= 0) {
            // jump to target [offset 4]
        }
        if (this.n <= 0) {
            // jump to target [offset 9]
        }
        if (0 <= 0) {
            // jump to target [offset 4]
        }
        float var13 = this.l.getYVelocity(this.c);
        float var14 = Math.abs(var13);
        if (this.n >= 0) {
            // jump to target [offset 4]
        }
        if (this.n <= 0) {
            // jump to target [offset 9]
        }
        if (var13 <= 0) {
            // jump to target [offset 3]
        }
        this.u = 1;
        this.s.j(this.t, this.m, var13);
        this.u = 0;
        if (this.a != 1) {
            // jump to target [offset 5]
        }
        this.p(0);
        return;
    }

    public final void m(float p0, float p1, int p2) {
        boolean var1 = this.c(p0, p1, p2, 1);
        boolean var2 = this.c(p1, p0, p2, 4);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 4]
        }
        boolean var6 = this.c(p0, p1, p2, 2);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        boolean var10 = this.c(p1, p0, p2, 8);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 4]
        }
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        array[idx] = this.i[idx];
        this.s.e(var1, p2);
        return;
    }

    public final void n(float p0, float p1, int p2) {
        if (this.d == null || this.d == 0) {
            // jump to target [offset 5]
        }
        if (r2 > p2) {
            // jump to target [offset 75]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 42]
        }
        System.arraycopy(this.d, 0, new float[r2], 0, r9);
        System.arraycopy(this.e, 0, new float[r2], 0, r9);
        System.arraycopy(this.f, 0, new float[r2], 0, r9);
        System.arraycopy(this.g, 0, new float[r2], 0, r9);
        System.arraycopy(this.h, 0, new int[r2], 0, r9);
        System.arraycopy(this.i, 0, new int[r2], 0, r9);
        System.arraycopy(this.j, 0, new int[r2], 0, r9);
        this.d = new float[r2];
        this.e = new float[r2];
        this.f = new float[r2];
        this.g = new float[r2];
        this.h = new int[r2];
        this.i = new int[r2];
        this.j = new int[r2];
        array[idx] = p0;
        array[idx] = p0;
        array[idx] = p1;
        array[idx] = p1;
        int var28 = this.v.getLeft();
        if (p0 >= var28) {
            // jump to target [offset 3]
        }
        int var32 = this.v.getTop();
        if (p1 >= var32) {
            // jump to target [offset 4]
        }
        int var36 = this.v.getRight();
        if (p0 <= var36) {
            // jump to target [offset 4]
        }
        int var40 = this.v.getBottom();
        if (p1 <= var40) {
            // jump to target [offset 4]
        }
        array[idx] = 1;
        this.k = this.k;
        return;
    }

    public final void o(MotionEvent p0) {
        int var1 = p0.getPointerCount();
        if (0 >= var1) {
            // jump to target [offset 32]
        }
        int var5 = p0.getPointerId(0);
        boolean var6 = this.j(var5);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        float var10 = p0.getX(0);
        float var11 = p0.getY(0);
        array[idx] = var10;
        array[idx] = var11;
        return;
    }

    public final void p(int p0) {
        boolean var1 = this.v.removeCallbacks(this.w);
        if (this.a == p0) {
            // jump to target [offset 16]
        }
        this.a = p0;
        this.s.h(p0);
        if (this.a != null && this.a != 0) {
            // jump to target [offset 5]
        }
        this.t = 0;
        return;
    }

    public final boolean q(int p0, int p1) {
        if (this.u == null || this.u == 0) {
            // jump to target [offset 25]
        }
        float var4 = this.l.getXVelocity(this.c);
        float var5 = this.l.getYVelocity(this.c);
        boolean var6 = this.i(p0, p1, var4, var5);
        return var6;
        d.u("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
        return 0;
    }

    public final boolean r(MotionEvent p0) {
        int var1 = p0.getActionMasked();
        int var2 = p0.getActionIndex();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 5]
        }
        this.a();
        if (this.l != null && this.l != 0) {
            // jump to target [offset 8]
        }
        VelocityTracker var10 = VelocityTracker.obtain();
        this.l = var10;
        var10.addMovement(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 212]
        }
        if (var1 == 1) {
            // jump to target [offset 206]
        }
        if (var1 == 2) {
            // jump to target [offset 72]
        }
        if (var1 == 3) {
            // jump to target [offset 201]
        }
        if (var1 == 5) {
            // jump to target [offset 16]
        }
        if (var1 == 6) {
            // jump to target [offset 4]
        }
        int var31 = p0.getPointerId(var2);
        this.e(var31);
        int var33 = var31.getPointerId(var2);
        float var34 = var31.getX(var2);
        float var35 = var31.getY(var2);
        this.n(var34, var35, var33);
        if (this.a != null && this.a != 0) {
            // jump to target [offset 16]
        }
        if (this.h[idx] == null || this.h[idx] == 0) {
            // jump to target [offset 204]
        }
        this.s.f();
        if (this.a != 6) {
            // jump to target [offset 197]
        }
        View var47 = this.h(this.a, this.h[idx]);
        if (var47 != this.t) {
            // jump to target [offset 187]
        }
        boolean var51 = this.t(this.q, var47);
        if (this.d == null || this.d == 0) {
            // jump to target [offset 178]
        }
        if (this.e != null && this.e != 0) {
            // jump to target [offset 4]
        }
        int var58 = var47.getPointerCount();
        if (0 >= var58) {
            // jump to target [offset 113]
        }
        int var62 = var47.getPointerId(0);
        boolean var63 = this.j(var62);
        if (var63 != null && var63 != 0) {
            // jump to target [offset 3]
        }
        float var67 = var47.getX(0);
        float var68 = var47.getY(0);
        View var69 = this.h(var67, var68);
        if (var69 == null || var69 == 0) {
            // jump to target [offset 10]
        }
        boolean var73 = this.d(var69, this.d[idx], this.e[idx]);
        if (var73 == null || var73 == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 43]
        }
        int var80 = var69.getLeft();
        int var81 = this.s.a(r13, var69);
        int var82 = var69.getTop();
        int var83 = this.s.b(r15, var69);
        int var84 = this.s.c(var69);
        int var85 = this.s.d();
        if (var84 == null || var84 == 0) {
            // jump to target [offset 6]
        }
        if (var84 <= 0) {
            // jump to target [offset 11]
        }
        if (var81 != var80) {
            // jump to target [offset 9]
        }
        if (var85 == null || var85 == 0) {
            // jump to target [offset 27]
        }
        if (var85 <= 0) {
            // jump to target [offset 5]
        }
        if (var83 != var82) {
            // jump to target [offset 3]
        }
        this.m(this.d[idx], this.e[idx], var62);
        if (this.a != 1) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        boolean var111 = this.t(var62, var69);
        if (var111 == null || var111 == 0) {
            // jump to target [offset 3]
        }
        this.o(p0);
        this.a();
        float var117 = var47.getX();
        float var118 = var47.getY();
        int var119 = var47.getPointerId(0);
        this.n(var117, var118, var119);
        // ... (19 additional opcodes)
    }

    public final boolean s(View p0, int p1, int p2) {
        this.t = p0;
        this.c = -1;
        boolean var3 = this.i(p1, p2, 0, 0);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 13]
        }
        if (this.a != null && this.a != 0) {
            // jump to target [offset 9]
        }
        if (this.t == null || this.t == 0) {
            // jump to target [offset 5]
        }
        this.t = 0;
        return var3;
    }

    public final boolean t(int p0, View p1) {
        if (p1 != this.t) {
            // jump to target [offset 7]
        }
        if (this.c != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 16]
        }
        boolean var11 = this.s.k(p0, p1);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 8]
        }
        this.c = p0;
        this.b(p0, p1);
        return 1;
        return 0;
    }
}
