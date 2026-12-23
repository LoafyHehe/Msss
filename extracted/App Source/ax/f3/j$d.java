// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.j$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import ax.j2.s;

final class j$d implements Comparable {

    private final boolean X;
    private final boolean q;

    public j$d(s p0, int p1) {
        new Object();
        if (p0.e == null || p0.e == 0) {
            // jump to target [offset 3]
        }
        new Object().q = 0;
        boolean var6 = c.m(p1, 0);
        new Object().X = var6;
        return;
    }

    public int c(j$d p0) {
        m var1 = m.j();
        m var2 = var1.g(this.X, p0.X);
        m var3 = var2.g(this.q, p0.q);
        int var4 = var3.i();
        return var4;
    }

    public int compareTo(Object p0) {
        int var1 = this.c(p0);
        return var1;
    }
}
