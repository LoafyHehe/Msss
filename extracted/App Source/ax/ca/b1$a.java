// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.b1$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class b1$a extends e {

    public static final b1$a b;

    static {
        b1$a var1 = new b1$a();
        b1$a.b = var1;
        return;
    }

    public b1$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        b1 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public b1 u(j p0, boolean p1) {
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
                boolean var5 = "include_highlights".equals(var3);
                if (var5) {
                    c var6 = d.a();
                    Object var7 = var6.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            boolean var8 = Boolean.FALSE.booleanValue();
            b1 var9 = new b1(var8);
            if (!p1) {
                c.e(p0);
            }
            String var10 = var9.a();
            b.a(var9, var10);
            return var9;
        }
        String var11 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var11);
        return null;
    }

    public void v(b1 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("include_highlights");
        c var1 = d.a();
        Boolean var2 = Boolean.valueOf(p0.a);
        var1.k(var2, p1);
        if (!p2) {
            p1.x();
        }
        return;
    }
}
