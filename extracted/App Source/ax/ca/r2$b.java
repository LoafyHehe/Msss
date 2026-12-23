// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.r2$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class r2$b extends f {

    public static final r2$b b;

    static {
        r2$b var1 = new r2$b();
        r2$b.b = var1;
        return;
    }

    public r2$b() {
        super();
        return;
    }

    public Object a(j p0) {
        r2 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public r2 s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 147]
        }
        boolean var12 = "malformed_path".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 40]
        }
        m var16 = p0.v();
        if (var16 == m.u0) {
            // jump to target [offset 20]
        }
        c.f("malformed_path", p0);
        c var21 = d.f();
        c var22 = d.d(var21);
        Object var23 = var22.a(p0);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 7]
        }
        r2 var27 = r2.g();
        r2 var28 = r2.h(var23);
        boolean var29 = "conflict".equals(var28);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 16]
        }
        c.f("conflict", p0);
        q2 var34 = q2$b.b.s(p0);
        r2 var35 = r2.c(var34);
        boolean var36 = "no_write_permission".equals(var35);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 5]
        }
        boolean var40 = "insufficient_space".equals(r2.d);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 5]
        }
        boolean var44 = "disallowed_name".equals(r2.e);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 5]
        }
        boolean var48 = "team_folder".equals(r2.f);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 5]
        }
        boolean var52 = "operation_suppressed".equals(r2.g);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 5]
        }
        boolean var56 = "too_many_write_operations".equals(r2.h);
        if (var56 == null || var56 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return r2.j;
        a0.h(p0, "Required field missing: .tag");
        return "too_many_write_operations";
    }

    public void t(r2 p0, g p1) {
        r2$c var1 = p0.i();
        int var2 = var1.ordinal();
        p1.v0("other");
        return;
        p1.v0("too_many_write_operations");
        return;
        p1.v0("operation_suppressed");
        return;
        p1.v0("team_folder");
        return;
        p1.v0("disallowed_name");
        return;
        p1.v0("insufficient_space");
        return;
        p1.v0("no_write_permission");
        return;
        p1.t0();
        this.r("conflict", p1);
        p1.C("conflict");
        q2 var20 = r2.b("no_write_permission");
        q2$b.b.t(var20, p1);
        p1.x();
        return;
        p1.t0();
        this.r("malformed_path", p1);
        p1.C("malformed_path");
        c var27 = d.f();
        c var28 = d.d(var27);
        String var29 = r2.a(var20);
        var28.k(var29, p1);
        p1.x();
        return;
    }
}
