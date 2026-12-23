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
        super();
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        this.Z = p3;
        return;
    }

    public final void run() {
        this.q.e.A();
        z2 var1 = this.q.e.c();
        var1.i();
        this.q.e.l0();
        b9.T(this.q.e.Y);
        Object var2 = a1.B.a(null);
        int var3 = var2.intValue();
        List var4 = this.q.e.Y.n(this.X, this.Y, var3);
        ArrayList var5 = new ArrayList();
        Iterator var6 = var4.iterator();
        boolean var7 = var6.hasNext();
        if (var7) {
            Object var8 = var6.next();
            boolean var9 = this.q.e.s(this.X, var8.c);
            if (!var9) {
                w1 var10 = this.q.e.b();
                Long var11 = Long.valueOf(var8.a, r12);
                var10.w0.d("[sgtm] batch skipped due to destination in backoff. appId, rowId, url", this.X, var11, var8.c);
                continue;
            }
            if (var8.i <= 0) {
            } else {
                Object var12 = a1.z.a(null);
                int var13 = var12.intValue();
                if (var8.i > var13) {
                } else {
                    Object var14 = a1.x.a(null);
                    long var15 = var14.longValue();
                    Object var16 = a1.y.a(null);
                    long var17 = var16.longValue();
                    long var18 = Math.min((var15 * (1L << (var8.i + var8.i))), r14, var17, this.X);
                    c var19 = this.q.e.g();
                    Class var20 = var19.getClass();
                    long var21 = System.currentTimeMillis();
                    if (var19 >= 0) {
                        Bundle var22 = new Bundle();
                        Set var23 = var8.d.entrySet();
                        Iterator var24 = var23.iterator();
                        boolean var25 = var24.hasNext();
                        if (var25) {
                            Object var26 = var24.next();
                            Object var27 = var26.getKey();
                            Object var28 = var26.getValue();
                            var22.putString(var27, var28);
                            continue;
                        }
                        byte[] var29 = var8.b.e();
                        h8 var30 = new h8(var8.a, r19, var29, var8.c, var22, var8.e.q, var8.g, r25, "");
                        q5 var31 = s5.x();
                        c9 var32 = e9.Q(var31, var30.X);
                        int var33 = var32.X.r();
                        if (0 < var33) {
                            u5 var34 = var32.X.s(0);
                            c9 var35 = var34.k();
                            c var36 = this.q.e.g();
                            Class var37 = var36.getClass();
                            long var38 = System.currentTimeMillis();
                            var35.g();
                            var35.X.g0(var38, var8.c);
                            var32.g();
                            g9 var39 = var35.i();
                            var32.X.z(0, var39);
                            continue;
                        }
                        g9 var40 = var32.i();
                        byte[] var41 = var40.e();
                        var30.X = var41;
                        w1 var42 = this.q.e.b();
                        String var43 = var42.o();
                        boolean var44 = Log.isLoggable(var43, 2);
                        if (var44) {
                            b9.T(this.q.e.p0);
                            g9 var45 = var32.i();
                            String var46 = this.q.e.p0.G(var45);
                            var30.p0 = var46;
                        }
                        boolean var47 = var5.add(var30);
                        continue;
                        w1 var48 = this.q.e.b();
                        var48.r0.b(this.X, "Failed to parse queued batch. appId");
                        continue;
                    }
                }
            }
            w1 var49 = this.q.e.b();
            Long var50 = Long.valueOf(var8.a, r12);
            Long var51 = Long.valueOf(var8.h, r10);
            var49.w0.d("[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis", this.X, var50, var51);
            continue;
        }
        l8 var52 = new l8(var5);
        this.Z.A0(var52);
        w1 var53 = this.q.e.b();
        int var54 = var52.q.size();
        Integer var55 = Integer.valueOf(var54);
        var53.w0.c("[sgtm] Sending queued upload batches to client. appId, count", this.X, var55);
        w1 var57 = this.q.e.b();
        var57.o0.c("[sgtm] Failed to return upload batches for app", this.X, var56);
        return;
    }
}
