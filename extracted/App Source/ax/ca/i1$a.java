// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.i1$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class i1$a extends e {

    public static final i1$a b;

    static {
        new i1$a();
        i1$a.b = new i1$a();
        return;
    }

    public i1$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        i1 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public i1 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 117]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 68]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "matches".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 15]
        }
        c var19 = d.c(d1$a.b);
        Object var20 = var19.a(p0);
        boolean var21 = "has_more".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 13]
        }
        c var25 = d.a();
        Object var26 = var25.a(p0);
        boolean var27 = "cursor".equals(var13);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 9]
        }
        Object var31 = b.i(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 32]
        }
        if (var26 == null || var26 == 0) {
            // jump to target [offset 24]
        }
        boolean var39 = var26.booleanValue();
        new i1(var20, var39, var31);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var45 = new i1(var20, var39, var31).b();
        b.a(new i1(var20, var39, var31), var45);
        return new i1(var20, var39, var31);
        a0.h(var45, "Required field \"has_more\" missing.");
        return new i1(var20, var39, var31);
        a0.h(var45, "Required field \"matches\" missing.");
        return new i1(var20, var39, var31);
        String var52 = e.b("No subtype found that matches tag: \"", var20, "\"");
        a0.h(var45, var52);
        return new i1(var20, var39, var31);
    }

    public void v(i1 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("matches");
        c var6 = d.c(d1$a.b);
        var6.k(p0.a, p1);
        p1.C("has_more");
        c var9 = d.a();
        Boolean var10 = Boolean.valueOf(p0.b);
        var9.k(var10, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 13]
        }
        c var15 = u.e("cursor", p1);
        var15.k(p0.c, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
