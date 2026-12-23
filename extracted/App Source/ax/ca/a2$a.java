// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.a2$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class a2$a extends e {

    public static final a2$a b;

    static {
        new a2$a();
        a2$a.b = new a2$a();
        return;
    }

    public a2$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        a2 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public a2 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 99]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 51]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "session_id".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.f();
        Object var20 = var19.a(p0);
        boolean var21 = "offset".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 13]
        }
        c var25 = d.i();
        Object var26 = var25.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 32]
        }
        if (var26 == null || var26 == 0) {
            // jump to target [offset 24]
        }
        long var34 = var26.longValue();
        new a2(var20, var34, var21);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var40 = new a2(var20, var34, var21).a();
        b.a(new a2(var20, var34, var21), var40);
        return new a2(var20, var34, var21);
        a0.h(var40, "Required field \"offset\" missing.");
        return new a2(var20, var34, var21);
        a0.h(var40, "Required field \"session_id\" missing.");
        return new a2(var20, var34, var21);
        String var47 = e.b("No subtype found that matches tag: \"", var20, "\"");
        a0.h(var40, var47);
        return new a2(var20, var34, var21);
    }

    public void v(a2 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("session_id");
        c var6 = d.f();
        var6.k(p0.a, p1);
        p1.C("offset");
        c var9 = d.i();
        Long var10 = Long.valueOf(p0.b, r2);
        var9.k(var10, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
