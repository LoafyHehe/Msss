// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ia.e$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ia;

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
            // jump to target [offset 71]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 32]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "allocated".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.i();
        Object var20 = var19.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 24]
        }
        long var25 = var20.longValue();
        new e(var25, var15);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var31 = new e(var25, var15).b();
        b.a(new e(var25, var15), var31);
        return new e(var25, var15);
        a0.h(var31, "Required field \"allocated\" missing.");
        return new e(var25, var15);
        String var36 = e.b("No subtype found that matches tag: \"", var25, "\"");
        a0.h(var31, var36);
        return new e(var25, var15);
    }

    public void v(e p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("allocated");
        c var6 = d.i();
        Long var7 = Long.valueOf(p0.a, r2);
        var6.k(var7, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
