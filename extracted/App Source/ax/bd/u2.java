// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.u2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.a0.a;
import ax.xc.e4;
import ax.xc.f4;
import ax.xc.z3;

public final class u2 extends n8 implements k {

    public final a Z;
    public final a n0;
    public final a o0;
    public final a p0;
    public final a q0;
    public final a r0;
    public final o2 s0;
    public final p2 t0;
    public final a u0;
    public final a v0;
    public final a w0;

    public u2(b9 p0) {
        super(p0);
        a var1 = new a();
        this.Z = var1;
        a var2 = new a();
        this.n0 = var2;
        a var3 = new a();
        this.o0 = var3;
        a var4 = new a();
        this.p0 = var4;
        a var5 = new a();
        this.q0 = var5;
        a var6 = new a();
        this.u0 = var6;
        a var7 = new a();
        this.v0 = var7;
        a var8 = new a();
        this.w0 = var8;
        a var9 = new a();
        this.r0 = var9;
        o2 var10 = new o2(this);
        this.s0 = var10;
        p2 var11 = new p2(this);
        this.t0 = var11;
        return;
    }

    public static final a s(f4 p0) {
        a var1 = new a();
        m9 var2 = p0.u();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            String var6 = var5.q();
            String var7 = var5.r();
            Object var8 = var1.put(var6, var7);
            continue;
        }
        return var1;
    }

    public static final k4 t(int p0) {
        if ((p0 + p0) != 1) {
            if ((p0 + p0) != 2) {
                if ((p0 + p0) != 3) {
                    if ((p0 + p0) != 4) {
                        return null;
                    }
                    return k4.n0;
                }
                return k4.Z;
            }
            return k4.Y;
        }
        return k4.X;
    }

    public final boolean A(String p0) {
        this.i();
        this.o(p0);
        Object var1 = this.n0.get(p0);
        if (var1 != null) {
            Object var2 = this.n0.get(p0);
            boolean var3 = var2.contains("os_version");
            if (!var3) {
                Object var4 = this.n0.get(p0);
                boolean var5 = var4.contains("device_info");
                if (!var5) {
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean B(String p0) {
        this.i();
        this.o(p0);
        Object var1 = this.n0.get(p0);
        if (var1 != null) {
            Object var2 = this.n0.get(p0);
            boolean var3 = var2.contains("app_instance_id");
            if (var3) {
                return true;
            }
        }
        return false;
    }

    public final boolean C(String p0, k4 p1) {
        this.i();
        this.o(p0);
        z3 var1 = this.D(p0);
        if (var1 == null) {
        } else {
            List var2 = var1.q();
            Iterator var3 = var2.iterator();
            boolean var4 = var3.hasNext();
            if (var4) {
                Object var5 = var3.next();
                int var6 = var5.q();
                k4 var7 = u2.t(var6);
                if (p1 != var7) { continue; }
                int var8 = var5.r();
                if (var8 == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final z3 D(String p0) {
        this.i();
        this.o(p0);
        f4 var1 = this.u(p0);
        if (var1 != null) {
            boolean var2 = var1.C();
            if (!var2) {
            } else {
                z3 var3 = var1.D();
                return var3;
            }
        }
        return null;
    }

    public final String e(String p0, String p1) {
        this.i();
        this.o(p0);
        Object var1 = this.Z.get(p0);
        if (var1 != null) {
            Object var2 = var1.get(p1);
            return var2;
        }
        return null;
    }

    public final i4 m(String p0, k4 p1) {
        this.i();
        this.o(p0);
        z3 var1 = this.D(p0);
        if (var1 == null) {
        } else {
            m9 var2 = var1.v();
            Iterator var3 = var2.iterator();
            boolean var4 = var3.hasNext();
            if (var4) {
                Object var5 = var3.next();
                int var6 = var5.q();
                k4 var7 = u2.t(var6);
                if (var7 != p1) { continue; }
                int var8 = var5.r();
                if ((var8 + var8) != 1) {
                    if ((var8 + var8) != 2) {
                    } else {
                        return i4.Z;
                        return i4.n0;
                    }
                }
            }
        }
        return i4.X;
    }

    public final boolean n(String p0) {
        this.i();
        this.o(p0);
        z3 var1 = this.D(p0);
        if (var1 == null) {
            return false;
        }
        List var2 = var1.q();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            int var6 = var5.q();
            if (var6 != 3) { continue; }
            int var7 = var5.s();
            if (var7 != 3) { continue; }
            return true;
        }
        return false;
    }

    public final void o(String p0) {
        this.j();
        this.i();
        k.d(p0);
        Object var1 = this.q0.get(p0);
        if (var1 == null) {
            b9.T(this.X.Y);
            q var2 = this.X.Y.q0(p0);
            if (var2 == null) {
                Object var3 = this.Z.put(p0, null);
                Object var4 = this.o0.put(p0, null);
                Object var5 = this.n0.put(p0, null);
                Object var6 = this.p0.put(p0, null);
                Object var7 = this.q0.put(p0, null);
                Object var8 = this.u0.put(p0, null);
                Object var9 = this.v0.put(p0, null);
                Object var10 = this.w0.put(p0, null);
                Object var11 = this.r0.put(p0, null);
                return;
            }
            f4 var12 = this.r(p0, var2.a);
            c9 var13 = var12.k();
            this.p(p0, var13);
            g9 var14 = var13.i();
            a var15 = u2.s(var14);
            Object var16 = this.Z.put(p0, var15);
            g9 var17 = var13.i();
            Object var18 = this.q0.put(p0, var17);
            g9 var19 = var13.i();
            this.q(p0, var19);
            String var20 = var13.X.B();
            Object var21 = this.u0.put(p0, var20);
            Object var22 = this.v0.put(p0, var2.b);
            Object var23 = this.w0.put(p0, var2.c);
        }
        return;
    }

    public final void p(String p0, e4 p1) {
        HashSet var1 = new HashSet();
        a var2 = new a();
        a var3 = new a();
        a var4 = new a();
        List var5 = p1.X.A();
        List var6 = DesugarCollections.unmodifiableList(var5);
        Iterator var7 = var6.iterator();
        boolean var8 = var7.hasNext();
        if (var8) {
            Object var9 = var7.next();
            String var10 = var9.q();
            boolean var11 = var1.add(var10);
            continue;
        }
        int var12 = p1.X.v();
        if (0 < var12) {
            d4 var13 = p1.X.w(0);
            c9 var14 = var13.k();
            String var15 = var14.l();
            boolean var16 = var15.isEmpty();
            if (var16) {
                d3.m(this.q.o0);
                this.q.o0.r0.a("EventConfig contained null event name");
            } else {
                String var17 = var14.l();
                String var18 = var14.l();
                String var19 = k0.l(var18, m4.X, m4.Z);
                boolean var20 = TextUtils.isEmpty(var19);
                if (!var20) {
                    var14.g();
                    var14.X.x(var19);
                    p1.g();
                    g9 var21 = var14.i();
                    p1.X.I(0, var21);
                }
                boolean var22 = var14.X.r();
                if (var22) {
                    boolean var23 = var14.X.s();
                    if (var23) {
                        Object var24 = var2.put(var17, Boolean.TRUE);
                    }
                }
                boolean var25 = var14.X.t();
                if (var25) {
                    boolean var26 = var14.X.u();
                    if (var26) {
                        String var27 = var14.l();
                        Object var28 = var3.put(var27, Boolean.TRUE);
                    }
                }
                boolean var29 = var14.X.v();
                if (var29) {
                    int var30 = var14.X.w();
                    if (var30 >= 2) {
                        int var31 = var14.X.w();
                        if (var31 > 65535) {
                        } else {
                            String var32 = var14.l();
                            int var33 = var14.X.w();
                            Integer var34 = Integer.valueOf(var33);
                            Object var35 = var4.put(var32, var34);
                        }
                    }
                    d3.m(this.q.o0);
                    String var36 = var14.l();
                    int var37 = var14.X.w();
                    Integer var38 = Integer.valueOf(var37);
                    this.q.o0.r0.c("Invalid sampling rate. Event name, sample rate", var36, var38);
                }
            }
            continue;
        }
        Object var39 = this.n0.put(p0, var1);
        Object var40 = this.o0.put(p0, var2);
        Object var41 = this.p0.put(p0, var3);
        Object var42 = this.r0.put(p0, var4);
        return;
    }

    public final void q(String p0, f4 p1) {
        int var1 = p1.z();
        if (var1 != 0) {
            d3.m(this.q.o0);
            int var2 = p1.z();
            Integer var3 = Integer.valueOf(var2);
            this.q.o0.w0.b(var3, "EES programs found");
            m9 var4 = p1.y();
            Object var5 = var4.get(0);
            s0 var6 = new s0();
            q3 var7 = new q3(this, p0);
            Object var8 = var6.a.d.a.put("internal.remoteConfig", var7);
            r2 var9 = new r2(this, p0);
            Object var10 = var6.a.d.a.put("internal.appMetadata", var9);
            s2 var11 = new s2(this);
            Object var12 = var6.a.d.a.put("internal.logger", var11);
            var6.b(var5);
            Object var13 = this.s0.d(p0, var6);
            d3.m(this.q.o0);
            j6 var14 = var5.r();
            int var15 = var14.r();
            Integer var16 = Integer.valueOf(var15);
            this.q.o0.w0.c("EES program loaded for appId, activities", p0, var16);
            j6 var17 = var5.r();
            List var18 = var17.q();
            Iterator var19 = var18.iterator();
            boolean var20 = var19.hasNext();
            if (var20) {
                Object var21 = var19.next();
                d3.m(this.q.o0);
                String var22 = var21.q();
                this.q.o0.w0.b(var22, "EES program activity");
                continue;
            }
            return;
            d3.m(this.q.o0);
            this.q.o0.o0.b(p0, "Failed to load EES program. appId");
            return;
        }
        Object var23 = this.s0.e(p0);
        return;
    }

    public final f4 r(String p0, byte[] p1) {
        if (p1 == null) {
            f4 var1 = f4.H();
            return var1;
        }
        e4 var2 = f4.G();
        c9 var3 = e9.Q(var2, p1);
        g9 var4 = var3.i();
        d3.m(this.q.o0);
        boolean var5 = var4.q();
        if (var5) {
            long var6 = var4.r();
            Long var7 = Long.valueOf(var6, r7);
        } else {
            boolean var10 = var4.s();
            if (var10) {
                String var11 = var4.t();
            }
            this.q.o0.w0.c("Parsed config. version, gmp_app_id", null, var11);
            return var4;
            d3.m(this.q.o0);
            v1 var12 = w1.m(p0);
            this.q.o0.r0.c("Unable to merge remote config. appId", var12, var8);
            f4 var13 = f4.H();
            return var13;
        }
        d3.m(this.q.o0);
        v1 var14 = w1.m(p0);
        this.q.o0.r0.c("Unable to merge remote config. appId", var14, var9);
        f4 var15 = f4.H();
        return var15;
    }

    public final f4 u(String p0) {
        this.j();
        this.i();
        k.d(p0);
        this.o(p0);
        Object var1 = this.q0.get(p0);
        return var1;
    }

    public final String v(String p0) {
        this.i();
        this.o(p0);
        Object var1 = this.u0.get(p0);
        return var1;
    }

    public final void w(String p0, String p1, String p2, byte[] p3) {
        this.j();
        this.i();
        k.d(p0);
        f4 var1 = this.r(p0, p3);
        c9 var2 = var1.k();
        this.p(p0, var2);
        g9 var3 = var2.i();
        this.q(p0, var3);
        g9 var4 = var2.i();
        Object var5 = this.q0.put(p0, var4);
        String var6 = var2.X.B();
        Object var7 = this.u0.put(p0, var6);
        Object var8 = this.v0.put(p0, p1);
        Object var9 = this.w0.put(p0, p2);
        g9 var10 = var2.i();
        a var11 = u2.s(var10);
        Object var12 = this.Z.put(p0, var11);
        b9.T(this.X.Y);
        m9 var13 = var2.X.x();
        List var14 = DesugarCollections.unmodifiableList(var13);
        ArrayList var15 = new ArrayList(var14);
        int var16 = var15.size();
        if (0 < var16) {
            Object var17 = var15.get(0);
            c9 var18 = var17.k();
            int var19 = var18.X.w();
            if (var19 != 0) {
                int var20 = var18.X.w();
                if (0 < var20) {
                    c3 var21 = var18.X.x(0);
                    c9 var22 = var21.k();
                    c9 var23 = var22.h();
                    String var24 = var22.X.s();
                    String var25 = k0.l(var24, m4.X, m4.Z);
                    if (var25 != null) {
                        var23.g();
                        var23.X.D(var25);
                    } else {
                    }
                    int var26 = var22.X.u();
                    if (0 < var26) {
                        e3 var27 = var22.X.v(0);
                        String var28 = var27.x();
                        String var29 = k0.l(var28, n4.X, n4.Y);
                        if (var29 != null) {
                            c9 var30 = var27.k();
                            var30.g();
                            var30.X.z(var29);
                            g9 var31 = var30.i();
                            var23.g();
                            var23.X.E(0, var31);
                        } else {
                        }
                        continue;
                    }
                    if (0 != 0) {
                        var18.g();
                        g9 var32 = var23.i();
                        var18.X.z(0, var32);
                        g9 var33 = var18.i();
                        Object var34 = var15.set(0, var33);
                    }
                    continue;
                }
            }
            int var35 = var18.X.t();
            if (var35 != 0) {
                int var36 = var18.X.t();
                if (0 < var36) {
                    j3 var37 = var18.X.u(0);
                    String var38 = var37.s();
                    String var39 = k0.l(var38, o4.X, o4.Y);
                    if (var39 != null) {
                        c9 var40 = var37.k();
                        var40.g();
                        var40.X.z(var39);
                        var18.g();
                        g9 var41 = var40.i();
                        var18.X.y(0, var41);
                        g9 var42 = var18.i();
                        Object var43 = var15.set(0, var42);
                    }
                    continue;
                }
            }
            continue;
        }
        this.X.Y.j();
        this.X.Y.i();
        k.d(p0);
        SQLiteDatabase var44 = this.X.Y.Z();
        var44.beginTransaction();
        this.X.Y.j();
        this.X.Y.i();
        k.d(p0);
        SQLiteDatabase var45 = this.X.Y.Z();
        int var46 = var45.delete("property_filters", "app_id=?", var45);
        int var47 = var45.delete("event_filters", "app_id=?", var46);
        int var48 = var15.size();
        if (0 < var48) {
            Object var49 = var15.get(0);
            this.X.Y.j();
            this.X.Y.i();
            k.d(p0);
            k.g(var49);
            boolean var50 = var49.q();
            if (!var50) {
                d3.m(this.X.Y.q.o0);
                v1 var51 = w1.m(p0);
                this.X.Y.q.o0.r0.b(var51, "Audience with no ID. appId");
                continue;
            } else {
                int var53 = var49.r();
                m9 var54 = var49.v();
                Iterator var55 = var54.iterator();
                boolean var56 = var55.hasNext();
                if (var56) {
                    Object var57 = var55.next();
                    boolean var58 = var57.q();
                    if (var58) { continue; }
                    d3.m(this.X.Y.q.o0);
                    v1 var59 = w1.m(p0);
                    Integer var60 = Integer.valueOf(var53);
                    this.X.Y.q.o0.r0.c("Event filter with no ID. Audience definition ignored. appId, audienceId", var59, var60);
                    continue;
                }
                List var61 = var49.s();
                Iterator var62 = var61.iterator();
                boolean var63 = var62.hasNext();
                if (var63) {
                    Object var64 = var62.next();
                    boolean var65 = var64.q();
                    if (var65) { continue; }
                    d3.m(this.X.Y.q.o0);
                    v1 var66 = w1.m(p0);
                    Integer var67 = Integer.valueOf(var53);
                    this.X.Y.q.o0.r0.c("Property filter with no ID. Audience definition ignored. appId, audienceId", var66, var67);
                    continue;
                }
                m9 var68 = var49.v();
                Iterator var69 = var68.iterator();
                boolean var70 = var69.hasNext();
                if (var70) {
                    Object var71 = var69.next();
                    this.X.Y.j();
                    this.X.Y.i();
                    k.d(p0);
                    k.g(var71);
                    String var72 = var71.s();
                    boolean var73 = var72.isEmpty();
                    if (var73) {
                        d3.m(this.X.Y.q.o0);
                        v1 var74 = w1.m(p0);
                        Integer var75 = Integer.valueOf(var53);
                        boolean var76 = var71.q();
                        if (var76) {
                            int var77 = var71.r();
                            Integer var78 = Integer.valueOf(var77);
                        } else {
                            String var80 = String.valueOf(null);
                            this.X.Y.q.o0.r0.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", var74, var75, var80);
                            byte[] var81 = var71.e();
                            ContentValues var82 = new ContentValues();
                            var82.put("app_id", p0);
                            Integer var83 = Integer.valueOf(var53);
                            var82.put("audience_id", var83);
                            boolean var84 = var71.q();
                            if (var84) {
                                int var85 = var71.r();
                                Integer var86 = Integer.valueOf(var85);
                            } else {
                            }
                            var82.put("filter_id", null);
                            String var87 = var71.s();
                            var82.put("event_name", var87);
                            boolean var88 = var71.A();
                            if (var88) {
                                boolean var89 = var71.B();
                                Boolean var90 = Boolean.valueOf(var89);
                            } else {
                            }
                            var82.put("session_scoped", null);
                            var82.put("data", var81);
                            SQLiteDatabase var91 = this.X.Y.Z();
                            long var92 = var91.insertWithOnConflict("event_filters", null, var82, 5);
                            if (0 == 0) {
                                d3.m(this.X.Y.q.o0);
                                v1 var93 = w1.m(p0);
                                this.X.Y.q.o0.o0.b(var93, "Failed to insert event filter (got -1). appId");
                            }
                            continue;
                            d3.m(this.X.Y.q.o0);
                            v1 var95 = w1.m(p0);
                            this.X.Y.q.o0.o0.c("Error storing event filter. appId", var95, var94);
                            List var96 = var49.s();
                            Iterator var97 = var96.iterator();
                            boolean var98 = var97.hasNext();
                            if (var98) {
                                Object var99 = var97.next();
                                this.X.Y.j();
                                this.X.Y.i();
                                k.d(p0);
                                k.g(var99);
                                String var100 = var99.s();
                                boolean var101 = var100.isEmpty();
                                if (!var101) { break; }
                                d3.m(this.X.Y.q.o0);
                                v1 var102 = w1.m(p0);
                                Integer var103 = Integer.valueOf(var53);
                                boolean var104 = var99.q();
                                if (!var104) { break; }
                                int var105 = var99.r();
                                Integer var106 = Integer.valueOf(var105);
                                String var107 = String.valueOf(null);
                                this.X.Y.q.o0.r0.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", var102, var103, var107);
                                byte[] var108 = var99.e();
                                ContentValues var109 = new ContentValues();
                                var109.put("app_id", p0);
                                Integer var110 = Integer.valueOf(var53);
                                var109.put("audience_id", var110);
                            }
                        }
                    }
                }
            }
        }
        // ... (274 additional opcodes)
    }

    public final boolean x(String p0, String p1) {
        this.i();
        this.o(p0);
        String var1 = this.e(p0, "measurement.upload.blacklist_internal");
        boolean var2 = "1".equals(var1);
        if (var2) {
            boolean var3 = j9.I(p1);
            if (var3) { break; }
        }
        String var4 = this.e(p0, "measurement.upload.blacklist_public");
        boolean var5 = "1".equals(var4);
        if (var5) {
            boolean var6 = j9.i0(p1);
            if (!var6) {
            } else {
                return true;
            }
        }
        Object var7 = this.o0.get(p0);
        if (var7 != null) {
            Object var8 = var7.get(p1);
            if (var8 == null) {
            } else {
                boolean var9 = var8.booleanValue();
                return var9;
            }
        }
        return false;
    }

    public final boolean y(String p0, String p1) {
        this.i();
        this.o(p0);
        boolean var1 = "ecommerce_purchase".equals(p1);
        if (var1) {
        } else {
            boolean var2 = "purchase".equals(p1);
            if (!var2) {
                boolean var3 = "refund".equals(p1);
                if (var3) {
                } else {
                    Object var4 = this.p0.get(p0);
                    if (var4 != null) {
                        Object var5 = var4.get(p1);
                        if (var5 == null) {
                        } else {
                            boolean var6 = var5.booleanValue();
                            return var6;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final int z(String p0, String p1) {
        this.i();
        this.o(p0);
        Object var1 = this.r0.get(p0);
        if (var1 != null) {
            Object var2 = var1.get(p1);
            if (var2 == null) {
            } else {
                int var3 = var2.intValue();
                return var3;
            }
        }
        return 1;
    }
}
