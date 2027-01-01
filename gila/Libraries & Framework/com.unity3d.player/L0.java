// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.L0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class L0 implements Runnable {

    public final UnityPlayerForActivityOrService a;

    public L0(UnityPlayerForActivityOrService p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        boolean var1 = UnityPlayerForActivityOrService.-$$Nest$fgetmMainDisplayOverride(this.a);
        if (var1) {
            FrameLayout var2 = this.a.getFrameLayout();
            X var3 = this.a.getView();
            var2.removeView(var3);
            return;
        }
        X var4 = this.a.getView();
        ViewParent var5 = var4.getParent();
        if (var5 == null) {
            FrameLayout var6 = this.a.getFrameLayout();
            X var7 = this.a.getView();
            var6.addView(var7);
            return;
        }
        t.Log(5, "Couldn't add view, because it's already assigned to another parent");
        return;
    }
}
