// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d1.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d1;

public final class a$b implements Runnable {

    public final a q;

    public a$b(a p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final void run() {
        if (this.q.w0 != null && this.q.w0 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (this.q.u0 == null || this.q.u0 == 0) {
            // jump to target [offset 20]
        }
        this.q.u0 = 0;
        long var9 = AnimationUtils.currentAnimationTimeMillis();
        this.q.q.e = var9;
        this.q.q.g = -1L;
        this.q.q.f = var9;
        this.q.q.h = 1056964608;
        if (1056964608 <= 0) {
            // jump to target [offset 17]
        }
        long var17 = AnimationUtils.currentAnimationTimeMillis();
        if (this.q.q.i <= 0) {
            // jump to target [offset 3]
        }
        boolean var21 = this.q.e();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 5]
        }
        this.q.w0 = 0;
        return;
        if (this.q.v0 == null || this.q.v0 == 0) {
            // jump to target [offset 25]
        }
        this.q.v0 = 0;
        long var31 = SystemClock.uptimeMillis();
        MotionEvent var32 = MotionEvent.obtain(var31, r11, var31, r13, 3, 0, 0, 0);
        boolean var33 = this.q.Y.onTouchEvent(var32);
        var32.recycle();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 48]
        }
        long var38 = AnimationUtils.currentAnimationTimeMillis();
        float var39 = this.q.q.a(var38, 0);
        this.q.q.f = var38;
        this.q.z0.scrollListBy(this.q.q.d);
        this.q.Y.postOnAnimation(this);
        return;
        u.p("Cannot compute scroll delta before calling start()");
        return;
    }
}
