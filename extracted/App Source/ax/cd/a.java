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
        Object var1 = new Object();
        a.b = var1;
        return;
    }

    public static void a(Context p0) {
        k.h(p0, "Context must not be null");
        Class var1 = a.a.getClass();
        k.a(p0, 11925000);
        long var2 = SystemClock.uptimeMillis();
        if (!a.d) {
            DynamiteModule var3 = DynamiteModule.c(p0, DynamiteModule.d, "com.google.android.gms.providerinstaller.dynamite");
            String var6 = var5.getMessage();
            String var7 = String.valueOf(var6);
            String var8 = "Failed to load providerinstaller module: ".concat(var7);
            int var9 = Log.w("ProviderInstaller", var8);
            if (var3.a != null) {
                a.b(var3.a, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");
            } else {
                Context var10 = p0.createPackageContext("com.google.android.gms", 3);
                if (var10 == null) {
                } else {
                    a.d = true;
                    if (!a.d) {
                        long var11 = SystemClock.uptimeMillis();
                        ClassLoader var12 = var10.getClassLoader();
                        f var13 = new f(Context.class, p0);
                        Long var14 = Long.valueOf(var2, r1);
                        f var15 = new f(Long.TYPE, var14);
                        Long var16 = Long.valueOf(var11, r8);
                        f var17 = new f(Long.TYPE, var16);
                        new f[3][0] = var13;
                        new f[3][1] = var15;
                        new f[3][2] = var17;
                        Class var18 = var12.loadClass("com.google.android.gms.common.security.ProviderInstallerImpl");
                        Object var19 = h.a(var18, "reportRequestStats2", new f[3]);
                        String var21 = var20.toString();
                        String var22 = "Failed to report request stats: ".concat(var21);
                        int var23 = Log.w("ProviderInstaller", var22);
                    }
                }
                if (var10 == null) { break; }
                a.b(var10, "com.google.android.gms.common.security.ProviderInstallerImpl");
            }
        }
        return;
        int var24 = Log.e("ProviderInstaller", "Failed to get remote context");
        Exception var25 = new Exception();
        throw var25;
        throw var4;
    }

    public static void b(Context p0, String p1) {
        if (a.c == null) {
            new Class[1][0] = Context.class;
            ClassLoader var1 = p0.getClassLoader();
            Class var2 = var1.loadClass(p1);
            Method var3 = var2.getMethod("insertProvider", new Class[1]);
            a.c = var3;
        }
        new Object[1][0] = p0;
        Object var4 = var3.invoke(null, new Object[1]);
        return;
        Throwable var6 = var5.getCause();
        boolean var7 = Log.isLoggable("ProviderInstaller", 6);
        if (var7) {
            if (var6 == null) {
                String var8 = var5.toString();
            } else {
                String var9 = var6.toString();
            }
            String var10 = String.valueOf(var9);
            String var11 = "Failed to install provider: ".concat(var10);
            int var12 = Log.e("ProviderInstaller", var11);
        }
        Exception var13 = new Exception();
        throw var13;
    }
}
