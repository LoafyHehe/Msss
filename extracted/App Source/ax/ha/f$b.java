// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ha.f$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ha;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class f$b extends f {

    public static final f$b b;

    static {
        new f$b();
        f$b.b = new f$b();
        return;
    }

    public f$b() {
        new f();
        return;
    }

    public Object a(j p0) {
        f var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public f s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 57]
        }
        boolean var12 = "default_public".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 5]
        }
        boolean var16 = "default_team_only".equals(f.q);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 5]
        }
        boolean var20 = "team_only".equals(f.X);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 5]
        }
        boolean var24 = "default_no_one".equals(f.Y);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return f.n0;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(f p0, g p1) {
        int var1 = p0.ordinal();
        if (f$a.a[idx] == 1) {
            // jump to target [offset 35]
        }
        if (f$a.a[idx] == 2) {
            // jump to target [offset 26]
        }
        if (f$a.a[idx] == 3) {
            // jump to target [offset 17]
        }
        if (f$a.a[idx] == 4) {
            // jump to target [offset 8]
        }
        p1.v0("other");
        return;
        p1.v0("default_no_one");
        return;
        p1.v0("team_only");
        return;
        p1.v0("default_team_only");
        return;
        p1.v0("default_public");
        return;
    }
}
