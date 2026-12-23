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
        super();
        this.a = p0;
        this.b = p1;
        return;
    }

    public final Object call() {
        b9.T(this.a.X.Y);
        d2 var1 = this.a.X.Y.m0(this.b);
        HashMap var2 = new HashMap();
        Object var3 = var2.put("platform", "android");
        Object var4 = var2.put("package_name", this.b);
        this.a.q.Z.n();
        Long var5 = Long.valueOf(130000L, "android");
        Object var6 = var2.put("gmp_version", var5);
        if (var1 != null) {
            String var7 = var1.N();
            if (var7 != null) {
                Object var8 = var2.put("app_version", var7);
            }
            long var9 = var1.P();
            Long var10 = Long.valueOf(var9, "android");
            Object var11 = var2.put("app_version_int", var10);
            long var12 = var1.b();
            Long var13 = Long.valueOf(var12, var1);
            Object var14 = var2.put("dynamite_version", var13);
        }
        return var2;
    }
}
