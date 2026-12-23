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
        f0$a var1 = new f0$a();
        f0$a.b = var1;
        return;
    }

    public f0$a() {
        super();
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
        if (!p1) {
            c.h(p0);
            String var1 = a.q(p0);
        } else {
        }
        if (0 == 0) {
            m var2 = p0.v();
            if (var2 == m.x0) {
                String var3 = p0.r();
                m var4 = p0.i0();
                boolean var5 = "path".equals(var3);
                if (var5) {
                    c var6 = d.f();
                    Object var7 = var6.a(p0);
                    continue;
                }
                boolean var8 = "recursive".equals(var3);
                if (var8) {
                    c var9 = d.a();
                    Object var10 = var9.a(p0);
                    continue;
                }
                boolean var11 = "include_media_info".equals(var3);
                if (var11) {
                    c var12 = d.a();
                    Object var13 = var12.a(p0);
                    continue;
                }
                boolean var14 = "include_deleted".equals(var3);
                if (var14) {
                    c var15 = d.a();
                    Object var16 = var15.a(p0);
                    continue;
                }
                boolean var17 = "include_has_explicit_shared_members".equals(var3);
                if (var17) {
                    c var18 = d.a();
                    Object var19 = var18.a(p0);
                    continue;
                }
                boolean var20 = "include_mounted_folders".equals(var3);
                if (var20) {
                    c var21 = d.a();
                    Object var22 = var21.a(p0);
                    continue;
                }
                boolean var23 = "limit".equals(var3);
                if (var23) {
                    c var24 = d.h();
                    c var25 = d.d(var24);
                    Object var26 = var25.a(p0);
                    continue;
                }
                boolean var27 = "shared_link".equals(var3);
                if (var27) {
                    e var28 = d.e(j1$a.b);
                    Object var29 = var28.a(p0);
                    continue;
                }
                boolean var30 = "include_property_groups".equals(var3);
                if (var30) {
                    c var31 = d.d(g$b.b);
                    Object var32 = var31.a(p0);
                    continue;
                }
                boolean var33 = "include_non_downloadable_files".equals(var3);
                if (var33) {
                    c var34 = d.a();
                    Object var35 = var34.a(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                boolean var36 = Boolean.FALSE.booleanValue();
                boolean var37 = Boolean.FALSE.booleanValue();
                boolean var38 = Boolean.FALSE.booleanValue();
                boolean var39 = Boolean.FALSE.booleanValue();
                boolean var40 = Boolean.TRUE.booleanValue();
                boolean var41 = Boolean.TRUE.booleanValue();
                f0 var42 = new f0(null, var36, var37, var38, var39, var40, null, null, null, var41);
                if (!p1) {
                    c.e(p0);
                }
                String var43 = var42.a();
                b.a(var42, var43);
                return var42;
            }
            a0.h(p0, "Required field \"path\" missing.");
            return null;
        }
        String var44 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var44);
        return null;
    }

    public void v(f0 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("path");
        c var1 = d.f();
        var1.k(p0.a, p1);
        p1.C("recursive");
        c var2 = d.a();
        Boolean var3 = Boolean.valueOf(p0.b);
        var2.k(var3, p1);
        p1.C("include_media_info");
        c var4 = d.a();
        Boolean var5 = Boolean.valueOf(p0.c);
        var4.k(var5, p1);
        p1.C("include_deleted");
        c var6 = d.a();
        Boolean var7 = Boolean.valueOf(p0.d);
        var6.k(var7, p1);
        p1.C("include_has_explicit_shared_members");
        c var8 = d.a();
        Boolean var9 = Boolean.valueOf(p0.e);
        var8.k(var9, p1);
        p1.C("include_mounted_folders");
        c var10 = d.a();
        Boolean var11 = Boolean.valueOf(p0.f);
        var10.k(var11, p1);
        if (p0.g != null) {
            p1.C("limit");
            c var12 = d.h();
            c var13 = d.d(var12);
            var13.k(p0.g, p1);
        }
        if (p0.h != null) {
            p1.C("shared_link");
            e var14 = d.e(j1$a.b);
            var14.k(p0.h, p1);
        }
        if (p0.i != null) {
            p1.C("include_property_groups");
            c var15 = d.d(g$b.b);
            var15.k(p0.i, p1);
        }
        p1.C("include_non_downloadable_files");
        c var16 = d.a();
        Boolean var17 = Boolean.valueOf(p0.j);
        var16.k(var17, p1);
        if (!p2) {
            p1.x();
        }
        return;
    }
}
