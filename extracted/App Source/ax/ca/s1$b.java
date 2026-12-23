// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.s1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class s1$b extends e {

    public static final s1$b b;

    static {
        new s1$b();
        s1$b.b = new s1$b();
        return;
    }

    public s1$b() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        s1 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public s1 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 233]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 174]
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
        boolean var58 = "content_hash".equals(var51);
        if (var58 == null || var58 == 0) {
            // jump to target [offset 11]
        }
        Object var62 = b.i(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 34]
        }
        boolean var67 = var31.booleanValue();
        boolean var68 = var44.booleanValue();
        boolean var69 = var57.booleanValue();
        new s1(var20, var25, var67, var38, var68, var51, var69, var62);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var75 = new s1(var20, var25, var67, var38, var68, var51, var69, var62).b();
        b.a(new s1(var20, var25, var67, var38, var68, var51, var69, var62), var75);
        return new s1(var20, var25, var67, var38, var68, var51, var69, var62);
        a0.h(var75, "Required field \"path\" missing.");
        return var67;
        String var80 = e.b("No subtype found that matches tag: \"", var44, "\"");
        a0.h(var75, var80);
        return var67;
    }

    public void v(s1 p0, g p1, boolean p2) {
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
        if (p0.h == null || p0.h == 0) {
            // jump to target [offset 13]
        }
        c var39 = u.e("content_hash", p1);
        var39.k(p0.h, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
