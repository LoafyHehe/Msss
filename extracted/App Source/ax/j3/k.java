// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j3.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j3;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

final class k extends GestureDetector$SimpleOnGestureListener implements View$OnTouchListener, d$a {

    private final PointF X;
    private final k$a Y;
    private final float Z;
    private final GestureDetector n0;
    private float o0;
    private final PointF q;

    public k(Context p0, k$a p1, float p2) {
        new GestureDetector$SimpleOnGestureListener();
        new PointF();
        new GestureDetector$SimpleOnGestureListener().q = new PointF();
        new PointF();
        new GestureDetector$SimpleOnGestureListener().X = new PointF();
        new GestureDetector$SimpleOnGestureListener().Y = p1;
        new GestureDetector$SimpleOnGestureListener().Z = p2;
        new GestureDetector(p0, new GestureDetector$SimpleOnGestureListener());
        new GestureDetector$SimpleOnGestureListener().n0 = new GestureDetector(p0, new GestureDetector$SimpleOnGestureListener());
        new GestureDetector$SimpleOnGestureListener().o0 = 1078530011;
        return;
    }

    public void a(float[] p0, float p1) {
        this.o0 = p0;
        return;
    }

    public boolean onDown(MotionEvent p0) {
        float var1 = p0.getX();
        float var2 = p0.getY();
        this.q.set(var1, var2);
        return 1;
    }

    public boolean onScroll(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        float var1 = p1.getX();
        float var2 = p1.getY();
        float var3 = p1.getX();
        float var4 = p1.getY();
        this.q.set(var3, var4);
        double var6 = Math.cos(var3, r1);
        double var7 = Math.sin(var3, r1);
        this.X.x = this.X.x;
        this.X.y = this.o0;
        float var10 = Math.min(1110704128, this.o0);
        float var11 = Math.max(-1036779520, var10);
        this.X.y = var11;
        this.Y.b(this.X);
        return 1;
    }

    public boolean onSingleTapUp(MotionEvent p0) {
        boolean var1 = this.Y.onSingleTapUp(p0);
        return var1;
    }

    public boolean onTouch(View p0, MotionEvent p1) {
        boolean var1 = this.n0.onTouchEvent(p1);
        return var1;
    }
}
