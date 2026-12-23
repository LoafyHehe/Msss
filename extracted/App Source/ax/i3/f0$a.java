// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.f0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.os.Handler;
import ax.j2.s;
import ax.j2.s0;
import ax.s2.b;
import ax.s2.c;

public final class f0$a {

    private final Handler a;
    private final f0 b;

    public f0$a(Handler p0, f0 p1) {
        new Object();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 9]
        }
        Object var5 = a.e(p0);
        new Object().a = 0;
        new Object().b = p1;
        return;
    }

    public static void a(f0$a p0, String p1, long p2, long p3) {
        p0.q(p1, p2, r3, p3, r5);
        return;
    }

    public static void b(f0$a p0, Exception p1) {
        p0.y(p1);
        return;
    }

    public static void c(int p0, long p1, f0$a p2) {
        p2.t(p0, p1, r2);
        return;
    }

    public static void d(f0$a p0, b p1) {
        p0.s(p1);
        return;
    }

    public static void e(f0$a p0, b p1) {
        p0.u(p1);
        return;
    }

    public static void f(f0$a p0, s0 p1) {
        p0.z(p1);
        return;
    }

    public static void g(int p0, long p1, f0$a p2) {
        p2.x(p1, r2, p0);
        return;
    }

    public static void h(f0$a p0, s p1, c p2) {
        p0.v(p1, p2);
        return;
    }

    public static void i(f0$a p0, String p1) {
        p0.r(p1);
        return;
    }

    public static void j(f0$a p0, Object p1, long p2) {
        p0.w(p1, p2, r3);
        return;
    }

    private void q(String p0, long p1, long p2) {
        Object var1 = l0.i(this.b);
        var1.k(p0, p1, r4, p2, r6);
        return;
    }

    private void r(String p0) {
        Object var1 = l0.i(this.b);
        var1.i(p0);
        return;
    }

    private void s(b p0) {
        p0.c();
        Object var2 = l0.i(this.b);
        var2.h(p0);
        return;
    }

    private void t(int p0, long p1) {
        Object var1 = l0.i(this.b);
        var1.s(p0, p1, r4);
        return;
    }

    private void u(b p0) {
        Object var1 = l0.i(this.b);
        var1.n(p0);
        return;
    }

    private void v(s p0, c p1) {
        Object var1 = l0.i(this.b);
        var1.j(p0, p1);
        return;
    }

    private void w(Object p0, long p1) {
        Object var1 = l0.i(this.b);
        var1.t(p0, p1, r4);
        return;
    }

    private void x(long p0, int p1) {
        Object var1 = l0.i(this.b);
        var1.C(p0, r3, p1);
        return;
    }

    private void y(Exception p0) {
        Object var1 = l0.i(this.b);
        var1.z(p0);
        return;
    }

    private void z(s0 p0) {
        Object var1 = l0.i(this.b);
        var1.a(p0);
        return;
    }

    public void A(Object p0) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 16]
        }
        long var4 = SystemClock.elapsedRealtime();
        new b0(this, p0, var4, r1);
        boolean var6 = this.a.post(new b0(this, p0, var4, r1));
        return;
    }

    public void B(long p0, int p1) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 10]
        }
        new d0(p1, p0, r4, this);
        boolean var5 = this.a.post(new d0(p1, p0, r4, this));
        return;
    }

    public void C(Exception p0) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 11]
        }
        new d(this, p0, 1);
        boolean var5 = this.a.post(new d(this, p0, 1));
        return;
    }

    public void D(s0 p0) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 11]
        }
        new j(this, p0, 1);
        boolean var5 = this.a.post(new j(this, p0, 1));
        return;
    }

    public void k(String p0, long p1, long p2) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 14]
        }
        new a0(this, p0, p1, r5, p2, r7);
        boolean var5 = this.a.post(new a0(this, p0, p1, r5, p2, r7));
        return;
    }

    public void l(String p0) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 11]
        }
        new a(this, p0, 1);
        boolean var5 = this.a.post(new a(this, p0, 1));
        return;
    }

    public void m(b p0) {
        p0.c();
        if (this.a == null || this.a == 0) {
            // jump to target [offset 11]
        }
        new j(this, p0, 2);
        boolean var6 = this.a.post(new j(this, p0, 2));
        return;
    }

    public void n(int p0, long p1) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 10]
        }
        new c0(p0, p1, r5, this);
        boolean var5 = this.a.post(new c0(p0, p1, r5, this));
        return;
    }

    public void o(b p0) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 11]
        }
        new e(this, p0, 2);
        boolean var5 = this.a.post(new e(this, p0, 2));
        return;
    }

    public void p(s p0, c p1) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 11]
        }
        new e0(this, p0, p1, 0);
        boolean var5 = this.a.post(new e0(this, p0, p1, 0));
        return;
    }
}
