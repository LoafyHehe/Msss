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
        x$a var1 = new x$a();
        x$a.b = var1;
        return;
    }

    public x$a() {
        super();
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
        if (!p1) {
            c.h(p0);
            String var1 = a.q(p0);
            boolean var2 = "folder".equals(var1);
            if (!var2) { break; }
        }
        if (0 == 0) {
            m var3 = p0.v();
            if (var3 == m.x0) {
                String var4 = p0.r();
                m var5 = p0.i0();
                boolean var6 = "name".equals(var4);
                if (var6) {
                    c var7 = d.f();
                    Object var8 = var7.a(p0);
                    continue;
                }
                boolean var9 = "id".equals(var4);
                if (var9) {
                    c var10 = d.f();
                    Object var11 = var10.a(p0);
                    continue;
                }
                boolean var12 = "path_lower".equals(var4);
                if (var12) {
                    Object var13 = b.i(p0);
                    continue;
                }
                boolean var14 = "path_display".equals(var4);
                if (var14) {
                    Object var15 = b.i(p0);
                    continue;
                }
                boolean var16 = "parent_shared_folder_id".equals(var4);
                if (var16) {
                    Object var17 = b.i(p0);
                    continue;
                }
                boolean var18 = "preview_url".equals(var4);
                if (var18) {
                    Object var19 = b.i(p0);
                    continue;
                }
                boolean var20 = "shared_folder_id".equals(var4);
                if (var20) {
                    Object var21 = b.i(p0);
                    continue;
                }
                boolean var22 = "sharing_info".equals(var4);
                if (var22) {
                    e var23 = d.e(y$a.b);
                    Object var24 = var23.a(p0);
                    continue;
                }
                boolean var25 = "property_groups".equals(var4);
                if (var25) {
                    c var26 = d.c(e$a.b);
                    c var27 = d.d(var26);
                    Object var28 = var27.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                if (0 != 0) {
                    x var29 = new x(null, null, null, null, null, null, null, null, null);
                    if (!p1) {
                        c.e(p0);
                    }
                    String var30 = var29.d();
                    b.a(var29, var30);
                    return var29;
                }
                a0.h(p0, "Required field \"id\" missing.");
                return null;
            }
            a0.h(p0, "Required field \"name\" missing.");
            return null;
        }
        String var31 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var31);
        return null;
    }

    public void v(x p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        this.r("folder", p1);
        p1.C("name");
        c var1 = d.f();
        var1.k(p0.a, p1);
        p1.C("id");
        c var2 = d.f();
        var2.k(p0.f, p1);
        if (p0.b != null) {
            c var3 = u.e("path_lower", p1);
            var3.k(p0.b, p1);
        }
        if (p0.c != null) {
            c var4 = u.e("path_display", p1);
            var4.k(p0.c, p1);
        }
        if (p0.d != null) {
            c var5 = u.e("parent_shared_folder_id", p1);
            var5.k(p0.d, p1);
        }
        if (p0.e != null) {
            c var6 = u.e("preview_url", p1);
            var6.k(p0.e, p1);
        }
        if (p0.g != null) {
            c var7 = u.e("shared_folder_id", p1);
            var7.k(p0.g, p1);
        }
        if (p0.h != null) {
            p1.C("sharing_info");
            e var8 = d.e(y$a.b);
            var8.k(p0.h, p1);
        }
        if (p0.i != null) {
            p1.C("property_groups");
            c var9 = d.c(e$a.b);
            c var10 = d.d(var9);
            var10.k(p0.i, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
