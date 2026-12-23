// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.j$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class j$a extends e {

    public static final j$a b;

    static {
        new j$a();
        j$a.b = new j$a();
        return;
    }

    public j$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        j var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public j u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 193]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 104]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "used".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.i();
        Object var20 = var19.a(p0);
        boolean var21 = "allocated".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 13]
        }
        c var25 = d.i();
        Object var26 = var25.a(p0);
        boolean var27 = "user_within_team_space_allocated".equals(var13);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 13]
        }
        c var31 = d.i();
        Object var32 = var31.a(p0);
        boolean var33 = "user_within_team_space_limit_type".equals(var13);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 9]
        }
        a var37 = a$b.b.s(p0);
        boolean var38 = "user_within_team_space_used_cached".equals(a$b.b);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 13]
        }
        c var42 = d.i();
        Object var43 = var42.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 70]
        }
        if (var26 == null || var26 == 0) {
            // jump to target [offset 62]
        }
        if (var32 == null || var32 == 0) {
            // jump to target [offset 54]
        }
        if (var37 == null || var37 == 0) {
            // jump to target [offset 46]
        }
        if (var43 == null || var43 == 0) {
            // jump to target [offset 38]
        }
        long var60 = var20.longValue();
        long var61 = var26.longValue();
        long var62 = var32.longValue();
        long var63 = var43.longValue();
        new j(var60, "user_within_team_space_used_cached", var61, r9, var62, r11, var37, var63, r14);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var69 = new j(var60, "user_within_team_space_used_cached", var61, r9, var62, r11, var37, var63, r14).c();
        b.a(new j(var60, "user_within_team_space_used_cached", var61, r9, var62, r11, var37, var63, r14), var69);
        return new j(var60, "user_within_team_space_used_cached", var61, r9, var62, r11, var37, var63, r14);
        a0.h(var69, "Required field \"user_within_team_space_used_cached\" missing.");
        return var60;
        a0.h(var69, "Required field \"user_within_team_space_limit_type\" missing.");
        return var60;
        a0.h(var69, "Required field \"user_within_team_space_allocated\" missing.");
        return var60;
        a0.h(var69, "Required field \"allocated\" missing.");
        return var60;
        a0.h(var69, "Required field \"used\" missing.");
        return var60;
        String var82 = e.b("No subtype found that matches tag: \"", "Required field \"used\" missing.", "\"");
        a0.h(var69, var82);
        return var60;
    }

    public void v(j p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("used");
        c var6 = d.i();
        Long var7 = Long.valueOf(p0.a, r2);
        var6.k(var7, p1);
        p1.C("allocated");
        c var10 = d.i();
        Long var11 = Long.valueOf(p0.b, r2);
        var10.k(var11, p1);
        p1.C("user_within_team_space_allocated");
        c var14 = d.i();
        Long var15 = Long.valueOf(p0.c, r2);
        var14.k(var15, p1);
        p1.C("user_within_team_space_limit_type");
        a$b.b.t(p0.d, p1);
        p1.C("user_within_team_space_used_cached");
        c var20 = d.i();
        Long var21 = Long.valueOf(p0.e, r2);
        var20.k(var21, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
