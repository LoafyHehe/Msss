// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.m2$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class m2$b extends f {

    public static final m2$b b;

    static {
        m2$b var1 = new m2$b();
        m2$b.b = var1;
        return;
    }

    public m2$b() {
        super();
        return;
    }

    public Object a(j p0) {
        m2 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public m2 s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "sequential".equals(var4);
            if (var5) {
            } else {
                boolean var6 = "concurrent".equals(var4);
                if (var6) {
                } else {
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return m2.Y;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(m2 p0, g p1) {
        int var1 = p0.ordinal();
        if (m2$a.a[var1] != 1) {
            if (m2$a.a[var1] != 2) {
                p1.v0("other");
                return;
            }
            p1.v0("concurrent");
            return;
        }
        p1.v0("sequential");
        return;
    }
}
