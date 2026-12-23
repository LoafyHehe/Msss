// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k2.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k2;

import java.nio.ShortBuffer;

final class i {

    private final int a;
    private final int b;
    private final float c;
    private final float d;
    private final float e;
    private final int f;
    private final int g;
    private final int h;
    private final short[] i;
    private short[] j;
    private int k;
    private short[] l;
    private int m;
    private short[] n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private double w;

    public i(int p0, int p1, float p2, float p3, int p4) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().c = p2;
        new Object().d = p3;
        new Object().e = p2;
        new Object().f = p2;
        new Object().g = p0;
        new Object().h = p0;
        new Object().i = new short[p0];
        new Object().j = new short[new short[p0]];
        new Object().l = new short[new short[new short[p0]]];
        new Object().n = new short[p0];
        return;
    }

    private void a(float p0, int p1) {
        if (this.m != p1) {
            // jump to target [offset 3]
        }
        return;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 23]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 19]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 11]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 5]
        }
        this.o(p1);
        if (0 >= r1) {
            // jump to target [offset 93]
        }
        if (r7 <= 0) {
            // jump to target [offset 51]
        }
        short[] var24 = this.f(this.l, this.m, 1);
        this.l = var24;
        if (0 >= this.b) {
            // jump to target [offset 25]
        }
        short var29 = this.n(this.n, r7, r3, r9, r1, r11);
        array[idx] = var29;
        this.q = this.q;
        this.m = this.m;
        this.p = this.m;
        if (this.m != null && this.m != 0) {
            // jump to target [offset 16]
        }
        this.p = 0;
        if (this.l != null && this.l != 0) {
            // jump to target [offset 3]
        }
        a.g(0);
        this.q = 0;
        this.u(this.m);
        return;
    }

    private void b(double p0) {
        if (this.k >= this.h) {
            // jump to target [offset 3]
        }
        return;
        if (this.r <= 0) {
            // jump to target [offset 9]
        }
        int var8 = this.c(0);
        int var9 = this.g(this.j, 0);
        if (r3 <= 0) {
            // jump to target [offset 12]
        }
        int var13 = this.w(this.j, 0, p0, r6, var9);
        int var14 = this.m(this.j, var9, var13, r6, var9);
        if (this.h <= this.k) {
            // jump to target [offset 6]
        }
        this.v(var9);
        return;
    }

    private int c(int p0) {
        int var1 = Math.min(this.h, this.r);
        this.d(this.j, p0, var1);
        this.r = this.r;
        return var1;
    }

    private void d(short[] p0, int p1, int p2) {
        short[] var1 = this.f(this.l, this.m, p2);
        this.l = var1;
        System.arraycopy(p0, p1, var1, this.m, this.b);
        this.m = this.m;
        return;
    }

    private void e(short[] p0, int p1, int p2) {
        if (0 >= this.h) {
            // jump to target [offset 25]
        }
        if (0 >= p2) {
            // jump to target [offset 12]
        }
        array[idx] = 0;
        return;
    }

    private short[] f(short[] p0, int p1, int p2) {
        if (p1 > r0) {
            // jump to target [offset 3]
        }
        return p0;
        short[] var5 = Arrays.copyOf(p0, r0);
        return var5;
    }

    private int g(short[] p0, int p1) {
        if (this.a <= 4000) {
            // jump to target [offset 4]
        }
        if (this.b != 1) {
            // jump to target [offset 13]
        }
        if (1 != 1) {
            // jump to target [offset 11]
        }
        int var10 = this.h(p0, p1, this.f, this.g);
        this.e(var10, p1, this.f);
        int var12 = this.h(this.i, 0, this.f, this.g);
        if (this.f == this.g) {
            // jump to target [offset 38]
        }
        if (this.f >= this.f) {
            // jump to target [offset 3]
        }
        if (var12 <= this.g) {
            // jump to target [offset 3]
        }
        if (this.b != this.g) {
            // jump to target [offset 7]
        }
        int var25 = this.h(var10, p1, this.f, this.g);
        this.e(var25, p1, this.g);
        int var27 = this.h(this.i, 0, this.f, this.g);
        boolean var28 = this.q(this.u, this.v);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 5]
        }
        this.t = this.u;
        this.s = this.g;
        return this.g;
    }

    private int h(short[] p0, int p1, int p2, int p3) {
        if (p2 > p3) {
            // jump to target [offset 43]
        }
        if (0 >= p2) {
            // jump to target [offset 20]
        }
        int var7 = Math.abs(p0[idx]);
        if (0 >= var7) {
            // jump to target [offset 4]
        }
        if (0 <= var7) {
            // jump to target [offset 4]
        }
        this.u = 0;
        this.v = 0;
        return p2;
    }

    private int m(short[] p0, int p1, double p2, int p3) {
        if (r6 >= 0) {
            // jump to target [offset 20]
        }
        long var4 = Math.round(r6, r7);
        this.w = r6;
        long var6 = Math.round(4611686018427387904L, r9);
        this.r = r3;
        this.w = 4611686018427387904L;
        short[] var9 = this.f(this.l, this.m, 4607182418800017408L);
        this.l = var9;
        System.arraycopy(p0, r5, var9, this.m, this.b);
        i.p(p3, this.b, this.l, r13, p0, r15, p0, p1);
        this.m = this.m;
        return p3;
    }

    private short n(short[] p0, int p1, long p2, long p3) {
        return p0[idx];
    }

    private void o(int p0) {
        short[] var1 = this.f(this.n, this.o, this.m);
        this.n = var1;
        System.arraycopy(this.l, r4, var1, this.o, this.b);
        this.m = p0;
        this.o = this.o;
        return;
    }

    private static void p(int p0, int p1, short[] p2, int p3, short[] p4, int p5, short[] p6, int p7) {
        if (0 >= p1) {
            // jump to target [offset 38]
        }
        if (0 >= p0) {
            // jump to target [offset 23]
        }
        array[idx] = p6[idx];
        return;
    }

    private boolean q(int p0, int p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 23]
        }
        if (this.s != null && this.s != 0) {
            // jump to target [offset 3]
        }
        if (p1 <= this.s) {
            // jump to target [offset 3]
        }
        return 0;
        if (p0 > this.t) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    private void r() {
        if (this.d > 0) {
            // jump to target [offset 23]
        }
        if (this.d >= 0) {
            // jump to target [offset 3]
        }
        this.d(this.j, 0, this.k);
        this.k = 0;
        this.b(this.k, 0);
        if (1065353216 == null || 1065353216 == 0) {
            // jump to target [offset 5]
        }
        this.a(this.e, this.m);
        return;
    }

    private void u(int p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return;
        System.arraycopy(this.n, r2, this.n, 0, this.o);
        this.o = this.o;
        return;
    }

    private void v(int p0) {
        System.arraycopy(this.j, p0, this.j, 0, this.b);
        this.k = this.k;
        return;
    }

    private int w(short[] p0, int p1, double p2, int p3) {
        if (r5 < 0) {
            // jump to target [offset 18]
        }
        long var4 = Math.round(4611686018427387904L, r4);
        this.w = 4611686018427387904L;
        long var6 = Math.round(4611686018427387904L, r4);
        this.r = r2;
        this.w = 4611686018427387904L;
        short[] var9 = this.f(this.l, this.m, p3);
        this.l = var9;
        i.p(p3, this.b, var9, this.m, p0, p1, p0, r12);
        this.m = this.m;
        return p3;
    }

    public void i() {
        this.k = 0;
        this.m = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = 0L;
        return;
    }

    public void j(ShortBuffer p0) {
        if (this.m < 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        int var5 = p0.remaining();
        int var6 = Math.min(var5, this.m);
        ShortBuffer var7 = p0.put(this.l, 0, this.b);
        this.m = this.m;
        System.arraycopy(this.l, var6, this.l, 0, this.m);
        return;
    }

    public int k() {
        if (this.m < 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        return this.m;
    }

    public int l() {
        return this.k;
    }

    public void s() {
        this.w = 0L;
        short[] var2 = this.f(this.j, this.k, this.h);
        this.j = var2;
        if (0 >= r4) {
            // jump to target [offset 12]
        }
        array[idx] = 0;
        this.k = this.j;
        this.r();
        if (this.m <= this.m) {
            // jump to target [offset 8]
        }
        int var13 = Math.max(this.m, 0);
        this.m = var13;
        this.k = 0;
        this.r = 0;
        this.o = 0;
        return;
    }

    public void t(ShortBuffer p0) {
        int var1 = p0.remaining();
        short[] var2 = this.f(this.j, this.k, var1);
        this.j = var2;
        ShortBuffer var4 = p0.get(var2, this.k, this.b);
        this.k = this.k;
        this.r();
        return;
    }
}
