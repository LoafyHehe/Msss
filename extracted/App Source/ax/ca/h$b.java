// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.h$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class h$b extends f {

    public static final h$b b;

    static {
        h$b var1 = new h$b();
        h$b.b = var1;
        return;
    }

    public h$b() {
        super();
        return;
    }

    public Object a(j p0) {
        h var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public h s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 79]
        }
        boolean var12 = "path_lookup".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 16]
        }
        c.f("path_lookup", p0);
        m0 var17 = m0$b.b.s(p0);
        h var18 = h.g(var17);
        boolean var19 = "path_write".equals(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 16]
        }
        c.f("path_write", p0);
        r2 var24 = r2$b.b.s(p0);
        h var25 = h.h(var24);
        boolean var26 = "too_many_write_operations".equals(var25);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 5]
        }
        boolean var30 = "too_many_files".equals(h.d);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return h.f;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(h p0, g p1) {
        h$c var1 = p0.i();
        int var2 = var1.ordinal();
        if (h$a.a[var2] == 1) {
            // jump to target [offset 53]
        }
        if (h$a.a[var2] == 2) {
            // jump to target [offset 26]
        }
        if (h$a.a[var2] == 3) {
            // jump to target [offset 17]
        }
        if (h$a.a[var2] == 4) {
            // jump to target [offset 8]
        }
        p1.v0("other");
        return;
        p1.v0("too_many_files");
        return;
        p1.v0("too_many_write_operations");
        return;
        p1.t0();
        this.r("path_write", p1);
        p1.C("path_write");
        r2 var24 = h.b("too_many_write_operations");
        r2$b.b.t(var24, p1);
        p1.x();
        return;
        p1.t0();
        this.r("path_lookup", p1);
        p1.C("path_lookup");
        m0 var31 = h.a(var24);
        m0$b.b.t(var31, p1);
        p1.x();
        return;
    }
}
