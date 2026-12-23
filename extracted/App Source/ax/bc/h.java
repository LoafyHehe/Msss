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
        ComponentName var2 = new ComponentName("com.google.android.gms", "com.google.android.gms.auth.GetToken");
        h.b = var2;
        a var4 = new a("Auth", var2);
        h.c = var4;
        return;
    }

    public static void a(Context p0, String p1) {
        k.f("Calling this from your main thread can lead to deadlock");
        h.f(p0);
        Bundle var3 = new Bundle();
        h.g(p0, var3);
        e0.c(p0);
        Object var6 = b4.X.q.a();
        boolean var7 = var6.d();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 89]
        }
        boolean var11 = h.i(p0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 83]
        }
        c var15 = new c(p0, b.k, a$d.c, c$a.c);
        f var16 = new f();
        var16.X = p1;
        Object var18 = new Object();
        var18.b = 1;
        var18.d = 0;
        new e[1][0] = d.c;
        var18.c = new e[1];
        x8 var23 = new x8(var15, var16);
        var18.a = var23;
        var18.d = 1513;
        i0 var26 = var18.a();
        c0 var27 = var15.b(1, var26);
        Object var28 = h.e(var27, "clear token");
        return;
        String var30 = Log.getStackTraceString(var27);
        new Object[2][0] = "clear token";
        new Object[2][1] = var30;
        h.c.b("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", new Object[2]);
        f var34 = new f(var3, p1);
        Object var35 = h.d(p0, h.b, var34);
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
        Bundle var8 = new Bundle(var2);
        h.g(p0, var8);
        e0.c(p0);
        Object var11 = b4.X.q.a();
        boolean var12 = var11.d();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 110]
        }
        boolean var16 = h.i(p0);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 104]
        }
        c var20 = new c(p0, b.k, a$d.c, c$a.c);
        k.e(p2, "Scope cannot be null!");
        Object var22 = new Object();
        var22.b = 1;
        var22.d = 0;
        new e[1][0] = d.c;
        var22.c = new e[1];
        h4 var27 = new h4(var20, var1, p2, var8);
        var22.a = var27;
        var22.d = 1512;
        i0 var30 = var22.a();
        c0 var31 = var20.b(1, var30);
        Object var32 = h.e(var31, "token retrieval");
        if (var32 == null || var32 == 0) {
            // jump to target [offset 9]
        }
        TokenData var36 = h.c(p0, var32);
        h.c.b("Service call returned null.", new Object[0]);
        IOException var38 = new IOException("Service unavailable.");
        throw var38;
        String var40 = Log.getStackTraceString(var38);
        new Object[2][0] = "token retrieval";
        new Object[2][1] = var40;
        h.c.b("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", new Object[2]);
        e var44 = new e(var1, p2, var8, var36);
        Object var45 = h.d(var36, h.b, var44);
        return var45.X;
    }

    public static TokenData c(Context p0, Bundle p1) {
        ClassLoader var1 = TokenData.class.getClassLoader();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        p1.setClassLoader(var1);
        Bundle var6 = p1.getBundle("tokenDetails");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        var6.setClassLoader(0);
        Parcelable var14 = var6.getParcelable("TokenData");
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        return var14;
        String var19 = p1.getString("Error");
        Parcelable var20 = p1.getParcelable("userRecoveryIntent");
        Parcelable var21 = p1.getParcelable("userRecoveryPendingIntent");
        System.arraycopy(t.a, 0, new int[61], 0, 61);
        if (0 >= 61) {
            // jump to target [offset 230]
        }
        throw 0;
        boolean var27 = "ClientLoginDisabled".equals(var19);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 3]
        }
        StringBuilder var31 = new StringBuilder("[GoogleAuthUtil] error status:");
        StringBuilder var32 = var31.append("CLIENT_LOGIN_DISABLED");
        StringBuilder var33 = var31.append(" with method:getTokenWithDetails");
        String var34 = var31.toString();
        h.c.b(var34, new Object[0]);
        boolean var36 = t.a(9, 15);
        if (var36 != null && var36 != 0) {
            // jump to target [offset 171]
        }
        boolean var40 = t.a(19, 15);
        if (var40 != null && var40 != 0) {
            // jump to target [offset 163]
        }
        boolean var44 = t.a(23, 15);
        if (var44 != null && var44 != 0) {
            // jump to target [offset 155]
        }
        boolean var48 = t.a(24, 15);
        if (var48 != null && var48 != 0) {
            // jump to target [offset 147]
        }
        boolean var52 = t.a(14, 15);
        if (var52 != null && var52 != 0) {
            // jump to target [offset 139]
        }
        boolean var56 = t.a(26, 15);
        if (var56 != null && var56 != 0) {
            // jump to target [offset 131]
        }
        boolean var60 = t.a(40, 15);
        if (var60 != null && var60 != 0) {
            // jump to target [offset 123]
        }
        boolean var64 = t.a(32, 15);
        if (var64 != null && var64 != 0) {
            // jump to target [offset 115]
        }
        boolean var68 = t.a(33, 15);
        if (var68 != null && var68 != 0) {
            // jump to target [offset 107]
        }
        boolean var72 = t.a(34, 15);
        if (var72 != null && var72 != 0) {
            // jump to target [offset 99]
        }
        boolean var76 = t.a(35, 15);
        if (var76 != null && var76 != 0) {
            // jump to target [offset 91]
        }
        boolean var80 = t.a(36, 15);
        if (var80 != null && var80 != 0) {
            // jump to target [offset 83]
        }
        boolean var84 = t.a(37, 15);
        if (var84 != null && var84 != 0) {
            // jump to target [offset 75]
        }
        boolean var88 = t.a(39, 15);
        if (var88 != null && var88 != 0) {
            // jump to target [offset 67]
        }
        boolean var92 = t.a(31, 15);
        if (var92 != null && var92 != 0) {
            // jump to target [offset 59]
        }
        boolean var96 = t.a(38, 15);
        if (var96 == null || var96 == 0) {
            // jump to target [offset 3]
        }
        boolean var100 = t.a(5, 15);
        if (var100 != null && var100 != 0) {
            // jump to target [offset 39]
        }
        boolean var104 = t.a(6, 15);
        if (var104 != null && var104 != 0) {
            // jump to target [offset 32]
        }
        boolean var108 = t.a(7, 15);
        if (var108 != null && var108 != 0) {
            // jump to target [offset 25]
        }
        boolean var112 = t.a(58, 15);
        if (var112 != null && var112 != 0) {
            // jump to target [offset 17]
        }
        boolean var116 = t.a(60, 15);
        if (var116 == null || var116 == 0) {
            // jump to target [offset 3]
        }
        Exception var120 = new Exception(var19);
        // ... (58 additional opcodes)
    }

    public static Object d(Context p0, ComponentName p1, g p2) {
        b var1 = new b();
        b1 var2 = g.a(p0);
        y0 var3 = new y0(p1);
        c var4 = var2.c(var3, var1, "GoogleAuthUtil", 0);
        boolean var5 = var4.k();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 44]
        }
        IBinder var9 = var1.a();
        Object var10 = p2.a(var9);
        y0 var11 = new y0(p1);
        var2.d(var11, var1);
        return var10;
        int var14 = Log.i("GoogleAuthUtil", var11, var10);
        IOException var15 = new IOException(var11, var10);
        throw var15;
        y0 var17 = new y0(p1);
        var2.d(var17, var1);
        throw var10;
        e.g("Could not bind to service.");
        return var9;
        String var22 = "Could not bind to service.".getMessage();
        StringBuilder var23 = new StringBuilder("SecurityException while bind to auth service: ");
        StringBuilder var24 = var23.append(var22);
        String var25 = var23.toString();
        int var26 = Log.w(var15, var25);
        b.p("SecurityException while binding to Auth service.", "Could not bind to service.");
        return var9;
    }

    public static Object e(c0 p0, String p1) {
        Object var1 = l.a(p0);
        return var1;
        String var3 = e.b("Canceled while waiting for the task of ", p1, " to finish.");
        h.c.b(var3, new Object[0]);
        b.p(var3, var1);
        return 0;
        String var7 = e.b("Interrupted while waiting for the task of ", var3, new Object[0]);
        h.c.b(var7, new Object[0]);
        b.p(var7, var1);
        return 0;
        Throwable var11 = var1.getCause();
        if ((var11 instanceof b) != null && (var11 instanceof b) != 0) {
            // jump to target [offset 19]
        }
        String var15 = e.b("Unable to get a result for ", var7, " due to ExecutionException.");
        h.c.b(var15, new Object[0]);
        b.p(var15, var1);
        return 0;
        throw new Object[0];
    }

    public static void f(Context p0) {
        Context var1 = p0.getApplicationContext();
        k.a(var1, 8400000);
        return;
        String var4 = var1.getMessage();
        Exception var5 = new Exception(var4, var1);
        throw var5;
        String var7 = var1.getMessage();
        Intent var8 = new Intent(var1.q);
        UserRecoverableAuthException var9 = new UserRecoverableAuthException(var8, 1, var7);
        throw var9;
    }

    public static void g(Context p0, Bundle p1) {
        ApplicationInfo var1 = p0.getApplicationInfo();
        p1.putString("clientPackageName", var1.packageName);
        String var3 = p1.getString("androidPackageName");
        boolean var4 = TextUtils.isEmpty(var3);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        p1.putString("androidPackageName", var1.packageName);
        long var9 = SystemClock.elapsedRealtime();
        p1.putLong("service_connection_start_time_millis", var9, var4);
        return;
    }

    public static void h(Account p0) {
        boolean var1 = TextUtils.isEmpty(p0.name);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 28]
        }
        if (0 >= 3) {
            // jump to target [offset 18]
        }
        boolean var8 = h.a[0].equals(p0.type);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        return;
        g.l("Account type not supported");
        return;
        g.l("Account name cannot be empty!");
        return;
    }

    public static boolean i(Context p0) {
        int var1 = f.d.b(p0, 17895000);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        Object var5 = b4.X.q.a();
        x3 var6 = var5.a();
        q1 var7 = var6.k();
        ApplicationInfo var8 = p0.getApplicationInfo();
        Iterator var9 = var7.iterator();
        boolean var10 = var9.hasNext();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 16]
        }
        Object var14 = var9.next();
        boolean var15 = var14.equals(var8.packageName);
        if (var15 == null || var15 == 0) {
            // jump to target [offset -16]
        }
        return 0;
        return 1;
    }
}
