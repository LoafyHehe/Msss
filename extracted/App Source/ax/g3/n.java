// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g3.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g3;

import android.net.Uri;
import ax.o2.f;
import ax.o2.j;
import ax.o2.x;
import java.util.Map;

public final class n implements m$e {

    public final long a;
    public final j b;
    public final int c;
    private final x d;
    private final n$a e;
    private Object f;

    public n(f p0, j p1, int p2, n$a p3) {
        new Object();
        new x(p0);
        new Object().d = new x(p0);
        new Object().b = p1;
        new Object().c = p2;
        new Object().e = p3;
        long var7 = y.a();
        new Object().a = var7;
        return;
    }

    public long a() {
        long var1 = this.d.o();
        return var1;
    }

    public final void b() {
        this.d.r();
        new h(this.d, this.b);
        new h(this.d, this.b).b();
        Uri var4 = this.d.getUri();
        Object var5 = a.e(var4);
        Object var6 = this.e.a(var5, new h(this.d, this.b));
        this.f = var6;
        l0.n(new h(this.d, this.b));
        return;
        l0.n(new h(this.d, this.b));
        throw var6;
    }

    public final void c() {
        return;
    }

    public Map d() {
        Map var1 = this.d.q();
        return var1;
    }

    public final Object e() {
        return this.f;
    }

    public Uri f() {
        Uri var1 = this.d.p();
        return var1;
    }
}
