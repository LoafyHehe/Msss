// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.p (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

public class p extends CameraCaptureSession$CaptureCallback {

    public final q a;

    public p(q p0) {
        this.a = p0;
        super();
        return;
    }

    public final void onCaptureCompleted(CameraCaptureSession p0, CaptureRequest p1, TotalCaptureResult p2) {
        Object var1 = p1.getTag();
        this.a.a(var1);
        return;
    }

    public final void onCaptureFailed(CameraCaptureSession p0, CaptureRequest p1, CaptureFailure p2) {
        StringBuilder var1 = new StringBuilder("Camera2: Capture session failed ");
        Object var2 = p1.getTag();
        var1.append(var2);
        var1.append(" reason ");
        int var3 = p2.getReason();
        var1.append(var3);
        String var4 = var1.toString();
        t.Log(5, var4);
        Object var5 = p1.getTag();
        this.a.a(var5);
        return;
    }

    public final void onCaptureSequenceAborted(CameraCaptureSession p0, int p1) {
        return;
    }

    public final void onCaptureSequenceCompleted(CameraCaptureSession p0, int p1, long p2) {
        return;
    }
}
