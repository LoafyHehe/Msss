// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.A0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class A0 implements Runnable {

    public final int a;
    public final int b;
    public final UnityPlayerForActivityOrService c;

    public A0(UnityPlayerForActivityOrService p0, int p1, int p2) {
        this.c = p0;
        this.a = p1;
        this.b = p2;
        super();
        return;
    }

    public final void run() {
        r var1 = UnityPlayerForActivityOrService.-$$Nest$fgetmSoftInput(this.c);
        if (var1 != null) {
            var1.setSelection(this.a, this.b);
        }
        return;
    }
}
