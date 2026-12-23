// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.p0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class p0$a extends e {

    public static final p0$a b;

    static {
        p0$a var1 = new p0$a();
        p0$a.b = var1;
        return;
    }

    public p0$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        p0 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public p0 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 15]
        }
        c.h(p0);
        String var5 = a.q(p0);
        boolean var6 = "".equals(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 124]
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
            // jump to target [offset 8]
        }
        p0 var49 = new p0(var24, var29, var34, var39, var44);
        a0.h(p0, "Required field \"name\" missing.");
        return 0;
        boolean var52 = var44.equals("preview_url");
        if (var52 == null || var52 == 0) {
            // jump to target [offset 9]
        }
        p0 var56 = p0$a.b.u(p0, 1);
        boolean var57 = "file".equals("preview_url");
        if (var57 == null || var57 == 0) {
            // jump to target [offset 9]
        }
        t var61 = t$a.b.u(p0, var56);
        boolean var62 = "folder".equals("preview_url");
        if (var62 == null || var62 == 0) {
            // jump to target [offset 9]
        }
        x var66 = x$a.b.u(p0, var61);
        boolean var67 = "deleted".equals("preview_url");
        if (var67 == null || var67 == 0) {
            // jump to target [offset 21]
        }
        k var71 = k$a.b.u(p0, var66);
        if ("Required field \"name\" missing." != null && "Required field \"name\" missing." != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var76 = var71.d();
        b.a(var71, var76);
        return var71;
        String var79 = e.b("No subtype found that matches tag: \"", "preview_url", "\"");
        a0.h(var76, var79);
        return 0;
    }

    public void v(p0 p0, g p1, boolean p2) {
        if ((p0 instanceof t) == null || (p0 instanceof t) == 0) {
            // jump to target [offset 10]
        }
        t$a.b.v(p0, p1, p2);
        return;
        if ((p0 instanceof x) == null || (p0 instanceof x) == 0) {
            // jump to target [offset 10]
        }
        x$a.b.v(p0, p1, p2);
        return;
        if ((p0 instanceof k) == null || (p0 instanceof k) == 0) {
            // jump to target [offset 10]
        }
        k$a.b.v(p0, p1, p2);
        return;
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("name");
        c var21 = d.f();
        var21.k(p0.a, p1);
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 13]
        }
        c var26 = u.e("path_lower", p1);
        var26.k(p0.b, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 13]
        }
        c var31 = u.e("path_display", p1);
        var31.k(p0.c, p1);
        if (p0.d == null || p0.d == 0) {
            // jump to target [offset 13]
        }
        c var36 = u.e("parent_shared_folder_id", p1);
        var36.k(p0.d, p1);
        if (p0.e == null || p0.e == 0) {
            // jump to target [offset 13]
        }
        c var41 = u.e("preview_url", p1);
        var41.k(p0.e, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
