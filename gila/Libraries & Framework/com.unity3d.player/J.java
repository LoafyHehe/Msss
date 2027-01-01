// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.J (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class J implements Runnable {

    public final int a;
    public final int b;
    public final UnityAccessibilityDelegate c;

    public J(UnityAccessibilityDelegate p0, int p1, int p2) {
        this.c = p0;
        this.a = p1;
        this.b = p2;
        super();
        return;
    }

    public final void run() {
        boolean var1 = this.c.sendEventForVirtualViewId(this.a, this.b);
        return;
    }
}
