// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.s$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class s$a extends e {

    public static final s$a b;

    static {
        new s$a();
        s$a.b = new s$a();
        return;
    }

    public s$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        s var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public s u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 118]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 89]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "is_lockholder".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 17]
        }
        c var19 = d.a();
        c var20 = d.d(var19);
        Object var21 = var20.a(p0);
        boolean var22 = "lockholder_name".equals(var13);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 9]
        }
        Object var26 = b.i(p0);
        boolean var27 = "lockholder_account_id".equals(var13);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 9]
        }
        Object var31 = b.i(p0);
        boolean var32 = "created".equals(var13);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 17]
        }
        c var36 = d.g();
        c var37 = d.d(var36);
        Object var38 = var37.a(p0);
        c.o(p0);
        new s(var21, var26, var31, var38);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var45 = new s(var21, var26, var31, var38).a();
        b.a(new s(var21, var26, var31, var38), var45);
        return new s(var21, var26, var31, var38);
        String var48 = e.b("No subtype found that matches tag: \"", var26, "\"");
        a0.h(var45, var48);
        return var21;
    }

    public void v(s p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        if (p0.a == null || p0.a == 0) {
            // jump to target [offset 20]
        }
        p1.C("is_lockholder");
        c var9 = d.a();
        c var10 = d.d(var9);
        var10.k(p0.a, p1);
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 13]
        }
        c var15 = u.e("lockholder_name", p1);
        var15.k(p0.b, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 13]
        }
        c var20 = u.e("lockholder_account_id", p1);
        var20.k(p0.c, p1);
        if (p0.d == null || p0.d == 0) {
            // jump to target [offset 20]
        }
        p1.C("created");
        c var26 = d.g();
        c var27 = d.d(var26);
        var27.k(p0.d, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
