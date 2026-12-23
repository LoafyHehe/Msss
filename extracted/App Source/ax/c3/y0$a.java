// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.y0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.g3.a;

final class y0$a implements b$a {

    public long a;
    public long b;
    public a c;
    public y0$a d;

    public y0$a(long p0, int p1) {
        new Object();
        new Object().d(p0, r2, p1);
        return;
    }

    public a a() {
        Object var1 = a.e(this.c);
        return var1;
    }

    public y0$a b() {
        this.c = 0;
        this.d = 0;
        return this.d;
    }

    public void c(a p0, y0$a p1) {
        this.c = p0;
        this.d = p1;
        return;
    }

    public void d(long p0, int p1) {
        if (this.c != null && this.c != 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        this.a = p0;
        this.b = p0;
        return;
    }

    public int e(long p0) {
        return r4;
    }

    public b$a next() {
        if (this.d == null || this.d == 0) {
            // jump to target [offset 8]
        }
        if (this.d.c != null && this.d.c != 0) {
            // jump to target [offset 3]
        }
        return this.d;
        return 0;
    }
}
