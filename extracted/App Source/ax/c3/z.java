// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.z (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import androidx.media3.exoplayer.d1;
import ax.f3.p;
import ax.g3.b;
import ax.s2.w;

public final class z implements c0, c0$a {

    private final long X;
    private final b Y;
    private d0 Z;
    private c0 n0;
    private c0$a o0;
    private z$a p0;
    public final d0$b q;
    private boolean q0;
    private long r0;

    public z(d0$b p0, b p1, long p2) {
        new Object();
        new Object().q = p0;
        new Object().Y = p1;
        new Object().X = p2;
        new Object().r0 = -9223372036854775807L;
        return;
    }

    private long t(long p0) {
        if (r4 == null || r4 == 0) {
            // jump to target [offset 3]
        }
        return this.r0;
        return p0;
    }

    public boolean a(d1 p0) {
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 10]
        }
        boolean var4 = this.n0.a(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public long b() {
        Object var1 = l0.i(this.n0);
        long var2 = var1.b();
        return var2;
    }

    public boolean c() {
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 10]
        }
        boolean var4 = this.n0.c();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public long d() {
        Object var1 = l0.i(this.n0);
        long var2 = var1.d();
        return var2;
    }

    public void e(long p0) {
        Object var1 = l0.i(this.n0);
        var1.e(p0, r3);
        return;
    }

    public void f(c1 p0) {
        this.u(p0);
        return;
    }

    public void h(c0 p0) {
        Object var1 = l0.i(this.o0);
        var1.h(this);
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 7]
        }
        this.p0.a(this.q);
        return;
    }

    public void i(c0$a p0, long p1) {
        this.o0 = p0;
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 11]
        }
        long var5 = this.t(this.X, r3);
        this.n0.i(this, var5, r3);
        return;
    }

    public void k() {
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 8]
        }
        this.n0.k();
        return;
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 22]
        }
        this.Z.h();
        return;
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 15]
        }
        if (this.q0 != null && this.q0 != 0) {
            // jump to target [offset 10]
        }
        this.q0 = 1;
        this.p0.b(this.q, this.Z);
        return;
        throw this.Z;
    }

    public long l(long p0) {
        Object var1 = l0.i(this.n0);
        long var2 = var1.l(p0, r3);
        return var2;
    }

    public long m(long p0, w p1) {
        Object var1 = l0.i(this.n0);
        long var2 = var1.m(p0, r3, p1);
        return var2;
    }

    public long n(p[] p0, boolean[] p1, b1[] p2, boolean[] p3, long p4) {
        if (r4 == null || r4 == 0) {
            // jump to target [offset 10]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 4]
        }
        this.r0 = -9223372036854775807L;
        Object var8 = l0.i(this.n0);
        long var9 = var8.n(p0, p1, p2, p3, p4, r13);
        return var9;
    }

    public void o(d0$b p0) {
        long var1 = this.t(this.X, r1);
        Object var2 = a.e(this.Z);
        c0 var3 = var2.b(p0, this.Y, var1, r1);
        this.n0 = var3;
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 5]
        }
        var3.i(this, var1, r1);
        return;
    }

    public long p() {
        return this.r0;
    }

    public long q() {
        Object var1 = l0.i(this.n0);
        long var2 = var1.q();
        return var2;
    }

    public n1 r() {
        Object var1 = l0.i(this.n0);
        n1 var2 = var1.r();
        return var2;
    }

    public long s() {
        return this.X;
    }

    public void u(c0 p0) {
        Object var1 = l0.i(this.o0);
        var1.f(this);
        return;
    }

    public void v(long p0, boolean p1) {
        Object var1 = l0.i(this.n0);
        var1.v(p0, r3, p1);
        return;
    }

    public void w(long p0) {
        this.r0 = p0;
        return;
    }

    public void x() {
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 15]
        }
        Object var4 = a.e(this.Z);
        var4.p(this.n0);
        return;
    }

    public void y(d0 p0) {
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        this.Z = p0;
        return;
    }
}
