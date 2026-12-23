// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.z3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class z3 implements Runnable {

    public final String X;
    public final j8 Y;
    public final k1 Z;
    public final e4 q;

    public z3(e4 p0, String p1, j8 p2, k1 p3) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        new Object().Z = p3;
        return;
    }

    public final void run() {
        this.q.e.A();
        z2 var2 = this.q.e.c();
        var2.i();
        this.q.e.l0();
        b9.T(this.q.e.Y);
        Object var6 = a1.B.a(0);
        int var7 = var6.intValue();
        List var8 = this.q.e.Y.n(this.X, this.Y, var7);
        new ArrayList();
        Iterator var10 = var8.iterator();
        boolean var11 = var10.hasNext();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 359]
        }
        Object var15 = var10.next();
        boolean var16 = this.q.e.s(this.X, var15.c);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 20]
        }
        w1 var20 = this.q.e.b();
        Long var21 = Long.valueOf(var15.a, r12);
        var20.w0.d("[sgtm] batch skipped due to destination in backoff. appId, rowId, url", this.X, var21, var15.c);
        if (var15.c.i > 0) {
            // jump to target [offset 5]
        }
        Object var26 = a1.z.a(0);
        int var27 = var26.intValue();
        if (var15.c.i <= var27) {
            // jump to target [offset 5]
        }
        Object var31 = a1.x.a(0);
        long var32 = var31.longValue();
        Object var33 = a1.y.a(0);
        long var34 = var33.longValue();
        long var35 = Math.min(var32, r14, var34, this.X);
        c var36 = this.q.e.g();
        Class var37 = var36.getClass();
        long var38 = System.currentTimeMillis();
        if (var36 < 0) {
            // jump to target [offset 224]
        }
        new Bundle();
        Set var43 = this.X.d.entrySet();
        Iterator var44 = var43.iterator();
        boolean var45 = var44.hasNext();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 24]
        }
        Object var49 = var44.next();
        Object var50 = var49.getKey();
        Object var51 = var49.getValue();
        new Bundle().putString(var50, var51);
        byte[] var53 = this.X.b.e();
        new h8(this.X.a, r19, var53, this.X.c, new Bundle(), this.X.e.q, this.X.g, r25, "");
        q5 var55 = s5.x();
        c9 var56 = e9.Q(var55, new h8(this.X.a, r19, var53, this.X.c, new Bundle(), this.X.e.q, this.X.g, r25, "").X);
        int var57 = var56.X.r();
        if (0 >= var57) {
            // jump to target [offset 56]
        }
        u5 var61 = var56.X.s(0);
        c9 var62 = var61.k();
        c var63 = this.q.e.g();
        Class var64 = var63.getClass();
        long var65 = System.currentTimeMillis();
        var62.g();
        var62.X.g0(var65, this.X.c);
        var56.g();
        g9 var69 = var62.i();
        var56.X.z(0, var69);
        g9 var71 = var56.i();
        byte[] var72 = var71.e();
        new h8(this.X.a, r19, var53, this.X.c, new Bundle(), this.X.e.q, this.X.g, r25, "").X = var72;
        w1 var74 = this.q.e.b();
        String var75 = var74.o();
        boolean var76 = Log.isLoggable(var75, 2);
        if (var76 == null || var76 == 0) {
            // jump to target [offset 19]
        }
        b9.T(this.q.e.p0);
        g9 var81 = var56.i();
        String var82 = this.q.e.p0.G(var81);
        new h8(this.X.a, r19, var53, this.X.c, new Bundle(), this.X.e.q, this.X.g, r25, "").p0 = var82;
        boolean var84 = new ArrayList().add(new h8(this.X.a, r19, var53, this.X.c, new Bundle(), this.X.e.q, this.X.g, r25, ""));
        w1 var85 = this.q.e.b();
        var85.r0.b(this.X, "Failed to parse queued batch. appId");
        w1 var87 = this.q.e.b();
        Long var88 = Long.valueOf(var62.X, this.X.g);
        Long var89 = Long.valueOf(var56.X, this.X.c);
        var87.w0.d("[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis", this.X, var88, var89);
        new l8(new ArrayList());
        this.Z.A0(new l8(new ArrayList()));
        w1 var93 = this.q.e.b();
        int var94 = new l8(new ArrayList()).q.size();
        Integer var95 = Integer.valueOf(var94);
        var93.w0.c("[sgtm] Sending queued upload batches to client. appId, count", var88, var95);
        w1 var97 = this.q.e.b();
        var97.o0.c("[sgtm] Failed to return upload batches for app", var88, var93.w0);
        return;
    }
}
