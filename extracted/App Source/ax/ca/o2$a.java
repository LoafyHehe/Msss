// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.o2$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class o2$a extends e {

    public static final o2$a b;

    static {
        new o2$a();
        o2$a.b = new o2$a();
        return;
    }

    public o2$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        o2 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public o2 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 91]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 47]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "reason".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 9]
        }
        r2 var19 = r2$b.b.s(p0);
        boolean var20 = "upload_session_id".equals(var13);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 13]
        }
        c var24 = d.f();
        Object var25 = var24.a(p0);
        c.o(p0);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 28]
        }
        if (var25 == null || var25 == 0) {
            // jump to target [offset 20]
        }
        new o2(var19, var25);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var38 = new o2(var19, var25).b();
        b.a(new o2(var19, var25), var38);
        return new o2(var19, var25);
        a0.h(var38, "Required field \"upload_session_id\" missing.");
        return new o2(var19, var25);
        a0.h(var38, "Required field \"reason\" missing.");
        return new o2(var19, var25);
        String var45 = e.b("No subtype found that matches tag: \"", var19, "\"");
        a0.h(var38, var45);
        return new o2(var19, var25);
    }

    public void v(o2 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("reason");
        r2$b.b.t(p0.a, p1);
        p1.C("upload_session_id");
        c var8 = d.f();
        var8.k(p0.b, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
