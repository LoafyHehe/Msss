// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.u0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class u0$a extends e {

    public static final u0$a b;

    static {
        u0$a var1 = new u0$a();
        u0$a.b = var1;
        return;
    }

    public u0$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        u0 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public u0 u(j p0, boolean p1) {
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
                boolean var5 = "from_path".equals(var3);
                if (var5) {
                    c var6 = d.f();
                    Object var7 = var6.a(p0);
                    continue;
                }
                boolean var8 = "to_path".equals(var3);
                if (var8) {
                    c var9 = d.f();
                    Object var10 = var9.a(p0);
                    continue;
                }
                boolean var11 = "allow_shared_folder".equals(var3);
                if (var11) {
                    c var12 = d.a();
                    Object var13 = var12.a(p0);
                    continue;
                }
                boolean var14 = "autorename".equals(var3);
                if (var14) {
                    c var15 = d.a();
                    Object var16 = var15.a(p0);
                    continue;
                }
                boolean var17 = "allow_ownership_transfer".equals(var3);
                if (var17) {
                    c var18 = d.a();
                    Object var19 = var18.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                if (0 != 0) {
                    boolean var20 = Boolean.FALSE.booleanValue();
                    boolean var21 = Boolean.FALSE.booleanValue();
                    boolean var22 = Boolean.FALSE.booleanValue();
                    u0 var23 = new u0(null, null, var20, var21, var22);
                    if (!p1) {
                        c.e(p0);
                    }
                    String var24 = var23.a();
                    b.a(var23, var24);
                    return var23;
                }
                a0.h(p0, "Required field \"to_path\" missing.");
                return null;
            }
            a0.h(p0, "Required field \"from_path\" missing.");
            return null;
        }
        String var25 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var25);
        return null;
    }

    public void v(u0 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("from_path");
        c var1 = d.f();
        var1.k(p0.a, p1);
        p1.C("to_path");
        c var2 = d.f();
        var2.k(p0.b, p1);
        p1.C("allow_shared_folder");
        c var3 = d.a();
        Boolean var4 = Boolean.valueOf(p0.c);
        var3.k(var4, p1);
        p1.C("autorename");
        c var5 = d.a();
        Boolean var6 = Boolean.valueOf(p0.d);
        var5.k(var6, p1);
        p1.C("allow_ownership_transfer");
        c var7 = d.a();
        Boolean var8 = Boolean.valueOf(p0.e);
        var7.k(var8, p1);
        if (!p2) {
            p1.x();
        }
        return;
    }
}
