// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.s$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import ax.pa.g;
import ax.pa.j;
import ax.r9.c;

class s$a extends c {

    public s$a() {
        new c();
        return;
    }

    public Object a(j p0) {
        s var1 = this.p(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.q(p0, p1);
        return;
    }

    public s p(j p0) {
        c.h(p0);
        m var2 = p0.v();
        if (var2 != m.x0) {
            // jump to target [offset 51]
        }
        String var6 = p0.r();
        m var7 = p0.i0();
        boolean var8 = "text".equals(var6);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 13]
        }
        c var12 = d.f();
        Object var13 = var12.a(p0);
        boolean var14 = "locale".equals(var6);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 13]
        }
        c var18 = d.f();
        Object var19 = var18.a(p0);
        c.o(p0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 19]
        }
        if (var19 == null || var19 == 0) {
            // jump to target [offset 11]
        }
        new s(var13, var19);
        c.e(p0);
        return new s(var13, var19);
        a0.h(p0, "Required field \"locale\" missing.");
        return new s(var13, var19);
        a0.h(p0, "Required field \"text\" missing.");
        return new s(var13, var19);
    }

    public void q(s p0, g p1) {
        new UnsupportedOperationException("Error wrapper serialization not supported.");
        throw new UnsupportedOperationException("Error wrapper serialization not supported.");
    }
}
