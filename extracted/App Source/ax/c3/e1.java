// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.e1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.j2.i0;
import ax.j2.v;

public final class e1 extends i0 {

    private static final Object r;
    private static final v s;
    private final long e;
    private final long f;
    private final long g;
    private final long h;
    private final long i;
    private final long j;
    private final long k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final Object o;
    private final v p;
    private final v$g q;

    static {
        Object var1 = new Object();
        e1.r = var1;
        v$c var2 = new v$c();
        v$c var3 = var2.c("SinglePeriodTimeline");
        v$c var4 = var3.f(Uri.EMPTY);
        v var5 = var4.a();
        e1.s = var5;
        return;
    }

    public e1(long p0, long p1, long p2, long p3, long p4, long p5, long p6, boolean p7, boolean p8, boolean p9, Object p10, v p11, v$g p12) {
        super();
        this.e = p0;
        this.f = p1;
        this.g = p2;
        this.h = p3;
        this.i = p4;
        this.j = p5;
        this.k = p6;
        this.l = p7;
        this.m = p8;
        this.n = p9;
        this.o = p10;
        Object var1 = a.e(p11);
        this.p = var1;
        this.q = p12;
        return;
    }

    public e1(long p0, long p1, long p2, long p3, boolean p4, boolean p5, boolean p6, Object p7, v p8) {
        if (!(p6)) {
            continue;
        }
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, p0, p1, p2, p3, p4, p5, false, p7, p8, p8.d);
        return;
    }

    public e1(long p0, boolean p1, boolean p2, boolean p3, Object p4, v p5) {
        this(p0, p0, 0L, 0L, p1, p2, p3, p4, p5);
        return;
    }

    public int b(Object p0) {
        boolean var1 = e1.r.equals(p0);
        if (var1) {
            return 0;
        }
        return -1;
    }

    public i0$b g(int p0, i0$b p1, boolean p2) {
        int var1 = a.c(p0, 0, 1);
        if (!(p2)) {
            continue;
        }
        i0$b var2 = p1.t(null, e1.r, 0, this.h, (-this.j));
        return var2;
    }

    public int i() {
        return 1;
    }

    public Object m(int p0) {
        int var1 = a.c(p0, 0, 1);
        return e1.r;
    }

    public i0$c o(int p0, i0$c p1, long p2) {
        int var1 = a.c(p0, 0, 1);
        if (this.m) {
            if (!this.n) {
                if (Long.compare(p2, 0L) != 0) {
                    if (Long.compare(this.i, -9223372036854775807L) != 0) {
                        if (Long.compare((this.k + p2), this.i) > 0) {
                            continue;
                        }
                    }
                }
            }
        }
        i0$c var2 = p1.g(i0$c.q, this.p, this.o, this.e, this.f, this.g, this.l, this.m, this.q, this.k, this.i, 0, 0, this.j);
        return var2;
    }

    public int p() {
        return 1;
    }
}
