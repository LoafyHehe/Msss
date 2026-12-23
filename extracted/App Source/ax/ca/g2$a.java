// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.g2$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class g2$a extends e {

    public static final g2$a b;

    static {
        new g2$a();
        g2$a.b = new g2$a();
        return;
    }

    public g2$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        g2 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public g2 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 71]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 32]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "correct_offset".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.i();
        Object var20 = var19.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 24]
        }
        long var25 = var20.longValue();
        new g2(var25, var15);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var31 = new g2(var25, var15).b();
        b.a(new g2(var25, var15), var31);
        return new g2(var25, var15);
        a0.h(var31, "Required field \"correct_offset\" missing.");
        return new g2(var25, var15);
        String var36 = e.b("No subtype found that matches tag: \"", var25, "\"");
        a0.h(var31, var36);
        return new g2(var25, var15);
    }

    public void v(g2 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("correct_offset");
        c var6 = d.i();
        Long var7 = Long.valueOf(p0.a, r2);
        var6.k(var7, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
