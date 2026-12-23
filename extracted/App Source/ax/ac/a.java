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
        Object var1 = new Object();
        this.d = var1;
        k.g(p0);
        Context var2 = p0.getApplicationContext();
        if (var2 != null) {
        }
        this.f = var2;
        this.c = false;
        this.g = -1L;
        return;
    }

    public static a$a a(Context p0) {
        a var1 = new a(p0);
        long var2 = SystemClock.elapsedRealtime();
        var1.c();
        a$a var3 = var1.e();
        long var4 = SystemClock.elapsedRealtime();
        a.d(var3, (var4 - var2), r5, 0);
        var1.b();
        return var3;
        a.d(null, -1L, var3, var5);
        throw var5;
        var1.b();
        throw var6;
    }

    public static void d(a$a p0, long p1, Throwable p2) {
        double var1 = Math.random();
        if (r4 <= 0) {
            HashMap var2 = new HashMap();
            Object var3 = var2.put("app_context", "1");
            if (p0 != null) {
                if (1 != p0.b) {
                }
                Object var4 = var2.put("limit_ad_tracking", "0");
                if (p0.a != null) {
                    int var5 = p0.a.length();
                    String var6 = Integer.toString(var5);
                    Object var7 = var2.put("ad_id_size", var6);
                }
            }
            if (p2 != null) {
                Class var8 = p2.getClass();
                String var9 = var8.getName();
                Object var10 = var2.put("error", var9);
            }
            Object var11 = var2.put("tag", "AdvertisingIdClient");
            String var12 = Long.toString(p1, r7);
            Object var13 = var2.put("time_spent", var12);
            b var14 = new b(var2);
            var14.start();
        }
        return;
    }

    public final void b() {
        k.f("Calling this from your main thread can lead to deadlock");
        if (this.f != null) {
            if (this.a == null) {
            } else {
                if (this.c) {
                    a var1 = a.a();
                    var1.b(this.f, this.a);
                    int var3 = Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", var2);
                }
                this.c = false;
                this.b = null;
                this.a = null;
                return;
            }
        }
        return;
        throw var4;
    }

    public final void c() {
        k.f("Calling this from your main thread can lead to deadlock");
        if (this.c) {
            this.b();
        } else {
            PackageManager var2 = this.f.getPackageManager();
            PackageInfo var3 = var2.getPackageInfo("com.android.vending", 0);
            int var4 = g.b.b(this.f, 12451000);
            if (var4 != 0) {
                if (var4 == 2) {
                } else {
                    IOException var5 = new IOException("Google Play services not available");
                    throw var5;
                }
            }
            b var6 = new b();
            Intent var7 = new Intent("com.google.android.gms.ads.identifier.service.START");
            Intent var8 = var7.setPackage("com.google.android.gms");
            a var9 = a.a();
            Class var10 = this.f.getClass();
            String var11 = var10.getName();
            boolean var12 = var9.c(this.f, var11, var7, var6, 1, null);
            if (var12) {
                this.a = var6;
                IBinder var13 = var6.b();
                IInterface var14 = var13.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                if ((var14 instanceof e)) {
                } else {
                    a var15 = new a(var13);
                }
                this.b = var15;
                this.c = true;
                return;
                IOException var17 = new IOException(var16);
                throw var17;
                IOException var18 = new IOException("Interrupted exception");
                throw var18;
            }
            IOException var19 = new IOException("Connection failure");
            throw var19;
            IOException var21 = new IOException(var20);
            throw var21;
            Exception var22 = new Exception();
            throw var22;
        }
        throw var1;
    }

    public final a$a e() {
        k.f("Calling this from your main thread can lead to deadlock");
        if (!this.c) {
            if (this.e != null) {
                if (this.e.Z) {
                    this.c();
                    if (this.c) {
                    } else {
                        IOException var1 = new IOException("AdvertisingIdClient cannot reconnect.");
                        throw var1;
                        IOException var4 = new IOException("AdvertisingIdClient cannot reconnect.", var3);
                        throw var4;
                        IOException var6 = new IOException("AdvertisingIdClient is not connected.");
                        throw var6;
                        throw var5;
                    }
                }
            }
        }
        k.g(this.a);
        k.g(this.b);
        String var7 = this.b.d();
        boolean var8 = this.b.c();
        a$a var9 = new a$a(var7, var8);
        this.f();
        return var9;
        int var11 = Log.i("AdvertisingIdClient", "GMS remote exception ", var10);
        IOException var12 = new IOException("Remote exception");
        throw var12;
        throw var2;
    }

    public final void f() {
        if (this.e != null) {
            this.e.Y.countDown();
            this.e.join();
        } else {
            if (r5 > 0) {
                c var2 = new c(this, this.g, r2);
                this.e = var2;
            }
            return;
        }
        throw var1;
    }

    public final void finalize() {
        this.b();
        super.finalize();
        return;
    }
}
