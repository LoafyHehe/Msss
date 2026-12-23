// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.j$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import ax.c3.n1;
import ax.j2.m0;
import java.util.Map;

public final class j$e extends m0 {

    public static final j$e G0;
    @Deprecated
    public static final j$e H0;
    private static final String I0;
    private static final String J0;
    private static final String K0;
    private static final String L0;
    private static final String M0;
    private static final String N0;
    private static final String O0;
    private static final String P0;
    private static final String Q0;
    private static final String R0;
    private static final String S0;
    private static final String T0;
    private static final String U0;
    private static final String V0;
    private static final String W0;
    private static final String X0;
    private static final String Y0;
    private static final String Z0;
    private static final String a1;
    public final boolean A0;
    public final boolean B0;
    public final boolean C0;
    public final boolean D0;
    private final SparseArray E0;
    private final SparseBooleanArray F0;
    public final boolean p0;
    public final boolean q0;
    public final boolean r0;
    public final boolean s0;
    public final boolean t0;
    public final boolean u0;
    public final boolean v0;
    public final boolean w0;
    public final boolean x0;
    public final boolean y0;
    public final boolean z0;

    static {
        new j$e$a();
        j$e var2 = new j$e$a().m0();
        j$e.G0 = var2;
        j$e.H0 = var2;
        String var5 = l0.G0(1000);
        j$e.I0 = var5;
        String var7 = l0.G0(1001);
        j$e.J0 = var7;
        String var9 = l0.G0(1002);
        j$e.K0 = var9;
        String var11 = l0.G0(1003);
        j$e.L0 = var11;
        String var13 = l0.G0(1004);
        j$e.M0 = var13;
        String var15 = l0.G0(1005);
        j$e.N0 = var15;
        String var17 = l0.G0(1006);
        j$e.O0 = var17;
        String var19 = l0.G0(1007);
        j$e.P0 = var19;
        String var21 = l0.G0(1008);
        j$e.Q0 = var21;
        String var23 = l0.G0(1009);
        j$e.R0 = var23;
        String var25 = l0.G0(1010);
        j$e.S0 = var25;
        String var27 = l0.G0(1011);
        j$e.T0 = var27;
        String var29 = l0.G0(1012);
        j$e.U0 = var29;
        String var31 = l0.G0(1013);
        j$e.V0 = var31;
        String var33 = l0.G0(1014);
        j$e.W0 = var33;
        String var35 = l0.G0(1015);
        j$e.X0 = var35;
        String var37 = l0.G0(1016);
        j$e.Y0 = var37;
        String var39 = l0.G0(1017);
        j$e.Z0 = var39;
        String var41 = l0.G0(1018);
        j$e.a1 = var41;
        return;
    }

    private j$e(j$e$a p0) {
        new m0(p0);
        boolean var2 = j$e$a.V(p0);
        new m0(p0).p0 = var2;
        boolean var4 = j$e$a.W(p0);
        new m0(p0).q0 = var4;
        boolean var6 = j$e$a.X(p0);
        new m0(p0).r0 = var6;
        boolean var8 = j$e$a.Y(p0);
        new m0(p0).s0 = var8;
        boolean var10 = j$e$a.Z(p0);
        new m0(p0).t0 = var10;
        boolean var12 = j$e$a.a0(p0);
        new m0(p0).u0 = var12;
        boolean var14 = j$e$a.b0(p0);
        new m0(p0).v0 = var14;
        boolean var16 = j$e$a.c0(p0);
        new m0(p0).w0 = var16;
        boolean var18 = j$e$a.d0(p0);
        new m0(p0).x0 = var18;
        boolean var20 = j$e$a.e0(p0);
        new m0(p0).y0 = var20;
        boolean var22 = j$e$a.f0(p0);
        new m0(p0).z0 = var22;
        boolean var24 = j$e$a.g0(p0);
        new m0(p0).A0 = var24;
        boolean var26 = j$e$a.h0(p0);
        new m0(p0).B0 = var26;
        boolean var28 = j$e$a.i0(p0);
        new m0(p0).C0 = var28;
        boolean var30 = j$e$a.j0(p0);
        new m0(p0).D0 = var30;
        SparseArray var32 = j$e$a.k0(p0);
        new m0(p0).E0 = var32;
        SparseBooleanArray var34 = j$e$a.l0(p0);
        new m0(p0).F0 = var34;
        return;
    }

    public j$e(j$e$a p0, j$a p1) {
        new j$e(p0);
        return;
    }

    public static String C() {
        return j$e.K0;
    }

    public static String D() {
        return j$e.W0;
    }

    public static String E() {
        return j$e.L0;
    }

    public static String F() {
        return j$e.M0;
    }

    public static String G() {
        return j$e.N0;
    }

    public static String H() {
        return j$e.O0;
    }

    public static SparseArray K(j$e p0) {
        return p0.E0;
    }

    public static SparseBooleanArray L(j$e p0) {
        return p0.F0;
    }

    private static boolean M(SparseBooleanArray p0, SparseBooleanArray p1) {
        int var1 = p0.size();
        int var2 = p1.size();
        if (var2 == var1) {
            // jump to target [offset 3]
        }
        return 0;
        if (0 >= var1) {
            // jump to target [offset 16]
        }
        int var10 = p0.keyAt(0);
        int var11 = p1.indexOfKey(var10);
        if (var11 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private static boolean N(SparseArray p0, SparseArray p1) {
        int var1 = p0.size();
        int var2 = p1.size();
        if (var2 == var1) {
            // jump to target [offset 3]
        }
        return 0;
        if (0 >= var1) {
            // jump to target [offset 35]
        }
        int var10 = p0.keyAt(0);
        int var11 = p1.indexOfKey(var10);
        if (var11 < 0) {
            // jump to target [offset 24]
        }
        Object var15 = p0.valueAt(0);
        Object var16 = p1.valueAt(var11);
        boolean var17 = j$e.O(var15, var16);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private static boolean O(Map p0, Map p1) {
        int var1 = p0.size();
        int var2 = p1.size();
        if (var2 == var1) {
            // jump to target [offset 3]
        }
        return 0;
        Set var7 = p0.entrySet();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 35]
        }
        Object var13 = var8.next();
        Object var14 = var13.getKey();
        boolean var15 = p1.containsKey(var14);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 16]
        }
        Object var19 = var13.getValue();
        Object var20 = p1.get(var14);
        boolean var21 = Objects.equals(var19, var20);
        if (var21 != null && var21 != 0) {
            // jump to target [offset -36]
        }
        return 0;
        return 1;
    }

    public static j$e Q(Bundle p0) {
        new j$e$a(p0, 0);
        j$e var2 = new j$e$a(p0, 0).m0();
        return var2;
    }

    @Deprecated
    public static j$e R(Context p0) {
        return j$e.G0;
    }

    private static int[] S(SparseBooleanArray p0) {
        int var1 = p0.size();
        int var2 = p0.size();
        if (0 >= var2) {
            // jump to target [offset 11]
        }
        int var6 = p0.keyAt(0);
        array[idx] = var6;
        return new int[var1];
    }

    private static void W(Bundle p0, SparseArray p1) {
        new ArrayList();
        new ArrayList();
        new SparseArray();
        int var4 = p1.size();
        if (0 >= var4) {
            // jump to target [offset 105]
        }
        int var8 = p1.keyAt(0);
        Object var9 = p1.valueAt(0);
        Set var10 = var9.entrySet();
        Iterator var11 = var10.iterator();
        boolean var12 = var11.hasNext();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 40]
        }
        Object var16 = var11.next();
        Object var17 = var16.getValue();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 9]
        }
        int var21 = new ArrayList().size();
        new SparseArray().put(var21, var17);
        Object var23 = var16.getKey();
        boolean var24 = new ArrayList().add(var23);
        Integer var25 = Integer.valueOf(var8);
        boolean var26 = new ArrayList().add(var25);
        int[] var27 = f.o(new ArrayList());
        p0.putIntArray(j$e.S0, var27);
        new k(0);
        ArrayList var30 = e.d(new ArrayList(), new k(0));
        p0.putParcelableArrayList(j$e.T0, var30);
        new c(1);
        SparseArray var33 = e.e(new SparseArray(), new c(1));
        p0.putSparseParcelableArray(j$e.U0, var33);
        return;
    }

    public static String c() {
        return j$e.X0;
    }

    public static String d() {
        return j$e.a1;
    }

    public static String e() {
        return j$e.Y0;
    }

    public static String f() {
        return j$e.P0;
    }

    public static String g() {
        return j$e.Q0;
    }

    public static String h() {
        return j$e.R0;
    }

    public static String i() {
        return j$e.Z0;
    }

    public static String j() {
        return j$e.V0;
    }

    public static String l() {
        return j$e.S0;
    }

    public static String m() {
        return j$e.I0;
    }

    public static String n() {
        return j$e.T0;
    }

    public static String o() {
        return j$e.U0;
    }

    public static String x() {
        return j$e.J0;
    }

    public m0$c I() {
        j$e$a var1 = this.P();
        return var1;
    }

    public Bundle J() {
        Bundle var1 = super.J();
        var1.putBoolean(j$e.I0, this.p0);
        var1.putBoolean(j$e.J0, this.q0);
        var1.putBoolean(j$e.K0, this.r0);
        var1.putBoolean(j$e.W0, this.s0);
        var1.putBoolean(j$e.L0, this.t0);
        var1.putBoolean(j$e.M0, this.u0);
        var1.putBoolean(j$e.N0, this.v0);
        var1.putBoolean(j$e.O0, this.w0);
        var1.putBoolean(j$e.X0, this.x0);
        var1.putBoolean(j$e.a1, this.y0);
        var1.putBoolean(j$e.Y0, this.z0);
        var1.putBoolean(j$e.P0, this.A0);
        var1.putBoolean(j$e.Q0, this.B0);
        var1.putBoolean(j$e.R0, this.C0);
        var1.putBoolean(j$e.Z0, this.D0);
        j$e.W(var1, this.E0);
        int[] var18 = j$e.S(this.F0);
        var1.putIntArray(j$e.V0, var18);
        return var1;
    }

    public j$e$a P() {
        new j$e$a(this, 0);
        return new j$e$a(this, 0);
    }

    public boolean T(int p0) {
        boolean var1 = this.F0.get(p0);
        return var1;
    }

    @Deprecated
    public j$g U(int p0, n1 p1) {
        Object var1 = this.E0.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        Object var5 = var1.get(p1);
        return var5;
        return 0;
    }

    @Deprecated
    public boolean V(int p0, n1 p1) {
        Object var1 = this.E0.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        boolean var5 = var1.containsKey(p1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 131]
        }
        Class var8 = p0.getClass();
        if (j$e.class == var8) {
            // jump to target [offset 4]
        }
        boolean var12 = super.equals(p0);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 113]
        }
        if (this.p0 != p0.p0) {
            // jump to target [offset 107]
        }
        if (this.q0 != p0.q0) {
            // jump to target [offset 101]
        }
        if (this.r0 != p0.r0) {
            // jump to target [offset 95]
        }
        if (this.s0 != p0.s0) {
            // jump to target [offset 89]
        }
        if (this.t0 != p0.t0) {
            // jump to target [offset 83]
        }
        if (this.u0 != p0.u0) {
            // jump to target [offset 77]
        }
        if (this.v0 != p0.v0) {
            // jump to target [offset 71]
        }
        if (this.w0 != p0.w0) {
            // jump to target [offset 65]
        }
        if (this.x0 != p0.x0) {
            // jump to target [offset 59]
        }
        if (this.y0 != p0.y0) {
            // jump to target [offset 53]
        }
        if (this.z0 != p0.z0) {
            // jump to target [offset 47]
        }
        if (this.A0 != p0.A0) {
            // jump to target [offset 41]
        }
        if (this.B0 != p0.B0) {
            // jump to target [offset 35]
        }
        if (this.C0 != p0.C0) {
            // jump to target [offset 29]
        }
        if (this.D0 != p0.D0) {
            // jump to target [offset 23]
        }
        boolean var61 = j$e.M(this.F0, p0.F0);
        if (var61 == null || var61 == 0) {
            // jump to target [offset 13]
        }
        boolean var65 = j$e.N(this.E0, p0.E0);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = super.hashCode();
        return var1;
    }
}
