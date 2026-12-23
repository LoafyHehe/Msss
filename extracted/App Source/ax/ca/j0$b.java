// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.j0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class j0$b extends f {

    public static final j0$b b;

    static {
        j0$b var1 = new j0$b();
        j0$b.b = var1;
        return;
    }

    public j0$b() {
        super();
        return;
    }

    public Object a(j p0) {
        j0 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public j0 s(j p0) {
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
                j0 var7 = j0.e(var6);
            } else {
                boolean var8 = "template_error".equals(var4);
                if (var8) {
                    c.f("template_error", p0);
                    f var9 = f$b.b.s(p0);
                    j0 var10 = j0.g(var9);
                } else {
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return j0.d;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(j0 p0, g p1) {
        j0$c var1 = p0.f();
        int var2 = var1.ordinal();
        if (j0$a.a[var2] != 1) {
            if (j0$a.a[var2] != 2) {
                p1.v0("other");
                return;
            }
            p1.t0();
            this.r("template_error", p1);
            p1.C("template_error");
            f var3 = j0.b(p0);
            f$b.b.t(var3, p1);
            p1.x();
            return;
        }
        p1.t0();
        this.r("path", p1);
        p1.C("path");
        m0 var4 = j0.a(p0);
        m0$b.b.t(var4, p1);
        p1.x();
        return;
    }
}
