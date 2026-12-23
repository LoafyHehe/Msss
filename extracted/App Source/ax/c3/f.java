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
        super(var1);
        long var2 = f$b.b(p0);
        this.m = var2;
        long var3 = f$b.c(p0);
        this.n = var3;
        boolean var4 = f$b.d(p0);
        this.o = var4;
        boolean var5 = f$b.e(p0);
        this.p = var5;
        boolean var6 = f$b.f(p0);
        this.q = var6;
        boolean var7 = f$b.g(p0);
        this.r = var7;
        ArrayList var8 = new ArrayList();
        this.s = var8;
        i0$c var9 = new i0$c();
        this.t = var9;
        return;
    }

    public f(f$b p0, f$a p1) {
        this(p0);
        return;
    }

    private void U(i0 p0) {
        i0$c var1 = p0.n(0, this.t);
        long var2 = this.t.e();
        if (this.u != null) {
            boolean var3 = this.s.isEmpty();
            if (!var3) {
                if (this.p) {
                } else {
                    if (!this.p) {
                    } else {
                    }
                }
            }
        }
        if (this.q) {
            long var4 = this.t.c();
        }
        this.w = (var2 + (this.m + var4));
        if (this.t == null) {
        } else {
        }
        this.x = (var2 + (this.n + var4));
        int var5 = this.s.size();
        if (0 < var5) {
            Object var6 = this.s.get(0);
            var6.x(this.w, (var2 + (this.n + var4)), this.x, r13);
            continue;
        }
        continue;
        f$c var7 = new f$c(p0, (this.w - var2), r5, (this.x - var2), r7, this.r);
        this.u = var7;
        this.B(var7);
        return;
        this.v = var8;
        int var9 = this.s.size();
        if (0 < var9) {
            Object var10 = this.s.get(0);
            var10.u(this.v);
            continue;
        }
        return;
    }

    public void C() {
        super.C();
        this.v = null;
        this.u = null;
        return;
    }

    public void Q(i0 p0) {
        if (this.v != null) {
            return;
        }
        this.U(p0);
        return;
    }

    public c0 b(d0$b p0, b p1, long p2) {
        c0 var1 = this.k.b(p0, p1, p2, r11);
        e var2 = new e(var1, this.o, this.w, r4, this.x, r6);
        boolean var3 = this.s.add(var2);
        return var2;
    }

    public void h() {
        if (this.v == null) {
            super.h();
            return;
        }
        throw this.v;
    }

    public void p(c0 p0) {
        boolean var1 = this.s.remove(p0);
        a.g(var1);
        this.k.p(p0.q);
        boolean var2 = this.s.isEmpty();
        if (var2) {
            if (!this.p) {
                Object var3 = a.e(this.u);
                this.U(var3.e);
            }
        }
        return;
    }
}
