// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.p0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class p0 extends UnityPlayer$b {

    public final boolean b;
    public final UnityPlayer c;

    public p0(UnityPlayer p0, boolean p1) {
        this.c = p0;
        this.b = p1;
        super(p0);
        return;
    }

    public final void a() {
        this.c.nativeOnMultiWindowModeChanged(this.b);
        return;
    }
}
