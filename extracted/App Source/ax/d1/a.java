// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d1.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d1;

import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import ax.u.f0;

public abstract class a implements View$OnTouchListener {

    public static final int y0;
    public final AccelerateInterpolator X;
    public final f0 Y;
    public a$b Z;
    public final float[] n0;
    public final float[] o0;
    public final int p0;
    public final a$a q;
    public final float[] q0;
    public final float[] r0;
    public final float[] s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public boolean w0;
    public boolean x0;

    static {
        int var1 = ViewConfiguration.getTapTimeout();
        a.y0 = var1;
        return;
    }

    public a(f0 p0) {
        new Object();
        new Object();
        new Object().e = -9223372036854775808L;
        new Object().g = -1L;
        new Object().f = 0L;
        new Object().q = new Object();
        new AccelerateInterpolator();
        new Object().X = new AccelerateInterpolator();
        new Object().n0 = new float[2];
        new Object().o0 = new float[2];
        new Object().q0 = new float[2];
        new Object().r0 = new float[2];
        new Object().s0 = new float[2];
        new Object().Y = p0;
        Resources var15 = Resources.getSystem();
        DisplayMetrics var16 = var15.getDisplayMetrics();
        array[idx] = 1153753088;
        array[idx] = 1153753088;
        array[idx] = var16.density;
        array[idx] = var16.density;
        array[idx] = 2139095039;
        array[idx] = 2139095039;
        array[idx] = 1045220557;
        array[idx] = 1045220557;
        array[idx] = 981668463;
        array[idx] = 981668463;
        new Object().p0 = a.y0;
        new Object().a = 500;
        new Object().b = 500;
        return;
    }

    public static float b(float p0, float p1, float p2) {
        if (r0 <= 0) {
            // jump to target [offset 3]
        }
        return p2;
        if (p2 >= 0) {
            // jump to target [offset 3]
        }
        return p1;
        return p0;
    }

    public final float a(float p0, float p1, float p2, int p3) {
        float var1 = a.b(this.n0[idx], 0, this.o0[idx]);
        float var2 = this.c(p0, var1);
        float var3 = this.c(p1, var1);
        if (var1 >= 0) {
            // jump to target [offset 9]
        }
        float var7 = this.X.getInterpolation(var3);
        if (var1 <= 0) {
            // jump to target [offset 15]
        }
        float var11 = this.X.getInterpolation(var7);
        float var12 = a.b(var11, -1082130432, 1065353216);
        if (-1082130432 != null && -1082130432 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (-1082130432 <= 0) {
            // jump to target [offset 9]
        }
        float var20 = a.b(0, this.r0[idx], this.s0[idx]);
        return var20;
        float var22 = a.b(var20, this.r0[idx], this.s0[idx]);
        return var22;
    }

    public final float c(float p0, float p1) {
        if (r1 != null && r1 != 0) {
            // jump to target [offset 3]
        }
        if (r1 >= 0) {
            // jump to target [offset 16]
        }
        if (r2 < 0) {
            // jump to target [offset 5]
        }
        return 1065353216;
        if (this.w0 == null || this.w0 == 0) {
            // jump to target [offset 3]
        }
        return 1065353216;
        return 0;
    }

    public final void d() {
        if (this.u0 == null || this.u0 == 0) {
            // jump to target [offset 5]
        }
        this.w0 = 0;
        return;
        long var6 = AnimationUtils.currentAnimationTimeMillis();
        if (r5 <= this.q.b) {
            // jump to target [offset 4]
        }
        if (r5 >= 0) {
            // jump to target [offset 3]
        }
        this.q.i = r5;
        float var14 = this.q.a(var6, r3);
        this.q.h = var14;
        this.q.g = var6;
        return;
    }

    public final boolean e() {
        float var1 = Math.abs(this.q.d);
        float var2 = Math.abs(this.q.c);
        if (this.q.d == null || this.q.d == 0) {
            // jump to target [offset 61]
        }
        int var6 = this.z0.getCount();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        int var10 = this.z0.getChildCount();
        int var11 = this.z0.getFirstVisiblePosition();
        if (this.q.d <= 0) {
            // jump to target [offset 20]
        }
        if (r6 < var6) {
            // jump to target [offset 33]
        }
        View var18 = this.z0.getChildAt(var10);
        int var19 = var18.getBottom();
        int var20 = this.z0.getHeight();
        if (var19 > var20) {
            // jump to target [offset 18]
        }
        if (var19 >= 0) {
            // jump to target [offset 16]
        }
        if (var11 > 0) {
            // jump to target [offset 13]
        }
        View var30 = var20.getChildAt(0);
        int var31 = var30.getTop();
        if (var31 < 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public final boolean onTouch(View p0, MotionEvent p1) {
        if (this.x0 != null && this.x0 != 0) {
            // jump to target [offset 4]
        }
        int var4 = p1.getActionMasked();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 15]
        }
        if (var4 == 1) {
            // jump to target [offset 9]
        }
        if (var4 == 2) {
            // jump to target [offset 14]
        }
        if (var4 == 3) {
            // jump to target [offset 3]
        }
        this.d();
        return 0;
        this.v0 = 1;
        this.t0 = 0;
        float var21 = p1.getX();
        int var22 = 3.getWidth();
        int var23 = this.Y.getWidth();
        float var24 = this.a(var21, var22, var23, 0);
        float var25 = p1.getY();
        int var26 = 3.getHeight();
        int var27 = this.Y.getHeight();
        float var28 = this.a(var25, var26, var27, 1);
        this.q.c = var24;
        this.q.d = var28;
        if (this.w0 != null && this.w0 != 0) {
            // jump to target [offset 43]
        }
        boolean var34 = this.e();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 37]
        }
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 9]
        }
        new a$b(this);
        this.Z = new a$b(this);
        this.w0 = 1;
        this.u0 = 1;
        if (this.t0 != null && this.t0 != 0) {
            // jump to target [offset 13]
        }
        if (this.p0 <= 0) {
            // jump to target [offset 9]
        }
        this.Y.postOnAnimationDelayed(new a$b(this), var23, r6);
        new a$b(this).run();
        this.t0 = 1;
        return 0;
    }
}
