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
        new ComponentName("com.google.android.gms", "com.google.android.gms.auth.GetToken");
        h.b = new ComponentName("com.google.android.gms", "com.google.android.gms.auth.GetToken");
        new a("Auth", void);
        h.c = new a("Auth", void);
        return;
    }

    public static void a(Context p0, String p1) {
        k.f("Calling this from your main thread can lead to deadlock");
        h.f(p0);
        new Bundle();
        h.g(p0, new Bundle());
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
        new c(p0, b.k, a$d.c, c$a.c);
        new f();
        new f().X = p1;
        new Object();
        new Object().b = 1;
        new Object().d = 0;
        array[idx] = d.c;
        new Object().c = new e[1];
        new x8(new c(p0, b.k, a$d.c, c$a.c), new f());
        new Object().a = new x8(new c(p0, b.k, a$d.c, c$a.c), new f());
        new Object().d = 1513;
        i0 var26 = new Object().a();
        c0 var27 = new c(p0, b.k, a$d.c, c$a.c).b(1, var26);
        Object var28 = h.e(var27, "clear token");
        return;
        String var30 = Log.getStackTraceString(var27);
        array[idx] = "clear token";
        array[idx] = var30;
        h.c.b("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", new Object[2]);
        new f(new Bundle(), p1);
        Object var35 = h.d(p0, h.b, new f(new Bundle(), p1));
        return;
    }

    @Deprecated
    public static String b(Context p0, String p1, String p2) {
        new Account(p1, "com.google");
        new Bundle();
        h.h(new Account(p1, "com.google"));
        k.f("Calling this from your main thread can lead to deadlock");
        k.e(p2, "Scope cannot be empty or null.");
        h.h(new Account(p1, "com.google"));
        h.f(p0);
        new Bundle(new Bundle());
        h.g(p0, new Bundle(new Bundle()));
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
        new c(p0, b.k, a$d.c, c$a.c);
        k.e(p2, "Scope cannot be null!");
        new Object();
        new Object().b = 1;
        new Object().d = 0;
        array[idx] = d.c;
        new Object().c = new e[1];
        new h4(new c(p0, b.k, a$d.c, c$a.c), new Account(p1, "com.google"), p2, new Bundle(new Bundle()));
        new Object().a = new h4(new c(p0, b.k, a$d.c, c$a.c), new Account(p1, "com.google"), p2, new Bundle(new Bundle()));
        new Object().d = 1512;
        i0 var30 = new Object().a();
        c0 var31 = new c(p0, b.k, a$d.c, c$a.c).b(1, var30);
        Object var32 = h.e(var31, "token retrieval");
        if (var32 == null || var32 == 0) {
            // jump to target [offset 9]
        }
        TokenData var36 = h.c(p0, var32);
        h.c.b("Service call returned null.", new Object[0]);
        new IOException("Service unavailable.");
        throw new IOException("Service unavailable.");
        String var40 = Log.getStackTraceString(new IOException("Service unavailable."));
        array[idx] = "token retrieval";
        array[idx] = var40;
        h.c.b("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", new Object[2]);
        new e(new Account(p1, "com.google"), p2, new Bundle(new Bundle()), var36);
        Object var45 = h.d(var36, h.b, new e(new Account(p1, "com.google"), p2, new Bundle(new Bundle()), var36));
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
        new StringBuilder("[GoogleAuthUtil] error status:");
        StringBuilder var32 = new StringBuilder("[GoogleAuthUtil] error status:").append("CLIENT_LOGIN_DISABLED");
        StringBuilder var33 = new StringBuilder("[GoogleAuthUtil] error status:").append(" with method:getTokenWithDetails");
        String var34 = new StringBuilder("[GoogleAuthUtil] error status:").toString();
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
        new Exception(var19);
        // ... (58 additional opcodes)
    }

    public static Object d(Context p0, ComponentName p1, g p2) {
        new b();
        b1 var2 = g.a(p0);
        new y0(p1);
        c var4 = var2.c(new y0(p1), new b(), "GoogleAuthUtil", 0);
        boolean var5 = var4.k();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 44]
        }
        IBinder var9 = new b().a();
        Object var10 = p2.a(var9);
        new y0(p1);
        var2.d(new y0(p1), new b());
        return var10;
        int var14 = Log.i("GoogleAuthUtil", new y0(p1), var10);
        new IOException(new y0(p1), var10);
        throw new IOException(new y0(p1), var10);
        new y0(p1);
        var2.d(new y0(p1), new b());
        throw var10;
        e.g("Could not bind to service.");
        return var9;
        String var22 = "Could not bind to service.".getMessage();
        new StringBuilder("SecurityException while bind to auth service: ");
        StringBuilder var24 = new StringBuilder("SecurityException while bind to auth service: ").append(var22);
        String var25 = new StringBuilder("SecurityException while bind to auth service: ").toString();
        int var26 = Log.w(new IOException(new y0(p1), var10), var25);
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
        new Exception(var4, var1);
        throw new Exception(var4, var1);
        String var7 = var1.getMessage();
        new Intent(var1.q);
        new UserRecoverableAuthException(new Intent(var1.q), 1, var7);
        throw new UserRecoverableAuthException(new Intent(var1.q), 1, var7);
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
        boolean var8 = h.a[idx].equals(p0.type);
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
