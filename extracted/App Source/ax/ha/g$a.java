// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ha.g$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ha;

import ax.pa.g;
import ax.pa.j;
import ax.r9.e;

public class g$a extends e {

    public static final g$a b;

    static {
        new g$a();
        g$a.b = new g$a();
        return;
    }

    public g$a() {
        new e();
        return;
    }

    public Object s(j p0, boolean p1) {
        g var1 = this.u(p0, p1);
        return var1;
    }

    public void t(Object p0, g p1, boolean p2) {
        this.v(p0, p1, p2);
        return;
    }

    public g u(j p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        c.h(p0);
        String var5 = a.q(p0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 159]
        }
        m var9 = p0.v();
        if (var9 != m.x0) {
            // jump to target [offset 88]
        }
        String var13 = p0.r();
        m var14 = p0.i0();
        boolean var15 = "shared_folder_member_policy".equals(var13);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 9]
        }
        e var19 = e$b.b.s(p0);
        boolean var20 = "shared_folder_join_policy".equals(e$b.b);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 9]
        }
        d var24 = d$b.b.s(p0);
        boolean var25 = "shared_link_create_policy".equals(d$b.b);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 9]
        }
        f var29 = f$b.b.s(p0);
        boolean var30 = "group_creation_policy".equals(f$b.b);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 9]
        }
        a var34 = a$b.b.s(p0);
        boolean var35 = "shared_folder_link_restriction_policy".equals(a$b.b);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 9]
        }
        c var39 = c$b.b.s(p0);
        c.o(p0);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 52]
        }
        if (var24 == null || var24 == 0) {
            // jump to target [offset 44]
        }
        if (var29 == null || var29 == 0) {
            // jump to target [offset 36]
        }
        if (var34 == null || var34 == 0) {
            // jump to target [offset 28]
        }
        if (var39 == null || var39 == 0) {
            // jump to target [offset 20]
        }
        new g(var19, var24, var29, var34, var39);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        c.e(p0);
        String var61 = new g(var19, var24, var29, var34, var39).a();
        b.a(new g(var19, var24, var29, var34, var39), var61);
        return new g(var19, var24, var29, var34, var39);
        a0.h(var61, "Required field \"shared_folder_link_restriction_policy\" missing.");
        return 0;
        a0.h(var61, "Required field \"group_creation_policy\" missing.");
        return 0;
        a0.h(var61, "Required field \"shared_link_create_policy\" missing.");
        return 0;
        a0.h(var61, "Required field \"shared_folder_join_policy\" missing.");
        return 0;
        a0.h(var61, "Required field \"shared_folder_member_policy\" missing.");
        return 0;
        String var74 = e.b("No subtype found that matches tag: \"", c$b.b, "\"");
        a0.h(var61, var74);
        return 0;
    }

    public void v(g p0, g p1, boolean p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.t0();
        p1.C("shared_folder_member_policy");
        e$b.b.t(p0.a, p1);
        p1.C("shared_folder_join_policy");
        d$b.b.t(p0.b, p1);
        p1.C("shared_link_create_policy");
        f$b.b.t(p0.c, p1);
        p1.C("group_creation_policy");
        a$b.b.t(p0.d, p1);
        p1.C("shared_folder_link_restriction_policy");
        c$b.b.t(p0.e, p1);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 5]
        }
        p1.x();
        return;
    }
}
