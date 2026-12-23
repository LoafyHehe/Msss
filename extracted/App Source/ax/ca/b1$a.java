// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.b1$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class b1$a extends e {

    public static final b1$a b;

    static {
        new b1$a();
        b1$a.b = new b1$a();
        return;
    }

    public b1$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        b1 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public b1 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 64]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 32]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "include_highlights".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.a();
        Object var20 = var19.a(p0);
        c.o(p0);
        boolean var22 = var20.booleanValue();
        new b1(var22);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var28 = new b1(var22).a();
        b.a(new b1(var22), var28);
        return new b1(var22);
        String var31 = e.b("No subtype found that matches tag: \"", new b1(var22), "\"");
        a0.h(var28, var31);
        return var22;
    }

    public void v(b1 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("include_highlights");
        c var6 = d.a();
        Boolean var7 = Boolean.valueOf(p0.a);
        var6.k(var7, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
