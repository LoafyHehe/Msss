// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.f1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import androidx.media3.exoplayer.d1;
import ax.f3.p;
import ax.g3.k;
import ax.g3.m;
import ax.h3.d;
import ax.j2.s;
import ax.o2.j;
import ax.o2.y;
import ax.s2.w;
import java.io.IOException;
import java.util.ArrayList;

final class f1 implements c0, m$b {

    private final f$a X;
    private final y Y;
    private final k Z;
    private final l0$a n0;
    private final n1 o0;
    private final ArrayList p0;
    private final j q;
    private final long q0;
    final m r0;
    final s s0;
    final boolean t0;
    boolean u0;
    byte[] v0;
    int w0;

    public f1(j p0, f$a p1, y p2, s p3, long p4, k p5, l0$a p6, boolean p7, d p8) {
        super();
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        this.s0 = p3;
        this.q0 = p4;
        this.Z = p5;
        this.n0 = p6;
        this.t0 = p7;
        new s[1][0] = p3;
        k0 var1 = new k0(new s[1]);
        new k0[1][0] = var1;
        n1 var2 = new n1(new k0[1]);
        this.o0 = var2;
        ArrayList var3 = new ArrayList();
        this.p0 = var3;
        if (p8 != null) {
            m var4 = new m(p8);
        } else {
            m var5 = new m("SingleSampleMediaPeriod");
        }
        this.r0 = var5;
        return;
    }

    public static l0$a g(f1 p0) {
        return p0.n0;
    }

    public boolean a(d1 p0) {
        if (!this.u0) {
            boolean var1 = this.r0.i();
            if (!var1) {
                boolean var2 = this.r0.h();
                if (!(var2)) {
                    f var3 = this.X.a();
                    if (this.Y != null) {
                        var3.l(this.Y);
                    }
                    f1$c var4 = new f1$c(this.q, var3);
                    int var5 = this.Z.d(1);
                    long var6 = this.r0.n(var4, this, var5);
                    return true;
                }
            }
        }
        return false;
    }

    public long b() {
        if (!this.u0) {
            boolean var1 = this.r0.i();
            if (!(var1)) {
                return 0L;
            }
        }
        return -9223372036854775808L;
    }

    public boolean c() {
        boolean var1 = this.r0.i();
        return var1;
    }

    public long d() {
        if (this.u0) {
            return -9223372036854775808L;
        }
        return 0L;
    }

    public void e(long p0) {
        return;
    }

    public void f(m$e p0, long p1, long p2, boolean p3) {
        this.h(p0, p1, p2, p3);
        return;
    }

    public void h(f1$c p0, long p1, long p2, boolean p3) {
        x var1 = f1$c.a(p0);
        Uri var2 = var1.p();
        Map var3 = var1.q();
        long var4 = var1.o();
        y var5 = new y(p0.a, p0.b, var2, var3, p1, p2, var4);
        this.Z.c(p0.a);
        this.n0.t(var5, 1, -1, null, 0, null, 0L, this.q0);
        return;
    }

    public void i(c0$a p0, long p1) {
        p0.h(this);
        return;
    }

    public m$c j(m$e p0, long p1, long p2, IOException p3, int p4) {
        m$c var1 = this.p(p0, p1, p2, p3, p4);
        return var1;
    }

    public void k() {
        return;
    }

    public long l(long p0) {
        int var1 = this.p0.size();
        if (0 < var1) {
            Object var2 = this.p0.get(0);
            var2.e();
            continue;
        }
        return p0;
    }

    public long m(long p0, w p1) {
        return p0;
    }

    public long n(p[] p0, boolean[] p1, b1[] p2, boolean[] p3, long p4) {
        if (0 < p0.length) {
            if (p2[0] != null) {
                if (p0[0] != null) {
                    if (p1[0]) { break; }
                }
                boolean var1 = this.p0.remove(p2[0]);
                p2[0] = 0;
            }
            if (p2[0] == null) {
                if (p0[0] != null) {
                    f1$b var2 = new f1$b(this, null);
                    boolean var3 = this.p0.add(var2);
                    p2[0] = var2;
                    p3[0] = 1;
                }
            }
            continue;
        }
        return p4;
    }

    public void o(f1$c p0, long p1, long p2) {
        x var1 = f1$c.a(p0);
        long var2 = var1.o();
        this.w0 = ((int) var2);
        byte[] var3 = f1$c.d(p0);
        Object var4 = a.e(var3);
        this.v0 = var4;
        this.u0 = true;
        x var5 = f1$c.a(p0);
        Uri var6 = var5.p();
        Map var7 = var5.q();
        y var8 = new y(p0.a, p0.b, var6, var7, p1, p2, ((long) this.w0));
        this.Z.c(p0.a);
        this.n0.w(var8, 1, -1, this.s0, 0, null, 0L, this.q0);
        return;
    }

    public m$c p(f1$c p0, long p1, long p2, IOException p3, int p4) {
        x var1 = f1$c.a(p0);
        Uri var2 = var1.p();
        Map var3 = var1.q();
        long var4 = var1.o();
        y var5 = new y(p0.a, p0.b, var2, var3, p1, p2, var4);
        long var6 = l0.G1(this.q0);
        b0 var7 = new b0(1, -1, this.s0, 0, null, 0L, var6);
        k$c var8 = new k$c(var5, var7, p3, p4);
        long var9 = this.Z.a(var8);
        if (Long.compare(var9, -9223372036854775807L) != 0) {
            int var10 = this.Z.d(1);
            if (p4 < var10) {
            }
        }
        if (this.t0) {
            if (true) {
                s.i("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", p3);
                this.u0 = true;
            } else {
                if (Long.compare(var9, -9223372036854775807L) != 0) {
                    m$c var11 = m.g(false, var9);
                    continue;
                }
                continue;
            }
        }
        boolean var12 = m.f.c();
        this.n0.y(var5, 1, -1, this.s0, 0, null, 0L, this.q0, p3, (!var12));
        if (!var12) {
            this.Z.c(p0.a);
        }
        return m.f;
    }

    public long q() {
        return -9223372036854775807L;
    }

    public n1 r() {
        return this.o0;
    }

    public void s(m$e p0, long p1, long p2) {
        this.o(p0, p1, p2);
        return;
    }

    public void t(f1$c p0, long p1, long p2, int p3) {
        x var1 = f1$c.a(p0);
        if (p3 == 0) {
            y var2 = new y(p0.a, p0.b, p1);
        } else {
            Uri var3 = var1.p();
            Map var4 = var1.q();
            long var5 = var1.o();
            y var6 = new y(p0.a, p0.b, var3, var4, p1, p2, var5);
        }
        this.n0.C(var6, 1, -1, this.s0, 0, null, 0L, this.q0, p3);
        return;
    }

    public void u(m$e p0, long p1, long p2, int p3) {
        this.t(p0, p1, p2, p3);
        return;
    }

    public void v(long p0, boolean p1) {
        return;
    }

    public void w() {
        this.r0.l();
        return;
    }
}
