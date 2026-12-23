// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.d3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.Context;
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
    public final ax.a0.c Y;
    public final l Z;
    public final k2 n0;
    public final w1 o0;
    public final z2 p0;
    public final Context q;
    public final x7 q0;
    public final j9 r0;
    public final p1 s0;
    public final ax.nc.c t0;
    public final q6 u0;
    public final z5 v0;
    public final v0 w0;
    public final e6 x0;
    public final String y0;
    public o1 z0;

    public d3(r4 p0) {
        super();
        this.E0 = false;
        AtomicInteger var1 = new AtomicInteger(0);
        this.L0 = var1;
        ax.a0.c var2 = new ax.a0.c(2);
        this.Y = var2;
        r0.q0 = var2;
        this.q = p0.a;
        this.X = p0.e;
        this.H0 = p0.b;
        this.y0 = p0.g;
        this.I0 = true;
        if (r7.g == null) {
            if (r7.g == null) {
                Context var3 = p0.a.getApplicationContext();
                if (var3 != null) {
                } else {
                }
                if (r7.g != null) {
                    if (r7.g.a == p0.a) { break; }
                } else {
                    if (r7.g != null) {
                        y6.d();
                        t7.c();
                        d7.d();
                    }
                    q7 var5 = new q7(p0.a);
                    u var6 = v.a(var5);
                    w6 var7 = new w6(p0.a, var6);
                    r7.g = var7;
                    int var8 = r7.h.incrementAndGet();
                }
                throw var4;
            } else {
            }
            throw var9;
        }
        this.t0 = ax.nc.c.a;
        if (p0.f != null) {
            long var10 = p0.f.longValue();
        } else {
            long var11 = System.currentTimeMillis();
        }
        this.M0 = var11;
        f4 var12 = new f4(this);
        var12.Z = j.X;
        this.Z = var12;
        k2 var13 = new k2(this);
        var13.l();
        this.n0 = var13;
        w1 var14 = new w1(this);
        var14.l();
        this.o0 = var14;
        j9 var15 = new j9(this);
        var15.l();
        this.r0 = var15;
        q4 var16 = new q4(p0, this);
        p1 var17 = new p1(var16);
        this.s0 = var17;
        v0 var18 = new v0(this);
        this.w0 = var18;
        q6 var19 = new q6(this);
        var19.k();
        this.u0 = var19;
        z5 var20 = new z5(this);
        var20.k();
        this.v0 = var20;
        x7 var21 = new x7(this);
        var21.k();
        this.q0 = var21;
        f4 var22 = new f4(this);
        var22.q.J0 = (var22.q.J0 + 1);
        var22.l();
        this.x0 = var22;
        z2 var23 = new z2(this);
        var23.l();
        this.p0 = var23;
        if (p0.d != null) {
            if (r10 != 0) {
            }
        }
        Context var24 = p0.a.getApplicationContext();
        if ((var24 instanceof Application)) {
            d3.l(var20);
            Context var25 = var20.q.q.getApplicationContext();
            if (!(var25 instanceof Application)) { break; }
            Context var26 = var20.q.q.getApplicationContext();
            if (var20.Y == null) {
                p5 var27 = new p5(var20);
                var20.Y = var27;
            }
            if (0 == 0) { break; }
            var26.unregisterActivityLifecycleCallbacks(var27);
            var26.registerActivityLifecycleCallbacks(var20.Y);
            d3.m(var20.q.o0);
            var20.q.o0.w0.a("Registered activity lifecycle callback");
        } else {
            d3.m(var14);
            var14.r0.a("Application context is not an Application");
        }
        a3 var28 = new a3(this, p0, 0);
        var23.r(var28);
        return;
    }

    public static final void j(x0 p0) {
        if (p0 != null) {
            return;
        }
        d.u("Component not created");
        return;
    }

    public static final void k(f4 p0) {
        if (p0 != null) {
            return;
        }
        d.u("Component not created");
        return;
    }

    public static final void l(d1 p0) {
        if (p0 != null) {
            if (p0.X) {
                return;
            }
            Class var1 = p0.getClass();
            String var2 = String.valueOf(var1);
            String var3 = "Component not initialized: ".concat(var2);
            d.u(var3);
            return;
        }
        d.u("Component not created");
        return;
    }

    public static final void m(g4 p0) {
        if (p0 != null) {
            if (p0.X) {
                return;
            }
            Class var1 = p0.getClass();
            String var2 = String.valueOf(var1);
            String var3 = "Component not initialized: ".concat(var2);
            d.u(var3);
            return;
        }
        d.u("Component not created");
        return;
    }

    public static d3 r(Context p0, r1 p1, Long p2) {
        if (p1 != null) {
            r1 var1 = new r1(p1.q, r2, p1.X, r4, p1.Y, p1.Z, 0);
        }
        k.g(p0);
        Context var2 = p0.getApplicationContext();
        k.g(var2);
        if (d3.N0 == null) {
            if (d3.N0 == null) {
                r4 var3 = new r4(p0, var1, p2);
                d3 var4 = new d3(var3);
                d3.N0 = var4;
            } else {
            }
            throw var5;
        }
        if (var1 != null) {
            if (var1.Z != null) {
                boolean var6 = var1.Z.containsKey("dataCollectionDefaultEnabled");
                if (var6) {
                    k.g(d3.N0);
                    boolean var7 = var1.Z.getBoolean("dataCollectionDefaultEnabled");
                    Boolean var8 = Boolean.valueOf(var7);
                    d3.N0.H0 = var8;
                }
            }
        }
        k.g(d3.N0);
        return d3.N0;
    }

    public final boolean a() {
        int var1 = this.e();
        if (var1 == 0) {
            return true;
        }
        return false;
    }

    public final w1 b() {
        d3.m(this.o0);
        return this.o0;
    }

    public final z2 c() {
        d3.m(this.p0);
        return this.p0;
    }

    public final ax.a0.c d() {
        return this.Y;
    }

    public final int e() {
        d3.m(this.p0);
        this.p0.i();
        boolean var1 = this.Z.v();
        if (!var1) {
            d3.m(this.p0);
            this.p0.i();
            if (this.I0) {
                d3.k(this.n0);
                this.n0.i();
                SharedPreferences var2 = this.n0.m();
                boolean var3 = var2.contains("measurement_enabled");
                if (var3) {
                    SharedPreferences var4 = this.n0.m();
                    boolean var5 = var4.getBoolean("measurement_enabled", true);
                    Boolean var6 = Boolean.valueOf(var5);
                } else {
                }
                if (0 != 0) {
                    boolean var7 = 0.booleanValue();
                    if (var7) {
                    } else {
                        return 3;
                        Boolean var8 = this.Z.u("firebase_analytics_collection_enabled");
                        if (var8 != null) {
                            boolean var9 = var8.booleanValue();
                            if (var9) {
                            } else {
                                return 4;
                                if (this.H0 == null) { break; }
                                boolean var10 = this.H0.booleanValue();
                                if (!var10) { break; }
                                return 7;
                            }
                        }
                    }
                }
                return 0;
            }
            return 8;
        }
        return 1;
    }

    public final Context f() {
        return this.q;
    }

    public final ax.nc.c g() {
        return this.t0;
    }

    public final boolean h() {
        if (this.E0) {
            d3.m(this.p0);
            this.p0.i();
            if (this.F0 != null) {
                if (r7 != 0) {
                    boolean var1 = this.F0.booleanValue();
                    if (var1) { break; }
                    Class var2 = this.t0.getClass();
                    long var3 = SystemClock.elapsedRealtime();
                    long var4 = Math.abs((var3 - this.G0), r4);
                    if (var1 <= 0) { break; }
                }
            }
            Class var5 = this.t0.getClass();
            long var6 = SystemClock.elapsedRealtime();
            this.G0 = var6;
            d3.k(this.r0);
            boolean var7 = this.r0.H("android.permission.INTERNET");
            if (var7) {
                boolean var8 = this.r0.H("android.permission.ACCESS_NETWORK_STATE");
                if (var8) {
                    b var9 = ax.oc.c.a(this.q);
                    boolean var10 = var9.c();
                    if (!var10) {
                        boolean var11 = this.Z.l();
                        if (!var11) {
                            boolean var12 = j9.a0(this.q);
                            if (!var12) { break; }
                            boolean var13 = j9.B(this.q);
                            if (!var13) { break; }
                        }
                    }
                }
            }
            Boolean var14 = Boolean.valueOf(true);
            this.F0 = var14;
            if (1 != 0) {
                l1 var15 = this.q();
                String var16 = var15.p();
                boolean var17 = this.r0.m(var16);
                Boolean var18 = Boolean.valueOf(var17);
                this.F0 = var18;
            }
            boolean var19 = this.F0.booleanValue();
            return var19;
        }
        d.u("AppMeasurement is not initialized");
        return false;
    }

    public final void i(int p0, Throwable p1, byte[] p2) {
        if (p0 != 200) {
            if (p0 != 204) {
                if (p0 == 304) {
                } else {
                }
            }
        }
        if (p1 != null) { continue; }
        d3.k(this.n0);
        this.n0.C0.b(true);
        if (p2 != null) {
            if (p2.length != 0) { break; }
        }
        String var1 = new String(p2);
        JSONObject var2 = new JSONObject(var1);
        String var3 = var2.optString("deeplink", "");
        boolean var4 = TextUtils.isEmpty(var3);
        if (var4) {
            d3.m(this.o0);
            this.o0.v0.a("Deferred Deep Link is empty.");
            return;
        } else {
            String var6 = var2.optString("gclid", "");
            String var7 = var2.optString("gbraid", "");
            String var8 = var2.optString("gad_source", "");
            double var9 = var2.optDouble("timestamp", 0L, r14);
            Bundle var10 = new Bundle();
            d3.k(this.r0);
            boolean var11 = TextUtils.isEmpty(var3);
            if (var11) {
            } else {
                PackageManager var12 = this.r0.q.q.getPackageManager();
                Uri var13 = Uri.parse(var3);
                Intent var14 = new Intent("android.intent.action.VIEW", var13);
                List var15 = var12.queryIntentActivities(var14, 0);
                if (var15 != null) {
                    boolean var16 = var15.isEmpty();
                    if (!var16) {
                        boolean var17 = TextUtils.isEmpty(var7);
                        if (!var17) {
                            var10.putString("gbraid", var7);
                        } else {
                            boolean var19 = TextUtils.isEmpty(var8);
                            if (!var19) {
                                var10.putString("gad_source", var8);
                            }
                            var10.putString("gclid", var6);
                            var10.putString("_cis", "ddp");
                            this.v0.p("auto", "_cmp", var10);
                            boolean var20 = TextUtils.isEmpty(var3);
                            if (var20) {
                            } else {
                                SharedPreferences var21 = this.r0.q.q.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0);
                                SharedPreferences$Editor var22 = var21.edit();
                                SharedPreferences$Editor var23 = var22.putString("deeplink", var3);
                                long var24 = Double.doubleToRawLongBits(var9, p2);
                                SharedPreferences$Editor var25 = var22.putLong("timestamp", var24, "auto");
                                boolean var26 = var22.commit();
                                if (!var26) { break; }
                                Intent var27 = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                                if (Build$VERSION.SDK_INT >= 34) { break; }
                                this.r0.q.q.sendBroadcast(var27);
                                return;
                                BroadcastOptions var28 = BroadcastOptions.makeBasic();
                                BroadcastOptions var29 = var28.setShareIdentityEnabled(true);
                                Bundle var30 = var29.toBundle();
                                this.r0.q.q.sendBroadcast(var27, null, var30);
                                return;
                                d3.m(this.r0.q.o0);
                                this.r0.q.o0.o0.b(var31, "Failed to persist Deferred Deep Link. exception");
                            }
                            return;
                            d3.m(this.o0);
                            this.o0.r0.d("Deferred Deep Link validation failed. gclid, gbraid, deep link", var6, var7, var3);
                            return;
                        }
                    }
                }
            }
        }
        d3.m(this.o0);
        this.o0.o0.b(var5, "Failed to parse the Deferred Deep Link response. exception");
        return;
        d3.m(this.o0);
        this.o0.v0.a("Deferred Deep Link response empty.");
        return;
        d3.m(this.o0);
        Integer var33 = Integer.valueOf(p0);
        this.o0.r0.c("Network Request for Deferred Deep Link failed. response, exception", var33, p1);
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
