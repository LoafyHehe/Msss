// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.p2$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class p2$a extends e {

    public static final p2$a b;

    static {
        new p2$a();
        p2$a.b = new p2$a();
        return;
    }

    public p2$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        p2 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public p2 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 17]
        }
        c.h(p0);
        String var5 = a.q(p0);
        boolean var6 = "video".equals(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 130]
        }
        m var13 = p0.v();
        if (var13 != m.x0) {
            // jump to target [offset 101]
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
        boolean var38 = "duration".equals(var17);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 17]
        }
        c var42 = d.i();
        c var43 = d.d(var42);
        Object var44 = var43.a(p0);
        c.o(p0);
        new p2(var24, var30, var37, var44);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var51 = new p2(var24, var30, var37, var44).a();
        b.a(new p2(var24, var30, var37, var44), var51);
        return new p2(var24, var30, var37, var44);
        String var54 = e.b("No subtype found that matches tag: \"", var30, "\"");
        a0.h(var51, var54);
        return var24;
    }

    public void v(p2 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        this.r("video", p1);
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
        if (p0.d == null || p0.d == 0) {
            // jump to target [offset 20]
        }
        p1.C("duration");
        c var29 = d.i();
        c var30 = d.d(var29);
        var30.k(p0.d, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
