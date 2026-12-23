// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.z0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class z0$b extends f {

    public static final z0$b b;

    static {
        z0$b var1 = new z0$b();
        z0$b.b = var1;
        return;
    }

    public z0$b() {
        super();
        return;
    }

    public Object a(j p0) {
        z0 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public z0 s(j p0) {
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
                c.f("path", p0);
                m0 var6 = m0$b.b.s(p0);
                z0 var7 = z0.e(var6);
            } else {
                boolean var8 = "invalid_argument".equals(var4);
                if (var8) {
                    m var9 = p0.v();
                    if (var9 != m.u0) {
                        c.f("invalid_argument", p0);
                        c var10 = d.f();
                        c var11 = d.d(var10);
                        Object var12 = var11.a(p0);
                    }
                    if (var12 == null) {
                        z0 var13 = z0.c();
                    } else {
                        z0 var14 = z0.d(var12);
                        boolean var15 = "internal_error".equals(var4);
                        if (var15) {
                        } else {
                        }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return z0.e;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(z0 p0, g p1) {
        z0$c var1 = p0.f();
        int var2 = var1.ordinal();
        if (z0$a.a[var2] != 1) {
            if (z0$a.a[var2] != 2) {
                if (z0$a.a[var2] != 3) {
                    p1.v0("other");
                    return;
                }
                p1.v0("internal_error");
                return;
            }
            p1.t0();
            this.r("invalid_argument", p1);
            p1.C("invalid_argument");
            c var3 = d.f();
            c var4 = d.d(var3);
            String var5 = z0.b(p0);
            var4.k(var5, p1);
            p1.x();
            return;
        }
        p1.t0();
        this.r("path", p1);
        p1.C("path");
        m0 var6 = z0.a(p0);
        m0$b.b.t(var6, p1);
        p1.x();
        return;
    }
}
