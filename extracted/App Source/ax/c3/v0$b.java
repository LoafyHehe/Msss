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
        super();
        this.b = p1;
        x var1 = new x(p2);
        this.c = var1;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        g0 var2 = new g0();
        this.g = var2;
        this.i = true;
        long var3 = y.a();
        this.a = var3;
        j var4 = this.i(0L, p1);
        this.k = var4;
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
        j$b var1 = new j$b();
        j$b var2 = var1.i(this.b);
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
        this.i = true;
        this.m = false;
        return;
    }

    public void a(a0 p0) {
        if (!this.m) {
        } else {
            long var1 = v0.D(this.n, true);
            long var2 = Math.max(var1, r3, this.j, r5);
            continue;
        }
        int var3 = p0.a();
        Object var4 = a.e(this.l);
        var4.g(p0, var3);
        var4.d(this.j, r6, 1, var3, null, 0);
        this.m = true;
        return;
    }

    public void b() {
        if (0 == 0) {
            if (!this.h) {
                j var1 = this.i(this.g.a, r11);
                this.k = var1;
                long var2 = this.c.b(var1);
                if (this.h) {
                    if (0 == 1) {
                    } else {
                        long var3 = this.d.d();
                        if (1 != 0) {
                            long var4 = this.d.d();
                            this.g.a = var4;
                        }
                    }
                    i.a(this.c);
                    return;
                }
                if (this.h) {
                    v0.H(this.n);
                }
                Map var6 = this.c.i();
                b var7 = b.d(var6);
                b var8 = v0.J(this.n, var7);
                b var9 = v0.I(this.n);
                if (var9 != null) {
                    b var10 = v0.I(this.n);
                    if (var10.f != -1) {
                        b var11 = v0.I(this.n);
                        x var12 = new x(this.c, var11.f, this);
                        m0 var13 = this.n.Q();
                        this.l = var13;
                        s var14 = v0.K();
                        var13.a(var14);
                    }
                }
                Map var15 = this.c.i();
                this.d.f(var12, this.b, var15, this.g.a, r11, (var2 + this.g.a), r13, this.e);
                b var16 = v0.I(this.n);
                if (var16 != null) {
                    this.d.e();
                }
                if (this.i) {
                    this.d.a(this.g.a, r11, this.j, var12);
                    this.i = false;
                }
                if (0 == 0) {
                    if (!this.h) {
                        this.f.a();
                        int var17 = this.d.b(this.g);
                        long var18 = this.d.d();
                        long var19 = v0.A(this.n);
                        if (var15 <= 0) { continue; }
                        boolean var20 = this.f.d();
                        Handler var21 = v0.C(this.n);
                        Runnable var22 = v0.B(this.n);
                        boolean var23 = var21.post(var22);
                        continue;
                        InterruptedIOException var24 = new InterruptedIOException();
                        throw var24;
                    }
                }
                if (0 == 1) {
                } else {
                    long var25 = this.d.d();
                    if (this.d != null) {
                        long var26 = this.d.d();
                        this.g.a = var26;
                    }
                }
                i.a(this.c);
                continue;
                if (0 != 1) {
                    long var27 = this.d.d();
                    if ((var2 + this.g.a) != 0) {
                        long var28 = this.d.d();
                        this.g.a = var28;
                    }
                }
                i.a(this.c);
                throw var5;
            }
        }
        return;
    }

    public void c() {
        this.h = true;
        return;
    }
}
