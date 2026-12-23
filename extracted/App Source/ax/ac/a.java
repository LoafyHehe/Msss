// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ac.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ac;

import android.content.Context;
import ax.fc.b;
import ax.rc.e;

public final class a {

    public b a;
    public e b;
    public boolean c;
    public final Object d;
    public c e;
    public final Context f;
    public final long g;

    public a(Context p0) {
        super();
        Object var2 = new Object();
        this.d = var2;
        k.g(p0);
        Context var5 = p0.getApplicationContext();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        this.f = var5;
        this.c = 0;
        this.g = -1L;
        return;
    }

    public static a$a a(Context p0) {
        a var1 = new a(p0);
        long var2 = SystemClock.elapsedRealtime();
        var1.c();
        a$a var4 = var1.e();
        long var5 = SystemClock.elapsedRealtime();
        a.d(var4, var5, r5, 0);
        var1.b();
        return var4;
        a.d(0, -1L, var4, var2);
        throw var2;
        var1.b();
        throw 0;
    }

    public static void d(a$a p0, long p1, Throwable p2) {
        double var1 = Math.random();
        if (r4 > 0) {
            // jump to target [offset 84]
        }
        HashMap var5 = new HashMap();
        Object var6 = var5.put("app_context", "1");
        if (p0 == null || p0 == 0) {
            // jump to target [offset 31]
        }
        if (1 == p0.b) {
            // jump to target [offset 4]
        }
        Object var13 = var5.put("limit_ad_tracking", "0");
        if (p0.a == null || p0.a == 0) {
            // jump to target [offset 15]
        }
        int var17 = p0.a.length();
        String var18 = Integer.toString(var17);
        Object var19 = var5.put("ad_id_size", var18);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 15]
        }
        Class var23 = p2.getClass();
        String var24 = var23.getName();
        Object var25 = var5.put("error", var24);
        Object var26 = var5.put("tag", "AdvertisingIdClient");
        String var27 = Long.toString(p1, r7);
        Object var28 = var5.put("time_spent", var27);
        b var29 = new b(var5);
        var29.start();
        return;
    }

    public final void b() {
        k.f("Calling this from your main thread can lead to deadlock");
        if (this.f == null || this.f == 0) {
            // jump to target [offset 43]
        }
        if (this.a != null && this.a != 0) {
            // jump to target [offset 3]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 22]
        }
        a var11 = a.a();
        var11.b(this.f, this.a);
        int var13 = Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", var11);
        this.c = 0;
        this.b = 0;
        this.a = 0;
        return;
        return;
        throw 0;
    }

    public final void c() {
        k.f("Calling this from your main thread can lead to deadlock");
        if (this.c == null || this.c == 0) {
            // jump to target [offset 9]
        }
        this.b();
        PackageManager var6 = this.f.getPackageManager();
        PackageInfo var7 = var6.getPackageInfo("com.android.vending", 0);
        int var8 = g.b.b(this.f, 12451000);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 14]
        }
        if (var8 != 2) {
            // jump to target [offset 3]
        }
        IOException var15 = new IOException("Google Play services not available");
        throw var15;
        b var17 = new b();
        Intent var18 = new Intent("com.google.android.gms.ads.identifier.service.START");
        Intent var19 = var18.setPackage("com.google.android.gms");
        a var20 = a.a();
        Class var21 = this.f.getClass();
        String var22 = var21.getName();
        boolean var23 = var20.c(this.f, var22, var18, var17, 1, 0);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 49]
        }
        this.a = var17;
        IBinder var28 = var17.b();
        IInterface var29 = var28.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        if ((var29 instanceof e) == null || (var29 instanceof e) == 0) {
            // jump to target [offset 5]
        }
        a var33 = new a(var28);
        this.b = var33;
        this.c = 1;
        return;
        IOException var37 = new IOException(var28);
        throw var37;
        IOException var39 = new IOException("Interrupted exception");
        throw var39;
        IOException var41 = new IOException("Connection failure");
        throw var41;
        IOException var43 = new IOException(var41);
        throw var43;
        Exception var45 = new Exception();
        throw var45;
        throw var45;
    }

    public final a$a e() {
        k.f("Calling this from your main thread can lead to deadlock");
        if (this.c != null && this.c != 0) {
            // jump to target [offset 53]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 36]
        }
        if (this.e.Z == null || this.e.Z == 0) {
            // jump to target [offset 32]
        }
        this.c();
        if (this.c == null || this.c == 0) {
            // jump to target [offset 3]
        }
        IOException var15 = new IOException("AdvertisingIdClient cannot reconnect.");
        throw var15;
        IOException var17 = new IOException("AdvertisingIdClient cannot reconnect.", var15);
        throw var17;
        IOException var19 = new IOException("AdvertisingIdClient is not connected.");
        throw var19;
        throw var19;
        k.g(this.a);
        k.g(this.b);
        String var24 = this.b.d();
        boolean var25 = this.b.c();
        a$a var26 = new a$a(var24, var25);
        this.f();
        return var26;
        int var29 = Log.i("AdvertisingIdClient", "GMS remote exception ", var26);
        IOException var30 = new IOException("Remote exception");
        throw var30;
        throw var30;
    }

    public final void f() {
        if (this.e == null || this.e == 0) {
            // jump to target [offset 15]
        }
        this.e.Y.countDown();
        this.e.join();
        if (r5 <= 0) {
            // jump to target [offset 9]
        }
        c var9 = new c(this, this.g, r2);
        this.e = var9;
        return;
        throw this.g;
    }

    public final void finalize() {
        this.b();
        super.finalize();
        return;
    }
}
