// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.I (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.content.DialogInterface;

public final class I implements DialogInterface$OnCancelListener {

    public final J a;

    public I(J p0) {
        this.a = p0;
        super();
        return;
    }

    public final void onCancel(DialogInterface p0) {
        if (this.a.f != null) {
            this.a.f.a();
        }
        return;
    }
}
