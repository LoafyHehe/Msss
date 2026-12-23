// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.w1$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class w1$a extends e {

    public static final w1$a b;

    static {
        new w1$a();
        w1$a.b = new w1$a();
        return;
    }

    public w1$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        w1 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public w1 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 106]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 64]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "cursor".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 11]
        }
        Object var19 = a2$a.b.a(p0);
        boolean var20 = "close".equals(var13);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 13]
        }
        c var24 = d.a();
        Object var25 = var24.a(p0);
        boolean var26 = "content_hash".equals(var13);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 9]
        }
        Object var30 = b.i(p0);
        c.o(p0);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 24]
        }
        boolean var35 = var25.booleanValue();
        new w1(var19, var35, var30);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var41 = new w1(var19, var35, var30).a();
        b.a(new w1(var19, var35, var30), var41);
        return new w1(var19, var35, var30);
        a0.h(var41, "Required field \"cursor\" missing.");
        return new w1(var19, var35, var30);
        String var46 = e.b("No subtype found that matches tag: \"", var35, "\"");
        a0.h(var41, var46);
        return new w1(var19, var35, var30);
    }

    public void v(w1 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("cursor");
        a2$a.b.k(p0.a, p1);
        p1.C("close");
        c var8 = d.a();
        Boolean var9 = Boolean.valueOf(p0.b);
        var8.k(var9, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 13]
        }
        c var14 = u.e("content_hash", p1);
        var14.k(p0.c, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
