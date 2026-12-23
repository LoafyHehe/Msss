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
        new y(p1);
        return;
    }

    public final void a() {
        this.f.i();
        boolean var2 = this.f.z();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        d3.m(this.f.q.o0);
        this.f.q.o0.w0.a("Inactivity, disconnecting from the service");
        this.f.q();
        return;
        d3.m(this.f.q.p0);
        this.f.q.p0.i();
        d3.m(this.f.q.x0);
        d3.m(this.f.q.x0);
        l1 var14 = this.f.q.q();
        String var15 = var14.o();
        Boolean var16 = this.f.q.Z.u("google_analytics_adid_collection_enabled");
        if (var16 == null || var16 == 0) {
            // jump to target [offset 21]
        }
        boolean var20 = var16.booleanValue();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 3]
        }
        d3.m(this.f.q.o0);
        this.f.q.o0.w0.a("ADID collection is disabled from Manifest. Skipping");
        d3.k(this.f.q.n0);
        this.f.q.n0.i();
        l4 var28 = this.f.q.n0.p();
        boolean var29 = var28.i(k4.X);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 95]
        }
        Class var33 = this.f.q.n0.q.t0.getClass();
        long var34 = SystemClock.elapsedRealtime();
        if (this.f.q.n0.q0 == null || this.f.q.n0.q0 == 0) {
            // jump to target [offset 21]
        }
        if (r16 < 0) {
            // jump to target [offset 3]
        }
        Boolean var41 = Boolean.valueOf(this.f.q.n0.r0);
        new Pair(this.f.q.n0.q0, var41);
        long var43 = new Pair(this.f.q.n0.q0, var41).Z.p(var15, a1.b);
        this.f.q.n0.s0 = var43;
        a$a var45 = a.a(new Pair(this.f.q.n0.q0, var41).q);
        this.f.q.n0.q0 = var41;
        if (var45.a == null || var45.a == 0) {
            // jump to target [offset 7]
        }
        this.f.q.n0.q0 = var45.a;
        this.f.q.n0.r0 = var45.b;
        d3.m(new Pair(this.f.q.n0.q0, var41).o0);
        new Pair(this.f.q.n0.q0, var41).o0.v0.b(var45.b, "Unable to get advertising id");
        this.f.q.n0.q0 = var41;
        Boolean var55 = Boolean.valueOf(this.f.q.n0.r0);
        new Pair(this.f.q.n0.q0, var55);
        new Pair(var55, Boolean.FALSE);
        boolean var58 = new Pair(var55, Boolean.FALSE).second.booleanValue();
        if (var58 != null && var58 != 0) {
            // jump to target [offset 540]
        }
        boolean var62 = TextUtils.isEmpty(new Pair(var55, Boolean.FALSE).first);
        if (var62 == null || var62 == 0) {
            // jump to target [offset 4]
        }
        d3.m(this.f.q.x0);
        this.f.q.x0.k();
        Object var68 = this.f.q.x0.q.q.getSystemService("connectivity");
        if (var68 == null || var68 == 0) {
            // jump to target [offset 8]
        }
        NetworkInfo var72 = var68.getActiveNetworkInfo();
        if (0 == null || 0 == 0) {
            // jump to target [offset 490]
        }
        boolean var76 = 0.isConnected();
        if (var76 == null || var76 == 0) {
            // jump to target [offset 484]
        }
        new StringBuilder();
        k7 var81 = "ADID collection is disabled from Manifest. Skipping".o();
        var81.i();
        var81.j();
        boolean var84 = var81.p();
        if (var84 != null && var84 != 0) {
            // jump to target [offset 3]
        }
        d3.k(var81.q.r0);
        int var89 = var81.q.r0.Q();
        if (var89 < 234200) {
            // jump to target [offset 241]
        }
        d3.l("ADID collection is disabled from Manifest. Skipping".v0);
        "ADID collection is disabled from Manifest. Skipping".v0.i();
        k7 var95 = "ADID collection is disabled from Manifest. Skipping".v0.q.o();
        var95.i();
        var95.j();
        if (var95.Z != null && var95.Z != 0) {
            // jump to target [offset 19]
        }
        var95.o();
        d3.m(var95.q.o0);
        var95.q.o0.v0.a("Failed to get consents; not connected to service yet.");
        l9 var104 = var95.q.o0.v0.y(0);
        o var105 = 0.S0(var104);
        var95.q.o0.v0.v();
        d3.m("Failed to get consents; not connected to service yet.".o0);
        "Failed to get consents; not connected to service yet.".o0.o0.b(var95.q.o0.v0, "Failed to get consents; remote exception");
        if ("Failed to get consents; remote exception" == null || "Failed to get consents; remote exception" == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 55]
        }
        "ADID collection is disabled from Manifest. Skipping".K0 = this.f.q.n0;
        if ("ADID collection is disabled from Manifest. Skipping".K0 >= 10) {
            // jump to target [offset 3]
        }
        d3.m(this.f.q.o0);
        if ("ADID collection is disabled from Manifest. Skipping".K0 >= 10) {
            // jump to target [offset 5]
        }
        // ... (179 additional opcodes)
    }
}
