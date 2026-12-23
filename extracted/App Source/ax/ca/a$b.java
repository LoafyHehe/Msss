// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class a$b extends e {

    public static final a$b b;

    static {
        a$b var1 = new a$b();
        a$b.b = var1;
        return;
    }

    public a$b() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        a var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public a u(j p0, boolean p1) {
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
                boolean var8 = "mode".equals(var3);
                if (var8) {
                    s2 var9 = s2$b.b.s(p0);
                    continue;
                }
                boolean var10 = "autorename".equals(var3);
                if (var10) {
                    c var11 = d.a();
                    Object var12 = var11.a(p0);
                    continue;
                }
                boolean var13 = "client_modified".equals(var3);
                if (var13) {
                    c var14 = d.g();
                    c var15 = d.d(var14);
                    Object var16 = var15.a(p0);
                    continue;
                }
                boolean var17 = "mute".equals(var3);
                if (var17) {
                    c var18 = d.a();
                    Object var19 = var18.a(p0);
                    continue;
                }
                boolean var20 = "property_groups".equals(var3);
                if (var20) {
                    c var21 = d.c(e$a.b);
                    c var22 = d.d(var21);
                    Object var23 = var22.a(p0);
                    continue;
                }
                boolean var24 = "strict_conflict".equals(var3);
                if (var24) {
                    c var25 = d.a();
                    Object var26 = var25.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                boolean var27 = Boolean.FALSE.booleanValue();
                boolean var28 = Boolean.FALSE.booleanValue();
                boolean var29 = Boolean.FALSE.booleanValue();
                a var30 = new a(null, s2.c, var27, null, var28, null, var29);
                if (!p1) {
                    c.e(p0);
                }
                String var31 = var30.b();
                b.a(var30, var31);
                return var30;
            }
            a0.h(p0, "Required field \"path\" missing.");
            return null;
        }
        String var32 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var32);
        return null;
    }

    public void v(a p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("path");
        c var1 = d.f();
        var1.k(p0.a, p1);
        p1.C("mode");
        s2$b.b.t(p0.b, p1);
        p1.C("autorename");
        c var2 = d.a();
        Boolean var3 = Boolean.valueOf(p0.c);
        var2.k(var3, p1);
        if (p0.d != null) {
            p1.C("client_modified");
            c var4 = d.g();
            c var5 = d.d(var4);
            var5.k(p0.d, p1);
        }
        p1.C("mute");
        c var6 = d.a();
        Boolean var7 = Boolean.valueOf(p0.e);
        var6.k(var7, p1);
        if (p0.f != null) {
            p1.C("property_groups");
            c var8 = d.c(e$a.b);
            c var9 = d.d(var8);
            var9.k(p0.f, p1);
        }
        p1.C("strict_conflict");
        c var10 = d.a();
        Boolean var11 = Boolean.valueOf(p0.g);
        var10.k(var11, p1);
        if (!p2) {
            p1.x();
        }
        return;
    }
}
