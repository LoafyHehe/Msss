// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.H (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.content.DialogInterface;

public final class H implements DialogInterface$OnDismissListener {

    public final J a;

    public H(J p0) {
        this.a = p0;
        super();
        return;
    }

    public final void onDismiss(DialogInterface p0) {
        this.a.invokeOnClose();
        return;
    }
}
