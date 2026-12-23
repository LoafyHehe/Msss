// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d4.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d4;

import android.util.Pair;
import ax.y3.k;

final class c implements e {

    private final long[] a;
    private final long[] b;
    private final long c;

    private c(long[] p0, long[] p1, long p2) {
        super();
        this.a = p0;
        this.b = p1;
        if (Long.compare(p2, -9223372036854775807L) == 0) {
            long var1 = l0.c1(p1[(p1.length + -1)]);
        }
        this.c = var1;
        return;
    }

    public static c a(long p0, k p1, long p2) {
        new long[(p1.e.length + 1)][0] = p0;
        new long[(p1.e.length + 1)][0] = 0L;
        if (1 <= p1.e.length) {
            new long[(p1.e.length + 1)][1] = (p0 + ((long) (p1.c + p1.e[(1 + -1)])));
            new long[(p1.e.length + 1)][1] = (0L + ((long) (p1.d + p1.f[(1 + -1)])));
            continue;
        }
        c var1 = new c(new long[(p1.e.length + 1)], new long[(p1.e.length + 1)], p2);
        return var1;
    }

    private static Pair b(long p0, long[] p1, long[] p2) {
        int var1 = l0.h(p1, p0, true, true);
        if ((var1 + 1) == p1.length) {
            Long var2 = Long.valueOf(p1[var1]);
            Long var3 = Long.valueOf(p2[var1]);
            Pair var4 = Pair.create(var2, var3);
            return var4;
        }
        if (Long.compare(p1[(var1 + 1)], p1[var1]) != 0) {
        }
        Long var5 = Long.valueOf(p0);
        Long var6 = Long.valueOf((((long) (((((double) p0) - ((double) p1[var1])) / ((double) (p1[(var1 + 1)] - p1[var1]))) * ((double) (p2[(var1 + 1)] - p2[var1])))) + p2[var1]));
        Pair var7 = Pair.create(var5, var6);
        return var7;
    }

    public long e() {
        return -1L;
    }

    public long f() {
        return 0L;
    }

    public boolean h() {
        return true;
    }

    public long i(long p0) {
        Pair var1 = c.b(p0, this.a, this.b);
        long var2 = var1.second.longValue();
        long var3 = l0.c1(var2);
        return var3;
    }

    public h0$a l(long p0) {
        long var1 = l0.q(p0, 0L, this.c);
        long var2 = l0.G1(var1);
        Pair var3 = c.b(var2, this.b, this.a);
        long var4 = var3.first.longValue();
        long var5 = l0.c1(var4);
        long var6 = var3.second.longValue();
        i0 var7 = new i0(var5, var6);
        h0$a var8 = new h0$a(var7);
        return var8;
    }

    public int m() {
        return -2147483647;
    }

    public long n() {
        return this.c;
    }
}
