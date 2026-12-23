// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.o$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class o$b extends f {

    public static final o$b b;

    static {
        o$b var1 = new o$b();
        o$b.b = var1;
        return;
    }

    public o$b() {
        super();
        return;
    }

    public Object a(j p0) {
        o var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public o s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 46]
        }
        boolean var12 = "path".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 16]
        }
        c.f("path", p0);
        m0 var17 = m0$b.b.s(p0);
        o var18 = o.d(var17);
        boolean var19 = "unsupported_file".equals(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return o.d;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(o p0, g p1) {
        o$c var1 = p0.e();
        int var2 = var1.ordinal();
        if (o$a.a[var2] == 1) {
            // jump to target [offset 17]
        }
        if (o$a.a[var2] == 2) {
            // jump to target [offset 8]
        }
        p1.v0("other");
        return;
        p1.v0("unsupported_file");
        return;
        p1.t0();
        this.r("path", p1);
        p1.C("path");
        m0 var16 = o.a("unsupported_file");
        m0$b.b.t(var16, p1);
        p1.x();
        return;
    }
}
