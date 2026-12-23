// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.g$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

public class g$b extends f {

    public static final g$b b;

    static {
        g$b var1 = new g$b();
        g$b.b = var1;
        return;
    }

    public g$b() {
        super();
        return;
    }

    public Object a(j p0) {
        g var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public g s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "filter_some".equals(var4);
            if (var5) {
                c.f("filter_some", p0);
                c var6 = d.f();
                c var7 = d.c(var6);
                Object var8 = var7.a(p0);
                g var9 = g.b(var8);
            } else {
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return g.c;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(g p0, g p1) {
        g$c var1 = p0.c();
        int var2 = var1.ordinal();
        if (g$a.a[var2] != 1) {
            p1.v0("other");
            return;
        }
        p1.t0();
        this.r("filter_some", p1);
        p1.C("filter_some");
        c var3 = d.f();
        c var4 = d.c(var3);
        List var5 = g.a(p0);
        var4.k(var5, p1);
        p1.x();
        return;
    }
}
