// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.g1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.g3.b;
import ax.g3.k;
import ax.j2.i0;
import ax.j2.s;
import ax.j2.v;
import ax.mf.u;
import ax.o2.j;
import ax.o2.y;

@Deprecated
public final class g1 extends a {

    private final j h;
    private final f$a i;
    private final s j;
    private final long k;
    private final k l;
    private final boolean m;
    private final i0 n;
    private final v o;
    private final u p;
    private y q;

    private g1(String p0, v$k p1, f$a p2, long p3, k p4, boolean p5, Object p6, u p7) {
        super();
        this.i = p2;
        this.k = p3;
        this.l = p4;
        this.m = p5;
        v$c var1 = new v$c();
        v$c var2 = var1.f(Uri.EMPTY);
        String var3 = p1.a.toString();
        v$c var4 = var2.c(var3);
        x var5 = x.A(p1);
        v$c var6 = var4.d(var5);
        v$c var7 = var6.e(p6);
        v var8 = var7.a();
        this.o = var8;
        s$b var9 = new s$b();
        Object var10 = h.a(p1.b, "text/x-unknown");
        s$b var11 = var9.y0(var10);
        s$b var12 = var11.n0(p1.c);
        s$b var13 = var12.A0(p1.d);
        s$b var14 = var13.w0(p1.e);
        s$b var15 = var14.l0(p1.f);
        if (p1.g != null) {
        }
        s$b var16 = var15.j0(p1.g);
        s var17 = var16.P();
        this.j = var17;
        j$b var18 = new j$b();
        j$b var19 = var18.i(p1.a);
        j$b var20 = var19.b(1);
        j var21 = var20.a();
        this.h = var21;
        e1 var22 = new e1(p3, r2, true, false, null, null, var8);
        this.n = var22;
        this.p = p7;
        return;
    }

    public g1(String p0, v$k p1, f$a p2, long p3, k p4, boolean p5, Object p6, u p7, g1$a p8) {
        this(p0, p1, p2, p3, r5, p4, p5, p6, p7);
        return;
    }

    public void A(y p0) {
        this.q = p0;
        this.B(this.n);
        return;
    }

    public void C() {
        return;
    }

    public c0 b(d0$b p0, b p1, long p2) {
        l0$a var1 = this.u(p0);
        if (this.p != null) {
            Object var2 = this.p.get();
        } else {
            continue;
        }
        f1 var3 = new f1(this.h, this.i, this.q, this.j, this.k, r6, this.l, var1, this.m, var2);
        return var3;
    }

    public v f() {
        return this.o;
    }

    public void h() {
        return;
    }

    public void p(c0 p0) {
        p0.w();
        return;
    }
}
