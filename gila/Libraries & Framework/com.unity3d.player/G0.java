// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.G0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import java.util.concurrent.Semaphore;

public final class G0 implements Runnable {

    public final Semaphore a;
    public final UnityPlayerForActivityOrService b;

    public G0(UnityPlayerForActivityOrService p0, Semaphore p1) {
        this.b = p0;
        this.a = p1;
        super();
        return;
    }

    public final void run() {
        this.b.shutdown();
        this.a.release();
        return;
    }
}
