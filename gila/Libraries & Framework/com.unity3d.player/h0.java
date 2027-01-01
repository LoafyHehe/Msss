// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.h0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class h0 implements Runnable {

    public final UnityPlayer a;

    public h0(UnityPlayer p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        l1 var1 = UnityPlayer.-$$Nest$fgetm_WindowSupport(this.a);
        var1.c(var1.c);
        int var2 = var1.e();
        int var3 = var1.d();
        int var4 = var1.a();
        var1.a((((var2 | var3) | var4) & (~var1.c)));
        return;
    }
}
