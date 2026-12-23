// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.j$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import ax.j2.k0;
import ax.mf.o;
import ax.nf.x;
import java.util.List;

final class j$b extends j$j implements Comparable {

    private final int A0;
    private final int B0;
    private final int C0;
    private final int D0;
    private final boolean E0;
    private final boolean F0;
    private final boolean G0;
    private final int n0;
    private final boolean o0;
    private final String p0;
    private final j$e q0;
    private final boolean r0;
    private final int s0;
    private final int t0;
    private final int u0;
    private final boolean v0;
    private final boolean w0;
    private final int x0;
    private final int y0;
    private final boolean z0;

    public j$b(int p0, k0 p1, int p2, j$e p3, int p4, boolean p5, o p6, int p7) {
        new j$j(p0, p1, p2);
        new j$j(p0, p1, p2).q0 = p3;
        if (p3.y0 == null || p3.y0 == 0) {
            // jump to target [offset 5]
        }
        if (p3.u0 == null || p3.u0 == 0) {
            // jump to target [offset 8]
        }
        if (p3.u0 == null || p3.u0 == 0) {
            // jump to target [offset 4]
        }
        new j$j(p0, p1, p2).v0 = 0;
        String var13 = j.b0(new j$j(p0, p1, p2).Z.d);
        new j$j(p0, p1, p2).p0 = var13;
        boolean var15 = c.m(p4, 0);
        new j$j(p0, p1, p2).r0 = var15;
        int var17 = p3.p.size();
        if (0 >= var17) {
            // jump to target [offset 22]
        }
        Object var21 = p3.p.get(0);
        int var22 = j.I(new j$j(p0, p1, p2).Z, var21, 0);
        if (var22 <= 0) {
            // jump to target [offset 3]
        }
        new j$j(p0, p1, p2).t0 = 2147483647;
        new j$j(p0, p1, p2).s0 = 0;
        int var28 = j.z(new j$j(p0, p1, p2).Z.f, p3.q);
        new j$j(p0, p1, p2).u0 = var28;
        if (new j$j(p0, p1, p2).Z.f == null || new j$j(p0, p1, p2).Z.f == 0) {
            // jump to target [offset 8]
        }
        if (new j$j(p0, p1, p2).Z.f == null || new j$j(p0, p1, p2).Z.f == 0) {
            // jump to target [offset 3]
        }
        new j$j(p0, p1, p2).w0 = 1;
        if (new j$j(p0, p1, p2).Z.e == null || new j$j(p0, p1, p2).Z.e == 0) {
            // jump to target [offset 4]
        }
        new j$j(p0, p1, p2).z0 = 0;
        boolean var41 = j.C(new j$j(p0, p1, p2).Z);
        new j$j(p0, p1, p2).G0 = var41;
        new j$j(p0, p1, p2).A0 = new j$j(p0, p1, p2).Z.G;
        new j$j(p0, p1, p2).B0 = new j$j(p0, p1, p2).Z.H;
        new j$j(p0, p1, p2).C0 = new j$j(p0, p1, p2).Z.j;
        if (new j$j(p0, p1, p2).Z.j == -1) {
            // jump to target [offset 6]
        }
        if (new j$j(p0, p1, p2).Z.j > p3.s) {
            // jump to target [offset 16]
        }
        if (new j$j(p0, p1, p2).Z.G == -1) {
            // jump to target [offset 6]
        }
        if (new j$j(p0, p1, p2).Z.G > p3.r) {
            // jump to target [offset 10]
        }
        boolean var58 = p6.apply(new j$j(p0, p1, p2).Z);
        if (var58 == null || var58 == 0) {
            // jump to target [offset 4]
        }
        new j$j(p0, p1, p2).o0 = 0;
        String[] var63 = l0.r0();
        if (0 >= new j$j(p0, p1, p2).Z.G) {
            // jump to target [offset 16]
        }
        int var67 = j.I(new j$j(p0, p1, p2).Z, var63[idx], 0);
        if (var67 <= 0) {
            // jump to target [offset 3]
        }
        new j$j(p0, p1, p2).x0 = 2147483647;
        new j$j(p0, p1, p2).y0 = 0;
        int var73 = p3.t.size();
        if (0 >= var73) {
            // jump to target [offset 25]
        }
        if (new j$j(p0, p1, p2).Z.o == null || new j$j(p0, p1, p2).Z.o == 0) {
            // jump to target [offset 16]
        }
        Object var80 = p3.t.get(0);
        boolean var81 = new j$j(p0, p1, p2).Z.o.equals(var80);
        if (var81 == null || var81 == 0) {
            // jump to target [offset 4]
        }
        new j$j(p0, p1, p2).D0 = 0;
        if (0 != 128) {
            // jump to target [offset 4]
        }
        new j$j(p0, p1, p2).E0 = 0;
        if (0 != 64) {
            // jump to target [offset 3]
        }
        new j$j(p0, p1, p2).F0 = 0;
        int var94 = new j$j(p0, p1, p2).j(p4, p5, 16);
        new j$j(p0, p1, p2).n0 = var94;
        return;
    }

    public static int g(List p0, List p1) {
        Object var1 = Collections.max(p0);
        Object var2 = Collections.max(p1);
        int var3 = var1.h(var2);
        return var3;
    }

    public static x i(int p0, k0 p1, j$e p2, int[] p3, boolean p4, o p5, int p6) {
        x$a var1 = x.p();
        if (0 >= p1.a) {
            // jump to target [offset 23]
        }
        new j$b(p0, p1, 0, p2, p3[idx], p4, p5, p6);
        x$a var6 = var1.h(new j$b(p0, p1, 0, p2, p3[idx], p4, p5, p6));
        x var7 = var1.k();
        return var7;
    }

    private int j(int p0, boolean p1, int p2) {
        boolean var1 = c.m(p0, this.q0.A0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.o0 != null && this.o0 != 0) {
            // jump to target [offset 9]
        }
        if (this.q0.t0 != null && this.q0.t0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.q0.u.a != 2) {
            // jump to target [offset 11]
        }
        boolean var16 = j.D(this.q0, p0, this.Z);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var21 = c.m(p0, 0);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 39]
        }
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 35]
        }
        if (this.Z.j == -1) {
            // jump to target [offset 28]
        }
        if (this.q0.C != null && this.q0.C != 0) {
            // jump to target [offset 22]
        }
        if (this.q0.B != null && this.q0.B != 0) {
            // jump to target [offset 18]
        }
        if (this.q0.C0 != null && this.q0.C0 != 0) {
            // jump to target [offset 4]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 12]
        }
        if (this.q0.u.a == 2) {
            // jump to target [offset 6]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        return 2;
        return 1;
    }

    public int c() {
        return this.n0;
    }

    public int compareTo(Object p0) {
        int var1 = this.h(p0);
        return var1;
    }

    public boolean f(j$j p0) {
        boolean var1 = this.k(p0);
        return var1;
    }

    public int h(j$b p0) {
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 11]
        }
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 7]
        }
        n0 var7 = j.B();
        n0 var8 = j.B();
        n0 var9 = var8.e();
        m var10 = m.j();
        m var11 = var10.g(this.r0, p0.r0);
        Integer var12 = Integer.valueOf(this.t0);
        Integer var13 = Integer.valueOf(p0.t0);
        n0 var14 = n0.c();
        n0 var15 = var14.e();
        m var16 = var11.f(var12, var13, var15);
        m var17 = var16.d(this.s0, p0.s0);
        m var18 = var17.d(this.u0, p0.u0);
        m var19 = var18.g(this.z0, p0.z0);
        m var20 = var19.g(this.w0, p0.w0);
        Integer var21 = Integer.valueOf(this.x0);
        Integer var22 = Integer.valueOf(p0.x0);
        n0 var23 = n0.c();
        n0 var24 = var23.e();
        m var25 = var20.f(var21, var22, var24);
        m var26 = var25.d(this.y0, p0.y0);
        m var27 = var26.g(this.o0, p0.o0);
        Integer var28 = Integer.valueOf(this.D0);
        Integer var29 = Integer.valueOf(p0.D0);
        n0 var30 = n0.c();
        n0 var31 = var30.e();
        m var32 = var27.f(var28, var29, var31);
        if (this.q0.B == null || this.q0.B == 0) {
            // jump to target [offset 26]
        }
        Integer var36 = Integer.valueOf(this.C0);
        Integer var37 = Integer.valueOf(p0.C0);
        n0 var38 = j.B();
        n0 var39 = var38.e();
        m var40 = var32.f(var36, var37, var39);
        m var41 = var40.g(this.E0, p0.E0);
        m var42 = var41.g(this.F0, p0.F0);
        m var43 = var42.g(this.G0, p0.G0);
        Integer var44 = Integer.valueOf(this.A0);
        Integer var45 = Integer.valueOf(p0.A0);
        m var46 = var43.f(var44, var45, var9);
        Integer var47 = Integer.valueOf(this.B0);
        Integer var48 = Integer.valueOf(p0.B0);
        m var49 = var46.f(var47, var48, var9);
        boolean var50 = Objects.equals(this.p0, p0.p0);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 18]
        }
        Integer var54 = Integer.valueOf(this.C0);
        Integer var55 = Integer.valueOf(p0.C0);
        m var56 = var49.f(var54, var55, var9);
        int var57 = var56.i();
        return var57;
    }

    public boolean k(j$b p0) {
        if (this.q0.w0 != null && this.q0.w0 != 0) {
            // jump to target [offset 14]
        }
        if (this.Z.G == -1) {
            // jump to target [offset 63]
        }
        if (this.Z.G != p0.Z.G) {
            // jump to target [offset 57]
        }
        if (this.v0 != null && this.v0 != 0) {
            // jump to target [offset 18]
        }
        if (this.Z.o == null || this.Z.o == 0) {
            // jump to target [offset 47]
        }
        boolean var16 = TextUtils.equals(this.Z.o, p0.Z.o);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 37]
        }
        if (this.q0.v0 != null && this.q0.v0 != 0) {
            // jump to target [offset 14]
        }
        if (this.Z.H == -1) {
            // jump to target [offset 25]
        }
        if (this.Z.H != p0.Z.H) {
            // jump to target [offset 19]
        }
        if (this.q0.x0 != null && this.q0.x0 != 0) {
            // jump to target [offset 17]
        }
        if (this.E0 != p0.E0) {
            // jump to target [offset 9]
        }
        if (this.F0 != p0.F0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }
}
