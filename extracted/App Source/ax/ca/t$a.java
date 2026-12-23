// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.t$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class t$a extends e {

    public static final t$a b;

    static {
        t$a var1 = new t$a();
        t$a.b = var1;
        return;
    }

    public t$a() {
        super();
        return;
    }

    public Object s(j p0, boolean p1) {
        t var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public t u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 17]
        }
        c.h(p0);
        String var5 = a.q(p0);
        boolean var6 = "file".equals(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 518]
        }
        m var13 = p0.v();
        if (var13 != m.x0) {
            // jump to target [offset 408]
        }
        String var17 = p0.r();
        m var18 = p0.i0();
        boolean var19 = "name".equals(var17);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 13]
        }
        c var23 = d.f();
        Object var24 = var23.a(p0);
        boolean var25 = "id".equals(var17);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 13]
        }
        c var29 = d.f();
        Object var30 = var29.a(p0);
        boolean var31 = "client_modified".equals(var17);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 13]
        }
        c var35 = d.g();
        Object var36 = var35.a(p0);
        boolean var37 = "server_modified".equals(var17);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 13]
        }
        c var41 = d.g();
        Object var42 = var41.a(p0);
        boolean var43 = "rev".equals(var17);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 13]
        }
        c var47 = d.f();
        Object var48 = var47.a(p0);
        boolean var49 = "size".equals(var17);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 14]
        }
        c var53 = d.i();
        Object var54 = var53.a(p0);
        boolean var55 = "path_lower".equals(var17);
        if (var55 == null || var55 == 0) {
            // jump to target [offset 11]
        }
        Object var59 = b.i(p0);
        boolean var60 = "path_display".equals(var59);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 11]
        }
        Object var64 = b.i(p0);
        boolean var65 = "parent_shared_folder_id".equals(var64);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 11]
        }
        Object var69 = b.i(p0);
        boolean var70 = "preview_url".equals(var69);
        if (var70 == null || var70 == 0) {
            // jump to target [offset 11]
        }
        Object var74 = b.i(p0);
        boolean var75 = "media_info".equals(var74);
        if (var75 == null || var75 == 0) {
            // jump to target [offset 17]
        }
        c var79 = d.d(n0$b.b);
        Object var80 = var79.a(p0);
        boolean var81 = "symlink_info".equals(var80);
        if (var81 == null || var81 == 0) {
            // jump to target [offset 18]
        }
        e var85 = d.e(l1$a.b);
        Object var86 = var85.a(p0);
        boolean var87 = "sharing_info".equals(var86);
        if (var87 == null || var87 == 0) {
            // jump to target [offset 18]
        }
        e var91 = d.e(v$a.b);
        Object var92 = var91.a(p0);
        boolean var93 = "is_downloadable".equals(var92);
        if (var93 == null || var93 == 0) {
            // jump to target [offset 14]
        }
        c var97 = d.a();
        Object var98 = var97.a(p0);
        boolean var99 = "export_info".equals(var92);
        if (var99 == null || var99 == 0) {
            // jump to target [offset 18]
        }
        e var103 = d.e(q$a.b);
        Object var104 = var103.a(p0);
        boolean var105 = "property_groups".equals(var104);
        if (var105 == null || var105 == 0) {
            // jump to target [offset 22]
        }
        c var109 = d.c(e$a.b);
        c var110 = d.d(var109);
        Object var111 = var110.a(p0);
        boolean var112 = "has_explicit_shared_members".equals(var111);
        if (var112 == null || var112 == 0) {
            // jump to target [offset 20]
        }
        c var116 = d.a();
        c var117 = d.d(var116);
        Object var118 = var117.a(p0);
        boolean var119 = "content_hash".equals(var118);
        if (var119 == null || var119 == 0) {
            // jump to target [offset 12]
        }
        // ... (62 additional opcodes)
    }

    public void v(t p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        this.r("file", p1);
        p1.C("name");
        c var7 = d.f();
        var7.k(p0.a, p1);
        p1.C("id");
        c var10 = d.f();
        var10.k(p0.f, p1);
        p1.C("client_modified");
        c var13 = d.g();
        var13.k(p0.g, p1);
        p1.C("server_modified");
        c var16 = d.g();
        var16.k(p0.h, p1);
        p1.C("rev");
        c var19 = d.f();
        var19.k(p0.i, p1);
        p1.C("size");
        c var22 = d.i();
        Long var23 = Long.valueOf(p0.j, r2);
        var22.k(var23, p1);
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 13]
        }
        c var28 = u.e("path_lower", p1);
        var28.k(p0.b, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 13]
        }
        c var33 = u.e("path_display", p1);
        var33.k(p0.c, p1);
        if (p0.d == null || p0.d == 0) {
            // jump to target [offset 13]
        }
        c var38 = u.e("parent_shared_folder_id", p1);
        var38.k(p0.d, p1);
        if (p0.e == null || p0.e == 0) {
            // jump to target [offset 13]
        }
        c var43 = u.e("preview_url", p1);
        var43.k(p0.e, p1);
        if (p0.k == null || p0.k == 0) {
            // jump to target [offset 18]
        }
        p1.C("media_info");
        c var49 = d.d(n0$b.b);
        var49.k(p0.k, p1);
        if (p0.l == null || p0.l == 0) {
            // jump to target [offset 18]
        }
        p1.C("symlink_info");
        e var55 = d.e(l1$a.b);
        var55.k(p0.l, p1);
        if (p0.m == null || p0.m == 0) {
            // jump to target [offset 18]
        }
        p1.C("sharing_info");
        e var61 = d.e(v$a.b);
        var61.k(p0.m, p1);
        p1.C("is_downloadable");
        c var64 = d.a();
        Boolean var65 = Boolean.valueOf(p0.n);
        var64.k(var65, p1);
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 18]
        }
        p1.C("export_info");
        e var71 = d.e(q$a.b);
        var71.k(p0.o, p1);
        if (p0.p == null || p0.p == 0) {
            // jump to target [offset 22]
        }
        p1.C("property_groups");
        c var77 = d.c(e$a.b);
        c var78 = d.d(var77);
        var78.k(p0.p, p1);
        if (p0.q == null || p0.q == 0) {
            // jump to target [offset 20]
        }
        p1.C("has_explicit_shared_members");
        c var84 = d.a();
        c var85 = d.d(var84);
        var85.k(p0.q, p1);
        if (p0.r == null || p0.r == 0) {
            // jump to target [offset 13]
        }
        c var90 = u.e("content_hash", p1);
        var90.k(p0.r, p1);
        if (p0.s == null || p0.s == 0) {
            // jump to target [offset 18]
        }
        p1.C("file_lock_info");
        e var96 = d.e(s$a.b);
        var96.k(p0.s, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
