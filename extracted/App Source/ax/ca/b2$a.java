// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.b2$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class b2$a extends e {

    public static final b2$a b;

    static {
        new b2$a();
        b2$a.b = new b2$a();
        return;
    }

    public b2$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        b2 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public b2 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 107]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 62]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "cursor".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 11]
        }
        Object var19 = a2$a.b.a(p0);
        boolean var20 = "commit".equals(var13);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 11]
        }
        Object var24 = a$b.b.a(p0);
        boolean var25 = "content_hash".equals(var13);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 9]
        }
        Object var29 = b.i(p0);
        c.o(p0);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 28]
        }
        if (var24 == null || var24 == 0) {
            // jump to target [offset 20]
        }
        new b2(var19, var24, var29);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var42 = new b2(var19, var24, var29).a();
        b.a(new b2(var19, var24, var29), var42);
        return new b2(var19, var24, var29);
        a0.h(var42, "Required field \"commit\" missing.");
        return new b2(var19, var24, var29);
        a0.h(var42, "Required field \"cursor\" missing.");
        return new b2(var19, var24, var29);
        String var49 = e.b("No subtype found that matches tag: \"", var19, "\"");
        a0.h(var42, var49);
        return new b2(var19, var24, var29);
    }

    public void v(b2 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("cursor");
        a2$a.b.k(p0.a, p1);
        p1.C("commit");
        a$b.b.k(p0.b, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 13]
        }
        c var12 = u.e("content_hash", p1);
        var12.k(p0.c, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
