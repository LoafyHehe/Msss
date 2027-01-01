// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.l0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.DialogInterface;

public final class l0 implements DialogInterface$OnClickListener {

    public final UnityPlayer a;

    public l0(UnityPlayer p0) {
        this.a = p0;
        super();
        return;
    }

    public final void onClick(DialogInterface p0, int p1) {
        this.a.finish();
        return;
    }
}
