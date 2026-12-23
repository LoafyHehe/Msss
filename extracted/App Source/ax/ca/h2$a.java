// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.h2$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class h2$a extends e {

    public static final h2$a b;

    static {
        new h2$a();
        h2$a.b = new h2$a();
        return;
    }

    public h2$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        h2 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public h2 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 102]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 68]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "close".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.a();
        Object var20 = var19.a(p0);
        boolean var21 = "session_type".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 15]
        }
        c var25 = d.d(m2$b.b);
        Object var26 = var25.a(p0);
        boolean var27 = "content_hash".equals(var13);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 9]
        }
        Object var31 = b.i(p0);
        c.o(p0);
        boolean var33 = var20.booleanValue();
        new h2(var33, var26, var31);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var39 = new h2(var33, var26, var31).a();
        b.a(new h2(var33, var26, var31), var39);
        return new h2(var33, var26, var31);
        String var42 = e.b("No subtype found that matches tag: \"", var31, "\"");
        a0.h(var39, var42);
        return var26;
    }

    public void v(h2 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("close");
        c var6 = d.a();
        Boolean var7 = Boolean.valueOf(p0.a);
        var6.k(var7, p1);
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 18]
        }
        p1.C("session_type");
        c var13 = d.d(m2$b.b);
        var13.k(p0.b, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 13]
        }
        c var18 = u.e("content_hash", p1);
        var18.k(p0.c, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
