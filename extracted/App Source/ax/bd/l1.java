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
        new d1(p0);
        new d1(p0).y0 = 0L;
        new d1(p0).z0 = 0;
        new d1(p0).r0 = p1;
        new d1(p0).s0 = p2;
        return;
    }

    public final l9 m(String p0) {
        this.i();
        String var2 = this.o();
        String var3 = this.p();
        this.j();
        this.j();
        this.j();
        k.g(this.o0);
        this.q.Z.n();
        this.j();
        this.i();
        if (this.q.Z != null && this.q.Z != 0) {
            // jump to target [offset 157]
        }
        d3.k(this.q.r0);
        String var15 = this.q.q.getPackageName();
        this.q.r0.i();
        k.d(var15);
        PackageManager var18 = this.q.q.getPackageManager();
        MessageDigest var19 = j9.z();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 22]
        }
        d3.m(this.q.r0.q.o0);
        this.q.r0.q.o0.o0.a("Could not get MD5 instance");
        if (var18 == null || var18 == 0) {
            // jump to target [offset 95]
        }
        boolean var28 = this.q.r0.N(this.q.q, this.q.r0.q.o0.o0);
        if (var28 != null && var28 != 0) {
            // jump to target [offset 67]
        }
        b var32 = c.a(this.q.q);
        String var33 = this.q.r0.q.q.getPackageName();
        PackageInfo var34 = var32.b(64, var33);
        if (var34.signatures == null || var34.signatures == 0) {
            // jump to target [offset 22]
        }
        if (var33 <= 0) {
            // jump to target [offset 19]
        }
        byte[] var41 = var34.signatures[idx].toByteArray();
        byte[] var42 = -1L.digest(var41);
        long var43 = j9.A(var42);
        d3.m(this.q.r0.q.o0);
        this.q.r0.q.o0.r0.a("Could not get signatures");
        d3.m(this.q.r0.q.o0);
        this.q.r0.q.o0.o0.b(this.q.r0.q.o0.r0, "Package name not found");
        this.q0 = 0L;
        boolean var49 = this.q.a();
        d3.k(this.q.n0);
        this.i();
        boolean var52 = this.q.a();
        if (var52 != null && var52 != 0) {
            // jump to target [offset 9]
        }
        Object var56 = ae.X.q.get();
        Class var57 = var56.getClass();
        boolean var58 = this.q.Z.s(0, a1.I0);
        if (var58 == null || var58 == 0) {
            // jump to target [offset 13]
        }
        d3.m(this.q.o0);
        this.q.o0.w0.a("Disabled IID for tests.");
        ClassLoader var64 = this.q.q.getClassLoader();
        Class var65 = var64.loadClass("com.google.firebase.analytics.FirebaseAnalytics");
        if (var65 != null && var65 != 0) {
            // jump to target [offset 3]
        }
        array[idx] = Context.class;
        Method var70 = var65.getDeclaredMethod("getInstance", new Class[1]);
        array[idx] = this.q.q;
        Object var72 = var70.invoke(0, new Object[1]);
        if (var72 != null && var72 != 0) {
            // jump to target [offset 4]
        }
        Method var76 = 0.getDeclaredMethod("getFirebaseInstanceId", 0);
        Object var77 = var76.invoke(var72, 0);
        d3.m(this.q.o0);
        this.q.o0.t0.a("Failed to retrieve Firebase Instance Id");
        d3.m(this.q.o0);
        this.q.o0.s0.a("Failed to obtain Firebase Analytics instance");
        d3.k(this.q.n0);
        long var83 = this.q.n0.o0.a();
        if ("getFirebaseInstanceId" != null && "getFirebaseInstanceId" != 0) {
            // jump to target [offset 3]
        }
        long var87 = Math.min(this.q.M0, "getFirebaseInstanceId", var83, var72);
        this.j();
        Boolean var89 = this.q.Z.u("google_analytics_adid_collection_enabled");
        if (var89 == null || var89 == 0) {
            // jump to target [offset 14]
        }
        boolean var93 = var89.booleanValue();
        if (var93 == null || var93 == 0) {
            // jump to target [offset 3]
        }
        d3.k(this.q.n0);
        this.q.n0.i();
        SharedPreferences var99 = this.q.n0.m();
        boolean var100 = var99.getBoolean("deferred_analytics_collection", 0);
        i4 var101 = this.q.Z.x("google_analytics_default_allow_ad_personalization_signals", 1);
        if (var101 == i4.n0) {
            // jump to target [offset 4]
        }
        Boolean var105 = Boolean.valueOf(0);
        l4 var106 = this.q.n0.p();
        String var107 = var106.g();
        if (this.u0 != null && this.u0 != 0) {
            // jump to target [offset 11]
        }
        d3.k(this.q.r0);
        String var112 = this.q.r0.c0();
        this.u0 = var112;
        l4 var114 = this.q.n0.p();
        boolean var115 = var114.i(k4.Y);
        if (var115 != null && var115 != 0) {
            // jump to target [offset 6]
        }
        this.i();
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        // ... (148 additional opcodes)
    }

    public final void n() {
        this.i();
        d3.k(this.q.n0);
        l4 var3 = this.q.n0.p();
        boolean var4 = var3.i(k4.Y);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 14]
        }
        d3.m(this.q.o0);
        this.q.o0.v0.a("Analytics Storage consent is not granted");
        d3.k(this.q.r0);
        SecureRandom var11 = this.q.r0.h0();
        var11.nextBytes(new byte[16]);
        new BigInteger(1, new byte[16]);
        array[idx] = new BigInteger(1, new byte[16]);
        String var15 = String.format(Locale.US, "%032x", new Object[1]);
        d3.m(this.q.o0);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 5]
        }
        String var20 = "Resetting session stitching token to ".concat("not null");
        this.q.o0.v0.a(var20);
        this.x0 = var15;
        Class var23 = this.q.t0.getClass();
        long var24 = System.currentTimeMillis();
        this.y0 = var24;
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
