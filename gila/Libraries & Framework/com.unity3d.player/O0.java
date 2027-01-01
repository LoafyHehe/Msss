// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.O0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class O0 implements Runnable {

    public final float a;
    public final UnityPlayerForActivityOrService b;

    public O0(UnityPlayerForActivityOrService p0, float p1) {
        this.b = p0;
        this.a = p1;
        super();
        return;
    }

    public final void run() {
        X var1 = this.b.getView();
        if (var1 != null) {
            var1.a.a = this.a;
            ViewGroup$LayoutParams var2 = var1.a.getLayoutParams();
            if (Float.compare(this.a, 0) <= 0) {
                var2.width = -1;
                var2.height = -1;
            } else {
                var2.width = -2;
                var2.height = -2;
            }
            var1.a.setLayoutParams(var2);
        }
        return;
    }
}
