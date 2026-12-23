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
        k$a var1 = new k$a();
        k$a.b = var1;
        return;
    }

    public k$a() {
        super();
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
        if (!p1) {
            c.h(p0);
            String var1 = a.q(p0);
            boolean var2 = "deleted".equals(var1);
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
                boolean var9 = "path_lower".equals(var4);
                if (var9) {
                    Object var10 = b.i(p0);
                    continue;
                }
                boolean var11 = "path_display".equals(var4);
                if (var11) {
                    Object var12 = b.i(p0);
                    continue;
                }
                boolean var13 = "parent_shared_folder_id".equals(var4);
                if (var13) {
                    Object var14 = b.i(p0);
                    continue;
                }
                boolean var15 = "preview_url".equals(var4);
                if (var15) {
                    Object var16 = b.i(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                k var17 = new k(null, null, null, null, null);
                if (!p1) {
                    c.e(p0);
                }
                String var18 = var17.d();
                b.a(var17, var18);
                return var17;
            }
            a0.h(p0, "Required field \"name\" missing.");
            return null;
        }
        String var19 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var19);
        return null;
    }

    public void v(k p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        this.r("deleted", p1);
        p1.C("name");
        c var1 = d.f();
        var1.k(p0.a, p1);
        if (p0.b != null) {
            c var2 = u.e("path_lower", p1);
            var2.k(p0.b, p1);
        }
        if (p0.c != null) {
            c var3 = u.e("path_display", p1);
            var3.k(p0.c, p1);
        }
        if (p0.d != null) {
            c var4 = u.e("parent_shared_folder_id", p1);
            var4.k(p0.d, p1);
        }
        if (p0.e != null) {
            c var5 = u.e("preview_url", p1);
            var5.k(p0.e, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
