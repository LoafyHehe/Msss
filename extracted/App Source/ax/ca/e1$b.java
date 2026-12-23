// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.e1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class e1$b extends e {

    public static final e1$b b;

    static {
        new e1$b();
        e1$b.b = new e1$b();
        return;
    }

    public e1$b() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        e1 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public e1 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 231]
        }
        Long var9 = Long.valueOf(100L, r3);
        m var10 = p0.v();
        if (var10 != m.x0) {
            // jump to target [offset 181]
        }
        String var14 = p0.r();
        m var15 = p0.i0();
        boolean var16 = "path".equals(var14);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 10]
        }
        Object var20 = b.i(p0);
        boolean var21 = "max_results".equals(var20);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 14]
        }
        c var25 = d.i();
        Object var26 = var25.a(p0);
        boolean var27 = "order_by".equals(var26);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 16]
        }
        c var31 = d.d(f1$b.b);
        Object var32 = var31.a(p0);
        boolean var33 = "file_status".equals(var32);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 10]
        }
        w var37 = w$b.b.s(p0);
        boolean var38 = "filename_only".equals(var37);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 14]
        }
        c var42 = d.a();
        Object var43 = var42.a(p0);
        boolean var44 = "file_extensions".equals(var43);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 23]
        }
        c var48 = d.f();
        c var49 = d.c(var48);
        c var50 = d.d(var49);
        Object var51 = var50.a(p0);
        boolean var52 = "file_categories".equals(var51);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 21]
        }
        c var56 = d.c(r$b.b);
        c var57 = d.d(var56);
        Object var58 = var57.a(p0);
        boolean var59 = "account_id".equals(var58);
        if (var59 == null || var59 == 0) {
            // jump to target [offset 11]
        }
        Object var63 = b.i(p0);
        c.o(p0);
        long var65 = var26.longValue();
        boolean var66 = var43.booleanValue();
        new e1(var20, var65, r8, var32, var37, var66, var51, var58, var63);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var72 = new e1(var20, var65, r8, var32, var37, var66, var51, var58, var63).b();
        b.a(new e1(var20, var65, r8, var32, var37, var66, var51, var58, var63), var72);
        return new e1(var20, var65, r8, var32, var37, var66, var51, var58, var63);
        String var75 = e.b("No subtype found that matches tag: \"", var26, "\"");
        a0.h(var72, var75);
        return var63;
    }

    public void v(e1 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        if (p0.a == null || p0.a == 0) {
            // jump to target [offset 13]
        }
        c var8 = u.e("path", p1);
        var8.k(p0.a, p1);
        p1.C("max_results");
        c var11 = d.i();
        Long var12 = Long.valueOf(p0.b, r2);
        var11.k(var12, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 18]
        }
        p1.C("order_by");
        c var18 = d.d(f1$b.b);
        var18.k(p0.c, p1);
        p1.C("file_status");
        w$b.b.t(p0.d, p1);
        p1.C("filename_only");
        c var23 = d.a();
        Boolean var24 = Boolean.valueOf(p0.e);
        var23.k(var24, p1);
        if (p0.f == null || p0.f == 0) {
            // jump to target [offset 24]
        }
        p1.C("file_extensions");
        c var30 = d.f();
        c var31 = d.c(var30);
        c var32 = d.d(var31);
        var32.k(p0.f, p1);
        if (p0.g == null || p0.g == 0) {
            // jump to target [offset 22]
        }
        p1.C("file_categories");
        c var38 = d.c(r$b.b);
        c var39 = d.d(var38);
        var39.k(p0.g, p1);
        if (p0.h == null || p0.h == 0) {
            // jump to target [offset 13]
        }
        c var44 = u.e("account_id", p1);
        var44.k(p0.h, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
