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
        v$c var6 = new v$c();
        v$c var7 = var6.f(Uri.EMPTY);
        String var8 = p1.a.toString();
        v$c var9 = var7.c(var8);
        x var10 = x.A(p1);
        v$c var11 = var9.d(var10);
        v$c var12 = var11.e(p6);
        v var13 = var12.a();
        this.o = var13;
        s$b var15 = new s$b();
        Object var16 = h.a(p1.b, "text/x-unknown");
        s$b var17 = var15.y0(var16);
        s$b var18 = var17.n0(p1.c);
        s$b var19 = var18.A0(p1.d);
        s$b var20 = var19.w0(p1.e);
        s$b var21 = var20.l0(p1.f);
        if (p1.g == null || p1.g == 0) {
            // jump to target [offset 3]
        }
        s$b var25 = var21.j0(p1.g);
        s var26 = var25.P();
        this.j = var26;
        j$b var28 = new j$b();
        j$b var29 = var28.i(p1.a);
        j$b var30 = var29.b(1);
        j var31 = var30.a();
        this.h = var31;
        e1 var33 = new e1(p3, r2, 1, 0, 0, 0, var13);
        this.n = var33;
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
        if (this.p == null || this.p == 0) {
            // jump to target [offset 10]
        }
        Object var5 = this.p.get();
        f1 var6 = new f1(this.h, this.i, this.q, this.j, this.k, r6, this.l, var1, this.m, var5);
        return var6;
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
