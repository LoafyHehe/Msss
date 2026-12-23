// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.e0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class e0$a extends e {

    public static final e0$a b;

    static {
        new e0$a();
        e0$a.b = new e0$a();
        return;
    }

    public e0$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        e0 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public e0 u(j p0, boolean p1) {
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
        boolean var15 = "highlight_str".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.f();
        Object var20 = var19.a(p0);
        boolean var21 = "is_highlighted".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 13]
        }
        c var25 = d.a();
        Object var26 = var25.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 32]
        }
        if (var26 == null || var26 == 0) {
            // jump to target [offset 24]
        }
        boolean var34 = var26.booleanValue();
        new e0(var20, var34);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var40 = new e0(var20, var34).a();
        b.a(new e0(var20, var34), var40);
        return new e0(var20, var34);
        a0.h(var40, "Required field \"is_highlighted\" missing.");
        return new e0(var20, var34);
        a0.h(var40, "Required field \"highlight_str\" missing.");
        return new e0(var20, var34);
        String var47 = e.b("No subtype found that matches tag: \"", var20, "\"");
        a0.h(var40, var47);
        return new e0(var20, var34);
    }

    public void v(e0 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("highlight_str");
        c var6 = d.f();
        var6.k(p0.a, p1);
        p1.C("is_highlighted");
        c var9 = d.a();
        Boolean var10 = Boolean.valueOf(p0.b);
        var9.k(var10, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
