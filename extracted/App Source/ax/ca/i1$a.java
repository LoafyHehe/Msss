// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.i1$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class i1$a extends e {

    public static final i1$a b;

    static {
        i1$a var1 = new i1$a();
        i1$a.b = var1;
        return;
    }

    public i1$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        i1 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public i1 u(j p0, boolean p1) {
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
                boolean var5 = "matches".equals(var3);
                if (var5) {
                    c var6 = d.c(d1$a.b);
                    Object var7 = var6.a(p0);
                    continue;
                }
                boolean var8 = "has_more".equals(var3);
                if (var8) {
                    c var9 = d.a();
                    Object var10 = var9.a(p0);
                    continue;
                }
                boolean var11 = "cursor".equals(var3);
                if (var11) {
                    Object var12 = b.i(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                if (0 != 0) {
                    boolean var13 = 0.booleanValue();
                    i1 var14 = new i1(null, var13, null);
                    if (!p1) {
                        c.e(p0);
                    }
                    String var15 = var14.b();
                    b.a(var14, var15);
                    return var14;
                }
                a0.h(p0, "Required field \"has_more\" missing.");
                return null;
            }
            a0.h(p0, "Required field \"matches\" missing.");
            return null;
        }
        String var16 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var16);
        return null;
    }

    public void v(i1 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("matches");
        c var1 = d.c(d1$a.b);
        var1.k(p0.a, p1);
        p1.C("has_more");
        c var2 = d.a();
        Boolean var3 = Boolean.valueOf(p0.b);
        var2.k(var3, p1);
        if (p0.c != null) {
            c var4 = u.e("cursor", p1);
            var4.k(p0.c, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
