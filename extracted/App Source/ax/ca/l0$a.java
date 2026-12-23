// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.l0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class l0$a extends e {

    public static final l0$a b;

    static {
        l0$a var1 = new l0$a();
        l0$a.b = var1;
        return;
    }

    public l0$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        l0 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public l0 u(j p0, boolean p1) {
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
                boolean var5 = "entries".equals(var3);
                if (var5) {
                    c var6 = d.c(p0$a.b);
                    Object var7 = var6.a(p0);
                    continue;
                }
                boolean var8 = "cursor".equals(var3);
                if (var8) {
                    c var9 = d.f();
                    Object var10 = var9.a(p0);
                    continue;
                }
                boolean var11 = "has_more".equals(var3);
                if (var11) {
                    c var12 = d.a();
                    Object var13 = var12.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                if (0 != 0) {
                    if (0 != 0) {
                        boolean var14 = 0.booleanValue();
                        l0 var15 = new l0(null, null, var14);
                        if (!p1) {
                            c.e(p0);
                        }
                        String var16 = var15.d();
                        b.a(var15, var16);
                        return var15;
                    }
                    a0.h(p0, "Required field \"has_more\" missing.");
                    return null;
                }
                a0.h(p0, "Required field \"cursor\" missing.");
                return null;
            }
            a0.h(p0, "Required field \"entries\" missing.");
            return null;
        }
        String var17 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var17);
        return null;
    }

    public void v(l0 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("entries");
        c var1 = d.c(p0$a.b);
        var1.k(p0.a, p1);
        p1.C("cursor");
        c var2 = d.f();
        var2.k(p0.b, p1);
        p1.C("has_more");
        c var3 = d.a();
        Boolean var4 = Boolean.valueOf(p0.c);
        var3.k(var4, p1);
        if (!p2) {
            p1.x();
        }
        return;
    }
}
