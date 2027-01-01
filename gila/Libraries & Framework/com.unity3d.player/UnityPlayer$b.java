// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityPlayer$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public abstract class UnityPlayer$b implements Runnable {

    public final UnityPlayer a;

    public UnityPlayer$b(UnityPlayer p0) {
        this.a = p0;
        super();
        return;
    }

    public abstract void a();

    public final void run() {
        boolean var1 = this.a.isFinishing();
        if (!var1) {
            this.a();
        }
        return;
    }
}
