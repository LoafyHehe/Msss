// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.O (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class O extends UnityPlayer$b {

    public final int b;
    public final int c;

    public O(UnityPlayer p0, int p1, int p2) {
        this.b = p1;
        this.c = p2;
        Object var1 = Objects.requireNonNull(p0);
        super(p0);
        return;
    }

    public final void a() {
        boolean var1 = UnityAccessibilityDelegate.-$$Nest$smonNodeScrolled(this.b, this.c);
        return;
    }
}
