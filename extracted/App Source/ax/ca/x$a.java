// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.x$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class x$a extends e {

    public static final x$a b;

    static {
        new x$a();
        x$a.b = new x$a();
        return;
    }

    public x$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        x var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public x u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 17]
        }
        c.h(p0);
        String var5 = a.q(p0);
        boolean var6 = "folder".equals(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 236]
        }
        m var13 = p0.v();
        if (var13 != m.x0) {
            // jump to target [offset 185]
        }
        String var17 = p0.r();
        m var18 = p0.i0();
        boolean var19 = "name".equals(var17);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 14]
        }
        c var23 = d.f();
        Object var24 = var23.a(p0);
        boolean var25 = "id".equals(var24);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 14]
        }
        c var29 = d.f();
        Object var30 = var29.a(p0);
        boolean var31 = "path_lower".equals(var30);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 10]
        }
        Object var35 = b.i(p0);
        boolean var36 = "path_display".equals(var35);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 10]
        }
        Object var40 = b.i(p0);
        boolean var41 = "parent_shared_folder_id".equals(var40);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 10]
        }
        Object var45 = b.i(p0);
        boolean var46 = "preview_url".equals(var45);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 10]
        }
        Object var50 = b.i(p0);
        boolean var51 = "shared_folder_id".equals(var50);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 11]
        }
        Object var55 = b.i(p0);
        boolean var56 = "sharing_info".equals(var55);
        if (var56 == null || var56 == 0) {
            // jump to target [offset 17]
        }
        e var60 = d.e(y$a.b);
        Object var61 = var60.a(p0);
        boolean var62 = "property_groups".equals(var61);
        if (var62 == null || var62 == 0) {
            // jump to target [offset 21]
        }
        c var66 = d.c(e$a.b);
        c var67 = d.d(var66);
        Object var68 = var67.a(p0);
        c.o(p0);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 28]
        }
        if (var30 == null || var30 == 0) {
            // jump to target [offset 20]
        }
        new x(var24, var30, var35, var40, var45, var50, var55, var61, var68);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var81 = new x(var24, var30, var35, var40, var45, var50, var55, var61, var68).d();
        b.a(new x(var24, var30, var35, var40, var45, var50, var55, var61, var68), var81);
        return new x(var24, var30, var35, var40, var45, var50, var55, var61, var68);
        a0.h(var81, "Required field \"id\" missing.");
        return 0;
        a0.h(var81, "Required field \"name\" missing.");
        return 0;
        String var88 = e.b("No subtype found that matches tag: \"", var68, "\"");
        a0.h(var81, var88);
        return 0;
    }

    public void v(x p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        this.r("folder", p1);
        p1.C("name");
        c var7 = d.f();
        var7.k(p0.a, p1);
        p1.C("id");
        c var10 = d.f();
        var10.k(p0.f, p1);
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 13]
        }
        c var15 = u.e("path_lower", p1);
        var15.k(p0.b, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 13]
        }
        c var20 = u.e("path_display", p1);
        var20.k(p0.c, p1);
        if (p0.d == null || p0.d == 0) {
            // jump to target [offset 13]
        }
        c var25 = u.e("parent_shared_folder_id", p1);
        var25.k(p0.d, p1);
        if (p0.e == null || p0.e == 0) {
            // jump to target [offset 13]
        }
        c var30 = u.e("preview_url", p1);
        var30.k(p0.e, p1);
        if (p0.g == null || p0.g == 0) {
            // jump to target [offset 13]
        }
        c var35 = u.e("shared_folder_id", p1);
        var35.k(p0.g, p1);
        if (p0.h == null || p0.h == 0) {
            // jump to target [offset 18]
        }
        p1.C("sharing_info");
        e var41 = d.e(y$a.b);
        var41.k(p0.h, p1);
        if (p0.i == null || p0.i == 0) {
            // jump to target [offset 22]
        }
        p1.C("property_groups");
        c var47 = d.c(e$a.b);
        c var48 = d.d(var47);
        var48.k(p0.i, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
