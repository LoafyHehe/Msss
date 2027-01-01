// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.OrientationLockListener (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;
import com.unity3d.player.a.M;

public class OrientationLockListener {

    public M a;
    public final Context b;

    public OrientationLockListener(Context p0) {
        super();
        this.b = p0;
        M var1 = new M(p0);
        this.a = var1;
        ContentResolver var2 = p0.getContentResolver();
        int var3 = Settings$System.getInt(var2, "accelerometer_rotation", 0);
        this.nativeUpdateOrientationLockState(var3);
        Class var4 = this.a.getClass();
        Looper var5 = Looper.getMainLooper();
        Handler var6 = new Handler(var5);
        L var7 = new L(var6, this);
        this.a.b = var7;
        ContentResolver var8 = this.a.a.getContentResolver();
        Uri var9 = Settings$System.getUriFor("accelerometer_rotation");
        var8.registerContentObserver(var9, true, this.a.b);
        return;
    }

    public final void nativeUpdateOrientationLockState(int p0) /* native */;
}
