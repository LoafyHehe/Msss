// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j3.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j3;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.Surface;
import ax.i3.v;
import java.util.concurrent.CopyOnWriteArrayList;

public final class j extends GLSurfaceView {

    public static final int y0;
    private final SensorManager n0;
    private final Sensor o0;
    private final d p0;
    private final CopyOnWriteArrayList q;
    private final Handler q0;
    private final k r0;
    private final i s0;
    private SurfaceTexture t0;
    private Surface u0;
    private boolean v0;
    private boolean w0;
    private boolean x0;

    public j(Context p0) {
        new j(p0, 0);
        return;
    }

    public j(Context p0, AttributeSet p1) {
        new GLSurfaceView(p0, p1);
        new CopyOnWriteArrayList();
        new GLSurfaceView(p0, p1).q = new CopyOnWriteArrayList();
        Looper var4 = Looper.getMainLooper();
        new Handler(var4);
        new GLSurfaceView(p0, p1).q0 = new Handler(var4);
        Object var7 = p0.getSystemService("sensor");
        Object var8 = a.e(var7);
        new GLSurfaceView(p0, p1).n0 = var8;
        Sensor var10 = var8.getDefaultSensor(15);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 8]
        }
        Sensor var14 = var8.getDefaultSensor(11);
        new GLSurfaceView(p0, p1).o0 = var14;
        new i();
        new GLSurfaceView(p0, p1).s0 = new i();
        new j$a(new GLSurfaceView(p0, p1), new i());
        new k(p0, new j$a(new GLSurfaceView(p0, p1), new i()), 1103626240);
        new GLSurfaceView(p0, p1).r0 = new k(p0, new j$a(new GLSurfaceView(p0, p1), new i()), 1103626240);
        Object var21 = p0.getSystemService("window");
        Object var22 = a.e(var21);
        Display var23 = var22.getDefaultDisplay();
        array[idx] = new k(p0, new j$a(new GLSurfaceView(p0, p1), new i()), 1103626240);
        array[idx] = new j$a(new GLSurfaceView(p0, p1), new i());
        new d(var23, new d$a[2]);
        new GLSurfaceView(p0, p1).p0 = new d(var23, new d$a[2]);
        new GLSurfaceView(p0, p1).v0 = 1;
        new GLSurfaceView(p0, p1).setEGLContextClientVersion(2);
        new GLSurfaceView(p0, p1).setRenderer(new j$a(new GLSurfaceView(p0, p1), new i()));
        new GLSurfaceView(p0, p1).setOnTouchListener(new k(p0, new j$a(new GLSurfaceView(p0, p1), new i()), 1103626240));
        return;
    }

    public static void a(j p0) {
        p0.e();
        return;
    }

    public static void b(j p0, SurfaceTexture p1) {
        p0.f(p1);
        return;
    }

    public static void c(j p0, SurfaceTexture p1) {
        p0.g(p1);
        return;
    }

    private void e() {
        if (this.u0 == null || this.u0 == 0) {
            // jump to target [offset 24]
        }
        Iterator var4 = this.q.iterator();
        boolean var5 = var4.hasNext();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 12]
        }
        Object var9 = var4.next();
        var9.x(this.u0);
        j.h(this.t0, this.u0);
        this.t0 = 0;
        this.u0 = 0;
        return;
    }

    private void f(SurfaceTexture p0) {
        new Surface(p0);
        this.t0 = p0;
        this.u0 = new Surface(p0);
        Iterator var4 = this.q.iterator();
        boolean var5 = var4.hasNext();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 12]
        }
        Object var9 = var4.next();
        var9.E(new Surface(p0));
        j.h(this.t0, this.u0);
        return;
    }

    private void g(SurfaceTexture p0) {
        new i(this, p0, 5);
        boolean var2 = this.q0.post(new i(this, p0, 5));
        return;
    }

    private static void h(SurfaceTexture p0, Surface p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        p0.release();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        p1.release();
        return;
    }

    private void j() {
        if (this.v0 == null || this.v0 == 0) {
            // jump to target [offset 8]
        }
        if (this.w0 == null || this.w0 == 0) {
            // jump to target [offset 4]
        }
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 24]
        }
        if (0 != this.x0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 8]
        }
        boolean var16 = this.n0.registerListener(this.p0, this.o0, 0);
        this.n0.unregisterListener(this.p0);
        this.x0 = 0;
        return;
    }

    public void d(j$b p0) {
        boolean var1 = this.q.add(p0);
        return;
    }

    public a getCameraMotionListener() {
        return this.s0;
    }

    public v getVideoFrameMetadataListener() {
        return this.s0;
    }

    public Surface getVideoSurface() {
        return this.u0;
    }

    public void i(j$b p0) {
        boolean var1 = this.q.remove(p0);
        return;
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        new k(this, 2);
        boolean var3 = this.q0.post(new k(this, 2));
        return;
    }

    public void onPause() {
        this.w0 = 0;
        this.j();
        super.onPause();
        return;
    }

    public void onResume() {
        super.onResume();
        this.w0 = 1;
        this.j();
        return;
    }

    public void setDefaultStereoMode(int p0) {
        this.s0.g(p0);
        return;
    }

    public void setUseSensorRotation(boolean p0) {
        this.v0 = p0;
        this.j();
        return;
    }
}
