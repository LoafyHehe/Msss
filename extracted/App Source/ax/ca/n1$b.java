// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.n1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class n1$b extends f {

    public static final n1$b b;

    static {
        n1$b var1 = new n1$b();
        n1$b.b = var1;
        return;
    }

    public n1$b() {
        super();
        return;
    }

    public Object a(j p0) {
        n1 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public n1 s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 75]
        }
        boolean var12 = "path".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 16]
        }
        c.f("path", p0);
        m0 var17 = m0$b.b.s(p0);
        n1 var18 = n1.b(var17);
        boolean var19 = "unsupported_extension".equals(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 5]
        }
        boolean var23 = "unsupported_image".equals(n1.c);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 5]
        }
        boolean var27 = "conversion_error".equals(n1.d);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 13]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return n1.e;
        String var37 = "Unknown tag: ".concat(n1.e);
        a0.h(p0, var37);
        return 0;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(n1 p0, g p1) {
        n1$c var1 = p0.c();
        int var2 = var1.ordinal();
        if (n1$a.a[var2] == 1) {
            // jump to target [offset 39]
        }
        if (n1$a.a[var2] == 2) {
            // jump to target [offset 30]
        }
        if (n1$a.a[var2] == 3) {
            // jump to target [offset 21]
        }
        if (n1$a.a[var2] != 4) {
            // jump to target [offset 8]
        }
        p1.v0("conversion_error");
        return;
        n1$c var17 = "conversion_error".c();
        a0.o(var17, "Unrecognized tag: ");
        return;
        "Unrecognized tag: ".v0("unsupported_image");
        return;
        "Unrecognized tag: ".v0("unsupported_extension");
        return;
        "Unrecognized tag: ".t0();
        this.r("path", "Unrecognized tag: ");
        "Unrecognized tag: ".C("path");
        m0 var27 = n1.a("unsupported_extension");
        m0$b.b.t(var27, "Unrecognized tag: ");
        "Unrecognized tag: ".x();
        return;
    }
}
