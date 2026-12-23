// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.g$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import ax.p9.b;
import ax.pa.j;

class g$c extends b {

    public g$c() {
        new b();
        return;
    }

    public Object d(j p0) {
        String var1 = this.m(p0);
        return var1;
    }

    public String m(j p0) {
        String var1 = p0.W();
        String var2 = g.f(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 8]
        }
        m var6 = p0.i0();
        return var1;
        String var8 = "bad format for app secret: ".concat(var2);
        h var9 = p0.f0();
        new a(var8, var9);
        throw new a(var8, var9);
        a var12 = a.b(var9);
        throw var12;
    }
}
