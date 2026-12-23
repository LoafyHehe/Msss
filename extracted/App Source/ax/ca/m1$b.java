// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.m1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class m1$b extends e {

    public static final m1$b b;

    static {
        new m1$b();
        m1$b.b = new m1$b();
        return;
    }

    public m1$b() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        m1 var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public m1 u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 118]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 77]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "path".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.f();
        Object var20 = var19.a(p0);
        boolean var21 = "format".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 9]
        }
        p1 var25 = p1$b.b.s(p0);
        boolean var26 = "size".equals(var13);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 9]
        }
        r1 var30 = r1$b.b.s(p0);
        boolean var31 = "mode".equals(var13);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 9]
        }
        q1 var35 = q1$b.b.s(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 20]
        }
        new m1(var20, var25, var30, var35);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var45 = new m1(var20, var25, var30, var35).b();
        b.a(new m1(var20, var25, var30, var35), var45);
        return new m1(var20, var25, var30, var35);
        a0.h(var45, "Required field \"path\" missing.");
        return new m1(var20, var25, var30, var35);
        String var50 = e.b("No subtype found that matches tag: \"", var25, "\"");
        a0.h(var45, var50);
        return new m1(var20, var25, var30, var35);
    }

    public void v(m1 p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("path");
        c var6 = d.f();
        var6.k(p0.a, p1);
        p1.C("format");
        p1$b.b.t(p0.b, p1);
        p1.C("size");
        r1$b.b.t(p0.c, p1);
        p1.C("mode");
        q1$b.b.t(p0.d, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
