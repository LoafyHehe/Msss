// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.e0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class e0$a extends e {

    public static final e0$a b;

    static {
        e0$a var1 = new e0$a();
        e0$a.b = var1;
        return;
    }

    public e0$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        e0 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public e0 u(j p0, boolean p1) {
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
                boolean var5 = "highlight_str".equals(var3);
                if (var5) {
                    c var6 = d.f();
                    Object var7 = var6.a(p0);
                    continue;
                }
                boolean var8 = "is_highlighted".equals(var3);
                if (var8) {
                    c var9 = d.a();
                    Object var10 = var9.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                if (0 != 0) {
                    boolean var11 = 0.booleanValue();
                    e0 var12 = new e0(null, var11);
                    if (!p1) {
                        c.e(p0);
                    }
                    String var13 = var12.a();
                    b.a(var12, var13);
                    return var12;
                }
                a0.h(p0, "Required field \"is_highlighted\" missing.");
                return null;
            }
            a0.h(p0, "Required field \"highlight_str\" missing.");
            return null;
        }
        String var14 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var14);
        return null;
    }

    public void v(e0 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("highlight_str");
        c var1 = d.f();
        var1.k(p0.a, p1);
        p1.C("is_highlighted");
        c var2 = d.a();
        Boolean var3 = Boolean.valueOf(p0.b);
        var2.k(var3, p1);
        if (!p2) {
            p1.x();
        }
        return;
    }
}
