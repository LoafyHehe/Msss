// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.x0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class x0 implements Runnable {

    public final String a;
    public final UnityPlayerForActivityOrService b;

    public x0(UnityPlayerForActivityOrService p0, String p1) {
        this.b = p0;
        this.a = p1;
        super();
        return;
    }

    public final void run() {
        r var1 = UnityPlayerForActivityOrService.-$$Nest$fgetmSoftInput(this.b);
        if (var1 != null) {
            if (this.a != null) {
                var1.setText(this.a);
            }
        }
        return;
    }
}
