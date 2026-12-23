// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.q1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class q1$b extends f {

    public static final q1$b b;

    static {
        q1$b var1 = new q1$b();
        q1$b.b = var1;
        return;
    }

    public q1$b() {
        super();
        return;
    }

    public Object a(j p0) {
        q1 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public q1 s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "strict".equals(var4);
            if (var5) {
            } else {
                boolean var6 = "bestfit".equals(var4);
                if (var6) {
                } else {
                    boolean var7 = "fitone_bestfit".equals(var4);
                    if (!var7) { break; }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return q1.Y;
            String var8 = "Unknown tag: ".concat(var4);
            a0.h(p0, var8);
            return null;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(q1 p0, g p1) {
        int var1 = p0.ordinal();
        if (q1$a.a[var1] != 1) {
            if (q1$a.a[var1] != 2) {
                if (q1$a.a[var1] == 3) {
                    p1.v0("fitone_bestfit");
                    return;
                }
                u.o(p0, "Unrecognized tag: ");
                return;
            }
            p1.v0("bestfit");
            return;
        }
        p1.v0("strict");
        return;
    }
}
