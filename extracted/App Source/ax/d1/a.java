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
        super();
        Object var1 = new Object();
        var1.e = -9223372036854775808L;
        var1.g = -1L;
        var1.f = 0L;
        this.q = var1;
        AccelerateInterpolator var2 = new AccelerateInterpolator();
        this.X = var2;
        this.n0 = new float[2];
        this.o0 = new float[2];
        this.q0 = new float[2];
        this.r0 = new float[2];
        this.s0 = new float[2];
        this.Y = p0;
        Resources var3 = Resources.getSystem();
        DisplayMetrics var4 = var3.getDisplayMetrics();
        new float[2][0] = (((float) ((int) ((1153753088 * var4.density) + 1056964608))) / 1148846080);
        new float[2][1] = (((float) ((int) ((1153753088 * var4.density) + 1056964608))) / 1148846080);
        new float[2][0] = (((float) ((int) ((var4.density * 1134395392) + 1056964608))) / 1148846080);
        new float[2][1] = (((float) ((int) ((var4.density * 1134395392) + 1056964608))) / 1148846080);
        new float[2][0] = 2139095039;
        new float[2][1] = 2139095039;
        new float[2][0] = 1045220557;
        new float[2][1] = 1045220557;
        new float[2][0] = 981668463;
        new float[2][1] = 981668463;
        this.p0 = a.y0;
        var1.a = 500;
        var1.b = 500;
        return;
    }

    public static float b(float p0, float p1, float p2) {
        if (Float.compare(p0, p2) > 0) {
            return p2;
        }
        if (Float.compare(p0, p1) < 0) {
            return p1;
        }
        return p0;
    }

    public final float a(float p0, float p1, float p2, int p3) {
        float var1 = a.b((this.n0[p3] * p1), 0, this.o0[p3]);
        float var2 = this.c(p0, var1);
        float var3 = this.c((p1 - p0), var1);
        if (Float.compare((var3 - var2), 0) < 0) {
            float var4 = this.X.getInterpolation((-(var3 - var2)));
        } else {
            if (Float.compare((var3 - var2), 0) <= 0) { break; }
            float var5 = this.X.getInterpolation((var3 - var2));
        }
        float var6 = a.b(var5, -1082130432, 1065353216);
        if (Float.compare(0, 0) == 0) {
            return 0;
        }
        if (Float.compare(0, 0) > 0) {
            float var7 = a.b((0 * (this.q0[p3] * p2)), this.r0[p3], this.s0[p3]);
            return var7;
        }
        float var8 = a.b(((-0) * (this.q0[p3] * p2)), this.r0[p3], this.s0[p3]);
        return (-var8);
    }

    public final float c(float p0, float p1) {
        if (Float.compare(p1, 0) != 0) {
            if (Float.compare(p0, p1) < 0) {
                if (Float.compare(p0, 0) >= 0) {
                    return (1065353216 - (p0 / p1));
                }
                if (this.w0) {
                    return 1065353216;
                }
            }
        }
        return 0;
    }

    public final void d() {
        if (this.u0) {
            this.w0 = false;
            return;
        }
        long var1 = AnimationUtils.currentAnimationTimeMillis();
        if (((int) (var1 - this.q.e)) <= this.q.b) {
            if (((int) (var1 - this.q.e)) >= 0) {
            }
        }
        this.q.i = ((int) (var1 - this.q.e));
        float var2 = this.q.a(var1);
        this.q.h = var2;
        this.q.g = var1;
        return;
    }

    public final boolean e() {
        float var1 = Math.abs(this.q.d);
        float var2 = Math.abs(this.q.c);
        if (((int) (this.q.d / var1)) != 0) {
            int var3 = this.z0.getCount();
            if (var3 != 0) {
                int var4 = this.z0.getChildCount();
                int var5 = this.z0.getFirstVisiblePosition();
                if (((int) (this.q.d / var1)) > 0) {
                    if ((var5 + var4) < var3) { break; }
                    View var6 = this.z0.getChildAt((var4 - 1));
                    int var7 = var6.getBottom();
                    int var8 = this.z0.getHeight();
                    if (var7 > var8) { break; }
                } else {
                    if (((int) (this.q.d / var1)) < 0) {
                        if (var5 <= 0) {
                            View var9 = this.z0.getChildAt(0);
                            int var10 = var9.getTop();
                            if (var10 < 0) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean onTouch(View p0, MotionEvent p1) {
        if (this.x0) {
            int var1 = p1.getActionMasked();
            if (var1 != 0) {
                if (var1 != 1) {
                    if (var1 == 2) { break; }
                    if (var1 == 3) {
                        this.d();
                        return false;
                        this.v0 = true;
                        this.t0 = false;
                        float var2 = p1.getX();
                        int var3 = p0.getWidth();
                        int var4 = this.Y.getWidth();
                        float var5 = this.a(var2, ((float) var3), ((float) var4), 0);
                        float var6 = p1.getY();
                        int var7 = p0.getHeight();
                        int var8 = this.Y.getHeight();
                        float var9 = this.a(var6, ((float) var7), ((float) var8), 1);
                        this.q.c = var5;
                        this.q.d = var9;
                        if (!this.w0) {
                            boolean var10 = this.e();
                            if (var10) {
                                if (this.Z != null) { break; }
                                a$b var11 = new a$b(this);
                                this.Z = var11;
                                this.w0 = true;
                                this.u0 = true;
                                if (this.t0) { break; }
                                if (this.p0 <= 0) { break; }
                                this.Y.postOnAnimationDelayed(var11, ((long) this.p0));
                                var11.run();
                                this.t0 = true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
