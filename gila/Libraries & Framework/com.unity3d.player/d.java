// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import com.google.android.gms.tasks.OnSuccessListener;

public final class d implements OnSuccessListener {

    public final IAssetPackManagerConfirmationDialogCallback a;
    public final UnityPlayer b;

    public d(UnityPlayer p0, IAssetPackManagerConfirmationDialogCallback p1) {
        super();
        this.b = p0;
        this.a = p1;
        return;
    }

    public final void onSuccess(Object p0) {
        if (this.a != null) {
            int var1 = p0.intValue();
            if (var1 != -1) {
            }
            c var2 = new c(this.a, false);
            this.b.invokeOnMainThread(var2);
        }
        return;
    }
}
