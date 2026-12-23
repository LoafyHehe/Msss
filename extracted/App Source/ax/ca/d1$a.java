// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.d1$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class d1$a extends e {

    public static final d1$a b;

    static {
        new d1$a();
        d1$a.b = new d1$a();
        return;
    }

    public d1$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        d1 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public d1 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 111]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 74]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "metadata".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 9]
        }
        q0 var19 = q0$b.b.s(p0);
        boolean var20 = "match_type".equals(var13);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 15]
        }
        c var24 = d.d(c1$b.b);
        Object var25 = var24.a(p0);
        boolean var26 = "highlight_spans".equals(var13);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 19]
        }
        c var30 = d.c(e0$a.b);
        c var31 = d.d(var30);
        Object var32 = var31.a(p0);
        c.o(p0);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 20]
        }
        new d1(var19, var25, var32);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var42 = new d1(var19, var25, var32).b();
        b.a(new d1(var19, var25, var32), var42);
        return new d1(var19, var25, var32);
        a0.h(var42, "Required field \"metadata\" missing.");
        return new d1(var19, var25, var32);
        String var47 = e.b("No subtype found that matches tag: \"", var19, "\"");
        a0.h(var42, var47);
        return new d1(var19, var25, var32);
    }

    public void v(d1 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("metadata");
        q0$b.b.t(p0.a, p1);
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 18]
        }
        p1.C("match_type");
        c var11 = d.d(c1$b.b);
        var11.k(p0.b, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 22]
        }
        p1.C("highlight_spans");
        c var17 = d.c(e0$a.b);
        c var18 = d.d(var17);
        var18.k(p0.c, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
