// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.d3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.Context;
import ax.a0.c;
import ax.nc.c;
import ax.xc.r1;
import java.util.concurrent.atomic.AtomicInteger;

public final class d3 implements h4 {

    public static d3 N0;
    public k7 A0;
    public b0 B0;
    public l1 C0;
    public g6 D0;
    public boolean E0;
    public Boolean F0;
    public long G0;
    public Boolean H0;
    public boolean I0;
    public int J0;
    public int K0;
    public final AtomicInteger L0;
    public final long M0;
    public final boolean X;
    public final c Y;
    public final l Z;
    public final k2 n0;
    public final w1 o0;
    public final z2 p0;
    public final Context q;
    public final x7 q0;
    public final j9 r0;
    public final p1 s0;
    public final c t0;
    public final q6 u0;
    public final z5 v0;
    public final v0 w0;
    public final e6 x0;
    public final String y0;
    public o1 z0;

    public d3(r4 p0) {
        super();
        this.E0 = 0;
        AtomicInteger var3 = new AtomicInteger(0);
        this.L0 = var3;
        c var5 = new c(2);
        this.Y = var5;
        r0.q0 = var5;
        this.q = p0.a;
        this.X = p0.e;
        this.H0 = p0.b;
        this.y0 = p0.g;
        this.I0 = 1;
        if (r7.g != null && r7.g != 0) {
            // jump to target [offset 71]
        }
        if (r7.g != null && r7.g != 0) {
            // jump to target [offset 60]
        }
        Context var19 = p0.a.getApplicationContext();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        if (r7.g == null || r7.g == 0) {
            // jump to target [offset 9]
        }
        if (r7.g.a == p0.a) {
            // jump to target [offset 37]
        }
        if (r7.g == null || r7.g == 0) {
            // jump to target [offset 11]
        }
        y6.d();
        t7.c();
        d7.d();
        q7 var35 = new q7(p0.a);
        u var36 = v.a(var35);
        w6 var37 = new w6(p0.a, var36);
        r7.g = var37;
        int var39 = r7.h.incrementAndGet();
        throw p0;
        throw p0;
        this.t0 = c.a;
        if (p0.f == null || p0.f == 0) {
            // jump to target [offset 7]
        }
        long var46 = p0.f.longValue();
        long var47 = System.currentTimeMillis();
        this.M0 = var47;
        f4 var49 = new f4(this);
        var49.Z = j.X;
        this.Z = var49;
        k2 var52 = new k2(this);
        var52.l();
        this.n0 = var52;
        w1 var55 = new w1(this);
        var55.l();
        this.o0 = var55;
        j9 var58 = new j9(this);
        var58.l();
        this.r0 = var58;
        q4 var61 = new q4(p0, this);
        p1 var62 = new p1(var61);
        this.s0 = var62;
        v0 var64 = new v0(this);
        this.w0 = var64;
        q6 var66 = new q6(this);
        var66.k();
        this.u0 = var66;
        z5 var69 = new z5(this);
        var69.k();
        this.v0 = var69;
        x7 var72 = new x7(this);
        var72.k();
        this.q0 = var72;
        f4 var75 = new f4(this);
        var75.q.J0 = var75.q.J0;
        var75.l();
        this.x0 = var75;
        z2 var79 = new z2(this);
        var79.l();
        this.p0 = var79;
        if (p0.d == null || p0.d == 0) {
            // jump to target [offset 11]
        }
        if (r10 == null || r10 == 0) {
            // jump to target [offset 3]
        }
        Context var88 = p0.a.getApplicationContext();
        if ((var88 instanceof Application) == null || (var88 instanceof Application) == 0) {
            // jump to target [offset 69]
        }
        d3.l(var69);
        Context var93 = var69.q.q.getApplicationContext();
        if ((var93 instanceof Application) == null || (var93 instanceof Application) == 0) {
            // jump to target [offset 62]
        }
        Context var97 = var69.q.q.getApplicationContext();
        if (var69.Y != null && var69.Y != 0) {
            // jump to target [offset 9]
        }
        p5 var101 = new p5(var69);
        var69.Y = var101;
        if (0 == null || 0 == 0) {
            // jump to target [offset 37]
        }
        var97.unregisterActivityLifecycleCallbacks(var101);
        var97.registerActivityLifecycleCallbacks(var69.Y);
        d3.m(var69.q.o0);
        var69.q.o0.w0.a("Registered activity lifecycle callback");
        d3.m(var101);
        var101.r0.a("Application context is not an Application");
        a3 var112 = new a3(this, p0, 0);
        var79.r(var112);
        return;
    }

    public static final void j(x0 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        return;
        d.u("Component not created");
        return;
    }

    public static final void k(f4 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        return;
        d.u("Component not created");
        return;
    }

    public static final void l(d1 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 25]
        }
        if (p0.X == null || p0.X == 0) {
            // jump to target [offset 3]
        }
        return;
        Class var8 = p0.getClass();
        String var9 = String.valueOf(var8);
        String var10 = "Component not initialized: ".concat(var9);
        d.u(var10);
        return;
        d.u("Component not created");
        return;
    }

    public static final void m(g4 p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 25]
        }
        if (p0.X == null || p0.X == 0) {
            // jump to target [offset 3]
        }
        return;
        Class var8 = p0.getClass();
        String var9 = String.valueOf(var8);
        String var10 = "Component not initialized: ".concat(var9);
        d.u(var10);
        return;
        d.u("Component not created");
        return;
    }

    public static d3 r(Context p0, r1 p1, Long p2) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 17]
        }
        r1 var4 = new r1(p1.q, r2, p1.X, r4, p1.Y, p1.Z, 0);
        k.g(p0);
        Context var6 = p0.getApplicationContext();
        k.g(var6);
        if (d3.N0 != null && d3.N0 != 0) {
            // jump to target [offset 29]
        }
        if (d3.N0 != null && d3.N0 != 0) {
            // jump to target [offset 18]
        }
        r4 var14 = new r4(p0, var4, p2);
        d3 var15 = new d3(var14);
        d3.N0 = var15;
        throw var14;
        if (var4 == null || var4 == 0) {
            // jump to target [offset 33]
        }
        if (var4.Z == null || var4.Z == 0) {
            // jump to target [offset 29]
        }
        boolean var24 = var4.Z.containsKey("dataCollectionDefaultEnabled");
        if (var24 == null || var24 == 0) {
            // jump to target [offset 21]
        }
        k.g(d3.N0);
        boolean var29 = var4.Z.getBoolean("dataCollectionDefaultEnabled");
        Boolean var30 = Boolean.valueOf(var29);
        d3.N0.H0 = var30;
        k.g(d3.N0);
        return d3.N0;
    }

    public final boolean a() {
        int var1 = this.e();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final w1 b() {
        d3.m(this.o0);
        return this.o0;
    }

    public final z2 c() {
        d3.m(this.p0);
        return this.p0;
    }

    public final c d() {
        return this.Y;
    }

    public final int e() {
        d3.m(this.p0);
        this.p0.i();
        boolean var3 = this.Z.v();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 100]
        }
        d3.m(this.p0);
        this.p0.i();
        if (this.I0 == null || this.I0 == 0) {
            // jump to target [offset 87]
        }
        d3.k(this.n0);
        this.n0.i();
        SharedPreferences var14 = this.n0.m();
        boolean var15 = var14.contains("measurement_enabled");
        if (var15 == null || var15 == 0) {
            // jump to target [offset 15]
        }
        SharedPreferences var19 = this.n0.m();
        boolean var20 = var19.getBoolean("measurement_enabled", 1);
        Boolean var21 = Boolean.valueOf(var20);
        if (0 == null || 0 == 0) {
            // jump to target [offset 11]
        }
        boolean var25 = 0.booleanValue();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 3]
        }
        return 3;
        Boolean var30 = this.Z.u("firebase_analytics_collection_enabled");
        if (var30 == null || var30 == 0) {
            // jump to target [offset 11]
        }
        boolean var34 = var30.booleanValue();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 3]
        }
        return 4;
        if (this.H0 == null || this.H0 == 0) {
            // jump to target [offset 13]
        }
        boolean var42 = this.H0.booleanValue();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 3]
        }
        return 7;
        return 0;
        return 8;
        return 1;
    }

    public final Context f() {
        return this.q;
    }

    public final c g() {
        return this.t0;
    }

    public final boolean h() {
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 147]
        }
        d3.m(this.p0);
        this.p0.i();
        if (this.F0 == null || this.F0 == 0) {
            // jump to target [offset 36]
        }
        if (r7 == null || r7 == 0) {
            // jump to target [offset 28]
        }
        boolean var12 = this.F0.booleanValue();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 112]
        }
        Class var16 = this.t0.getClass();
        long var17 = SystemClock.elapsedRealtime();
        long var18 = Math.abs(var17, r4);
        if (var12 <= 0) {
            // jump to target [offset 92]
        }
        Class var22 = this.t0.getClass();
        long var23 = SystemClock.elapsedRealtime();
        this.G0 = var23;
        d3.k(this.r0);
        boolean var26 = this.r0.H("android.permission.INTERNET");
        if (var26 == null || var26 == 0) {
            // jump to target [offset 44]
        }
        boolean var30 = this.r0.H("android.permission.ACCESS_NETWORK_STATE");
        if (var30 == null || var30 == 0) {
            // jump to target [offset 36]
        }
        b var34 = c.a(this.q);
        boolean var35 = var34.c();
        if (var35 != null && var35 != 0) {
            // jump to target [offset 22]
        }
        boolean var39 = this.Z.l();
        if (var39 != null && var39 != 0) {
            // jump to target [offset 14]
        }
        boolean var43 = j9.a0(this.q);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 9]
        }
        boolean var47 = j9.B(this.q);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 3]
        }
        Boolean var51 = Boolean.valueOf(1);
        this.F0 = var51;
        if (1 == null || 1 == 0) {
            // jump to target [offset 20]
        }
        l1 var56 = this.q();
        String var57 = var56.p();
        boolean var58 = this.r0.m(var57);
        Boolean var59 = Boolean.valueOf(var58);
        this.F0 = var59;
        boolean var61 = this.F0.booleanValue();
        return var61;
        d.u("AppMeasurement is not initialized");
        return var57;
    }

    public final void i(int p0, Throwable p1, byte[] p2) {
        if (p0 == 200) {
            // jump to target [offset 16]
        }
        if (p0 == 204) {
            // jump to target [offset 12]
        }
        if (p0 != 304) {
            // jump to target [offset 5]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset -3]
        }
        d3.k(this.n0);
        this.n0.C0.b(1);
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 5]
        }
        if (this.n0.C0 != null && this.n0.C0 != 0) {
            // jump to target [offset 5]
        }
        String var21 = new String(this.o0);
        JSONObject var22 = new JSONObject(var21);
        String var23 = var22.optString("deeplink", "");
        boolean var24 = TextUtils.isEmpty(var23);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 17]
        }
        d3.m(this.o0);
        this.o0.v0.a("Deferred Deep Link is empty.");
        return;
        String var31 = this.o0.optString("gclid", "");
        String var32 = this.o0.optString("gbraid", "");
        String var33 = this.o0.optString("gad_source", "");
        double var34 = this.o0.optDouble("timestamp", 0L, r14);
        Bundle var35 = new Bundle();
        d3.k(this.r0);
        boolean var37 = TextUtils.isEmpty(this.o0.v0);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 6]
        }
        PackageManager var41 = this.r0.q.q.getPackageManager();
        Uri var42 = Uri.parse(this.o0.v0);
        Intent var43 = new Intent("android.intent.action.VIEW", var42);
        List var44 = var41.queryIntentActivities(var43, 0);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 143]
        }
        boolean var48 = var44.isEmpty();
        if (var48 != null && var48 != 0) {
            // jump to target [offset 137]
        }
        boolean var52 = TextUtils.isEmpty(var32);
        if (var52 != null && var52 != 0) {
            // jump to target [offset 11]
        }
        var35.putString("gbraid", var32);
        boolean var57 = TextUtils.isEmpty(var33);
        if (var57 != null && var57 != 0) {
            // jump to target [offset 5]
        }
        this.o0.putString("gad_source", var33);
        this.o0.putString("gclid", var31);
        this.o0.putString("_cis", "ddp");
        this.v0.p("auto", "_cmp", this.o0);
        boolean var65 = TextUtils.isEmpty(this.o0.v0);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 3]
        }
        SharedPreferences var69 = this.r0.q.q.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0);
        SharedPreferences$Editor var70 = var69.edit();
        SharedPreferences$Editor var71 = var70.putString("deeplink", this.o0.v0);
        long var72 = Double.doubleToRawLongBits(var34, p2);
        SharedPreferences$Editor var73 = var70.putLong("timestamp", var72, "auto");
        boolean var74 = var70.commit();
        if (var74 == null || var74 == 0) {
            // jump to target [offset 60]
        }
        Intent var78 = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
        if (Build$VERSION.SDK_INT >= 34) {
            // jump to target [offset 6]
        }
        this.r0.q.q.sendBroadcast(var78);
        return;
        BroadcastOptions var84 = BroadcastOptions.makeBasic();
        BroadcastOptions var85 = var84.setShareIdentityEnabled(1);
        Bundle var86 = var85.toBundle();
        this.r0.q.q.sendBroadcast(var78, 0, var86);
        return;
        d3.m(this.r0.q.o0);
        this.r0.q.o0.o0.b(var78, "Failed to persist Deferred Deep Link. exception");
        return;
        d3.m(this.o0);
        this.o0.r0.d("Deferred Deep Link validation failed. gclid, gbraid, deep link", var31, var32, var78);
        return;
        d3.m(this.o0);
        this.o0.o0.b(var78, "Failed to parse the Deferred Deep Link response. exception");
        return;
        d3.m("Failed to parse the Deferred Deep Link response. exception");
        "Failed to parse the Deferred Deep Link response. exception".v0.a("Deferred Deep Link response empty.");
        return;
        d3.m("Failed to parse the Deferred Deep Link response. exception");
        Integer var102 = Integer.valueOf("Failed to parse the Deferred Deep Link response. exception".v0);
        "Failed to parse the Deferred Deep Link response. exception".r0.c("Network Request for Deferred Deep Link failed. response, exception", var102, "Deferred Deep Link response empty.");
        return;
    }

    public final o1 n() {
        d3.l(this.z0);
        return this.z0;
    }

    public final k7 o() {
        d3.l(this.A0);
        return this.A0;
    }

    public final b0 p() {
        d3.m(this.B0);
        return this.B0;
    }

    public final l1 q() {
        d3.l(this.C0);
        return this.C0;
    }
}
