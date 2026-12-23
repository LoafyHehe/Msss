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
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p0;
        return;
    }

    public final void run() {
        boolean var1 = "_cmp".equals(this.q.q);
        if (var1) {
            if (this.q.X != null) {
                int var2 = this.q.X.q.size();
                if (var2 == 0) {
                } else {
                    String var3 = this.q.X.q.getString("_cis");
                    boolean var4 = "referrer broadcast".equals(var3);
                    if (!var4) {
                        boolean var5 = "referrer API".equals(var3);
                        if (!var5) { break; }
                    }
                    w1 var6 = this.Y.e.b();
                    String var7 = this.q.toString();
                    var6.u0.b(var7, "Event has been filtered ");
                    h0 var8 = new h0("_cmpx", this.q.X, this.q.Y, this.q.Z, r8);
                }
            }
        }
        b9.T(this.Y.e.q);
        boolean var9 = TextUtils.isEmpty(this.X.q);
        if (var9) {
        } else {
            Object var10 = this.Y.e.q.s0.c(this.X.q);
        }
        if (var10 != null) {
            b9.T(this.Y.e.p0);
            Bundle var11 = var8.X.u();
            HashMap var12 = e9.T(true, var11);
            String var13 = k0.l(var8.q, m4.Z, m4.X);
            if (var13 != null) {
            } else {
            }
            b var14 = new b(var12, var8.q, var8.Z, r11);
            boolean var15 = var10.a(var14);
            if (!var15) {
            } else {
                boolean var16 = var10.c.b.equals(var10.c.a);
                if (!var16) {
                    w1 var17 = this.Y.e.b();
                    var17.w0.b(var8.q, "EES edited event");
                    b9.T(this.Y.e.p0);
                    h0 var18 = e9.m(var10.c.b);
                    this.Y.e.A();
                    this.Y.e.j(var18, this.X);
                } else {
                    this.Y.e.A();
                    this.Y.e.j(var8, this.X);
                }
                boolean var19 = var10.c.c.isEmpty();
                if (!var19) {
                    int var20 = var10.c.c.size();
                    if (0 < var20) {
                        Object var21 = var10.c.c.get(0);
                        w1 var22 = this.Y.e.b();
                        var22.w0.b(var21.a, "EES logging created event");
                        b9.T(this.Y.e.p0);
                        h0 var23 = e9.m(var21);
                        this.Y.e.A();
                        this.Y.e.j(var23, this.X);
                        continue;
                    }
                }
                return;
                w1 var24 = this.Y.e.b();
                var24.o0.c("EES error. appId, eventName", this.X.X, var19);
            }
            w1 var25 = this.Y.e.b();
            var25.w0.b(var8.q, "EES was not applied to event");
            this.Y.e.A();
            this.Y.e.j(var8, this.X);
            return;
        }
        w1 var26 = this.Y.e.b();
        var26.w0.b(this.X.q, "EES not loaded for");
        this.Y.e.A();
        this.Y.e.j(var8, this.X);
        return;
    }
}
