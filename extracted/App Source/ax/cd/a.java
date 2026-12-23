// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.cd.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.cd;

import android.content.Context;
import ax.fc.g;

public final class a {

    public static final g a = null;
    public static final Object b = null;
    public static Method c = null;
    public static boolean d = false;

    static {
        a.a = g.b;
        new Object();
        a.b = new Object();
        return;
    }

    public static void a(Context p0) {
        k.h(p0, "Context must not be null");
        Class var2 = a.a.getClass();
        k.a(p0, 11925000);
        long var4 = SystemClock.uptimeMillis();
        if (a.d != null && a.d != 0) {
            // jump to target [offset 46]
        }
        DynamiteModule var8 = DynamiteModule.c(p0, DynamiteModule.d, "com.google.android.gms.providerinstaller.dynamite");
        String var9 = var8.a.getMessage();
        String var10 = String.valueOf(var9);
        String var11 = "Failed to load providerinstaller module: ".concat(var10);
        int var12 = Log.w("ProviderInstaller", var11);
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        a.b(0, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");
        Context var17 = "com.google.android.gms.providerinstaller.ProviderInstallerImpl".createPackageContext("com.google.android.gms", 3);
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        a.d = 1;
        if (a.d != null && a.d != 0) {
            // jump to target [offset 75]
        }
        long var25 = SystemClock.uptimeMillis();
        ClassLoader var26 = 0.getClassLoader();
        new f(Context.class, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");
        Long var28 = Long.valueOf(var4, r1);
        new f(Long.TYPE, var28);
        Long var30 = Long.valueOf(var25, r8);
        new f(Long.TYPE, var30);
        array[idx] = new f(Context.class, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");
        array[idx] = new f(Long.TYPE, var28);
        array[idx] = new f(Long.TYPE, var30);
        Class var35 = var26.loadClass("com.google.android.gms.common.security.ProviderInstallerImpl");
        Object var36 = h.a(var35, "reportRequestStats2", new f[3]);
        String var37 = var35.toString();
        String var38 = "Failed to report request stats: ".concat(var37);
        int var39 = Log.w("ProviderInstaller", var38);
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        a.b(0, "com.google.android.gms.common.security.ProviderInstallerImpl");
        return;
        int var45 = Log.e("ProviderInstaller", "Failed to get remote context");
        new Exception();
        throw new Exception();
        throw new Exception();
    }

    public static void b(Context p0, String p1) {
        if (a.c != null && a.c != 0) {
            // jump to target [offset 24]
        }
        array[idx] = Context.class;
        ClassLoader var5 = p0.getClassLoader();
        Class var6 = var5.loadClass(p1);
        Method var7 = var6.getMethod("insertProvider", new Class[1]);
        a.c = var7;
        array[idx] = p0;
        Object var10 = var7.invoke(0, new Object[1]);
        return;
        Throwable var12 = 0.getCause();
        boolean var13 = Log.isLoggable("ProviderInstaller", 6);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 26]
        }
        if (var12 != null && var12 != 0) {
            // jump to target [offset 7]
        }
        String var20 = 0.toString();
        String var21 = var12.toString();
        String var22 = String.valueOf(var21);
        String var23 = "Failed to install provider: ".concat(var22);
        int var24 = Log.e("ProviderInstaller", var23);
        new Exception();
        throw new Exception();
    }
}
