// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.y0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class y0 implements Runnable {

    public final int a;
    public final UnityPlayerForActivityOrService b;

    public y0(UnityPlayerForActivityOrService p0, int p1) {
        this.b = p0;
        this.a = p1;
        super();
        return;
    }

    public final void run() {
        r var1 = UnityPlayerForActivityOrService.-$$Nest$fgetmSoftInput(this.b);
        if (var1 != null) {
            var1.setCharacterLimit(this.a);
        }
        return;
    }
}
