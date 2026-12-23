// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.p1$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.pa.g;
import ax.pa.j;
import ax.r9.f;

class p1$b extends f {

    public static final p1$b b;

    static {
        p1$b var1 = new p1$b();
        p1$b.b = var1;
        return;
    }

    public p1$b() {
        super();
        return;
    }

    public Object a(j p0) {
        p1 var1 = this.s(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.t(p0, p1);
        return;
    }

    public p1 s(j p0) {
        m var1 = p0.v();
        if (var1 == m.z0) {
            String var2 = c.i(p0);
            m var3 = p0.i0();
        } else {
            c.h(p0);
            String var4 = a.q(p0);
        }
        if (var4 != null) {
            boolean var5 = "jpeg".equals(var4);
            if (var5) {
            } else {
                boolean var6 = "png".equals(var4);
                if (!var6) { break; }
            }
            if (0 == 0) {
                c.n(p0);
                c.e(p0);
            }
            return p1.X;
            String var7 = "Unknown tag: ".concat(var4);
            a0.h(p0, var7);
            return null;
        }
        a0.h(p0, "Required field missing: .tag");
        return null;
    }

    public void t(p1 p0, g p1) {
        int var1 = p0.ordinal();
        if (p1$a.a[var1] != 1) {
            if (p1$a.a[var1] == 2) {
                p1.v0("png");
                return;
            }
            u.o(p0, "Unrecognized tag: ");
            return;
        }
        p1.v0("jpeg");
        return;
    }
}
