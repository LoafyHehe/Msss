// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.t2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.Callable;

public final class t2 implements Callable {

    public final u2 a;
    public final String b;

    public t2(u2 p0, String p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public final Object call() {
        b9.T(this.a.X.Y);
        d2 var2 = this.a.X.Y.m0(this.b);
        new HashMap();
        Object var4 = new HashMap().put("platform", "android");
        Object var5 = new HashMap().put("package_name", this.b);
        this.a.q.Z.n();
        Long var7 = Long.valueOf(130000L, "android");
        Object var8 = new HashMap().put("gmp_version", var7);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 39]
        }
        String var12 = var2.N();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 7]
        }
        Object var16 = new HashMap().put("app_version", var12);
        long var17 = var2.P();
        Long var18 = Long.valueOf(var17, "android");
        Object var19 = new HashMap().put("app_version_int", var18);
        long var20 = var2.b();
        Long var21 = Long.valueOf(var20, var2);
        Object var22 = new HashMap().put("dynamite_version", var21);
        return new HashMap();
    }
}
