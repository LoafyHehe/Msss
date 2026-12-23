// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.r0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class r0$b extends f {

    public static final r0$b b;

    static {
        r0$b var1 = new r0$b();
        r0$b.b = var1;
        return;
    }

    public r0$b() {
        super();
        return;
    }

    public Object a(j p0) {
        r0 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public r0 s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "is_shared_folder".equals(var4);
            if (var5) {
            } else {
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return r0.X;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(r0 p0, g p1) {
        int var1 = p0.ordinal();
        if (r0$a.a[var1] != 1) {
            p1.v0("other");
            return;
        }
        p1.v0("is_shared_folder");
        return;
    }
}
