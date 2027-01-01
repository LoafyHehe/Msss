// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.z0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class z0 implements Runnable {

    public final boolean a;
    public final UnityPlayerForActivityOrService b;

    public z0(UnityPlayerForActivityOrService p0, boolean p1) {
        this.b = p0;
        this.a = p1;
        super();
        return;
    }

    public final void run() {
        r var1 = UnityPlayerForActivityOrService.-$$Nest$fgetmSoftInput(this.b);
        if (var1 != null) {
            var1.setHideInputField(this.a);
        }
        return;
    }
}
