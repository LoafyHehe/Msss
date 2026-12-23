// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.n1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class n1$b extends f {

    public static final n1$b b;

    static {
        n1$b var1 = new n1$b();
        n1$b.b = var1;
        return;
    }

    public n1$b() {
        super();
        return;
    }

    public Object a(j p0) {
        n1 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public n1 s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "path".equals(var4);
            if (var5) {
                c.f("path", p0);
                m0 var6 = m0$b.b.s(p0);
                n1 var7 = n1.b(var6);
            } else {
                boolean var8 = "unsupported_extension".equals(var4);
                if (var8) {
                } else {
                    boolean var9 = "unsupported_image".equals(var4);
                    if (var9) {
                    } else {
                        boolean var10 = "conversion_error".equals(var4);
                        if (!var10) { break; }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return n1.e;
            String var11 = "Unknown tag: ".concat(var4);
            a0.h(p0, var11);
            return null;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(n1 p0, g p1) {
        n1$c var1 = p0.c();
        int var2 = var1.ordinal();
        if (n1$a.a[var2] != 1) {
            if (n1$a.a[var2] != 2) {
                if (n1$a.a[var2] != 3) {
                    if (n1$a.a[var2] == 4) {
                        p1.v0("conversion_error");
                        return;
                    }
                    n1$c var3 = p0.c();
                    a0.o(var3, "Unrecognized tag: ");
                    return;
                }
                p1.v0("unsupported_image");
                return;
            }
            p1.v0("unsupported_extension");
            return;
        }
        p1.t0();
        this.r("path", p1);
        p1.C("path");
        m0 var4 = n1.a(p0);
        m0$b.b.t(var4, p1);
        p1.x();
        return;
    }
}
