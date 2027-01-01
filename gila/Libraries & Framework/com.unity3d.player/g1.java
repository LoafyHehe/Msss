// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.g1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class g1 implements Runnable {

    public final i1 a;

    public g1(i1 p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        if (this.a.f != null) {
            boolean var1 = this.a.a.addViewToPlayer(this.a.f, true);
            this.a.i = true;
            boolean var2 = this.a.f.requestFocus();
        }
        return;
    }
}
