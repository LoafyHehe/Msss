// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.i0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;

public final class i0$a {

    final RecyclerView a;
    private final RecyclerView$f b;
    private final Context c;
    private final String d;
    private final j0 e;
    i0$c f;
    private x g;
    private p h;
    private o i;
    private j j;
    private w k;
    private v l;
    private u m;
    private b n;
    private int o;
    private int[] p;
    private int[] q;

    public i0$a(String p0, RecyclerView p1, p p2, o p3, j0 p4) {
        new Object();
        i0$c var2 = e0.a();
        new Object().f = var2;
        new x();
        new Object().g = new x();
        j var6 = j.e();
        new Object().j = var6;
        new Object().o = z.a;
        new Object().p = var6;
        new Object().q = var6;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        String var15 = p0.trim();
        boolean var16 = var15.isEmpty();
        t0.b(var16);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        new Object().d = p0;
        new Object().a = p1;
        Context var24 = p1.getContext();
        new Object().c = var24;
        RecyclerView$f var26 = p1.getAdapter();
        new Object().b = var26;
        if (var26 == null || var26 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 3]
        }
        t0.b(0);
        new Object().i = p3;
        new Object().h = p2;
        new Object().e = p4;
        new b$a(p1, p3);
        new Object().n = new b$a(p1, p3);
        return;
    }

    public i0 a() {
        new e(this.d, this.h, this.f, this.e);
        Object var2 = Objects.requireNonNull(this.a);
        new f0(this.a);
        h.a(this.b, new e(this.d, this.h, this.f, this.e), this.h, new f0(this.a));
        n0$c var5 = n0.e(this.a);
        new n0(var5);
        new l();
        new GestureDetector(this.c, new l());
        m var9 = m.e(new e(this.d, this.h, this.f, this.e), this.f, this.a, new n0(var5), this.g);
        new i();
        new k(new GestureDetector(this.c, new l()));
        new i();
        new g();
        new f(new g());
        new i().e(1, new f(new g()));
        boolean var16 = this.a.D0.add(new i());
        boolean var17 = this.a.D0.add(new k(new GestureDetector(this.c, new l())));
        boolean var18 = this.a.D0.add(new i());
        new b0();
        i0$b var20 = new b0().d();
        new e(this.d, this.h, this.f, this.e).a(var20);
        RecyclerView$s var22 = new b0().c();
        new i().e(0, var22);
        new b0().a(new e(this.d, this.h, this.f, this.e));
        c0 var25 = this.g.a();
        new b0().a(var25);
        new b0().a(var9);
        new b0().a(new k(new GestureDetector(this.c, new l())));
        new b0().a(new i());
        new b0().a(new i());
        new b0().a(new g());
        new b0().a(new f(new g()));
        if (this.l == null || this.l == 0) {
            // jump to target [offset 3]
        }
        new i0$a$a(this);
        this.l = new i0$a$a(this);
        if (this.k == null || this.k == 0) {
            // jump to target [offset 3]
        }
        new i0$a$b(this);
        this.k = new i0$a$b(this);
        if (this.m == null || this.m == 0) {
            // jump to target [offset 3]
        }
        new i0$a$c(this);
        this.m = new i0$a$c(this);
        Object var48 = Objects.requireNonNull(var9);
        new g0(var9);
        new i0$a$d(this);
        new h0(new g());
        new m0(new e(this.d, this.h, this.f, this.e), this.h, this.i, this.f, new g0(var9), this.l, this.k, this.j, new i0$a$d(this), new h0(new g()));
        if (0 >= this.i) {
            // jump to target [offset 13]
        }
        new l().a(this.p[idx], new m0(new e(this.d, this.h, this.f, this.e), this.h, this.i, this.f, new g0(var9), this.l, this.k, this.j, new i0$a$d(this), new h0(new g())));
        new i().e(this.p[idx], var9);
        new s(new e(this.d, this.h, this.f, this.e), this.h, this.i, this.m, this.k, this.j);
        if (0 >= this.i) {
            // jump to target [offset 10]
        }
        new l().a(this.q[idx], new s(new e(this.d, this.h, this.f, this.e), this.h, this.i, this.m, this.k, this.j));
        boolean var63 = this.h.c(0);
        if (var63 == null || var63 == 0) {
            // jump to target [offset 38]
        }
        boolean var67 = this.f.a();
        if (var67 == null || var67 == 0) {
            // jump to target [offset 30]
        }
        c var71 = c.e(this.a, new n0(var5), this.o, this.h, new e(this.d, this.h, this.f, this.e), this.f, this.n, this.j, this.g);
        new b0().a(var71);
        new y(this.i, this.l, 0);
        new i().e(3, new y(this.i, this.l, 0));
        return new e(this.d, this.h, this.f, this.e);
    }

    public i0$a b(i0$c p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        this.f = p0;
        return this;
    }
}
