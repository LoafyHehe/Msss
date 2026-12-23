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
        super();
        i0$c var1 = e0.a();
        this.f = var1;
        x var2 = new x();
        this.g = var2;
        j var3 = j.e();
        this.j = var3;
        this.o = z.a;
        this.p = var3;
        this.q = var3;
        if (p0 != null) {
        } else {
        }
        t0.b(false);
        String var4 = p0.trim();
        boolean var5 = var4.isEmpty();
        t0.b((var5 ^ 1));
        if (p1 != null) {
        } else {
        }
        t0.b(false);
        this.d = p0;
        this.a = p1;
        Context var6 = p1.getContext();
        this.c = var6;
        RecyclerView$f var7 = p1.getAdapter();
        this.b = var7;
        if (var7 != null) {
        } else {
        }
        t0.b(false);
        if (p2 != null) {
        } else {
        }
        t0.b(false);
        if (p3 != null) {
        } else {
        }
        t0.b(false);
        if (p4 != null) {
        } else {
        }
        t0.b(false);
        this.i = p3;
        this.h = p2;
        this.e = p4;
        b$a var8 = new b$a(p1, p3);
        this.n = var8;
        return;
    }

    public i0 a() {
        e var1 = new e(this.d, this.h, this.f, this.e);
        Object var2 = Objects.requireNonNull(this.a);
        f0 var3 = new f0(this.a);
        h.a(this.b, var1, this.h, var3);
        n0$c var4 = n0.e(this.a);
        n0 var5 = new n0(var4);
        l var6 = new l();
        GestureDetector var7 = new GestureDetector(this.c, var6);
        m var8 = m.e(var1, this.f, this.a, var5, this.g);
        i var9 = new i();
        k var10 = new k(var7);
        i var11 = new i();
        g var12 = new g();
        f var13 = new f(var12);
        var11.e(1, var13);
        boolean var14 = this.a.D0.add(var9);
        boolean var15 = this.a.D0.add(var10);
        boolean var16 = this.a.D0.add(var11);
        b0 var17 = new b0();
        i0$b var18 = var17.d();
        var1.a(var18);
        RecyclerView$s var19 = var17.c();
        var9.e(0, var19);
        var17.a(var1);
        c0 var20 = this.g.a();
        var17.a(var20);
        var17.a(var8);
        var17.a(var10);
        var17.a(var9);
        var17.a(var11);
        var17.a(var12);
        var17.a(var13);
        if (this.l != null) {
        } else {
            i0$a$a var21 = new i0$a$a(this);
        }
        this.l = var21;
        if (this.k != null) {
        } else {
            i0$a$b var22 = new i0$a$b(this);
        }
        this.k = var22;
        if (this.m != null) {
        } else {
            i0$a$c var23 = new i0$a$c(this);
        }
        this.m = var23;
        Object var24 = Objects.requireNonNull(var8);
        g0 var25 = new g0(var8);
        i0$a$d var26 = new i0$a$d(this);
        h0 var27 = new h0(var12);
        m0 var28 = new m0(var1, this.h, this.i, this.f, var25, this.l, this.k, this.j, var26, var27);
        if (0 < this.p.length) {
            var6.a(this.p[0], var28);
            var9.e(this.p[0], var8);
            continue;
        }
        s var29 = new s(var1, this.h, this.i, this.m, this.k, this.j);
        if (0 < this.q.length) {
            var6.a(this.q[0], var29);
            continue;
        }
        boolean var30 = this.h.c(0);
        if (var30) {
            boolean var31 = this.f.a();
            if (var31) {
                c var32 = c.e(this.a, var5, this.o, this.h, var1, this.f, this.n, this.j, this.g);
                var17.a(var32);
            } else {
            }
        }
        y var33 = new y(this.i, this.l, null);
        var9.e(3, var33);
        return var1;
    }

    public i0$a b(i0$c p0) {
        if (p0 != null) {
        } else {
        }
        t0.b(false);
        this.f = p0;
        return this;
    }
}
