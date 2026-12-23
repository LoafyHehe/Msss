// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.l0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.os.Bundle;
import ax.nf.x;
import java.util.List;

public final class l0 {

    private static final String c;
    private static final String d;
    public final k0 a;
    public final x b;

    static {
        String var1 = l0.G0(0);
        l0.c = var1;
        String var3 = l0.G0(1);
        l0.d = var3;
        return;
    }

    public l0(k0 p0, List p1) {
        new Object();
        boolean var2 = p1.isEmpty();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 34]
        }
        Object var6 = Collections.min(p1);
        int var7 = var6.intValue();
        if (var7 < 0) {
            // jump to target [offset 17]
        }
        Object var11 = Collections.max(p1);
        int var12 = var11.intValue();
        if (var12 >= p0.a) {
            // jump to target [offset 3]
        }
        b.e();
        throw 0;
        new Object().a = 0;
        x var19 = x.t(p1);
        new Object().b = var19;
        return;
    }

    public static l0 a(Bundle p0) {
        Bundle var1 = p0.getBundle(l0.c);
        Object var2 = a.e(var1);
        k0 var3 = k0.a(var2);
        int[] var4 = p0.getIntArray(l0.d);
        Object var5 = a.e(var4);
        List var6 = f.c(var5);
        new l0(var3, var6);
        return new l0(var3, var6);
    }

    public int b() {
        return this.a.c;
    }

    public Bundle c() {
        new Bundle();
        Bundle var2 = this.a.g();
        new Bundle().putBundle(l0.c, var2);
        int[] var4 = f.o(this.b);
        new Bundle().putIntArray(l0.d, var4);
        return new Bundle();
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 34]
        }
        Class var8 = p0.getClass();
        if (l0.class == var8) {
            // jump to target [offset 3]
        }
        boolean var12 = this.a.equals(p0.a);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 13]
        }
        boolean var16 = this.b.equals(p0.b);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = this.a.hashCode();
        int var2 = this.b.hashCode();
        return var2;
    }
}
