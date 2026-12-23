// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h9.a$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h9;

import ax.x0.d;

final class a$e implements d {

    private final a$d a;
    private final a$g b;
    private final d c;

    public a$e(d p0, a$d p1, a$g p2) {
        new Object();
        new Object().c = p0;
        new Object().a = p1;
        new Object().b = p2;
        return;
    }

    public boolean a(Object p0) {
        if ((p0 instanceof a$f) == null || (p0 instanceof a$f) == 0) {
            // jump to target [offset 13]
        }
        b var4 = p0.i();
        var4.b(1);
        this.b.a(p0);
        boolean var7 = this.c.a(p0);
        return var7;
    }

    public Object b() {
        Object var1 = this.c.b();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 38]
        }
        Object var5 = this.a.a();
        boolean var6 = Log.isLoggable("FactoryPools", 2);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 23]
        }
        new StringBuilder("Created new ");
        Class var11 = var5.getClass();
        StringBuilder var12 = new StringBuilder("Created new ").append(var11);
        String var13 = new StringBuilder("Created new ").toString();
        int var14 = Log.v("FactoryPools", var13);
        if ((var5 instanceof a$f) == null || (var5 instanceof a$f) == 0) {
            // jump to target [offset 13]
        }
        b var18 = var5.i();
        var18.b(0);
        return var5;
    }
}
