// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.i6;
import ax.xc.j3;

public final class d extends c {

    public final j3 g;
    public final e h;

    public d(e p0, String p1, int p2, j3 p3) {
        this.h = p0;
        super(p1, p2);
        this.g = p3;
        return;
    }

    public final int a() {
        int var1 = this.g.r();
        return var1;
    }

    public final boolean b() {
        return true;
    }

    public final boolean g(Long p0, Long p1, i6 p2, boolean p3) {
        jc.a();
        boolean var1 = this.h.q.Z.s(this.a, a1.E0);
        boolean var2 = this.g.u();
        boolean var3 = this.g.v();
        boolean var4 = this.g.x();
        if (!var2) {
            if (!var3) {
                if (!var4) { break; }
            }
        }
        if (p3) {
            if (0 == 0) {
                d3.m(this.h.q.o0);
                Integer var5 = Integer.valueOf(this.b);
                boolean var6 = this.g.q();
                if (var6) {
                    int var7 = this.g.r();
                    Integer var8 = Integer.valueOf(var7);
                } else {
                }
                this.h.q.o0.w0.c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", var5, null);
                return true;
            }
        }
        e3 var9 = this.g.t();
        boolean var10 = var9.v();
        boolean var11 = p2.v();
        if (var11) {
            boolean var12 = var9.s();
            if (!var12) {
                d3.m(this.h.q.o0);
                String var13 = p2.s();
                String var14 = this.h.q.s0.c(var13);
                this.h.q.o0.r0.b(var14, "No number filter for long property. property");
            } else {
                long var15 = p2.w();
                h3 var16 = var9.t();
                BigDecimal var17 = new BigDecimal(var15, var4);
                Boolean var18 = c.f(var17, var16, 0L, r13);
                Boolean var19 = c.d(var18, var10);
                boolean var20 = p2.z();
                if (var20) {
                    boolean var21 = var9.s();
                    if (!var21) {
                        d3.m(this.h.q.o0);
                        String var22 = p2.s();
                        String var23 = this.h.q.s0.c(var22);
                        this.h.q.o0.r0.b(var23, "No number filter for double property. property");
                        continue;
                    }
                    double var24 = p2.A();
                    h3 var25 = var9.t();
                    BigDecimal var26 = new BigDecimal(var24, var4);
                    double var27 = Math.ulp(var24, var4);
                    Boolean var28 = c.f(var26, var25, var27, var4);
                    Boolean var29 = c.d(var28, var10);
                } else {
                    boolean var30 = p2.t();
                    if (var30) {
                        boolean var31 = var9.q();
                        if (!var31) {
                            boolean var32 = var9.s();
                            if (!var32) {
                                d3.m(this.h.q.o0);
                                String var33 = p2.s();
                                String var34 = this.h.q.s0.c(var33);
                                this.h.q.o0.r0.b(var34, "No string or number filter defined. property");
                                continue;
                            }
                            String var35 = p2.u();
                            boolean var36 = e9.J(var35);
                            if (var36) {
                                String var37 = p2.u();
                                h3 var38 = var9.t();
                                boolean var39 = e9.J(var37);
                                if (var39) { break; }
                                BigDecimal var40 = new BigDecimal(var37);
                                Boolean var41 = c.f(var40, var38, 0L, r13);
                                Boolean var42 = c.d(var41, var10);
                            } else {
                                d3.m(this.h.q.o0);
                                String var43 = p2.s();
                                String var44 = this.h.q.s0.c(var43);
                                String var45 = p2.u();
                                this.h.q.o0.r0.c("Invalid user property value for Numeric number filter. property, value", var44, var45);
                                continue;
                                String var46 = p2.u();
                                m3 var47 = var9.r();
                                d3.m(this.h.q.o0);
                                Boolean var48 = c.e(var46, var47, this.h.q.o0);
                                Boolean var49 = c.d(var48, var10);
                                d3.m(this.h.q.o0);
                                String var50 = p2.s();
                                String var51 = this.h.q.s0.c(var50);
                                this.h.q.o0.r0.b(var51, "User property has no value, property");
                                continue;
                            }
                        }
                    }
                }
            }
        }
        d3.m(this.h.q.o0);
        if (0 == 0) {
        } else {
        }
        this.h.q.o0.w0.b(null, "Property filter result");
        if (0 == 0) {
            return false;
        }
        this.c = Boolean.TRUE;
        if (var4) {
            boolean var52 = 0.booleanValue();
            if (!var52) { break; }
        }
        if (p3) {
            boolean var53 = this.g.u();
            if (!var53) { break; }
        }
        this.d = null;
        boolean var54 = 0.booleanValue();
        if (var54) {
            if (0 != 0) {
                boolean var55 = p2.q();
                if (var55) {
                    long var56 = p2.r();
                    if (p0 != null) {
                        long var57 = p0.longValue();
                    }
                    if (var1) {
                        boolean var58 = this.g.u();
                        if (var58) {
                            boolean var59 = this.g.v();
                            if (!var59) {
                                if (p1 == null) { break; }
                                long var60 = p1.longValue();
                            }
                        }
                    }
                    boolean var61 = this.g.v();
                    if (var61) {
                        Long var62 = Long.valueOf(var60, 0);
                        this.f = var62;
                    } else {
                        Long var63 = Long.valueOf(var60, 0);
                        this.e = var63;
                    }
                }
            }
        }
        return true;
    }
}
