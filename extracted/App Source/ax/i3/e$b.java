// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.e$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import ax.j2.s;
import ax.j2.s0;

final class e$b implements z$a {

    private s a;
    final e b;

    private e$b(e p0) {
        this.b = p0;
        new Object();
        return;
    }

    public e$b(e p0, e$a p1) {
        new e$b(p0);
        return;
    }

    public static void d(e$b p0) {
        p0.i();
        return;
    }

    public static void e(e$b p0) {
        p0.g();
        return;
    }

    public static void f(e$b p0, s0 p1) {
        p0.h(p1);
        return;
    }

    private void g() {
        g0$a var1 = e.F(this.b);
        var1.e();
        return;
    }

    private void h(s0 p0) {
        g0$a var1 = e.F(this.b);
        var1.a(p0);
        return;
    }

    private void i() {
        g0$a var1 = e.F(this.b);
        var1.d();
        return;
    }

    public void a(s0 p0) {
        new s$b();
        s$b var2 = new s$b().F0(p0.a);
        s$b var3 = var2.h0(p0.b);
        s$b var4 = var3.y0("video/raw");
        s var5 = var4.P();
        this.a = var5;
        Executor var7 = e.B(this.b);
        new h(this, p0);
        var7.execute(new h(this, p0));
        return;
    }

    public void b() {
        Executor var1 = e.B(this.b);
        new g(this);
        var1.execute(new g(this));
        Queue var4 = e.E(this.b);
        Object var5 = var4.remove();
        var5.b();
        return;
    }

    public void c(long p0, long p1, boolean p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 24]
        }
        Surface var4 = e.C(this.b);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 16]
        }
        Executor var8 = e.B(this.b);
        new f(this);
        var8.execute(new f(this));
        if (this.a != null && this.a != 0) {
            // jump to target [offset 11]
        }
        new s$b();
        s var15 = new s$b().P();
        v var16 = e.D(this.b);
        var16.i(p1, r2, p0, r4, var15, 0);
        Queue var18 = e.E(this.b);
        Object var19 = var18.remove();
        var19.a(p0, r4);
        return;
    }
}
