// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.y$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class y$a extends e {

    public static final y$a b;

    static {
        new y$a();
        y$a.b = new y$a();
        return;
    }

    public y$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        y var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public y u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 154]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 102]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "read_only".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        c var19 = d.a();
        Object var20 = var19.a(p0);
        boolean var21 = "parent_shared_folder_id".equals(var13);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 10]
        }
        Object var25 = b.i(p0);
        boolean var26 = "shared_folder_id".equals(var25);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 10]
        }
        Object var30 = b.i(p0);
        boolean var31 = "traverse_only".equals(var30);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 13]
        }
        c var35 = d.a();
        Object var36 = var35.a(p0);
        boolean var37 = "no_access".equals(var30);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 13]
        }
        c var41 = d.a();
        Object var42 = var41.a(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 32]
        }
        boolean var47 = var20.booleanValue();
        boolean var48 = var36.booleanValue();
        boolean var49 = var42.booleanValue();
        new y(var47, var25, var30, var48, var49);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var55 = new y(var47, var25, var30, var48, var49).a();
        b.a(new y(var47, var25, var30, var48, var49), var55);
        return new y(var47, var25, var30, var48, var49);
        a0.h(var55, "Required field \"read_only\" missing.");
        return 0;
        String var60 = e.b("No subtype found that matches tag: \"", var36, "\"");
        a0.h(var55, var60);
        return 0;
    }

    public void v(y p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("read_only");
        c var6 = d.a();
        Boolean var7 = Boolean.valueOf(p0.a);
        var6.k(var7, p1);
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 13]
        }
        c var12 = u.e("parent_shared_folder_id", p1);
        var12.k(p0.b, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 13]
        }
        c var17 = u.e("shared_folder_id", p1);
        var17.k(p0.c, p1);
        p1.C("traverse_only");
        c var20 = d.a();
        Boolean var21 = Boolean.valueOf(p0.d);
        var20.k(var21, p1);
        p1.C("no_access");
        c var24 = d.a();
        Boolean var25 = Boolean.valueOf(p0.e);
        var24.k(var25, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
