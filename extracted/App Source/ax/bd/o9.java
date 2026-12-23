// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.o9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;

public final class o9 {

    public final d3 a;

    public o9(d3 p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    public final void a(Bundle p0, String p1) {
        d3.m(this.a.p0);
        this.a.p0.i();
        boolean var3 = this.a.a();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 91]
        }
        boolean var7 = p0.isEmpty();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 4]
        }
        boolean var11 = p1.isEmpty();
        if (1 != var11) {
            // jump to target [offset 4]
        }
        new Uri$Builder();
        Uri$Builder var16 = new Uri$Builder().path("auto");
        Set var17 = 0.keySet();
        Iterator var18 = var17.iterator();
        boolean var19 = var18.hasNext();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 16]
        }
        Object var23 = var18.next();
        String var24 = 0.getString(var23);
        Uri$Builder var25 = new Uri$Builder().appendQueryParameter(var23, var24);
        Uri var26 = new Uri$Builder().build();
        String var27 = var26.toString();
        boolean var28 = TextUtils.isEmpty(var27);
        if (var28 != null && var28 != 0) {
            // jump to target [offset 24]
        }
        d3.k(this.a.n0);
        this.a.n0.F0.b(var27);
        Class var34 = this.a.t0.getClass();
        long var35 = System.currentTimeMillis();
        this.a.n0.G0.b(var35, new Uri$Builder());
        return;
    }

    public final boolean b() {
        boolean var1 = this.c();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        Class var5 = this.a.t0.getClass();
        long var6 = System.currentTimeMillis();
        d3.k(this.a.n0);
        long var8 = this.a.n0.G0.a();
        long var9 = this.a.Z.p(0, a1.k0);
        if (this.a.Z <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final boolean c() {
        d3.k(this.a.n0);
        long var2 = this.a.n0.G0.a();
        if (r4 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
