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
        super();
        this.a = p1;
        Object var1 = Objects.requireNonNull(p0);
        this.b = p0;
        return;
    }

    public final Object call() {
        k.g(this.a.q);
        l4 var1 = this.b.a(this.a.q);
        boolean var2 = var1.i(k4.Y);
        if (var2) {
            l4 var3 = l4.c(100, this.a.B0);
            boolean var4 = var3.i(k4.Y);
            if (!var4) {
            } else {
                d2 var5 = this.b.b0(this.a);
                String var6 = var5.E();
                return var6;
            }
        }
        w1 var7 = this.b.b();
        var7.w0.a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
