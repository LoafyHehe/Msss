// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.c$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class c$b extends f {

    public static final c$b b;

    static {
        c$b var1 = new c$b();
        c$b.b = var1;
        return;
    }

    public c$b() {
        super();
        return;
    }

    public Object a(j p0) {
        c var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public c s(j p0) {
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
                r2 var6 = r2$b.b.s(p0);
                c var7 = c.b(var6);
                if (0 == 0) {
                    c.n(p0);
                    c.e(p0);
                }
                return var7;
            }
            String var8 = "Unknown tag: ".concat(var4);
            a0.h(p0, var8);
            return null;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(c p0, g p1) {
        c$c var1 = p0.c();
        int var2 = var1.ordinal();
        if (c$a.a[var2] == 1) {
            p1.t0();
            this.r("path", p1);
            p1.C("path");
            r2 var3 = c.a(p0);
            r2$b.b.t(var3, p1);
            p1.x();
            return;
        }
        c$c var4 = p0.c();
        a0.o(var4, "Unrecognized tag: ");
        return;
    }
}
