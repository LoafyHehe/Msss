// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.U0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.view.SurfaceHolder;

public final class U0 implements SurfaceHolder$Callback {

    public final UnityPlayerForGameActivity a;

    public U0(UnityPlayerForGameActivity p0) {
        this.a = p0;
        super();
        return;
    }

    public final void surfaceChanged(SurfaceHolder p0, int p1, int p2, int p3) {
        return;
    }

    public final void surfaceCreated(SurfaceHolder p0) {
        C var1 = UnityPlayerForGameActivity.-$$Nest$fgetm_PersistentUnitySurface(this.a);
        FrameLayout var2 = this.a.getFrameLayout();
        if (var1.b != null) {
            ViewParent var3 = var1.b.getParent();
            if (var3 == null) {
                var2.addView(var1.b);
                var2.bringChildToFront(var1.b);
            }
        }
        return;
    }

    public final void surfaceDestroyed(SurfaceHolder p0) {
        C var1 = UnityPlayerForGameActivity.-$$Nest$fgetm_PersistentUnitySurface(this.a);
        if (var1.a != null) {
            if (var1.b == null) {
                B var2 = new B(var1, var1.a);
                var1.b = var2;
            }
            var1.b.a(this.a.m_SurfaceView);
        }
        this.a.handleDeferredPauseOnSurfaceDestroyed();
        return;
    }
}
