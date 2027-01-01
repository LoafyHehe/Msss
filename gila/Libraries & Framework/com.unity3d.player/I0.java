// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.I0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import java.util.concurrent.Semaphore;

public final class I0 implements Runnable {

    public final Semaphore a;
    public final UnityPlayerForActivityOrService b;

    public I0(UnityPlayerForActivityOrService p0, Semaphore p1) {
        this.b = p0;
        this.a = p1;
        super();
        return;
    }

    public final void run() {
        boolean var1 = UnityPlayerForActivityOrService.-$$Nest$mnativePause(this.b);
        if (var1) {
            this.b.mQuitting = true;
            this.b.shutdown();
            UnityPlayerForActivityOrService.-$$Nest$mqueueDestroy(this.b);
        }
        this.a.release();
        return;
    }
}
