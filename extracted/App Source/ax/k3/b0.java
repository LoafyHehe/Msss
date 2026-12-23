// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.b0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import ax.j2.y;
import ax.m2.a0;

public final class b0 {

    private final a0 a;

    public b0() {
        new Object();
        new a0(10);
        new Object().a = new a0(10);
        return;
    }

    public y a(o p0, g$a p1) {
        byte[] var1 = this.a.f();
        p0.n(var1, 0, 10);
        this.a.b0(0);
        int var4 = this.a.P();
        if (var4 == 4801587) {
            // jump to target [offset 3]
        }
        this.a.c0(3);
        int var9 = this.a.L();
        if (0 != null && 0 != 0) {
            // jump to target [offset 26]
        }
        byte[] var13 = this.a.f();
        System.arraycopy(var13, 0, new byte[3], 0, 10);
        p0.n(new byte[3], 10, var9);
        new g(p1);
        y var17 = new g(p1).e(new byte[3], 3);
        p0.f(new g(p1));
        p0.j();
        p0.f(0);
        return var17;
    }
}
