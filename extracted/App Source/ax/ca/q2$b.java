// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.q2$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class q2$b extends f {

    public static final q2$b b;

    static {
        q2$b var1 = new q2$b();
        q2$b.b = var1;
        return;
    }

    public q2$b() {
        super();
        return;
    }

    public Object a(j p0) {
        q2 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public q2 s(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 11]
        }
        String var5 = c.i(p0);
        m var6 = p0.i0();
        c.h(p0);
        String var8 = a.q(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 46]
        }
        boolean var12 = "file".equals(var8);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 5]
        }
        boolean var16 = "folder".equals(q2.q);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 5]
        }
        boolean var20 = "file_ancestor".equals(q2.X);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 8]
        }
        c.n(p0);
        c.e(p0);
        return q2.Z;
        a0.h(p0, "Required field missing: .tag");
        return 0;
    }

    public void t(q2 p0, g p1) {
        int var1 = p0.ordinal();
        if (q2$a.a[var1] == 1) {
            // jump to target [offset 26]
        }
        if (q2$a.a[var1] == 2) {
            // jump to target [offset 17]
        }
        if (q2$a.a[var1] == 3) {
            // jump to target [offset 8]
        }
        p1.v0("other");
        return;
        p1.v0("file_ancestor");
        return;
        p1.v0("folder");
        return;
        p1.v0("file");
        return;
    }
}
