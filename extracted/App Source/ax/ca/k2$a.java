// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.k2$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class k2$a extends e {

    public static final k2$a b;

    static {
        new k2$a();
        k2$a.b = new k2$a();
        return;
    }

    public k2$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        k2 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public k2 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 67]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 32]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "session_id".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.f();
        Object var20 = var19.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 20]
        }
        new k2(var20);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var30 = new k2(var20).b();
        b.a(new k2(var20), var30);
        return new k2(var20);
        a0.h(var30, "Required field \"session_id\" missing.");
        return new k2(var20);
        String var35 = e.b("No subtype found that matches tag: \"", var20, "\"");
        a0.h(var30, var35);
        return new k2(var20);
    }

    public void v(k2 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("session_id");
        c var6 = d.f();
        var6.k(p0.a, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
