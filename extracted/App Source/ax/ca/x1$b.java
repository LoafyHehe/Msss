// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.x1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class x1$b extends f {

    public static final x1$b b;

    static {
        x1$b var1 = new x1$b();
        x1$b.b = var1;
        return;
    }

    public x1$b() {
        super();
        return;
    }

    public Object a(j p0) {
        x1 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public x1 s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 139]
        }
        boolean var12 = "not_found".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 6]
        }
        boolean var16 = "incorrect_offset".equals(x1.c);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 13]
        }
        g2 var20 = g2$a.b.u(p0, 1);
        x1 var21 = x1.c(var20);
        boolean var22 = "closed".equals(var21);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 5]
        }
        boolean var26 = "not_closed".equals(x1.d);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 5]
        }
        boolean var30 = "too_large".equals(x1.e);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 5]
        }
        boolean var34 = "concurrent_session_invalid_offset".equals(x1.f);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 5]
        }
        boolean var38 = "concurrent_session_invalid_data_size".equals(x1.g);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 5]
        }
        boolean var42 = "payload_too_large".equals(x1.h);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 5]
        }
        boolean var46 = "other".equals(x1.i);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 5]
        }
        boolean var50 = "content_hash_mismatch".equals(x1.j);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 13]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return x1.k;
        String var60 = "Unknown tag: ".concat(x1.k);
        a0.h(p0, var60);
        return 0;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(x1 p0, g p1) {
        x1$c var1 = p0.e();
        int var2 = var1.ordinal();
        x1$c var3 = p0.e();
        a0.o(var3, "Unrecognized tag: ");
        return;
        "Unrecognized tag: ".v0("content_hash_mismatch");
        return;
        "Unrecognized tag: ".v0("other");
        return;
        "Unrecognized tag: ".v0("payload_too_large");
        return;
        "Unrecognized tag: ".v0("concurrent_session_invalid_data_size");
        return;
        "Unrecognized tag: ".v0("concurrent_session_invalid_offset");
        return;
        "Unrecognized tag: ".v0("too_large");
        return;
        "Unrecognized tag: ".v0("not_closed");
        return;
        "Unrecognized tag: ".v0("closed");
        return;
        "Unrecognized tag: ".t0();
        this.r("incorrect_offset", "Unrecognized tag: ");
        g2 var24 = x1.a("closed");
        g2$a.b.v(var24, "Unrecognized tag: ", 1);
        "Unrecognized tag: ".x();
        return;
        "Unrecognized tag: ".v0("not_found");
        return;
    }
}
