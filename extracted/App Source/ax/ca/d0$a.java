// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.d0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class d0$a extends e {

    public static final d0$a b;

    static {
        d0$a var1 = new d0$a();
        d0$a.b = var1;
        return;
    }

    public d0$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        d0 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public d0 u(j p0, boolean p1) {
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
                boolean var5 = "latitude".equals(var3);
                if (var5) {
                    c var6 = d.b();
                    Object var7 = var6.a(p0);
                    continue;
                }
                boolean var8 = "longitude".equals(var3);
                if (var8) {
                    c var9 = d.b();
                    Object var10 = var9.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                if (0 != 0) {
                    double var11 = 0.doubleValue();
                    double var12 = 0.doubleValue();
                    d0 var13 = new d0(var11, m.x0, var12, 0);
                    if (!p1) {
                        c.e(p0);
                    }
                    String var14 = var13.a();
                    b.a(var13, var14);
                    return var13;
                }
                a0.h(p0, "Required field \"longitude\" missing.");
                return null;
            }
            a0.h(p0, "Required field \"latitude\" missing.");
            return null;
        }
        String var15 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var15);
        return null;
    }

    public void v(d0 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("latitude");
        c var1 = d.b();
        Double var2 = Double.valueOf(p0.a, r2);
        var1.k(var2, p1);
        p1.C("longitude");
        c var3 = d.b();
        Double var4 = Double.valueOf(p0.b, r2);
        var3.k(var4, p1);
        if (!p2) {
            p1.x();
        }
        return;
    }
}
