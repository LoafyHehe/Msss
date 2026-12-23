// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.a0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.g3.b;
import ax.j2.i0;
import ax.j2.v;

public final class a0 extends p1 {

    private final boolean m;
    private final i0$c n;
    private final i0$b o;
    private a0$a p;
    private z q;
    private boolean r;
    private boolean s;
    private boolean t;

    public a0(d0 p0, boolean p1) {
        super(p0);
        if (p1) {
            boolean var1 = p0.k();
            if (var1) {
            } else {
            }
        }
        this.m = false;
        i0$c var2 = new i0$c();
        this.n = var2;
        i0$b var3 = new i0$b();
        this.o = var3;
        i0 var4 = p0.n();
        if (var4 != null) {
            a0$a var5 = a0$a.v(var4, null, null);
            this.p = var5;
            this.t = true;
            return;
        }
        v var6 = p0.f();
        a0$a var7 = a0$a.u(var6);
        this.p = var7;
        return;
    }

    private Object V(Object p0) {
        Object var1 = a0$a.s(this.p);
        if (var1 != null) {
            Object var2 = a0$a.s(this.p);
            boolean var3 = var2.equals(p0);
            if (var3) {
            }
        }
        return a0$a.h;
    }

    private Object W(Object p0) {
        Object var1 = a0$a.s(this.p);
        if (var1 != null) {
            boolean var2 = p0.equals(a0$a.h);
            if (var2) {
                Object var3 = a0$a.s(this.p);
            }
        }
        return var3;
    }

    private boolean Y(long p0) {
        int var1 = this.p.b(this.q.q.a);
        if (var1 == -1) {
            return false;
        }
        i0$b var2 = this.p.f(var1, this.o);
        if (r5 != 0) {
            if (-9223372036854775807L >= 0) {
                long var3 = Math.max(0L, r8, (var2.d - 1L), this.p);
            }
        }
        this.q.w(var3, r8);
        return true;
    }

    public void C() {
        this.s = false;
        this.r = false;
        super.C();
        return;
    }

    public d0$b K(d0$b p0) {
        Object var1 = this.V(p0.a);
        d0$b var2 = p0.a(var1);
        return var2;
    }

    public void Q(i0 p0) {
        if (this.s) {
            a0$a var1 = this.p.t(p0);
            this.p = var1;
            if (this.q == null) { break; }
            long var2 = this.q.p();
            boolean var3 = this.Y(var2, r1);
        } else {
            boolean var4 = p0.q();
            if (var4) {
                if (this.t) {
                    a0$a var5 = this.p.t(p0);
                } else {
                    a0$a var6 = a0$a.v(p0, i0$c.q, a0$a.h);
                }
                this.p = var6;
            } else {
                i0$c var7 = p0.n(0, this.n);
                long var8 = this.n.c();
                if (this.q != null) {
                    long var9 = this.q.s();
                    i0$b var10 = this.p.h(this.q.q.a, this.o);
                    long var11 = this.o.o();
                    i0$c var12 = this.p.n(0, this.n);
                    long var13 = var12.c();
                    if (var12 != null) {
                    } else {
                    }
                }
                Pair var14 = p0.j(this.n, this.o, 0, var8, r13);
                long var15 = var14.second.longValue();
                if (this.t) {
                    a0$a var16 = this.p.t(p0);
                } else {
                    a0$a var17 = a0$a.v(p0, this.n.a, var14.first);
                }
                this.p = var17;
                if (this.q != null) {
                    boolean var18 = this.Y(var15, r3);
                    if (var18) {
                        Object var19 = this.W(this.q.q.a);
                        d0$b var20 = this.q.q.a(var19);
                    } else {
                    }
                }
            }
        }
        this.t = true;
        this.s = true;
        this.B(this.p);
        if (0 != 0) {
            Object var21 = a.e(this.q);
            var21.o(null);
        }
        return;
    }

    public void T() {
        if (!this.m) {
            this.r = true;
            this.S();
        }
        return;
    }

    public z U(d0$b p0, b p1, long p2) {
        z var1 = new z(p0, p1, p2, r5);
        var1.y(this.k);
        if (this.s) {
            Object var2 = this.W(p0.a);
            d0$b var3 = p0.a(var2);
            var1.o(var3);
            return var1;
        }
        this.q = var1;
        if (!this.r) {
            this.r = true;
            this.S();
        }
        return var1;
    }

    public i0 X() {
        return this.p;
    }

    public c0 b(d0$b p0, b p1, long p2) {
        z var1 = this.U(p0, p1, p2, r4);
        return var1;
    }

    public void p(c0 p0) {
        p0.x();
        if (p0 == this.q) {
            this.q = null;
        }
        return;
    }

    public void q(v p0) {
        if (this.t) {
            j1 var1 = new j1(this.p.e, p0);
            a0$a var2 = this.p.t(var1);
            this.p = var2;
        } else {
            a0$a var3 = a0$a.u(p0);
            this.p = var3;
        }
        this.k.q(p0);
        return;
    }
}
