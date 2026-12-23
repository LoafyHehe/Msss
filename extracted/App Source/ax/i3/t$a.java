// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.t$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.opengl.GLSurfaceView;
import androidx.media3.decoder.b;
import ax.m2.m;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

final class t$a implements GLSurfaceView$Renderer {

    private static final float[] t0;
    private static final float[] u0;
    private static final float[] v0;
    private static final String[] w0;
    private static final FloatBuffer x0;
    private final int[] X;
    private final int[] Y;
    private final int[] Z;
    private final int[] n0;
    private final AtomicReference o0;
    private final FloatBuffer[] p0;
    private final GLSurfaceView q;
    private m q0;
    private int r0;
    private b s0;

    static {
        t$a.t0 = new float[9];
        t$a.u0 = new float[9];
        t$a.v0 = new float[9];
        t$a.w0 = tmp;
        FloatBuffer var5 = n.e(new float[8]);
        t$a.x0 = var5;
        return;
    }

    public t$a(GLSurfaceView p0) {
        new Object();
        new Object().q = p0;
        new Object().X = new int[3];
        new Object().Y = new int[3];
        new Object().Z = new int[3];
        new Object().n0 = new int[3];
        new AtomicReference();
        new Object().o0 = new AtomicReference();
        new Object().p0 = new FloatBuffer[3];
        if (0 >= 3) {
            // jump to target [offset 14]
        }
        array[idx] = -1;
        array[idx] = -1;
        return;
    }

    private void b() {
        GLES20.glGenTextures(3, this.X, 0);
        if (0 >= 3) {
            // jump to target [offset 38]
        }
        int var5 = this.q0.j(t$a.w0[idx]);
        GLES20.glUniform1i(var5, 0);
        GLES20.glActiveTexture(33984);
        n.a(3553, this.X[idx], 9729);
        n.b();
        return;
        int var11 = Log.e("VideoDecoderGLSV", "Failed to set up the textures", this.X[idx]);
        return;
    }

    public void a(b p0) {
        Object var1 = this.o0.getAndSet(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        var1.t();
        this.q.requestRender();
        return;
    }

    public void onDrawFrame(GL10 p0) {
        Object var1 = this.o0.getAndSet(0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        if (this.s0 != null && this.s0 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        if (this.s0 == null || this.s0 == 0) {
            // jump to target [offset 5]
        }
        this.s0.t();
        this.s0 = var1;
        Object var17 = a.e(this.s0);
        if (var17.r0 == 1) {
            // jump to target [offset 8]
        }
        if (var17.r0 == 3) {
            // jump to target [offset 3]
        }
        GLES20.glUniformMatrix3fv(this.r0, 1, 0, t$a.t0, 0);
        Object var25 = a.e(var17.q0);
        Object var26 = a.e(var17.p0);
        if (0 >= 3) {
            // jump to target [offset 53]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 4]
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.X[idx]);
        GLES20.glPixelStorei(3317, 1);
        GLES20.glTexImage2D(3553, 0, 6409, var25[idx], var17.o0, 0, 6409, 5121, var26[idx]);
        array[idx] = var17.n0;
        array[idx] = var17.n0;
        array[idx] = var17.n0;
        if (0 >= 3) {
            // jump to target [offset 99]
        }
        if (this.Z[idx] != new int[3][idx]) {
            // jump to target [offset 10]
        }
        if (this.n0[idx] == var25[idx]) {
            // jump to target [offset 80]
        }
        if (var25[idx] == null || var25[idx] == 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        array[idx] = 0;
        array[idx] = 0;
        array[idx] = 0;
        array[idx] = 1065353216;
        array[idx] = new int[3][idx];
        array[idx] = 0;
        array[idx] = new int[3][idx];
        array[idx] = 1065353216;
        FloatBuffer var61 = n.e(new float[8]);
        array[idx] = var61;
        GLES20.glVertexAttribPointer(this.Y[idx], 2, 5126, 0, 0, this.p0[idx]);
        array[idx] = new int[3][idx];
        array[idx] = var25[idx];
        GLES20.glClear(16384);
        GLES20.glDrawArrays(this.n0, 0, var25[idx]);
        n.b();
        return;
        int var70 = Log.e("VideoDecoderGLSV", "Failed to draw a frame", 16384);
        return;
    }

    public void onSurfaceChanged(GL10 p0, int p1, int p2) {
        GLES20.glViewport(0, 0, p1, p2);
        return;
    }

    public void onSurfaceCreated(GL10 p0, EGLConfig p1) {
        new m("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_t");
        this.q0 = new m("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_t");
        int var3 = new m("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_t").e("in_pos");
        GLES20.glVertexAttribPointer(var3, 2, 5126, 0, 0, t$a.x0);
        int var5 = this.q0.e("in_tc_y");
        array[idx] = var5;
        int var7 = this.q0.e("in_tc_u");
        array[idx] = var7;
        int var9 = this.q0.e("in_tc_v");
        array[idx] = var9;
        int var11 = this.q0.j("mColorConversion");
        this.r0 = var11;
        n.b();
        this.b();
        n.b();
        return;
        int var17 = Log.e("VideoDecoderGLSV", "Failed to set up the textures and program", 2);
        return;
    }
}
