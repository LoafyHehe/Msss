// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.w0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.g3.k;
import ax.j2.s;
import ax.j2.v;
import ax.k3.r;
import ax.mf.u;
import ax.t2.a1;
import ax.v2.m;

public final class w0$b implements m0 {

    private final f$a a;
    private q0$a b;
    private m c;
    private k d;
    private int e;
    private u f;
    private int g;
    private s h;

    public w0$b(f$a p0) {
        k var1 = new k();
        this(p0, var1);
        return;
    }

    public w0$b(f$a p0, q0$a p1) {
        i var1 = new i();
        j var2 = new j();
        this(p0, p1, var1, var2, 1048576);
        return;
    }

    public w0$b(f$a p0, q0$a p1, m p2, k p3, int p4) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        return;
    }

    public w0$b(f$a p0, r p1) {
        x0 var1 = new x0(p1);
        this(p0, var1);
        return;
    }

    public static q0 h(r p0, a1 p1) {
        q0 var1 = w0$b.k(p0, p1);
        return var1;
    }

    private static q0 k(r p0, a1 p1) {
        d var1 = new d(p0);
        return var1;
    }

    public final d0$a a(q$a p0) {
        return this;
    }

    public final d0$a b(int p0) {
        return this;
    }

    public final d0$a c(boolean p0) {
        return this;
    }

    public d0 d(v p0) {
        w0 var1 = this.i(p0);
        return var1;
    }

    public final d0$a e(e$a p0) {
        return this;
    }

    public d0$a f(m p0) {
        w0$b var1 = this.l(p0);
        return var1;
    }

    public d0$a g(k p0) {
        w0$b var1 = this.m(p0);
        return var1;
    }

    public w0 i(v p0) {
        Object var1 = a.e(p0.b);
        l var2 = this.c.a(p0);
        w0 var3 = new w0(p0, this.a, this.b, var2, this.d, this.e, this.g, this.h, this.f, null);
        return var3;
    }

    public w0$b j(int p0, s p1) {
        this.g = p0;
        Object var1 = a.e(p1);
        this.h = var1;
        return this;
    }

    public w0$b l(m p0) {
        Object var1 = a.f(p0, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order ");
        this.c = var1;
        return this;
    }

    public w0$b m(k p0) {
        Object var1 = a.f(p0, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to r");
        this.d = var1;
        return this;
    }
}
