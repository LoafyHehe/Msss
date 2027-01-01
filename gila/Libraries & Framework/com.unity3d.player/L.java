// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.L (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class L extends UnityPlayer$b {

    public final int b;

    public L(UnityPlayer p0, int p1) {
        this.b = p1;
        Object var1 = Objects.requireNonNull(p0);
        super(p0);
        return;
    }

    public final void a() {
        UnityAccessibilityDelegate.-$$Nest$smonNodeFocusChanged(this.b, false);
        return;
    }
}
