// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fd.c0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fd;

import java.util.concurrent.Executor;

public final class c0 extends i {

    public final Object a;
    public final z b;
    public boolean c;
    public boolean d;
    public Object e;
    public Exception f;

    public c0() {
        new i();
        new Object();
        new i().a = new Object();
        new z();
        new i().b = new z();
        return;
    }

    public final void a(Executor p0, c p1) {
        new r(p0, p1);
        this.b.a(new r(p0, p1));
        this.s();
        return;
    }

    public final void b(d p0) {
        new s(k.a, p0);
        this.b.a(new s(k.a, p0));
        this.s();
        return;
    }

    public final void c(Executor p0, d p1) {
        new s(p0, p1);
        this.b.a(new s(p0, p1));
        this.s();
        return;
    }

    public final c0 d(Executor p0, e p1) {
        new u(p0, p1);
        this.b.a(new u(p0, p1));
        this.s();
        return this;
    }

    public final c0 e(Executor p0, f p1) {
        new v(p0, p1);
        this.b.a(new v(p0, p1));
        this.s();
        return this;
    }

    public final i f(Executor p0, a p1) {
        new c0();
        new p(p0, p1, new c0());
        this.b.a(new p(p0, p1, new c0()));
        this.s();
        return new c0();
    }

    public final i g(Executor p0, a p1) {
        new c0();
        new q(p0, p1, new c0());
        this.b.a(new q(p0, p1, new c0()));
        this.s();
        return new c0();
    }

    public final Exception h() {
        return this.f;
        throw this.f;
    }

    public final Object i() {
        k.i("Task is not yet complete", this.c);
        if (this.d != null && this.d != 0) {
            // jump to target [offset 18]
        }
        if (this.f != null && this.f != 0) {
            // jump to target [offset 8]
        }
        return this.e;
        new RuntimeException(this.e);
        throw new RuntimeException(this.e);
        new CancellationException("Task is already canceled.");
        throw new CancellationException("Task is already canceled.");
        throw new CancellationException("Task is already canceled.");
    }

    public final boolean j() {
        return this.d;
    }

    public final boolean k() {
        return this.c;
        throw this.c;
    }

    public final boolean l() {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 14]
        }
        if (this.d != null && this.d != 0) {
            // jump to target [offset 10]
        }
        if (this.f != null && this.f != 0) {
            // jump to target [offset 6]
        }
        return 1;
        throw this.f;
    }

    public final i m(Executor p0, h p1) {
        new c0();
        new x(p0, p1, new c0());
        this.b.a(new x(p0, p1, new c0()));
        this.s();
        return new c0();
    }

    public final void n(Exception p0) {
        k.h(p0, "Exception must not be null");
        this.r();
        this.c = 1;
        this.f = p0;
        this.b.b(this);
        return;
        throw this.b;
    }

    public final void o(Object p0) {
        this.r();
        this.c = 1;
        this.e = p0;
        this.b.b(this);
        return;
        throw this.b;
    }

    public final void p() {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 6]
        }
        return;
        this.c = 1;
        this.d = 1;
        this.b.b(this);
        return;
        throw 1;
    }

    public final boolean q(Object p0) {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 7]
        }
        return 0;
        this.c = 1;
        this.e = 0;
        this.b.b(this);
        return 1;
        throw this.b;
    }

    public final void r() {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 67]
        }
        boolean var4 = this.k();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 53]
        }
        Exception var8 = this.h();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 33]
        }
        boolean var12 = this.l();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 12]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 5]
        }
        Object var19 = this.i();
        String var20 = String.valueOf(var19);
        String var21 = "result ".concat(var20);
        String var22 = "Complete with: ".concat("failure");
        new IllegalStateException(var22, var8);
        new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        return;
    }

    public final void s() {
        if (this.c != null && this.c != 0) {
            // jump to target [offset 6]
        }
        return;
        this.b.b(this);
        return;
        throw this.c;
    }
}
