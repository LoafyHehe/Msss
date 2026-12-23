// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.h$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class h$b extends f {

    public static final h$b b;

    static {
        h$b var1 = new h$b();
        h$b.b = var1;
        return;
    }

    public h$b() {
        super();
        return;
    }

    public Object a(j p0) {
        h var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public h s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "path_lookup".equals(var4);
            if (var5) {
                c.f("path_lookup", p0);
                m0 var6 = m0$b.b.s(p0);
                h var7 = h.g(var6);
            } else {
                boolean var8 = "path_write".equals(var4);
                if (var8) {
                    c.f("path_write", p0);
                    r2 var9 = r2$b.b.s(p0);
                    h var10 = h.h(var9);
                } else {
                    boolean var11 = "too_many_write_operations".equals(var4);
                    if (var11) {
                    } else {
                        boolean var12 = "too_many_files".equals(var4);
                        if (var12) {
                        } else {
                        }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return h.f;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(h p0, g p1) {
        h$c var1 = p0.i();
        int var2 = var1.ordinal();
        if (h$a.a[var2] != 1) {
            if (h$a.a[var2] != 2) {
                if (h$a.a[var2] != 3) {
                    if (h$a.a[var2] != 4) {
                        p1.v0("other");
                        return;
                    }
                    p1.v0("too_many_files");
                    return;
                }
                p1.v0("too_many_write_operations");
                return;
            }
            p1.t0();
            this.r("path_write", p1);
            p1.C("path_write");
            r2 var3 = h.b(p0);
            r2$b.b.t(var3, p1);
            p1.x();
            return;
        }
        p1.t0();
        this.r("path_lookup", p1);
        p1.C("path_lookup");
        m0 var4 = h.a(p0);
        m0$b.b.t(var4, p1);
        p1.x();
        return;
    }
}
