// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.L (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.database.ContentObserver;
import android.os.Handler;
import com.unity3d.player.OrientationLockListener;

public final class L extends ContentObserver {

    public final OrientationLockListener a;

    public L(Handler p0, OrientationLockListener p1) {
        super(p0);
        this.a = p1;
        return;
    }

    public final void onChange(boolean p0) {
        if (this.a != null) {
            ContentResolver var1 = this.a.b.getContentResolver();
            int var2 = Settings$System.getInt(var1, "accelerometer_rotation", 0);
            this.a.nativeUpdateOrientationLockState(var2);
        }
        return;
    }
}
