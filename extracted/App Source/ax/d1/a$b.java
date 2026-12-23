// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d1.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d1;

public final class a$b implements Runnable {

    public final a q;

    public a$b(a p0) {
        super();
        this.q = p0;
        return;
    }

    public final void run() {
        if (!this.q.w0) {
            return;
        }
        if (this.q.u0) {
            this.q.u0 = false;
            long var1 = AnimationUtils.currentAnimationTimeMillis();
            this.q.q.e = var1;
            this.q.q.g = -1L;
            this.q.q.f = var1;
            this.q.q.h = 1056964608;
        }
        if (Long.compare(this.q.q.g, 0L) > 0) {
            long var2 = AnimationUtils.currentAnimationTimeMillis();
            if (Long.compare(var2, (this.q.q.g + ((long) this.q.q.i))) <= 0) {
                boolean var3 = this.q.e();
                if (var3) { break; }
            }
        }
        this.q.w0 = false;
        return;
        if (this.q.v0) {
            this.q.v0 = false;
            long var4 = SystemClock.uptimeMillis();
            MotionEvent var5 = MotionEvent.obtain(var4, var4, 3, 0, 0, 0);
            boolean var6 = this.q.Y.onTouchEvent(var5);
            var5.recycle();
        }
        if (Long.compare(this.q.q.f, 0L) != 0) {
            long var7 = AnimationUtils.currentAnimationTimeMillis();
            float var8 = this.q.q.a(var7);
            this.q.q.f = var7;
            this.q.z0.scrollListBy(((int) ((((float) (var7 - this.q.q.f)) * ((var8 * 1082130432) + ((-1065353216 * var8) * var8))) * this.q.q.d)));
            this.q.Y.postOnAnimation(this);
            return;
        }
        u.p("Cannot compute scroll delta before calling start()");
        return;
    }
}
