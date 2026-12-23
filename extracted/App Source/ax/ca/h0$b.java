// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.h0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class h0$b extends f {

    public static final h0$b b;

    static {
        h0$b var1 = new h0$b();
        h0$b.b = var1;
        return;
    }

    public h0$b() {
        super();
        return;
    }

    public Object a(j p0) {
        h0 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public h0 s(j p0) {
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
                h0 var7 = h0.b(var6);
            } else {
                boolean var8 = "reset".equals(var4);
                if (var8) {
                } else {
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return h0.d;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(h0 p0, g p1) {
        h0$c var1 = p0.c();
        int var2 = var1.ordinal();
        if (h0$a.a[var2] != 1) {
            if (h0$a.a[var2] != 2) {
                p1.v0("other");
                return;
            }
            p1.v0("reset");
            return;
        }
        p1.t0();
        this.r("path", p1);
        p1.C("path");
        m0 var3 = h0.a(p0);
        m0$b.b.t(var3, p1);
        p1.x();
        return;
    }
}
