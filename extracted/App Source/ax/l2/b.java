// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l2.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l2;

import ax.nf.n0;
import ax.nf.x;
import java.util.List;

public final class b {

    private static final n0 c;
    public static final b d;
    private static final String e;
    private static final String f;
    public final x a;
    public final long b;

    static {
        n0 var1 = n0.c();
        new m(1);
        n0 var3 = var1.d(new m(1));
        b.c = var3;
        x var5 = x.z();
        new b(var5, 0L, r3);
        b.d = new b(var5, 0L, r3);
        String var8 = l0.G0(0);
        b.e = var8;
        String var10 = l0.G0(1);
        b.f = var10;
        return;
    }

    public b(List p0, long p1) {
        new Object();
        x var2 = x.I(b.c, p0);
        new Object().a = var2;
        new Object().b = p1;
        return;
    }

    public static Integer a(a p0) {
        Integer var1 = b.b(p0);
        return var1;
    }

    private static Integer b(a p0) {
        Integer var1 = Integer.valueOf(p0.r);
        return var1;
    }
}
