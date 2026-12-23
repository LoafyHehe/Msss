// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.i2$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class i2$b extends f {

    public static final i2$b b;

    static {
        i2$b var1 = new i2$b();
        i2$b.b = var1;
        return;
    }

    public i2$b() {
        super();
        return;
    }

    public Object a(j p0) {
        i2 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public i2 s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "concurrent_session_data_not_allowed".equals(var4);
            if (var5) {
            } else {
                boolean var6 = "concurrent_session_close_not_allowed".equals(var4);
                if (var6) {
                } else {
                    boolean var7 = "payload_too_large".equals(var4);
                    if (var7) {
                    } else {
                        boolean var8 = "content_hash_mismatch".equals(var4);
                        if (var8) {
                        } else {
                        }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return i2.n0;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(i2 p0, g p1) {
        int var1 = p0.ordinal();
        if (i2$a.a[var1] != 1) {
            if (i2$a.a[var1] != 2) {
                if (i2$a.a[var1] != 3) {
                    if (i2$a.a[var1] != 4) {
                        p1.v0("other");
                        return;
                    }
                    p1.v0("content_hash_mismatch");
                    return;
                }
                p1.v0("payload_too_large");
                return;
            }
            p1.v0("concurrent_session_close_not_allowed");
            return;
        }
        p1.v0("concurrent_session_data_not_allowed");
        return;
    }
}
