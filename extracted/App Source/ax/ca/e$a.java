// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.e$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class e$a extends e {

    public static final e$a b;

    static {
        new e$a();
        e$a.b = new e$a();
        return;
    }

    public e$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        e var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public e u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 65]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 30]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "metadata".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 11]
        }
        Object var19 = x$a.b.a(p0);
        c.o(p0);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 20]
        }
        new e(var19);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var29 = new e(var19).b();
        b.a(new e(var19), var29);
        return new e(var19);
        a0.h(var29, "Required field \"metadata\" missing.");
        return new e(var19);
        String var34 = e.b("No subtype found that matches tag: \"", var19, "\"");
        a0.h(var29, var34);
        return new e(var19);
    }

    public void v(e p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("metadata");
        x$a.b.k(p0.a, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
