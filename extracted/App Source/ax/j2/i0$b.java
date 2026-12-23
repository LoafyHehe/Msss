// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.i0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

public final class i0$b {

    private static final String h;
    private static final String i;
    private static final String j;
    private static final String k;
    private static final String l;
    public Object a;
    public Object b;
    public int c;
    public long d;
    public long e;
    public boolean f;
    public b g;

    static {
        String var1 = l0.G0(0);
        i0$b.h = var1;
        String var3 = l0.G0(1);
        i0$b.i = var3;
        String var5 = l0.G0(2);
        i0$b.j = var5;
        String var7 = l0.G0(3);
        i0$b.k = var7;
        String var9 = l0.G0(4);
        i0$b.l = var9;
        return;
    }

    public i0$b() {
        new Object();
        new Object().g = b.g;
        return;
    }

    public int a(int p0) {
        b$a var1 = this.g.a(p0);
        return var1.b;
    }

    public long b(int p0, int p1) {
        b$a var1 = this.g.a(p0);
        if (var1.b == -1) {
            // jump to target [offset 7]
        }
        return var1.g[idx];
        return -9223372036854775807L;
    }

    public int c() {
        return this.g.b;
    }

    public int d(long p0) {
        int var1 = this.g.b(p0, r5, this.d, r2);
        return var1;
    }

    public int e(long p0) {
        int var1 = this.g.c(p0, r5, this.d, r2);
        return var1;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 76]
        }
        Class var8 = p0.getClass();
        boolean var9 = i0$b.class.equals(var8);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        boolean var13 = Objects.equals(this.a, p0.a);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 51]
        }
        boolean var17 = Objects.equals(this.b, p0.b);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 41]
        }
        if (this.c != p0.c) {
            // jump to target [offset 35]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 27]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 19]
        }
        if (this.f != p0.f) {
            // jump to target [offset 13]
        }
        boolean var33 = Objects.equals(this.g, p0.g);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public long f(int p0) {
        b$a var1 = this.g.a(p0);
        return var1.a;
    }

    public long g() {
        return this.g.c;
    }

    public int h(int p0, int p1) {
        b$a var1 = this.g.a(p0);
        if (var1.b == -1) {
            // jump to target [offset 7]
        }
        return var1.f[idx];
        return 0;
    }

    public int hashCode() {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 4]
        }
        int var4 = 0.hashCode();
        if (this.b != null && this.b != 0) {
            // jump to target [offset 3]
        }
        int var8 = this.b.hashCode();
        int var9 = this.g.hashCode();
        return var9;
    }

    public long i(int p0) {
        b$a var1 = this.g.a(p0);
        return var1.i;
    }

    public long j() {
        long var1 = l0.G1(this.d, r1);
        return var1;
    }

    public long k() {
        return this.d;
    }

    public int l(int p0) {
        b$a var1 = this.g.a(p0);
        int var2 = var1.c();
        return var2;
    }

    public int m(int p0, int p1) {
        b$a var1 = this.g.a(p0);
        int var2 = var1.d(p1);
        return var2;
    }

    public long n() {
        long var1 = l0.G1(this.e, r1);
        return var1;
    }

    public long o() {
        return this.e;
    }

    public int p() {
        return this.g.e;
    }

    public boolean q(int p0) {
        b$a var1 = this.g.a(p0);
        boolean var2 = var1.e();
        return var2;
    }

    public boolean r(int p0) {
        int var1 = this.c();
        if (p0 != var1) {
            // jump to target [offset 11]
        }
        boolean var5 = this.g.d(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public boolean s(int p0) {
        b$a var1 = this.g.a(p0);
        return var1.j;
    }

    public i0$b t(Object p0, Object p1, int p2, long p3, long p4) {
        i0$b var1 = this.u(p0, p1, p2, p3, r5, p4, r7, b.g, 0);
        return var1;
    }

    public i0$b u(Object p0, Object p1, int p2, long p3, long p4, b p5, boolean p6) {
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.g = p5;
        this.f = p6;
        return this;
    }
}
