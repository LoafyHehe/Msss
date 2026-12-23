// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.f$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

public class f$a extends e {

    public static final f$a b;

    static {
        new f$a();
        f$a.b = new f$a();
        return;
    }

    public f$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        f var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public f u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 184]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 113]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "given_name".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 14]
        }
        c var19 = d.f();
        Object var20 = var19.a(p0);
        boolean var21 = "surname".equals(var20);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 14]
        }
        c var25 = d.f();
        Object var26 = var25.a(p0);
        boolean var27 = "familiar_name".equals(var26);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 14]
        }
        c var31 = d.f();
        Object var32 = var31.a(p0);
        boolean var33 = "display_name".equals(var32);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 14]
        }
        c var37 = d.f();
        Object var38 = var37.a(p0);
        boolean var39 = "abbreviated_name".equals(var38);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 14]
        }
        c var43 = d.f();
        Object var44 = var43.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 52]
        }
        if (var26 == null || var26 == 0) {
            // jump to target [offset 44]
        }
        if (var32 == null || var32 == 0) {
            // jump to target [offset 36]
        }
        if (var38 == null || var38 == 0) {
            // jump to target [offset 28]
        }
        if (var44 == null || var44 == 0) {
            // jump to target [offset 20]
        }
        new f(var20, var26, var32, var38, var44);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var66 = new f(var20, var26, var32, var38, var44).b();
        b.a(new f(var20, var26, var32, var38, var44), var66);
        return new f(var20, var26, var32, var38, var44);
        a0.h(var66, "Required field \"abbreviated_name\" missing.");
        return 0;
        a0.h(var66, "Required field \"display_name\" missing.");
        return 0;
        a0.h(var66, "Required field \"familiar_name\" missing.");
        return 0;
        a0.h(var66, "Required field \"surname\" missing.");
        return 0;
        a0.h(var66, "Required field \"given_name\" missing.");
        return 0;
        String var79 = e.b("No subtype found that matches tag: \"", var44, "\"");
        a0.h(var66, var79);
        return 0;
    }

    public void v(f p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("given_name");
        c var6 = d.f();
        var6.k(p0.a, p1);
        p1.C("surname");
        c var9 = d.f();
        var9.k(p0.b, p1);
        p1.C("familiar_name");
        c var12 = d.f();
        var12.k(p0.c, p1);
        p1.C("display_name");
        c var15 = d.f();
        var15.k(p0.d, p1);
        p1.C("abbreviated_name");
        c var18 = d.f();
        var18.k(p0.e, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
