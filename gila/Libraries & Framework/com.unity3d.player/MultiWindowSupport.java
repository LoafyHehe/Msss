// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.MultiWindowSupport (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.app.Activity;

public class MultiWindowSupport {

    private static boolean s_LastMultiWindowMode = false;

    public MultiWindowSupport() {
        super();
        return;
    }

    public static boolean isInMultiWindowMode(Activity p0) {
        if (p0 == null) {
            return false;
        }
        boolean var1 = p0.isInMultiWindowMode();
        return var1;
    }

    public static boolean isMultiWindowModeChangedToTrue(Activity p0) {
        if (!MultiWindowSupport.s_LastMultiWindowMode) {
            boolean var1 = MultiWindowSupport.isInMultiWindowMode(p0);
            if (var1) {
                return true;
            }
        }
        return false;
    }

    public static void saveMultiWindowMode(Activity p0) {
        boolean var1 = MultiWindowSupport.isInMultiWindowMode(p0);
        MultiWindowSupport.s_LastMultiWindowMode = var1;
        return;
    }
}
