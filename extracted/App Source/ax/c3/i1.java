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
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        return;
    }

    public boolean a(d1 p0) {
        d1$b var1 = p0.a();
        d1$b var2 = var1.f(p0.a, r3);
        d1 var3 = var2.d();
        boolean var4 = this.q.a(var3);
        return var4;
    }

    public long b() {
        long var1 = this.q.b();
        if (r4 != null && r4 != 0) {
            // jump to target [offset 3]
        }
        return -9223372036854775808L;
        return var1;
    }

    public boolean c() {
        boolean var1 = this.q.c();
        return var1;
    }

    public long d() {
        long var1 = this.q.d();
        if (r4 != null && r4 != 0) {
            // jump to target [offset 3]
        }
        return -9223372036854775808L;
        return var1;
    }

    public void e(long p0) {
        this.q.e(p0, r5);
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
        this.q.i(this, p1, r5);
        return;
    }

    public void k() {
        this.q.k();
        return;
    }

    public long l(long p0) {
        long var1 = this.q.l(p0, r5);
        return var1;
    }

    public long m(long p0, w p1) {
        long var1 = this.q.m(p0, r5, p1);
        return var1;
    }

    public long n(p[] p0, boolean[] p1, b1[] p2, boolean[] p3, long p4) {
        if (0 >= r2) {
            // jump to target [offset 17]
        }
        if (p2[idx] == null || p2[idx] == 0) {
            // jump to target [offset 6]
        }
        b1 var7 = p2[idx].d();
        array[idx] = var7;
        long var9 = this.q.n(p0, p1, new b1[r0], p3, r6, r7);
        if (0 >= p3) {
            // jump to target [offset 33]
        }
        if (new b1[r0][idx] != null && new b1[r0][idx] != 0) {
            // jump to target [offset 5]
        }
        array[idx] = var7;
        if (p2[idx] == null || p2[idx] == 0) {
            // jump to target [offset 10]
        }
        b1 var20 = p2[idx].d();
        if (var20 == new b1[r0][idx]) {
            // jump to target [offset 11]
        }
        new i1$a(new b1[r0][idx], this.X, p0);
        array[idx] = new i1$a(new b1[r0][idx], this.X, p0);
        return var9;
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
        if (r4 != null && r4 != 0) {
            // jump to target [offset 3]
        }
        return -9223372036854775807L;
        return var1;
    }

    public n1 r() {
        n1 var1 = this.q.r();
        return var1;
    }

    public void v(long p0, boolean p1) {
        this.q.v(p0, r5, p1);
        return;
    }
}
