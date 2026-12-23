// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d4.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d4;

import ax.k3.c0;

final class b implements e {

    private final long a;
    private final long b;
    private final int c;
    private final c0 d;

    public b(long p0, long p1, long p2) {
        super();
        new long[1][0] = p1;
        new long[1][0] = 0L;
        c0 var1 = new c0(new long[1], new long[1], p0);
        this.d = var1;
        this.a = p1;
        this.b = p2;
        if (Long.compare(p0, -9223372036854775807L) != 0) {
            long var2 = l0.t1((p1 - p2), 8L, p0, RoundingMode.HALF_UP);
            if (Long.compare(var2, 0L) > 0) {
                if (Long.compare(var2, 2147483647L) <= 0) {
                }
            }
            this.c = ((int) var2);
            return;
        }
        this.c = -2147483647;
        return;
    }

    public boolean a(long p0) {
        boolean var1 = this.d.b(p0, 100000L);
        return var1;
    }

    public void b(long p0, long p1) {
        boolean var1 = this.a(p0);
        if (var1) {
            return;
        }
        this.d.a(p0, p1);
        return;
    }

    public void c(long p0) {
        this.d.c(p0);
        return;
    }

    public long e() {
        return this.b;
    }

    public long f() {
        return this.a;
    }

    public boolean h() {
        boolean var1 = this.d.h();
        return var1;
    }

    public long i(long p0) {
        long var1 = this.d.i(p0);
        return var1;
    }

    public h0$a l(long p0) {
        h0$a var1 = this.d.l(p0);
        return var1;
    }

    public int m() {
        return this.c;
    }

    public long n() {
        long var1 = this.d.n();
        return var1;
    }
}
