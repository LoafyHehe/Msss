// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.n0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class n0$b extends f {

    public static final n0$b b;

    static {
        n0$b var1 = new n0$b();
        n0$b.b = var1;
        return;
    }

    public n0$b() {
        super();
        return;
    }

    public Object a(j p0) {
        n0 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public n0 s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 55]
        }
        boolean var12 = "pending".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 5]
        }
        boolean var16 = "metadata".equals(n0.c);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 26]
        }
        c.f("metadata", p0);
        Object var21 = o0$a.b.a(p0);
        n0 var22 = n0.b(var21);
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return var22;
        String var29 = "Unknown tag: ".concat(var22);
        a0.h(p0, var29);
        return 0;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(n0 p0, g p1) {
        n0$c var1 = p0.c();
        int var2 = var1.ordinal();
        if (n0$a.a[var2] == 1) {
            // jump to target [offset 39]
        }
        if (n0$a.a[var2] != 2) {
            // jump to target [offset 26]
        }
        p1.t0();
        this.r("metadata", p1);
        p1.C("metadata");
        o0 var12 = n0.a(p0);
        o0$a.b.k(var12, p1);
        p1.x();
        return;
        n0$c var16 = var12.c();
        a0.o(var16, "Unrecognized tag: ");
        return;
        "Unrecognized tag: ".v0("pending");
        return;
    }
}
