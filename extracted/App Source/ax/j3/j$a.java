// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j3.j$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j3;

import android.graphics.PointF;
import android.view.MotionEvent;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

final class j$a implements GLSurfaceView$Renderer, k$a, d$a {

    private final float[] X;
    private final float[] Y;
    private final float[] Z;
    private final float[] n0;
    private final float[] o0;
    private float p0;
    private final i q;
    private float q0;
    private final float[] r0;
    private final float[] s0;
    final j t0;

    public j$a(j p0, i p1) {
        this.t0 = p0;
        new Object();
        new Object().X = new float[16];
        new Object().Y = new float[16];
        new Object().Z = new float[16];
        new Object().n0 = new float[16];
        new Object().o0 = new float[16];
        new Object().r0 = new float[16];
        new Object().s0 = new float[16];
        new Object().q = p1;
        n.o(new float[16]);
        n.o(new float[16]);
        n.o(new float[16]);
        new Object().q0 = 1078530011;
        return;
    }

    private float c(float p0) {
        if (1065353216 <= 0) {
            // jump to target [offset 31]
        }
        double var4 = Math.toRadians(4631530004285489152L, r1);
        double var5 = Math.tan(var4, r1);
        double var6 = Math.atan(var5, r1);
        double var7 = Math.toDegrees(var6, r1);
        return p0;
        return 1119092736;
    }

    private void d() {
        double var1 = Math.cos(r3, r4);
        double var2 = Math.sin(r4, r5);
        Matrix.setRotateM(this.n0, 0, r2, var1, var2, 0);
        return;
    }

    public void a(float[] p0, float p1) {
        System.arraycopy(p0, 0, this.Z, 0, r1);
        this.q0 = p0;
        this.d();
        return;
        throw p0;
    }

    public void b(PointF p0) {
        this.p0 = p0.y;
        this.d();
        Matrix.setRotateM(this.o0, 0, r3, 0, 1065353216, 0);
        return;
        throw p0.y;
    }

    public void onDrawFrame(GL10 p0) {
        Matrix.multiplyMM(this.s0, 0, this.Z, 0, this.o0, 0);
        Matrix.multiplyMM(this.r0, 0, this.n0, 0, this.s0, 0);
        Matrix.multiplyMM(this.Y, 0, this.X, 0, this.r0, 0);
        this.q.c(this.Y, 0);
        return;
        throw this.Y;
    }

    public boolean onSingleTapUp(MotionEvent p0) {
        boolean var1 = this.t0.performClick();
        return var1;
    }

    public void onSurfaceChanged(GL10 p0, int p1, int p2) {
        GLES20.glViewport(0, 0, p1, p2);
        float var2 = this.c(r3);
        Matrix.perspectiveM(this.X, 0, var2, r3, 1036831949, 1120403456);
        return;
    }

    public void onSurfaceCreated(GL10 p0, EGLConfig p1) {
        SurfaceTexture var1 = this.q.e();
        j.c(this.t0, var1);
        return;
        throw this.t0;
    }
}
