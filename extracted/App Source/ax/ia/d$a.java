// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.d$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class d$a extends e {

    public static final d$a b;

    static {
        new d$a();
        d$a.b = new d$a();
        return;
    }

    public d$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        d var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public d u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 145]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 83]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "id".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.f();
        Object var20 = var19.a(p0);
        boolean var21 = "name".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 13]
        }
        c var25 = d.f();
        Object var26 = var25.a(p0);
        boolean var27 = "sharing_policies".equals(var13);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 11]
        }
        Object var31 = g$a.b.a(p0);
        boolean var32 = "office_addin_policy".equals(var13);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 9]
        }
        b var36 = b$b.b.s(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 44]
        }
        if (var26 == null || var26 == 0) {
            // jump to target [offset 36]
        }
        if (var31 == null || var31 == 0) {
            // jump to target [offset 28]
        }
        if (var36 == null || var36 == 0) {
            // jump to target [offset 20]
        }
        new d(var20, var26, var31, var36);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var55 = new d(var20, var26, var31, var36).a();
        b.a(new d(var20, var26, var31, var36), var55);
        return new d(var20, var26, var31, var36);
        a0.h(var55, "Required field \"office_addin_policy\" missing.");
        return new d(var20, var26, var31, var36);
        a0.h(var55, "Required field \"sharing_policies\" missing.");
        return new d(var20, var26, var31, var36);
        a0.h(var55, "Required field \"name\" missing.");
        return new d(var20, var26, var31, var36);
        a0.h(var55, "Required field \"id\" missing.");
        return new d(var20, var26, var31, var36);
        String var66 = e.b("No subtype found that matches tag: \"", var20, "\"");
        a0.h(var55, var66);
        return new d(var20, var26, var31, var36);
    }

    public void v(d p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("id");
        c var6 = d.f();
        var6.k(p0.a, p1);
        p1.C("name");
        c var9 = d.f();
        var9.k(p0.b, p1);
        p1.C("sharing_policies");
        g$a.b.k(p0.c, p1);
        p1.C("office_addin_policy");
        b$b.b.t(p0.d, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
