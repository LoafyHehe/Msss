// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;

final class l implements GestureDetector$OnGestureListener, GestureDetector$OnDoubleTapListener {

    private final l0 q;

    public l() {
        new GestureDetector$SimpleOnGestureListener();
        new l(new GestureDetector$SimpleOnGestureListener());
        return;
    }

    public l(GestureDetector$OnGestureListener p0) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        new l0(p0);
        new Object().q = new l0(p0);
        return;
    }

    public void a(int p0, GestureDetector$OnGestureListener p1) {
        this.q.b(p0, p1);
        return;
    }

    public boolean onDoubleTap(MotionEvent p0) {
        Object var1 = this.q.a(p0);
        boolean var2 = var1.onDoubleTap(p0);
        return var2;
    }

    public boolean onDoubleTapEvent(MotionEvent p0) {
        Object var1 = this.q.a(p0);
        boolean var2 = var1.onDoubleTapEvent(p0);
        return var2;
    }

    public boolean onDown(MotionEvent p0) {
        Object var1 = this.q.a(p0);
        boolean var2 = var1.onDown(p0);
        return var2;
    }

    public boolean onFling(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        Object var1 = this.q.a(p1);
        boolean var2 = var1.onFling(p0, p1, p2, p3);
        return var2;
    }

    public void onLongPress(MotionEvent p0) {
        Object var1 = this.q.a(p0);
        var1.onLongPress(p0);
        return;
    }

    public boolean onScroll(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        Object var1 = this.q.a(p1);
        boolean var2 = var1.onScroll(p0, p1, p2, p3);
        return var2;
    }

    public void onShowPress(MotionEvent p0) {
        Object var1 = this.q.a(p0);
        var1.onShowPress(p0);
        return;
    }

    public boolean onSingleTapConfirmed(MotionEvent p0) {
        Object var1 = this.q.a(p0);
        boolean var2 = var1.onSingleTapConfirmed(p0);
        return var2;
    }

    public boolean onSingleTapUp(MotionEvent p0) {
        Object var1 = this.q.a(p0);
        boolean var2 = var1.onSingleTapUp(p0);
        return var2;
    }
}
