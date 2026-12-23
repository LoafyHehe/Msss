// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.d1$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class d1$a extends e {

    public static final d1$a b;

    static {
        d1$a var1 = new d1$a();
        d1$a.b = var1;
        return;
    }

    public d1$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        d1 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public d1 u(j p0, boolean p1) {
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
                boolean var5 = "metadata".equals(var3);
                if (var5) {
                    q0 var6 = q0$b.b.s(p0);
                    continue;
                }
                boolean var7 = "match_type".equals(var3);
                if (var7) {
                    c var8 = d.d(c1$b.b);
                    Object var9 = var8.a(p0);
                    continue;
                }
                boolean var10 = "highlight_spans".equals(var3);
                if (var10) {
                    c var11 = d.c(e0$a.b);
                    c var12 = d.d(var11);
                    Object var13 = var12.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                d1 var14 = new d1(null, null, null);
                if (!p1) {
                    c.e(p0);
                }
                String var15 = var14.b();
                b.a(var14, var15);
                return var14;
            }
            a0.h(p0, "Required field \"metadata\" missing.");
            return null;
        }
        String var16 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var16);
        return null;
    }

    public void v(d1 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("metadata");
        q0$b.b.t(p0.a, p1);
        if (p0.b != null) {
            p1.C("match_type");
            c var1 = d.d(c1$b.b);
            var1.k(p0.b, p1);
        }
        if (p0.c != null) {
            p1.C("highlight_spans");
            c var2 = d.c(e0$a.b);
            c var3 = d.d(var2);
            var3.k(p0.c, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
