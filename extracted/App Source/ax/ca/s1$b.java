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
        s1$b var1 = new s1$b();
        s1$b.b = var1;
        return;
    }

    public s1$b() {
        super();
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
                boolean var8 = "mode".equals(var3);
                if (var8) {
                    s2 var9 = s2$b.b.s(p0);
                    continue;
                }
                boolean var10 = "autorename".equals(var3);
                if (var10) {
                    c var11 = d.a();
                    Object var12 = var11.a(p0);
                    continue;
                }
                boolean var13 = "client_modified".equals(var3);
                if (var13) {
                    c var14 = d.g();
                    c var15 = d.d(var14);
                    Object var16 = var15.a(p0);
                    continue;
                }
                boolean var17 = "mute".equals(var3);
                if (var17) {
                    c var18 = d.a();
                    Object var19 = var18.a(p0);
                    continue;
                }
                boolean var20 = "property_groups".equals(var3);
                if (var20) {
                    c var21 = d.c(e$a.b);
                    c var22 = d.d(var21);
                    Object var23 = var22.a(p0);
                    continue;
                }
                boolean var24 = "strict_conflict".equals(var3);
                if (var24) {
                    c var25 = d.a();
                    Object var26 = var25.a(p0);
                    continue;
                }
                boolean var27 = "content_hash".equals(var3);
                if (var27) {
                    Object var28 = b.i(p0);
                    continue;
                }
                c.o(p0);
                continue;
            }
            if (0 != 0) {
                boolean var29 = Boolean.FALSE.booleanValue();
                boolean var30 = Boolean.FALSE.booleanValue();
                boolean var31 = Boolean.FALSE.booleanValue();
                s1 var32 = new s1(null, s2.c, var29, null, var30, null, var31, null);
                if (!p1) {
                    c.e(p0);
                }
                String var33 = var32.b();
                b.a(var32, var33);
                return var32;
            }
            a0.h(p0, "Required field \"path\" missing.");
            return null;
        }
        String var34 = e.b("No subtype found that matches tag: \"", null, "\"");
        a0.h(p0, var34);
        return null;
    }

    public void v(s1 p0, g p1, boolean p2) {
        if (!p2) {
            p1.t0();
        }
        p1.C("path");
        c var1 = d.f();
        var1.k(p0.a, p1);
        p1.C("mode");
        s2$b.b.t(p0.b, p1);
        p1.C("autorename");
        c var2 = d.a();
        Boolean var3 = Boolean.valueOf(p0.c);
        var2.k(var3, p1);
        if (p0.d != null) {
            p1.C("client_modified");
            c var4 = d.g();
            c var5 = d.d(var4);
            var5.k(p0.d, p1);
        }
        p1.C("mute");
        c var6 = d.a();
        Boolean var7 = Boolean.valueOf(p0.e);
        var6.k(var7, p1);
        if (p0.f != null) {
            p1.C("property_groups");
            c var8 = d.c(e$a.b);
            c var9 = d.d(var8);
            var9.k(p0.f, p1);
        }
        p1.C("strict_conflict");
        c var10 = d.a();
        Boolean var11 = Boolean.valueOf(p0.g);
        var10.k(var11, p1);
        if (p0.h != null) {
            c var12 = u.e("content_hash", p1);
            var12.k(p0.h, p1);
        }
        if (!p2) {
            p1.x();
        }
        return;
    }
}
