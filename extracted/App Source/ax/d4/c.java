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
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        long var7 = l0.c1(p1[idx], p1);
        new Object().c = var7;
        return;
    }

    public static c a(long p0, k p1, long p2) {
        array[idx] = p0;
        array[idx] = 0L;
        if (1 > p1.e) {
            // jump to target [offset 29]
        }
        array[idx] = p0;
        array[idx] = 0L;
        new c(new long[r1], new long[r1], p2, r13);
        return new c(new long[r1], new long[r1], p2, r13);
    }

    private static Pair b(long p0, long[] p1, long[] p2) {
        int var1 = l0.h(p1, p0, r11, 1, 1);
        if (var1 != 1) {
            // jump to target [offset 15]
        }
        Long var5 = Long.valueOf(p1[idx], r3);
        Long var6 = Long.valueOf(p2[idx], r5);
        Pair var7 = Pair.create(var5, var6);
        return var7;
        if (1 != null && 1 != 0) {
            // jump to target [offset 5]
        }
        Long var12 = Long.valueOf(var7, var6);
        Long var13 = Long.valueOf(p2[idx], p2);
        Pair var14 = Pair.create(var12, var13);
        return var14;
    }

    public long e() {
        return -1L;
    }

    public long f() {
        return 0L;
    }

    public boolean h() {
        return 1;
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
        new i0(var5, this.a, var6, var3.first);
        new h0$a(new i0(var5, this.a, var6, var3.first));
        return new h0$a(new i0(var5, this.a, var6, var3.first));
    }

    public int m() {
        return -2147483647;
    }

    public long n() {
        return this.c;
    }
}
