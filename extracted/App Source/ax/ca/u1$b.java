// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.u1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class u1$b extends f {

    public static final u1$b b;

    static {
        u1$b var1 = new u1$b();
        u1$b.b = var1;
        return;
    }

    public u1$b() {
        super();
        return;
    }

    public Object a(j p0) {
        u1 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public u1 s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 76]
        }
        boolean var12 = "path".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 13]
        }
        o2 var16 = o2$a.b.u(p0, 1);
        u1 var17 = u1.e(var16);
        boolean var18 = "properties_error".equals(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 16]
        }
        c.f("properties_error", p0);
        b var23 = b$b.b.s(p0);
        u1 var24 = u1.f(var23);
        boolean var25 = "payload_too_large".equals(var24);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 5]
        }
        boolean var29 = "content_hash_mismatch".equals(u1.d);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return u1.f;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(u1 p0, g p1) {
        u1$c var1 = p0.g();
        int var2 = var1.ordinal();
        if (u1$a.a[var2] == 1) {
            // jump to target [offset 53]
        }
        if (u1$a.a[var2] == 2) {
            // jump to target [offset 26]
        }
        if (u1$a.a[var2] == 3) {
            // jump to target [offset 17]
        }
        if (u1$a.a[var2] == 4) {
            // jump to target [offset 8]
        }
        p1.v0("other");
        return;
        p1.v0("content_hash_mismatch");
        return;
        p1.v0("payload_too_large");
        return;
        p1.t0();
        this.r("properties_error", p1);
        p1.C("properties_error");
        b var24 = u1.b("payload_too_large");
        b$b.b.t(var24, p1);
        p1.x();
        return;
        p1.t0();
        this.r("path", p1);
        o2 var30 = u1.a(var24);
        o2$a.b.v(var30, p1, 2);
        p1.x();
        return;
    }
}
