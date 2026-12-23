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
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "file".equals(var4);
            if (var5) {
            } else {
                boolean var6 = "folder".equals(var4);
                if (var6) {
                } else {
                    boolean var7 = "file_ancestor".equals(var4);
                    if (var7) {
                    } else {
                    }
                }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return q2.Z;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(q2 p0, g p1) {
        int var1 = p0.ordinal();
        if (q2$a.a[var1] != 1) {
            if (q2$a.a[var1] != 2) {
                if (q2$a.a[var1] != 3) {
                    p1.v0("other");
                    return;
                }
                p1.v0("file_ancestor");
                return;
            }
            p1.v0("folder");
            return;
        }
        p1.v0("file");
        return;
    }
}
