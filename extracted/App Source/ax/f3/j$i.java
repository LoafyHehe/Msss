// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.j$i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import ax.j2.k0;
import ax.nf.x;
import java.util.List;

final class j$i extends j$j implements Comparable {

    private final int n0;
    private final boolean o0;
    private final boolean p0;
    private final boolean q0;
    private final int r0;
    private final int s0;
    private final int t0;
    private final int u0;
    private final boolean v0;

    public j$i(int p0, k0 p1, int p2, j$e p3, int p4, String p5, String p6) {
        new j$j(p0, p1, p2);
        boolean var2 = c.m(p4, 0);
        new j$j(p0, p1, p2).o0 = var2;
        if (p3.y == null || p3.y == 0) {
            // jump to target [offset 4]
        }
        new j$j(p0, p1, p2).p0 = 0;
        if (new j$j(p0, p1, p2).Z.e == null || new j$j(p0, p1, p2).Z.e == 0) {
            // jump to target [offset 4]
        }
        new j$j(p0, p1, p2).q0 = 0;
        if (p6 == null || p6 == 0) {
            // jump to target [offset 7]
        }
        x var15 = x.A(p6);
        boolean var16 = p3.v.isEmpty();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 9]
        }
        x var20 = x.A("");
        int var21 = p3.v.size();
        if (0 >= var21) {
            // jump to target [offset 22]
        }
        Object var25 = p3.v.get(0);
        int var26 = j.I(new j$j(p0, p1, p2).Z, var25, p3.z);
        if (var26 <= 0) {
            // jump to target [offset 3]
        }
        new j$j(p0, p1, p2).r0 = 2147483647;
        new j$j(p0, p1, p2).s0 = 0;
        if (p6 == null || p6 == 0) {
            // jump to target [offset 5]
        }
        int var35 = j.z(new j$j(p0, p1, p2).Z.f, p3.w);
        new j$j(p0, p1, p2).t0 = var35;
        if (1088 == null || 1088 == 0) {
            // jump to target [offset 4]
        }
        new j$j(p0, p1, p2).v0 = 0;
        String var41 = j.b0(p5);
        if (var41 != null && var41 != 0) {
            // jump to target [offset 4]
        }
        int var45 = j.I(new j$j(p0, p1, p2).Z, p5, 0);
        new j$j(p0, p1, p2).u0 = var45;
        if (0 > 0) {
            // jump to target [offset 25]
        }
        boolean var50 = p3.v.isEmpty();
        if (var50 == null || var50 == 0) {
            // jump to target [offset 4]
        }
        if (var35 > 0) {
            // jump to target [offset 15]
        }
        if (new j$j(p0, p1, p2).p0 != null && new j$j(p0, p1, p2).p0 != 0) {
            // jump to target [offset 11]
        }
        if (new j$j(p0, p1, p2).q0 == null || new j$j(p0, p1, p2).q0 == 0) {
            // jump to target [offset 5]
        }
        if (var45 <= 0) {
            // jump to target [offset 3]
        }
        boolean var66 = c.m(p4, p3.A0);
        if (var66 == null || var66 == 0) {
            // jump to target [offset 5]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 3]
        }
        new j$j(p0, p1, p2).n0 = 1;
        return;
    }

    public static int g(List p0, List p1) {
        Object var1 = p0.get(0);
        Object var2 = p1.get(0);
        int var3 = var1.h(var2);
        return var3;
    }

    public static x i(int p0, k0 p1, j$e p2, int[] p3, String p4, String p5) {
        x$a var1 = x.p();
        if (0 >= p1.a) {
            // jump to target [offset 20]
        }
        new j$i(p0, p1, 0, p2, p3[idx], p4, p5);
        x$a var6 = var1.h(new j$i(p0, p1, 0, p2, p3[idx], p4, p5));
        x var7 = var1.k();
        return var7;
    }

    public int c() {
        return this.n0;
    }

    public int compareTo(Object p0) {
        int var1 = this.h(p0);
        return var1;
    }

    public boolean f(j$j p0) {
        boolean var1 = this.j(p0);
        return var1;
    }

    public int h(j$i p0) {
        m var1 = m.j();
        m var2 = var1.g(this.o0, p0.o0);
        Integer var3 = Integer.valueOf(this.r0);
        Integer var4 = Integer.valueOf(p0.r0);
        n0 var5 = n0.c();
        n0 var6 = var5.e();
        m var7 = var2.f(var3, var4, var6);
        m var8 = var7.d(this.s0, p0.s0);
        m var9 = var8.d(this.t0, p0.t0);
        m var10 = var9.g(this.p0, p0.p0);
        Boolean var11 = Boolean.valueOf(this.q0);
        Boolean var12 = Boolean.valueOf(p0.q0);
        if (this.s0 != null && this.s0 != 0) {
            // jump to target [offset 7]
        }
        n0 var16 = n0.c();
        n0 var17 = n0.c();
        n0 var18 = var17.e();
        m var19 = var10.f(var11, var12, var18);
        m var20 = var19.d(this.u0, p0.u0);
        if (this.t0 != null && this.t0 != 0) {
            // jump to target [offset 10]
        }
        m var24 = var20.h(this.v0, p0.v0);
        int var25 = var24.i();
        return var25;
    }

    public boolean j(j$i p0) {
        return 0;
    }
}
