// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.q0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class q0$b extends f {

    public static final q0$b b;

    static {
        q0$b var1 = new q0$b();
        q0$b.b = var1;
        return;
    }

    public q0$b() {
        super();
        return;
    }

    public Object a(j p0) {
        q0 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public q0 s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "metadata".equals(var4);
            if (var5) {
                c.f("metadata", p0);
                Object var6 = p0$a.b.a(p0);
                q0 var7 = q0.d(var6);
            } else {
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return q0.c;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(q0 p0, g p1) {
        q0$c var1 = p0.e();
        int var2 = var1.ordinal();
        if (q0$a.a[var2] != 1) {
            p1.v0("other");
            return;
        }
        p1.t0();
        this.r("metadata", p1);
        p1.C("metadata");
        p0 var3 = q0.a(p0);
        p0$a.b.k(var3, p1);
        p1.x();
        return;
    }
}
