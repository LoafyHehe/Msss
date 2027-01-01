// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.N (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

public final class N implements Runnable {

    public final P a;

    public N(P p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        View var1 = this.a.a.getView();
        var1.requestPointerCapture();
        return;
    }
}
