// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.g1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class g1$b extends e {

    public static final g1$b b;

    static {
        new g1$b();
        g1$b.b = new g1$b();
        return;
    }

    public g1$b() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        g1 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public g1 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 135]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 97]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "query".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.f();
        Object var20 = var19.a(p0);
        boolean var21 = "options".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 15]
        }
        e var25 = d.e(e1$b.b);
        Object var26 = var25.a(p0);
        boolean var27 = "match_field_options".equals(var13);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 15]
        }
        e var31 = d.e(b1$a.b);
        Object var32 = var31.a(p0);
        boolean var33 = "include_highlights".equals(var13);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 17]
        }
        c var37 = d.a();
        c var38 = d.d(var37);
        Object var39 = var38.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 20]
        }
        new g1(var20, var26, var32, var39);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var49 = new g1(var20, var26, var32, var39).b();
        b.a(new g1(var20, var26, var32, var39), var49);
        return new g1(var20, var26, var32, var39);
        a0.h(var49, "Required field \"query\" missing.");
        return new g1(var20, var26, var32, var39);
        String var54 = e.b("No subtype found that matches tag: \"", var20, "\"");
        a0.h(var49, var54);
        return new g1(var20, var26, var32, var39);
    }

    public void v(g1 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("query");
        c var6 = d.f();
        var6.k(p0.a, p1);
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 18]
        }
        p1.C("options");
        e var12 = d.e(e1$b.b);
        var12.k(p0.b, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 18]
        }
        p1.C("match_field_options");
        e var18 = d.e(b1$a.b);
        var18.k(p0.c, p1);
        if (p0.d == null || p0.d == 0) {
            // jump to target [offset 20]
        }
        p1.C("include_highlights");
        c var24 = d.a();
        c var25 = d.d(var24);
        var25.k(p0.d, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
