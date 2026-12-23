// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.c$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class c$a extends e {

    public static final c$a b;

    static {
        new c$a();
        c$a.b = new c$a();
        return;
    }

    public c$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        c var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public c u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 415]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 279]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "account_id".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.f();
        Object var20 = var19.a(p0);
        boolean var21 = "name".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 11]
        }
        Object var25 = f$a.b.a(p0);
        boolean var26 = "email".equals(var13);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 13]
        }
        c var30 = d.f();
        Object var31 = var30.a(p0);
        boolean var32 = "email_verified".equals(var13);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 13]
        }
        c var36 = d.a();
        Object var37 = var36.a(p0);
        boolean var38 = "disabled".equals(var13);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 13]
        }
        c var42 = d.a();
        Object var43 = var42.a(p0);
        boolean var44 = "locale".equals(var13);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 14]
        }
        c var48 = d.f();
        Object var49 = var48.a(p0);
        boolean var50 = "referral_link".equals(var49);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 15]
        }
        c var54 = d.f();
        Object var55 = var54.a(p0);
        boolean var56 = "is_paired".equals(var55);
        if (var56 == null || var56 == 0) {
            // jump to target [offset 14]
        }
        c var60 = d.a();
        Object var61 = var60.a(p0);
        boolean var62 = "account_type".equals(var55);
        if (var62 == null || var62 == 0) {
            // jump to target [offset 10]
        }
        a var66 = a$b.b.s(p0);
        boolean var67 = "root_info".equals(a$b.b);
        if (var67 == null || var67 == 0) {
            // jump to target [offset 13]
        }
        Object var71 = c$a.b.a(p0);
        boolean var72 = "profile_photo_url".equals(var71);
        if (var72 == null || var72 == 0) {
            // jump to target [offset 11]
        }
        Object var76 = b.i(p0);
        boolean var77 = "country".equals(var76);
        if (var77 == null || var77 == 0) {
            // jump to target [offset 11]
        }
        Object var81 = b.i(p0);
        boolean var82 = "team".equals(var81);
        if (var82 == null || var82 == 0) {
            // jump to target [offset 18]
        }
        e var86 = d.e(d$a.b);
        Object var87 = var86.a(p0);
        boolean var88 = "team_member_id".equals(var87);
        if (var88 == null || var88 == 0) {
            // jump to target [offset 12]
        }
        Object var92 = b.i(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 106]
        }
        if (var25 == null || var25 == 0) {
            // jump to target [offset 98]
        }
        if (var31 == null || var31 == 0) {
            // jump to target [offset 90]
        }
        if (var37 == null || var37 == 0) {
            // jump to target [offset 82]
        }
        if (var43 == null || var43 == 0) {
            // jump to target [offset 74]
        }
        if (var49 == null || var49 == 0) {
            // jump to target [offset 66]
        }
        if (var55 == null || var55 == 0) {
            // jump to target [offset 58]
        }
        if (var61 == null || var61 == 0) {
            // jump to target [offset 50]
        }
        if (var66 == null || var66 == 0) {
            // jump to target [offset 42]
        }
        // ... (53 additional opcodes)
    }

    public void v(c p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("account_id");
        c var6 = d.f();
        var6.k(p0.a, p1);
        p1.C("name");
        f$a.b.k(p0.b, p1);
        p1.C("email");
        c var11 = d.f();
        var11.k(p0.c, p1);
        p1.C("email_verified");
        c var14 = d.a();
        Boolean var15 = Boolean.valueOf(p0.d);
        var14.k(var15, p1);
        p1.C("disabled");
        c var18 = d.a();
        Boolean var19 = Boolean.valueOf(p0.f);
        var18.k(var19, p1);
        p1.C("locale");
        c var22 = d.f();
        var22.k(p0.h, p1);
        p1.C("referral_link");
        c var25 = d.f();
        var25.k(p0.i, p1);
        p1.C("is_paired");
        c var28 = d.a();
        Boolean var29 = Boolean.valueOf(p0.l);
        var28.k(var29, p1);
        p1.C("account_type");
        a$b.b.t(p0.m, p1);
        p1.C("root_info");
        c$a.b.k(p0.n, p1);
        if (p0.e == null || p0.e == 0) {
            // jump to target [offset 13]
        }
        c var38 = u.e("profile_photo_url", p1);
        var38.k(p0.e, p1);
        if (p0.g == null || p0.g == 0) {
            // jump to target [offset 13]
        }
        c var43 = u.e("country", p1);
        var43.k(p0.g, p1);
        if (p0.j == null || p0.j == 0) {
            // jump to target [offset 18]
        }
        p1.C("team");
        e var49 = d.e(d$a.b);
        var49.k(p0.j, p1);
        if (p0.k == null || p0.k == 0) {
            // jump to target [offset 13]
        }
        c var54 = u.e("team_member_id", p1);
        var54.k(p0.k, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
