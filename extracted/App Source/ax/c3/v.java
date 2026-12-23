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
        super();
        this.j = p0;
        this.i = p1;
        this.h = p2;
        return;
    }

    public v(v p0, long p1, t p2, v$a p3) {
        this(p0, p1, r3, p2);
        return;
    }

    public void A(y p0) {
        v var1 = this.f();
        e1 var2 = new e1(this.i, r2, true, false, null, null, var1);
        this.B(var2);
        return;
    }

    public void C() {
        return;
    }

    public c0 b(d0$b p0, b p1, long p2) {
        v var1 = this.f();
        Object var2 = a.e(var1.b);
        Object var3 = a.f(var1.b.b, "Externally loaded mediaItems require a MIME type.");
        u var4 = new u(var1.b.a, var1.b.b, this.h);
        return var4;
    }

    public v f() {
        return this.j;
        throw var1;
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
        throw var1;
    }
}
