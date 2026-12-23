// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.widget.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import ax.l6.i;
import ax.n7.d;
import ax.p7.m;
import ax.t7.x;
import ax.u6.q;
import ax.x6.o0;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

public class a extends ArrayAdapter {

    private static ColorStateList Z0;
    private static ColorStateList a1;
    private boolean A0;
    private int B0;
    private i C0;
    private boolean D0;
    private int E0;
    private String F0;
    private int G0;
    private int H0;
    private boolean I0;
    private boolean J0;
    private int K0;
    private int L0;
    private boolean M0;
    private AdapterView$OnItemClickListener N0;
    private boolean O0;
    private TreeMap P0;
    private boolean Q0;
    private Date R0;
    private Date S0;
    private String T0;
    private boolean U0;
    private int V0;
    private m W0;
    private Context X;
    private Set X0;
    private boolean Y;
    private boolean Y0;
    private k Z;
    private d n0;
    private int o0;
    private int p0;
    private final Object q;
    private boolean q0;
    private boolean r0;
    private boolean s0;
    private long t0;
    private long u0;
    private x v0;
    private boolean w0;
    private boolean x0;
    private boolean y0;
    private boolean z0;

    public a(Context p0, List p1, k p2, d p3, int p4, x p5, boolean p6, boolean p7) {
        super(p0, 0, p1);
        Object var1 = new Object();
        this.q = var1;
        this.q0 = false;
        this.r0 = false;
        this.s0 = false;
        this.x0 = false;
        this.z0 = false;
        TreeMap var2 = new TreeMap();
        this.P0 = var2;
        this.X = p0;
        int var3 = j.h(p0);
        this.V0 = var3;
        m var4 = m.e(p0);
        this.W0 = var4;
        this.Z = p2;
        this.n0 = p3;
        this.v0 = p5;
        this.z0 = p6;
        i var5 = p2.S();
        this.C0 = var5;
        this.O0 = p7;
        boolean var6 = l.J();
        this.Y0 = var6;
        boolean var7 = i.e0(this.C0);
        if (!var7) {
            boolean var8 = i.Z(this.C0);
            if (!var8) {
                if (this.C0 != i.B0) { break; }
            }
        }
        this.D0 = true;
        if (a.a1 == null) {
            ColorStateList var9 = b.c(p0, 2131100726);
            a.a1 = var9;
            ColorStateList var10 = b.c(p0, 2131100727);
            a.Z0 = var10;
        }
        this.k0();
        this.t0(p4);
        this.d0();
        return;
    }

    public static boolean A(a p0) {
        return p0.Q0;
    }

    public static boolean B(a p0) {
        return p0.U0;
    }

    public static int C(a p0) {
        return p0.V0;
    }

    public static k D(a p0) {
        return p0.Z;
    }

    public static boolean E(a p0) {
        return p0.I0;
    }

    public static boolean F(a p0) {
        boolean var1 = p0.e0();
        return var1;
    }

    public static boolean G(a p0) {
        return p0.q0;
    }

    public static long H(a p0) {
        return p0.u0;
    }

    public static long I(a p0) {
        return p0.t0;
    }

    public static String J(a p0) {
        return p0.T0;
    }

    private boolean J0() {
        if (this.o0 == 2) {
            return true;
        }
        return false;
    }

    public static String K(a p0) {
        return p0.F0;
    }

    public static int L(a p0) {
        return p0.G0;
    }

    public static int M(a p0, int p1) {
        p0.G0 = p1;
        return p1;
    }

    public static Context N(a p0) {
        return p0.X;
    }

    public static boolean O(a p0) {
        return p0.O0;
    }

    private void P() {
        this.P0.clear();
        int var1 = this.getCount();
        if (0 < var1) {
            Object var2 = this.getItem(0);
            if (0 != 0) {
                boolean var3 = this.i0(var2, null);
                if (var3) { break; }
            }
            if (-1 >= 0) {
                if (-1 >= 0) {
                    Integer var4 = Integer.valueOf(-1);
                    q var5 = new q(-1, -1, null);
                    Object var6 = this.P0.put(var4, var5);
                }
            }
            String var7 = this.V(var2);
            continue;
        }
        if (-1 >= 0) {
            if (-1 >= 0) {
                Integer var8 = Integer.valueOf(-1);
                q var9 = new q(-1, -1, null);
                Object var10 = this.P0.put(var8, var9);
            }
        }
        return;
    }

    private String V(j p0) {
        if ((p0 instanceof r)) {
            String var1 = p0.s();
            return var1;
        }
        if (this.B0 == 1) {
            String var2 = p0.y(this.V0);
            return var2;
        }
        if (this.B0 == 2) {
            String var3 = p0.r();
            return var3;
        }
        return null;
    }

    private Drawable W(j p0, boolean p1, int p2) {
        if (p1) {
            boolean var1 = this.f0(this.o0);
            if (var1) {
                Context var2 = this.getContext();
                i var3 = p0.G();
                Drawable var4 = b.i(var2, var3);
                return var4;
            }
            Context var5 = this.getContext();
            if (p2 != 0) {
            } else {
            }
            boolean var6 = this.J0();
            Drawable var7 = b.g(var5, p0, false, var6);
            return var7;
        }
        if (this.o0 == 2) {
            Context var8 = this.getContext();
            Drawable var9 = p0.D(var8);
            return var9;
        }
        if (this.o0 == 10) {
            Context var10 = this.getContext();
            Drawable var11 = p0.D(var10);
            Context var12 = this.getContext();
            int var13 = v.e(var12, 4);
            InsetDrawable var14 = new InsetDrawable(var11, var13);
            return var14;
        }
        if (this.o0 != 12) {
            if (this.o0 == 16) {
            } else {
                Context var15 = this.getContext();
                Drawable var16 = p0.P(var15);
                return var16;
            }
        }
        Context var17 = this.getContext();
        Drawable var18 = p0.D(var17);
        Context var19 = this.getContext();
        int var20 = v.e(var19, 8);
        InsetDrawable var21 = new InsetDrawable(var18, var20);
        return var21;
    }

    private int Y() {
        if (this.o0 != 0) {
            if (this.o0 != 1) {
                if (this.o0 != 2) {
                    if (this.o0 != 3) {
                        if (this.o0 != 10) {
                            if (this.o0 != 12) {
                                if (this.o0 == 16) { break; }
                                if (this.o0 == 20) { break; }
                                return 0;
                            }
                            return 2131558542;
                        }
                        return 2131558543;
                    }
                    return 2131558698;
                }
                return 2131558545;
            }
        }
        if (this.A0) {
            return 2131558552;
        }
        return 2131558547;
    }

    public static int b(a p0) {
        return p0.p0;
    }

    public static int c(a p0) {
        return p0.o0;
    }

    public static boolean d(a p0) {
        return p0.M0;
    }

    private void d0() {
        if (this.C0 == i.N0) {
            this.A0 = true;
            this.B0 = 1;
            return;
        }
        if (this.C0 != i.u1) {
            if (this.C0 == i.v1) {
            } else {
                this.A0 = false;
                this.B0 = 0;
                return;
            }
        }
        this.A0 = true;
        this.B0 = 3;
        return;
    }

    public static AdapterView$OnItemClickListener e(a p0) {
        return p0.N0;
    }

    private boolean e0() {
        if (this.o0 != 2) {
            if (this.o0 == 16) {
            } else {
                return false;
            }
        }
        return true;
    }

    public static boolean f(a p0) {
        return p0.s0;
    }

    private boolean f0(int p0) {
        if (p0 != 10) {
            if (p0 != 12) {
                if (p0 == 16) {
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean g(a p0) {
        return p0.Y0;
    }

    private boolean g0(j p0) {
        if (this.X0 != null) {
            String var1 = p0.s();
            boolean var2 = this.X0.contains(var1);
            return var2;
        }
        return false;
    }

    public static i h(a p0) {
        return p0.C0;
    }

    private boolean h0(long p0, long p1) {
        if (this.R0 == null) {
            Date var1 = new Date();
            this.R0 = var1;
        }
        if (this.S0 == null) {
            Date var2 = new Date();
            this.S0 = var2;
        }
        this.R0.setTime(p0, r3);
        this.S0.setTime(p1, r5);
        int var3 = this.R0.getYear();
        int var4 = this.S0.getYear();
        if (var3 == var4) {
            int var5 = this.R0.getMonth();
            int var6 = this.S0.getMonth();
            if (var5 == var6) {
                int var7 = this.R0.getDate();
                int var8 = this.S0.getDate();
                if (var7 == var8) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i(a p0) {
        return p0.D0;
    }

    private boolean i0(j p0, j p1) {
        if ((p0 instanceof r)) {
            if (this.B0 == 3) {
            } else {
            }
            b.d(false);
            int var1 = p0.q1();
            int var2 = p1.q1();
            if (var1 == var2) {
                return true;
            }
            return false;
        }
        if (this.B0 == 1) {
            long var3 = p0.j();
            long var4 = p1.j();
            boolean var5 = this.h0(var3, this.B0, var4, p1);
            return var5;
        }
        if (this.B0 == 2) {
            String var6 = p0.r();
            String var7 = p1.r();
            boolean var8 = var6.equals(var7);
            return var8;
        }
        b.f();
        return true;
    }

    public static Drawable j(a p0, j p1, boolean p2, int p3) {
        Drawable var1 = p0.W(p1, p2, p3);
        return var1;
    }

    public static int k(a p0) {
        return p0.E0;
    }

    public static int l(a p0) {
        return p0.H0;
    }

    public static boolean m(a p0) {
        return p0.x0;
    }

    public static ColorStateList n() {
        return a.a1;
    }

    public static ColorStateList o() {
        return a.Z0;
    }

    public static x p(a p0) {
        return p0.v0;
    }

    public static boolean q(a p0) {
        return p0.r0;
    }

    public static boolean r(a p0) {
        return p0.y0;
    }

    public static m s(a p0) {
        return p0.W0;
    }

    public static int t(a p0) {
        return p0.K0;
    }

    public static int u(a p0) {
        return p0.L0;
    }

    public static boolean v(a p0) {
        return p0.w0;
    }

    public static boolean w(a p0, j p1) {
        boolean var1 = p0.g0(p1);
        return var1;
    }

    public static boolean x(a p0) {
        return p0.A0;
    }

    public static TreeMap y(a p0) {
        return p0.P0;
    }

    public static boolean z(a p0) {
        return p0.z0;
    }

    public void A0() {
        this.r0 = true;
        return;
    }

    public boolean B0() {
        if (this.J0) {
            boolean var1 = this.e0();
            if (!var1) {
            } else {
                return false;
            }
        }
        return true;
    }

    public void C0(boolean p0) {
        this.s0 = p0;
        return;
    }

    public void D0(boolean p0) {
        this.y0 = p0;
        return;
    }

    public void E0(boolean p0) {
        this.x0 = p0;
        return;
    }

    public boolean F0(List p0, View p1, int p2, int p3, int p4) {
        boolean var1 = t.L0();
        if (!var1) {
            return false;
        }
        int var2 = this.getCount();
        if (p2 >= var2) {
            StringBuilder var3 = d.i("index : ", p2, ",count:");
            int var4 = this.getCount();
            var3.append(var4);
            String var5 = var3.toString();
            Exception var6 = new Exception(var5);
            d.d("start darg", var6);
            return false;
        }
        Object var7 = this.getItem(p2);
        if (var7 == null) {
            return false;
        }
        if (p0 == null) {
            return false;
        }
        if (p1 == null) {
            return false;
        }
        boolean var8 = s.a(p0);
        if (!var8) {
            return false;
        }
        ClipData var9 = s.b(p0, var7);
        a$a var10 = new a$a(this, p1, p3, p4);
        e var11 = new e(true);
        boolean var12 = p1.startDragAndDrop(var9, var10, var11, 257);
        return true;
    }

    public void G0() {
        int var1 = j.h(this.X);
        if (this.V0 != var1) {
            this.V0 = var1;
            this.notifyDataSetChanged();
        }
        return;
    }

    public void H0() {
        boolean var1 = l.J();
        if (this.Y0 == var1) {
            return;
        }
        this.Y0 = var1;
        this.notifyDataSetChanged();
        return;
    }

    public boolean I0() {
        if (this.Q0) {
            if (this.A0) {
                return true;
            }
        }
        return false;
    }

    public void Q() {
        this.q0 = false;
        this.r0 = false;
        this.t0 = 0L;
        this.u0 = 0L;
        return;
    }

    public int R(int p0, String p1) {
        if (p0 < 0) {
        }
        int var1 = this.getCount();
        if (0 < var1) {
            Object var2 = this.getItem(0);
            String var3 = var2.s();
            if (var3 != null) {
                String var4 = var3.toLowerCase();
                String var5 = p1.toLowerCase();
                boolean var6 = var4.startsWith(var5);
                if (var6) {
                    return 0;
                } else {
                    continue;
                    if (0 < 0) {
                        int var8 = this.getCount();
                        if (0 < var8) {
                            Object var9 = this.getItem(0);
                            String var10 = var9.s();
                            if (var10 != null) {
                                String var11 = var10.toLowerCase();
                                String var12 = p1.toLowerCase();
                                boolean var13 = var11.startsWith(var12);
                                if (!var13) { break; }
                                return 0;
                            }
                            continue;
                        }
                    }
                    return -1;
                }
            }
        }
        throw var7;
    }

    public ArrayList S() {
        ArrayList var1 = new ArrayList();
        int var2 = this.getCount();
        if (0 < var2) {
            Object var3 = this.getItem(0);
            boolean var4 = var1.add(var3);
            continue;
        } else {
            return var1;
        }
        throw var5;
    }

    public int T(String p0) {
        int var1 = this.getCount();
        if (0 < var1) {
            Object var2 = this.getItem(0);
            String var3 = var2.s();
            if (var3 != null) {
                boolean var4 = var3.equals(p0);
                if (var4) {
                    return 0;
                } else {
                    continue;
                    return -1;
                }
            }
        }
        throw var5;
    }

    public ArrayList U() {
        ArrayList var1 = new ArrayList();
        int var2 = this.getCount();
        if (0 < var2) {
            Object var3 = this.getItem(0);
            boolean var4 = d0.F(var3, true);
            if (var4) {
                boolean var5 = var1.add(var3);
            } else {
                continue;
                return var1;
            }
        }
        throw var6;
    }

    public int X() {
        return this.p0;
    }

    public q Z(int p0) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.P0.get(var1);
        if (var2 == null) {
            Integer var3 = Integer.valueOf(p0);
            Object var4 = this.P0.floorKey(var3);
            if (var4 == null) {
                StringBuilder var5 = d.i("position : ", p0, ":");
                int var6 = this.getCount();
                var5.append(var6);
                String var7 = var5.toString();
                b.g(var7);
                return null;
            }
            Object var8 = this.P0.get(var4);
            return var8;
        }
        return var2;
    }

    public j a0(j p0) {
        String var1 = p0.v();
        String var2 = h1.l(var1);
        int var3 = this.getCount();
        if (0 < var3) {
            Object var4 = this.getItem(0);
            if (var4 != null) {
                String var5 = var4.v();
                boolean var6 = var5.startsWith(var2);
                if (var6) {
                    String var7 = var4.r();
                    boolean var8 = d0.Y(var7);
                    if (var8) {
                        StringBuilder var9 = new StringBuilder();
                        var9.append(var2);
                        var9.append(".");
                        var9.append(var7);
                        String var10 = var9.toString();
                        String var11 = var4.v();
                        boolean var12 = var11.equals(var10);
                        if (var12) {
                            return var4;
                        } else {
                            continue;
                            return null;
                        }
                    }
                }
            }
        }
        throw var13;
    }

    public void addAll(Collection p0) {
        super.addAll(p0);
        if (this.A0) {
            this.P();
        }
        return;
        throw var1;
    }

    public d b0() {
        return this.n0;
    }

    public boolean c0(String p0) {
        int var1 = this.getCount();
        if (0 < var1) {
            Object var2 = this.getItem(0);
            String var3 = var2.v();
            Object var4 = this.getItem(0);
            i var5 = var4.G();
            boolean var6 = var5.O();
            if (var6) {
                boolean var7 = var3.equalsIgnoreCase(p0);
                if (!var7) { break; }
                return true;
            } else {
                boolean var9 = var3.equals(p0);
                if (var9) {
                    return true;
                }
                continue;
                return false;
            }
        }
        throw var8;
    }

    public void clear() {
        super.clear();
        if (this.A0) {
            this.P();
        }
        return;
        throw var1;
    }

    public View getView(int p0, View p1, ViewGroup p2) {
        if (p1 == null) {
            LayoutInflater var1 = LayoutInflater.from(this.X);
            int var2 = this.Y();
            View var3 = var1.inflate(var2, p2, false);
            a$c var4 = new a$c(this, var3, p2);
            var3.setTag(var4);
        } else {
            Object var5 = p1.getTag();
        }
        Object var6 = this.getItem(p0);
        var5.z(var6, p0);
        return p1;
        b var8 = c.h();
        b var9 = var8.f();
        b var10 = var9.d("!! INDEX OUT OF BOUND !!");
        b var11 = var10.l(var7);
        var11.h();
        return p1;
    }

    public boolean j0() {
        return this.Y;
    }

    public void k0() {
        int var1 = b.b(this.X, 2131100826);
        this.E0 = var1;
        int var2 = b.b(this.X, 2131100501);
        this.K0 = var2;
        int var3 = u.n(this.X);
        this.L0 = var3;
        return;
    }

    public void l0(boolean p0) {
        this.M0 = p0;
        return;
    }

    public void m0(long p0, long p1) {
        this.q0 = true;
        this.r0 = true;
        this.t0 = p0;
        this.u0 = p1;
        return;
    }

    public void n0(Set p0) {
        this.X0 = p0;
        return;
    }

    public void o0(boolean p0) {
        this.J0 = p0;
        return;
    }

    public void p0(String p0) {
        this.T0 = p0;
        return;
    }

    public void q0(String p0) {
        this.F0 = p0;
        return;
    }

    public void r0(int p0) {
        this.p0 = p0;
        return;
    }

    public void s0(boolean p0) {
        this.w0 = p0;
        return;
    }

    public void t0(int p0) {
        this.o0 = p0;
        boolean var1 = this.f0(p0);
        if (var1) {
            Context var2 = this.getContext();
            int var3 = v.e(var2, 1);
            this.H0 = var3;
        } else {
            Context var4 = this.getContext();
            int var5 = v.e(var4, 0);
            this.H0 = var5;
        }
        this.notifyDataSetChanged();
        return;
    }

    public void u0(AdapterView$OnItemClickListener p0) {
        this.N0 = p0;
        return;
    }

    public void v0(boolean p0) {
        if (this.Y != p0) {
        } else {
        }
        this.Y = p0;
        if (0 != 0) {
            if (!p0) {
                this.notifyDataSetChanged();
            }
        }
        return;
    }

    public void w0(boolean p0, int p1) {
        this.A0 = p0;
        if (p0) {
            this.B0 = p1;
            this.P();
            return;
        }
        this.B0 = 0;
        this.P0.clear();
        return;
    }

    public void x0(boolean p0) {
        this.U0 = p0;
        return;
    }

    public void y0(o0 p0, String p1) {
        i var1 = p0.d();
        boolean var2 = i.x0(var1);
        if (var2) {
            Context var3 = this.getContext();
            a var4 = a.e(var3);
            boolean var5 = var4.m();
            if (!var5) {
                this.I0 = false;
                return;
            }
            i var6 = p0.d();
            int var7 = p0.b();
            boolean var8 = e.i(this.X, var6, var7, p1, false);
            if (!var8) {
                this.I0 = false;
                return;
            }
            this.I0 = true;
            return;
        }
        this.I0 = true;
        return;
    }

    public void z0(boolean p0) {
        if (this.A0) {
            this.Q0 = p0;
            return;
        }
        this.Q0 = false;
        return;
    }
}
