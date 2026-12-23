// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.l$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class l$a extends e {

    public static final l$a b;

    static {
        l$a var1 = new l$a();
        l$a.b = var1;
        return;
    }

    public l$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        l var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public l u(j p0, boolean p1) {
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
                boolean var5 = "height".equals(var3);
                if (var5) {
                    c var6 = d.i();
                    Object var7 = var6.a(p0);
                    continue;
                }
                boolean var8 = "width".equals(var3);
                if (var8) {
                    c var9 = d.i();
                    Object var10 = var9.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                if (0 != 0) {
                    long var11 = 0.longValue();
                    long var12 = 0.longValue();
                    l var13 = new l(var11, m.x0, var12, 0);
                    if (!p1) {
                        c.e(p0);
                    }
                    String var14 = var13.a();
                    b.a(var13, var14);
                    return var13;
                }
                a0.h(p0, "Required field \"width\" missing.");
                return null;
            }
            a0.h(p0, "Required field \"height\" missing.");
            return null;
        }
        String var15 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var15);
        return null;
    }

    public void v(l p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("height");
        c var1 = d.i();
        Long var2 = Long.valueOf(p0.a, r2);
        var1.k(var2, p1);
        p1.C("width");
        c var3 = d.i();
        Long var4 = Long.valueOf(p0.b, r2);
        var3.k(var4, p1);
        if (!p2) {
            p1.x();
        }
        return;
    }
}
