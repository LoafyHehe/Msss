// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.z (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class z implements Runnable {

    public final A a;

    public z(A p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        int var1 = this.a.b.c.getHeight();
        if (this.a.a.g == var1) {
            return;
        }
        this.a.a.g = var1;
        this.a.a.b.reportSoftInputFieldHeight(var1);
        return;
    }
}
