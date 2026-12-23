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
        k0 var11 = new k0(new s[1]);
        new k0[1][0] = var11;
        n1 var13 = new n1(new k0[1]);
        this.o0 = var13;
        ArrayList var15 = new ArrayList();
        this.p0 = var15;
        if (p8 == null || p8 == 0) {
            // jump to target [offset 8]
        }
        m var20 = new m(p8);
        m var21 = new m("SingleSampleMediaPeriod");
        this.r0 = var21;
        return;
    }

    public static l0$a g(f1 p0) {
        return p0.n0;
    }

    public boolean a(d1 p0) {
        if (this.u0 != null && this.u0 != 0) {
            // jump to target [offset 52]
        }
        boolean var4 = this.r0.i();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 44]
        }
        boolean var8 = this.r0.h();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        f var12 = this.X.a();
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 5]
        }
        var12.l(this.Y);
        f1$c var17 = new f1$c(this.q, var12);
        int var18 = this.Z.d(1);
        long var19 = this.r0.n(var17, this, var18);
        return 1;
        return 0;
    }

    public long b() {
        if (this.u0 != null && this.u0 != 0) {
            // jump to target [offset 14]
        }
        boolean var4 = this.r0.i();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return 0L;
        return -9223372036854775808L;
    }

    public boolean c() {
        boolean var1 = this.r0.i();
        return var1;
    }

    public long d() {
        if (this.u0 == null || this.u0 == 0) {
            // jump to target [offset 5]
        }
        return -9223372036854775808L;
        return 0L;
    }

    public void e(long p0) {
        return;
    }

    public void f(m$e p0, long p1, long p2, boolean p3) {
        this.h(p0, p1, r3, p2, r5, p3);
        return;
    }

    public void h(f1$c p0, long p1, long p2, boolean p3) {
        x var1 = f1$c.a(p0);
        Uri var2 = var1.p();
        Map var3 = var1.q();
        long var4 = var1.o();
        y var5 = new y(p0.a, r3, p0.b, var2, var3, p1, r8, p2, r10, var4, r12);
        this.Z.c(p0.a, r3);
        this.n0.t(var5, 1, -1, 0, 0, 0, 0L, p2, this.q0, var4);
        return;
    }

    public void i(c0$a p0, long p1) {
        p0.h(this);
        return;
    }

    public m$c j(m$e p0, long p1, long p2, IOException p3, int p4) {
        m$c var1 = this.p(p0, p1, r3, p2, r5, p3, p4);
        return var1;
    }

    public void k() {
        return;
    }

    public long l(long p0) {
        int var1 = this.p0.size();
        if (0 >= var1) {
            // jump to target [offset 16]
        }
        Object var5 = this.p0.get(0);
        var5.e();
        return p0;
    }

    public long m(long p0, w p1) {
        return p0;
    }

    public long n(p[] p0, boolean[] p1, b1[] p2, boolean[] p3, long p4) {
        if (0 >= r1) {
            // jump to target [offset 48]
        }
        if (p2[0] == null || p2[0] == 0) {
            // jump to target [offset 17]
        }
        if (p0[0] == null || p0[0] == 0) {
            // jump to target [offset 6]
        }
        if (p1[0] != null && p1[0] != 0) {
            // jump to target [offset 9]
        }
        boolean var13 = this.p0.remove(p2[0]);
        p2[0] = 0;
        if (p2[0] != null && p2[0] != 0) {
            // jump to target [offset 21]
        }
        if (p0[0] == null || p0[0] == 0) {
            // jump to target [offset 17]
        }
        f1$b var21 = new f1$b(this, 0);
        boolean var22 = this.p0.add(var21);
        p2[0] = var21;
        p3[0] = 1;
        return p4;
    }

    public void o(f1$c p0, long p1, long p2) {
        x var1 = f1$c.a(p0);
        long var2 = var1.o();
        this.w0 = r1;
        byte[] var4 = f1$c.d(p0);
        Object var5 = a.e(var4);
        this.v0 = var5;
        this.u0 = 1;
        x var8 = f1$c.a(p0);
        Uri var9 = var8.p();
        Map var10 = var8.q();
        y var11 = new y(p0.a, r3, p0.b, var9, var10, p1, r8, p2, r10, r11, r12);
        this.Z.c(p0.a, r3);
        this.n0.w(var11, 1, -1, this.s0, 0, 0, 0L, p2, this.q0, r11);
        return;
    }

    public m$c p(f1$c p0, long p1, long p2, IOException p3, int p4) {
        x var1 = f1$c.a(p0);
        Uri var2 = var1.p();
        Map var3 = var1.q();
        long var4 = var1.o();
        y var5 = new y(p0.a, r16, p0.b, var2, var3, p1, r21, p2, r23, var4, r25);
        long var6 = l0.G1(this.q0, r5);
        b0 var7 = new b0(1, -1, this.s0, 0, 0, 0L, r10, var6, r12);
        k$c var8 = new k$c(var5, var7, p3, p4);
        long var9 = this.Z.a(var8);
        if (0L == null || 0L == 0) {
            // jump to target [offset 13]
        }
        int var13 = this.Z.d(1);
        if (p4 < var13) {
            // jump to target [offset 3]
        }
        if (this.t0 == null || this.t0 == 0) {
            // jump to target [offset 17]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 15]
        }
        s.i("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", p3);
        this.u0 = 1;
        if (0L == null || 0L == 0) {
            // jump to target [offset 7]
        }
        m$c var28 = m.g(0, "Loading failed, treating as end-of-stream.", this.Z);
        boolean var29 = m.f.c();
        this.n0.y(var5, 1, -1, this.s0, 0, 0, 0L, r10, this.q0, r12, p3, var5);
        if (var29 != null && var29 != 0) {
            // jump to target [offset 9]
        }
        this.Z.c(p0.a, 1);
        return m.f;
    }

    public long q() {
        return -9223372036854775807L;
    }

    public n1 r() {
        return this.o0;
    }

    public void s(m$e p0, long p1, long p2) {
        this.o(p0, p1, r3, p2, r5);
        return;
    }

    public void t(f1$c p0, long p1, long p2, int p3) {
        x var1 = f1$c.a(p0);
        if (p3 != null && p3 != 0) {
            // jump to target [offset 15]
        }
        y var5 = new y(p0.a, r5, p0.b, p1, r8);
        Uri var6 = var1.p();
        Map var7 = var1.q();
        long var8 = var1.o();
        y var9 = new y(p0.a, var5, p0.b, var6, var7, p1, r11, p2, r13, var8, r15);
        this.n0.C(var9, 1, -1, this.s0, 0, 0, 0L, r13, this.q0, r15, p3);
        return;
    }

    public void u(m$e p0, long p1, long p2, int p3) {
        this.t(p0, p1, r3, p2, r5, p3);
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
