// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.Camera2Wrapper (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;
import android.graphics.Rect;
import android.view.Surface;
import com.unity3d.player.a.q;
import java.nio.ByteBuffer;

public class Camera2Wrapper implements q {

    public final Context a;
    public q b;

    public Camera2Wrapper(Context p0) {
        super();
        this.b = null;
        this.a = p0;
        this.initCamera2Jni();
        return;
    }

    private final void initCamera2Jni() /* native */;

    private final void nativeFrameReady(Object p0, Object p1, Object p2, int p3, int p4, int p5) /* native */;

    private final void nativeSurfaceTextureReady(Object p0) /* native */;

    public final void a(Object p0) {
        this.nativeSurfaceTextureReady(p0);
        return;
    }

    public final void a(ByteBuffer p0, ByteBuffer p1, ByteBuffer p2, int p3, int p4, int p5) {
        this.nativeFrameReady(p0, p1, p2, p3, p4, p5);
        return;
    }

    public void closeCamera2() {
        if (this.b != null) {
            this.b.a();
        }
        this.b = null;
        return;
    }

    public int getCamera2Count() {
        String[] var1 = q.getCameraIds(this.a);
        return var1.length;
    }

    public int getCamera2FocalLengthEquivalent(int p0) {
        int var1 = q.a(this.a, p0);
        return var1;
    }

    public int[] getCamera2Resolutions(int p0) {
        int[] var1 = q.b(this.a, p0);
        return var1;
    }

    public int getCamera2SensorOrientation(int p0) {
        int var1 = q.c(this.a, p0);
        return var1;
    }

    public Rect getFrameSizeCamera2() {
        if (this.b != null) {
            return this.b.e;
        }
        Rect var1 = new Rect();
        return var1;
    }

    public boolean initializeCamera2(int p0, int p1, int p2, int p3, int p4, Surface p5) {
        if (this.b == null) {
            if (this.a != null) {
                if (PlatformSupport.QUINCE_TART_SUPPORT) {
                    n var1 = new n(this);
                } else {
                    q var2 = new q(this);
                }
                this.b = var2;
                boolean var3 = var2.a(this.a, p0, p1, p2, p3, p4, p5);
                return var3;
            }
        }
        return false;
    }

    public boolean isCamera2AutoFocusPointSupported(int p0) {
        boolean var1 = q.d(this.a, p0);
        return var1;
    }

    public boolean isCamera2FrontFacing(int p0) {
        boolean var1 = q.e(this.a, p0);
        return var1;
    }

    public void pauseCamera2() {
        if (this.b != null) {
            this.b.c();
        }
        return;
    }

    public boolean setAutoFocusPoint(float p0, float p1) {
        if (this.b != null) {
            if (this.b.h > 0) {
                if (!this.b.m) {
                    this.b.i = p0;
                    this.b.j = p1;
                    if (this.b.r != null) {
                        if (this.b.A != 2) {
                            this.b.d();
                        }
                    }
                    return true;
                    throw var1;
                }
                t.Log(5, "Camera2: Setting manual focus point already started.");
            }
        }
        return false;
    }

    public void startCamera2() {
        if (this.b != null) {
            this.b.f();
        }
        return;
    }

    public void stopCamera2() {
        if (this.b != null) {
            this.b.g();
        }
        return;
    }
}
