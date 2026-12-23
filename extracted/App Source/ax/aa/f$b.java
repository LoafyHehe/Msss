// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.f$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

public class f$b extends f {

    public static final f$b b;

    static {
        f$b var1 = new f$b();
        f$b.b = var1;
        return;
    }

    public f$b() {
        super();
        return;
    }

    public Object a(j p0) {
        f var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public f s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "template_not_found".equals(var4);
            if (var5) {
                c.f("template_not_found", p0);
                c var6 = d.f();
                Object var7 = var6.a(p0);
                f var8 = f.c(var7);
            } else {
                boolean var9 = "restricted_content".equals(var4);
                if (var9) {
                } else {
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return f.d;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(f p0, g p1) {
        f$c var1 = p0.b();
        int var2 = var1.ordinal();
        if (f$a.a[var2] != 1) {
            if (f$a.a[var2] != 2) {
                p1.v0("other");
                return;
            }
            p1.v0("restricted_content");
            return;
        }
        p1.t0();
        this.r("template_not_found", p1);
        p1.C("template_not_found");
        c var3 = d.f();
        String var4 = f.a(p0);
        var3.k(var4, p1);
        p1.x();
        return;
    }
}
