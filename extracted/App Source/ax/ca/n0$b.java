// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.n0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class n0$b extends f {

    public static final n0$b b;

    static {
        n0$b var1 = new n0$b();
        n0$b.b = var1;
        return;
    }

    public n0$b() {
        super();
        return;
    }

    public Object a(j p0) {
        n0 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public n0 s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "pending".equals(var4);
            if (var5) {
            } else {
                boolean var6 = "metadata".equals(var4);
                if (!var6) { break; }
                c.f("metadata", p0);
                Object var7 = o0$a.b.a(p0);
                n0 var8 = n0.b(var7);
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return var8;
            String var9 = "Unknown tag: ".concat(var4);
            a0.h(p0, var9);
            return null;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(n0 p0, g p1) {
        n0$c var1 = p0.c();
        int var2 = var1.ordinal();
        if (n0$a.a[var2] != 1) {
            if (n0$a.a[var2] == 2) {
                p1.t0();
                this.r("metadata", p1);
                p1.C("metadata");
                o0 var3 = n0.a(p0);
                o0$a.b.k(var3, p1);
                p1.x();
                return;
            }
            n0$c var4 = p0.c();
            a0.o(var4, "Unrecognized tag: ");
            return;
        }
        p1.v0("pending");
        return;
    }
}
