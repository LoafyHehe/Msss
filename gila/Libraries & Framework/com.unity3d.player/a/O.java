// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.O (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

public final class O implements Runnable {

    public final P a;

    public O(P p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        View var1 = this.a.a.getView();
        var1.releasePointerCapture();
        return;
    }
}
