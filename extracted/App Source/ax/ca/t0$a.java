// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.t0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class t0$a extends e {

    public static final t0$a b;

    static {
        new t0$a();
        t0$a.b = new t0$a();
        return;
    }

    public t0$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        t0 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public t0 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 17]
        }
        c.h(p0);
        String var5 = a.q(p0);
        boolean var6 = "photo".equals(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 106]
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
        new t0(var24, var30, var37);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var44 = new t0(var24, var30, var37).a();
        b.a(new t0(var24, var30, var37), var44);
        return new t0(var24, var30, var37);
        String var47 = e.b("No subtype found that matches tag: \"", var30, "\"");
        a0.h(var44, var47);
        return var24;
    }

    public void v(t0 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        this.r("photo", p1);
        if (p0.a == null || p0.a == 0) {
            // jump to target [offset 18]
        }
        p1.C("dimensions");
        e var10 = d.e(l$a.b);
        var10.k(p0.a, p1);
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 18]
        }
        p1.C("location");
        e var16 = d.e(d0$a.b);
        var16.k(p0.b, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 20]
        }
        p1.C("time_taken");
        c var22 = d.g();
        c var23 = d.d(var22);
        var23.k(p0.c, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
