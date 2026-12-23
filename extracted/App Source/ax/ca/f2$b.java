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
                    f2 var8 = f2.c(var7);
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
                            }
                        }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return f2.j;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(f2 p0, g p1) {
        f2$c var1 = p0.e();
        int var2 = var1.ordinal();
        switch (f2$a.a[var2]) { /* cases omitted */ }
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
        g2 var3 = f2.a("closed");
        g2$a.b.v(var3, p1, true);
        p1.x();
        return;
        p1.v0("not_found");
        return;
    }
}
