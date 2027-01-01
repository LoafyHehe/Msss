// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.F0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class F0 implements Runnable {

    public final UnityPlayerForActivityOrService a;

    public F0(UnityPlayerForActivityOrService p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        this.a.destroy();
        return;
    }
}
