// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.v0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class v0 extends UnityPlayer$b {

    public final boolean b;
    public final w0 c;

    public v0(w0 p0, boolean p1) {
        this.c = p0;
        this.b = p1;
        super(p0.b);
        return;
    }

    public final void a() {
        UnityPlayer.permissionResponseToNative(this.c.a, this.b);
        return;
    }
}
