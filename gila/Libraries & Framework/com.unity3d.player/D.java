// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.D (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class D implements Runnable {

    public final F a;

    public D(F p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        boolean var1 = this.a.c.requestFocus();
        this.a.c();
        return;
    }
}
