// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.g$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class g$b extends f {

    public static final g$b b;

    static {
        new g$b();
        g$b.b = new g$b();
        return;
    }

    public g$b() {
        new f();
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
            // jump to target [offset 51]
        }
        boolean var12 = "individual".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 13]
        }
        e var16 = e$a.b.u(p0, 1);
        g var17 = g.e(var16);
        boolean var18 = "team".equals(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 13]
        }
        j var22 = j$a.b.u(p0, 1);
        g var23 = g.i(var22);
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return g.d;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(g p0, g p1) {
        g$c var1 = p0.h();
        int var2 = var1.ordinal();
        if (g$a.a[idx] == 1) {
            // jump to target [offset 32]
        }
        if (g$a.a[idx] == 2) {
            // jump to target [offset 8]
        }
        p1.v0("other");
        return;
        p1.t0();
        this.r("team", p1);
        j var13 = g.b("other");
        j$a.b.v(var13, p1, 1);
        p1.x();
        return;
        p1.t0();
        this.r("individual", p1);
        e var19 = g.a(var13);
        e$a.b.v(var19, p1, 1);
        p1.x();
        return;
    }
}
