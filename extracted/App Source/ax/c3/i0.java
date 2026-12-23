// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.i0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.m2.j;

public final class i0 implements j, r$a, b$a {

    public final Object X;
    public final Object q;

    public i0(Object p0, Object p1) {
        this.q = p0;
        this.X = p1;
        new Object();
        return;
    }

    public void accept(Object p0) {
        l0$a.e(this.q, this.X, p0);
        return;
    }

    public Object execute() {
        Boolean var1 = j.d(this.q, this.X);
        return var1;
    }

    public void invoke(Object p0) {
        p0.Z0(this.q, this.X, p0);
        return;
    }
}
