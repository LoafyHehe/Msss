// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.p1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class p1$b extends f {

    public static final p1$b b;

    static {
        p1$b var1 = new p1$b();
        p1$b.b = var1;
        return;
    }

    public p1$b() {
        super();
        return;
    }

    public Object a(j p0) {
        p1 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public p1 s(j p0) {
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
        boolean var12 = "jpeg".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 5]
        }
        boolean var16 = "png".equals(p1.q);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 13]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return p1.X;
        String var26 = "Unknown tag: ".concat(p1.X);
        a0.h(p0, var26);
        return 0;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(p1 p0, g p1) {
        int var1 = p0.ordinal();
        if (p1$a.a[var1] == 1) {
            // jump to target [offset 17]
        }
        if (p1$a.a[var1] != 2) {
            // jump to target [offset 8]
        }
        p1.v0("png");
        return;
        u.o("png", "Unrecognized tag: ");
        return;
        "Unrecognized tag: ".v0("jpeg");
        return;
    }
}
