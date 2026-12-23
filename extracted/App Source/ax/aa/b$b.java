// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.b$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

public class b$b extends f {

    public static final b$b b;

    static {
        b$b var1 = new b$b();
        b$b.b = var1;
        return;
    }

    public b$b() {
        super();
        return;
    }

    public Object a(j p0) {
        b var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public b s(j p0) {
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
                b var8 = b.e(var7);
            } else {
                boolean var9 = "restricted_content".equals(var4);
                if (var9) {
                } else {
                    boolean var10 = "other".equals(var4);
                    if (var10) {
                    } else {
                        boolean var11 = "path".equals(var4);
                        if (var11) {
                            c.f("path", p0);
                            c var12 = c$b.b.s(p0);
                            b var13 = b.c(var12);
                        } else {
                            boolean var14 = "unsupported_folder".equals(var4);
                            if (var14) {
                            } else {
                                boolean var15 = "property_field_too_large".equals(var4);
                                if (!var15) { break; }
                                boolean var16 = "does_not_fit_template".equals(var4);
                                if (!var16) { break; }
                                boolean var17 = "duplicate_property_groups".equals(var4);
                                if (!var17) { break; }
                            }
                        }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return b.i;
            String var18 = "Unknown tag: ".concat(var4);
            a0.h(p0, var18);
            return null;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(b p0, g p1) {
        b$c var1 = p0.d();
        int var2 = var1.ordinal();
        switch (b$a.a[var2]) { /* cases omitted */ }
        b$c var3 = p0.d();
        a0.o(var3, "Unrecognized tag: ");
        return;
        "Unrecognized tag: ".v0("duplicate_property_groups");
        return;
        "Unrecognized tag: ".v0("does_not_fit_template");
        return;
        "Unrecognized tag: ".v0("property_field_too_large");
        return;
        "Unrecognized tag: ".v0("unsupported_folder");
        return;
        "Unrecognized tag: ".t0();
        this.r("path", "Unrecognized tag: ");
        "Unrecognized tag: ".C("path");
        c var4 = b.b("unsupported_folder");
        c$b.b.t(var4, "Unrecognized tag: ");
        "Unrecognized tag: ".x();
        return;
        "Unrecognized tag: ".v0("other");
        return;
        "Unrecognized tag: ".v0("restricted_content");
        return;
        "Unrecognized tag: ".t0();
        this.r("template_not_found", "Unrecognized tag: ");
        "Unrecognized tag: ".C("template_not_found");
        c var5 = d.f();
        String var6 = b.a("restricted_content");
        var5.k(var6, "Unrecognized tag: ");
        "Unrecognized tag: ".x();
        return;
    }
}
