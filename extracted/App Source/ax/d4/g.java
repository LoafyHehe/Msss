// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d4.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d4;

import ax.m2.a0;

final class g {

    public final d0$a a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;
    public final long[] f;

    private g(d0$a p0, long p1, long p2, long[] p3, int p4, int p5) {
        super();
        d0$a var1 = new d0$a(p0);
        this.a = var1;
        this.b = p1;
        this.c = p2;
        this.f = p3;
        this.d = p4;
        this.e = p5;
        return;
    }

    public static g b(d0$a p0, a0 p1) {
        int var1 = p1.v();
        if ((r1 & var1) != 0) {
            int var2 = p1.Q();
        } else {
        }
        if ((r3 & var1) != 0) {
            long var3 = p1.O();
        } else {
            continue;
        }
        if ((var3 & var1) == 4) {
            if (0 < 100) {
                int var4 = p1.M();
                new long[100][0] = var4;
                continue;
            }
        } else {
            continue;
        }
        if ((var1 & var1) != 0) {
            p1.c0(4);
        }
        int var5 = p1.a();
        if (var5 >= 24) {
            p1.c0(21);
            int var6 = p1.P();
        } else {
        }
        g var7 = new g(p0, r7, r8, var3, r10, new long[100], -1, -1);
        return var7;
    }

    public long a() {
        if (r4 != 0) {
            if (r4 == 0) {
            } else {
                long var1 = l0.q1(((this.b * this.a.g) - 1L), r1, this.a.d);
                return var1;
            }
        }
        return -9223372036854775807L;
    }
}
