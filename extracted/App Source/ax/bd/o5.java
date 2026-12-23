// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.o5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.net.Uri;

public final class o5 implements Runnable {

    public final Uri X;
    public final String Y;
    public final String Z;
    public final p5 n0;
    public final boolean q;

    public o5(p5 p0, boolean p1, Uri p2, String p3, String p4) {
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p3;
        new Object().Z = p4;
        new Object().n0 = p0;
        return;
    }

    public final void run() {
        this.n0.q.i();
        d3.k(this.n0.q.q.r0);
        boolean var3 = TextUtils.isEmpty(this.Z);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 6]
        }
        boolean var7 = this.Z.contains("gclid");
        if (var7 != null && var7 != 0) {
            // jump to target [offset 80]
        }
        boolean var11 = this.Z.contains("gbraid");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 72]
        }
        boolean var15 = this.Z.contains("utm_campaign");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 66]
        }
        boolean var19 = this.Z.contains("utm_source");
        if (var19 != null && var19 != 0) {
            // jump to target [offset 60]
        }
        boolean var23 = this.Z.contains("utm_medium");
        if (var23 != null && var23 != 0) {
            // jump to target [offset 54]
        }
        boolean var27 = this.Z.contains("utm_id");
        if (var27 != null && var27 != 0) {
            // jump to target [offset 46]
        }
        boolean var31 = this.Z.contains("dclid");
        if (var31 != null && var31 != 0) {
            // jump to target [offset 38]
        }
        boolean var35 = this.Z.contains("srsltid");
        if (var35 != null && var35 != 0) {
            // jump to target [offset 30]
        }
        boolean var39 = this.Z.contains("sfmc_id");
        if (var39 != null && var39 != 0) {
            // jump to target [offset 22]
        }
        d3.m(0.q.o0);
        0.q.o0.v0.a("Activity created with data 'referrer' without required params");
        String var45 = "https://google.com/search?".concat(this.Z);
        Uri var46 = Uri.parse(var45);
        Bundle var47 = 0.q.o0.v0.j0(var46);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 7]
        }
        var47.putString("_cis", "referrer");
        if (this.q == null || this.q == 0) {
            // jump to target [offset 65]
        }
        d3.k(this.n0.q.q.r0);
        Bundle var56 = this.n0.q.q.r0.j0(this.X);
        if (var56 == null || var56 == 0) {
            // jump to target [offset 54]
        }
        var56.putString("_cis", "intent");
        boolean var61 = var56.containsKey("gclid");
        if (var61 != null && var61 != 0) {
            // jump to target [offset 34]
        }
        if (var47 == null || var47 == 0) {
            // jump to target [offset 32]
        }
        boolean var68 = var47.containsKey("gclid");
        if (var68 == null || var68 == 0) {
            // jump to target [offset 26]
        }
        String var72 = var47.getString("gclid");
        new StringBuilder("gclid=");
        StringBuilder var74 = new StringBuilder("gclid=").append(var72);
        String var75 = new StringBuilder("gclid=").toString();
        var56.putString("_cer", var75);
        this.n0.q.p(this.Y, "_cmp", var56);
        this.n0.q.A0.a(var56, this.Y);
        boolean var79 = TextUtils.isEmpty(this.Z);
        if (var79 == null || var79 == 0) {
            // jump to target [offset 4]
        }
        d3.m(var39);
        var39.v0.b(this.Z, "Activity created with referrer");
        boolean var85 = this.n0.q.q.Z.s(0, a1.H0);
        if (var85 == null || var85 == 0) {
            // jump to target [offset 38]
        }
        if (var47 == null || var47 == 0) {
            // jump to target [offset 9]
        }
        this.n0.q.p(this.Y, "_cmp", var47);
        this.n0.q.A0.a(var47, this.Y);
        d3.m(var39);
        var39.v0.b(this.Z, "Referrer does not contain valid parameters");
        Class var96 = this.n0.q.q.t0.getClass();
        long var97 = System.currentTimeMillis();
        this.n0.q.s("auto", "_ldl", 0, 1, var97, "_cmp");
        return;
        boolean var100 = 0.contains("gclid");
        if (var100 == null || var100 == 0) {
            // jump to target [offset 60]
        }
        boolean var104 = 0.contains("utm_campaign");
        if (var104 != null && var104 != 0) {
            // jump to target [offset 30]
        }
        boolean var108 = 0.contains("utm_source");
        if (var108 != null && var108 != 0) {
            // jump to target [offset 24]
        }
        boolean var112 = 0.contains("utm_medium");
        if (var112 != null && var112 != 0) {
            // jump to target [offset 18]
        }
        boolean var116 = 0.contains("utm_term");
        if (var116 != null && var116 != 0) {
            // jump to target [offset 10]
        }
        boolean var120 = 0.contains("utm_content");
        // ... (26 additional opcodes)
    }
}
