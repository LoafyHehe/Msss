// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.E0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class E0 extends UnityPlayer$b {

    public final boolean b;
    public final UnityPlayerForActivityOrService c;

    public E0(UnityPlayerForActivityOrService p0, boolean p1) {
        this.c = p0;
        this.b = p1;
        super(p0);
        return;
    }

    public final void a() {
        UnityPlayerForActivityOrService.-$$Nest$mnativeSetKeyboardIsVisible(this.c, this.b);
        return;
    }
}
