// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.b0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;
import android.view.OrientationEventListener;

public final class b0 extends OrientationEventListener {

    public final UnityPlayer a;

    public b0(UnityPlayer p0, Context p1, int p2) {
        this.a = p0;
        super(p1, p2);
        return;
    }

    public final void onOrientationChanged(int p0) {
        this.a.onOrientationChanged(this.a.mNaturalOrientation, p0);
        return;
    }
}
