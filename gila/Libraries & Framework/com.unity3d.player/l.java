// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.hardware.camera2.CameraCaptureSession;

public final class l extends CameraCaptureSession$StateCallback {

    public final q a;

    public l(q p0) {
        this.a = p0;
        super();
        return;
    }

    public final void onConfigureFailed(CameraCaptureSession p0) {
        this.a.A = 3;
        t.Log(6, "Camera2: CaptureSession configuration failed.");
        return;
    }

    public void onConfigured(CameraCaptureSession p0) {
        if (this.a.b != null) {
            this.a.r = p0;
            CaptureRequest$Builder var1 = this.a.b.createCaptureRequest(1);
            this.a.q = var1;
            this.a.q.addTarget(this.a.w);
            this.a.q.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, this.a.n);
            this.a.e();
            StringBuilder var3 = new StringBuilder("Camera2: IllegalStateException ");
            var3.append(var2);
            String var4 = var3.toString();
            t.Log(6, var4);
            StringBuilder var6 = new StringBuilder(var3);
            var6.append(var5);
            String var7 = var6.toString();
            t.Log(6, var7);
        }
        return;
        throw var8;
    }
}
