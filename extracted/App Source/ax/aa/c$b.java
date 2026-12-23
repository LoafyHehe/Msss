// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.c$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class c$b extends f {

    public static final c$b b;

    static {
        c$b var1 = new c$b();
        c$b.b = var1;
        return;
    }

    public c$b() {
        super();
        return;
    }

    public Object a(j p0) {
        c var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public c s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 83]
        }
        boolean var12 = "malformed_path".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 20]
        }
        c.f("malformed_path", p0);
        c var17 = d.f();
        Object var18 = var17.a(p0);
        c var19 = c.b(var18);
        boolean var20 = "not_found".equals(var19);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 5]
        }
        boolean var24 = "not_file".equals(c.c);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 5]
        }
        boolean var28 = "not_folder".equals(c.d);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 5]
        }
        boolean var32 = "restricted_content".equals(c.e);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return c.g;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(c p0, g p1) {
        c$c var1 = p0.c();
        int var2 = var1.ordinal();
        if (c$a.a[var2] == 1) {
            // jump to target [offset 44]
        }
        if (c$a.a[var2] == 2) {
            // jump to target [offset 35]
        }
        if (c$a.a[var2] == 3) {
            // jump to target [offset 26]
        }
        if (c$a.a[var2] == 4) {
            // jump to target [offset 17]
        }
        if (c$a.a[var2] == 5) {
            // jump to target [offset 8]
        }
        p1.v0("other");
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
        c var31 = d.f();
        String var32 = c.a("not_found");
        var31.k(var32, p1);
        p1.x();
        return;
    }
}
