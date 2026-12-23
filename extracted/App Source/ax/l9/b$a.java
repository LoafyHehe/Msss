// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import ax.pa.g;
import ax.pa.j;
import ax.r9.c;

final class b$a extends c {

    private c b;

    public b$a(c p0) {
        new c();
        new c().b = p0;
        return;
    }

    public Object a(j p0) {
        b var1 = this.p(p0);
        return var1;
    }

    public void k(Object p0, g p1) {
        this.q(p0, p1);
        return;
    }

    public b p(j p0) {
        c.h(p0);
        m var2 = p0.v();
        if (var2 != m.x0) {
            // jump to target [offset 45]
        }
        String var6 = p0.r();
        m var7 = p0.i0();
        boolean var8 = "error".equals(var6);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 9]
        }
        Object var12 = this.b.a(p0);
        boolean var13 = "user_message".equals(var6);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 11]
        }
        Object var17 = s.c.a(p0);
        c.o(p0);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 11]
        }
        new b(var12, var17);
        c.e(p0);
        return new b(var12, var17);
        a0.h(p0, "Required field \"error\" missing.");
        return new b(var12, var17);
    }

    public void q(b p0, g p1) {
        new UnsupportedOperationException("Error wrapper serialization not supported.");
        throw new UnsupportedOperationException("Error wrapper serialization not supported.");
    }
}
