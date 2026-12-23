// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import ax.g3.b;
import ax.j2.i0;
import java.util.ArrayList;

public final class f extends p1 {

    private final long m;
    private final long n;
    private final boolean o;
    private final boolean p;
    private final boolean q;
    private final boolean r;
    private final ArrayList s;
    private final i0$c t;
    private f$c u;
    private f$d v;
    private long w;
    private long x;

    private f(f$b p0) {
        d0 var1 = f$b.a(p0);
        new p1(var1);
        long var3 = f$b.b(p0);
        new p1(var1).m = var3;
        long var5 = f$b.c(p0);
        new p1(var1).n = var5;
        boolean var7 = f$b.d(p0);
        new p1(var1).o = var7;
        boolean var9 = f$b.e(p0);
        new p1(var1).p = var9;
        boolean var11 = f$b.f(p0);
        new p1(var1).q = var11;
        boolean var13 = f$b.g(p0);
        new p1(var1).r = var13;
        new ArrayList();
        new p1(var1).s = new ArrayList();
        new i0$c();
        new p1(var1).t = new i0$c();
        return;
    }

    public f(f$b p0, f$a p1) {
        new f(p0);
        return;
    }

    private void U(i0 p0) {
        i0$c var1 = p0.n(0, this.t);
        long var2 = this.t.e();
        if (this.u == null || this.u == 0) {
            // jump to target [offset 30]
        }
        boolean var6 = this.s.isEmpty();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 22]
        }
        if (this.p == null || this.p == 0) {
            // jump to target [offset 3]
        }
        if (this.p != null && this.p != 0) {
            // jump to target [offset 3]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 10]
        }
        long var19 = this.t.c();
        this.w = var19;
        if (this.t != null && this.t != 0) {
            // jump to target [offset 3]
        }
        this.x = this.x;
        int var25 = this.s.size();
        if (0 >= var25) {
            // jump to target [offset 20]
        }
        Object var29 = this.s.get(0);
        var29.x(this.w, this.x, this.x, r13);
        new f$c(p0, var29, this.w, this.n, r7, this.r);
        this.u = new f$c(p0, var29, this.w, this.n, r7, this.r);
        this.B(new f$c(p0, var29, this.w, this.n, r7, this.r));
        return;
        this.v = var25;
        int var36 = this.s.size();
        if (0 >= var36) {
            // jump to target [offset 18]
        }
        Object var40 = this.s.get(0);
        var40.u(this.v);
        return;
    }

    public void C() {
        super.C();
        this.v = 0;
        this.u = 0;
        return;
    }

    public void Q(i0 p0) {
        if (this.v == null || this.v == 0) {
            // jump to target [offset 3]
        }
        return;
        this.U(p0);
        return;
    }

    public c0 b(d0$b p0, b p1, long p2) {
        c0 var1 = this.k.b(p0, p1, p2, r11);
        new e(var1, this.o, this.w, r4, this.x, r6);
        boolean var3 = this.s.add(new e(var1, this.o, this.w, r4, this.x, r6));
        return new e(var1, this.o, this.w, r4, this.x, r6);
    }

    public void h() {
        if (this.v != null && this.v != 0) {
            // jump to target [offset 6]
        }
        super.h();
        return;
        throw this.v;
    }

    public void p(c0 p0) {
        boolean var1 = this.s.remove(p0);
        a.g(var1);
        this.k.p(p0.q);
        boolean var4 = this.s.isEmpty();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 19]
        }
        if (this.p != null && this.p != 0) {
            // jump to target [offset 15]
        }
        Object var11 = a.e(this.u);
        this.U(var11.e);
        return;
    }
}
