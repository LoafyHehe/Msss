// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import android.os.Handler;
import android.os.Looper;
import ax.j2.i0;
import ax.j2.v;
import ax.o2.y;
import ax.t2.a1;
import ax.v2.k;
import java.util.ArrayList;
import java.util.HashSet;

public abstract class a implements d0 {

    private final ArrayList a;
    private final HashSet b;
    private final l0$a c;
    private final k$a d;
    private Looper e;
    private i0 f;
    private a1 g;

    public a() {
        super();
        ArrayList var1 = new ArrayList(1);
        this.a = var1;
        HashSet var2 = new HashSet(1);
        this.b = var2;
        l0$a var3 = new l0$a();
        this.c = var3;
        k$a var4 = new k$a();
        this.d = var4;
        return;
    }

    public abstract void A(y p0);

    public final void B(i0 p0) {
        this.f = p0;
        int var1 = this.a.size();
        if (0 < var1) {
            Object var2 = this.a.get(0);
            var2.a(this, p0);
            continue;
        }
        return;
    }

    public abstract void C();

    public final void a(d0$c p0) {
        boolean var1 = this.b.isEmpty();
        boolean var2 = this.b.remove(p0);
        if (!var1) {
            boolean var3 = this.b.isEmpty();
            if (var3) {
                this.v();
            }
        }
        return;
    }

    public final void c(k p0) {
        this.d.t(p0);
        return;
    }

    public final void d(Handler p0, l0 p1) {
        Object var1 = a.e(p0);
        Object var2 = a.e(p1);
        this.c.h(p0, p1);
        return;
    }

    public final void g(l0 p0) {
        this.c.E(p0);
        return;
    }

    public final void i(d0$c p0) {
        Object var1 = a.e(this.e);
        boolean var2 = this.b.isEmpty();
        boolean var3 = this.b.add(p0);
        if (var2) {
            this.w();
        }
        return;
    }

    public final void j(Handler p0, k p1) {
        Object var1 = a.e(p0);
        Object var2 = a.e(p1);
        this.d.g(p0, p1);
        return;
    }

    public boolean k() {
        return true;
    }

    public final void l(d0$c p0, y p1, a1 p2) {
        Looper var1 = Looper.myLooper();
        if (this.e != null) {
            if (this.e == var1) {
            } else {
            }
        }
        a.a(true);
        this.g = p2;
        boolean var2 = this.a.add(p0);
        if (this.e == null) {
            this.e = var1;
            boolean var3 = this.b.add(p0);
            this.A(p1);
            return;
        }
        if (this.f != null) {
            this.i(p0);
            p0.a(this, this.f);
        }
        return;
    }

    public final void m(d0$c p0) {
        boolean var1 = this.a.remove(p0);
        boolean var2 = this.a.isEmpty();
        if (var2) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.b.clear();
            this.C();
            return;
        }
        this.a(p0);
        return;
    }

    public i0 n() {
        return null;
    }

    public void q(v p0) {
        return;
    }

    public final k$a r(int p0, d0$b p1) {
        k$a var1 = this.d.u(p0, p1);
        return var1;
    }

    public final k$a s(d0$b p0) {
        k$a var1 = this.d.u(0, p0);
        return var1;
    }

    public final l0$a t(int p0, d0$b p1) {
        l0$a var1 = this.c.H(p0, p1);
        return var1;
    }

    public final l0$a u(d0$b p0) {
        l0$a var1 = this.c.H(0, p0);
        return var1;
    }

    public void v() {
        return;
    }

    public void w() {
        return;
    }

    public final a1 x() {
        Object var1 = a.i(this.g);
        return var1;
    }

    public final boolean y() {
        boolean var1 = this.b.isEmpty();
        return (var1 ^ var1);
    }

    public final void z(d0$c p0, y p1) {
        this.l(p0, p1, a1.d);
        return;
    }
}
