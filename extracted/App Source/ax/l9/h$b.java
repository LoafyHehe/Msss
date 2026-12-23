// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.h$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import ax.p9.b;
import ax.pa.j;

class h$b extends b {

    public h$b() {
        new b();
        return;
    }

    public Object d(j p0) {
        String var1 = this.m(p0);
        return var1;
    }

    public String m(j p0) {
        String var1 = p0.W();
        boolean var2 = var1.equals("Bearer");
        if (var2 != null && var2 != 0) {
            // jump to target [offset 39]
        }
        boolean var6 = var1.equals("bearer");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        new StringBuilder("expecting \"Bearer\": got ");
        String var11 = f.f(var1);
        StringBuilder var12 = new StringBuilder("expecting \"Bearer\": got ").append(var11);
        String var13 = new StringBuilder("expecting \"Bearer\": got ").toString();
        h var14 = p0.f0();
        new a(var13, var14);
        throw new a(var13, var14);
        m var17 = var14.i0();
        return var1;
        a var19 = a.b(var14);
        throw var19;
    }
}
