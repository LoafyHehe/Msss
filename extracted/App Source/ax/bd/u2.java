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
        new n8(p0);
        new a();
        new n8(p0).Z = new a();
        new a();
        new n8(p0).n0 = new a();
        new a();
        new n8(p0).o0 = new a();
        new a();
        new n8(p0).p0 = new a();
        new a();
        new n8(p0).q0 = new a();
        new a();
        new n8(p0).u0 = new a();
        new a();
        new n8(p0).v0 = new a();
        new a();
        new n8(p0).w0 = new a();
        new a();
        new n8(p0).r0 = new a();
        new o2(new n8(p0));
        new n8(p0).s0 = new o2(new n8(p0));
        new p2(new n8(p0));
        new n8(p0).t0 = new p2(new n8(p0));
        return;
    }

    public static final a s(f4 p0) {
        new a();
        m9 var2 = p0.u();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 20]
        }
        Object var8 = var3.next();
        String var9 = var8.q();
        String var10 = var8.r();
        Object var11 = new a().put(var9, var10);
        return new a();
    }

    public static final k4 t(int p0) {
        if (p0 == 1) {
            // jump to target [offset 22]
        }
        if (p0 == 2) {
            // jump to target [offset 16]
        }
        if (p0 == 3) {
            // jump to target [offset 10]
        }
        if (p0 == 4) {
            // jump to target [offset 4]
        }
        return 0;
        return k4.n0;
        return k4.Z;
        return k4.Y;
        return k4.X;
    }

    public final boolean A(String p0) {
        this.i();
        this.o(p0);
        Object var3 = this.n0.get(p0);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 33]
        }
        Object var7 = this.n0.get(p0);
        boolean var8 = var7.contains("os_version");
        if (var8 != null && var8 != 0) {
            // jump to target [offset 17]
        }
        Object var12 = this.n0.get(p0);
        boolean var13 = var12.contains("device_info");
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public final boolean B(String p0) {
        this.i();
        this.o(p0);
        Object var3 = this.n0.get(p0);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 18]
        }
        Object var7 = this.n0.get(p0);
        boolean var8 = var7.contains("app_instance_id");
        if (var8 == null || var8 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final boolean C(String p0, k4 p1) {
        this.i();
        this.o(p0);
        z3 var3 = this.D(p0);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        List var7 = var3.q();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 27]
        }
        Object var13 = var8.next();
        int var14 = var13.q();
        k4 var15 = u2.t(var14);
        if (p1 != var15) {
            // jump to target [offset -20]
        }
        int var19 = var13.r();
        if (var19 != 2) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final z3 D(String p0) {
        this.i();
        this.o(p0);
        f4 var3 = this.u(p0);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 14]
        }
        boolean var7 = var3.C();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        z3 var11 = var3.D();
        return var11;
        return 0;
    }

    public final String e(String p0, String p1) {
        this.i();
        this.o(p0);
        Object var3 = this.Z.get(p0);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 9]
        }
        Object var7 = var3.get(p1);
        return var7;
        return 0;
    }

    public final i4 m(String p0, k4 p1) {
        this.i();
        this.o(p0);
        z3 var3 = this.D(p0);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        m9 var7 = var3.v();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 37]
        }
        Object var13 = var8.next();
        int var14 = var13.q();
        k4 var15 = u2.t(var14);
        if (var15 != p1) {
            // jump to target [offset -20]
        }
        int var19 = var13.r();
        if (var19 == 1) {
            // jump to target [offset 9]
        }
        if (var19 == 2) {
            // jump to target [offset 3]
        }
        return i4.Z;
        return i4.n0;
        return i4.X;
    }

    public final boolean n(String p0) {
        this.i();
        this.o(p0);
        z3 var3 = this.D(p0);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        List var8 = var3.q();
        Iterator var9 = var8.iterator();
        boolean var10 = var9.hasNext();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 23]
        }
        Object var14 = var9.next();
        int var15 = var14.q();
        if (var15 != 3) {
            // jump to target [offset -17]
        }
        int var19 = var14.s();
        if (var19 != 3) {
            // jump to target [offset -23]
        }
        return 1;
        return 0;
    }

    public final void o(String p0) {
        this.j();
        this.i();
        k.d(p0);
        Object var4 = this.q0.get(p0);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 127]
        }
        b9.T(this.X.Y);
        q var9 = this.X.Y.q0(p0);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 39]
        }
        Object var13 = this.Z.put(p0, 0);
        Object var14 = this.o0.put(p0, 0);
        Object var15 = this.n0.put(p0, 0);
        Object var16 = this.p0.put(p0, 0);
        Object var17 = this.q0.put(p0, 0);
        Object var18 = this.u0.put(p0, 0);
        Object var19 = this.v0.put(p0, 0);
        Object var20 = this.w0.put(p0, 0);
        Object var21 = this.r0.put(p0, 0);
        return;
        f4 var23 = this.r(p0, 0.a);
        c9 var24 = var23.k();
        this.p(p0, var24);
        g9 var26 = var24.i();
        a var27 = u2.s(var26);
        Object var28 = this.p0.put(p0, var27);
        g9 var29 = var24.i();
        Object var30 = this.r0.put(p0, var29);
        g9 var31 = var24.i();
        this.q(p0, var31);
        String var33 = var24.X.B();
        Object var34 = this.u0.put(p0, var33);
        Object var35 = this.v0.put(p0, 0.b);
        Object var36 = this.w0.put(p0, 0.c);
        return;
    }

    public final void p(String p0, e4 p1) {
        new HashSet();
        new a();
        new a();
        new a();
        List var5 = p1.X.A();
        List var6 = DesugarCollections.unmodifiableList(var5);
        Iterator var7 = var6.iterator();
        boolean var8 = var7.hasNext();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 16]
        }
        Object var12 = var7.next();
        String var13 = var12.q();
        boolean var14 = new HashSet().add(var13);
        int var15 = p1.X.v();
        if (0 >= var15) {
            // jump to target [offset 229]
        }
        d4 var19 = p1.X.w(0);
        c9 var20 = var19.k();
        String var21 = var20.l();
        boolean var22 = var21.isEmpty();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 16]
        }
        d3.m(this.q.o0);
        this.q.o0.r0.a("EventConfig contained null event name");
        String var28 = this.q.o0.r0.l();
        String var29 = this.q.o0.r0.l();
        String var30 = k0.l(var29, m4.X, m4.Z);
        boolean var31 = TextUtils.isEmpty(var30);
        if (var31 != null && var31 != 0) {
            // jump to target [offset 28]
        }
        this.q.o0.r0.g();
        this.q.o0.r0.X.x(var30);
        p1.g();
        g9 var38 = this.q.o0.r0.i();
        p1.X.I(0, var38);
        boolean var40 = this.q.o0.r0.X.r();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 17]
        }
        boolean var44 = this.q.o0.r0.X.s();
        if (var44 == null || var44 == 0) {
            // jump to target [offset 7]
        }
        Object var48 = new a().put(var28, Boolean.TRUE);
        boolean var49 = this.q.o0.r0.X.t();
        if (var49 == null || var49 == 0) {
            // jump to target [offset 21]
        }
        boolean var53 = this.q.o0.r0.X.u();
        if (var53 == null || var53 == 0) {
            // jump to target [offset 11]
        }
        String var57 = this.q.o0.r0.l();
        Object var58 = new a().put(var57, Boolean.TRUE);
        boolean var59 = this.q.o0.r0.X.v();
        if (var59 == null || var59 == 0) {
            // jump to target [offset 75]
        }
        int var63 = this.q.o0.r0.X.w();
        if (var63 < 2) {
            // jump to target [offset 36]
        }
        int var67 = this.q.o0.r0.X.w();
        if (var67 <= 65535) {
            // jump to target [offset 3]
        }
        String var71 = this.q.o0.r0.l();
        int var72 = this.q.o0.r0.X.w();
        Integer var73 = Integer.valueOf(var72);
        Object var74 = new a().put(var71, var73);
        d3.m(this.q.o0);
        String var76 = var73.l();
        int var77 = var73.X.w();
        Integer var78 = Integer.valueOf(var77);
        this.q.o0.r0.c("Invalid sampling rate. Event name, sample rate", var76, var78);
        Object var80 = this.n0.put(p0, new HashSet());
        Object var81 = this.o0.put(p0, new a());
        Object var82 = this.p0.put(p0, new a());
        Object var83 = this.r0.put(p0, new a());
        return;
    }

    public final void q(String p0, f4 p1) {
        int var1 = p1.z();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 161]
        }
        d3.m(this.q.o0);
        int var6 = p1.z();
        Integer var7 = Integer.valueOf(var6);
        this.q.o0.w0.b(var7, "EES programs found");
        m9 var9 = p1.y();
        Object var10 = var9.get(0);
        new s0();
        new q3(this, p0);
        Object var13 = new s0().a.d.a.put("internal.remoteConfig", new q3(this, p0));
        new r2(this, p0);
        Object var15 = new s0().a.d.a.put("internal.appMetadata", new r2(this, p0));
        new s2(this);
        Object var17 = new s0().a.d.a.put("internal.logger", new s2(this));
        new s0().b(var10);
        Object var19 = this.s0.d(p0, new s0());
        d3.m(this.q.o0);
        j6 var21 = var10.r();
        int var22 = var21.r();
        Integer var23 = Integer.valueOf(var22);
        this.q.o0.w0.c("EES program loaded for appId, activities", p0, var23);
        j6 var25 = var10.r();
        List var26 = var25.q();
        Iterator var27 = var26.iterator();
        boolean var28 = var27.hasNext();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 21]
        }
        Object var32 = var27.next();
        d3.m(this.q.o0);
        String var34 = var32.q();
        this.q.o0.w0.b(var34, "EES program activity");
        return;
        d3.m(this.q.o0);
        this.q.o0.o0.b(p0, "Failed to load EES program. appId");
        return;
        Object var40 = this.q.o0.w0.e(p0);
        return;
    }

    public final f4 r(String p0, byte[] p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 7]
        }
        f4 var4 = f4.H();
        return var4;
        e4 var6 = f4.G();
        c9 var7 = e9.Q(var6, p1);
        g9 var8 = var7.i();
        d3.m(this.q.o0);
        boolean var10 = var8.q();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 15]
        }
        long var14 = var8.r();
        Long var15 = Long.valueOf(var14, r7);
        boolean var16 = var8.s();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 6]
        }
        String var20 = var8.t();
        this.q.o0.w0.c("Parsed config. version, gmp_app_id", 0, var20);
        return var8;
        d3.m(this.q.o0);
        v1 var24 = w1.m(var4);
        this.q.o0.r0.c("Unable to merge remote config. appId", var24, var8);
        f4 var26 = f4.H();
        return var26;
        d3.m(this.q.o0.r0.o0);
        v1 var29 = w1.m(var26);
        this.q.o0.r0.o0.r0.c("Unable to merge remote config. appId", var29, var8);
        f4 var31 = f4.H();
        return var31;
    }

    public final f4 u(String p0) {
        this.j();
        this.i();
        k.d(p0);
        this.o(p0);
        Object var5 = this.q0.get(p0);
        return var5;
    }

    public final String v(String p0) {
        this.i();
        this.o(p0);
        Object var3 = this.u0.get(p0);
        return var3;
    }

    public final void w(String p0, String p1, String p2, byte[] p3) {
        this.j();
        this.i();
        k.d(p0);
        f4 var4 = this.r(p0, p3);
        c9 var5 = var4.k();
        this.p(p0, var5);
        g9 var7 = var5.i();
        this.q(p0, var7);
        g9 var9 = var5.i();
        Object var10 = this.q0.put(p0, var9);
        String var11 = var5.X.B();
        Object var12 = this.u0.put(p0, var11);
        Object var13 = this.v0.put(p0, p1);
        Object var14 = this.w0.put(p0, p2);
        g9 var15 = var5.i();
        a var16 = u2.s(var15);
        Object var17 = this.Z.put(p0, var16);
        b9.T(this.X.Y);
        m9 var19 = var5.X.x();
        List var20 = DesugarCollections.unmodifiableList(var19);
        new ArrayList(var20);
        int var22 = new ArrayList(var20).size();
        if (0 >= var22) {
            // jump to target [offset 322]
        }
        Object var26 = new ArrayList(var20).get(0);
        c9 var27 = var26.k();
        int var28 = var27.X.w();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 191]
        }
        int var32 = var27.X.w();
        if (0 >= var32) {
            // jump to target [offset 180]
        }
        c3 var36 = var27.X.x(0);
        c9 var37 = var36.k();
        c9 var38 = var37.h();
        String var39 = var37.X.s();
        String var40 = k0.l(var39, m4.X, m4.Z);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 14]
        }
        var38.g();
        var38.X.D(var40);
        int var46 = var37.X.u();
        if (0 >= var46) {
            // jump to target [offset 71]
        }
        e3 var50 = var37.X.v(0);
        String var51 = var50.x();
        String var52 = k0.l(var51, n4.X, n4.Y);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 36]
        }
        c9 var56 = var50.k();
        var56.g();
        var56.X.z(var52);
        g9 var59 = var56.i();
        var38.g();
        var38.X.E(0, var59);
        if (0 == null || 0 == 0) {
            // jump to target [offset 27]
        }
        var27.g();
        g9 var66 = var38.i();
        var27.X.z(0, var66);
        g9 var68 = var27.i();
        Object var69 = new ArrayList(var20).set(0, var68);
        int var70 = var27.X.t();
        if (var70 == null || var70 == 0) {
            // jump to target [offset 79]
        }
        int var74 = var27.X.t();
        if (0 >= var74) {
            // jump to target [offset 68]
        }
        j3 var78 = var27.X.u(0);
        String var79 = var78.s();
        String var80 = k0.l(var79, o4.X, o4.Y);
        if (var80 == null || var80 == 0) {
            // jump to target [offset 43]
        }
        c9 var84 = var78.k();
        var84.g();
        var84.X.z(var80);
        var27.g();
        g9 var88 = var84.i();
        var27.X.y(0, var88);
        g9 var90 = var27.i();
        Object var91 = new ArrayList(var20).set(0, var90);
        this.X.Y.j();
        this.X.Y.i();
        k.d(p0);
        SQLiteDatabase var95 = this.X.Y.Z();
        var95.beginTransaction();
        this.X.Y.j();
        this.X.Y.i();
        k.d(p0);
        SQLiteDatabase var100 = this.X.Y.Z();
        int var101 = var100.delete("property_filters", "app_id=?", var100);
        int var102 = var100.delete("event_filters", "app_id=?", var101);
        int var103 = new ArrayList(var20).size();
        if (0 >= var103) {
            // jump to target [offset 662]
        }
        Object var107 = new ArrayList(var20).get(0);
        this.X.Y.j();
        this.X.Y.i();
        k.d(p0);
        k.g(var107);
        boolean var112 = var107.q();
        if (var112 != null && var112 != 0) {
            // jump to target [offset 27]
        }
        d3.m(this.X.Y.q.o0);
        v1 var117 = w1.m(p0);
        this.X.Y.q.o0.r0.b(var117, "Audience with no ID. appId");
        int var119 = var117.r();
        m9 var120 = var117.v();
        // ... (489 additional opcodes)
    }

    public final boolean x(String p0, String p1) {
        this.i();
        this.o(p0);
        String var3 = this.e(p0, "measurement.upload.blacklist_internal");
        boolean var4 = "1".equals(var3);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 8]
        }
        boolean var8 = j9.I(p1);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 21]
        }
        String var12 = this.e(p0, "measurement.upload.blacklist_public");
        boolean var13 = "1".equals(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 11]
        }
        boolean var17 = j9.i0(p1);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        Object var22 = this.o0.get(1);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 16]
        }
        Object var26 = var22.get(p1);
        if (var26 != null && var26 != 0) {
            // jump to target [offset 3]
        }
        boolean var30 = var26.booleanValue();
        return var30;
        return 0;
    }

    public final boolean y(String p0, String p1) {
        this.i();
        this.o(p0);
        boolean var3 = "ecommerce_purchase".equals(p1);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 3]
        }
        boolean var7 = "purchase".equals(p1);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 37]
        }
        boolean var11 = "refund".equals(p1);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        Object var15 = this.p0.get(p0);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 16]
        }
        Object var19 = var15.get(p1);
        if (var19 != null && var19 != 0) {
            // jump to target [offset 3]
        }
        boolean var23 = var19.booleanValue();
        return var23;
        return 0;
        return 1;
    }

    public final int z(String p0, String p1) {
        this.i();
        this.o(p0);
        Object var3 = this.r0.get(p0);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 16]
        }
        Object var7 = var3.get(p1);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        int var11 = var7.intValue();
        return var11;
        return 1;
    }
}
