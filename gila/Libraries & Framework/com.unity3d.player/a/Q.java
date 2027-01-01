// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.Q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

public final class Q implements Thread$UncaughtExceptionHandler {

    public Thread$UncaughtExceptionHandler a;
    public String b;

    public Q() {
        super();
        return;
    }

    public final void uncaughtException(Thread p0, Throwable p1) {
        StringBuilder var1 = new StringBuilder();
        String var2 = p0.getName();
        StringBuilder var3 = new StringBuilder("FATAL EXCEPTION [");
        var3.append(var2);
        var3.append("]\n");
        String var4 = var3.toString();
        var1.append(var4);
        var1.append("Unity version     : 6000.5.2f1\n");
        StringBuilder var5 = new StringBuilder("Device model      : ");
        var5.append(Build.MANUFACTURER);
        var5.append(" ");
        var5.append(Build.MODEL);
        var5.append("\n");
        String var6 = var5.toString();
        var1.append(var6);
        StringBuilder var7 = new StringBuilder("Device fingerprint: ");
        var7.append(Build.FINGERPRINT);
        var7.append("\n");
        String var8 = var7.toString();
        var1.append(var8);
        String var9 = Arrays.toString(Build.SUPPORTED_ABIS);
        StringBuilder var10 = new StringBuilder("CPU supported ABI : ");
        var10.append(var9);
        var10.append("\n");
        String var11 = var10.toString();
        var1.append(var11);
        var1.append("Build Type        : Release\nScripting Backend : IL2CPP\n");
        StringBuilder var12 = new StringBuilder("Libs loaded from  : ");
        var12.append(this.b);
        var12.append("\n");
        String var13 = var12.toString();
        var1.append(var13);
        PackageManager var14 = UnityPlayer.currentActivity.getPackageManager();
        String var15 = UnityPlayer.currentActivity.getPackageName();
        ApplicationInfo var16 = var14.getApplicationInfo(var15, 128);
        boolean var17 = var16.metaData.getBoolean("unity.strip-engine-code");
        String var18 = String.valueOf(var17);
        StringBuilder var19 = new StringBuilder("Strip Engine Code : ");
        var19.append(var18);
        var19.append("\n");
        String var20 = var19.toString();
        var1.append(var20);
        String var21 = var1.toString();
        Error var22 = new Error(var21);
        var22.setStackTrace(new StackTraceElement[0]);
        Throwable var23 = var22.initCause(p1);
        this.a.uncaughtException(p0, var22);
        this.a.uncaughtException(p0, p1);
        return;
        throw var24;
    }
}
