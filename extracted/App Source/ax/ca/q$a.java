// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.q$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class q$a extends e {

    public static final q$a b;

    static {
        new q$a();
        q$a.b = new q$a();
        return;
    }

    public q$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        q var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public q u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 82]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 55]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "export_as".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 9]
        }
        Object var19 = b.i(p0);
        boolean var20 = "export_options".equals(var13);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 21]
        }
        c var24 = d.f();
        c var25 = d.c(var24);
        c var26 = d.d(var25);
        Object var27 = var26.a(p0);
        c.o(p0);
        new q(var19, var27);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var34 = new q(var19, var27).a();
        b.a(new q(var19, var27), var34);
        return new q(var19, var27);
        String var37 = e.b("No subtype found that matches tag: \"", var27, "\"");
        a0.h(var34, var37);
        return var19;
    }

    public void v(q p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        if (p0.a == null || p0.a == 0) {
            // jump to target [offset 13]
        }
        c var8 = u.e("export_as", p1);
        var8.k(p0.a, p1);
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 24]
        }
        p1.C("export_options");
        c var14 = d.f();
        c var15 = d.c(var14);
        c var16 = d.d(var15);
        var16.k(p0.b, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
