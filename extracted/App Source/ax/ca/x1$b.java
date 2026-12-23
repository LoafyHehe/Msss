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
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "not_found".equals(var4);
            if (var5) {
            } else {
                boolean var6 = "incorrect_offset".equals(var4);
                if (var6) {
                    g2 var7 = g2$a.b.u(p0, true);
                    x1 var8 = x1.c(var7);
                } else {
                    boolean var9 = "closed".equals(var4);
                    if (var9) {
                    } else {
                        boolean var10 = "not_closed".equals(var4);
                        if (var10) {
                        } else {
                            boolean var11 = "too_large".equals(var4);
                            if (var11) {
                            } else {
                                boolean var12 = "concurrent_session_invalid_offset".equals(var4);
                                if (!var12) { break; }
                                boolean var13 = "concurrent_session_invalid_data_size".equals(var4);
                                if (!var13) { break; }
                                boolean var14 = "payload_too_large".equals(var4);
                                if (!var14) { break; }
                                boolean var15 = "other".equals(var4);
                                if (!var15) { break; }
                                boolean var16 = "content_hash_mismatch".equals(var4);
                                if (!var16) { break; }
                            }
                        }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return x1.k;
            String var17 = "Unknown tag: ".concat(var4);
            a0.h(p0, var17);
            return null;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(x1 p0, g p1) {
        x1$c var1 = p0.e();
        int var2 = var1.ordinal();
        switch (x1$a.a[var2]) { /* cases omitted */ }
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
        g2 var4 = x1.a("closed");
        g2$a.b.v(var4, "Unrecognized tag: ", true);
        "Unrecognized tag: ".x();
        return;
        "Unrecognized tag: ".v0("not_found");
        return;
    }
}
