// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.v0$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.p2.g;
import ax.s2.p;

final class v0$d implements b1 {

    private final int a;
    final v0 b;

    public v0$d(v0 p0, int p1) {
        this.b = p0;
        new Object();
        new Object().a = p1;
        return;
    }

    public static int d(v0$d p0) {
        return p0.a;
    }

    public void a() {
        this.b.a0(this.a);
        return;
    }

    public int b(long p0) {
        int var1 = this.b.l0(this.a, p0, r4);
        return var1;
    }

    public int c(p p0, g p1, int p2) {
        int var1 = this.b.h0(this.a, p0, p1, p2);
        return var1;
    }

    public boolean isReady() {
        boolean var1 = this.b.S(this.a);
        return var1;
    }
}
