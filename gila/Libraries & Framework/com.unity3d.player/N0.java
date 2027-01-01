// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.N0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class N0 implements Runnable {

    public final UnityPlayerForActivityOrService a;

    public N0(UnityPlayerForActivityOrService p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        X var1 = this.a.getView();
        if (var1 != null) {
            FrameLayout var2 = var1.b.getFrameLayout();
            if (var1.c.b != null) {
                ViewParent var3 = var1.c.b.getParent();
                if (var3 != null) {
                    var2.removeView(var1.c.b);
                }
            }
            var1.c.b = null;
        }
        return;
    }
}
