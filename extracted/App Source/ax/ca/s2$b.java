// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.s2$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class s2$b extends f {

    public static final s2$b b;

    static {
        s2$b var1 = new s2$b();
        s2$b.b = var1;
        return;
    }

    public s2$b() {
        super();
        return;
    }

    public Object a(j p0) {
        s2 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public s2 s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "add".equals(var4);
            if (var5) {
            } else {
                boolean var6 = "overwrite".equals(var4);
                if (var6) {
                } else {
                    boolean var7 = "update".equals(var4);
                    if (!var7) { break; }
                    c.f("update", p0);
                    c var8 = d.f();
                    Object var9 = var8.a(p0);
                    s2 var10 = s2.c(var9);
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return var10;
            String var11 = "Unknown tag: ".concat(var4);
            a0.h(p0, var11);
            return null;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(s2 p0, g p1) {
        s2$c var1 = p0.b();
        int var2 = var1.ordinal();
        if (s2$a.a[var2] != 1) {
            if (s2$a.a[var2] != 2) {
                if (s2$a.a[var2] == 3) {
                    p1.t0();
                    this.r("update", p1);
                    p1.C("update");
                    c var3 = d.f();
                    String var4 = s2.a(p0);
                    var3.k(var4, p1);
                    p1.x();
                    return;
                }
                s2$c var5 = p0.b();
                a0.o(var5, "Unrecognized tag: ");
                return;
            }
            p1.v0("overwrite");
            return;
        }
        p1.v0("add");
        return;
    }
}
