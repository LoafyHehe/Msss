// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.d$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class d$a extends e {

    public static final d$a b;

    static {
        new d$a();
        d$a.b = new d$a();
        return;
    }

    public d$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        d var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public d u(j p0, boolean p1) {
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
            // jump to target [offset 51]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "name".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.f();
        Object var20 = var19.a(p0);
        boolean var21 = "value".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 13]
        }
        c var25 = d.f();
        Object var26 = var25.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 28]
        }
        if (var26 == null || var26 == 0) {
            // jump to target [offset 20]
        }
        new d(var20, var26);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var39 = new d(var20, var26).a();
        b.a(new d(var20, var26), var39);
        return new d(var20, var26);
        a0.h(var39, "Required field \"value\" missing.");
        return new d(var20, var26);
        a0.h(var39, "Required field \"name\" missing.");
        return new d(var20, var26);
        String var46 = e.b("No subtype found that matches tag: \"", var20, "\"");
        a0.h(var39, var46);
        return new d(var20, var26);
    }

    public void v(d p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("name");
        c var6 = d.f();
        var6.k(p0.a, p1);
        p1.C("value");
        c var9 = d.f();
        var9.k(p0.b, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
