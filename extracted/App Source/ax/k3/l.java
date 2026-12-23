// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import ax.j2.h;
import ax.j2.s;
import ax.m2.a0;

public final class l implements m0 {

    private final byte[] a;

    public l() {
        new Object();
        new Object().a = new byte[4096];
        return;
    }

    public void a(s p0) {
        return;
    }

    public int b(h p0, int p1, boolean p2, int p3) {
        int var1 = Math.min(this.a, p1);
        int var2 = p0.read(this.a, 0, var1);
        if (var2 != -1) {
            // jump to target [offset 9]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 3]
        }
        return -1;
        b.i();
        return 0;
    }

    public final void c(long p0) {
        return;
    }

    public void d(long p0, int p1, int p2, int p3, m0$a p4) {
        return;
    }

    public final int e(h p0, int p1, boolean p2) {
        int var1 = this.b(p0, p1, p2, 0);
        return var1;
    }

    public void f(a0 p0, int p1, int p2) {
        p0.c0(p1);
        return;
    }

    public final void g(a0 p0, int p1) {
        this.f(p0, p1, 0);
        return;
    }
}
