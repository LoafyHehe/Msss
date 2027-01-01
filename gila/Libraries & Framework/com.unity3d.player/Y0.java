// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.Y0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class Y0 implements Runnable {

    public final UnityPlayerForGameActivity a;

    public Y0(UnityPlayerForGameActivity p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        C var1 = UnityPlayerForGameActivity.-$$Nest$fgetm_PersistentUnitySurface(this.a);
        FrameLayout var2 = this.a.getFrameLayout();
        if (var1.b != null) {
            ViewParent var3 = var1.b.getParent();
            if (var3 != null) {
                var2.removeView(var1.b);
            }
        }
        C var4 = UnityPlayerForGameActivity.-$$Nest$fgetm_PersistentUnitySurface(this.a);
        var4.b = null;
        return;
    }
}
