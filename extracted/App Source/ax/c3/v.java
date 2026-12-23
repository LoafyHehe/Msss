// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.g3.b;
import ax.j2.v;
import ax.o2.y;

public final class v extends a {

    private final t h;
    private final long i;
    private v j;

    private v(v p0, long p1, t p2) {
        new a();
        new a().j = p0;
        new a().i = p1;
        new a().h = p2;
        return;
    }

    public v(v p0, long p1, t p2, v$a p3) {
        new v(p0, p1, r3, p2);
        return;
    }

    public void A(y p0) {
        v var1 = this.f();
        new e1(this.i, r2, 1, 0, 0, 0, var1);
        this.B(new e1(this.i, r2, 1, 0, 0, 0, var1));
        return;
    }

    public void C() {
        return;
    }

    public c0 b(d0$b p0, b p1, long p2) {
        v var1 = this.f();
        Object var2 = a.e(var1.b);
        Object var3 = a.f(var1.b.b, "Externally loaded mediaItems require a MIME type.");
        new u(var1.b.a, var1.b.b, this.h);
        return new u(var1.b.a, var1.b.b, this.h);
    }

    public v f() {
        return this.j;
        throw this.j;
    }

    public void h() {
        return;
    }

    public void p(c0 p0) {
        p0.o();
        return;
    }

    public void q(v p0) {
        this.j = p0;
        return;
        throw p0;
    }
}
