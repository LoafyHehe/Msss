// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.z$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class z$a extends e {

    public static final z$a b;

    static {
        z$a var1 = new z$a();
        z$a.b = var1;
        return;
    }

    public z$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        z var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public z u(j p0, boolean p1) {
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
                boolean var8 = "include_media_info".equals(var3);
                if (var8) {
                    c var9 = d.a();
                    Object var10 = var9.a(p0);
                    continue;
                }
                boolean var11 = "include_deleted".equals(var3);
                if (var11) {
                    c var12 = d.a();
                    Object var13 = var12.a(p0);
                    continue;
                }
                boolean var14 = "include_has_explicit_shared_members".equals(var3);
                if (var14) {
                    c var15 = d.a();
                    Object var16 = var15.a(p0);
                    continue;
                }
                boolean var17 = "include_property_groups".equals(var3);
                if (var17) {
                    c var18 = d.d(g$b.b);
                    Object var19 = var18.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                boolean var20 = Boolean.FALSE.booleanValue();
                boolean var21 = Boolean.FALSE.booleanValue();
                boolean var22 = Boolean.FALSE.booleanValue();
                z var23 = new z(null, var20, var21, var22, null);
                if (!p1) {
                    c.e(p0);
                }
                String var24 = var23.a();
                b.a(var23, var24);
                return var23;
            }
            a0.h(p0, "Required field \"path\" missing.");
            return null;
        }
        String var25 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var25);
        return null;
    }

    public void v(z p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("path");
        c var1 = d.f();
        var1.k(p0.a, p1);
        p1.C("include_media_info");
        c var2 = d.a();
        Boolean var3 = Boolean.valueOf(p0.b);
        var2.k(var3, p1);
        p1.C("include_deleted");
        c var4 = d.a();
        Boolean var5 = Boolean.valueOf(p0.c);
        var4.k(var5, p1);
        p1.C("include_has_explicit_shared_members");
        c var6 = d.a();
        Boolean var7 = Boolean.valueOf(p0.d);
        var6.k(var7, p1);
        if (p0.e != null) {
            p1.C("include_property_groups");
            c var8 = d.d(g$b.b);
            var8.k(p0.e, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
