// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.p2$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class p2$a extends e {

    public static final p2$a b;

    static {
        p2$a var1 = new p2$a();
        p2$a.b = var1;
        return;
    }

    public p2$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        p2 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public p2 u(j p0, boolean p1) {
        if (!p1) {
            c.h(p0);
            String var1 = a.q(p0);
            boolean var2 = "video".equals(var1);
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
                boolean var16 = "duration".equals(var4);
                if (var16) {
                    c var17 = d.i();
                    c var18 = d.d(var17);
                    Object var19 = var18.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            p2 var20 = new p2(null, null, null, null);
            if (!p1) {
                c.e(p0);
            }
            String var21 = var20.a();
            b.a(var20, var21);
            return var20;
        }
        String var22 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var22);
        return null;
    }

    public void v(p2 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        this.r("video", p1);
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
        if (p0.d != null) {
            p1.C("duration");
            c var5 = d.i();
            c var6 = d.d(var5);
            var6.k(p0.d, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
