// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.xc.c3;
import ax.xc.k5;

public final class b extends c {

    public final c3 g;
    public final e h;

    public b(e p0, String p1, int p2, c3 p3) {
        this.h = p0;
        super(p1, p2);
        this.g = p3;
        return;
    }

    public final int a() {
        int var1 = this.g.r();
        return var1;
    }

    public final boolean c() {
        boolean var1 = this.g.w();
        return var1;
    }

    public final boolean g(Long p0, Long p1, k5 p2, long p3, d0 p4, boolean p5) {
        jc.a();
        boolean var1 = this.h.q.Z.s(this.a, a1.G0);
        boolean var2 = this.g.B();
        if (var2) {
        } else {
        }
        d3.m(this.h.q.o0);
        String var3 = this.h.q.o0.o();
        boolean var4 = Log.isLoggable(var3, 2);
        if (var4) {
            d3.m(this.h.q.o0);
            Integer var5 = Integer.valueOf(this.b);
            boolean var6 = this.g.q();
            if (var6) {
                int var7 = this.g.r();
                Integer var8 = Integer.valueOf(var7);
            } else {
            }
            String var9 = this.g.s();
            String var10 = this.h.q.s0.a(var9);
            this.h.q.o0.w0.d("Evaluating filter. audience, filter, event", var5, null, var10);
            d3.m(this.h.q.o0);
            b9.T(this.h.X.p0);
            StringBuilder var11 = new StringBuilder();
            var11.append("\nevent_filter {\n");
            boolean var12 = this.g.q();
            if (var12) {
                int var13 = this.g.r();
                Integer var14 = Integer.valueOf(var13);
                e9.A(var11, 0, "filter_id", var14);
            } else {
            }
            String var15 = this.g.s();
            String var16 = this.h.X.p0.q.s0.a(var15);
            e9.A(var11, 0, "event_name", var16);
            boolean var17 = this.g.y();
            boolean var18 = this.g.z();
            boolean var19 = this.g.B();
            String var20 = e9.w(var17, var18, var19);
            boolean var21 = var20.isEmpty();
            if (!var21) {
                e9.A(var11, 0, "filter_type", var20);
            }
            boolean var22 = this.g.w();
            if (var22) {
                h3 var23 = this.g.x();
                e9.B(var11, 1, "event_count_filter", var23);
            }
            int var24 = this.g.u();
            if (var24 > 0) {
                var11.append("  filters {\n");
                List var25 = this.g.t();
                Iterator var26 = var25.iterator();
                boolean var27 = var26.hasNext();
                if (var27) {
                    Object var28 = var26.next();
                    this.h.X.p0.t(var11, 2, var28);
                    continue;
                }
            }
            e9.u(var11, 1);
            var11.append("}\n}\n");
            String var29 = var11.toString();
            this.h.q.o0.w0.b(var29, "Filter definition");
        }
        boolean var30 = this.g.q();
        if (var30) {
            int var31 = this.g.r();
            if (var31 <= 256) { break; }
        }
        boolean var32 = this.g.y();
        boolean var33 = this.g.z();
        boolean var34 = this.g.B();
        if (!var32) {
            if (!var33) {
                if (!var34) { break; }
            }
        }
        if (p5) {
            if (0 == 0) {
                d3.m(this.h.q.o0);
                Integer var35 = Integer.valueOf(this.b);
                boolean var36 = this.g.q();
                if (var36) {
                    int var37 = this.g.r();
                    Integer var38 = Integer.valueOf(var37);
                }
                this.h.q.o0.w0.c("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", var35, var38);
                return true;
            }
        }
        String var39 = p2.t();
        boolean var40 = this.g.w();
        if (var40) {
            h3 var41 = this.g.x();
            BigDecimal var42 = new BigDecimal(p3, r8);
            Boolean var43 = c.f(var42, var41, 0L, this.b);
            if (var43 == null) {
            } else {
                boolean var44 = var43.booleanValue();
                if (!var44) {
                    continue;
                }
                HashSet var45 = new HashSet();
                List var46 = this.g.t();
                Iterator var47 = var46.iterator();
                boolean var48 = var47.hasNext();
                if (var48) {
                    Object var49 = var47.next();
                    String var50 = var49.x();
                    boolean var51 = var50.isEmpty();
                    if (var51) {
                        d3.m(this.h.q.o0);
                        String var52 = this.h.q.s0.a(var39);
                        this.h.q.o0.r0.b(var52, "null or empty param name in filter. event");
                        continue;
                    }
                    String var53 = var49.x();
                    boolean var54 = var45.add(var53);
                    continue;
                }
                a var55 = new a();
                List var56 = p2.q();
                Iterator var57 = var56.iterator();
                boolean var58 = var57.hasNext();
                if (var58) {
                    Object var59 = var57.next();
                    String var60 = var59.r();
                    boolean var61 = var45.contains(var60);
                    if (!var61) { continue; }
                    boolean var62 = var59.u();
                    if (var62) {
                        String var63 = var59.r();
                        boolean var64 = var59.u();
                        if (var64) {
                            long var65 = var59.v();
                            Long var66 = Long.valueOf(var65, r18);
                        } else {
                        }
                        Object var67 = var55.put(var63, null);
                        continue;
                    }
                    boolean var68 = var59.y();
                    if (var68) {
                        String var69 = var59.r();
                        boolean var70 = var59.y();
                        if (var70) {
                            double var71 = var59.z();
                            Double var72 = Double.valueOf(var71, r18);
                        } else {
                        }
                        Object var73 = var55.put(var69, null);
                        continue;
                    }
                    boolean var74 = var59.s();
                    if (var74) {
                        String var75 = var59.r();
                        String var76 = var59.t();
                        Object var77 = var55.put(var75, var76);
                        continue;
                    }
                    d3.m(this.h.q.o0);
                    String var78 = this.h.q.s0.a(var39);
                    String var79 = var59.r();
                    String var80 = this.h.q.s0.b(var79);
                    this.h.q.o0.r0.c("Unknown value for param. event, param", var78, var80);
                    continue;
                }
                List var81 = this.g.t();
                Iterator var82 = var81.iterator();
                boolean var83 = var82.hasNext();
                if (var83) {
                    Object var84 = var82.next();
                    boolean var85 = var84.u();
                    if (var85) {
                        boolean var86 = var84.v();
                        if (var86) {
                        } else {
                        }
                    }
                    String var87 = var84.x();
                    boolean var88 = var87.isEmpty();
                    if (var88) {
                        d3.m(this.h.q.o0);
                        String var89 = this.h.q.s0.a(var39);
                        this.h.q.o0.r0.b(var89, "Event has empty param name. event");
                        continue;
                    }
                    Object var90 = var55.get(var87);
                    if ((var90 instanceof Long)) {
                        boolean var91 = var84.s();
                        if (!var91) {
                            d3.m(this.h.q.o0);
                            String var92 = this.h.q.s0.a(var39);
                            String var93 = this.h.q.s0.b(var87);
                            this.h.q.o0.r0.c("No number filter for long param. event, param", var92, var93);
                            continue;
                        }
                        long var94 = var90.longValue();
                        h3 var95 = var84.t();
                        BigDecimal var96 = new BigDecimal(var94, var91);
                        Boolean var97 = c.f(var96, var95, 0L, var91);
                        if (var97 == null) {
                            continue;
                        }
                        boolean var98 = var97.booleanValue();
                        if (var98 == 0) {
                            continue;
                        }
                        continue;
                    }
                    if ((var90 instanceof Double)) {
                        boolean var99 = var84.s();
                        if (!var99) {
                            d3.m(this.h.q.o0);
                            String var100 = this.h.q.s0.a(var39);
                            String var101 = this.h.q.s0.b(var87);
                            this.h.q.o0.r0.c("No number filter for double param. event, param", var100, var101);
                            continue;
                        }
                    }
                }
            }
        }
        // ... (182 additional opcodes)
    }
}
