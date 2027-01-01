// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.W (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.view.SurfaceHolder;

public final class W implements SurfaceHolder$Callback {

    public final X a;

    public W(X p0) {
        this.a = p0;
        super();
        return;
    }

    public final void surfaceChanged(SurfaceHolder p0, int p1, int p2, int p3) {
        Surface var1 = p0.getSurface();
        this.a.b.updateGLDisplay(0, var1);
        this.a.b.sendSurfaceChangedEvent();
        return;
    }

    public final void surfaceCreated(SurfaceHolder p0) {
        Surface var1 = p0.getSurface();
        this.a.b.updateGLDisplay(0, var1);
        FrameLayout var2 = this.a.b.getFrameLayout();
        if (this.a.c.b != null) {
            ViewParent var3 = this.a.c.b.getParent();
            if (var3 == null) {
                var2.addView(this.a.c.b);
                var2.bringChildToFront(this.a.c.b);
            }
        }
        return;
    }

    public final void surfaceDestroyed(SurfaceHolder p0) {
        if (this.a.c.a != null) {
            if (this.a.c.b == null) {
                B var1 = new B(this.a.c, this.a.c.a);
                this.a.c.b = var1;
            }
            this.a.c.b.a(this.a.a);
        }
        this.a.b.handleDeferredPauseOnSurfaceDestroyed();
        this.a.b.updateGLDisplay(0, null);
        return;
    }
}
