// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.w0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.g3.b;
import ax.g3.k;
import ax.j2.s;
import ax.j2.v;
import ax.k3.h0;
import ax.mf.u;
import ax.o2.y;
import ax.v2.l;

public final class w0 extends a implements v0$c {

    private final f$a h;
    private final q0$a i;
    private final l j;
    private final k k;
    private final int l;
    private final int m;
    private final s n;
    private final u o;
    private boolean p;
    private long q;
    private boolean r;
    private boolean s;
    private y t;
    private v u;

    private w0(v p0, f$a p1, q0$a p2, l p3, k p4, int p5, int p6, s p7, u p8) {
        super();
        this.u = p0;
        this.h = p1;
        this.i = p2;
        this.j = p3;
        this.k = p4;
        this.l = p5;
        this.n = p7;
        this.m = p6;
        this.p = true;
        this.q = -9223372036854775807L;
        this.o = p8;
        return;
    }

    public w0(v p0, f$a p1, q0$a p2, l p3, k p4, int p5, int p6, s p7, u p8, w0$a p9) {
        this(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    private v$h D() {
        v var1 = this.f();
        Object var2 = a.e(var1.b);
        return var2;
    }

    private void E() {
        v var1 = this.f();
        e1 var2 = new e1(this.q, this.r, false, this.s, null, var1);
        if (this.p) {
            w0$a var3 = new w0$a(this, var2);
        }
        this.B(var3);
        return;
    }

    public void A(y p0) {
        this.t = p0;
        Looper var1 = Looper.myLooper();
        Object var2 = a.e(var1);
        a1 var3 = this.x();
        this.j.a(var2, var3);
        this.j.l();
        this.E();
        return;
    }

    public void C() {
        this.j.c();
        return;
    }

    public c0 b(d0$b p0, b p1, long p2) {
        f var1 = this.h.a();
        if (this.t != null) {
            var1.l(this.t);
        }
        v$h var2 = this.D();
        a1 var3 = this.x();
        q0 var4 = w0$b.h(this.i.q, var3);
        k$a var5 = this.s(p0);
        l0$a var6 = this.u(p0);
        long var7 = l0.c1(var2.i);
        if (this.o != null) {
            Object var8 = this.o.get();
        } else {
            continue;
        }
        v0 var9 = new v0(var2.a, var1, var4, this.j, var5, this.k, var6, this, p1, var2.e, this.l, this.m, this.n, var7, var8);
        return var9;
    }

    public void e(long p0, h0 p1, boolean p2) {
        if (Long.compare(p0, -9223372036854775807L) == 0) {
        }
        boolean var1 = p1.h();
        if (!this.p) {
            if (Long.compare(this.q, this.q) == 0) {
                if (this.r == var1) {
                    if (this.s == p2) {
                        return;
                    }
                }
            }
        }
        this.q = this.q;
        this.r = var1;
        this.s = p2;
        this.p = false;
        this.E();
        return;
    }

    public v f() {
        return this.u;
        throw var1;
    }

    public void h() {
        return;
    }

    public void p(c0 p0) {
        p0.i0();
        return;
    }

    public void q(v p0) {
        this.u = p0;
        return;
        throw var1;
    }
}
