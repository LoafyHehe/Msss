// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.h$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class h$a extends e {

    public static final h$a b;

    static {
        new h$a();
        h$a.b = new h$a();
        return;
    }

    public h$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        h var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public h u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 95]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 47]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "used".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.i();
        Object var20 = var19.a(p0);
        boolean var21 = "allocation".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 9]
        }
        g var25 = g$b.b.s(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 32]
        }
        if (var25 == null || var25 == 0) {
            // jump to target [offset 24]
        }
        long var33 = var20.longValue();
        new h(var33, "allocation", var25);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var39 = new h(var33, "allocation", var25).c();
        b.a(new h(var33, "allocation", var25), var39);
        return new h(var33, "allocation", var25);
        a0.h(var39, "Required field \"allocation\" missing.");
        return new h(var33, "allocation", var25);
        a0.h(var39, "Required field \"used\" missing.");
        return new h(var33, "allocation", var25);
        String var46 = e.b("No subtype found that matches tag: \"", var20, "\"");
        a0.h(var39, var46);
        return new h(var33, "allocation", var25);
    }

    public void v(h p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("used");
        c var6 = d.i();
        Long var7 = Long.valueOf(p0.a, r2);
        var6.k(var7, p1);
        p1.C("allocation");
        g$b.b.t(p0.b, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
