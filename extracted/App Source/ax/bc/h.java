// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bc.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bc;

import android.accounts.Account;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import ax.fd.c0;
import ax.lc.a;
import com.google.android.gms.auth.TokenData;

public class h {

    public static final String[] a;
    public static final ComponentName b;
    public static final a c;

    static {
        h.a = tmp;
        ComponentName var1 = new ComponentName("com.google.android.gms", "com.google.android.gms.auth.GetToken");
        h.b = var1;
        a var2 = new a("Auth", var1);
        h.c = var2;
        return;
    }

    public static void a(Context p0, String p1) {
        k.f("Calling this from your main thread can lead to deadlock");
        h.f(p0);
        Bundle var1 = new Bundle();
        h.g(p0, var1);
        e0.c(p0);
        Object var2 = b4.X.q.a();
        boolean var3 = var2.d();
        if (var3) {
            boolean var4 = h.i(p0);
            if (var4) {
                c var5 = new c(p0, b.k, a$d.c, c$a.c);
                f var6 = new f();
                var6.X = p1;
                Object var7 = new Object();
                var7.b = true;
                var7.d = 0;
                new e[1][0] = d.c;
                var7.c = new e[1];
                x8 var8 = new x8(var5, var6);
                var7.a = var8;
                var7.d = 1513;
                i0 var9 = var7.a();
                c0 var10 = var5.b(1, var9);
                Object var11 = h.e(var10, "clear token");
                return;
                String var13 = Log.getStackTraceString(var12);
                new Object[2][0] = "clear token";
                new Object[2][1] = var13;
                h.c.b("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", new Object[2]);
            }
        }
        f var14 = new f(var1, p1);
        Object var15 = h.d(p0, h.b, var14);
        return;
    }

    @Deprecated
    public static String b(Context p0, String p1, String p2) {
        Account var1 = new Account(p1, "com.google");
        Bundle var2 = new Bundle();
        h.h(var1);
        k.f("Calling this from your main thread can lead to deadlock");
        k.e(p2, "Scope cannot be empty or null.");
        h.h(var1);
        h.f(p0);
        Bundle var3 = new Bundle(var2);
        h.g(p0, var3);
        e0.c(p0);
        Object var4 = b4.X.q.a();
        boolean var5 = var4.d();
        if (var5) {
            boolean var6 = h.i(p0);
            if (var6) {
                c var7 = new c(p0, b.k, a$d.c, c$a.c);
                k.e(p2, "Scope cannot be null!");
                Object var8 = new Object();
                var8.b = true;
                var8.d = 0;
                new e[1][0] = d.c;
                var8.c = new e[1];
                h4 var9 = new h4(var7, var1, p2, var3);
                var8.a = var9;
                var8.d = 1512;
                i0 var10 = var8.a();
                c0 var11 = var7.b(1, var10);
                Object var12 = h.e(var11, "token retrieval");
                if (var12 != null) {
                    TokenData var13 = h.c(p0, var12);
                } else {
                    h.c.b("Service call returned null.", new Object[0]);
                    IOException var15 = new IOException("Service unavailable.");
                    throw var15;
                }
                String var16 = Log.getStackTraceString(var14);
                new Object[2][0] = "token retrieval";
                new Object[2][1] = var16;
                h.c.b("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", new Object[2]);
            }
        }
        e var17 = new e(var1, p2, var3, var13);
        Object var18 = h.d(var13, h.b, var17);
        return var18.X;
    }

    public static TokenData c(Context p0, Bundle p1) {
        ClassLoader var1 = TokenData.class.getClassLoader();
        if (var1 != null) {
            p1.setClassLoader(var1);
        }
        Bundle var2 = p1.getBundle("tokenDetails");
        if (var2 == null) {
        } else {
            if (var1 != null) {
                var2.setClassLoader(var1);
            }
            Parcelable var3 = var2.getParcelable("TokenData");
        }
        if (var3 != null) {
            return var3;
        }
        String var4 = p1.getString("Error");
        Parcelable var5 = p1.getParcelable("userRecoveryIntent");
        Parcelable var6 = p1.getParcelable("userRecoveryPendingIntent");
        System.arraycopy(t.a, 0, new int[61], 0, 61);
        if (0 < new int[61].length) {
            switch (new int[61][0]) { /* cases omitted */ }
            throw 0;
            boolean var7 = "AppSuspended".equals(var4);
            if (var7) {
            } else {
                continue;
            }
        }
        StringBuilder var8 = new StringBuilder("[GoogleAuthUtil] error status:");
        switch (15) { /* cases omitted */ }
        var8.append("null");
        var8.append(" with method:getTokenWithDetails");
        String var9 = var8.toString();
        h.c.b(var9, new Object[0]);
        boolean var10 = t.a(9, 15);
        if (!var10) {
            boolean var11 = t.a(19, 15);
            if (!var11) {
                boolean var12 = t.a(23, 15);
                if (!var12) {
                    boolean var13 = t.a(24, 15);
                    if (!var13) {
                        boolean var14 = t.a(14, 15);
                        if (!var14) {
                            boolean var15 = t.a(26, 15);
                            if (!var15) {
                                boolean var16 = t.a(40, 15);
                                if (var16) { break; }
                                boolean var17 = t.a(32, 15);
                                if (var17) { break; }
                                boolean var18 = t.a(33, 15);
                                if (var18) { break; }
                                boolean var19 = t.a(34, 15);
                                if (var19) { break; }
                                boolean var20 = t.a(35, 15);
                                if (var20) { break; }
                                boolean var21 = t.a(36, 15);
                                if (var21) { break; }
                                boolean var22 = t.a(37, 15);
                                if (var22) { break; }
                                boolean var23 = t.a(39, 15);
                                if (var23) { break; }
                                boolean var24 = t.a(31, 15);
                                if (var24) { break; }
                                boolean var25 = t.a(38, 15);
                                if (!var25) { break; }
                                boolean var26 = t.a(5, 15);
                                if (var26) { break; }
                                boolean var27 = t.a(6, 15);
                                if (var27) { break; }
                                boolean var28 = t.a(7, 15);
                                if (var28) { break; }
                                boolean var29 = t.a(58, 15);
                                if (var29) { break; }
                                boolean var30 = t.a(60, 15);
                                if (!var30) { break; }
                                Exception var31 = new Exception(var4);
                                throw var31;
                                e.g(var4);
                                return null;
                            }
                        }
                    }
                }
            }
        }
        e0.c(p0);
        z3 var32 = y3.X.b();
        boolean var33 = var32.a();
        if (var33) {
            if (var6 != null) {
                if (var5 == null) {
                } else {
                    UserRecoverableAuthException var34 = new UserRecoverableAuthException(var5, 2, var4);
                    throw var34;
                }
            }
            Class var35 = f.d.getClass();
            PackageManager var36 = p0.getPackageManager();
            PackageInfo var37 = var36.getPackageInfo("com.google.android.gms", 0);
            int var38 = Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            if (var37.versionCode >= 2147483647) {
                if (var6 == null) {
                    String var39 = h.c.a("Recovery PendingIntent is missing on current Gms version: 2147483647 for method: getTokenWithDetails. It should always be present on or above Gms version 2147483647. This indicates", new Object[0]);
                    int var40 = Log.e(h.c.a, var39);
                }
            }
            if (var5 == null) {
                String var41 = e.b("no recovery Intent found with status=", var4, " for method=getTokenWithDetails. This shouldn't happen");
                String var42 = h.c.a(var41, new Object[0]);
                int var43 = Log.e(h.c.a, var42);
            }
            UserRecoverableAuthException var44 = new UserRecoverableAuthException(var5, 1, var4);
            throw var44;
        }
        UserRecoverableAuthException var45 = new UserRecoverableAuthException(var5, 1, var4);
        throw var45;
    }

    public static Object d(Context p0, ComponentName p1, g p2) {
        b var1 = new b();
        b1 var2 = g.a(p0);
        y0 var3 = new y0(p1);
        c var4 = var2.c(var3, var1, "GoogleAuthUtil", null);
        boolean var5 = var4.k();
        if (var5) {
            IBinder var6 = var1.a();
            Object var7 = p2.a(var6);
            y0 var8 = new y0(p1);
            var2.d(var8, var1);
            return var7;
            int var13 = Log.i("GoogleAuthUtil", var8, var10);
            IOException var14 = new IOException(var8, var10);
            throw var14;
            y0 var15 = new y0(p1);
            var2.d(var15, var1);
            throw var9;
        }
        e.g("Could not bind to service.");
        return null;
        String var17 = var16.getMessage();
        StringBuilder var18 = new StringBuilder("SecurityException while bind to auth service: ");
        var18.append(var17);
        String var19 = var18.toString();
        int var20 = Log.w("GoogleAuthUtil", var19);
        b.p("SecurityException while binding to Auth service.", var16);
        return null;
    }

    public static Object e(c0 p0, String p1) {
        Object var1 = l.a(p0);
        return var1;
        String var3 = e.b("Canceled while waiting for the task of ", p1, " to finish.");
        h.c.b(var3, new Object[0]);
        b.p(var3, var2);
        return null;
        String var5 = e.b("Interrupted while waiting for the task of ", var3, new Object[0]);
        h.c.b(var5, new Object[0]);
        b.p(var5, var4);
        return null;
        Throwable var7 = var6.getCause();
        if (!(var7 instanceof b)) {
            String var8 = e.b("Unable to get a result for ", var5, " due to ExecutionException.");
            h.c.b(var8, new Object[0]);
            b.p(var8, var6);
            return null;
        }
        throw var7;
    }

    public static void f(Context p0) {
        Context var1 = p0.getApplicationContext();
        k.a(var1, 8400000);
        return;
        String var3 = var2.getMessage();
        Exception var4 = new Exception(var3, var2);
        throw var4;
        String var6 = var5.getMessage();
        Intent var7 = new Intent(var5.q);
        UserRecoverableAuthException var8 = new UserRecoverableAuthException(var7, 1, var6);
        throw var8;
    }

    public static void g(Context p0, Bundle p1) {
        ApplicationInfo var1 = p0.getApplicationInfo();
        p1.putString("clientPackageName", var1.packageName);
        String var2 = p1.getString("androidPackageName");
        boolean var3 = TextUtils.isEmpty(var2);
        if (var3) {
            p1.putString("androidPackageName", var1.packageName);
        }
        long var4 = SystemClock.elapsedRealtime();
        p1.putLong("service_connection_start_time_millis", var4, var3);
        return;
    }

    public static void h(Account p0) {
        boolean var1 = TextUtils.isEmpty(p0.name);
        if (!var1) {
            if (0 < 3) {
                boolean var2 = h.a[0].equals(p0.type);
                if (var2) {
                    return;
                }
                continue;
            }
            g.l("Account type not supported");
            return;
        }
        g.l("Account name cannot be empty!");
        return;
    }

    public static boolean i(Context p0) {
        int var1 = f.d.b(p0, 17895000);
        if (var1 != 0) {
        } else {
            Object var2 = b4.X.q.a();
            x3 var3 = var2.a();
            q1 var4 = var3.k();
            ApplicationInfo var5 = p0.getApplicationInfo();
            Iterator var6 = var4.iterator();
            boolean var7 = var6.hasNext();
            if (!var7) { break; }
            Object var8 = var6.next();
            boolean var9 = var8.equals(var5.packageName);
            if (!var9) { continue; }
        }
        return false;
        return true;
    }
}
