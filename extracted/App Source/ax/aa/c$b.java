// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.c$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class c$b extends f {

    public static final c$b b;

    static {
        c$b var1 = new c$b();
        c$b.b = var1;
        return;
    }

    public c$b() {
        super();
        return;
    }

    public Object a(j p0) {
        c var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public c s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "malformed_path".equals(var4);
            if (var5) {
                c.f("malformed_path", p0);
                c var6 = d.f();
                Object var7 = var6.a(p0);
                c var8 = c.b(var7);
            } else {
                boolean var9 = "not_found".equals(var4);
                if (var9) {
                } else {
                    boolean var10 = "not_file".equals(var4);
                    if (var10) {
                    } else {
                        boolean var11 = "not_folder".equals(var4);
                        if (var11) {
                        } else {
                            boolean var12 = "restricted_content".equals(var4);
                            if (var12) {
                            } else {
                            }
                        }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return c.g;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(c p0, g p1) {
        c$c var1 = p0.c();
        int var2 = var1.ordinal();
        if (c$a.a[var2] != 1) {
            if (c$a.a[var2] != 2) {
                if (c$a.a[var2] != 3) {
                    if (c$a.a[var2] != 4) {
                        if (c$a.a[var2] != 5) {
                            p1.v0("other");
                            return;
                        }
                        p1.v0("restricted_content");
                        return;
                    }
                    p1.v0("not_folder");
                    return;
                }
                p1.v0("not_file");
                return;
            }
            p1.v0("not_found");
            return;
        }
        p1.t0();
        this.r("malformed_path", p1);
        p1.C("malformed_path");
        c var3 = d.f();
        String var4 = c.a(p0);
        var3.k(var4, p1);
        p1.x();
        return;
    }
}
