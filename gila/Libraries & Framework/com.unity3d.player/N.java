// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.N (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class N extends UnityPlayer$b {

    public final int b;
    public final int c;
    public final Q d;

    public N(Q p0, UnityPlayer p1, int p2, int p3) {
        this.d = p0;
        this.b = p2;
        this.c = p3;
        Object var1 = Objects.requireNonNull(p1);
        super(p1);
        return;
    }

    public final void a() {
        if (this.b == 4096) {
            boolean var1 = UnityAccessibilityDelegate.-$$Nest$smonNodeIncremented(this.c);
        } else {
            boolean var2 = UnityAccessibilityDelegate.-$$Nest$smonNodeDecremented(this.c);
        }
        boolean var3 = this.d.a.sendEventForVirtualViewId(this.c, 4);
        return;
    }
}
