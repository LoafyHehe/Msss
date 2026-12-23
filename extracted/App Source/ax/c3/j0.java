// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.j0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.j2.k0;
import ax.m2.j;
import java.util.List;

public final class j0 implements j, j$j$a, b$a {

    public final Object X;
    public final Object Y;
    public final Object q;

    public j0(Object p0, Object p1, Object p2) {
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        new Object();
        return;
    }

    public List a(int p0, k0 p1, int[] p2) {
        List var1 = j.x(this.q, this.X, this.Y, p0, p1, p2);
        return var1;
    }

    public void accept(Object p0) {
        l0$a.d(this.q, this.X, this.Y, p0);
        return;
    }

    public Object execute() {
        Object var1 = b.b(this.q, this.X, this.Y);
        return var1;
    }
}
