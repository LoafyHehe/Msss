// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.b2$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class b2$a extends e {

    public static final b2$a b;

    static {
        b2$a var1 = new b2$a();
        b2$a.b = var1;
        return;
    }

    public b2$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        b2 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public b2 u(j p0, boolean p1) {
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
                boolean var5 = "cursor".equals(var3);
                if (var5) {
                    Object var6 = a2$a.b.a(p0);
                    continue;
                }
                boolean var7 = "commit".equals(var3);
                if (var7) {
                    Object var8 = a$b.b.a(p0);
                    continue;
                }
                boolean var9 = "content_hash".equals(var3);
                if (var9) {
                    Object var10 = b.i(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                if (0 != 0) {
                    b2 var11 = new b2(null, null, null);
                    if (!p1) {
                        c.e(p0);
                    }
                    String var12 = var11.a();
                    b.a(var11, var12);
                    return var11;
                }
                a0.h(p0, "Required field \"commit\" missing.");
                return null;
            }
            a0.h(p0, "Required field \"cursor\" missing.");
            return null;
        }
        String var13 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var13);
        return null;
    }

    public void v(b2 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("cursor");
        a2$a.b.k(p0.a, p1);
        p1.C("commit");
        a$b.b.k(p0.b, p1);
        if (p0.c != null) {
            c var1 = u.e("content_hash", p1);
            var1.k(p0.c, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
