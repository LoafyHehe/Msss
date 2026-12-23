// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.c2$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class c2$b extends f {

    public static final c2$b b;

    static {
        c2$b var1 = new c2$b();
        c2$b.b = var1;
        return;
    }

    public c2$b() {
        super();
        return;
    }

    public Object a(j p0) {
        c2 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public c2 s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 158]
        }
        boolean var12 = "lookup_failed".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 17]
        }
        c.f("lookup_failed", p0);
        f2 var17 = f2$b.b.s(p0);
        c2 var18 = c2.f(var17);
        boolean var19 = "path".equals(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 17]
        }
        c.f("path", p0);
        r2 var24 = r2$b.b.s(p0);
        c2 var25 = c2.g(var24);
        boolean var26 = "properties_error".equals(var25);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 16]
        }
        c.f("properties_error", p0);
        b var31 = b$b.b.s(p0);
        c2 var32 = c2.h(var31);
        boolean var33 = "too_many_shared_folder_targets".equals(var32);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 5]
        }
        boolean var37 = "too_many_write_operations".equals(c2.e);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 5]
        }
        boolean var41 = "concurrent_session_data_not_allowed".equals(c2.f);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 5]
        }
        boolean var45 = "concurrent_session_not_closed".equals(c2.g);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 5]
        }
        boolean var49 = "concurrent_session_missing_data".equals(c2.h);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 5]
        }
        boolean var53 = "payload_too_large".equals(c2.i);
        if (var53 == null || var53 == 0) {
            // jump to target [offset 5]
        }
        boolean var57 = "content_hash_mismatch".equals(c2.j);
        if (var57 == null || var57 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return c2.l;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(c2 p0, g p1) {
        c2$c var1 = p0.i();
        int var2 = var1.ordinal();
        p1.v0("other");
        return;
        p1.v0("content_hash_mismatch");
        return;
        p1.v0("payload_too_large");
        return;
        p1.v0("concurrent_session_missing_data");
        return;
        p1.v0("concurrent_session_not_closed");
        return;
        p1.v0("concurrent_session_data_not_allowed");
        return;
        p1.v0("too_many_write_operations");
        return;
        p1.v0("too_many_shared_folder_targets");
        return;
        p1.t0();
        this.r("properties_error", p1);
        p1.C("properties_error");
        b var22 = c2.c("too_many_shared_folder_targets");
        b$b.b.t(var22, p1);
        p1.x();
        return;
        p1.t0();
        this.r("path", p1);
        p1.C("path");
        r2 var29 = c2.b(var22);
        r2$b.b.t(var29, p1);
        p1.x();
        return;
        p1.t0();
        this.r("lookup_failed", p1);
        p1.C("lookup_failed");
        f2 var36 = c2.a(var29);
        f2$b.b.t(var36, p1);
        p1.x();
        return;
    }
}
