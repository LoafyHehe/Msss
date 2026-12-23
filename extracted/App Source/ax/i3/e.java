// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.media.MediaFormat;
import android.view.Surface;
import ax.j2.s;
import ax.m2.c0;
import ax.m2.f;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;

final class e implements g0 {

    private final w a;
    private final z b;
    private final Queue c;
    private Surface d;
    private s e;
    private long f;
    private g0$a g;
    private Executor h;
    private v i;

    public e(w p0, f p1) {
        new Object();
        new Object().a = p0;
        p0.m(p1);
        new e$b(new Object(), 0);
        new z(new e$b(new Object(), 0), p0);
        new Object().b = new z(new e$b(new Object(), 0), p0);
        new ArrayDeque();
        new Object().c = new ArrayDeque();
        new s$b();
        s var10 = new s$b().P();
        new Object().e = var10;
        new Object().f = -9223372036854775807L;
        new Object().g = g0$a.a;
        new Object();
        new Object().h = new Object();
        new Object();
        new Object().i = new Object();
        return;
    }

    public static Executor B(e p0) {
        return p0.h;
    }

    public static Surface C(e p0) {
        return p0.d;
    }

    public static v D(e p0) {
        return p0.i;
    }

    public static Queue E(e p0) {
        return p0.c;
    }

    public static g0$a F(e p0) {
        return p0.g;
    }

    private void G() {
        this.g.b();
        return;
    }

    private static void H(Runnable p0) {
        return;
    }

    private static void I(long p0, long p1, s p2, MediaFormat p3) {
        return;
    }

    public static void a(Runnable p0) {
        e.H(p0);
        return;
    }

    public static void d(e p0) {
        p0.G();
        return;
    }

    public static void e(long p0, long p1, s p2, MediaFormat p3) {
        e.I(p0, r1, p1, r3, p2, p3);
        return;
    }

    public void A() {
        this.a.a();
        return;
    }

    public boolean b() {
        boolean var1 = this.b.d();
        return var1;
    }

    public void c() {
        return;
    }

    public void f(long p0, long p1) {
        this.b.j(p0, r3, p1, r5);
        return;
        new g0$c(p0, this.e);
        throw new g0$c(p0, this.e);
    }

    public void g() {
        new UnsupportedOperationException();
        throw new UnsupportedOperationException();
    }

    public void h(float p0) {
        this.a.p(p0);
        return;
    }

    public Surface i() {
        Object var1 = a.i(this.d);
        return var1;
    }

    public void j(int p0, s p1, long p2, int p3, List p4) {
        boolean var1 = p4.isEmpty();
        a.g(var1);
        if (p1.v != this.e.v) {
            // jump to target [offset 8]
        }
        if (p1.w == this.e.w) {
            // jump to target [offset 9]
        }
        this.b.i(p1.v, p1.w);
        if (this.e.z == null || this.e.z == 0) {
            // jump to target [offset 7]
        }
        this.a.n(p1.z);
        this.e = p1;
        if (this.a == null || this.a == 0) {
            // jump to target [offset 9]
        }
        this.b.h(p3, p2, r5);
        this.f = p2;
        return;
    }

    public void k() {
        this.a.i();
        return;
    }

    public void l() {
        this.a.h();
        return;
    }

    public boolean m(s p0) {
        return 1;
    }

    public boolean n(long p0, g0$b p1) {
        boolean var1 = this.c.add(p1);
        this.b.g(p0, r3);
        new d(this);
        this.h.execute(new d(this));
        return 1;
    }

    public void o(long p0) {
        new UnsupportedOperationException();
        throw new UnsupportedOperationException();
    }

    public void p(g0$a p0, Executor p1) {
        this.g = p0;
        this.h = p1;
        return;
    }

    public void q() {
        this.b.l();
        return;
    }

    public void r(int p0) {
        this.a.l(p0);
        return;
    }

    public void s() {
        this.d = 0;
        this.a.o(0);
        return;
    }

    public void t(Surface p0, c0 p1) {
        this.d = p0;
        this.a.o(p0);
        return;
    }

    public void u(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        this.a.k();
        this.b.b();
        this.c.clear();
        return;
    }

    public void v(List p0) {
        new UnsupportedOperationException();
        throw new UnsupportedOperationException();
    }

    public void w(boolean p0) {
        this.a.e(p0);
        return;
    }

    public boolean x(boolean p0) {
        boolean var1 = this.a.d(p0);
        return var1;
    }

    public void y(v p0) {
        this.i = p0;
        return;
    }

    public boolean z() {
        return 1;
    }
}
