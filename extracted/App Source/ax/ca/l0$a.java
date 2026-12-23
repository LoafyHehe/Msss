// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.l0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class l0$a extends e {

    public static final l0$a b;

    static {
        new l0$a();
        l0$a.b = new l0$a();
        return;
    }

    public l0$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        l0 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public l0 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 129]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 72]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "entries".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 15]
        }
        c var19 = d.c(p0$a.b);
        Object var20 = var19.a(p0);
        boolean var21 = "cursor".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 13]
        }
        c var25 = d.f();
        Object var26 = var25.a(p0);
        boolean var27 = "has_more".equals(var13);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 13]
        }
        c var31 = d.a();
        Object var32 = var31.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 40]
        }
        if (var26 == null || var26 == 0) {
            // jump to target [offset 32]
        }
        if (var32 == null || var32 == 0) {
            // jump to target [offset 24]
        }
        boolean var43 = var32.booleanValue();
        new l0(var20, var26, var43);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var49 = new l0(var20, var26, var43).d();
        b.a(new l0(var20, var26, var43), var49);
        return new l0(var20, var26, var43);
        a0.h(var49, "Required field \"has_more\" missing.");
        return new l0(var20, var26, var43);
        a0.h(var49, "Required field \"cursor\" missing.");
        return new l0(var20, var26, var43);
        a0.h(var49, "Required field \"entries\" missing.");
        return new l0(var20, var26, var43);
        String var58 = e.b("No subtype found that matches tag: \"", var20, "\"");
        a0.h(var49, var58);
        return new l0(var20, var26, var43);
    }

    public void v(l0 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("entries");
        c var6 = d.c(p0$a.b);
        var6.k(p0.a, p1);
        p1.C("cursor");
        c var9 = d.f();
        var9.k(p0.b, p1);
        p1.C("has_more");
        c var12 = d.a();
        Boolean var13 = Boolean.valueOf(p0.c);
        var12.k(var13, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
