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
        if (Long.compare(p4, -1L) != 0) {
        }
        this.f = (p0 + p4);
        return;
    }

    public static h a(g p0, long p1) {
        long var1 = p0.a();
        if (Long.compare(var1, -9223372036854775807L) == 0) {
            return null;
        }
        h var2 = new h(p1, p0.a.c, var1, p0.a.f, p0.c, p0.f);
        return var2;
    }

    private long b(int p0) {
        return ((this.c * ((long) p0)) / 100L);
    }

    public long e() {
        return this.f;
    }

    public long f() {
        return (this.a + ((long) this.b));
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
            if (Long.compare((p0 - this.a), ((long) this.b)) > 0) {
                Object var2 = a.i(this.g);
                int var3 = l0.h(var2, ((long) ((((double) (p0 - this.a)) * 4643211215818981376L) / ((double) this.e))), true, true);
                long var4 = this.b(var3);
                long var5 = this.b((var3 + 1));
                if (var3 != 99) {
                }
                if (Long.compare(var2[var3], var2[(var3 + 1)]) != 0) {
                }
                long var6 = Math.round((((((((double) (p0 - this.a)) * 4643211215818981376L) / ((double) this.e)) - ((double) var2[var3])) / ((double) (var2[(var3 + 1)] - var2[var3]))) * ((double) (var5 - var4))));
                return (var6 + var4);
            }
        }
        return 0L;
    }

    public h0$a l(long p0) {
        boolean var1 = this.h();
        if (!var1) {
            i0 var2 = new i0(0L, (this.a + ((long) this.b)));
            h0$a var3 = new h0$a(var2);
            return var3;
        }
        long var4 = l0.q(p0, 0L, this.c);
        if (Double.compare(((((double) var4) * 4636737291354636288L) / ((double) this.c)), 0L) > 0) {
            if (Double.compare(((((double) var4) * 4636737291354636288L) / ((double) this.c)), 4636737291354636288L) < 0) {
                Object var5 = a.i(this.g);
                if (((int) ((((double) var4) * 4636737291354636288L) / ((double) this.c))) != 99) {
                }
            }
        }
        long var6 = Math.round((((((double) var5[((int) ((((double) var4) * 4636737291354636288L) / ((double) this.c)))]) + ((((double) var5[(((int) ((((double) var4) * 4636737291354636288L) / ((double) this.c))) + 1)]) - ((double) var5[((int) ((((double) var4) * 4636737291354636288L) / ((double) this.c)))])) * (((((double) var4) * 4636737291354636288L) / ((double) this.c)) - ((double) ((int) ((((double) var4) * 4636737291354636288L) / ((double) this.c))))))) / 4643211215818981376L) * ((double) this.e)));
        long var7 = l0.q(var6, ((long) this.b), (this.e - 1L));
        i0 var8 = new i0(var4, (this.a + var7));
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
