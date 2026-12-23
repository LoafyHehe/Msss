// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.v$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

class v$a extends e {

    public static final v$a b;

    static {
        new v$a();
        v$a.b = new v$a();
        return;
    }

    public v$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        v var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public v u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 115]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 66]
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
            // jump to target [offset 13]
        }
        c var25 = d.f();
        Object var26 = var25.a(p0);
        boolean var27 = "modified_by".equals(var13);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 9]
        }
        Object var31 = b.i(p0);
        c.o(p0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 32]
        }
        if (var26 == null || var26 == 0) {
            // jump to target [offset 24]
        }
        boolean var39 = var20.booleanValue();
        new v(var39, var26, var31);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var45 = new v(var39, var26, var31).a();
        b.a(new v(var39, var26, var31), var45);
        return new v(var39, var26, var31);
        a0.h(var45, "Required field \"parent_shared_folder_id\" missing.");
        return new v(var39, var26, var31);
        a0.h(var45, "Required field \"read_only\" missing.");
        return new v(var39, var26, var31);
        String var52 = e.b("No subtype found that matches tag: \"", var39, "\"");
        a0.h(var45, var52);
        return new v(var39, var26, var31);
    }

    public void v(v p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("read_only");
        c var6 = d.a();
        Boolean var7 = Boolean.valueOf(p0.a);
        var6.k(var7, p1);
        p1.C("parent_shared_folder_id");
        c var10 = d.f();
        var10.k(p0.b, p1);
        if (p0.c == null || p0.c == 0) {
            // jump to target [offset 13]
        }
        c var15 = u.e("modified_by", p1);
        var15.k(p0.c, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
