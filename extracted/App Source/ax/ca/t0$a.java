// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.t0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class t0$a extends e {

    public static final t0$a b;

    static {
        t0$a var1 = new t0$a();
        t0$a.b = var1;
        return;
    }

    public t0$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        t0 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public t0 u(j p0, boolean p1) {
        if (!p1) {
            c.h(p0);
            String var1 = a.q(p0);
            boolean var2 = "photo".equals(var1);
            if (!var2) { break; }
        }
        if (0 == 0) {
            m var3 = p0.v();
            if (var3 == m.x0) {
                String var4 = p0.r();
                m var5 = p0.i0();
                boolean var6 = "dimensions".equals(var4);
                if (var6) {
                    e var7 = d.e(l$a.b);
                    Object var8 = var7.a(p0);
                    continue;
                }
                boolean var9 = "location".equals(var4);
                if (var9) {
                    e var10 = d.e(d0$a.b);
                    Object var11 = var10.a(p0);
                    continue;
                }
                boolean var12 = "time_taken".equals(var4);
                if (var12) {
                    c var13 = d.g();
                    c var14 = d.d(var13);
                    Object var15 = var14.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            t0 var16 = new t0(null, null, null);
            if (!p1) {
                c.e(p0);
            }
            String var17 = var16.a();
            b.a(var16, var17);
            return var16;
        }
        String var18 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var18);
        return null;
    }

    public void v(t0 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        this.r("photo", p1);
        if (p0.a != null) {
            p1.C("dimensions");
            e var1 = d.e(l$a.b);
            var1.k(p0.a, p1);
        }
        if (p0.b != null) {
            p1.C("location");
            e var2 = d.e(d0$a.b);
            var2.k(p0.b, p1);
        }
        if (p0.c != null) {
            p1.C("time_taken");
            c var3 = d.g();
            c var4 = d.d(var3);
            var4.k(p0.c, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
