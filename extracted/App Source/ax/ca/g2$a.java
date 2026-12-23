// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.g2$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class g2$a extends e {

    public static final g2$a b;

    static {
        g2$a var1 = new g2$a();
        g2$a.b = var1;
        return;
    }

    public g2$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        g2 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public g2 u(j p0, boolean p1) {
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
                boolean var5 = "correct_offset".equals(var3);
                if (var5) {
                    c var6 = d.i();
                    Object var7 = var6.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                long var8 = 0.longValue();
                g2 var9 = new g2(var8, var2);
                if (!p1) {
                    c.e(p0);
                }
                String var10 = var9.b();
                b.a(var9, var10);
                return var9;
            }
            a0.h(p0, "Required field \"correct_offset\" missing.");
            return null;
        }
        String var11 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var11);
        return null;
    }

    public void v(g2 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("correct_offset");
        c var1 = d.i();
        Long var2 = Long.valueOf(p0.a, r2);
        var1.k(var2, p1);
        if (!p2) {
            p1.x();
        }
        return;
    }
}
