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
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 43]
        }
        boolean var12 = "filter_some".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 24]
        }
        c.f("filter_some", p0);
        c var17 = d.f();
        c var18 = d.c(var17);
        Object var19 = var18.a(p0);
        g var20 = g.b(var19);
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return g.c;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(g p0, g p1) {
        g$c var1 = p0.c();
        int var2 = var1.ordinal();
        if (g$a.a[var2] == 1) {
            // jump to target [offset 8]
        }
        p1.v0("other");
        return;
        p1.t0();
        this.r("filter_some", p1);
        p1.C("filter_some");
        c var11 = d.f();
        c var12 = d.c(var11);
        List var13 = g.a("other");
        var12.k(var13, p1);
        p1.x();
        return;
    }
}
