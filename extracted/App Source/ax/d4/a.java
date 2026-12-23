// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d4.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d4;

import ax.k3.i;

final class a extends i implements e {

    private final long h;
    private final int i;
    private final int j;
    private final boolean k;
    private final long l;

    public a(long p0, long p1, int p2, int p3, boolean p4) {
        new i(p0, r2, p1, r4, p2, p3, p4);
        new i(p0, r2, p1, r4, p2, p3, p4).h = p1;
        new i(p0, r2, p1, r4, p2, p3, p4).i = p2;
        new i(p0, r2, p1, r4, p2, p3, p4).j = p3;
        new i(p0, r2, p1, r4, p2, p3, p4).k = p4;
        if (p2 == null || p2 == 0) {
            // jump to target [offset 3]
        }
        new i(p0, r2, p1, r4, p2, p3, p4).l = -1L;
        return;
    }

    public a(long p0, long p1, d0$a p2, boolean p3) {
        new a(p0, r2, p1, r4, p2.f, p2.c, p3);
        return;
    }

    public a d(long p0) {
        new a(p0, r2, this.h, r4, this.i, this.j, this.k);
        return new a(p0, r2, this.h, r4, this.i, this.j, this.k);
    }

    public long e() {
        return this.l;
    }

    public long f() {
        return this.h;
    }

    public long i(long p0) {
        long var1 = this.b(p0, r2);
        return var1;
    }

    public int m() {
        return this.i;
    }
}
