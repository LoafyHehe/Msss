// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.n0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class n0 implements Runnable {

    public final UnityPlayer a;

    public n0(UnityPlayer p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        FrameLayout var1 = this.a.getFrameLayout();
        K var2 = UnityPlayer.-$$Nest$fgetm_SplashScreen(this.a);
        var1.removeView(var2);
        UnityPlayer.-$$Nest$fputm_SplashScreen(this.a, null);
        return;
    }
}
