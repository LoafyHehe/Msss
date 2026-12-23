// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.z0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class z0$b extends f {

    public static final z0$b b;

    static {
        z0$b var1 = new z0$b();
        z0$b.b = var1;
        return;
    }

    public z0$b() {
        super();
        return;
    }

    public Object a(j p0) {
        z0 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public z0 s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 92]
        }
        boolean var12 = "path".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 16]
        }
        c.f("path", p0);
        m0 var17 = m0$b.b.s(p0);
        z0 var18 = z0.e(var17);
        boolean var19 = "invalid_argument".equals(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 40]
        }
        m var23 = p0.v();
        if (var23 == m.u0) {
            // jump to target [offset 20]
        }
        c.f("invalid_argument", p0);
        c var28 = d.f();
        c var29 = d.d(var28);
        Object var30 = var29.a(p0);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 7]
        }
        z0 var34 = z0.c();
        z0 var35 = z0.d(var30);
        boolean var36 = "internal_error".equals(var35);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return z0.e;
        a0.h(p0, "Required field missing: .tag");
        return "internal_error";
    }

    public void t(z0 p0, g p1) {
        z0$c var1 = p0.f();
        int var2 = var1.ordinal();
        if (z0$a.a[var2] == 1) {
            // jump to target [offset 50]
        }
        if (z0$a.a[var2] == 2) {
            // jump to target [offset 17]
        }
        if (z0$a.a[var2] == 3) {
            // jump to target [offset 8]
        }
        p1.v0("other");
        return;
        p1.v0("internal_error");
        return;
        p1.t0();
        this.r("invalid_argument", p1);
        p1.C("invalid_argument");
        c var19 = d.f();
        c var20 = d.d(var19);
        String var21 = z0.b("internal_error");
        var20.k(var21, p1);
        p1.x();
        return;
        p1.t0();
        this.r("path", p1);
        p1.C("path");
        m0 var28 = z0.a(var21);
        m0$b.b.t(var28, p1);
        p1.x();
        return;
    }
}
