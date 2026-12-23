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
        g1$b var1 = new g1$b();
        g1$b.b = var1;
        return;
    }

    public g1$b() {
        super();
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
        if (!p1) {
            c.h(p0);
            String var1 = a.q(p0);
        } else {
        }
        if (0 == 0) {
            m var2 = p0.v();
            if (var2 == m.x0) {
                String var3 = p0.r();
                m var4 = p0.i0();
                boolean var5 = "query".equals(var3);
                if (var5) {
                    c var6 = d.f();
                    Object var7 = var6.a(p0);
                    continue;
                }
                boolean var8 = "options".equals(var3);
                if (var8) {
                    e var9 = d.e(e1$b.b);
                    Object var10 = var9.a(p0);
                    continue;
                }
                boolean var11 = "match_field_options".equals(var3);
                if (var11) {
                    e var12 = d.e(b1$a.b);
                    Object var13 = var12.a(p0);
                    continue;
                }
                boolean var14 = "include_highlights".equals(var3);
                if (var14) {
                    c var15 = d.a();
                    c var16 = d.d(var15);
                    Object var17 = var16.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                g1 var18 = new g1(null, null, null, null);
                if (!p1) {
                    c.e(p0);
                }
                String var19 = var18.b();
                b.a(var18, var19);
                return var18;
            }
            a0.h(p0, "Required field \"query\" missing.");
            return null;
        }
        String var20 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var20);
        return null;
    }

    public void v(g1 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("query");
        c var1 = d.f();
        var1.k(p0.a, p1);
        if (p0.b != null) {
            p1.C("options");
            e var2 = d.e(e1$b.b);
            var2.k(p0.b, p1);
        }
        if (p0.c != null) {
            p1.C("match_field_options");
            e var3 = d.e(b1$a.b);
            var3.k(p0.c, p1);
        }
        if (p0.d != null) {
            p1.C("include_highlights");
            c var4 = d.a();
            c var5 = d.d(var4);
            var5.k(p0.d, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
