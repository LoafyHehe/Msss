// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.I (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.res.Configuration;

public final class I extends UnityPlayer$b {

    public final Configuration b;

    public I(UnityPlayer p0, Configuration p1) {
        this.b = p1;
        Object var1 = Objects.requireNonNull(p0);
        super(p0);
        return;
    }

    public final void a() {
        UnityAccessibilityDelegate.-$$Nest$smonFontScaleChanged(this.b.fontScale);
        return;
    }
}
