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
        if (r5 != null && r5 != 0) {
            // jump to target [offset 3]
        }
        this.f = -1L;
        return;
    }

    public static h a(g p0, long p1) {
        long var1 = p0.a();
        if (r2 != null && r2 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        h var6 = new h(p1, r2, 0.a.c, var1, r5, 0.a.f, 0.c, r8, 0.f);
        return var6;
    }

    private long b(int p0) {
        return this.c;
    }

    public long e() {
        return this.f;
    }

    public long f() {
        return this.a;
    }

    public boolean h() {
        if (this.g == null || this.g == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public long i(long p0) {
        boolean var1 = this.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 77]
        }
        if (r2 > 0) {
            // jump to target [offset 3]
        }
        Object var8 = a.i(this.g);
        int var9 = l0.h(var8, this.e, r2, 1, 1);
        long var10 = this.b(var9);
        long var11 = this.b(r6);
        if (var9 != 99) {
            // jump to target [offset 5]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 5]
        }
        long var18 = Math.round(0L, r13);
        return var18;
        return 0L;
    }

    public h0$a l(long p0) {
        boolean var1 = this.h();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 21]
        }
        i0 var5 = new i0(0L, r3, this.a, r1);
        h0$a var6 = new h0$a(var5);
        return var6;
        long var8 = l0.q(var6, r5, 0L, r7, this.c, r9);
        if (this.c > 0) {
            // jump to target [offset 3]
        }
        if (0L < 0) {
            // jump to target [offset 4]
        }
        Object var15 = a.i(this.g);
        if (4636737291354636288L != 99) {
            // jump to target [offset 4]
        }
        long var19 = Math.round(var15[4636737291354636288L], r5);
        long var20 = l0.q(var19, r7, var15[4643211215818981376L], r9, r10, r11);
        i0 var21 = new i0(var8, var5, this.a, r5);
        h0$a var22 = new h0$a(var21);
        return var22;
    }

    public int m() {
        return this.d;
    }

    public long n() {
        return this.c;
    }
}
