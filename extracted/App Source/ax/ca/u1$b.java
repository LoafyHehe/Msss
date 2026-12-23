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
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "path".equals(var4);
            if (var5) {
                o2 var6 = o2$a.b.u(p0, true);
                u1 var7 = u1.e(var6);
            } else {
                boolean var8 = "properties_error".equals(var4);
                if (var8) {
                    c.f("properties_error", p0);
                    b var9 = b$b.b.s(p0);
                    u1 var10 = u1.f(var9);
                } else {
                    boolean var11 = "payload_too_large".equals(var4);
                    if (var11) {
                    } else {
                        boolean var12 = "content_hash_mismatch".equals(var4);
                        if (var12) {
                        } else {
                        }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return u1.f;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(u1 p0, g p1) {
        u1$c var1 = p0.g();
        int var2 = var1.ordinal();
        if (u1$a.a[var2] != 1) {
            if (u1$a.a[var2] != 2) {
                if (u1$a.a[var2] != 3) {
                    if (u1$a.a[var2] != 4) {
                        p1.v0("other");
                        return;
                    }
                    p1.v0("content_hash_mismatch");
                    return;
                }
                p1.v0("payload_too_large");
                return;
            }
            p1.t0();
            this.r("properties_error", p1);
            p1.C("properties_error");
            b var3 = u1.b(p0);
            b$b.b.t(var3, p1);
            p1.x();
            return;
        }
        p1.t0();
        this.r("path", p1);
        o2 var4 = u1.a(p0);
        o2$a.b.v(var4, p1, true);
        p1.x();
        return;
    }
}
