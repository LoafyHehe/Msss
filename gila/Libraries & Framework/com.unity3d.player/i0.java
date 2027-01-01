// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.i0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class i0 implements Runnable {

    public final int a;
    public final UnityPlayer b;

    public i0(UnityPlayer p0, int p1) {
        this.b = p0;
        this.a = p1;
        super();
        return;
    }

    public final void run() {
        l1 var1 = UnityPlayer.-$$Nest$fgetm_WindowSupport(this.b);
        var1.b(this.a);
        return;
    }
}
