// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.c$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class c$b extends f {

    public static final c$b b;

    static {
        c$b var1 = new c$b();
        c$b.b = var1;
        return;
    }

    public c$b() {
        super();
        return;
    }

    public Object a(j p0) {
        c var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public c s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 42]
        }
        boolean var12 = "path".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 24]
        }
        c.f("path", p0);
        r2 var17 = r2$b.b.s(p0);
        c var18 = c.b(var17);
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return var18;
        String var25 = "Unknown tag: ".concat(var18);
        a0.h(p0, var25);
        return 0;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(c p0, g p1) {
        c$c var1 = p0.c();
        int var2 = var1.ordinal();
        if (c$a.a[var2] != 1) {
            // jump to target [offset 26]
        }
        p1.t0();
        this.r("path", p1);
        p1.C("path");
        r2 var9 = c.a(p0);
        r2$b.b.t(var9, p1);
        p1.x();
        return;
        c$c var13 = var9.c();
        a0.o(var13, "Unrecognized tag: ");
        return;
    }
}
