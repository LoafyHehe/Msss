// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.w1$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class w1$a extends e {

    public static final w1$a b;

    static {
        w1$a var1 = new w1$a();
        w1$a.b = var1;
        return;
    }

    public w1$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        w1 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public w1 u(j p0, boolean p1) {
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
                boolean var7 = "close".equals(var3);
                if (var7) {
                    c var8 = d.a();
                    Object var9 = var8.a(p0);
                    continue;
                }
                boolean var10 = "content_hash".equals(var3);
                if (var10) {
                    Object var11 = b.i(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                boolean var12 = Boolean.FALSE.booleanValue();
                w1 var13 = new w1(null, var12, null);
                if (!p1) {
                    c.e(p0);
                }
                String var14 = var13.a();
                b.a(var13, var14);
                return var13;
            }
            a0.h(p0, "Required field \"cursor\" missing.");
            return null;
        }
        String var15 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var15);
        return null;
    }

    public void v(w1 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("cursor");
        a2$a.b.k(p0.a, p1);
        p1.C("close");
        c var1 = d.a();
        Boolean var2 = Boolean.valueOf(p0.b);
        var1.k(var2, p1);
        if (p0.c != null) {
            c var3 = u.e("content_hash", p1);
            var3.k(p0.c, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
