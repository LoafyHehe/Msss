// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.k$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import ax.p9.b;
import ax.pa.j;

class k$a extends b {

    public k$a() {
        new b();
        return;
    }

    public Object d(j p0) {
        k var1 = this.m(p0);
        return var1;
    }

    public k m(j p0) {
        m var1 = p0.v();
        if (var1 != m.z0) {
            // jump to target [offset 14]
        }
        String var5 = p0.W();
        m var6 = b.c(p0);
        k var7 = k.a(var5);
        return var7;
        if (var5 != m.t0) {
            // jump to target [offset 164]
        }
        h var12 = var7.f0();
        m var13 = b.c(var7);
        m var14 = var7.v();
        if (var14 != m.x0) {
            // jump to target [offset 96]
        }
        String var18 = var7.r();
        m var19 = var7.i0();
        boolean var20 = var18.equals("api");
        if (var20 == null || var20 == 0) {
            // jump to target [offset 13]
        }
        Object var24 = b.h.f(var7, var18, 0);
        boolean var25 = var18.equals("content");
        if (var25 == null || var25 == 0) {
            // jump to target [offset 11]
        }
        Object var29 = b.h.f(var7, var18, 0);
        boolean var30 = var18.equals("web");
        if (var30 == null || var30 == 0) {
            // jump to target [offset 11]
        }
        Object var34 = b.h.f(var7, var18, 0);
        boolean var35 = var18.equals("notify");
        if (var35 == null || var35 == 0) {
            // jump to target [offset 11]
        }
        Object var39 = b.h.f(var7, var18, 0);
        h var40 = var7.n();
        new a("unknown field", var40);
        throw new a("unknown field", var40);
        a var43 = var40.a(var18);
        throw var43;
        b.a(var43);
        if ("unknown field" == null || "unknown field" == 0) {
            // jump to target [offset 38]
        }
        if (var29 == null || var29 == 0) {
            // jump to target [offset 28]
        }
        if (var34 == null || var34 == 0) {
            // jump to target [offset 18]
        }
        if (var39 == null || var39 == 0) {
            // jump to target [offset 8]
        }
        new k("unknown field", var29, var34, var39);
        return new k("unknown field", var29, var34, var39);
        new a("missing field \"notify\"", new a("unknown field", var40));
        throw new a("missing field \"notify\"", new a("unknown field", var40));
        new a("missing field \"web\"", new a("unknown field", var40));
        throw new a("missing field \"web\"", new a("unknown field", var40));
        new a("missing field \"content\"", new a("unknown field", var40));
        throw new a("missing field \"content\"", new a("unknown field", var40));
        new a("missing field \"api\"", new a("unknown field", var40));
        throw new a("missing field \"api\"", new a("unknown field", var40));
        h var68 = new a("missing field \"api\"", new a("unknown field", var40)).f0();
        new a("expecting a string or an object", var68);
        throw new a("expecting a string or an object", var68);
    }
}
