// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.o0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import androidx.media3.exoplayer.d1;
import ax.f3.p;
import ax.s2.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

final class o0 implements c0, c0$a {

    private final boolean[] X;
    private final IdentityHashMap Y;
    private final j Z;
    private final ArrayList n0;
    private final HashMap o0;
    private c0$a p0;
    private final c0[] q;
    private n1 q0;
    private c0[] r0;
    private c1 s0;

    public o0(j p0, long[] p1, c0[] p2) {
        new Object();
        new Object().Z = p0;
        new Object().q = p2;
        new ArrayList();
        new Object().n0 = new ArrayList();
        new HashMap();
        new Object().o0 = new HashMap();
        c1 var8 = p0.empty();
        new Object().s0 = var8;
        new IdentityHashMap();
        new Object().Y = new IdentityHashMap();
        new Object().r0 = new c0[0];
        new Object().X = new boolean[new c0[0]];
        if (0 >= new boolean[new c0[0]]) {
            // jump to target [offset 29]
        }
        if (r4 == null || r4 == 0) {
            // jump to target [offset 18]
        }
        array[idx] = 1;
        new i1(p2[idx], p1[idx], r1);
        array[idx] = new i1(p2[idx], p1[idx], r1);
        return;
    }

    public static List o(c0 p0) {
        List var1 = o0.s(p0);
        return var1;
    }

    private static List s(c0 p0) {
        n1 var1 = p0.r();
        x var2 = var1.d();
        return var2;
    }

    public boolean a(d1 p0) {
        boolean var1 = this.n0.isEmpty();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 27]
        }
        int var5 = this.n0.size();
        if (0 >= var5) {
            // jump to target [offset 16]
        }
        Object var9 = this.n0.get(0);
        boolean var10 = var9.a(p0);
        return 0;
        boolean var12 = this.s0.a(p0);
        return var12;
    }

    public long b() {
        long var1 = this.s0.b();
        return var1;
    }

    public boolean c() {
        boolean var1 = this.s0.c();
        return var1;
    }

    public long d() {
        long var1 = this.s0.d();
        return var1;
    }

    public void e(long p0) {
        this.s0.e(p0, r3);
        return;
    }

    public void f(c1 p0) {
        this.t(p0);
        return;
    }

    public void h(c0 p0) {
        boolean var1 = this.n0.remove(p0);
        boolean var2 = this.n0.isEmpty();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (0 >= this.n0) {
            // jump to target [offset 14]
        }
        n1 var10 = this.q[idx].r();
        if (0 >= var10.a) {
            // jump to target [offset 114]
        }
        n1 var14 = this.q[idx].r();
        if (0 >= var14.a) {
            // jump to target [offset 100]
        }
        k0 var18 = var14.c(0);
        if (0 >= var18.a) {
            // jump to target [offset 47]
        }
        s var22 = var18.b(0);
        s$b var23 = var22.b();
        new StringBuilder();
        StringBuilder var25 = new StringBuilder().append(0);
        StringBuilder var26 = new StringBuilder().append(":");
        if (var22.a != null && var22.a != 0) {
            // jump to target [offset 4]
        }
        StringBuilder var30 = new StringBuilder().append("");
        String var31 = new StringBuilder().toString();
        s$b var32 = var23.j0(var31);
        s var33 = var32.P();
        array[idx] = var33;
        new StringBuilder();
        StringBuilder var36 = new StringBuilder().append(0);
        StringBuilder var37 = new StringBuilder().append(":");
        StringBuilder var38 = new StringBuilder().append(var18.b);
        String var39 = new StringBuilder().toString();
        new k0(var39, new s[var18.a]);
        Object var41 = this.o0.put(new k0(var39, new s[var18.a]), var18);
        array[idx] = new k0(var39, new s[var18.a]);
        new n1(new k0[0]);
        this.q0 = new n1(new k0[0]);
        Object var45 = a.e(this.p0);
        var45.h(this);
        return;
    }

    public void i(c0$a p0, long p1) {
        this.p0 = p0;
        boolean var2 = Collections.addAll(this.n0, this.q);
        if (0 >= this.q) {
            // jump to target [offset 10]
        }
        this.q[idx].i(this, p1, r6);
        return;
    }

    public void k() {
        if (0 >= r1) {
            // jump to target [offset 10]
        }
        this.q[idx].k();
        return;
    }

    public long l(long p0) {
        long var1 = this.r0[idx].l(p0, r6);
        if (1 >= r2) {
            // jump to target [offset 22]
        }
        long var5 = this.r0[idx].l(var1, r6);
        if (r3 != null && r3 != 0) {
            // jump to target [offset 5]
        }
        d.u("Unexpected child seekToUs result.");
        return 0L;
    }

    public long m(long p0, w p1) {
        if (r1 <= 0) {
            // jump to target [offset 5]
        }
        long var4 = this.q[idx].m(p0, r5, p1);
        return var4;
    }

    public long n(p[] p0, boolean[] p1, b1[] p2, boolean[] p3, long p4) {
        if (0 >= r7) {
            // jump to target [offset 60]
        }
        if (p2[idx] != null && p2[idx] != 0) {
            // jump to target [offset 4]
        }
        Object var7 = this.Y.get(p2[idx]);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        int var11 = -1.intValue();
        array[idx] = var11;
        if (p0[idx] == null || p0[idx] == 0) {
            // jump to target [offset 25]
        }
        k0 var16 = p0[idx].b();
        int var17 = var16.b.indexOf(":");
        String var18 = var16.b.substring(0, var17);
        int var19 = Integer.parseInt(var18);
        array[idx] = var19;
        array[idx] = var19;
        this.Y.clear();
        new ArrayList(this.q);
        if (0 >= this.q) {
            // jump to target [offset 161]
        }
        if (0 >= r14) {
            // jump to target [offset 60]
        }
        if (new int[r3][idx] != 0) {
            // jump to target [offset 5]
        }
        array[idx] = 0;
        if (new int[r4][idx] != 0) {
            // jump to target [offset 38]
        }
        Object var37 = a.e(p0[idx]);
        k0 var38 = var37.b();
        Object var39 = this.o0.get(var38);
        Object var40 = a.e(var39);
        new o0$a(var37, var40);
        array[idx] = new o0$a(var37, var40);
        array[idx] = 0;
        long var44 = this.q[idx].n(new p[r9], p1, new b1[r9], p3, p4, r16);
        if (0 != null && 0 != 0) {
            // jump to target [offset 5]
        }
        if (new o0$a(var37, var40) != null && new o0$a(var37, var40) != 0) {
            // jump to target [offset 65]
        }
        if (0 >= p1) {
            // jump to target [offset 46]
        }
        if (new int[r4][idx] != 0) {
            // jump to target [offset 25]
        }
        Object var57 = a.e(new b1[r9][idx]);
        array[idx] = new b1[r9][idx];
        Integer var59 = Integer.valueOf(0);
        Object var60 = this.Y.put(var57, var59);
        if (new int[r3][idx] != 0) {
            // jump to target [offset 12]
        }
        if (new b1[r9][idx] != null && new b1[r9][idx] != 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        if (1 == null || 1 == 0) {
            // jump to target [offset 9]
        }
        boolean var71 = new ArrayList(this.q).add(this.q[idx]);
        d.u("Children enabled at different positions.");
        return 0L;
        System.arraycopy(new b1[this.Y], 0, p2, 0, this.Y);
        Object[] var75 = new ArrayList(this.q).toArray(new c0[0]);
        this.r0 = var75;
        new Object();
        List var78 = d0.i(new ArrayList(this.q), new Object());
        c1 var79 = this.Z.a(new ArrayList(this.q), var78);
        this.s0 = var79;
        return var44;
    }

    public c0 p(int p0) {
        if (this.X[idx] == null || this.X[idx] == 0) {
            // jump to target [offset 11]
        }
        c0 var4 = this.q[idx].o();
        return var4;
        return this.q[idx];
    }

    public long q() {
        if (0 >= r2) {
            // jump to target [offset 89]
        }
        long var4 = this.r0[idx].q();
        if (r15 == null || r15 == 0) {
            // jump to target [offset 51]
        }
        if (r15 != null && r15 != 0) {
            // jump to target [offset 34]
        }
        if (0 >= r8) {
            // jump to target [offset 24]
        }
        if (this.r0[idx] != this.r0[idx]) {
            // jump to target [offset 3]
        }
        long var17 = this.r0[idx].l(var4, r11);
        if (r18 != null && r18 != 0) {
            // jump to target [offset 7]
        }
        d.u("Unexpected child seekToUs result.");
        return 0L;
        if (-9223372036854775807L != null && -9223372036854775807L != 0) {
            // jump to target [offset 3]
        }
        d.u("Conflicting discontinuities.");
        return 0L;
        if (-9223372036854775807L == null || -9223372036854775807L == 0) {
            // jump to target [offset 15]
        }
        long var31 = this.r0[idx].l(var4, r8);
        if (this.r0[idx] != null && this.r0[idx] != 0) {
            // jump to target [offset 3]
        }
        d.u("Unexpected child seekToUs result.");
        return 0L;
        return var4;
    }

    public n1 r() {
        Object var1 = a.e(this.q0);
        return var1;
    }

    public void t(c0 p0) {
        Object var1 = a.e(this.p0);
        var1.f(this);
        return;
    }

    public void v(long p0, boolean p1) {
        if (0 >= r1) {
            // jump to target [offset 10]
        }
        this.r0[idx].v(p0, r6, p1);
        return;
    }
}
