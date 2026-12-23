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
        e1$b var1 = new e1$b();
        e1$b.b = var1;
        return;
    }

    public e1$b() {
        super();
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
        if (!p1) {
            c.h(p0);
            String var1 = a.q(p0);
        } else {
        }
        if (0 == 0) {
            Long var2 = Long.valueOf(100L, r3);
            m var3 = p0.v();
            if (var3 == m.x0) {
                String var4 = p0.r();
                m var5 = p0.i0();
                boolean var6 = "path".equals(var4);
                if (var6) {
                    Object var7 = b.i(p0);
                    continue;
                }
                boolean var8 = "max_results".equals(var4);
                if (var8) {
                    c var9 = d.i();
                    Object var10 = var9.a(p0);
                    continue;
                }
                boolean var11 = "order_by".equals(var4);
                if (var11) {
                    c var12 = d.d(f1$b.b);
                    Object var13 = var12.a(p0);
                    continue;
                }
                boolean var14 = "file_status".equals(var4);
                if (var14) {
                    w var15 = w$b.b.s(p0);
                    continue;
                }
                boolean var16 = "filename_only".equals(var4);
                if (var16) {
                    c var17 = d.a();
                    Object var18 = var17.a(p0);
                    continue;
                }
                boolean var19 = "file_extensions".equals(var4);
                if (var19) {
                    c var20 = d.f();
                    c var21 = d.c(var20);
                    c var22 = d.d(var21);
                    Object var23 = var22.a(p0);
                    continue;
                }
                boolean var24 = "file_categories".equals(var4);
                if (var24) {
                    c var25 = d.c(r$b.b);
                    c var26 = d.d(var25);
                    Object var27 = var26.a(p0);
                    continue;
                }
                boolean var28 = "account_id".equals(var4);
                if (var28) {
                    Object var29 = b.i(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            long var30 = var2.longValue();
            boolean var31 = Boolean.FALSE.booleanValue();
            e1 var32 = new e1(null, var30, r8, null, w.q, var31, null, null, 0);
            if (!p1) {
                c.e(p0);
            }
            String var33 = var32.b();
            b.a(var32, var33);
            return var32;
        }
        String var34 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var34);
        return null;
    }

    public void v(e1 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        if (p0.a != null) {
            c var1 = u.e("path", p1);
            var1.k(p0.a, p1);
        }
        p1.C("max_results");
        c var2 = d.i();
        Long var3 = Long.valueOf(p0.b, r2);
        var2.k(var3, p1);
        if (p0.c != null) {
            p1.C("order_by");
            c var4 = d.d(f1$b.b);
            var4.k(p0.c, p1);
        }
        p1.C("file_status");
        w$b.b.t(p0.d, p1);
        p1.C("filename_only");
        c var5 = d.a();
        Boolean var6 = Boolean.valueOf(p0.e);
        var5.k(var6, p1);
        if (p0.f != null) {
            p1.C("file_extensions");
            c var7 = d.f();
            c var8 = d.c(var7);
            c var9 = d.d(var8);
            var9.k(p0.f, p1);
        }
        if (p0.g != null) {
            p1.C("file_categories");
            c var10 = d.c(r$b.b);
            c var11 = d.d(var10);
            var11.k(p0.g, p1);
        }
        if (p0.h != null) {
            c var12 = u.e("account_id", p1);
            var12.k(p0.h, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
