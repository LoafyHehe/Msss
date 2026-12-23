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
        i0$c var2 = e0.a();
        this.f = var2;
        x var4 = new x();
        this.g = var4;
        j var6 = j.e();
        this.j = var6;
        this.o = z.a;
        this.p = var6;
        this.q = var6;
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
        this.d = p0;
        this.a = p1;
        Context var24 = p1.getContext();
        this.c = var24;
        RecyclerView$f var26 = p1.getAdapter();
        this.b = var26;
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
        this.i = p3;
        this.h = p2;
        this.e = p4;
        b$a var47 = new b$a(p1, p3);
        this.n = var47;
        return;
    }

    public i0 a() {
        e var1 = new e(this.d, this.h, this.f, this.e);
        Object var2 = Objects.requireNonNull(this.a);
        f0 var3 = new f0(this.a);
        h.a(this.b, var1, this.h, var3);
        n0$c var5 = n0.e(this.a);
        n0 var6 = new n0(var5);
        l var7 = new l();
        GestureDetector var8 = new GestureDetector(this.c, var7);
        m var9 = m.e(var1, this.f, this.a, var6, this.g);
        i var10 = new i();
        k var11 = new k(var8);
        i var12 = new i();
        g var13 = new g();
        f var14 = new f(var13);
        var12.e(1, var14);
        boolean var16 = this.a.D0.add(var10);
        boolean var17 = this.a.D0.add(var11);
        boolean var18 = this.a.D0.add(var12);
        b0 var19 = new b0();
        i0$b var20 = var19.d();
        var1.a(var20);
        RecyclerView$s var22 = var19.c();
        var10.e(0, var22);
        var19.a(var1);
        c0 var25 = this.g.a();
        var19.a(var25);
        var19.a(var9);
        var19.a(var11);
        var19.a(var10);
        var19.a(var12);
        var19.a(var13);
        var19.a(var14);
        if (this.l == null || this.l == 0) {
            // jump to target [offset 3]
        }
        i0$a$a var36 = new i0$a$a(this);
        this.l = var36;
        if (this.k == null || this.k == 0) {
            // jump to target [offset 3]
        }
        i0$a$b var41 = new i0$a$b(this);
        this.k = var41;
        if (this.m == null || this.m == 0) {
            // jump to target [offset 3]
        }
        i0$a$c var46 = new i0$a$c(this);
        this.m = var46;
        Object var48 = Objects.requireNonNull(var9);
        g0 var49 = new g0(var9);
        i0$a$d var50 = new i0$a$d(this);
        h0 var51 = new h0(var13);
        m0 var52 = new m0(var1, this.h, this.i, this.f, var49, this.l, this.k, this.j, var50, var51);
        if (0 >= this.i) {
            // jump to target [offset 13]
        }
        var7.a(this.p[0], var52);
        var10.e(this.p[0], var9);
        s var58 = new s(var1, this.h, this.i, this.m, this.k, this.j);
        if (0 >= this.i) {
            // jump to target [offset 10]
        }
        var7.a(this.q[0], var58);
        boolean var63 = this.h.c(0);
        if (var63 == null || var63 == 0) {
            // jump to target [offset 38]
        }
        boolean var67 = this.f.a();
        if (var67 == null || var67 == 0) {
            // jump to target [offset 30]
        }
        c var71 = c.e(this.a, var6, this.o, this.h, var1, this.f, this.n, this.j, this.g);
        var19.a(var71);
        y var73 = new y(this.i, this.l, 0);
        var10.e(3, var73);
        return var1;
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
