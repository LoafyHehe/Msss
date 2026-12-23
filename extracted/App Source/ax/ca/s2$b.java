// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.s2$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class s2$b extends f {

    public static final s2$b b;

    static {
        s2$b var1 = new s2$b();
        s2$b.b = var1;
        return;
    }

    public s2$b() {
        super();
        return;
    }

    public Object a(j p0) {
        s2 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public s2 s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 68]
        }
        boolean var12 = "add".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 5]
        }
        boolean var16 = "overwrite".equals(s2.c);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 5]
        }
        boolean var20 = "update".equals(s2.d);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 28]
        }
        c.f("update", p0);
        c var25 = d.f();
        Object var26 = var25.a(p0);
        s2 var27 = s2.c(var26);
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return var27;
        String var34 = "Unknown tag: ".concat(var27);
        a0.h(p0, var34);
        return 0;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(s2 p0, g p1) {
        s2$c var1 = p0.b();
        int var2 = var1.ordinal();
        if (s2$a.a[var2] == 1) {
            // jump to target [offset 50]
        }
        if (s2$a.a[var2] == 2) {
            // jump to target [offset 41]
        }
        if (s2$a.a[var2] != 3) {
            // jump to target [offset 28]
        }
        p1.t0();
        this.r("update", p1);
        p1.C("update");
        c var15 = d.f();
        String var16 = s2.a(p0);
        var15.k(var16, p1);
        p1.x();
        return;
        s2$c var20 = var16.b();
        a0.o(var20, "Unrecognized tag: ");
        return;
        "Unrecognized tag: ".v0("overwrite");
        return;
        "Unrecognized tag: ".v0("add");
        return;
    }
}
