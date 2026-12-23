// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.d0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class d0$a extends e {

    public static final d0$a b;

    static {
        new d0$a();
        d0$a.b = new d0$a();
        return;
    }

    public d0$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        d0 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public d0 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 103]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 51]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "latitude".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.b();
        Object var20 = var19.a(p0);
        boolean var21 = "longitude".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 13]
        }
        c var25 = d.b();
        Object var26 = var25.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 36]
        }
        if (var26 == null || var26 == 0) {
            // jump to target [offset 28]
        }
        double var34 = var20.doubleValue();
        double var35 = var26.doubleValue();
        new d0(var34, "longitude", var35, var26);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var41 = new d0(var34, "longitude", var35, var26).a();
        b.a(new d0(var34, "longitude", var35, var26), var41);
        return new d0(var34, "longitude", var35, var26);
        a0.h(var41, "Required field \"longitude\" missing.");
        return new d0(var34, "longitude", var35, var26);
        a0.h(var41, "Required field \"latitude\" missing.");
        return new d0(var34, "longitude", var35, var26);
        String var48 = e.b("No subtype found that matches tag: \"", var35, "\"");
        a0.h(var41, var48);
        return new d0(var34, "longitude", var35, var26);
    }

    public void v(d0 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("latitude");
        c var6 = d.b();
        Double var7 = Double.valueOf(p0.a, r2);
        var6.k(var7, p1);
        p1.C("longitude");
        c var10 = d.b();
        Double var11 = Double.valueOf(p0.b, r2);
        var10.k(var11, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
