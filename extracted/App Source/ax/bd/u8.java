// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.u8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.concurrent.Callable;

public final class u8 implements Callable {

    public final l9 a;
    public final b9 b;

    public u8(b9 p0, l9 p1) {
        new Object();
        new Object().a = p1;
        Object var3 = Objects.requireNonNull(p0);
        new Object().b = p0;
        return;
    }

    public final Object call() {
        k.g(this.a.q);
        l4 var2 = this.b.a(this.a.q);
        boolean var3 = var2.i(k4.Y);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 26]
        }
        l4 var7 = l4.c(100, this.a.B0);
        boolean var8 = var7.i(k4.Y);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        d2 var12 = this.b.b0(this.a);
        String var13 = var12.E();
        return var13;
        w1 var15 = this.b.b();
        var15.w0.a("Analytics storage consent denied. Returning null app instance id");
        return 0;
    }
}
