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
        new u0$a();
        u0$a.b = new u0$a();
        return;
    }

    public u0$a() {
        new e();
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
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 170]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 110]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "from_path".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 14]
        }
        c var19 = d.f();
        Object var20 = var19.a(p0);
        boolean var21 = "to_path".equals(var20);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 14]
        }
        c var25 = d.f();
        Object var26 = var25.a(p0);
        boolean var27 = "allow_shared_folder".equals(var26);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 13]
        }
        c var31 = d.a();
        Object var32 = var31.a(p0);
        boolean var33 = "autorename".equals(var26);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 13]
        }
        c var37 = d.a();
        Object var38 = var37.a(p0);
        boolean var39 = "allow_ownership_transfer".equals(var26);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 13]
        }
        c var43 = d.a();
        Object var44 = var43.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 40]
        }
        if (var26 == null || var26 == 0) {
            // jump to target [offset 32]
        }
        boolean var52 = var32.booleanValue();
        boolean var53 = var38.booleanValue();
        boolean var54 = var44.booleanValue();
        new u0(var20, var26, var52, var53, var54);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var60 = new u0(var20, var26, var52, var53, var54).a();
        b.a(new u0(var20, var26, var52, var53, var54), var60);
        return new u0(var20, var26, var52, var53, var54);
        a0.h(var60, "Required field \"to_path\" missing.");
        return 0;
        a0.h(var60, "Required field \"from_path\" missing.");
        return 0;
        String var67 = e.b("No subtype found that matches tag: \"", var32, "\"");
        a0.h(var60, var67);
        return 0;
    }

    public void v(u0 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("from_path");
        c var6 = d.f();
        var6.k(p0.a, p1);
        p1.C("to_path");
        c var9 = d.f();
        var9.k(p0.b, p1);
        p1.C("allow_shared_folder");
        c var12 = d.a();
        Boolean var13 = Boolean.valueOf(p0.c);
        var12.k(var13, p1);
        p1.C("autorename");
        c var16 = d.a();
        Boolean var17 = Boolean.valueOf(p0.d);
        var16.k(var17, p1);
        p1.C("allow_ownership_transfer");
        c var20 = d.a();
        Boolean var21 = Boolean.valueOf(p0.e);
        var20.k(var21, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
