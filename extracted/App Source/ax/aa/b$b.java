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
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 134]
        }
        boolean var12 = "template_not_found".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 20]
        }
        c.f("template_not_found", p0);
        c var17 = d.f();
        Object var18 = var17.a(p0);
        b var19 = b.e(var18);
        boolean var20 = "restricted_content".equals(var19);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 5]
        }
        boolean var24 = "other".equals(b.d);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 5]
        }
        boolean var28 = "path".equals(b.e);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 16]
        }
        c.f("path", p0);
        c var33 = c$b.b.s(p0);
        b var34 = b.c(var33);
        boolean var35 = "unsupported_folder".equals(var34);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 5]
        }
        boolean var39 = "property_field_too_large".equals(b.f);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 5]
        }
        boolean var43 = "does_not_fit_template".equals(b.g);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 5]
        }
        boolean var47 = "duplicate_property_groups".equals(b.h);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 13]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return b.i;
        String var57 = "Unknown tag: ".concat(b.i);
        a0.h(p0, var57);
        return 0;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(b p0, g p1) {
        b$c var1 = p0.d();
        int var2 = var1.ordinal();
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
        c var17 = b.b("unsupported_folder");
        c$b.b.t(var17, "Unrecognized tag: ");
        "Unrecognized tag: ".x();
        return;
        "Unrecognized tag: ".v0("other");
        return;
        "Unrecognized tag: ".v0("restricted_content");
        return;
        "Unrecognized tag: ".t0();
        this.r("template_not_found", "Unrecognized tag: ");
        "Unrecognized tag: ".C("template_not_found");
        c var28 = d.f();
        String var29 = b.a("restricted_content");
        var28.k(var29, "Unrecognized tag: ");
        "Unrecognized tag: ".x();
        return;
    }
}
