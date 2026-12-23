// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import androidx.media3.exoplayer.d1;
import ax.f3.p;
import ax.s2.w;

public final class e implements c0, c0$a {

    private c0$a X;
    private e$a[] Y;
    private long Z;
    long n0;
    long o0;
    private f$d p0;
    public final c0 q;

    public e(c0 p0, boolean p1, long p2, long p3) {
        super();
        this.q = p0;
        this.Y = new e$a[0];
        if (!(p1)) {
        }
        this.Z = -9223372036854775807L;
        this.n0 = p2;
        this.o0 = p3;
        return;
    }

    private w o(long p0, w p1) {
        long var1 = l0.q(p1.a, 0L, (p0 - this.n0));
        if (Long.compare(this.o0, -9223372036854775808L) != 0) {
            continue;
        }
        long var2 = l0.q(p1.b, 0L, 9223372036854775807L);
        if (Long.compare(var1, p1.a) == 0) {
            if (Long.compare(var2, p1.b) == 0) {
                return p1;
            }
        }
        w var3 = new w(var1, var2);
        return var3;
    }

    private static long p(long p0, long p1, long p2) {
        long var1 = Math.max(p0, p1);
        if (Long.compare(p2, -9223372036854775808L) != 0) {
            long var2 = Math.min(var1, p2);
        }
        return var2;
    }

    private static boolean w(long p0, long p1, p[] p2) {
        if (Long.compare(p0, p1) < 0) {
            return true;
        }
        if (Long.compare(p0, 0L) != 0) {
            if (0 < p2.length) {
                if (p2[0] != null) {
                    s var1 = p2[0].m();
                    boolean var2 = z.a(var1.o, var1.k);
                    if (!var2) {
                        return true;
                    }
                }
                continue;
            }
        }
        return false;
    }

    public boolean a(d1 p0) {
        boolean var1 = this.q.a(p0);
        return var1;
    }

    public long b() {
        long var1 = this.q.b();
        if (Long.compare(var1, -9223372036854775808L) != 0) {
            if (Long.compare(this.o0, -9223372036854775808L) != 0) {
                if (Long.compare(var1, this.o0) < 0) {
                    return var1;
                }
            }
        }
        return -9223372036854775808L;
    }

    public boolean c() {
        boolean var1 = this.q.c();
        return var1;
    }

    public long d() {
        long var1 = this.q.d();
        if (Long.compare(var1, -9223372036854775808L) != 0) {
            if (Long.compare(this.o0, -9223372036854775808L) != 0) {
                if (Long.compare(var1, this.o0) < 0) {
                    return var1;
                }
            }
        }
        return -9223372036854775808L;
    }

    public void e(long p0) {
        this.q.e(p0);
        return;
    }

    public void f(c1 p0) {
        this.t(p0);
        return;
    }

    public void h(c0 p0) {
        if (this.p0 != null) {
            return;
        }
        Object var1 = a.e(this.X);
        var1.h(this);
        return;
    }

    public void i(c0$a p0, long p1) {
        this.X = p0;
        this.q.i(this, p1);
        return;
    }

    public void k() {
        if (this.p0 == null) {
            this.q.k();
            return;
        }
        throw this.p0;
    }

    public long l(long p0) {
        this.Z = -9223372036854775807L;
        if (0 < this.Y.length) {
            if (this.Y[0] != null) {
                this.Y[0].d();
            }
            continue;
        }
        long var1 = this.q.l(p0);
        long var2 = e.p(var1, this.n0, this.o0);
        return var2;
    }

    public long m(long p0, w p1) {
        if (Long.compare(p0, this.n0) == 0) {
            return this.n0;
        }
        w var1 = this.o(p0, p1);
        long var2 = this.q.m(p0, var1);
        return var2;
    }

    public long n(p[] p0, boolean[] p1, b1[] p2, boolean[] p3, long p4) {
        this.Y = new e$a[p2.length];
        if (0 < p2.length) {
            this.Y[0] = p2[0];
            if (p2[0] != null) {
            }
            new b1[p2.length][0] = p2[0].a;
            continue;
        }
        long var1 = this.q.n(p0, p1, new b1[p2.length], p3, p4);
        long var2 = e.p(var1, p4, this.o0);
        boolean var3 = this.s();
        if (var3) {
            boolean var4 = e.w(var1, p4, p0);
            if (!(var4)) {
            }
        }
        this.Z = -9223372036854775807L;
        if (0 < p2.length) {
            if (new b1[p2.length][0] == null) {
                this.Y[0] = 0;
            } else {
                if (this.Y[0] != null) {
                    if (this.Y[0].a == new b1[p2.length][0]) { break; }
                }
                e$a var5 = new e$a(this, new b1[p2.length][0]);
                this.Y[0] = var5;
            }
            p2[0] = this.Y[0];
            continue;
        }
        return var2;
    }

    public long q() {
        boolean var1 = this.s();
        if (var1) {
            this.Z = -9223372036854775807L;
            long var2 = this.q();
            if (Long.compare(var2, -9223372036854775807L) != 0) {
                return var2;
            }
            return this.Z;
        }
        long var3 = this.q.q();
        if (Long.compare(var3, -9223372036854775807L) == 0) {
            return -9223372036854775807L;
        }
        long var4 = e.p(var3, this.n0, this.o0);
        return var4;
    }

    public n1 r() {
        n1 var1 = this.q.r();
        return var1;
    }

    public boolean s() {
        if (Long.compare(this.Z, -9223372036854775807L) != 0) {
            return true;
        }
        return false;
    }

    public void t(c0 p0) {
        Object var1 = a.e(this.X);
        var1.f(this);
        return;
    }

    public void u(f$d p0) {
        this.p0 = p0;
        return;
    }

    public void v(long p0, boolean p1) {
        this.q.v(p0, p1);
        return;
    }

    public void x(long p0, long p1) {
        this.n0 = p0;
        this.o0 = p1;
        return;
    }
}
