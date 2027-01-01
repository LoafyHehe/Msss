// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.U (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class U extends UnityPlayer$b {

    public final boolean b;

    public U(UnityPlayer p0, boolean p1) {
        this.b = p1;
        Object var1 = Objects.requireNonNull(p0);
        super(p0);
        return;
    }

    public final void a() {
        UnityAccessibilityDelegate.-$$Nest$smonClosedCaptioningStatusChanged(this.b);
        return;
    }
}
