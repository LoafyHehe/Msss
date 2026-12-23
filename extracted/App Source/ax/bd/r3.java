// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.r3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class r3 implements Runnable {

    public final l9 X;
    public final e4 Y;
    public final h0 q;

    public r3(e4 p0, h0 p1, l9 p2) {
        new Object();
        new Object().q = p1;
        new Object().X = p2;
        new Object().Y = p0;
        return;
    }

    public final void run() {
        boolean var1 = "_cmp".equals(this.q.q);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 64]
        }
        if (this.q.X == null || this.q.X == 0) {
            // jump to target [offset 60]
        }
        int var8 = this.q.X.q.size();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        String var12 = this.q.X.q.getString("_cis");
        boolean var13 = "referrer broadcast".equals(var12);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 10]
        }
        boolean var17 = "referrer API".equals(var12);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 29]
        }
        w1 var21 = this.Y.e.b();
        String var22 = this.q.toString();
        var21.u0.b(var22, "Event has been filtered ");
        new h0("_cmpx", this.q.X, this.q.Y, this.q.Z, r8);
        b9.T(this.Y.e.q);
        boolean var26 = TextUtils.isEmpty(this.X.q);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 4]
        }
        Object var30 = 0.s0.c(this.X.q);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 171]
        }
        b9.T(this.Y.e.p0);
        Bundle var35 = new h0("_cmpx", this.q.X, this.q.Y, this.q.Z, r8).X.u();
        HashMap var36 = e9.T(1, var35);
        String var37 = k0.l(new h0("_cmpx", this.q.X, this.q.Y, this.q.Z, r8).q, m4.Z, m4.X);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 3]
        }
        new b(var36, new h0("_cmpx", this.q.X, this.q.Y, this.q.Z, r8).q, new h0("_cmpx", this.q.X, this.q.Y, this.q.Z, r8).Z, r11);
        boolean var42 = var30.a(new b(var36, new h0("_cmpx", this.q.X, this.q.Y, this.q.Z, r8).q, new h0("_cmpx", this.q.X, this.q.Y, this.q.Z, r8).Z, r11));
        if (var42 != null && var42 != 0) {
            // jump to target [offset 3]
        }
        boolean var46 = var30.c.b.equals(var30.c.a);
        if (var46 != null && var46 != 0) {
            // jump to target [offset 29]
        }
        w1 var50 = this.Y.e.b();
        var50.w0.b(new h0("_cmpx", this.q.X, this.q.Y, this.q.Z, r8).q, "EES edited event");
        b9.T(this.Y.e.p0);
        h0 var53 = e9.m(var30.c.b);
        this.Y.e.A();
        this.Y.e.j(var53, this.X);
        this.Y.e.A();
        this.Y.e.j(var50.w0, this.X);
        boolean var58 = var30.c.c.isEmpty();
        if (var58 != null && var58 != 0) {
            // jump to target [offset 46]
        }
        int var62 = var30.c.c.size();
        if (0 >= var62) {
            // jump to target [offset 37]
        }
        Object var66 = var30.c.c.get(0);
        w1 var67 = this.Y.e.b();
        var67.w0.b(var66.a, "EES logging created event");
        b9.T(this.Y.e.p0);
        h0 var70 = e9.m(var66);
        this.Y.e.A();
        this.Y.e.j(var70, this.X);
        return;
        w1 var74 = this.Y.e.b();
        var74.o0.c("EES error. appId, eventName", this.X.X, var30.c.c);
        w1 var76 = this.Y.e.b();
        var76.w0.b(var30.c.c, "EES was not applied to event");
        this.Y.e.A();
        this.Y.e.j(var62, this.X);
        return;
        w1 var81 = this.Y.e.b();
        var81.w0.b(this.X.q, "EES not loaded for");
        this.Y.e.A();
        this.Y.e.j(var62, this.X);
        return;
    }
}
