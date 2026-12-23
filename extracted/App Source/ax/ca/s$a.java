// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.s$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class s$a extends e {

    public static final s$a b;

    static {
        s$a var1 = new s$a();
        s$a.b = var1;
        return;
    }

    public s$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        s var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public s u(j p0, boolean p1) {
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
                boolean var5 = "is_lockholder".equals(var3);
                if (var5) {
                    c var6 = d.a();
                    c var7 = d.d(var6);
                    Object var8 = var7.a(p0);
                    continue;
                }
                boolean var9 = "lockholder_name".equals(var3);
                if (var9) {
                    Object var10 = b.i(p0);
                    continue;
                }
                boolean var11 = "lockholder_account_id".equals(var3);
                if (var11) {
                    Object var12 = b.i(p0);
                    continue;
                }
                boolean var13 = "created".equals(var3);
                if (var13) {
                    c var14 = d.g();
                    c var15 = d.d(var14);
                    Object var16 = var15.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            s var17 = new s(null, null, null, null);
            if (!p1) {
                c.e(p0);
            }
            String var18 = var17.a();
            b.a(var17, var18);
            return var17;
        }
        String var19 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var19);
        return null;
    }

    public void v(s p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        if (p0.a != null) {
            p1.C("is_lockholder");
            c var1 = d.a();
            c var2 = d.d(var1);
            var2.k(p0.a, p1);
        }
        if (p0.b != null) {
            c var3 = u.e("lockholder_name", p1);
            var3.k(p0.b, p1);
        }
        if (p0.c != null) {
            c var4 = u.e("lockholder_account_id", p1);
            var4.k(p0.c, p1);
        }
        if (p0.d != null) {
            p1.C("created");
            c var5 = d.g();
            c var6 = d.d(var5);
            var6.k(p0.d, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
