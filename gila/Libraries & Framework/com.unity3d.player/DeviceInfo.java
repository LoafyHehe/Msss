// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.DeviceInfo (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;

class DeviceInfo {

    DeviceInfo() {
        super();
        return;
    }

    public static String getDeviceModel() {
        return Build.MODEL;
    }

    public static String getLocaleList(Context p0) {
        Resources var1 = p0.getResources();
        Configuration var2 = var1.getConfiguration();
        LocaleList var3 = var2.getLocales();
        StringBuilder var4 = new StringBuilder();
        int var5 = var3.size();
        if (0 < var5) {
            if (0 > 0) {
                var4.append(",");
            }
            Locale var6 = var3.get(0);
            String var7 = var6.toString();
            var4.append(var7);
            continue;
        }
        String var8 = var4.toString();
        return var8;
    }

    public static String getOsVersion() {
        return Build$VERSION.RELEASE;
    }

    public static long getSystemBootTime() {
        long var1 = System.currentTimeMillis();
        long var2 = SystemClock.elapsedRealtime();
        return ((var1 - var2) / 1000L);
    }

    public static String getSystemLanguage() {
        Locale var1 = Locale.getDefault();
        String var2 = var1.toString();
        return var2;
    }

    public static long getTotalSpace(Context p0) {
        File var1 = p0.getCacheDir();
        if (var1 != null) {
            boolean var2 = var1.exists();
            if (var2) {
                long var3 = var1.getTotalSpace();
                int var4 = Math.round(((float) (var3 / 1024L)));
                return ((long) var4);
            }
        }
        return -1L;
    }
}
