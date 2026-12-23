// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class a$b extends e {

    public static final a$b b;

    static {
        new a$b();
        a$b.b = new a$b();
        return;
    }

    public a$b() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        a var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public a u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 215]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 157]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "path".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.f();
        Object var20 = var19.a(p0);
        boolean var21 = "mode".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 9]
        }
        s2 var25 = s2$b.b.s(p0);
        boolean var26 = "autorename".equals(var13);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 13]
        }
        c var30 = d.a();
        Object var31 = var30.a(p0);
        boolean var32 = "client_modified".equals(var13);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 18]
        }
        c var36 = d.g();
        c var37 = d.d(var36);
        Object var38 = var37.a(p0);
        boolean var39 = "mute".equals(var38);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 13]
        }
        c var43 = d.a();
        Object var44 = var43.a(p0);
        boolean var45 = "property_groups".equals(var38);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 21]
        }
        c var49 = d.c(e$a.b);
        c var50 = d.d(var49);
        Object var51 = var50.a(p0);
        boolean var52 = "strict_conflict".equals(var51);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 14]
        }
        c var56 = d.a();
        Object var57 = var56.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 34]
        }
        boolean var62 = var31.booleanValue();
        boolean var63 = var44.booleanValue();
        boolean var64 = var57.booleanValue();
        new a(var20, var25, var62, var38, var63, var51, var64);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var70 = new a(var20, var25, var62, var38, var63, var51, var64).b();
        b.a(new a(var20, var25, var62, var38, var63, var51, var64), var70);
        return new a(var20, var25, var62, var38, var63, var51, var64);
        a0.h(var70, "Required field \"path\" missing.");
        return var62;
        String var75 = e.b("No subtype found that matches tag: \"", var44, "\"");
        a0.h(var70, var75);
        return var62;
    }

    public void v(a p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("path");
        c var6 = d.f();
        var6.k(p0.a, p1);
        p1.C("mode");
        s2$b.b.t(p0.b, p1);
        p1.C("autorename");
        c var11 = d.a();
        Boolean var12 = Boolean.valueOf(p0.c);
        var11.k(var12, p1);
        if (p0.d == null || p0.d == 0) {
            // jump to target [offset 20]
        }
        p1.C("client_modified");
        c var18 = d.g();
        c var19 = d.d(var18);
        var19.k(p0.d, p1);
        p1.C("mute");
        c var22 = d.a();
        Boolean var23 = Boolean.valueOf(p0.e);
        var22.k(var23, p1);
        if (p0.f == null || p0.f == 0) {
            // jump to target [offset 22]
        }
        p1.C("property_groups");
        c var29 = d.c(e$a.b);
        c var30 = d.d(var29);
        var30.k(p0.f, p1);
        p1.C("strict_conflict");
        c var33 = d.a();
        Boolean var34 = Boolean.valueOf(p0.g);
        var33.k(var34, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
