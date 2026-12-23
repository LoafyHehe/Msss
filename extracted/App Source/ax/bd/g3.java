// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.g3 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;

public final class g3 implements Runnable {

    public final Object X;
    public final Object Y;
    public final byte q;

    public g3(e4 p0, l9 p1) {
        this.q = 0;
        super();
        this.X = p1;
        this.Y = p0;
        return;
    }

    public g3(q7 p0, b9 p1, Runnable p2) {
        this.q = 2;
        super();
        this.X = p1;
        this.Y = p2;
        return;
    }

    public g3(z5 p0, Bundle p1) {
        this.q = 1;
        super();
        this.X = p0;
        this.Y = p1;
        return;
    }

    public final void run() {
        switch (this.q) { /* cases omitted */ }
        this.X.A();
        z2 var1 = this.X.c();
        var1.i();
        if (this.X.y0 == null) {
            ArrayList var2 = new ArrayList();
            this.X.y0 = var2;
        }
        boolean var3 = var2.add(this.Y);
        this.X.q();
        return;
        boolean var4 = this.Y.isEmpty();
        if (var4) {
        } else {
            d3.k(this.X.q.n0);
            Bundle var5 = this.X.q.n0.H0.a();
            Bundle var6 = new Bundle(var5);
            Set var7 = this.Y.keySet();
            Iterator var8 = var7.iterator();
            boolean var9 = var8.hasNext();
            if (var9) {
                Object var10 = var8.next();
                Object var11 = this.Y.get(var10);
                if (var11 != null) {
                    if (!(var11 instanceof String)) {
                        if (!(var11 instanceof Long)) {
                            if (!(var11 instanceof Double)) {
                                d3.k(this.X.q.r0);
                                boolean var12 = j9.s0(var11);
                                if (!var12) { break; }
                                j9.y(this.X.F0, null, 27, null, null, 0);
                                d3.m(this.X.q.o0);
                                this.X.q.o0.t0.c("Invalid default event parameter type. Name, value", var10, var11);
                                continue;
                            }
                        }
                    }
                }
                boolean var13 = j9.I(var10);
                if (var13) {
                    d3.m(this.X.q.o0);
                    this.X.q.o0.t0.b(var10, "Invalid default event parameter name. Name");
                    continue;
                }
                if (var11 == null) {
                    var6.remove(var10);
                    continue;
                }
                d3.k(this.X.q.r0);
                Class var14 = this.X.q.Z.getClass();
                boolean var15 = this.X.q.r0.t0("param", var10, 500, var11);
                if (!var15) { continue; }
                this.X.q.r0.x(var6, var10, var11);
                continue;
            }
            d3.k(this.X.q.r0);
            d3.k(this.X.q.Z.q.r0);
            boolean var16 = this.X.q.Z.q.r0.P(201500000);
            if (var16) {
            } else {
            }
            int var17 = var6.size();
            if (var17 <= 25) {
            } else {
                Set var18 = var6.keySet();
                TreeSet var19 = new TreeSet(var18);
                Iterator var20 = var19.iterator();
                boolean var21 = var20.hasNext();
                if (var21) {
                    Object var22 = var20.next();
                    if ((r8 + 0) > 25) {
                        var6.remove(var22);
                    }
                    continue;
                }
                d3.k(this.X.q.r0);
                j9.y(this.X.F0, null, 26, null, null, 0);
                d3.m(this.X.q.o0);
                this.X.q.o0.t0.a("Too many default event parameters set. Discarding beyond event parameter limit");
            }
        }
        d3.k(this.X.q.n0);
        this.X.q.n0.H0.b(var6);
        boolean var23 = this.Y.isEmpty();
        if (var23) {
            boolean var24 = this.X.q.Z.s(null, a1.X0);
            if (!var24) { break; }
        }
        k7 var25 = this.X.q.o();
        var25.n(var6);
        return;
        0.e.A();
        z2 var26 = 0.e.c();
        var26.i();
        0.e.l0();
        k.g(var6);
        k.d(var6.q);
        l var27 = 0.e.e0();
        boolean var28 = var27.s(null, a1.A0);
        if (var28) {
            c var29 = 0.e.g();
            Class var30 = var29.getClass();
            long var31 = System.currentTimeMillis();
            l var32 = 0.e.e0();
            int var33 = var32.q(null, a1.j0);
            l var34 = 0.e.e0();
            Object var35 = a1.e.a(null);
            long var36 = var35.longValue();
            if (0 >= var33) { break; }
            boolean var37 = 0.e.G((var31 - var36), a1.A0, 0);
            if (!var37) { break; }
            continue;
        }
        l var38 = 0.e.e0();
        Object var39 = a1.l.a(null);
        int var40 = var39.intValue();
        if (0 < 0) {
            boolean var41 = 0.e.G(0L, 26, var6.q);
            if (var41) {
                continue;
            }
        }
        l var42 = 0.e.e0();
        boolean var43 = var42.s(null, a1.B0);
        if (var43) {
            z2 var44 = 0.e.c();
            var44.i();
            0.e.F();
        }
        int var45 = c.d(var6.N0);
        0.e.s0.i();
        if (var45 == 2) {
            boolean var46 = p8.l(var6.q);
            if (var46) {
            } else {
                b9.T(0.e.s0.X.q);
                f4 var47 = 0.e.s0.X.q.u(var6.q);
                if (var47 != null) {
                    boolean var48 = var47.E();
                    if (var48) {
                        o4 var49 = var47.F();
                        String var50 = var49.r();
                        boolean var51 = var50.isEmpty();
                        if (!var51) {
                            w1 var52 = 0.e.b();
                            var52.w0.b(var6.q, "[sgtm] Going background, trigger client side upload. appId");
                            c var53 = 0.e.g();
                            Class var54 = var53.getClass();
                            long var55 = System.currentTimeMillis();
                            0.e.r(var55, "[sgtm] Going background, trigger client side upload. appId", var6.q);
                        }
                    }
                }
            }
        }
        return;
    }
}
