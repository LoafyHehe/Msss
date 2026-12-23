// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.h2$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class h2$a extends e {

    public static final h2$a b;

    static {
        h2$a var1 = new h2$a();
        h2$a.b = var1;
        return;
    }

    public h2$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        h2 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public h2 u(j p0, boolean p1) {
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
                boolean var5 = "close".equals(var3);
                if (var5) {
                    c var6 = d.a();
                    Object var7 = var6.a(p0);
                    continue;
                }
                boolean var8 = "session_type".equals(var3);
                if (var8) {
                    c var9 = d.d(m2$b.b);
                    Object var10 = var9.a(p0);
                    continue;
                }
                boolean var11 = "content_hash".equals(var3);
                if (var11) {
                    Object var12 = b.i(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            boolean var13 = Boolean.FALSE.booleanValue();
            h2 var14 = new h2(var13, null, null);
            if (!p1) {
                c.e(p0);
            }
            String var15 = var14.a();
            b.a(var14, var15);
            return var14;
        }
        String var16 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var16);
        return null;
    }

    public void v(h2 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("close");
        c var1 = d.a();
        Boolean var2 = Boolean.valueOf(p0.a);
        var1.k(var2, p1);
        if (p0.b != null) {
            p1.C("session_type");
            c var3 = d.d(m2$b.b);
            var3.k(p0.b, p1);
        }
        if (p0.c != null) {
            c var4 = u.e("content_hash", p1);
            var4.k(p0.c, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
