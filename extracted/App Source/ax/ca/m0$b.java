// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.m0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

public class m0$b extends f {

    public static final m0$b b;

    static {
        m0$b var1 = new m0$b();
        m0$b.b = var1;
        return;
    }

    public m0$b() {
        super();
        return;
    }

    public Object a(j p0) {
        m0 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public m0 s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 125]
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
        m0 var27 = m0.d();
        m0 var28 = m0.e(var23);
        boolean var29 = "not_found".equals(var28);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 5]
        }
        boolean var33 = "not_file".equals(m0.c);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 5]
        }
        boolean var37 = "not_folder".equals(m0.d);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 5]
        }
        boolean var41 = "restricted_content".equals(m0.e);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 5]
        }
        boolean var45 = "unsupported_content_type".equals(m0.f);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 5]
        }
        boolean var49 = "locked".equals(m0.g);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return m0.i;
        a0.h(p0, "Required field missing: .tag");
        return "locked";
    }

    public void t(m0 p0, g p1) {
        m0$c var1 = p0.f();
        int var2 = var1.ordinal();
        p1.v0("other");
        return;
        p1.v0("locked");
        return;
        p1.v0("unsupported_content_type");
        return;
        p1.v0("restricted_content");
        return;
        p1.v0("not_folder");
        return;
        p1.v0("not_file");
        return;
        p1.v0("not_found");
        return;
        p1.t0();
        this.r("malformed_path", p1);
        p1.C("malformed_path");
        c var20 = d.f();
        c var21 = d.d(var20);
        String var22 = m0.a("not_found");
        var21.k(var22, p1);
        p1.x();
        return;
    }
}
