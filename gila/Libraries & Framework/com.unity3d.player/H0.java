// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.H0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.res.Configuration;

public final class H0 implements Runnable {

    public final Configuration a;
    public final UnityPlayerForActivityOrService b;

    public H0(UnityPlayerForActivityOrService p0, Configuration p1) {
        this.b = p0;
        this.a = p1;
        super();
        return;
    }

    public final void run() {
        this.b.nativeConfigurationChanged(this.a);
        return;
    }
}
