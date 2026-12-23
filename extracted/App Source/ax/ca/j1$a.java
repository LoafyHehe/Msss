// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.j1$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class j1$a extends e {

    public static final j1$a b;

    static {
        j1$a var1 = new j1$a();
        j1$a.b = var1;
        return;
    }

    public j1$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        j1 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public j1 u(j p0, boolean p1) {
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
                boolean var5 = "url".equals(var3);
                if (var5) {
                    c var6 = d.f();
                    Object var7 = var6.a(p0);
                    continue;
                }
                boolean var8 = "password".equals(var3);
                if (var8) {
                    Object var9 = b.i(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                j1 var10 = new j1(null, null);
                if (!p1) {
                    c.e(p0);
                }
                String var11 = var10.a();
                b.a(var10, var11);
                return var10;
            }
            a0.h(p0, "Required field \"url\" missing.");
            return null;
        }
        String var12 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var12);
        return null;
    }

    public void v(j1 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("url");
        c var1 = d.f();
        var1.k(p0.a, p1);
        if (p0.b != null) {
            c var2 = u.e("password", p1);
            var2.k(p0.b, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
