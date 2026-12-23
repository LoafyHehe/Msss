// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.o2$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class o2$a extends e {

    public static final o2$a b;

    static {
        o2$a var1 = new o2$a();
        o2$a.b = var1;
        return;
    }

    public o2$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        o2 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public o2 u(j p0, boolean p1) {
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
                boolean var5 = "reason".equals(var3);
                if (var5) {
                    r2 var6 = r2$b.b.s(p0);
                    continue;
                }
                boolean var7 = "upload_session_id".equals(var3);
                if (var7) {
                    c var8 = d.f();
                    Object var9 = var8.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                if (0 != 0) {
                    o2 var10 = new o2(null, null);
                    if (!p1) {
                        c.e(p0);
                    }
                    String var11 = var10.b();
                    b.a(var10, var11);
                    return var10;
                }
                a0.h(p0, "Required field \"upload_session_id\" missing.");
                return null;
            }
            a0.h(p0, "Required field \"reason\" missing.");
            return null;
        }
        String var12 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var12);
        return null;
    }

    public void v(o2 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("reason");
        r2$b.b.t(p0.a, p1);
        p1.C("upload_session_id");
        c var1 = d.f();
        var1.k(p0.b, p1);
        if (!p2) {
            p1.x();
        }
        return;
    }
}
