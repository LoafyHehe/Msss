// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.hardware.camera2.CameraDevice;

public final class m extends CameraDevice$StateCallback {

    public final q a;

    public m(q p0) {
        this.a = p0;
        super();
        return;
    }

    public final void onClosed(CameraDevice p0) {
        q.D.release();
        return;
    }

    public final void onDisconnected(CameraDevice p0) {
        t.Log(5, "Camera2: CameraDevice disconnected.");
        this.a.a(p0);
        q.D.release();
        return;
    }

    public final void onError(CameraDevice p0, int p1) {
        StringBuilder var1 = new StringBuilder("Camera2: Error opening CameraDevice ");
        var1.append(p1);
        String var2 = var1.toString();
        t.Log(6, var2);
        this.a.a(p0);
        q.D.release();
        return;
    }

    public final void onOpened(CameraDevice p0) {
        this.a.b = p0;
        q.D.release();
        return;
    }
}
