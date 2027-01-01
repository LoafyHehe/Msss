// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.V0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class V0 extends UnityPlayer$b {

    public final int b;
    public final int c;
    public final UnityPlayerForGameActivity d;

    public V0(UnityPlayerForGameActivity p0, int p1, int p2) {
        this.d = p0;
        this.b = p1;
        this.c = p2;
        super(p0);
        return;
    }

    public final void a() {
        UnityPlayerForGameActivity.-$$Nest$mnativeOrientationChanged(this.d, this.b, this.c);
        return;
    }
}
