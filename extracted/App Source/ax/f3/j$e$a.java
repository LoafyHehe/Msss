// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f3.j$e$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f3;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import ax.c3.n1;
import ax.j2.l0;
import ax.j2.m0;
import java.util.Set;

public final class j$e$a extends m0$c {

    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private final SparseArray U;
    private final SparseBooleanArray V;

    public j$e$a() {
        new m0$c();
        new SparseArray();
        new m0$c().U = new SparseArray();
        new SparseBooleanArray();
        new m0$c().V = new SparseBooleanArray();
        new m0$c().p0();
        return;
    }

    @Deprecated
    public j$e$a(Context p0) {
        new j$e$a();
        return;
    }

    private j$e$a(Bundle p0) {
        new m0$c(p0);
        new m0$c(p0).p0();
        String var3 = j$e.m();
        boolean var4 = p0.getBoolean(var3, j$e.G0.p0);
        j$e$a var5 = new m0$c(p0).G0(var4);
        String var6 = j$e.x();
        boolean var7 = p0.getBoolean(var6, j$e.G0.q0);
        j$e$a var8 = new m0$c(p0).A0(var7);
        String var9 = j$e.C();
        boolean var10 = p0.getBoolean(var9, j$e.G0.r0);
        j$e$a var11 = new m0$c(p0).B0(var10);
        String var12 = j$e.D();
        boolean var13 = p0.getBoolean(var12, j$e.G0.s0);
        j$e$a var14 = new m0$c(p0).z0(var13);
        String var15 = j$e.E();
        boolean var16 = p0.getBoolean(var15, j$e.G0.t0);
        j$e$a var17 = new m0$c(p0).E0(var16);
        String var18 = j$e.F();
        boolean var19 = p0.getBoolean(var18, j$e.G0.u0);
        j$e$a var20 = new m0$c(p0).u0(var19);
        String var21 = j$e.G();
        boolean var22 = p0.getBoolean(var21, j$e.G0.v0);
        j$e$a var23 = new m0$c(p0).v0(var22);
        String var24 = j$e.H();
        boolean var25 = p0.getBoolean(var24, j$e.G0.w0);
        j$e$a var26 = new m0$c(p0).s0(var25);
        String var27 = j$e.c();
        boolean var28 = p0.getBoolean(var27, j$e.G0.x0);
        j$e$a var29 = new m0$c(p0).t0(var28);
        String var30 = j$e.d();
        boolean var31 = p0.getBoolean(var30, j$e.G0.y0);
        j$e$a var32 = new m0$c(p0).w0(var31);
        String var33 = j$e.e();
        boolean var34 = p0.getBoolean(var33, j$e.G0.z0);
        j$e$a var35 = new m0$c(p0).C0(var34);
        String var36 = j$e.f();
        boolean var37 = p0.getBoolean(var36, j$e.G0.A0);
        j$e$a var38 = new m0$c(p0).F0(var37);
        String var39 = j$e.g();
        boolean var40 = p0.getBoolean(var39, j$e.G0.B0);
        j$e$a var41 = new m0$c(p0).S0(var40);
        String var42 = j$e.h();
        boolean var43 = p0.getBoolean(var42, j$e.G0.C0);
        j$e$a var44 = new m0$c(p0).y0(var43);
        String var45 = j$e.i();
        boolean var46 = p0.getBoolean(var45, j$e.G0.D0);
        j$e$a var47 = new m0$c(p0).x0(var46);
        new SparseArray();
        new m0$c(p0).U = new SparseArray();
        new m0$c(p0).Q0(p0);
        String var51 = j$e.j();
        int[] var52 = p0.getIntArray(var51);
        SparseBooleanArray var53 = new m0$c(p0).q0(var52);
        new m0$c(p0).V = var53;
        return;
    }

    public j$e$a(Bundle p0, j$a p1) {
        new j$e$a(p0);
        return;
    }

    private j$e$a(j$e p0) {
        new m0$c(p0);
        new m0$c(p0).F = p0.p0;
        new m0$c(p0).G = p0.q0;
        new m0$c(p0).H = p0.r0;
        new m0$c(p0).I = p0.s0;
        new m0$c(p0).J = p0.t0;
        new m0$c(p0).K = p0.u0;
        new m0$c(p0).L = p0.v0;
        new m0$c(p0).M = p0.w0;
        new m0$c(p0).N = p0.x0;
        new m0$c(p0).O = p0.y0;
        new m0$c(p0).P = p0.z0;
        new m0$c(p0).Q = p0.A0;
        new m0$c(p0).R = p0.B0;
        new m0$c(p0).S = p0.C0;
        new m0$c(p0).T = p0.D0;
        SparseArray var17 = j$e.K(p0);
        SparseArray var18 = j$e$a.o0(var17);
        new m0$c(p0).U = var18;
        SparseBooleanArray var20 = j$e.L(p0);
        SparseBooleanArray var21 = var20.clone();
        new m0$c(p0).V = var21;
        return;
    }

    public j$e$a(j$e p0, j$a p1) {
        new j$e$a(p0);
        return;
    }

    private void Q0(Bundle p0) {
        String var1 = j$e.l();
        int[] var2 = p0.getIntArray(var1);
        String var3 = j$e.n();
        ArrayList var4 = p0.getParcelableArrayList(var3);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 7]
        }
        x var8 = x.z();
        new Object();
        x var10 = e.b(new Object(), var8);
        String var11 = j$e.o();
        SparseArray var12 = p0.getSparseParcelableArray(var11);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 8]
        }
        new SparseArray();
        new m(0);
        SparseArray var18 = e.c(new m(0), new SparseArray());
        if (var2 == null || var2 == 0) {
            // jump to target [offset 33]
        }
        int var22 = var10.size();
        if (new m(0) == var22) {
            // jump to target [offset 3]
        }
        if (0 >= new m(0)) {
            // jump to target [offset 22]
        }
        Object var29 = var10.get(0);
        Object var30 = var18.get(0);
        j$e$a var31 = this.P0(var2[idx], var29, var30);
        return;
    }

    public static boolean V(j$e$a p0) {
        return p0.F;
    }

    public static boolean W(j$e$a p0) {
        return p0.G;
    }

    public static boolean X(j$e$a p0) {
        return p0.H;
    }

    public static boolean Y(j$e$a p0) {
        return p0.I;
    }

    public static boolean Z(j$e$a p0) {
        return p0.J;
    }

    public static boolean a0(j$e$a p0) {
        return p0.K;
    }

    public static boolean b0(j$e$a p0) {
        return p0.L;
    }

    public static boolean c0(j$e$a p0) {
        return p0.M;
    }

    public static boolean d0(j$e$a p0) {
        return p0.N;
    }

    public static boolean e0(j$e$a p0) {
        return p0.O;
    }

    public static boolean f0(j$e$a p0) {
        return p0.P;
    }

    public static boolean g0(j$e$a p0) {
        return p0.Q;
    }

    public static boolean h0(j$e$a p0) {
        return p0.R;
    }

    public static boolean i0(j$e$a p0) {
        return p0.S;
    }

    public static boolean j0(j$e$a p0) {
        return p0.T;
    }

    public static SparseArray k0(j$e$a p0) {
        return p0.U;
    }

    public static SparseBooleanArray l0(j$e$a p0) {
        return p0.V;
    }

    private static SparseArray o0(SparseArray p0) {
        new SparseArray();
        int var2 = p0.size();
        if (0 >= var2) {
            // jump to target [offset 23]
        }
        int var6 = p0.keyAt(0);
        Object var7 = p0.valueAt(0);
        new HashMap(var7);
        new SparseArray().put(var6, new HashMap(var7));
        return new SparseArray();
    }

    private void p0() {
        this.F = 1;
        this.G = 0;
        this.H = 1;
        this.I = 0;
        this.J = 1;
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.N = 0;
        this.O = 1;
        this.P = 1;
        this.Q = 1;
        this.R = 0;
        this.S = 1;
        this.T = 0;
        return;
    }

    private SparseBooleanArray q0(int[] p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 8]
        }
        new SparseBooleanArray();
        return new SparseBooleanArray();
        new SparseBooleanArray(r1);
        if (0 >= r1) {
            // jump to target [offset 11]
        }
        new SparseBooleanArray(r1).append(new SparseBooleanArray()[idx], 1);
        return new SparseBooleanArray(r1);
    }

    public j$e$a A0(boolean p0) {
        this.G = p0;
        return this;
    }

    public j$e$a B0(boolean p0) {
        this.H = p0;
        return this;
    }

    public j$e$a C0(boolean p0) {
        this.P = p0;
        return this;
    }

    public j$e$a D0(Set p0) {
        m0$c var1 = super.L(p0);
        return this;
    }

    public j$e$a E0(boolean p0) {
        this.J = p0;
        return this;
    }

    public m0 F() {
        j$e var1 = this.m0();
        return var1;
    }

    public j$e$a F0(boolean p0) {
        this.Q = p0;
        return this;
    }

    public m0$c G(int p0) {
        j$e$a var1 = this.n0(p0);
        return var1;
    }

    public j$e$a G0(boolean p0) {
        this.F = p0;
        return this;
    }

    public j$e$a H0(int p0) {
        m0$c var1 = super.M(p0);
        return this;
    }

    public j$e$a I0(l0 p0) {
        m0$c var1 = super.N(p0);
        return this;
    }

    public j$e$a J0(String p0) {
        m0$c var1 = super.O(p0);
        return this;
    }

    public j$e$a K0(String[] p0) {
        m0$c var1 = super.P(p0);
        return this;
    }

    public m0$c L(Set p0) {
        j$e$a var1 = this.D0(p0);
        return var1;
    }

    public j$e$a L0(String p0) {
        m0$c var1 = super.Q(p0);
        return this;
    }

    public m0$c M(int p0) {
        j$e$a var1 = this.H0(p0);
        return var1;
    }

    public j$e$a M0(String[] p0) {
        m0$c var1 = super.R(p0);
        return this;
    }

    public m0$c N(l0 p0) {
        j$e$a var1 = this.I0(p0);
        return var1;
    }

    public j$e$a N0(int p0) {
        m0$c var1 = super.S(p0);
        return this;
    }

    public j$e$a O0(boolean p0) {
        m0$c var1 = super.T(p0);
        return this;
    }

    public m0$c P(String[] p0) {
        j$e$a var1 = this.K0(p0);
        return var1;
    }

    @Deprecated
    public j$e$a P0(int p0, n1 p1, j$g p2) {
        Object var1 = this.U.get(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 12]
        }
        new HashMap();
        this.U.put(p0, new HashMap());
        boolean var7 = new HashMap().containsKey(p1);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 13]
        }
        Object var11 = new HashMap().get(p1);
        boolean var12 = Objects.equals(var11, p2);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        return this;
        Object var17 = new HashMap().put(p1, p2);
        return this;
    }

    public m0$c Q(String p0) {
        j$e$a var1 = this.L0(p0);
        return var1;
    }

    public m0$c R(String[] p0) {
        j$e$a var1 = this.M0(p0);
        return var1;
    }

    public j$e$a R0(int p0, boolean p1) {
        m0$c var1 = super.U(p0, p1);
        return this;
    }

    public m0$c S(int p0) {
        j$e$a var1 = this.N0(p0);
        return var1;
    }

    public j$e$a S0(boolean p0) {
        this.R = p0;
        return this;
    }

    public m0$c U(int p0, boolean p1) {
        j$e$a var1 = this.R0(p0, p1);
        return var1;
    }

    public j$e m0() {
        new j$e(this, 0);
        return new j$e(this, 0);
    }

    public j$e$a n0(int p0) {
        m0$c var1 = super.G(p0);
        return this;
    }

    public j$e$a r0(m0 p0) {
        m0$c var1 = super.K(p0);
        return this;
    }

    public j$e$a s0(boolean p0) {
        this.M = p0;
        return this;
    }

    public j$e$a t0(boolean p0) {
        this.N = p0;
        return this;
    }

    public j$e$a u0(boolean p0) {
        this.K = p0;
        return this;
    }

    public j$e$a v0(boolean p0) {
        this.L = p0;
        return this;
    }

    public j$e$a w0(boolean p0) {
        this.O = p0;
        return this;
    }

    public j$e$a x0(boolean p0) {
        this.T = p0;
        return this;
    }

    public j$e$a y0(boolean p0) {
        this.S = p0;
        return this;
    }

    public j$e$a z0(boolean p0) {
        this.I = p0;
        return this;
    }
}
