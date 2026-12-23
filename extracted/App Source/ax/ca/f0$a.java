// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.f0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class f0$a extends e {

    public static final f0$a b;

    static {
        new f0$a();
        f0$a.b = new f0$a();
        return;
    }

    public f0$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        f0 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public f0 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 296]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 223]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "path".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 14]
        }
        c var19 = d.f();
        Object var20 = var19.a(p0);
        boolean var21 = "recursive".equals(var20);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 13]
        }
        c var25 = d.a();
        Object var26 = var25.a(p0);
        boolean var27 = "include_media_info".equals(var20);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 13]
        }
        c var31 = d.a();
        Object var32 = var31.a(p0);
        boolean var33 = "include_deleted".equals(var20);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 13]
        }
        c var37 = d.a();
        Object var38 = var37.a(p0);
        boolean var39 = "include_has_explicit_shared_members".equals(var20);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 13]
        }
        c var43 = d.a();
        Object var44 = var43.a(p0);
        boolean var45 = "include_mounted_folders".equals(var20);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 14]
        }
        c var49 = d.a();
        Object var50 = var49.a(p0);
        boolean var51 = "limit".equals(var20);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 19]
        }
        c var55 = d.h();
        c var56 = d.d(var55);
        Object var57 = var56.a(p0);
        boolean var58 = "shared_link".equals(var57);
        if (var58 == null || var58 == 0) {
            // jump to target [offset 18]
        }
        e var62 = d.e(j1$a.b);
        Object var63 = var62.a(p0);
        boolean var64 = "include_property_groups".equals(var63);
        if (var64 == null || var64 == 0) {
            // jump to target [offset 18]
        }
        c var68 = d.d(g$b.b);
        Object var69 = var68.a(p0);
        boolean var70 = "include_non_downloadable_files".equals(var69);
        if (var70 == null || var70 == 0) {
            // jump to target [offset 14]
        }
        c var74 = d.a();
        Object var75 = var74.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 44]
        }
        boolean var80 = var26.booleanValue();
        boolean var81 = var32.booleanValue();
        boolean var82 = var38.booleanValue();
        boolean var83 = var44.booleanValue();
        boolean var84 = var50.booleanValue();
        boolean var85 = var75.booleanValue();
        new f0(var20, var80, var81, var82, var83, var84, var57, var63, var69, var85);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var91 = new f0(var20, var80, var81, var82, var83, var84, var57, var63, var69, var85).a();
        b.a(new f0(var20, var80, var81, var82, var83, var84, var57, var63, var69, var85), var91);
        return new f0(var20, var80, var81, var82, var83, var84, var57, var63, var69, var85);
        a0.h(var91, "Required field \"path\" missing.");
        return 0;
        String var96 = e.b("No subtype found that matches tag: \"", "Required field \"path\" missing.", "\"");
        a0.h(var91, var96);
        return 0;
    }

    public void v(f0 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("path");
        c var6 = d.f();
        var6.k(p0.a, p1);
        p1.C("recursive");
        c var9 = d.a();
        Boolean var10 = Boolean.valueOf(p0.b);
        var9.k(var10, p1);
        p1.C("include_media_info");
        c var13 = d.a();
        Boolean var14 = Boolean.valueOf(p0.c);
        var13.k(var14, p1);
        p1.C("include_deleted");
        c var17 = d.a();
        Boolean var18 = Boolean.valueOf(p0.d);
        var17.k(var18, p1);
        p1.C("include_has_explicit_shared_members");
        c var21 = d.a();
        Boolean var22 = Boolean.valueOf(p0.e);
        var21.k(var22, p1);
        p1.C("include_mounted_folders");
        c var25 = d.a();
        Boolean var26 = Boolean.valueOf(p0.f);
        var25.k(var26, p1);
        if (p0.g == null || p0.g == 0) {
            // jump to target [offset 20]
        }
        p1.C("limit");
        c var32 = d.h();
        c var33 = d.d(var32);
        var33.k(p0.g, p1);
        if (p0.h == null || p0.h == 0) {
            // jump to target [offset 18]
        }
        p1.C("shared_link");
        e var39 = d.e(j1$a.b);
        var39.k(p0.h, p1);
        if (p0.i == null || p0.i == 0) {
            // jump to target [offset 18]
        }
        p1.C("include_property_groups");
        c var45 = d.d(g$b.b);
        var45.k(p0.i, p1);
        p1.C("include_non_downloadable_files");
        c var48 = d.a();
        Boolean var49 = Boolean.valueOf(p0.j);
        var48.k(var49, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
