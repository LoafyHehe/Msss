// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.f2$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class f2$b extends f {

    public static final f2$b b;

    static {
        f2$b var1 = new f2$b();
        f2$b.b = var1;
        return;
    }

    public f2$b() {
        super();
        return;
    }

    public Object a(j p0) {
        f2 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public f2 s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 109]
        }
        boolean var12 = "not_found".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 5]
        }
        boolean var16 = "incorrect_offset".equals(f2.c);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 13]
        }
        g2 var20 = g2$a.b.u(p0, 1);
        f2 var21 = f2.c(var20);
        boolean var22 = "closed".equals(var21);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 5]
        }
        boolean var26 = "not_closed".equals(f2.d);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 5]
        }
        boolean var30 = "too_large".equals(f2.e);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 5]
        }
        boolean var34 = "concurrent_session_invalid_offset".equals(f2.f);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 5]
        }
        boolean var38 = "concurrent_session_invalid_data_size".equals(f2.g);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 5]
        }
        boolean var42 = "payload_too_large".equals(f2.h);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return f2.j;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(f2 p0, g p1) {
        f2$c var1 = p0.e();
        int var2 = var1.ordinal();
        p1.v0("other");
        return;
        p1.v0("payload_too_large");
        return;
        p1.v0("concurrent_session_invalid_data_size");
        return;
        p1.v0("concurrent_session_invalid_offset");
        return;
        p1.v0("too_large");
        return;
        p1.v0("not_closed");
        return;
        p1.v0("closed");
        return;
        p1.t0();
        this.r("incorrect_offset", p1);
        g2 var19 = f2.a("closed");
        g2$a.b.v(var19, p1, 1);
        p1.x();
        return;
        p1.v0("not_found");
        return;
    }
}
