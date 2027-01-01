// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.Z0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class Z0 implements Runnable {

    public final VideoPlayer a;

    public Z0(VideoPlayer p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        this.a.destroyPlayer();
        VideoPlayer.-$$Nest$mchangeState(this.a, 3);
        return;
    }
}
