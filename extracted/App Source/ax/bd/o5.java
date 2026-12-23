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
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        this.n0 = p0;
        return;
    }

    public final void run() {
        this.n0.q.i();
        d3.k(this.n0.q.q.r0);
        boolean var1 = TextUtils.isEmpty(this.Z);
        if (var1) {
        } else {
            boolean var2 = this.Z.contains("gclid");
            if (!var2) {
                boolean var3 = this.Z.contains("gbraid");
                if (var3) { break; }
                boolean var4 = this.Z.contains("utm_campaign");
                if (var4) { break; }
                boolean var5 = this.Z.contains("utm_source");
                if (var5) { break; }
                boolean var6 = this.Z.contains("utm_medium");
                if (var6) { break; }
                boolean var7 = this.Z.contains("utm_id");
                if (var7) { break; }
                boolean var8 = this.Z.contains("dclid");
                if (var8) { break; }
                boolean var9 = this.Z.contains("srsltid");
                if (var9) { break; }
                boolean var10 = this.Z.contains("sfmc_id");
                if (var10) { break; }
                d3.m(this.n0.q.q.r0.q.o0);
                this.n0.q.q.r0.q.o0.v0.a("Activity created with data 'referrer' without required params");
                continue;
            } else {
                String var12 = "https://google.com/search?".concat(this.Z);
                Uri var13 = Uri.parse(var12);
                Bundle var14 = this.n0.q.q.r0.j0(var13);
                if (var14 != null) {
                    var14.putString("_cis", "referrer");
                }
                if (this.q) {
                    d3.k(this.n0.q.q.r0);
                    Bundle var15 = this.n0.q.q.r0.j0(this.X);
                    if (var15 != null) {
                        var15.putString("_cis", "intent");
                        boolean var16 = var15.containsKey("gclid");
                        if (!var16) {
                            if (var14 != null) {
                                boolean var17 = var14.containsKey("gclid");
                                if (!var17) { break; }
                                String var18 = var14.getString("gclid");
                                StringBuilder var19 = new StringBuilder("gclid=");
                                var19.append(var18);
                                String var20 = var19.toString();
                                var15.putString("_cer", var20);
                            } else {
                            }
                        }
                        this.n0.q.p(this.Y, "_cmp", var15);
                        this.n0.q.A0.a(var15, this.Y);
                    } else {
                    }
                }
                boolean var21 = TextUtils.isEmpty(this.Z);
                if (var21) {
                } else {
                    d3.m(this.n0.q.q.o0);
                    this.n0.q.q.o0.v0.b(this.Z, "Activity created with referrer");
                    boolean var22 = this.n0.q.q.Z.s(null, a1.H0);
                    if (var22) {
                        if (var14 != null) {
                            this.n0.q.p(this.Y, "_cmp", var14);
                            this.n0.q.A0.a(var14, this.Y);
                        } else {
                            d3.m(this.n0.q.q.o0);
                            this.n0.q.q.o0.v0.b(this.Z, "Referrer does not contain valid parameters");
                        }
                        Class var23 = this.n0.q.q.t0.getClass();
                        long var24 = System.currentTimeMillis();
                        this.n0.q.s("auto", "_ldl", null, true, var24, "_cmp");
                        return;
                    }
                    boolean var25 = this.Z.contains("gclid");
                    if (!var25) { break; }
                    boolean var26 = this.Z.contains("utm_campaign");
                    if (!var26) {
                        boolean var27 = this.Z.contains("utm_source");
                        if (!var27) {
                            boolean var28 = this.Z.contains("utm_medium");
                            if (!var28) {
                                boolean var29 = this.Z.contains("utm_term");
                                if (var29) { break; }
                                boolean var30 = this.Z.contains("utm_content");
                                if (!var30) { break; }
                            }
                        }
                    }
                    boolean var31 = TextUtils.isEmpty(this.Z);
                    if (!var31) {
                        Class var32 = this.n0.q.q.t0.getClass();
                        long var33 = System.currentTimeMillis();
                        this.n0.q.s("auto", "_ldl", this.Z, true, var33, "_cmp");
                    }
                }
                return;
                d3.m(this.n0.q.q.o0);
                this.n0.q.q.o0.v0.a("Activity created with data 'referrer' without required params");
                return;
            }
        }
        d3.m(this.n0.q.q.o0);
        this.n0.q.q.o0.o0.b(var11, "Throwable caught in handleReferrerForOnActivityCreated");
        return;
    }
}
