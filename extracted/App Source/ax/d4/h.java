// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d4.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d4;

final class h implements e {

    private final long a;
    private final int b;
    private final long c;
    private final int d;
    private final long e;
    private final long f;
    private final long[] g;

    private h(long p0, int p1, long p2, int p3, long p4, long[] p5) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.g = p5;
        if (r5 == 0) {
        } else {
        }
        this.f = (p0 + p4);
        return;
    }

    public static h a(g p0, long p1) {
        long var1 = p0.a();
        if (r2 == 0) {
            return null;
        }
        h var2 = new h(p1, r2, p0.a.c, var1, r5, p0.a.f, p0.c, r8, p0.f);
        return var2;
    }

    private long b(int p0) {
        return ((this.c * r2) / 100L);
    }

    public long e() {
        return this.f;
    }

    public long f() {
        return (this.a + this.b);
    }

    public boolean h() {
        if (this.g != null) {
            return true;
        }
        return false;
    }

    public long i(long p0) {
        boolean var1 = this.h();
        if (var1) {
            if (r2 <= 0) {
            } else {
                Object var2 = a.i(this.g);
                int var3 = l0.h(var2, this.e, r2, true, 1);
                long var4 = this.b(var3);
                long var5 = this.b((r6 + var3));
                if (var3 == 99) {
                } else {
                }
                if ((r6 + var3) == 0) {
                } else {
                }
                long var6 = Math.round(((((((p0 - this.a) * 4643211215818981376L) / this.e) - var2[(r6 + var3)]) / (var2[(r6 + var3)] - var2[var3])) * (var2[(r6 + var3)] - var2[var3])), r13);
                return (var6 + var4);
            }
        }
        return 0L;
    }

    public h0$a l(long p0) {
        boolean var1 = this.h();
        if (!var1) {
            i0 var2 = new i0(0L, r3, (this.a + this.b), r1);
            h0$a var3 = new h0$a(var2);
            return var3;
        }
        long var4 = l0.q(p0, r5, 0L, r7, this.c, r9);
        if (this.c <= 0) {
        } else {
            if (0L >= 0) {
            } else {
                Object var5 = a.i(this.g);
                if (4636737291354636288L == 99) {
                } else {
                }
            }
        }
        long var6 = Math.round((((var5[4636737291354636288L] + ((var5[(99 + 4636737291354636288L)] - var5[4636737291354636288L]) * (((var1 * 4636737291354636288L) / this.c) - 4636737291354636288L))) / 4643211215818981376L) * this.e), r5);
        long var7 = l0.q(var6, r7, ((var5[(99 + 4636737291354636288L)] - var5[4636737291354636288L]) * (((var1 * 4636737291354636288L) / this.c) - 4636737291354636288L)), r9, (this.e - 1L), r11);
        i0 var8 = new i0(var4, r14, (this.a + var7), r5);
        h0$a var9 = new h0$a(var8);
        return var9;
    }

    public int m() {
        return this.d;
    }

    public long n() {
        return this.c;
    }
}
