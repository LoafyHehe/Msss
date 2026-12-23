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
        if (!p1) {
            c.h(p0);
            String var1 = a.q(p0);
            boolean var2 = "file".equals(var1);
            if (!var2) { break; }
        }
        if (0 == 0) {
            m var3 = p0.v();
            if (var3 == m.x0) {
                String var4 = p0.r();
                m var5 = p0.i0();
                boolean var6 = "name".equals(var4);
                if (var6) {
                    c var7 = d.f();
                    Object var8 = var7.a(p0);
                    continue;
                }
                boolean var9 = "id".equals(var4);
                if (var9) {
                    c var10 = d.f();
                    Object var11 = var10.a(p0);
                    continue;
                }
                boolean var12 = "client_modified".equals(var4);
                if (var12) {
                    c var13 = d.g();
                    Object var14 = var13.a(p0);
                    continue;
                }
                boolean var15 = "server_modified".equals(var4);
                if (var15) {
                    c var16 = d.g();
                    Object var17 = var16.a(p0);
                    continue;
                }
                boolean var18 = "rev".equals(var4);
                if (var18) {
                    c var19 = d.f();
                    Object var20 = var19.a(p0);
                    continue;
                }
                boolean var21 = "size".equals(var4);
                if (var21) {
                    c var22 = d.i();
                    Object var23 = var22.a(p0);
                    continue;
                }
                boolean var24 = "path_lower".equals(var4);
                if (var24) {
                    Object var25 = b.i(p0);
                    continue;
                }
                boolean var26 = "path_display".equals(var4);
                if (var26) {
                    Object var27 = b.i(p0);
                    continue;
                }
                boolean var28 = "parent_shared_folder_id".equals(var4);
                if (var28) {
                    Object var29 = b.i(p0);
                    continue;
                }
                boolean var30 = "preview_url".equals(var4);
                if (var30) {
                    Object var31 = b.i(p0);
                    continue;
                }
                boolean var32 = "media_info".equals(var4);
                if (var32) {
                    c var33 = d.d(n0$b.b);
                    Object var34 = var33.a(p0);
                    continue;
                }
                boolean var35 = "symlink_info".equals(var4);
                if (var35) {
                    e var36 = d.e(l1$a.b);
                    Object var37 = var36.a(p0);
                    continue;
                }
                boolean var38 = "sharing_info".equals(var4);
                if (var38) {
                    e var39 = d.e(v$a.b);
                    Object var40 = var39.a(p0);
                    continue;
                }
                boolean var41 = "is_downloadable".equals(var4);
                if (var41) {
                    c var42 = d.a();
                    Object var43 = var42.a(p0);
                    continue;
                }
                boolean var44 = "export_info".equals(var4);
                if (var44) {
                    e var45 = d.e(q$a.b);
                    Object var46 = var45.a(p0);
                    continue;
                }
                boolean var47 = "property_groups".equals(var4);
                if (var47) {
                    c var48 = d.c(e$a.b);
                    c var49 = d.d(var48);
                    Object var50 = var49.a(p0);
                    continue;
                }
                boolean var51 = "has_explicit_shared_members".equals(var4);
                if (var51) {
                    c var52 = d.a();
                    c var53 = d.d(var52);
                    Object var54 = var53.a(p0);
                    continue;
                }
                boolean var55 = "content_hash".equals(var4);
                if (var55) {
                    Object var56 = b.i(p0);
                    continue;
                }
                boolean var57 = "file_lock_info".equals(var4);
                if (var57) {
                    e var58 = d.e(s$a.b);
                    Object var59 = var58.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                if (0 != 0) {
                    if (0 != 0) {
                        if (0 != 0) {
                            if (0 != 0) {
                                if (0 == 0) { break; }
                                long var60 = 0.longValue();
                                boolean var61 = Boolean.TRUE.booleanValue();
                                t var62 = new t(null, null, null, null, null, var60, m.x0, null, null, null, null, null, null, false, var61, null, null, null, null, 0);
                                if (p1) { break; }
                                c.e(p0);
                                String var63 = var62.d();
                                b.a(var62, var63);
                                return var62;
                                a0.h(p0, "Required field \"size\" missing.");
                                return null;
                            }
                            a0.h(p0, "Required field \"rev\" missing.");
                            return null;
                        }
                        a0.h(p0, "Required field \"server_modified\" missing.");
                        return null;
                    }
                    a0.h(p0, "Required field \"client_modified\" missing.");
                    return null;
                }
                a0.h(p0, "Required field \"id\" missing.");
                return null;
            }
            a0.h(p0, "Required field \"name\" missing.");
            return null;
        }
        String var64 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var64);
        return null;
    }

    public void v(t p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        this.r("file", p1);
        p1.C("name");
        c var1 = d.f();
        var1.k(p0.a, p1);
        p1.C("id");
        c var2 = d.f();
        var2.k(p0.f, p1);
        p1.C("client_modified");
        c var3 = d.g();
        var3.k(p0.g, p1);
        p1.C("server_modified");
        c var4 = d.g();
        var4.k(p0.h, p1);
        p1.C("rev");
        c var5 = d.f();
        var5.k(p0.i, p1);
        p1.C("size");
        c var6 = d.i();
        Long var7 = Long.valueOf(p0.j, r2);
        var6.k(var7, p1);
        if (p0.b != null) {
            c var8 = u.e("path_lower", p1);
            var8.k(p0.b, p1);
        }
        if (p0.c != null) {
            c var9 = u.e("path_display", p1);
            var9.k(p0.c, p1);
        }
        if (p0.d != null) {
            c var10 = u.e("parent_shared_folder_id", p1);
            var10.k(p0.d, p1);
        }
        if (p0.e != null) {
            c var11 = u.e("preview_url", p1);
            var11.k(p0.e, p1);
        }
        if (p0.k != null) {
            p1.C("media_info");
            c var12 = d.d(n0$b.b);
            var12.k(p0.k, p1);
        }
        if (p0.l != null) {
            p1.C("symlink_info");
            e var13 = d.e(l1$a.b);
            var13.k(p0.l, p1);
        }
        if (p0.m != null) {
            p1.C("sharing_info");
            e var14 = d.e(v$a.b);
            var14.k(p0.m, p1);
        }
        p1.C("is_downloadable");
        c var15 = d.a();
        Boolean var16 = Boolean.valueOf(p0.n);
        var15.k(var16, p1);
        if (p0.o != null) {
            p1.C("export_info");
            e var17 = d.e(q$a.b);
            var17.k(p0.o, p1);
        }
        if (p0.p != null) {
            p1.C("property_groups");
            c var18 = d.c(e$a.b);
            c var19 = d.d(var18);
            var19.k(p0.p, p1);
        }
        if (p0.q != null) {
            p1.C("has_explicit_shared_members");
            c var20 = d.a();
            c var21 = d.d(var20);
            var21.k(p0.q, p1);
        }
        if (p0.r != null) {
            c var22 = u.e("content_hash", p1);
            var22.k(p0.r, p1);
        }
        if (p0.s != null) {
            p1.C("file_lock_info");
            e var23 = d.e(s$a.b);
            var23.k(p0.s, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
