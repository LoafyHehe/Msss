// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.q$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class q$a extends e {

    public static final q$a b;

    static {
        q$a var1 = new q$a();
        q$a.b = var1;
        return;
    }

    public q$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        q var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public q u(j p0, boolean p1) {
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
                boolean var5 = "export_as".equals(var3);
                if (var5) {
                    Object var6 = b.i(p0);
                    continue;
                }
                boolean var7 = "export_options".equals(var3);
                if (var7) {
                    c var8 = d.f();
                    c var9 = d.c(var8);
                    c var10 = d.d(var9);
                    Object var11 = var10.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            q var12 = new q(null, null);
            if (!p1) {
                c.e(p0);
            }
            String var13 = var12.a();
            b.a(var12, var13);
            return var12;
        }
        String var14 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var14);
        return null;
    }

    public void v(q p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        if (p0.a != null) {
            c var1 = u.e("export_as", p1);
            var1.k(p0.a, p1);
        }
        if (p0.b != null) {
            p1.C("export_options");
            c var2 = d.f();
            c var3 = d.c(var2);
            c var4 = d.d(var3);
            var4.k(p0.b, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
