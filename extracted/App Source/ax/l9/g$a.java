// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.g$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import ax.p9.b;
import ax.pa.j;

class g$a extends b {

    public g$a() {
        new b();
        return;
    }

    public Object d(j p0) {
        g var1 = this.m(p0);
        return var1;
    }

    public final g m(j p0) {
        h var1 = b.b(p0);
        m var2 = p0.v();
        if (var2 != m.x0) {
            // jump to target [offset 71]
        }
        String var6 = p0.r();
        m var7 = p0.i0();
        boolean var8 = var6.equals("key");
        if (var8 == null || var8 == 0) {
            // jump to target [offset 13]
        }
        Object var12 = g.e.f(p0, var6, 0);
        boolean var13 = var6.equals("secret");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 11]
        }
        Object var17 = g.f.f(p0, var6, 0);
        boolean var18 = var6.equals("host");
        if (var18 == null || var18 == 0) {
            // jump to target [offset 11]
        }
        Object var22 = k.f.f(p0, var6, 0);
        b.k(p0);
        a var24 = p0.a(var6);
        throw var24;
        b.a(var24);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 12]
        }
        if (var22 != null && var22 != 0) {
            // jump to target [offset 4]
        }
        new g(var12, var17, k.e);
        return new g(var12, var17, k.e);
        new a("missing field \"key\"", var1);
        throw new a("missing field \"key\"", var1);
    }
}
