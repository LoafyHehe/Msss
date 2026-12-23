// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.p$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.content.Context;
import android.view.Surface;
import ax.j2.s;
import ax.j2.s0;
import ax.m2.c0;
import ax.nf.x;
import java.util.List;
import java.util.concurrent.Executor;

final class p$d implements g0, p$e {

    private final int a;
    private final int b;
    private x c;
    private s d;
    private int e;
    private long f;
    private long g;
    private g0$a h;
    private Executor i;
    private boolean j;
    private boolean k;
    final p l;

    public p$d(p p0, Context p1, int p2) {
        this.l = p0;
        new Object();
        new Object().b = p2;
        int var4 = l0.g0(p1);
        new Object().a = var4;
        x var6 = x.z();
        new Object().c = var6;
        new Object().g = -9223372036854775807L;
        new Object().h = g0$a.a;
        Executor var10 = p.y();
        new Object().i = var10;
        return;
    }

    public static void B(g0$a p0, s0 p1) {
        p$d.C(p0, p1);
        return;
    }

    private static void C(g0$a p0, s0 p1) {
        p0.a(p1);
        return;
    }

    private void D(s p0) {
        s$b var1 = p0.b();
        g var2 = p.v(this.l, p0.E);
        s$b var3 = var1.V(var2);
        s var4 = var3.P();
        if (this.e != 1) {
            // jump to target [offset 4]
        }
        r0 var8 = p.x(this.l);
        Object var9 = a.e(var8);
        var9.i(this.b, 2, var4, this.c, 0L, r6);
        return;
    }

    public void A() {
        f0 var1 = p.m(this.l);
        int var2 = var1.l();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 8]
        }
        p.o(this.l);
        return;
        new f0();
        f0 var9 = p.m(this.l);
        int var10 = var9.l();
        if (var10 <= 0) {
            // jump to target [offset 51]
        }
        f0 var14 = p.m(this.l);
        Object var15 = var14.i();
        Object var16 = a.e(var15);
        if (1 == null || 1 == 0) {
            // jump to target [offset 27]
        }
        if (var16.b == null || var16.b == 0) {
            // jump to target [offset 11]
        }
        if (var16.b != 1) {
            // jump to target [offset 3]
        }
        p.o(this.l);
        new p$h(var16.a, r6, 0, var16.c, r9);
        new f0().a(new p$h(var16.a, r6, 0, var16.c, r9).c, var16.a, new p$h(var16.a, r6, 0, var16.c, r9));
        f0 var29 = p.n(new p$h(var16.a, r6, 0, var16.c, r9).c, new f0());
        return;
    }

    public void a(s0 p0) {
        new r(this.h, p0);
        this.i.execute(new r(this.h, p0));
        return;
    }

    public boolean b() {
        boolean var1 = this.z();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        boolean var5 = p.k(this.l);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void c() {
        this.l.P();
        return;
    }

    public void d() {
        Object var1 = Objects.requireNonNull(this.h);
        new q(this.h, 0);
        this.i.execute(new q(this.h, 0));
        return;
    }

    public void e() {
        Object var1 = Objects.requireNonNull(this.h);
        new h(this.h, 2);
        this.i.execute(new h(this.h, 2));
        return;
    }

    public void f(long p0, long p1) {
        p.t(this.l, p0, r5, p1, r7);
        return;
    }

    public void g() {
        boolean var1 = this.z();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        long var5 = p.d(this.l);
        p.f(this.l, 0);
        r0 var7 = p.x(this.l);
        Object var8 = a.e(var7);
        var8.g();
        long var10 = p.e(this.l, var5, r2);
        if (this.j == null || this.j == 0) {
            // jump to target [offset 5]
        }
        this.q();
        return;
    }

    public void h(float p0) {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 7]
        }
        p.q(this.l, p0);
        return;
    }

    public Surface i() {
        boolean var1 = this.z();
        a.g(var1);
        r0 var3 = p.x(this.l);
        Object var4 = a.e(var3);
        Surface var5 = var4.k(this.b);
        return var5;
    }

    public void j(int p0, s p1, long p2, int p3, List p4) {
        boolean var1 = this.z();
        a.g(var1);
        x var3 = x.t(p4);
        this.c = var3;
        this.e = p0;
        this.d = p1;
        long var7 = p.i(this.l, -9223372036854775807L, r1);
        boolean var8 = p.l(this.l, 0);
        this.D(p1);
        if (r2 != null && r2 != 0) {
            // jump to target [offset 3]
        }
        boolean var13 = p.z(this.l);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 10]
        }
        if (this.b != null && this.b != 0) {
            // jump to target [offset 5]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 3]
        }
        return;
        if (1 == null || 1 == 0) {
            // jump to target [offset 6]
        }
        f0 var27 = p.m(this.l);
        new p$h(this.f, r2, p3, -4611686018427387904L, r5);
        var27.a(-4611686018427387904L, r5, new p$h(this.f, r2, p3, -4611686018427387904L, r5));
        return;
    }

    public void k() {
        boolean var1 = p.z(this.l);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        this.l.Z();
        return;
    }

    public void l() {
        boolean var1 = p.z(this.l);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        this.l.Y();
        return;
    }

    public boolean m(s p0) {
        boolean var1 = this.z();
        a.g(var1);
        boolean var3 = p.c(this.l, p0, this.b);
        this.k = var3;
        return var3;
    }

    public boolean n(long p0, g0$b p1) {
        boolean var1 = this.z();
        a.g(var1);
        boolean var3 = p.s(this.l);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        r0 var8 = p.x(this.l);
        Object var9 = a.e(var8);
        int var10 = var9.d(this.b);
        if (var10 < this.a) {
            // jump to target [offset 3]
        }
        return 0;
        r0 var15 = p.x(this.l);
        Object var16 = a.e(var15);
        boolean var17 = var16.b(this.b);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        this.g = p0;
        p1.a(p0, r5);
        return 1;
    }

    public void o(long p0) {
        this.f = p0;
        return;
    }

    public void p(g0$a p0, Executor p1) {
        this.h = p0;
        this.i = p1;
        return;
    }

    public void q() {
        long var1 = p.i(this.l, this.g, r2);
        long var2 = p.d(this.l);
        long var3 = p.h(this.l);
        if (r4 < 0) {
            // jump to target [offset 7]
        }
        p.j(this.l);
        return;
    }

    public void r(int p0) {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 7]
        }
        p.r(this.l, p0);
        return;
    }

    public void s() {
        this.l.C();
        return;
    }

    public void t(Surface p0, c0 p1) {
        this.l.S(p0, p1);
        return;
    }

    public void u(boolean p0) {
        boolean var1 = this.z();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 17]
        }
        r0 var5 = p.x(this.l);
        Object var6 = a.e(var5);
        var6.flush();
        this.g = -9223372036854775807L;
        p.f(this.l, p0);
        this.j = 0;
        return;
    }

    public void v(List p0) {
        boolean var1 = this.c.equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        x var5 = x.t(p0);
        this.c = var5;
        if (this.d == null || this.d == 0) {
            // jump to target [offset 5]
        }
        this.D(this.d);
        return;
    }

    public void w(boolean p0) {
        boolean var1 = p.z(this.l);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        p.u(this.l, p0);
        return;
    }

    public boolean x(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 10]
        }
        boolean var4 = this.z();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        boolean var8 = p.g(this.l, 0);
        return var8;
    }

    public void y(v p0) {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 7]
        }
        p.p(this.l, p0);
        return;
    }

    public boolean z() {
        return this.k;
    }
}
