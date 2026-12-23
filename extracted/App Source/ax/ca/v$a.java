// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.v$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class v$a extends e {

    public static final v$a b;

    static {
        v$a var1 = new v$a();
        v$a.b = var1;
        return;
    }

    public v$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        v var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public v u(j p0, boolean p1) {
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
                    c var9 = d.f();
                    Object var10 = var9.a(p0);
                    continue;
                }
                boolean var11 = "modified_by".equals(var3);
                if (var11) {
                    Object var12 = b.i(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                if (0 != 0) {
                    boolean var13 = 0.booleanValue();
                    v var14 = new v(var13, null, null);
                    if (!p1) {
                        c.e(p0);
                    }
                    String var15 = var14.a();
                    b.a(var14, var15);
                    return var14;
                }
                a0.h(p0, "Required field \"parent_shared_folder_id\" missing.");
                return null;
            }
            a0.h(p0, "Required field \"read_only\" missing.");
            return null;
        }
        String var16 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var16);
        return null;
    }

    public void v(v p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("read_only");
        c var1 = d.a();
        Boolean var2 = Boolean.valueOf(p0.a);
        var1.k(var2, p1);
        p1.C("parent_shared_folder_id");
        c var3 = d.f();
        var3.k(p0.b, p1);
        if (p0.c != null) {
            c var4 = u.e("modified_by", p1);
            var4.k(p0.c, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
