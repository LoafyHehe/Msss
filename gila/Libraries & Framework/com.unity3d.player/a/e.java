// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.window.OnBackInvokedCallback;

public final class e implements OnBackInvokedCallback {

    public final w a;

    public e(w p0) {
        this.a = p0;
        super();
        return;
    }

    public final void onBackInvoked() {
        if (this.a.a != null) {
            this.a.a.run();
        }
        return;
    }
}
