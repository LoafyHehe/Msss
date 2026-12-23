// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.o0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class o0$a extends e {

    public static final o0$a b;

    static {
        o0$a var1 = new o0$a();
        o0$a.b = var1;
        return;
    }

    public o0$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        o0 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public o0 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 15]
        }
        c.h(p0);
        String var5 = a.q(p0);
        boolean var6 = "".equals(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 94]
        }
        m var13 = p0.v();
        if (var13 != m.x0) {
            // jump to target [offset 78]
        }
        String var17 = p0.r();
        m var18 = p0.i0();
        boolean var19 = "dimensions".equals(var17);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 15]
        }
        e var23 = d.e(l$a.b);
        Object var24 = var23.a(p0);
        boolean var25 = "location".equals(var17);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 15]
        }
        e var29 = d.e(d0$a.b);
        Object var30 = var29.a(p0);
        boolean var31 = "time_taken".equals(var17);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 17]
        }
        c var35 = d.g();
        c var36 = d.d(var35);
        Object var37 = var36.a(p0);
        c.o(p0);
        o0 var39 = new o0(var24, var30, var37);
        boolean var40 = var30.equals(var37);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 9]
        }
        o0 var44 = o0$a.b.u(p0, 1);
        boolean var45 = "photo".equals(var37);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 9]
        }
        t0 var49 = t0$a.b.u(p0, var44);
        boolean var50 = "video".equals(var37);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 21]
        }
        p2 var54 = p2$a.b.u(p0, var49);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var59 = var54.a();
        b.a(var54, var59);
        return var54;
        String var62 = e.b("No subtype found that matches tag: \"", var37, "\"");
        a0.h(var59, var62);
        return var24;
    }

    public void v(o0 p0, g p1, boolean p2) {
        if ((p0 instanceof t0) == null || (p0 instanceof t0) == 0) {
            // jump to target [offset 10]
        }
        t0$a.b.v(p0, p1, p2);
        return;
        if ((p0 instanceof p2) == null || (p0 instanceof p2) == 0) {
            // jump to target [offset 10]
        }
        p2$a.b.v(p0, p1, p2);
        return;
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        if (p0.a == null || p0.a == 0) {
            // jump to target [offset 18]
        }
        p1.C("dimensions");
        e var19 = d.e(l$a.b);
        var19.k(p0.a, p1);
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 18]
        }
        p1.C("location");
        e var25 = d.e(d0$a.b);
        var25.k(p0.b, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 20]
        }
        p1.C("time_taken");
        c var31 = d.g();
        c var32 = d.d(var31);
        var32.k(p0.c, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
