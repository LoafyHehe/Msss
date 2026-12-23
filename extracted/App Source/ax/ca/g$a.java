// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.g$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class g$a extends e {

    public static final g$a b;

    static {
        new g$a();
        g$a.b = new g$a();
        return;
    }

    public g$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        g var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public g u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 83]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 47]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "path".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.f();
        Object var20 = var19.a(p0);
        boolean var21 = "parent_rev".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 9]
        }
        Object var25 = b.i(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 20]
        }
        new g(var20, var25);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var35 = new g(var20, var25).a();
        b.a(new g(var20, var25), var35);
        return new g(var20, var25);
        a0.h(var35, "Required field \"path\" missing.");
        return new g(var20, var25);
        String var40 = e.b("No subtype found that matches tag: \"", var20, "\"");
        a0.h(var35, var40);
        return new g(var20, var25);
    }

    public void v(g p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("path");
        c var6 = d.f();
        var6.k(p0.a, p1);
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 13]
        }
        c var11 = u.e("parent_rev", p1);
        var11.k(p0.b, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
