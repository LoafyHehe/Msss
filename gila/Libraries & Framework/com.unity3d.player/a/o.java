// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

public enum o {

    public static o b;
    public static o c;
    public final int a;

    static {
        o var1 = new o("ActivityOrService", 0, 0);
        o.b = var1;
        o var2 = new o("GameActivity", 1, 1);
        o.c = var2;
        return;
    }

    public o(String p0, int p1, int p2) {
        super(p0, p1);
        this.a = p2;
        return;
    }
}
