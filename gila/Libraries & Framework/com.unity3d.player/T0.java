// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.T0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import java.util.concurrent.Semaphore;

public final class T0 implements Runnable {

    public boolean a;
    public boolean b;
    public final Semaphore c;
    public final UnityPlayerForActivityOrService d;
    public final UnityPlayerForActivityOrService e;

    public T0(UnityPlayerForActivityOrService p0, Semaphore p1, UnityPlayerForActivityOrService p2) {
        this.e = p0;
        this.c = p1;
        this.d = p2;
        super();
        this.a = false;
        this.b = false;
        return;
    }

    public final void run() {
        r var1 = UnityPlayerForActivityOrService.-$$Nest$fgetmSoftInput(this.e);
        if (var1 != null) {
            R0 var2 = new R0(this);
            this.d.setOnHandleFocusListener(var2);
            r var3 = UnityPlayerForActivityOrService.-$$Nest$fgetmSoftInput(this.e);
            S0 var4 = new S0(this);
            var3.a(var4);
            UnityPlayerForActivityOrService.-$$Nest$mdismissSoftInput(this.e);
        }
        return;
    }
}
