// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.e5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class e5 extends y {

    public final byte e;
    public final d1 f;

    public e5(d1 p0, h4 p1, byte p2) {
        this.e = p2;
        this.f = p0;
        super(p1);
        return;
    }

    public final void a() {
        switch (this.e) { /* cases omitted */ }
        this.f.i();
        boolean var1 = this.f.z();
        if (!var1) {
        } else {
            d3.m(this.f.q.o0);
            this.f.q.o0.w0.a("Inactivity, disconnecting from the service");
            this.f.q();
        }
        return;
        d3.m(this.f.q.p0);
        this.f.q.p0.i();
        d3.m(this.f.q.x0);
        d3.m(this.f.q.x0);
        l1 var2 = this.f.q.q();
        String var3 = var2.o();
        Boolean var4 = this.f.q.Z.u("google_analytics_adid_collection_enabled");
        if (var4 != null) {
            boolean var5 = var4.booleanValue();
            if (var5) {
            } else {
                d3.m(this.f.q.o0);
                this.f.q.o0.w0.a("ADID collection is disabled from Manifest. Skipping");
            }
        }
        d3.k(this.f.q.n0);
        this.f.q.n0.i();
        l4 var6 = this.f.q.n0.p();
        boolean var7 = var6.i(k4.X);
        if (var7) {
            Class var8 = this.f.q.n0.q.t0.getClass();
            long var9 = SystemClock.elapsedRealtime();
            if (this.f.q.n0.q0 != null) {
                if (r16 >= 0) {
                } else {
                    Boolean var10 = Boolean.valueOf(this.f.q.n0.r0);
                    Pair var11 = new Pair(this.f.q.n0.q0, var10);
                }
            }
            long var12 = this.f.q.n0.q.Z.p(var3, a1.b);
            this.f.q.n0.s0 = (var12 + var9);
            a$a var13 = a.a(this.f.q.n0.q.q);
            this.f.q.n0.q0 = "";
            if (var13.a != null) {
                this.f.q.n0.q0 = var13.a;
            } else {
                this.f.q.n0.r0 = var13.b;
            }
            d3.m(this.f.q.n0.q.o0);
            this.f.q.n0.q.o0.v0.b(var14, "Unable to get advertising id");
            this.f.q.n0.q0 = "";
            Boolean var15 = Boolean.valueOf(this.f.q.n0.r0);
            Pair var16 = new Pair(this.f.q.n0.q0, var15);
        } else {
            Pair var17 = new Pair("", Boolean.FALSE);
        }
        boolean var18 = var17.second.booleanValue();
        if (!var18) {
            boolean var19 = TextUtils.isEmpty(var17.first);
            if (var19) {
            } else {
                d3.m(this.f.q.x0);
                this.f.q.x0.k();
                Object var20 = this.f.q.x0.q.q.getSystemService("connectivity");
                if (var20 != null) {
                    NetworkInfo var21 = var20.getActiveNetworkInfo();
                }
                if (0 != 0) {
                    boolean var22 = 0.isConnected();
                    if (var22) {
                        StringBuilder var23 = new StringBuilder();
                        k7 var24 = this.f.q.o();
                        var24.i();
                        var24.j();
                        boolean var25 = var24.p();
                        if (!var25) {
                        } else {
                            d3.k(var24.q.r0);
                            int var26 = var24.q.r0.Q();
                            if (var26 < 234200) { break; }
                        }
                        d3.l(this.f.q.v0);
                        this.f.q.v0.i();
                        k7 var27 = this.f.q.v0.q.o();
                        var27.i();
                        var27.j();
                        if (var27.Z == null) {
                            var27.o();
                            d3.m(var27.q.o0);
                            var27.q.o0.v0.a("Failed to get consents; not connected to service yet.");
                        } else {
                            l9 var28 = var27.y(false);
                            o var29 = var27.Z.S0(var28);
                            var27.v();
                            d3.m(var27.q.o0);
                            var27.q.o0.o0.b(var30, "Failed to get consents; remote exception");
                            continue;
                        }
                        if (0 != 0) {
                        } else {
                        }
                        if (0 == 0) {
                            this.f.q.K0 = (this.f.q.n0 + this.f.q.K0);
                            if (this.f.q.K0 < 10) {
                            }
                            d3.m(this.f.q.o0);
                            if (this.f.q.K0 < 10) {
                            } else {
                            }
                            int var31 = "Skipping.".length();
                            StringBuilder var32 = new StringBuilder((var31 + var31));
                            String var33 = a0.c(var32, "Failed to retrieve DMA consent from the service, ", "Skipping.", " retryCount");
                            Integer var34 = Integer.valueOf(this.f.q.K0);
                            this.f.q.o0.v0.b(var34, var33);
                        } else {
                            l4 var35 = l4.b(100, null);
                            var23.append("&gcs=");
                            String var36 = var35.f();
                            var23.append(var36);
                            z var37 = z.c(100, null);
                            var23.append("&dma=");
                            boolean var38 = Objects.equals(var37.c, Boolean.FALSE);
                            var23.append((var38 ^ 1));
                            boolean var39 = TextUtils.isEmpty(var37.d);
                            if (!var39) {
                                var23.append("&dma_cps=");
                                var23.append(var37.d);
                            }
                            String var40 = 0.getString("ad_personalization");
                            i4 var41 = l4.d(var40);
                            int var42 = var41.ordinal();
                            if (var42 != 2) {
                                if (var42 == 3) { break; }
                            }
                            boolean var43 = Objects.equals(Boolean.TRUE, Boolean.TRUE);
                            var23.append("&npa=");
                            var23.append((var43 ^ 1));
                            d3.m(this.f.q.o0);
                            this.f.q.o0.w0.b(var23, "Consent query parameters to Bow");
                            d3.k(this.f.q.r0);
                            l1 var44 = this.f.q.q();
                            var44.q.Z.n();
                            long var45 = this.f.q.n0.D0.a();
                            String var46 = var23.toString();
                            k.d(var17.first);
                            k.d(var3);
                            int var47 = this.f.q.r0.Q();
                            StringBuilder var48 = new StringBuilder("v130000.");
                            var48.append(var47);
                            String var49 = var48.toString();
                            StringBuilder var50 = new StringBuilder("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=");
                            var50.append(var49);
                            var50.append("&rdid=");
                            var50.append(var17.first);
                            var50.append("&bundleid=");
                            var50.append(var3);
                            var50.append("&retry=");
                            var50.append((var45 + -1L), "&npa=");
                            String var51 = var50.toString();
                            String var52 = this.f.q.r0.q.Z.m("debug.deferred.deeplink");
                            boolean var53 = var3.equals(var52);
                            if (var53) {
                                String var54 = var51.concat("&ddl_test=1");
                            } else {
                                boolean var57 = var46.isEmpty();
                                if (var57) { break; }
                                char var58 = var46.charAt(0);
                                if (var58 == 38) { break; }
                                String var59 = var51.concat("&");
                                String var60 = var59.concat(var46);
                                URL var61 = new URL(var60);
                            }
                            d3.m(this.f.q.r0.q.o0);
                            String var62 = var55.getMessage();
                            this.f.q.r0.q.o0.o0.b(var62, "Failed to create BOW URL for Deferred Deep Link. exception");
                            if (0 != 0) {
                                d3.m(this.f.q.x0);
                                c3 var63 = new c3(this.f.q);
                                this.f.q.x0.k();
                                d3.m(this.f.q.x0.q.p0);
                                d6 var64 = new d6(this.f.q.x0, var3, null, null, null, var63);
                                this.f.q.x0.q.p0.u(var64);
                                d3.m(this.f.q.o0);
                                this.f.q.o0.r0.a("Network is not available for Deferred Deep Link request. Skipping");
                                d3.m(this.f.q.o0);
                                this.f.q.o0.w0.a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
                            }
                        }
                    }
                }
            }
        }
        if (0 != 0) {
            this.f.C0.b(2000L, "ADID unavailable to retrieve Deferred Deep Link. Skipping");
        }
        return;
    }
}
