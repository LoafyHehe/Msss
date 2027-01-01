// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.k1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.view.View;
import android.view.WindowInsets;

public final class k1 implements View$OnApplyWindowInsetsListener {

    public final l1 a;

    public k1(l1 p0) {
        this.a = p0;
        super();
        return;
    }

    public final WindowInsets onApplyWindowInsets(View p0, WindowInsets p1) {
        WindowInsets var1 = this.a.handleOnApplyWindowInsets(p0, p1);
        return var1;
    }
}
