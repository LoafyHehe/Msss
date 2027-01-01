// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.M (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class M extends UnityPlayer$b {

    public final int b;
    public final Q c;

    public M(Q p0, UnityPlayer p1, int p2) {
        this.c = p0;
        this.b = p2;
        Object var1 = Objects.requireNonNull(p1);
        super(p1);
        return;
    }

    public final void a() {
        boolean var1 = UnityAccessibilityDelegate.-$$Nest$smonNodeInvoked(this.b);
        if (var1) {
            boolean var2 = this.c.a.sendEventForVirtualViewId(this.b, 1);
        }
        return;
    }
}
