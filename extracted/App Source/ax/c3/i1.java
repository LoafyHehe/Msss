// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.i1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import androidx.media3.exoplayer.d1;
import ax.f3.p;
import ax.s2.w;

final class i1 implements c0, c0$a {

    private final long X;
    private c0$a Y;
    private final c0 q;

    public i1(c0 p0, long p1) {
        super();
        this.q = p0;
        this.X = p1;
        return;
    }

    public boolean a(d1 p0) {
        d1$b var1 = p0.a();
        d1$b var2 = var1.f((p0.a - this.X));
        d1 var3 = var2.d();
        boolean var4 = this.q.a(var3);
        return var4;
    }

    public long b() {
        long var1 = this.q.b();
        if (Long.compare(var1, -9223372036854775808L) == 0) {
            return -9223372036854775808L;
        }
        return (var1 + this.X);
    }

    public boolean c() {
        boolean var1 = this.q.c();
        return var1;
    }

    public long d() {
        long var1 = this.q.d();
        if (Long.compare(var1, -9223372036854775808L) == 0) {
            return -9223372036854775808L;
        }
        return (var1 + this.X);
    }

    public void e(long p0) {
        this.q.e((p0 - this.X));
        return;
    }

    public void f(c1 p0) {
        this.p(p0);
        return;
    }

    public void h(c0 p0) {
        Object var1 = a.e(this.Y);
        var1.h(this);
        return;
    }

    public void i(c0$a p0, long p1) {
        this.Y = p0;
        this.q.i(this, (p1 - this.X));
        return;
    }

    public void k() {
        this.q.k();
        return;
    }

    public long l(long p0) {
        long var1 = this.q.l((p0 - this.X));
        return (var1 + this.X);
    }

    public long m(long p0, w p1) {
        long var1 = this.q.m((p0 - this.X), p1);
        return (var1 + this.X);
    }

    public long n(p[] p0, boolean[] p1, b1[] p2, boolean[] p3, long p4) {
        if (0 < p2.length) {
            if (p2[0] != null) {
                b1 var1 = p2[0].d();
            }
            new b1[p2.length][0] = var1;
            continue;
        }
        long var2 = this.q.n(p0, p1, new b1[p2.length], p3, (p4 - this.X));
        if (0 < p2.length) {
            if (new b1[p2.length][0] == null) {
                p2[0] = 0;
            } else {
                if (p2[0] != null) {
                    b1 var3 = p2[0].d();
                    if (var3 == new b1[p2.length][0]) { break; }
                }
                i1$a var4 = new i1$a(new b1[p2.length][0], this.X);
                p2[0] = var4;
            }
            continue;
        }
        return (var2 + this.X);
    }

    public c0 o() {
        return this.q;
    }

    public void p(c0 p0) {
        Object var1 = a.e(this.Y);
        var1.f(this);
        return;
    }

    public long q() {
        long var1 = this.q.q();
        if (Long.compare(var1, -9223372036854775807L) == 0) {
            return -9223372036854775807L;
        }
        return (var1 + this.X);
    }

    public n1 r() {
        n1 var1 = this.q.r();
        return var1;
    }

    public void v(long p0, boolean p1) {
        this.q.v((p0 - this.X), p1);
        return;
    }
}
