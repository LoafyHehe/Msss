// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.d$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class d$a extends e {

    public static final d$a b;

    static {
        d$a var1 = new d$a();
        d$a.b = var1;
        return;
    }

    public d$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        d var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public d u(j p0, boolean p1) {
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
                boolean var5 = "name".equals(var3);
                if (var5) {
                    c var6 = d.f();
                    Object var7 = var6.a(p0);
                    continue;
                }
                boolean var8 = "value".equals(var3);
                if (var8) {
                    c var9 = d.f();
                    Object var10 = var9.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                if (0 != 0) {
                    d var11 = new d(null, null);
                    if (!p1) {
                        c.e(p0);
                    }
                    String var12 = var11.a();
                    b.a(var11, var12);
                    return var11;
                }
                a0.h(p0, "Required field \"value\" missing.");
                return null;
            }
            a0.h(p0, "Required field \"name\" missing.");
            return null;
        }
        String var13 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var13);
        return null;
    }

    public void v(d p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("name");
        c var1 = d.f();
        var1.k(p0.a, p1);
        p1.C("value");
        c var2 = d.f();
        var2.k(p0.b, p1);
        if (!p2) {
            p1.x();
        }
        return;
    }
}
