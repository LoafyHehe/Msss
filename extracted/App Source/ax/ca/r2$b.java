// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.r2$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class r2$b extends f {

    public static final r2$b b;

    static {
        r2$b var1 = new r2$b();
        r2$b.b = var1;
        return;
    }

    public r2$b() {
        super();
        return;
    }

    public Object a(j p0) {
        r2 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public r2 s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "malformed_path".equals(var4);
            if (var5) {
                m var6 = p0.v();
                if (var6 != m.u0) {
                    c.f("malformed_path", p0);
                    c var7 = d.f();
                    c var8 = d.d(var7);
                    Object var9 = var8.a(p0);
                }
                if (var9 == null) {
                    r2 var10 = r2.g();
                } else {
                    r2 var11 = r2.h(var9);
                    boolean var12 = "conflict".equals(var4);
                    if (var12) {
                        c.f("conflict", p0);
                        q2 var13 = q2$b.b.s(p0);
                        r2 var14 = r2.c(var13);
                    } else {
                        boolean var15 = "no_write_permission".equals(var4);
                        if (var15) {
                        } else {
                            boolean var16 = "insufficient_space".equals(var4);
                            if (var16) {
                            } else {
                                boolean var17 = "disallowed_name".equals(var4);
                                if (!var17) { break; }
                                boolean var18 = "team_folder".equals(var4);
                                if (!var18) { break; }
                                boolean var19 = "operation_suppressed".equals(var4);
                                if (!var19) { break; }
                                boolean var20 = "too_many_write_operations".equals(var4);
                                if (!var20) { break; }
                            }
                        }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return r2.j;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(r2 p0, g p1) {
        r2$c var1 = p0.i();
        int var2 = var1.ordinal();
        switch (r2$a.a[var2]) { /* cases omitted */ }
        p1.v0("other");
        return;
        p1.v0("too_many_write_operations");
        return;
        p1.v0("operation_suppressed");
        return;
        p1.v0("team_folder");
        return;
        p1.v0("disallowed_name");
        return;
        p1.v0("insufficient_space");
        return;
        p1.v0("no_write_permission");
        return;
        p1.t0();
        this.r("conflict", p1);
        p1.C("conflict");
        q2 var3 = r2.b("no_write_permission");
        q2$b.b.t(var3, p1);
        p1.x();
        return;
        p1.t0();
        this.r("malformed_path", p1);
        p1.C("malformed_path");
        c var4 = d.f();
        c var5 = d.d(var4);
        String var6 = r2.a(var3);
        var5.k(var6, p1);
        p1.x();
        return;
    }
}
