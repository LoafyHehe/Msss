// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.v0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import android.net.Uri;
import ax.k3.g0;
import ax.k3.m0;
import ax.k3.p;
import ax.m2.a0;
import ax.m2.i;
import ax.o2.f;
import ax.o2.j;
import ax.o2.x;

final class v0$b implements m$e, x$a {

    private final long a;
    private final Uri b;
    private final x c;
    private final q0 d;
    private final p e;
    private final i f;
    private final g0 g;
    private boolean h;
    private boolean i;
    private long j;
    private j k;
    private m0 l;
    private boolean m;
    final v0 n;

    public v0$b(v0 p0, Uri p1, f p2, q0 p3, p p4, i p5) {
        this.n = p0;
        new Object();
        new Object().b = p1;
        new x(p2);
        new Object().c = new x(p2);
        new Object().d = p3;
        new Object().e = p4;
        new Object().f = p5;
        new g0();
        new Object().g = new g0();
        new Object().i = 1;
        long var12 = y.a();
        new Object().a = var12;
        j var14 = new Object().i(0L, p1);
        new Object().k = var14;
        return;
    }

    public static x d(v0$b p0) {
        return p0.c;
    }

    public static long e(v0$b p0) {
        return p0.a;
    }

    public static j f(v0$b p0) {
        return p0.k;
    }

    public static long g(v0$b p0) {
        return p0.j;
    }

    public static void h(v0$b p0, long p1, long p2) {
        p0.j(p1, r2, p2, r4);
        return;
    }

    private j i(long p0) {
        new j$b();
        j$b var2 = new j$b().i(this.b);
        j$b var3 = var2.h(p0, r4);
        String var4 = v0.F(this.n);
        j$b var5 = var3.f(var4);
        j$b var6 = var5.b(6);
        Map var7 = v0.E();
        j$b var8 = var6.e(var7);
        j var9 = var8.a();
        return var9;
    }

    private void j(long p0, long p1) {
        this.g.a = p0;
        this.j = p1;
        this.i = 1;
        this.m = 0;
        return;
    }

    public void a(a0 p0) {
        if (this.m != null && this.m != 0) {
            // jump to target [offset 6]
        }
        long var4 = v0.D(this.n, 1);
        long var5 = Math.max(var4, r3, this.j, this.j);
        int var6 = p0.a();
        Object var7 = a.e(this.l);
        var7.g(p0, var6);
        var7.d(this.j, r6, 1, var6, 0, 0);
        this.m = 1;
        return;
    }

    public void b() {
        if (0 != null && 0 != 0) {
            // jump to target [offset 304]
        }
        if (this.h != null && this.h != 0) {
            // jump to target [offset 300]
        }
        j var7 = this.i(this.g.a, r11);
        this.k = var7;
        long var9 = this.c.b(var7);
        if (this.h == null || this.h == 0) {
            // jump to target [offset 31]
        }
        if (0 != 1) {
            // jump to target [offset 3]
        }
        long var16 = this.d.d();
        if (1 == null || 1 == 0) {
            // jump to target [offset 12]
        }
        long var20 = this.d.d();
        this.g.a = var20;
        i.a(this.c);
        return;
        if (this.h == null || this.h == 0) {
            // jump to target [offset 8]
        }
        v0.H(this.n);
        Map var28 = this.c.i();
        b var29 = b.d(var28);
        b var30 = v0.J(this.n, var29);
        b var31 = v0.I(this.n);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 43]
        }
        b var35 = v0.I(this.n);
        if (var35.f == -1) {
            // jump to target [offset 32]
        }
        b var39 = v0.I(this.n);
        new x(this.c, var39.f, this);
        m0 var41 = this.n.Q();
        this.l = var41;
        s var43 = v0.K();
        var41.a(var43);
        Map var45 = this.c.i();
        this.d.f(new x(this.c, var39.f, this), this.b, var45, this.g.a, r11, var9, r13, this.e);
        b var47 = v0.I(this.n);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 7]
        }
        this.d.e();
        if (this.i == null || this.i == 0) {
            // jump to target [offset 11]
        }
        this.d.a(this.g.a, r11, this.j, new x(this.c, var39.f, this));
        this.i = this.c;
        if (var20 != null && var20 != 0) {
            // jump to target [offset 64]
        }
        if (this.h != null && this.h != 0) {
            // jump to target [offset 60]
        }
        this.f.a();
        int var64 = this.d.b(this.g);
        long var65 = this.d.d();
        long var66 = v0.A(this.n);
        if (var45 <= 0) {
            // jump to target [offset -34]
        }
        boolean var70 = this.f.d();
        Handler var71 = v0.C(this.n);
        Runnable var72 = v0.B(this.n);
        boolean var73 = var71.post(var72);
        new InterruptedIOException();
        throw new InterruptedIOException();
        if (var64 != 1) {
            // jump to target [offset 4]
        }
        long var79 = this.d.d();
        if (this.d == null || this.d == 0) {
            // jump to target [offset 12]
        }
        long var83 = this.d.d();
        this.g.a = var83;
        i.a(this.c);
        if (0 == this.c) {
            // jump to target [offset 22]
        }
        long var89 = this.d.d();
        if (var79 == null || var79 == 0) {
            // jump to target [offset 12]
        }
        long var93 = this.d.d();
        this.g.a = var93;
        i.a(this.c);
        throw new InterruptedIOException();
        return;
    }

    public void c() {
        this.h = 1;
        return;
    }
}
