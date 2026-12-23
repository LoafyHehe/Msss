// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.m1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class m1$b extends e {

    public static final m1$b b;

    static {
        m1$b var1 = new m1$b();
        m1$b.b = var1;
        return;
    }

    public m1$b() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        m1 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public m1 u(j p0, boolean p1) {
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
                boolean var5 = "path".equals(var3);
                if (var5) {
                    c var6 = d.f();
                    Object var7 = var6.a(p0);
                    continue;
                }
                boolean var8 = "format".equals(var3);
                if (var8) {
                    p1 var9 = p1$b.b.s(p0);
                    continue;
                }
                boolean var10 = "size".equals(var3);
                if (var10) {
                    r1 var11 = r1$b.b.s(p0);
                    continue;
                }
                boolean var12 = "mode".equals(var3);
                if (var12) {
                    q1 var13 = q1$b.b.s(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                m1 var14 = new m1(null, p1.q, r1.X, q1.q);
                if (!p1) {
                    c.e(p0);
                }
                String var15 = var14.b();
                b.a(var14, var15);
                return var14;
            }
            a0.h(p0, "Required field \"path\" missing.");
            return null;
        }
        String var16 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var16);
        return null;
    }

    public void v(m1 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("path");
        c var1 = d.f();
        var1.k(p0.a, p1);
        p1.C("format");
        p1$b.b.t(p0.b, p1);
        p1.C("size");
        r1$b.b.t(p0.c, p1);
        p1.C("mode");
        q1$b.b.t(p0.d, p1);
        if (!p2) {
            p1.x();
        }
        return;
    }
}
