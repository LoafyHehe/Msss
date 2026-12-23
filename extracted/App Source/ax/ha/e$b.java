// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ha.e$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ha;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class e$b extends f {

    public static final e$b b;

    static {
        new e$b();
        e$b.b = new e$b();
        return;
    }

    public e$b() {
        new f();
        return;
    }

    public Object a(j p0) {
        e var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public e s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 35]
        }
        boolean var12 = "team".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 5]
        }
        boolean var16 = "anyone".equals(e.q);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return e.Y;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(e p0, g p1) {
        int var1 = p0.ordinal();
        if (e$a.a[idx] == 1) {
            // jump to target [offset 17]
        }
        if (e$a.a[idx] == 2) {
            // jump to target [offset 8]
        }
        p1.v0("other");
        return;
        p1.v0("anyone");
        return;
        p1.v0("team");
        return;
    }
}
