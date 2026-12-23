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
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "lookup_failed".equals(var4);
            if (var5) {
                c.f("lookup_failed", p0);
                f2 var6 = f2$b.b.s(p0);
                c2 var7 = c2.f(var6);
            } else {
                boolean var8 = "path".equals(var4);
                if (var8) {
                    c.f("path", p0);
                    r2 var9 = r2$b.b.s(p0);
                    c2 var10 = c2.g(var9);
                } else {
                    boolean var11 = "properties_error".equals(var4);
                    if (var11) {
                        c.f("properties_error", p0);
                        b var12 = b$b.b.s(p0);
                        c2 var13 = c2.h(var12);
                    } else {
                        boolean var14 = "too_many_shared_folder_targets".equals(var4);
                        if (var14) {
                        } else {
                            boolean var15 = "too_many_write_operations".equals(var4);
                            if (var15) {
                            } else {
                                boolean var16 = "concurrent_session_data_not_allowed".equals(var4);
                                if (!var16) { break; }
                                boolean var17 = "concurrent_session_not_closed".equals(var4);
                                if (!var17) { break; }
                                boolean var18 = "concurrent_session_missing_data".equals(var4);
                                if (!var18) { break; }
                                boolean var19 = "payload_too_large".equals(var4);
                                if (!var19) { break; }
                                boolean var20 = "content_hash_mismatch".equals(var4);
                                if (!var20) { break; }
                            }
                        }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return c2.l;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(c2 p0, g p1) {
        c2$c var1 = p0.i();
        int var2 = var1.ordinal();
        switch (c2$a.a[var2]) { /* cases omitted */ }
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
        b var3 = c2.c("too_many_shared_folder_targets");
        b$b.b.t(var3, p1);
        p1.x();
        return;
        p1.t0();
        this.r("path", p1);
        p1.C("path");
        r2 var4 = c2.b(var3);
        r2$b.b.t(var4, p1);
        p1.x();
        return;
        p1.t0();
        this.r("lookup_failed", p1);
        p1.C("lookup_failed");
        f2 var5 = c2.a(var4);
        f2$b.b.t(var5, p1);
        p1.x();
        return;
    }
}
