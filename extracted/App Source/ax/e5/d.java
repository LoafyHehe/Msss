// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e5.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e5;

import ax.i5.f;

public abstract class d extends m {

    public void d(f p0, Object p1) {
        p0.u(1, p1.a);
        if (p1.b != null && p1.b != 0) {
            // jump to target [offset 6]
        }
        p0.j0(2);
        return;
        p0.u(2, p1.b);
        return;
    }

    public final void e(Object p0) {
        f var1 = this.a();
        this.d(var1, p0);
        long var3 = var1.K0();
        this.c(var1);
        return;
        this.c(var1);
        throw p0;
    }
}
