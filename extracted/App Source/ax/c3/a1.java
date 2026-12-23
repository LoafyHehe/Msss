// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.a1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.g3.b;
import ax.j2.h;
import ax.j2.s;
import ax.k3.m0;
import ax.m2.a0;
import ax.p2.g;
import ax.s2.p;
import ax.v2.j;
import ax.v2.l;

public class a1 implements m0 {

    private s A;
    private s B;
    private long C;
    private boolean D;
    private boolean E;
    private long F;
    private boolean G;
    private final y0 a;
    private final a1$b b;
    private final h1 c;
    private final l d;
    private final k$a e;
    private a1$d f;
    private s g;
    private j h;
    private int i;
    private long[] j;
    private long[] k;
    private int[] l;
    private int[] m;
    private long[] n;
    private m0$a[] o;
    private int p;
    private int q;
    private int r;
    private int s;
    private long t;
    private long u;
    private long v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    public a1(b p0, l p1, k$a p2) {
        super();
        this.d = p1;
        this.e = p2;
        y0 var1 = new y0(p0);
        this.a = var1;
        a1$b var2 = new a1$b();
        this.b = var2;
        this.i = 1000;
        this.j = new long[1000];
        this.k = new long[1000];
        this.n = new long[1000];
        this.m = new int[1000];
        this.l = new int[1000];
        this.o = new m0$a[1000];
        Object var3 = new Object();
        h1 var4 = new h1(var3);
        this.c = var4;
        this.t = -9223372036854775808L;
        this.u = -9223372036854775808L;
        this.v = -9223372036854775808L;
        this.y = true;
        this.x = true;
        this.D = true;
        return;
    }

    private int B(int p0) {
        if ((this.r + p0) < this.i) {
            return (this.r + p0);
        }
        return ((this.r + p0) - this.i);
    }

    private boolean F() {
        if (this.s != this.p) {
            return true;
        }
        return false;
    }

    private static void J(a1$c p0) {
        p0.b.c();
        return;
    }

    private boolean K(int p0) {
        if (this.h != null) {
            int var1 = this.h.getState();
            if (var1 != 4) {
                if ((this.m[p0] & 1073741824) == 0) {
                    boolean var2 = this.h.b();
                    if (var2) {
                    } else {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private void M(s p0, p p1) {
        if (this.g == null) {
        } else {
        }
        if (this.g == null) {
        } else {
        }
        this.g = p0;
        if (this.d != null) {
            int var1 = this.d.b(p0);
            s var2 = p0.c(var1);
        } else {
        }
        p1.b = p0;
        p1.a = this.h;
        if (this.d == null) {
        } else {
            if (0 == 0) {
                boolean var3 = Objects.equals(this.g.s, p0.s);
                if (var3) {
                } else {
                    j var4 = this.d.e(this.e, p0);
                    this.h = var4;
                    p1.a = var4;
                    if (this.h != null) {
                        this.h.e(this.e);
                    }
                }
            }
        }
        return;
    }

    private int N(p p0, g p1, boolean p2, boolean p3, a1$b p4) {
        p1.n0 = false;
        boolean var1 = this.F();
        if (!var1) {
            if (!p3) {
                if (this.w) {
                } else {
                    if (this.B != null) {
                        if (!p2) {
                            if (this.B == this.g) { break; }
                        } else {
                            Object var3 = a.e(this.B);
                            this.M(var3, p0);
                            return -5;
                            return -3;
                            p1.s(4);
                            p1.o0 = -9223372036854775808L;
                            return -4;
                            int var4 = this.A();
                            Object var5 = this.c.e(var4);
                            if (!p2) {
                                if (var5.a == this.g) { break; }
                                int var6 = this.B(this.s);
                                boolean var7 = this.K(var6);
                                if (var7) { break; }
                                p1.n0 = true;
                                return -3;
                                p1.s(this.m[var6]);
                                if (this.s != (this.p - 1)) { break; }
                                if (p3) { break; }
                                if (!this.w) { break; }
                                p1.i(536870912);
                                p1.o0 = this.n[var6];
                                p4.a = this.l[var6];
                                p4.b = this.k[var6];
                                p4.c = this.o[var6];
                                return -4;
                            }
                            this.M(var5.a, p0);
                            return -5;
                        }
                    }
                }
            }
        }
        throw var2;
    }

    private void S() {
        if (this.h != null) {
            this.h.e(this.e);
            this.h = null;
            this.g = null;
        }
        return;
    }

    private void V() {
        this.s = 0;
        this.a.o();
        return;
        throw var1;
    }

    private boolean a0(s p0) {
        this.y = false;
        boolean var1 = Objects.equals(p0, this.B);
        if (var1) {
            return false;
        }
        boolean var2 = this.c.g();
        if (!var2) {
            Object var3 = this.c.f();
            boolean var4 = var3.a.equals(p0);
            if (var4) {
                Object var5 = this.c.f();
                this.B = var5.a;
            } else {
                this.B = p0;
                boolean var7 = z.a(p0.o, p0.k);
                this.D = (var7 & this.D);
                this.E = false;
                return true;
            }
        }
        throw var6;
    }

    public static void h(a1$c p0) {
        a1.J(p0);
        return;
    }

    private boolean i(long p0) {
        if (this.p == 0) {
            if (this.p > 0) {
            }
            return true;
        } else {
            long var2 = this.y();
            if (this.p >= 0) {
                return false;
            }
            int var3 = this.k(p0, r7);
            long var4 = this.r((this.q + var3));
            return true;
        }
        throw var1;
    }

    private void j(long p0, int p1, long p2, int p3, m0$a p4) {
        if (this.p > 0) {
            int var1 = this.B((this.p - 1));
            if (this.l[var1] <= 0) {
            } else {
            }
            a.a(false);
        } else {
            if ((536870912 & p1) != 0) {
            } else {
            }
            this.w = false;
            long var3 = Math.max(this.v, r4, p0, r10);
            this.v = var3;
            int var4 = this.B(this.p);
            this.n[var4] = p0;
            this.k[var4] = p2;
            this.l[var4] = p3;
            this.m[var4] = p1;
            this.o[var4] = p4;
            this.j[var4] = this.C;
            boolean var5 = this.c.g();
            if (!var5) {
                Object var6 = this.c.f();
                boolean var7 = var6.a.equals(this.B);
                if (var7) { break; }
            }
            Object var8 = a.e(this.B);
            if (this.d != null) {
                l$b var9 = this.d.d(this.e, var8);
            } else {
            }
            int var10 = this.E();
            a1$c var11 = new a1$c(var8, l$b.d0, null);
            this.c.a(var10, var11);
            this.p = (this.p + 1);
            if ((this.p + 1) == this.i) {
                System.arraycopy(this.k, this.r, new long[((this.p + 1) + this.i)], 0, (this.i - this.r));
                System.arraycopy(this.n, this.r, new long[((this.p + 1) + this.i)], 0, (this.i - this.r));
                System.arraycopy(this.m, this.r, new int[((this.p + 1) + this.i)], 0, (this.i - this.r));
                System.arraycopy(this.l, this.r, new int[((this.p + 1) + this.i)], 0, (this.i - this.r));
                System.arraycopy(this.o, this.r, new m0$a[((this.p + 1) + this.i)], 0, (this.i - this.r));
                System.arraycopy(this.j, this.r, new long[((this.p + 1) + this.i)], 0, (this.i - this.r));
                System.arraycopy(this.k, 0, new long[((this.p + 1) + this.i)], (this.i - this.r), this.r);
                System.arraycopy(this.n, 0, new long[((this.p + 1) + this.i)], (this.i - this.r), this.r);
                System.arraycopy(this.m, 0, new int[((this.p + 1) + this.i)], (this.i - this.r), this.r);
                System.arraycopy(this.l, 0, new int[((this.p + 1) + this.i)], (this.i - this.r), this.r);
                System.arraycopy(this.o, 0, new m0$a[((this.p + 1) + this.i)], (this.i - this.r), this.r);
                System.arraycopy(this.j, 0, new long[((this.p + 1) + this.i)], (this.i - this.r), this.r);
                this.k = new long[((this.p + 1) + this.i)];
                this.n = new long[((this.p + 1) + this.i)];
                this.m = new int[((this.p + 1) + this.i)];
                this.l = new int[((this.p + 1) + this.i)];
                this.o = new m0$a[((this.p + 1) + this.i)];
                this.j = new long[((this.p + 1) + this.i)];
                this.r = 0;
                this.i = ((this.p + 1) + this.i);
            }
            return;
        }
        throw var2;
    }

    private int k(long p0) {
        int var1 = this.B((r1 + this.p));
        if (this.p > this.s) {
            if (this.n >= 0) {
                if ((var1 + var1) != -1) { continue; }
                continue;
            }
        }
        return this.p;
    }

    public static a1 l(b p0, l p1, k$a p2) {
        Object var1 = a.e(p1);
        Object var2 = a.e(p2);
        a1 var3 = new a1(p0, var1, var2);
        return var3;
    }

    private long m(long p0, boolean p1, boolean p2) {
        if (this.p != 0) {
            if (this.n < 0) {
            } else {
                if (p2) {
                    if (this.s != this.p) {
                    }
                }
                int var2 = this.u(this.r, (this.p + this.s), p0, r8, p1);
                if (var2 == -1) {
                    return -1L;
                }
                long var3 = this.o(var2);
                return var3;
            }
        }
        return -1L;
        throw var1;
    }

    private long n() {
        if (this.p == 0) {
            return -1L;
        }
        long var1 = this.o(this.p);
        return var1;
        throw var2;
    }

    private long o(int p0) {
        long var1 = this.z(p0);
        long var2 = Math.max(this.u, r1, var1, r3);
        this.u = var2;
        this.p = (this.p - p0);
        this.q = (this.q + p0);
        this.r = (this.r + p0);
        if ((this.r + p0) >= this.i) {
            this.r = ((this.r + p0) - this.i);
        }
        this.s = (this.s - p0);
        if ((this.s - p0) < 0) {
            this.s = 0;
        }
        this.c.d((this.q + p0));
        if (this.p == 0) {
            if (this.r == 0) {
            }
            return (this.k[(this.i + this.i)] + r3);
        }
        return this.k[this.r];
    }

    private long r(int p0) {
        int var1 = this.E();
        if ((var1 - p0) >= 0) {
            if ((var1 - p0) <= (this.p - this.s)) {
            } else {
            }
        }
        a.a(false);
        this.p = (this.p - (var1 - p0));
        long var2 = this.z((this.p - (var1 - p0)));
        long var3 = Math.max(this.u, r5, var2, r7);
        this.v = var3;
        if ((var1 - p0) == 0) {
            if (this.w) {
            }
        }
        this.w = true;
        this.c.c(p0);
        if (this.p != 0) {
            int var4 = this.B((this.p - 1));
            return (this.k[var4] + var3);
        }
        return 0L;
    }

    private int t(int p0, int p1, long p2, boolean p3) {
        if (0 < p1) {
            if (this.n >= 0) {
                return 0;
            }
            if ((p0 + p0) == this.i) {
            }
            continue;
        }
        if (p3) {
            return p1;
        }
        return -1;
    }

    private int u(int p0, int p1, long p2, boolean p3) {
        if (0 < p1) {
            if (this.n <= 0) {
                if (p3) {
                    if ((this.m[p0] & this.m[p0]) == 0) { break; }
                }
                if (-1 == 0) {
                    return 0;
                }
                if ((p0 + p0) == this.i) {
                }
                continue;
            }
        }
        return -1;
    }

    private long z(int p0) {
        if (p0 == 0) {
            return -9223372036854775808L;
        }
        int var1 = this.B((r2 + p0));
        if (0 < p0) {
            long var2 = Math.max(-9223372036854775808L, r1, this.n[var1], r6);
            if ((this.m[var1] & this.m[var1]) != 0) {
                return var2;
            }
            if ((var1 + var1) == -1) {
            }
            continue;
        }
        return -9223372036854775808L;
    }

    public final int A() {
        return (this.q + this.s);
    }

    public final int C(long p0, boolean p1) {
        int var1 = this.B(this.s);
        boolean var2 = this.F();
        if (var2) {
            if (this.n >= 0) { break; }
        }
        if (this.n[var1] > 0) {
            if (p1) {
                return (this.p - this.s);
            } else {
                int var4 = this.u(var1, (this.p - this.s), p0, r5, 1);
                if (var4 == -1) {
                    return 0;
                }
                return var4;
                continue;
                return 0;
            }
        }
        throw var3;
    }

    public final s D() {
        if (this.y) {
        } else {
        }
        return this.B;
        throw var1;
    }

    public final int E() {
        return (this.q + this.p);
    }

    public final void G() {
        this.z = true;
        return;
    }

    public final boolean H() {
        return this.w;
        throw var1;
    }

    public boolean I(boolean p0) {
        boolean var1 = this.F();
        if (!var1) {
            if (!p0) {
                if (!this.w) {
                    if (this.B != null) {
                        if (this.B != this.g) {
                        } else {
                            return false;
                            int var3 = this.A();
                            Object var4 = this.c.e(var3);
                            if (var4.a != this.g) {
                                return true;
                            }
                            int var5 = this.B(this.s);
                            boolean var6 = this.K(var5);
                            return var6;
                        }
                    }
                }
            }
        }
        throw var2;
    }

    public void L() {
        if (this.h != null) {
            int var1 = this.h.getState();
            if (var1 != 1) {
            } else {
                j$a var2 = this.h.g();
                Object var3 = a.e(var2);
                throw var3;
            }
        }
        return;
    }

    public final long O() {
        int var1 = this.B(this.s);
        boolean var2 = this.F();
        if (var2) {
        } else {
            return this.C;
        }
        throw var3;
    }

    public void P() {
        this.q();
        this.S();
        return;
    }

    public int Q(p p0, g p1, int p2, boolean p3) {
        if ((r0 & p2) != 0) {
        } else {
        }
        int var1 = this.N(p0, p1, false, p3, this.b);
        if (var1 == -4) {
            boolean var2 = p1.n();
            if (!var2) {
                if ((var2 & p2) != 0) {
                }
                if (((var2 & p2) & p2) == 0) {
                    if (1 != 0) {
                        this.a.f(p1, this.b);
                    } else {
                        this.a.m(p1, this.b);
                    }
                }
                if (1 == 0) {
                    this.s = (this.s + 1);
                }
            }
        }
        return var1;
    }

    public void R() {
        this.U(true);
        this.S();
        return;
    }

    public final void T() {
        this.U(false);
        return;
    }

    public void U(boolean p0) {
        this.a.n();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = true;
        this.t = -9223372036854775808L;
        this.u = -9223372036854775808L;
        this.v = -9223372036854775808L;
        this.w = false;
        this.c.b();
        if (p0) {
            this.A = null;
            this.B = null;
            this.y = true;
            this.D = true;
        }
        return;
    }

    public final boolean W(int p0) {
        this.V();
        if (p0 >= this.q) {
            if (p0 > (this.p + this.q)) {
            } else {
                this.t = -9223372036854775808L;
                this.s = (p0 - this.q);
                return true;
            }
        }
        return false;
        throw var1;
    }

    public final boolean X(long p0, boolean p1) {
        this.V();
        int var1 = this.B(this.s);
        boolean var2 = this.F();
        if (var2) {
            if (this.n >= 0) {
                if (this.n[var1] > 0) {
                    if (!p1) {
                    } else {
                        if (this.D) {
                            int var3 = this.t(var1, (this.p - this.s), p0, r5, p1);
                        } else {
                            int var5 = this.u(var1, (this.p - this.s), p0, r5, 1);
                            if (var5 == -1) {
                                return false;
                            }
                            this.t = p0;
                            this.s = (this.s + var5);
                            return true;
                            return false;
                        }
                    }
                }
            }
        }
        throw var4;
    }

    public final void Y(long p0) {
        if (r2 != 0) {
            this.F = p0;
            this.G();
        }
        return;
    }

    public final void Z(long p0) {
        this.t = p0;
        return;
    }

    public final void a(s p0) {
        s var1 = this.v(p0);
        this.z = false;
        this.A = p0;
        boolean var2 = this.a0(var1);
        if (this.f != null) {
            if (var2) {
                this.f.p(var1);
            }
        }
        return;
    }

    public final int b(h p0, int p1, boolean p2, int p3) {
        int var1 = this.a.p(p0, p1, p2);
        return var1;
    }

    public final void b0(a1$d p0) {
        this.f = p0;
        return;
    }

    public final void c(long p0) {
        return;
    }

    public final void c0(int p0) {
        if (p0 >= 0) {
            if ((this.s + p0) <= this.p) {
            } else {
                a.a(false);
                this.s = (this.s + p0);
                return;
            }
        }
        throw var1;
    }

    public void d(long p0, int p1, int p2, int p3, m0$a p4) {
        if (this.z) {
            Object var1 = a.i(this.A);
            this.a(var1);
        }
        if ((var1 & p1) != 0) {
        } else {
        }
        if (this.x) {
            if (0 == 0) {
            } else {
                this.x = false;
                if (this.D) {
                    if (r9 < 0) {
                    } else {
                        if ((var1 & p1) == 0) {
                            if (!this.E) {
                                StringBuilder var2 = new StringBuilder("Overriding unexpected non-sync sample for format: ");
                                var2.append(this.B);
                                String var3 = var2.toString();
                                s.h("SampleQueue", var3);
                                this.E = true;
                            }
                        } else {
                        }
                        if (!this.G) { break; }
                        if (0 != 0) {
                            boolean var4 = this.i((this.F + p0), r6);
                            if (!var4) {
                            } else {
                                this.G = false;
                            }
                        }
                    }
                }
            }
        }
        return;
        long var5 = this.a.e();
        this.j((this.F + p0), 0, p1, ((var5 - this.D) - p3), (this.F + p0), p2, p4);
        return;
    }

    public final void d0(long p0) {
        this.C = p0;
        return;
    }

    public final int e(h p0, int p1, boolean p2) {
        int var1 = this.b(p0, p1, p2, 0);
        return var1;
    }

    public final void e0() {
        this.G = true;
        return;
    }

    public final void f(a0 p0, int p1, int p2) {
        this.a.q(p0, p1);
        return;
    }

    public final void g(a0 p0, int p1) {
        this.f(p0, p1, 0);
        return;
    }

    public final void p(long p0, boolean p1, boolean p2) {
        long var1 = this.m(p0, r3, p1, p2);
        this.a.b(var1, r3);
        return;
    }

    public final void q() {
        long var1 = this.n();
        this.a.b(var1, r2);
        return;
    }

    public final void s(int p0) {
        long var1 = this.r(p0);
        this.a.c(var1, r2);
        return;
    }

    public s v(s p0) {
        if (r4 != 0) {
            if (r4 != 0) {
                s$b var1 = p0.b();
                s$b var2 = var1.C0((p0.t + this.F), 9223372036854775807L);
                s var3 = var2.P();
            }
        }
        return var3;
    }

    public final int w() {
        return this.q;
    }

    public final long x() {
        return this.v;
        throw var1;
    }

    public final long y() {
        long var1 = this.z(this.s);
        long var2 = Math.max(this.u, r1, var1, r3);
        return var2;
        throw var3;
    }
}
