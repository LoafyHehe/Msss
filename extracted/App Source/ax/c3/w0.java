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
        new a();
        new a().u = p0;
        new a().h = p1;
        new a().i = p2;
        new a().j = p3;
        new a().k = p4;
        new a().l = p5;
        new a().n = p7;
        new a().m = p6;
        new a().p = 1;
        new a().q = -9223372036854775807L;
        new a().o = p8;
        return;
    }

    public w0(v p0, f$a p1, q0$a p2, l p3, k p4, int p5, int p6, s p7, u p8, w0$a p9) {
        new w0(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    private v$h D() {
        v var1 = this.f();
        Object var2 = a.e(var1.b);
        return var2;
    }

    private void E() {
        v var1 = this.f();
        new e1(this.q, r2, this.r, 0, this.s, 0, var1);
        if (this.p == null || this.p == 0) {
            // jump to target [offset 8]
        }
        new w0$a(this, new e1(this.q, r2, this.r, 0, this.s, 0, var1));
        this.B(new w0$a(this, new e1(this.q, r2, this.r, 0, this.s, 0, var1)));
        return;
    }

    public void A(y p0) {
        this.t = p0;
        Looper var2 = Looper.myLooper();
        Object var3 = a.e(var2);
        a1 var4 = this.x();
        this.j.a(var3, var4);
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
        if (this.t == null || this.t == 0) {
            // jump to target [offset 5]
        }
        var1.l(this.t);
        v$h var6 = this.D();
        a1 var7 = this.x();
        q0 var8 = w0$b.h(this.i.q, var7);
        k$a var9 = this.s(p0);
        l0$a var10 = this.u(p0);
        long var11 = l0.c1(var6.i, r15);
        if (this.o == null || this.o == 0) {
            // jump to target [offset 15]
        }
        Object var15 = this.o.get();
        new v0(var6.a, var1, var8, this.j, var9, this.k, var10, this, p1, var6.e, this.l, this.m, this.n, var11, r15, var15);
        return new v0(var6.a, var1, var8, this.j, var9, this.k, var10, this, p1, var6.e, this.l, this.m, this.n, var11, r15, var15);
    }

    public void e(long p0, h0 p1, boolean p2) {
        if (r2 != null && r2 != 0) {
            // jump to target [offset 4]
        }
        boolean var4 = p1.h();
        if (this.p != null && this.p != 0) {
            // jump to target [offset 17]
        }
        if (r2 != null && r2 != 0) {
            // jump to target [offset 11]
        }
        if (this.r != var4) {
            // jump to target [offset 7]
        }
        if (this.s != p2) {
            // jump to target [offset 3]
        }
        return;
        this.q = this.q;
        this.r = var4;
        this.s = p2;
        this.p = 0;
        this.E();
        return;
    }

    public v f() {
        return this.u;
        throw this.u;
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
        throw p0;
    }
}
