// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.z$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class z$a extends e {

    public static final z$a b;

    static {
        new z$a();
        z$a.b = new z$a();
        return;
    }

    public z$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        z var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public z u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 164]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 112]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "path".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 14]
        }
        c var19 = d.f();
        Object var20 = var19.a(p0);
        boolean var21 = "include_media_info".equals(var20);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 13]
        }
        c var25 = d.a();
        Object var26 = var25.a(p0);
        boolean var27 = "include_deleted".equals(var20);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 13]
        }
        c var31 = d.a();
        Object var32 = var31.a(p0);
        boolean var33 = "include_has_explicit_shared_members".equals(var20);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 13]
        }
        c var37 = d.a();
        Object var38 = var37.a(p0);
        boolean var39 = "include_property_groups".equals(var20);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 16]
        }
        c var43 = d.d(g$b.b);
        Object var44 = var43.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 32]
        }
        boolean var49 = var26.booleanValue();
        boolean var50 = var32.booleanValue();
        boolean var51 = var38.booleanValue();
        new z(var20, var49, var50, var51, var44);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var57 = new z(var20, var49, var50, var51, var44).a();
        b.a(new z(var20, var49, var50, var51, var44), var57);
        return new z(var20, var49, var50, var51, var44);
        a0.h(var57, "Required field \"path\" missing.");
        return 0;
        String var62 = e.b("No subtype found that matches tag: \"", var26, "\"");
        a0.h(var57, var62);
        return 0;
    }

    public void v(z p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("path");
        c var6 = d.f();
        var6.k(p0.a, p1);
        p1.C("include_media_info");
        c var9 = d.a();
        Boolean var10 = Boolean.valueOf(p0.b);
        var9.k(var10, p1);
        p1.C("include_deleted");
        c var13 = d.a();
        Boolean var14 = Boolean.valueOf(p0.c);
        var13.k(var14, p1);
        p1.C("include_has_explicit_shared_members");
        c var17 = d.a();
        Boolean var18 = Boolean.valueOf(p0.d);
        var17.k(var18, p1);
        if (p0.e == null || p0.e == 0) {
            // jump to target [offset 18]
        }
        p1.C("include_property_groups");
        c var24 = d.d(g$b.b);
        var24.k(p0.e, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
