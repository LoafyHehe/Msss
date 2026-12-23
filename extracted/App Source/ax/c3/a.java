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
        new Object();
        new ArrayList(1);
        new Object().a = new ArrayList(1);
        new HashSet(1);
        new Object().b = new HashSet(1);
        new l0$a();
        new Object().c = new l0$a();
        new k$a();
        new Object().d = new k$a();
        return;
    }

    public abstract void A(y p0);

    public final void B(i0 p0) {
        this.f = p0;
        int var2 = this.a.size();
        if (0 >= var2) {
            // jump to target [offset 14]
        }
        Object var6 = this.a.get(0);
        var6.a(this, p0);
        return;
    }

    public abstract void C();

    public final void a(d0$c p0) {
        boolean var1 = this.b.isEmpty();
        boolean var2 = this.b.remove(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 13]
        }
        boolean var6 = this.b.isEmpty();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        this.v();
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
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        this.w();
        return;
    }

    public final void j(Handler p0, k p1) {
        Object var1 = a.e(p0);
        Object var2 = a.e(p1);
        this.d.g(p0, p1);
        return;
    }

    public boolean k() {
        return 1;
    }

    public final void l(d0$c p0, y p1, a1 p2) {
        Looper var1 = Looper.myLooper();
        if (this.e == null || this.e == 0) {
            // jump to target [offset 7]
        }
        if (this.e != var1) {
            // jump to target [offset 3]
        }
        a.a(1);
        this.g = p2;
        boolean var10 = this.a.add(p0);
        if (this.e != null && this.e != 0) {
            // jump to target [offset 13]
        }
        this.e = var1;
        boolean var15 = this.b.add(p0);
        this.A(p1);
        return;
        if (this.b == null || this.b == 0) {
            // jump to target [offset 8]
        }
        this.i(p0);
        p0.a(this, this.b);
        return;
    }

    public final void m(d0$c p0) {
        boolean var1 = this.a.remove(p0);
        boolean var2 = this.a.isEmpty();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 18]
        }
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.b.clear();
        this.C();
        return;
        this.a(this.b);
        return;
    }

    public i0 n() {
        return 0;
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
        return var1;
    }

    public final void z(d0$c p0, y p1) {
        this.l(p0, p1, a1.d);
        return;
    }
}
