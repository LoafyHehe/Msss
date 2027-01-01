// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.r0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class r0 implements Runnable {

    public final String a;

    public r0(String p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        UnityPlayer.-$$Nest$smnativeSetLaunchURL(this.a);
        return;
    }
}
