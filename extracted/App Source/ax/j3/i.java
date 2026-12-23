// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j3.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j3;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import ax.i3.v;
import ax.j2.s;
import ax.m2.f0;
import java.util.concurrent.atomic.AtomicBoolean;

final class i implements v, a {

    private final AtomicBoolean X;
    private final g Y;
    private final c Z;
    private final f0 n0;
    private final f0 o0;
    private final float[] p0;
    private final AtomicBoolean q;
    private final float[] q0;
    private int r0;
    private SurfaceTexture s0;
    private int t0;
    private int u0;
    private byte[] v0;

    public i() {
        new Object();
        new AtomicBoolean();
        new Object().q = new AtomicBoolean();
        new AtomicBoolean(1);
        new Object().X = new AtomicBoolean(1);
        new g();
        new Object().Y = new g();
        new c();
        new Object().Z = new c();
        new f0();
        new Object().n0 = new f0();
        new f0();
        new Object().o0 = new f0();
        new Object().p0 = new float[16];
        new Object().q0 = new float[16];
        new Object().t0 = 0;
        new Object().u0 = -1;
        return;
    }

    public static void b(i p0, SurfaceTexture p1) {
        p0.f(p1);
        return;
    }

    private void f(SurfaceTexture p0) {
        this.q.set(1);
        return;
    }

    private void h(byte[] p0, int p1, long p2) {
        this.v0 = p0;
        if (p1 != -1) {
            // jump to target [offset 4]
        }
        this.u0 = this.t0;
        if (this.u0 != this.t0) {
            // jump to target [offset 11]
        }
        boolean var9 = Arrays.equals(this.v0, this.v0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return;
        if (this.v0 == null || this.v0 == 0) {
            // jump to target [offset 9]
        }
        e var17 = f.a(this.v0, this.u0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        boolean var21 = g.c(0);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        e var25 = e.b(this.u0);
        this.o0.a(p2, r6, var25);
        return;
    }

    public void a(long p0, float[] p1) {
        this.Z.e(p0, r3, p1);
        return;
    }

    public void c(float[] p0, boolean p1) {
        GLES20.glClear(16384);
        n.b();
        s.d("SceneRenderer", "Failed to draw a frame", 16384);
        boolean var4 = this.q.compareAndSet(1, 0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 76]
        }
        Object var8 = a.e(this.s0);
        var8.updateTexImage();
        n.b();
        s.d("SceneRenderer", "Failed to draw a frame", var8);
        boolean var12 = this.X.compareAndSet(1, 0);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 7]
        }
        n.o(this.p0);
        long var17 = this.s0.getTimestamp();
        Object var18 = this.n0.g(var17, "Failed to draw a frame");
        if (var18 == null || var18 == 0) {
            // jump to target [offset 13]
        }
        long var22 = var18.longValue();
        boolean var23 = this.Z.c(this.p0, var22, r6);
        Object var24 = this.o0.j(var17, "Failed to draw a frame");
        if (var24 == null || var24 == 0) {
            // jump to target [offset 7]
        }
        this.Y.d(var24);
        Matrix.multiplyMM(this.q0, 0, p0, 0, this.p0, 0);
        this.Y.a(this.r0, this.q0, p1);
        return;
    }

    public void d() {
        this.n0.c();
        this.Z.d();
        this.X.set(1);
        return;
    }

    public SurfaceTexture e() {
        GLES20.glClearColor(1056964608, 1056964608, 1056964608, 1065353216);
        n.b();
        this.Y.b();
        n.b();
        int var5 = n.f();
        this.r0 = var5;
        s.d("SceneRenderer", "Failed to initialize the renderer", var5);
        new SurfaceTexture(this.r0);
        this.s0 = new SurfaceTexture(this.r0);
        new h(this);
        new SurfaceTexture(this.r0).setOnFrameAvailableListener(new h(this));
        return this.s0;
    }

    public void g(int p0) {
        this.t0 = p0;
        return;
    }

    public void i(long p0, long p1, s p2, MediaFormat p3) {
        Long var1 = Long.valueOf(p0, r2);
        this.n0.a(p1, r4, var1);
        this.h(p2.C, p2.D, p1, r4);
        return;
    }
}
