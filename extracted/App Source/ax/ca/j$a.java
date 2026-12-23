// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.j$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class j$a extends e {

    public static final j$a b;

    static {
        j$a var1 = new j$a();
        j$a.b = var1;
        return;
    }

    public j$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        j var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public j u(j p0, boolean p1) {
        if (!p1) {
            c.h(p0);
            String var1 = a.q(p0);
        } else {
        }
        if (0 == 0) {
            m var2 = p0.v();
            if (var2 == m.x0) {
                String var3 = p0.r();
                m var4 = p0.i0();
                boolean var5 = "metadata".equals(var3);
                if (var5) {
                    Object var6 = p0$a.b.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                j var7 = new j(null);
                if (!p1) {
                    c.e(p0);
                }
                String var8 = var7.a();
                b.a(var7, var8);
                return var7;
            }
            a0.h(p0, "Required field \"metadata\" missing.");
            return null;
        }
        String var9 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var9);
        return null;
    }

    public void v(j p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("metadata");
        p0$a.b.k(p0.a, p1);
        if (!p2) {
            p1.x();
        }
        return;
    }
}
