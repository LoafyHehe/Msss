// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.l1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.List;

public final class l1 extends d1 {

    public String Y;
    public String Z;
    public int n0;
    public String o0;
    public String p0;
    public long q0;
    public final long r0;
    public final long s0;
    public List t0;
    public String u0;
    public int v0;
    public String w0;
    public String x0;
    public long y0;
    public String z0;

    public l1(d3 p0, long p1, long p2) {
        super(p0);
        this.y0 = 0L;
        this.z0 = null;
        this.r0 = p1;
        this.s0 = p2;
        return;
    }

    public final l9 m(String p0) {
        this.i();
        String var1 = this.o();
        String var2 = this.p();
        this.j();
        this.j();
        this.j();
        k.g(this.o0);
        this.q.Z.n();
        this.j();
        this.i();
        if (this.q.Z == null) {
            d3.k(this.q.r0);
            String var3 = this.q.q.getPackageName();
            this.q.r0.i();
            k.d(var3);
            PackageManager var4 = this.q.q.getPackageManager();
            MessageDigest var5 = j9.z();
            if (var5 == null) {
                d3.m(this.q.r0.q.o0);
                this.q.r0.q.o0.o0.a("Could not get MD5 instance");
            } else {
                if (var4 != null) {
                    boolean var6 = this.q.r0.N(this.q.q, var3);
                    if (!var6) {
                        b var7 = c.a(this.q.q);
                        String var8 = this.q.r0.q.q.getPackageName();
                        PackageInfo var9 = var7.b(64, var8);
                        if (var9.signatures != null) {
                            if (var9.signatures.length > 0) {
                                byte[] var10 = var9.signatures[0].toByteArray();
                                byte[] var11 = var5.digest(var10);
                                long var12 = j9.A(var11);
                                continue;
                            } else {
                                d3.m(this.q.r0.q.o0);
                                this.q.r0.q.o0.r0.a("Could not get signatures");
                                continue;
                                continue;
                                continue;
                            }
                        }
                    }
                    d3.m(this.q.r0.q.o0);
                    this.q.r0.q.o0.o0.b(var13, "Package name not found");
                } else {
                    continue;
                }
            }
            this.q0 = -1L;
        } else {
        }
        boolean var16 = this.q.a();
        d3.k(this.q.n0);
        this.i();
        boolean var17 = this.q.a();
        if (!var17) {
        } else {
            Object var18 = ae.X.q.get();
            Class var19 = var18.getClass();
            boolean var20 = this.q.Z.s(null, a1.I0);
            if (var20) {
                d3.m(this.q.o0);
                this.q.o0.w0.a("Disabled IID for tests.");
                continue;
            }
            ClassLoader var21 = this.q.q.getClassLoader();
            Class var22 = var21.loadClass("com.google.firebase.analytics.FirebaseAnalytics");
            if (var22 == null) {
                continue;
            }
            new Class[1][0] = Context.class;
            Method var23 = var22.getDeclaredMethod("getInstance", new Class[1]);
            new Object[1][0] = this.q.q;
            Object var24 = var23.invoke(null, new Object[1]);
            if (var24 == null) {
            } else {
                Method var25 = var22.getDeclaredMethod("getFirebaseInstanceId", null);
                Object var26 = var25.invoke(var24, null);
                d3.m(this.q.o0);
                this.q.o0.t0.a("Failed to retrieve Firebase Instance Id");
                continue;
                d3.m(this.q.o0);
                this.q.o0.s0.a("Failed to obtain Firebase Analytics instance");
                continue;
                continue;
            }
        }
        d3.k(this.q.n0);
        long var27 = this.q.n0.o0.a();
        if (1 == 0) {
        } else {
            long var28 = Math.min(this.q.M0, 1, var27, var1);
        }
        this.j();
        Boolean var29 = this.q.Z.u("google_analytics_adid_collection_enabled");
        if (var29 != null) {
            boolean var30 = var29.booleanValue();
            if (var30) {
            } else {
            }
        }
        d3.k(this.q.n0);
        this.q.n0.i();
        SharedPreferences var31 = this.q.n0.m();
        boolean var32 = var31.getBoolean("deferred_analytics_collection", false);
        i4 var33 = this.q.Z.x("google_analytics_default_allow_ad_personalization_signals", true);
        if (var33 != i4.n0) {
        } else {
        }
        Boolean var34 = Boolean.valueOf(false);
        l4 var35 = this.q.n0.p();
        String var36 = var35.g();
        if (this.u0 == null) {
            d3.k(this.q.r0);
            String var37 = this.q.r0.c0();
            this.u0 = var37;
        }
        l4 var38 = this.q.n0.p();
        boolean var39 = var38.i(k4.Y);
        if (!var39) {
        } else {
            this.i();
            if (!var39) {
            } else {
                Class var40 = this.q.t0.getClass();
                long var41 = System.currentTimeMillis();
                if (this.x0 != null) {
                    if (this.x0 > 0) {
                        if (this.z0 == null) {
                            this.n();
                        }
                    }
                }
            }
            if (this.x0 == null) {
                this.n();
            }
        }
        Boolean var42 = this.q.Z.u("google_analytics_sgtm_upload_enabled");
        if (var42 == null) {
        } else {
            boolean var43 = var42.booleanValue();
        }
        d3.k(this.q.r0);
        String var44 = this.o();
        PackageManager var45 = this.q.r0.q.q.getPackageManager();
        if (var45 == null) {
        } else {
            b var46 = c.a(this.q.r0.q.q);
            ApplicationInfo var47 = var46.a(0, var44);
            if (var47 != null) {
            } else {
                d3.m(this.q.r0.q.o0);
                this.q.r0.q.o0.u0.b(var44, "PackageManager failed to find running app: app_id");
                continue;
            }
        }
        d3.k(this.q.n0);
        l4 var48 = this.q.n0.p();
        d3.k(this.q.n0);
        this.q.n0.i();
        SharedPreferences var49 = this.q.n0.m();
        String var50 = var49.getString("dma_consent_settings", null);
        z var51 = z.b(var50);
        fd.a();
        boolean var52 = this.q.Z.s(null, a1.R0);
        if (var52) {
            d3.k(this.q.r0);
            int var53 = j9.E();
        } else {
        }
        fd.a();
        boolean var54 = this.q.Z.s(null, a1.R0);
        if (var54) {
            d3.k(this.q.r0);
            long var55 = this.q.r0.F();
        }
        i4 var56 = this.q.Z.x("google_analytics_default_allow_ad_personalization_signals", true);
        char var57 = l4.h(var56);
        String var58 = String.valueOf(var57);
        d3.j(this.q.D0);
        int var59 = this.q.D0.n();
        byte var60 = c.l(var59);
        l9 var61 = new l9(var1, var2, this.Z, r6, r7, this.o0, 130000L, (this.q.n0.A0 ^ 1), this.q0, this.t0, p0, var16, (this.q.n0.A0 ^ 1), false, var28, r18, this.v0, 1, var32, var34, this.r0, var2, this.t0, var36, var37, this.x0, var43, this.q.r0.q, var34, var48.b, var51.b, 0, var55, this.x0, this.q.Z.Y, var58, this.q.M0, r40, var60);
        return var61;
    }

    public final void n() {
        this.i();
        d3.k(this.q.n0);
        l4 var1 = this.q.n0.p();
        boolean var2 = var1.i(k4.Y);
        if (!var2) {
            d3.m(this.q.o0);
            this.q.o0.v0.a("Analytics Storage consent is not granted");
        } else {
            d3.k(this.q.r0);
            SecureRandom var3 = this.q.r0.h0();
            var3.nextBytes(new byte[16]);
            BigInteger var4 = new BigInteger(1, new byte[16]);
            new Object[1][0] = var4;
            String var5 = String.format(Locale.US, "%032x", new Object[1]);
        }
        d3.m(this.q.o0);
        if (var5 == null) {
        } else {
        }
        String var6 = "Resetting session stitching token to ".concat("not null");
        this.q.o0.v0.a(var6);
        this.x0 = var5;
        Class var7 = this.q.t0.getClass();
        long var8 = System.currentTimeMillis();
        this.y0 = var8;
        return;
    }

    public final String o() {
        this.j();
        k.g(this.Y);
        return this.Y;
    }

    public final String p() {
        this.i();
        this.j();
        k.g(this.w0);
        return this.w0;
    }
}
