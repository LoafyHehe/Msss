// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.o0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class o0$a extends e {

    public static final o0$a b;

    static {
        o0$a var1 = new o0$a();
        o0$a.b = var1;
        return;
    }

    public o0$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        o0 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public o0 u(j p0, boolean p1) {
        if (!p1) {
            c.h(p0);
            String var1 = a.q(p0);
            boolean var2 = "".equals(var1);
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
            o0 var16 = new o0(null, null, null);
        } else {
            boolean var17 = "".equals(null);
            if (var17) {
                o0 var18 = o0$a.b.u(p0, true);
            } else {
                boolean var19 = "photo".equals(null);
                if (var19) {
                    t0 var20 = t0$a.b.u(p0, true);
                } else {
                    boolean var21 = "video".equals(null);
                    if (!var21) { break; }
                    p2 var22 = p2$a.b.u(p0, true);
                }
            }
        }
        if (!p1) {
            c.e(p0);
        }
        String var23 = var22.a();
        b.a(var22, var23);
        return var22;
        String var24 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var24);
        return null;
    }

    public void v(o0 p0, g p1, boolean p2) {
        if ((p0 instanceof t0)) {
            t0$a.b.v(p0, p1, p2);
            return;
        }
        if ((p0 instanceof p2)) {
            p2$a.b.v(p0, p1, p2);
            return;
        }
        if (!p2) {
            p1.t0();
        }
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
