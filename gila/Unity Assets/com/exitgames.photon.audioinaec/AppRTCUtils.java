// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.AppRTCUtils (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

public final class AppRTCUtils {

    private AppRTCUtils() {
        super();
        return;
    }

    public static void assertIsTrue(boolean p0) {
        if (p0) {
            return;
        }
        AssertionError var1 = new AssertionError("Expected condition to be true");
        throw var1;
    }

    public static String getThreadInfo() {
        StringBuilder var1 = new StringBuilder("@[name=");
        Thread var2 = Thread.currentThread();
        String var3 = var2.getName();
        var1.append(var3);
        var1.append(", id=");
        Thread var4 = Thread.currentThread();
        long var5 = var4.getId();
        var1.append(var5);
        var1.append("]");
        String var6 = var1.toString();
        return var6;
    }

    public static void logDeviceInfo(String p0) {
        StringBuilder var1 = new StringBuilder("Android SDK: ");
        var1.append(Build$VERSION.SDK_INT);
        var1.append(", Release: ");
        var1.append(Build$VERSION.RELEASE);
        var1.append(", Brand: ");
        var1.append(Build.BRAND);
        var1.append(", Device: ");
        var1.append(Build.DEVICE);
        var1.append(", Id: ");
        var1.append(Build.ID);
        var1.append(", Hardware: ");
        var1.append(Build.HARDWARE);
        var1.append(", Manufacturer: ");
        var1.append(Build.MANUFACTURER);
        var1.append(", Model: ");
        var1.append(Build.MODEL);
        var1.append(", Product: ");
        var1.append(Build.PRODUCT);
        String var2 = var1.toString();
        int var3 = Log.d(p0, var2);
        return;
    }
}
