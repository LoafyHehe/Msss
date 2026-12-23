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
        if (p0 != null) {
        } else {
            long var1 = l0.c1(p1[(p1.length + p1.length)], p1);
        }
        this.c = var1;
        return;
    }

    public static c a(long p0, k p1, long p2) {
        new long[(r1 + p1.e.length)][0] = p0;
        new long[(r1 + p1.e.length)][0] = 0L;
        if (1 <= p1.e.length) {
            new long[(r1 + p1.e.length)][1] = (p0 + (p1.c + p1.e[(r8 + 1)]));
            new long[(r1 + p1.e.length)][1] = (0L + (p1.d + p1.f[(r8 + 1)]));
            continue;
        }
        c var1 = new c(new long[(r1 + p1.e.length)], new long[(r1 + p1.e.length)], p2, r13);
        return var1;
    }

    private static Pair b(long p0, long[] p1, long[] p2) {
        int var1 = l0.h(p1, p0, r11, true, 1);
        if ((var1 + 1) == p1.length) {
            Long var2 = Long.valueOf(p1[var1], r3);
            Long var3 = Long.valueOf(p2[var1], r5);
            Pair var4 = Pair.create(var2, var3);
            return var4;
        }
        if (p1.length == 0) {
        } else {
        }
        Long var5 = Long.valueOf(p0, r11);
        Long var6 = Long.valueOf(((p2[(var1 + 1)] - p2[var1]) + p2[var1]), p2);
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
        Pair var1 = c.b(p0, r4, this.a, this.b);
        long var2 = var1.second.longValue();
        long var3 = l0.c1(var2, r4);
        return var3;
    }

    public h0$a l(long p0) {
        long var1 = l0.q(p0, r1, 0L, r3, this.c, r5);
        long var2 = l0.G1(var1, r8);
        Pair var3 = c.b(var2, r8, this.b, this.a);
        long var4 = var3.first.longValue();
        long var5 = l0.c1(var4, this.a);
        long var6 = var3.second.longValue();
        i0 var7 = new i0(var5, this.a, var6, var3.first);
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
