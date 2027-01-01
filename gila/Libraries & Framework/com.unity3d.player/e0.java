// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.e0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.view.WindowInsets;

public final class e0 extends UnityPlayer$b {

    public final WindowInsets b;
    public final UnityPlayer c;

    public e0(UnityPlayer p0, WindowInsets p1) {
        this.c = p0;
        this.b = p1;
        super(p0);
        return;
    }

    public final void a() {
        UnityPlayer.-$$Nest$mnativeOnApplyWindowInsets(this.c, this.b);
        return;
    }
}
