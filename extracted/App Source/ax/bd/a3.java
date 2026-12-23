// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.a3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class a3 implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public a3(Object p0, Object p1, byte p2) {
        this.q = p2;
        this.X = p1;
        this.Y = p0;
        super();
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        this.Y.Y.d(this.X);
        return;
        throw var1;
        d3.l(this.Y.e.v0);
        this.Y.e.v0.i();
        this.Y.e.v0.j();
        if (this.X != this.Y.e.v0.Z) {
            if (this.Y.e.v0.Z == null) {
            } else {
            }
            k.i("EventInterceptor already set.", false);
        }
        this.Y.e.v0.Z = this.X;
        return;
        this.Y.i();
        this.Y.j();
        String var2 = this.X.getString("name");
        String var3 = this.X.getString("origin");
        k.d(var2);
        k.d(var3);
        Object var4 = this.X.get("value");
        k.g(var4);
        boolean var5 = this.Y.q.a();
        if (!var5) {
            d3.m(this.Y.q.o0);
            this.Y.q.o0.w0.a("Conditional property not set since app measurement is disabled");
        } else {
            long var6 = this.X.getLong("triggered_timestamp");
            Object var7 = this.X.get("value");
            f9 var8 = new f9(var6, r8, var7, var2, var3);
            d3.k(this.Y.q.r0);
            String var9 = this.X.getString("app_id");
            String var10 = this.X.getString("triggered_event_name");
            Bundle var11 = this.X.getBundle("triggered_event_params");
            h0 var12 = this.Y.q.r0.M(var10, var11, var3, 0L, r16, 1);
            d3.k(this.Y.q.r0);
            String var13 = this.X.getString("app_id");
            String var14 = this.X.getString("timed_out_event_name");
            Bundle var15 = this.X.getBundle("timed_out_event_params");
            h0 var16 = this.Y.q.r0.M(var14, var15, var3, 0L, r16, 1);
            String var17 = this.X.getString("app_id");
            String var18 = this.X.getString("expired_event_name");
            Bundle var19 = this.X.getBundle("expired_event_params");
            h0 var20 = this.Y.q.r0.M(var18, var19, var3, 0L, r16, 1);
            String var21 = this.X.getString("app_id");
            long var22 = this.X.getLong("creation_timestamp");
            String var23 = this.X.getString("trigger_event_name");
            long var24 = this.X.getLong("trigger_timeout");
            long var25 = this.X.getLong("time_to_live");
            h var26 = new h(var21, var3, var8, var22, r16, null, var23, var16, var24, r21, var12, var25, r24, var20);
            k7 var27 = this.Y.q.o();
            var27.B(var26);
        }
        return;
        d3.m(this.Y.p0);
        this.Y.p0.i();
        Class var28 = this.Y.Z.q.getClass();
        f4 var29 = new f4(this.Y);
        var29.q.J0 = (var29.q.J0 + this.X);
        var29.l();
        this.Y.B0 = var29;
        if (this.X.d == null) {
        } else {
            continue;
        }
        l1 var30 = new l1(this.Y, this.X.c, this.X.d, 0L, (var29.q.J0 + this.X));
        var30.k();
        this.Y.C0 = var30;
        o1 var31 = new o1(this.Y);
        var31.k();
        this.Y.z0 = var31;
        k7 var32 = new k7(this.Y);
        var32.k();
        this.Y.A0 = var32;
        if (!this.Y.r0.X) {
            this.Y.r0.i();
            SecureRandom var33 = new SecureRandom();
            long var34 = var33.nextLong();
            if ((var29.q.J0 + this.X) == 0) {
                long var35 = var33.nextLong();
                if (var33 == null) {
                    d3.m(this.Y.r0.q.o0);
                    this.Y.r0.q.o0.r0.a("Utils falling back to Random for random id");
                }
            }
            this.Y.r0.Z.set(var35, 0L);
            int var36 = this.Y.r0.q.L0.incrementAndGet();
            this.Y.r0.X = true;
            if (!this.Y.n0.X) {
                SharedPreferences var37 = this.Y.n0.q.q.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
                this.Y.n0.Y = var37;
                boolean var38 = var37.getBoolean("has_been_opened", false);
                this.Y.n0.A0 = var38;
                if (!var38) {
                    SharedPreferences$Editor var39 = this.Y.n0.Y.edit();
                    SharedPreferences$Editor var40 = var39.putBoolean("has_been_opened", true);
                    var39.apply();
                }
                Object var41 = a1.d.a(null);
                long var42 = var41.longValue();
                long var43 = Math.max(0L, i4.X, var42, "Utils falling back to Random for random id");
                i2 var44 = new i2(this.Y.n0, var43, var42);
                this.Y.n0.n0 = var44;
                int var45 = this.Y.n0.q.L0.incrementAndGet();
                this.Y.n0.X = true;
                if (!this.Y.C0.X) {
                    d3.m(this.Y.C0.q.o0);
                    Long var46 = Long.valueOf(this.Y.C0.s0, var20);
                    Long var47 = Long.valueOf(this.Y.C0.r0, this.Y.p0);
                    this.Y.C0.q.o0.w0.c("sdkVersion bundled with app, dynamiteVersion", var46, var47);
                    String var48 = this.Y.C0.q.q.getPackageName();
                    PackageManager var49 = this.Y.C0.q.q.getPackageManager();
                    if (var49 == null) {
                        d3.m(this.Y.C0.q.o0);
                        v1 var50 = w1.m(var48);
                        this.Y.C0.q.o0.o0.b(var50, "PackageManager is null, app identity information might be inaccurate. appId");
                    } else {
                        String var51 = var49.getInstallerPackageName(var48);
                        d3.m(this.Y.C0.q.o0);
                        v1 var52 = w1.m(var48);
                        this.Y.C0.q.o0.o0.b(var52, "Error retrieving app installer package name. appId");
                        if (var51 == null) {
                        } else {
                            boolean var53 = "com.android.vending".equals(var51);
                            if (var53) {
                            }
                        }
                        String var54 = this.Y.C0.q.q.getPackageName();
                        PackageInfo var55 = var49.getPackageInfo(var54, 0);
                        if (var55 != null) {
                            CharSequence var56 = var49.getApplicationLabel(var55.applicationInfo);
                            boolean var57 = TextUtils.isEmpty(var56);
                            if (!var57) {
                                String var58 = var56.toString();
                            } else {
                                continue;
                                continue;
                            }
                        }
                        d3.m(this.Y.C0.q.o0);
                        v1 var59 = w1.m(var48);
                        this.Y.C0.q.o0.o0.c("Error retrieving package info. appId, appName", var59, "Unknown");
                        continue;
                    }
                    this.Y.C0.Y = var48;
                    this.Y.C0.o0 = "unknown";
                    this.Y.C0.Z = "Unknown";
                    this.Y.C0.n0 = -2147483648;
                    this.Y.C0.p0 = "Unknown";
                    this.Y.C0.q0 = 0L;
                    int var60 = this.Y.C0.q.e();
                    if (var60 != 0) {
                        if (var60 != 1) {
                            if (var60 != 3) {
                                if (var60 == 4) { break; }
                                if (var60 == 6) { break; }
                                if (var60 == 7) { break; }
                                if (var60 == 8) { break; }
                                d3.m(this.Y.C0.q.o0);
                                this.Y.C0.q.o0.u0.a("App measurement disabled");
                                d3.m(this.Y.C0.q.o0);
                                this.Y.C0.q.o0.p0.a("Invalid scion state in identity");
                                d3.m(this.Y.C0.q.o0);
                                this.Y.C0.q.o0.u0.a("App measurement disabled due to denied storage consent");
                                d3.m(this.Y.C0.q.o0);
                                this.Y.C0.q.o0.u0.a("App measurement disabled via the global data collection setting");
                                d3.m(this.Y.C0.q.o0);
                                this.Y.C0.q.o0.t0.a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                                d3.m(this.Y.C0.q.o0);
                                this.Y.C0.q.o0.u0.a("App measurement disabled via the manifest");
                            } else {
                                d3.m(this.Y.C0.q.o0);
                                this.Y.C0.q.o0.u0.a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                                d3.m(this.Y.C0.q.o0);
                                this.Y.C0.q.o0.u0.a("App measurement deactivated via the manifest");
                                d3.m(this.Y.C0.q.o0);
                                this.Y.C0.q.o0.w0.a("App measurement collection enabled");
                            }
                        }
                    }
                    this.Y.C0.w0 = "";
                    String var61 = k0.i(this.Y.C0.q.q, this.Y.C0.q.y0);
                    boolean var62 = TextUtils.isEmpty(var61);
                    if (var62) {
                    } else {
                    }
                    this.Y.C0.w0 = var61;
                    if (var60 == 0) {
                        d3.m(this.Y.C0.q.o0);
                        this.Y.C0.q.o0.w0.c("App measurement enabled for app package, google app id", this.Y.C0.Y, this.Y.C0.w0);
                    }
                    d3.m(this.Y.C0.q.o0);
                    v1 var64 = w1.m(var48);
                    this.Y.C0.q.o0.o0.c("Fetching Google App Id failed with exception. appId", var64, var63);
                    continue;
                    this.Y.C0.t0 = null;
                    k.d("analytics.safelisted_events");
                    Bundle var65 = this.Y.C0.q.Z.t();
                    if (var65 == null) {
                        d3.m(this.Y.C0.q.Z.q.o0);
                        this.Y.C0.q.Z.q.o0.o0.a("Failed to load metadata: Metadata bundle is null");
                    } else {
                        boolean var66 = var65.containsKey("analytics.safelisted_events");
                        if (!var66) {
                            continue;
                        }
                        int var67 = var65.getInt("analytics.safelisted_events");
                        Integer var68 = Integer.valueOf(var67);
                    }
                    if (var68 != null) {
                        Resources var69 = this.Y.C0.q.Z.q.q.getResources();
                        int var70 = var68.intValue();
                        String[] var71 = var69.getStringArray(var70);
                        if (var71 != null) { break; }
                    }
                    List var72 = Arrays.asList(var71);
                    d3.m(this.Y.C0.q.Z.q.o0);
                    this.Y.C0.q.Z.q.o0.o0.b(var73, "Failed to load string array from metadata: resource not found");
                    continue;
                }
            }
        }
        // ... (691 additional opcodes)
    }
}
