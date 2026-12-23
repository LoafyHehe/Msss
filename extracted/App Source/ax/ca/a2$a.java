// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.a2$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class a2$a extends e {

    public static final a2$a b;

    static {
        a2$a var1 = new a2$a();
        a2$a.b = var1;
        return;
    }

    public a2$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        a2 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public a2 u(j p0, boolean p1) {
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
                boolean var5 = "session_id".equals(var3);
                if (var5) {
                    c var6 = d.f();
                    Object var7 = var6.a(p0);
                    continue;
                }
                boolean var8 = "offset".equals(var3);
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
                    a2 var12 = new a2(null, var11, var2);
                    if (!p1) {
                        c.e(p0);
                    }
                    String var13 = var12.a();
                    b.a(var12, var13);
                    return var12;
                }
                a0.h(p0, "Required field \"offset\" missing.");
                return null;
            }
            a0.h(p0, "Required field \"session_id\" missing.");
            return null;
        }
        String var14 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var14);
        return null;
    }

    public void v(a2 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("session_id");
        c var1 = d.f();
        var1.k(p0.a, p1);
        p1.C("offset");
        c var2 = d.i();
        Long var3 = Long.valueOf(p0.b, r2);
        var2.k(var3, p1);
        if (!p2) {
            p1.x();
        }
        return;
    }
}
