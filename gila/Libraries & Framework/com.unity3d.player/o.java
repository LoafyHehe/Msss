// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.graphics.SurfaceTexture;

public final class o implements SurfaceTexture$OnFrameAvailableListener {

    public final q a;

    public o(q p0) {
        this.a = p0;
        super();
        return;
    }

    public final void onFrameAvailable(SurfaceTexture p0) {
        this.a.a.a(p0);
        return;
    }
}
