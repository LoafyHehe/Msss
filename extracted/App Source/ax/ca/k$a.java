// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.k$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class k$a extends e {

    public static final k$a b;

    static {
        new k$a();
        k$a.b = new k$a();
        return;
    }

    public k$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        k var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public k u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 17]
        }
        c.h(p0);
        String var5 = a.q(p0);
        boolean var6 = "deleted".equals(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 136]
        }
        m var13 = p0.v();
        if (var13 != m.x0) {
            // jump to target [offset 97]
        }
        String var17 = p0.r();
        m var18 = p0.i0();
        boolean var19 = "name".equals(var17);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 14]
        }
        c var23 = d.f();
        Object var24 = var23.a(p0);
        boolean var25 = "path_lower".equals(var24);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 10]
        }
        Object var29 = b.i(p0);
        boolean var30 = "path_display".equals(var29);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 10]
        }
        Object var34 = b.i(p0);
        boolean var35 = "parent_shared_folder_id".equals(var34);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 10]
        }
        Object var39 = b.i(p0);
        boolean var40 = "preview_url".equals(var39);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 10]
        }
        Object var44 = b.i(p0);
        c.o(p0);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 20]
        }
        new k(var24, var29, var34, var39, var44);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var54 = new k(var24, var29, var34, var39, var44).d();
        b.a(new k(var24, var29, var34, var39, var44), var54);
        return new k(var24, var29, var34, var39, var44);
        a0.h(var54, "Required field \"name\" missing.");
        return 0;
        String var59 = e.b("No subtype found that matches tag: \"", var44, "\"");
        a0.h(var54, var59);
        return 0;
    }

    public void v(k p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        this.r("deleted", p1);
        p1.C("name");
        c var7 = d.f();
        var7.k(p0.a, p1);
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 13]
        }
        c var12 = u.e("path_lower", p1);
        var12.k(p0.b, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 13]
        }
        c var17 = u.e("path_display", p1);
        var17.k(p0.c, p1);
        if (p0.d == null || p0.d == 0) {
            // jump to target [offset 13]
        }
        c var22 = u.e("parent_shared_folder_id", p1);
        var22.k(p0.d, p1);
        if (p0.e == null || p0.e == 0) {
            // jump to target [offset 13]
        }
        c var27 = u.e("preview_url", p1);
        var27.k(p0.e, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
