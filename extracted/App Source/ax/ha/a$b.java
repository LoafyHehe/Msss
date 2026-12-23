// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ha.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ha;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

public class a$b extends f {

    public static final a$b b;

    static {
        new a$b();
        a$b.b = new a$b();
        return;
    }

    public a$b() {
        new f();
        return;
    }

    public Object a(j p0) {
        a var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public a s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 42]
        }
        boolean var12 = "admins_and_members".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 5]
        }
        boolean var16 = "admins_only".equals(a.q);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 13]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return a.X;
        String var26 = "Unknown tag: ".concat(a.X);
        a0.h(p0, var26);
        return 0;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(a p0, g p1) {
        int var1 = p0.ordinal();
        if (a$a.a[idx] == 1) {
            // jump to target [offset 17]
        }
        if (a$a.a[idx] != 2) {
            // jump to target [offset 8]
        }
        p1.v0("admins_only");
        return;
        u.o("admins_only", "Unrecognized tag: ");
        return;
        "Unrecognized tag: ".v0("admins_and_members");
        return;
    }
}
