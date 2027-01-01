// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.J0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class J0 implements Runnable {

    public final UnityPlayerForActivityOrService a;

    public J0(UnityPlayerForActivityOrService p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        UnityPlayerForActivityOrService.-$$Nest$mnativeSendSurfaceChangedEvent(this.a);
        return;
    }
}
