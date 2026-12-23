// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.m0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

public class m0$b extends f {

    public static final m0$b b;

    static {
        m0$b var1 = new m0$b();
        m0$b.b = var1;
        return;
    }

    public m0$b() {
        super();
        return;
    }

    public Object a(j p0) {
        m0 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public m0 s(j p0) {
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
                    m0 var10 = m0.d();
                } else {
                    m0 var11 = m0.e(var9);
                    boolean var12 = "not_found".equals(var4);
                    if (var12) {
                    } else {
                        boolean var13 = "not_file".equals(var4);
                        if (var13) {
                        } else {
                            boolean var14 = "not_folder".equals(var4);
                            if (var14) {
                            } else {
                                boolean var15 = "restricted_content".equals(var4);
                                if (!var15) { break; }
                                boolean var16 = "unsupported_content_type".equals(var4);
                                if (!var16) { break; }
                                boolean var17 = "locked".equals(var4);
                                if (!var17) { break; }
                            }
                        }
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return m0.i;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(m0 p0, g p1) {
        m0$c var1 = p0.f();
        int var2 = var1.ordinal();
        switch (m0$a.a[var2]) { /* cases omitted */ }
        p1.v0("other");
        return;
        p1.v0("locked");
        return;
        p1.v0("unsupported_content_type");
        return;
        p1.v0("restricted_content");
        return;
        p1.v0("not_folder");
        return;
        p1.v0("not_file");
        return;
        p1.v0("not_found");
        return;
        p1.t0();
        this.r("malformed_path", p1);
        p1.C("malformed_path");
        c var3 = d.f();
        c var4 = d.d(var3);
        String var5 = m0.a("not_found");
        var4.k(var5, p1);
        p1.x();
        return;
    }
}
