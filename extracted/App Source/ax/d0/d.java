// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d0.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d0;

public final class d {

    public static boolean p = false;
    public static int q = 1000;
    public boolean a;
    public int b;
    public final f c;
    public int d;
    public int e;
    public b[] f;
    public boolean g;
    public boolean[] h;
    public int i;
    public int j;
    public int k;
    public final c l;
    public h[] m;
    public int n;
    public b o;

    public d() {
        super();
        this.a = false;
        this.b = 0;
        this.d = 32;
        this.e = 32;
        this.f = null;
        this.g = false;
        this.h = new boolean[32];
        this.i = 1;
        this.j = 0;
        this.k = 32;
        this.m = new h[d.q];
        this.n = 0;
        this.f = new b[32];
        this.s();
        Object var1 = new Object();
        e var2 = new e();
        var1.a = var2;
        e var3 = new e();
        var1.b = var3;
        var1.c = new h[32];
        this.l = var1;
        b var4 = new b(var1);
        var4.f = new h[128];
        var4.g = new h[128];
        var4.h = 0;
        f$b var5 = new f$b(var4);
        var4.i = var5;
        this.c = var4;
        b var6 = new b(var1);
        this.o = var6;
        return;
    }

    public static int n(Object p0) {
        if (p0.i != null) {
            return (p0.i.n0 + 1056964608);
        }
        return 0;
    }

    public final h a(h$a p0) {
        if (this.l.b.b > 0) {
            this.l.b.a[(this.l.b.b + this.l.b.b)] = 0;
            this.l.b.b = (this.l.b.b + this.l.b.b);
        }
        if (this.l.b.a[(this.l.b.b + this.l.b.b)] == null) {
            h var1 = new h(p0);
            var1.r0 = p0;
        } else {
            this.l.b.a[(this.l.b.b + this.l.b.b)].g();
            this.l.b.a[(this.l.b.b + this.l.b.b)].r0 = p0;
        }
        if (this.n >= d.q) {
            d.q = (d.q * d.q);
            Object[] var2 = Arrays.copyOf(this.m, (d.q * d.q));
            this.m = var2;
        }
        this.n = ((this.l.b.b + this.l.b.b) + this.n);
        this.m[this.n] = this.l.b.a[(this.l.b.b + this.l.b.b)];
        return this.l.b.a[(this.l.b.b + this.l.b.b)];
    }

    public final void b(h p0, h p1, int p2, float p3, h p4, h p5, int p6, int p7) {
        b var1 = this.l();
        if (p1 == p4) {
            var1.d.a(p0, 1065353216);
            var1.d.a(p5, 1065353216);
            var1.d.a(p1, -1073741824);
        } else {
            if (1056964608 == 0) {
                var1.d.a(p0, 1065353216);
                var1.d.a(p1, -1082130432);
                var1.d.a(p4, -1082130432);
                var1.d.a(p5, 1065353216);
                if (p2 <= 0) {
                    if (p6 <= 0) { break; }
                }
                var1.b = ((-p2) + p6);
            } else {
                if (0 <= 0) {
                    var1.d.a(p0, -1082130432);
                    var1.d.a(p1, 1065353216);
                    var1.b = var1.d;
                } else {
                    if (0 >= 0) {
                        var1.d.a(p5, -1082130432);
                        var1.d.a(p4, 1065353216);
                        var1.b = (-p6);
                    } else {
                        var1.d.a(p0, ((1065353216 - p3) * 1065353216));
                        var1.d.a(p1, ((1065353216 - p3) * -1082130432));
                        var1.d.a(p4, (-1082130432 * p3));
                        var1.d.a(p5, (1065353216 * p3));
                        if (p2 <= 0) {
                            if (p6 <= 0) { break; }
                        }
                        var1.b = ((p1 * p3) + ((-p2) * (1065353216 - p3)));
                    }
                }
            }
        }
        if (p7 != 8) {
            var1.b(this, p7);
        }
        this.c(var1);
        return;
    }

    public final void c(b p0) {
        if ((this.j + 1) < this.k) {
            if ((this.i + 1) < this.e) { break; }
        }
        this.o();
        if (!p0.e) {
            if (this.f.length == 0) {
            } else {
                if (0 == 0) {
                    int var1 = p0.d.b();
                    if (0 < var1) {
                        h var2 = p0.d.c(0);
                        if (var2.Y == -1) {
                            if (!var2.o0) {
                            } else {
                                boolean var3 = p0.c.add(var2);
                            }
                        }
                        continue;
                    }
                    int var4 = p0.c.size();
                    if (var4 > 0) {
                        if (0 < var4) {
                            Object var5 = p0.c.get(0);
                            if (var5.o0) {
                                p0.h(this, var5, true);
                            } else {
                                p0.i(this, this.f[var5.Y], true);
                            }
                            continue;
                        }
                        p0.c.clear();
                        continue;
                    }
                    continue;
                }
                if (p0.a != null) {
                    int var6 = p0.d.b();
                    if (var6 == 0) {
                        p0.e = true;
                        this.a = true;
                    }
                }
            }
            boolean var7 = p0.e();
            if (var7) {
            } else {
                if (r7 < 0) {
                    p0.b = (p0.b * -1082130432);
                    p0.d.e();
                }
                int var8 = p0.d.b();
                if (0 < var8) {
                    float var9 = p0.d.f(0);
                    h var10 = p0.d.c(0);
                    if (var10.r0 == h$a.q) {
                        if (0 == 0) {
                            if (var10.u0 <= 1) {
                            } else {
                            }
                        } else {
                            if (var10.r0 > 0) {
                                if (var10.u0 > 1) { continue; }
                                continue;
                            }
                            if (0 == 0) {
                                if (var10.u0 > 1) { break; }
                                if (0 != 0) { break; }
                                if (var10.r0 >= 0) { break; }
                                if (0 != 0) { break; }
                                if (var10.u0 > 1) { break; }
                                if (var10.r0 <= 0) { break; }
                                if (var10.u0 > 1) { continue; }
                                continue;
                                if (0 != 0) { break; }
                                if (var10.u0 > 1) { break; }
                            }
                        }
                    }
                    continue;
                }
                if (0 != 0) {
                } else {
                }
                if (0 == 0) {
                } else {
                    p0.g(null);
                }
                int var11 = p0.d.b();
                if (var11 == 0) {
                    p0.e = true;
                }
                if (0 != 0) {
                    if ((this.i + 1) >= this.e) {
                        this.o();
                    }
                    h var12 = this.a(h$a.X);
                    this.b = (this.b + 1);
                    this.i = (this.i + 1);
                    var12.X = (this.b + 1);
                    this.l.c[(this.b + 1)] = var12;
                    p0.a = var12;
                    this.h(p0);
                    if (this.j == (this.j + 1)) {
                        this.o.a = null;
                        this.o.d.clear();
                        int var13 = p0.d.b();
                        if (0 < var13) {
                            h var14 = p0.d.c(0);
                            float var15 = p0.d.f(0);
                            this.o.d.h(var14, var15, true);
                            continue;
                        }
                        this.r(this.o);
                        if (var12.Y != -1) { break; }
                        if (p0.a == var12) {
                            h var16 = p0.f(null, var12);
                            if (var16 != null) {
                                p0.g(var16);
                            }
                        }
                        if (!p0.e) {
                            p0.a.i(this, p0);
                        }
                        this.l.a.a(p0);
                        this.j = (this.j - 1);
                    } else {
                    }
                }
                if (p0.a != null) {
                    if (p0.a.r0 != h$a.q) {
                        if (p0.b < 0) { break; }
                    }
                    if (0 == 0) {
                        this.h(p0);
                    }
                }
            }
        }
        return;
    }

    public final void d(h p0, int p1) {
        if (p0.Y == -1) {
            p0.h(this, p1);
            if (0 < (this.b + 1)) {
                continue;
            }
            return;
        }
        if (p0.Y != -1) {
            if (this.f[p0.Y].e) {
                this.f[p0.Y].b = p0;
                return;
            }
            int var1 = this.f[p0.Y].d.b();
            if (var1 == 0) {
                this.f[p0.Y].e = true;
                this.f[p0.Y].b = p0;
                return;
            }
            b var2 = this.l();
            if (p1 < 0) {
                var2.b = (p1 * p1);
                var2.d.a(p0, 1065353216);
            } else {
                var2.b = p1;
                var2.d.a(p0, -1082130432);
            }
            this.c(var2);
            return;
        }
        b var3 = this.l();
        var3.a = p0;
        p0.n0 = p1;
        var3.b = p1;
        var3.e = true;
        this.c(var3);
        return;
    }

    public final void e(h p0, h p1, int p2, int p3) {
        if (p3 == 8) {
            if (p1.o0) {
                if (p0.Y == -1) {
                    p0.h(this, (p1.n0 + p2));
                    return;
                }
            }
        }
        b var1 = this.l();
        if (p2 != 0) {
            if (p2 < 0) {
            }
            var1.b = (p2 * p2);
        }
        if (1 == 0) {
            var1.d.a(p0, -1082130432);
            var1.d.a(p1, 1065353216);
        } else {
            var1.d.a(p0, 1065353216);
            var1.d.a(p1, -1082130432);
        }
        if (p3 != 8) {
            var1.b(this, p3);
        }
        this.c(var1);
        return;
    }

    public final void f(h p0, h p1, int p2, int p3) {
        b var1 = this.l();
        h var2 = this.m();
        var2.Z = 0;
        var1.c(p0, p1, var2, p2);
        if (p3 != 8) {
            float var3 = var1.d.g(var2);
            h var4 = this.j(p3);
            var1.d.a(var4, (var3 * -1082130432));
        }
        this.c(var1);
        return;
    }

    public final void g(h p0, h p1, int p2, int p3) {
        b var1 = this.l();
        h var2 = this.m();
        var2.Z = 0;
        var1.d(p0, p1, var2, p2);
        if (p3 != 8) {
            float var3 = var1.d.g(var2);
            h var4 = this.j(p3);
            var1.d.a(var4, (var3 * -1082130432));
        }
        this.c(var1);
        return;
    }

    public final void h(b p0) {
        if (p0.e) {
            p0.a.h(this, p0.b);
        } else {
            this.f[this.j] = p0;
            p0.a.Y = this.j;
            this.j = (this.j + this.j);
            p0.a.i(this, p0);
        }
        if (this.a) {
            if (0 < this.j) {
                if (this.f[0] == null) {
                    System.out.println("WTF");
                }
                if (this.f[0] != null) {
                    if (this.f[0].e) {
                        this.f[0].a.h(this, this.f[0].b);
                        this.l.a.a(this.f[0]);
                        this.f[0] = 0;
                        if ((this.f + 0) < this.j) {
                            this.f[(this.j + (this.f + 0))] = this.f[(this.f + 0)];
                            if (this.f[(this.f + 0)].a.Y == (this.f + 0)) {
                                this.f[(this.f + 0)].a.Y = (this.j + (this.f + 0));
                            }
                            continue;
                        }
                        if ((this.f + 0) < this.j) {
                            this.f[(this.f + 0)] = 0;
                        }
                        this.j = (this.j + this.j);
                    }
                }
                continue;
            }
            this.a = false;
        }
        return;
    }

    public final void i() {
        if (0 < this.j) {
            this.f[0].a.n0 = this.f[0].b;
            continue;
        }
        return;
    }

    public final h j(int p0) {
        if ((this.i + this.i) >= this.e) {
            this.o();
        }
        h var1 = this.a(h$a.Y);
        this.b = (this.b + this.b);
        this.i = (this.i + this.i);
        var1.X = (this.b + this.b);
        var1.Z = p0;
        this.l.c[(this.b + this.b)] = var1;
        this.c.i.a = var1;
        Arrays.fill(var1.q0, 0);
        var1.q0[var1.Z] = 1065353216;
        this.c.j(var1);
        return var1;
    }

    public final h k(Object p0) {
        if (p0 == null) {
        } else {
            if ((this.i + this.i) >= this.e) {
                this.o();
            }
            if ((p0 instanceof d)) {
                if (p0.i == null) {
                    p0.k();
                }
                if (p0.i.X != -1) {
                    if (p0.i.X <= this.b) {
                        if (this.l.c[p0.i.X] == 0) {
                        } else {
                            return p0.i;
                        }
                    }
                }
                if (p0.i.X != -1) {
                    p0.i.g();
                }
                this.b = (this.b + this.b);
                this.i = (this.i + this.i);
                p0.i.X = (this.b + this.b);
                p0.i.r0 = h$a.q;
                this.l.c[(this.b + this.b)] = p0.i;
                return p0.i;
            }
        }
        return null;
    }

    public final b l() {
        if (this.l.a.b > 0) {
            this.l.a.a[(this.l.a.b + this.l.a.b)] = 0;
            this.l.a.b = (this.l.a.b + this.l.a.b);
        } else {
        }
        if (0 == 0) {
            b var1 = new b(this.l);
        } else {
            0.a = null;
            0.d.clear();
            0.b = 0;
            0.e = false;
        }
        return null;
    }

    public final h m() {
        if ((this.i + this.i) >= this.e) {
            this.o();
        }
        h var1 = this.a(h$a.X);
        this.b = (this.b + this.b);
        this.i = (this.i + this.i);
        var1.X = (this.b + this.b);
        this.l.c[(this.b + this.b)] = var1;
        return var1;
    }

    public final void o() {
        this.d = (this.d * this.d);
        Object[] var1 = Arrays.copyOf(this.f, (this.d * this.d));
        this.f = var1;
        Object[] var2 = Arrays.copyOf(this.l.c, this.d);
        this.l.c = var2;
        this.h = new boolean[this.d];
        this.e = this.d;
        this.k = this.d;
        return;
    }

    public final void p() {
        boolean var1 = this.c.e();
        if (var1) {
            this.i();
            return;
        }
        if (this.g) {
            if (0 < this.j) {
                if (!this.f[0].e) {
                    this.q(this.c);
                    return;
                }
                continue;
            }
            this.i();
            return;
        }
        this.q(this.c);
        return;
    }

    public final void q(f p0) {
        if (0 < this.j) {
            if (this.f[0].a.r0 == h$a.q) {
            } else {
                if (this.f[0].b < 0) {
                    if (0 != 0) { break; }
                    if (0 < this.j) {
                        if (this.f[0].a.r0 == h$a.q) {
                        } else {
                            if (this.f[0].e) {
                            } else {
                                if (this.f[0].b >= 0) { break; }
                                int var1 = this.f[0].d.b();
                                if (0 >= var1) { break; }
                                h var2 = this.f[0].d.c(0);
                                float var3 = this.f[0].d.g(var2);
                                if (r17 > 0) { break; }
                                if (0 >= 9) { break; }
                                if (r18 >= 0) { break; }
                                if (0 == 0) { break; }
                                if (0 <= 0) { break; }
                                continue;
                                continue;
                            }
                        }
                        continue;
                    }
                    if (-1 != -1) {
                        this.f[-1].a.Y = -1;
                        this.f[-1].g(this.l.c[-1]);
                        this.f[-1].a.Y = -1;
                        this.f[-1].a.i(this, this.f[-1]);
                    } else {
                    }
                    if ((0 + 1) > (this.i / this.i)) {
                    }
                    continue;
                }
            }
            continue;
        }
        this.r(p0);
        this.i();
        return;
    }

    public final void r(d$a p0) {
        if (0 < this.i) {
            this.h[0] = 0;
            continue;
        }
        if (0 == 0) {
            if ((0 + 1) >= (this.i * this.i)) {
            } else {
                if (p0.a != null) {
                    this.h[p0.a.X] = 1;
                }
                h var1 = p0.a(this.h);
                if (var1 != null) {
                    if (this.h[var1.X]) {
                    } else {
                        this.h[var1.X] = 1;
                        if (var1 != null) {
                            if (0 < this.j) {
                                if (this.f[0].a.r0 != h$a.q) { break; }
                                if (!this.f[0].e) { break; }
                                boolean var2 = this.f[0].d.d(var1);
                                if (!var2) { break; }
                                float var3 = this.f[0].d.g(var1);
                                if (0 >= 0) { break; }
                                if (var3 >= 0) { break; }
                                continue;
                            }
                            if (-1 <= -1) { continue; }
                            this.f[-1].a.Y = -1;
                            this.f[-1].g(var1);
                            this.f[-1].a.Y = -1;
                            this.f[-1].a.i(this, this.f[-1]);
                            continue;
                        }
                        continue;
                    }
                }
            }
        }
        return;
    }

    public final void s() {
        if (0 < this.j) {
            if (this.f[0] != null) {
                this.l.a.a(this.f[0]);
            }
            this.f[0] = 0;
            continue;
        }
        return;
    }

    public final void t() {
        if (0 < this.l.c.length) {
            if (this.l.c[0] != 0) {
                this.l.c[0].g();
            }
            continue;
        }
        Class var1 = this.l.b.getClass();
        if (this.n > this.m.length) {
        }
        if (0 < this.m.length) {
            if (this.l.b.b < this.l.b.a.length) {
                this.l.b.a[this.l.b.b] = this.m[0];
                this.l.b.b = (this.l.b.b + this.l.b.b);
            }
            continue;
        }
        this.n = 0;
        Arrays.fill(this.l.c, null);
        this.b = 0;
        this.c.h = 0;
        this.c.b = 0;
        this.i = 1;
        if (0 < this.j) {
            continue;
        }
        this.s();
        this.j = 0;
        b var2 = new b(this.l);
        this.o = var2;
        return;
    }
}
