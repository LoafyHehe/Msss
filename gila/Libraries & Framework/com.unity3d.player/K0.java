// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.K0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.view.Surface;
import java.util.concurrent.Semaphore;

public final class K0 implements Runnable {

    public final int a;
    public final Surface b;
    public final Semaphore c;
    public final UnityPlayerForActivityOrService d;

    public K0(UnityPlayerForActivityOrService p0, int p1, Surface p2, Semaphore p3) {
        this.d = p0;
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super();
        return;
    }

    public final void run() {
        UnityPlayerForActivityOrService.-$$Nest$mnativeRecreateGfxState(this.d, this.a, this.b);
        this.c.release();
        return;
    }
}
