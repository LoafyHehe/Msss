// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.y$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class y$a extends e {

    public static final y$a b;

    static {
        y$a var1 = new y$a();
        y$a.b = var1;
        return;
    }

    public y$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        y var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public y u(j p0, boolean p1) {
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
                boolean var5 = "read_only".equals(var3);
                if (var5) {
                    c var6 = d.a();
                    Object var7 = var6.a(p0);
                    continue;
                }
                boolean var8 = "parent_shared_folder_id".equals(var3);
                if (var8) {
                    Object var9 = b.i(p0);
                    continue;
                }
                boolean var10 = "shared_folder_id".equals(var3);
                if (var10) {
                    Object var11 = b.i(p0);
                    continue;
                }
                boolean var12 = "traverse_only".equals(var3);
                if (var12) {
                    c var13 = d.a();
                    Object var14 = var13.a(p0);
                    continue;
                }
                boolean var15 = "no_access".equals(var3);
                if (var15) {
                    c var16 = d.a();
                    Object var17 = var16.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                boolean var18 = 0.booleanValue();
                boolean var19 = Boolean.FALSE.booleanValue();
                boolean var20 = Boolean.FALSE.booleanValue();
                y var21 = new y(var18, null, null, var19, var20);
                if (!p1) {
                    c.e(p0);
                }
                String var22 = var21.a();
                b.a(var21, var22);
                return var21;
            }
            a0.h(p0, "Required field \"read_only\" missing.");
            return null;
        }
        String var23 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var23);
        return null;
    }

    public void v(y p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("read_only");
        c var1 = d.a();
        Boolean var2 = Boolean.valueOf(p0.a);
        var1.k(var2, p1);
        if (p0.b != null) {
            c var3 = u.e("parent_shared_folder_id", p1);
            var3.k(p0.b, p1);
        }
        if (p0.c != null) {
            c var4 = u.e("shared_folder_id", p1);
            var4.k(p0.c, p1);
        }
        p1.C("traverse_only");
        c var5 = d.a();
        Boolean var6 = Boolean.valueOf(p0.d);
        var5.k(var6, p1);
        p1.C("no_access");
        c var7 = d.a();
        Boolean var8 = Boolean.valueOf(p0.e);
        var7.k(var8, p1);
        if (!p2) {
            p1.x();
        }
        return;
    }
}
