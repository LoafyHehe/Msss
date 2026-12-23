// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.h$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import ax.p9.b;
import ax.pa.j;

class h$a extends b {

    public h$a() {
        new b();
        return;
    }

    public Object d(j p0) {
        h var1 = this.m(p0);
        return var1;
    }

    public h m(j p0) {
        h var1 = b.b(p0);
        m var2 = p0.v();
        if (var2 != m.x0) {
            // jump to target [offset 179]
        }
        String var6 = p0.r();
        m var7 = b.c(p0);
        boolean var8 = var6.equals("token_type");
        if (var8 == null || var8 == 0) {
            // jump to target [offset 15]
        }
        Object var12 = h.k.f(p0, var6, 0);
        boolean var13 = var6.equals("access_token");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 11]
        }
        Object var17 = h.l.f(var1, var6, 0);
        boolean var18 = var6.equals("expires_in");
        if (var18 == null || var18 == 0) {
            // jump to target [offset 11]
        }
        Object var22 = b.d.f(var1, var6, 0);
        boolean var23 = var6.equals("refresh_token");
        if (var23 == null || var23 == 0) {
            // jump to target [offset 11]
        }
        Object var27 = b.h.f(var1, var6, 0);
        boolean var28 = var6.equals("uid");
        if (var28 == null || var28 == 0) {
            // jump to target [offset 11]
        }
        Object var32 = b.h.f(var1, var6, 0);
        boolean var33 = var6.equals("account_id");
        if (var33 == null || var33 == 0) {
            // jump to target [offset 11]
        }
        Object var37 = b.h.f(var1, var6, 0);
        boolean var38 = var6.equals("team_id");
        if (var38 == null || var38 == 0) {
            // jump to target [offset 12]
        }
        Object var42 = b.h.f(var1, var6, 0);
        boolean var43 = var6.equals("state");
        if (var43 == null || var43 == 0) {
            // jump to target [offset 12]
        }
        Object var47 = b.h.f(var1, var6, 0);
        boolean var48 = var6.equals("scope");
        if (var48 == null || var48 == 0) {
            // jump to target [offset 12]
        }
        Object var52 = b.h.f(var1, var6, 0);
        b.k(var1);
        a var54 = var1.a(var6);
        throw var54;
        b.a(var54);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 54]
        }
        if (var17 == null || var17 == 0) {
            // jump to target [offset 44]
        }
        if (var32 == null || var32 == 0) {
            // jump to target [offset 34]
        }
        if (var37 != null && var37 != 0) {
            // jump to target [offset 13]
        }
        if (var42 == null || var42 == 0) {
            // jump to target [offset 3]
        }
        new a("missing field \"account_id\" and missing field \"team_id\"", var1);
        throw new a("missing field \"account_id\" and missing field \"team_id\"", var1);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 13]
        }
        if (var22 == null || var22 == 0) {
            // jump to target [offset 3]
        }
        new a("missing field \"expires_in\"", var1);
        throw new a("missing field \"expires_in\"", var1);
        new h(var17, var22, var27, var32, var42, var37, var47, var52);
        return new h(var17, var22, var27, var32, var42, var37, var47, var52);
        new a("missing field \"uid\"", var1);
        throw new a("missing field \"uid\"", var1);
        new a("missing field \"access_token\"", var1);
        throw new a("missing field \"access_token\"", var1);
        new a("missing field \"token_type\"", var1);
        throw new a("missing field \"token_type\"", var1);
    }
}
