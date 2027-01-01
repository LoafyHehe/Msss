// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.AndroidAdvertisingIdHelper (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;

class AndroidAdvertisingIdHelper {

    AndroidAdvertisingIdHelper() {
        super();
        return;
    }

    private static void nativeOnAndroidAdvertisingIdResult(String p0) /* native */;

    public static void requestGoogleAdId(Context p0) {
        Class var1 = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient");
        new Class[1][0] = Context.class;
        Method var2 = var1.getMethod("getAdvertisingIdInfo", new Class[1]);
        if (var2 == null) {
            AndroidAdvertisingIdHelper.nativeOnAndroidAdvertisingIdResult(null);
            return;
        }
        Object var3 = var2.invoke(null, void);
        if (var3 == null) {
            AndroidAdvertisingIdHelper.nativeOnAndroidAdvertisingIdResult(null);
            return;
        }
        Class var4 = var3.getClass();
        Method var5 = var4.getMethod("getId", null);
        if (var5 == null) {
            AndroidAdvertisingIdHelper.nativeOnAndroidAdvertisingIdResult(null);
            return;
        }
        Object var6 = var5.invoke(var3, null);
        Method var7 = var4.getMethod("isLimitAdTrackingEnabled", null);
        if (var7 == null) {
            AndroidAdvertisingIdHelper.nativeOnAndroidAdvertisingIdResult(null);
            return;
        }
        Object var8 = var7.invoke(var3, null);
        boolean var9 = var8.booleanValue();
        if (var9) {
            AndroidAdvertisingIdHelper.nativeOnAndroidAdvertisingIdResult(null);
            return;
        }
        AndroidAdvertisingIdHelper.nativeOnAndroidAdvertisingIdResult(var6);
        return;
        AndroidAdvertisingIdHelper.nativeOnAndroidAdvertisingIdResult(null);
        return;
    }
}
