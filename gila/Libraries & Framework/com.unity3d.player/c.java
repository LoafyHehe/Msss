// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class c implements Runnable {

    public final IAssetPackManagerConfirmationDialogCallback a;
    public final boolean b;

    public c(IAssetPackManagerConfirmationDialogCallback p0, boolean p1) {
        super();
        this.a = p0;
        this.b = p1;
        return;
    }

    public final void run() {
        this.a.onConfirmationDialogResult(this.b);
        return;
    }
}
