// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        Object var2 = new Object();
        this.q = var2;
        this.q0 = 0;
        this.r0 = 0;
        this.s0 = 0;
        this.x0 = 0;
        this.z0 = 0;
        TreeMap var9 = new TreeMap();
        this.P0 = var9;
        this.X = p0;
        int var12 = j.h(p0);
        this.V0 = var12;
        m var14 = m.e(p0);
        this.W0 = var14;
        this.Z = p2;
        this.n0 = p3;
        this.v0 = p5;
        this.z0 = p6;
        i var20 = p2.S();
        this.C0 = var20;
        this.O0 = p7;
        boolean var23 = l.J();
        this.Y0 = var23;
        boolean var25 = i.e0(this.C0);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 16]
        }
        boolean var29 = i.Z(this.C0);
        if (var29 != null && var29 != 0) {
            // jump to target [offset 8]
        }
        if (this.C0 != i.B0) {
            // jump to target [offset 3]
        }
        this.D0 = 1;
        if (a.a1 != null && a.a1 != 0) {
            // jump to target [offset 20]
        }
        ColorStateList var40 = b.c(p0, 2131100726);
        a.a1 = var40;
        ColorStateList var42 = b.c(p0, 2131100727);
        a.Z0 = var42;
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
        if (this.o0 != 2) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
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
        int var2 = this.getCount();
        if (0 >= var2) {
            // jump to target [offset 46]
        }
        Object var6 = this.getItem(0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 8]
        }
        boolean var10 = this.i0(var6, 0);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 26]
        }
        if (-1 < 0) {
            // jump to target [offset 18]
        }
        if (-1 < 0) {
            // jump to target [offset 16]
        }
        Integer var20 = Integer.valueOf(-1);
        q var21 = new q(-1, -1, 0);
        Object var22 = this.P0.put(var20, var21);
        String var23 = this.V(var6);
        if (0 < 0) {
            // jump to target [offset 18]
        }
        if (0 < 0) {
            // jump to target [offset 16]
        }
        Integer var30 = Integer.valueOf(0);
        q var31 = new q(0, 0, var23);
        Object var32 = this.P0.put(var30, var31);
        return;
    }

    private String V(j p0) {
        if ((p0 instanceof r) == null || (p0 instanceof r) == 0) {
            // jump to target [offset 7]
        }
        String var4 = p0.s();
        return var4;
        if (this.B0 != 1) {
            // jump to target [offset 9]
        }
        String var9 = var4.y(this.V0);
        return var9;
        if (this.V0 != 2) {
            // jump to target [offset 7]
        }
        String var14 = var9.r();
        return var14;
        return 0;
    }

    private Drawable W(j p0, boolean p1, int p2) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 39]
        }
        boolean var4 = this.f0(this.o0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 15]
        }
        Context var8 = this.getContext();
        i var9 = p0.G();
        Drawable var10 = b.i(var8, var9);
        return var10;
        Context var12 = this.getContext();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 4]
        }
        boolean var16 = this.J0();
        Drawable var17 = b.g(var12, var10, 0, var16);
        return var17;
        if (var16 != 2) {
            // jump to target [offset 11]
        }
        Context var22 = this.getContext();
        Drawable var23 = var17.D(var22);
        return var23;
        if (var16 != 10) {
            // jump to target [offset 25]
        }
        Context var28 = this.getContext();
        Drawable var29 = var23.D(var28);
        Context var30 = this.getContext();
        int var31 = v.e(var30, 4);
        InsetDrawable var32 = new InsetDrawable(var29, var31);
        return var32;
        if (4 == 12) {
            // jump to target [offset 16]
        }
        if (4 != 16) {
            // jump to target [offset 3]
        }
        Context var40 = this.getContext();
        Drawable var41 = var29.P(var40);
        return var41;
        Context var43 = this.getContext();
        Drawable var44 = var41.D(var43);
        Context var45 = this.getContext();
        int var46 = v.e(var45, 8);
        InsetDrawable var47 = new InsetDrawable(var44, var46);
        return var47;
    }

    private int Y() {
        if (this.o0 == null || this.o0 == 0) {
            // jump to target [offset 45]
        }
        if (this.o0 == 1) {
            // jump to target [offset 42]
        }
        if (this.o0 == 2) {
            // jump to target [offset 35]
        }
        if (this.o0 == 3) {
            // jump to target [offset 28]
        }
        if (this.o0 == 10) {
            // jump to target [offset 20]
        }
        if (this.o0 == 12) {
            // jump to target [offset 12]
        }
        if (this.o0 == 16) {
            // jump to target [offset 8]
        }
        if (this.o0 == 20) {
            // jump to target [offset 20]
        }
        return 0;
        return 2131558542;
        return 2131558543;
        return 2131558698;
        return 2131558545;
        if (this.A0 == null || this.A0 == 0) {
            // jump to target [offset 6]
        }
        return 2131558552;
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
        if (this.C0 != i.N0) {
            // jump to target [offset 7]
        }
        this.A0 = 1;
        this.B0 = 1;
        return;
        if (this.C0 == i.u1) {
            // jump to target [offset 13]
        }
        if (this.C0 != i.v1) {
            // jump to target [offset 3]
        }
        this.A0 = 0;
        this.B0 = 0;
        return;
        this.A0 = 1;
        this.B0 = 3;
        return;
    }

    public static AdapterView$OnItemClickListener e(a p0) {
        return p0.N0;
    }

    private boolean e0() {
        if (this.o0 == 2) {
            // jump to target [offset 9]
        }
        if (this.o0 != 16) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean f(a p0) {
        return p0.s0;
    }

    private boolean f0(int p0) {
        if (p0 == 10) {
            // jump to target [offset 13]
        }
        if (p0 == 12) {
            // jump to target [offset 9]
        }
        if (p0 != 16) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean g(a p0) {
        return p0.Y0;
    }

    private boolean g0(j p0) {
        if (this.X0 == null || this.X0 == 0) {
            // jump to target [offset 11]
        }
        String var4 = p0.s();
        boolean var5 = this.X0.contains(var4);
        return var5;
        return 0;
    }

    public static i h(a p0) {
        return p0.C0;
    }

    private boolean h0(long p0, long p1) {
        if (this.R0 != null && this.R0 != 0) {
            // jump to target [offset 9]
        }
        Date var4 = new Date();
        this.R0 = var4;
        if (this.S0 != null && this.S0 != 0) {
            // jump to target [offset 9]
        }
        Date var9 = new Date();
        this.S0 = var9;
        this.R0.setTime(p0, r3);
        this.S0.setTime(p1, r5);
        int var13 = this.R0.getYear();
        int var14 = this.S0.getYear();
        if (var13 != var14) {
            // jump to target [offset 32]
        }
        int var18 = this.R0.getMonth();
        int var19 = this.S0.getMonth();
        if (var18 != var19) {
            // jump to target [offset 18]
        }
        int var23 = this.R0.getDate();
        int var24 = this.S0.getDate();
        if (var23 != var24) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean i(a p0) {
        return p0.D0;
    }

    private boolean i0(j p0, j p1) {
        if ((p0 instanceof r) == null || (p0 instanceof r) == 0) {
            // jump to target [offset 28]
        }
        if (this.B0 != 3) {
            // jump to target [offset 4]
        }
        b.d(0);
        int var8 = p0.q1();
        int var9 = p1.q1();
        if (var8 != var9) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        if (this.B0 != 1) {
            // jump to target [offset 15]
        }
        long var18 = var8.j();
        long var19 = var9.j();
        boolean var20 = this.h0(var18, this.B0, var19, var9);
        return var20;
        if (this.B0 != 2) {
            // jump to target [offset 15]
        }
        String var25 = var20.r();
        String var26 = var9.r();
        boolean var27 = var25.equals(var26);
        return var27;
        b.f();
        return 1;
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
        this.r0 = 1;
        return;
    }

    public boolean B0() {
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = this.e0();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var6 = this.getCount();
        if (p2 < var6) {
            // jump to target [offset 32]
        }
        StringBuilder var10 = d.i("index : ", p2, ",count:");
        int var11 = this.getCount();
        StringBuilder var12 = var10.append(var11);
        String var13 = var10.toString();
        Exception var14 = new Exception(var13);
        d.d("start darg", var14);
        return 0;
        Object var17 = this.getItem(var11);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (var14 != null && var14 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if ("start darg" != null && "start darg" != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var30 = s.a(var14);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        ClipData var35 = s.b(var14, var17);
        a$a var36 = new a$a(this, "start darg", ",count:", p4);
        e var37 = new e(1);
        boolean var38 = "start darg".startDragAndDrop(var35, var36, var37, 257);
        return 1;
    }

    public void G0() {
        int var1 = j.h(this.X);
        if (this.V0 == var1) {
            // jump to target [offset 7]
        }
        this.V0 = var1;
        this.notifyDataSetChanged();
        return;
    }

    public void H0() {
        boolean var1 = l.J();
        if (this.Y0 != var1) {
            // jump to target [offset 3]
        }
        return;
        this.Y0 = var1;
        this.notifyDataSetChanged();
        return;
    }

    public boolean I0() {
        if (this.Q0 == null || this.Q0 == 0) {
            // jump to target [offset 8]
        }
        if (this.A0 == null || this.A0 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void Q() {
        this.q0 = 0;
        this.r0 = 0;
        this.t0 = 0L;
        this.u0 = 0L;
        return;
    }

    public int R(int p0, String p1) {
        if (p0 >= 0) {
            // jump to target [offset 3]
        }
        int var4 = this.getCount();
        if (0 >= var4) {
            // jump to target [offset 35]
        }
        Object var8 = this.getItem(0);
        String var9 = var8.s();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 20]
        }
        String var13 = var9.toLowerCase();
        String var14 = p1.toLowerCase();
        boolean var15 = var13.startsWith(var14);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 6]
        }
        return 0;
        if (0 >= 0) {
            // jump to target [offset 39]
        }
        int var23 = this.getCount();
        if (0 >= var23) {
            // jump to target [offset 33]
        }
        Object var27 = this.getItem(0);
        String var28 = var27.s();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 18]
        }
        String var32 = var28.toLowerCase();
        String var33 = p1.toLowerCase();
        boolean var34 = var32.startsWith(var33);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        return -1;
        throw -1;
    }

    public ArrayList S() {
        ArrayList var1 = new ArrayList();
        int var2 = this.getCount();
        if (0 >= var2) {
            // jump to target [offset 16]
        }
        Object var6 = this.getItem(0);
        boolean var7 = var1.add(var6);
        return var1;
        throw var1;
    }

    public int T(String p0) {
        int var1 = this.getCount();
        if (0 >= var1) {
            // jump to target [offset 27]
        }
        Object var5 = this.getItem(0);
        String var6 = var5.s();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 12]
        }
        boolean var10 = var6.equals(p0);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 6]
        }
        return 0;
        return -1;
        throw -1;
    }

    public ArrayList U() {
        ArrayList var1 = new ArrayList();
        int var2 = this.getCount();
        if (0 >= var2) {
            // jump to target [offset 24]
        }
        Object var6 = this.getItem(0);
        boolean var7 = d0.F(var6, 1);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 8]
        }
        boolean var11 = var1.add(var6);
        return var1;
        throw var1;
    }

    public int X() {
        return this.p0;
    }

    public q Z(int p0) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.P0.get(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 49]
        }
        Integer var6 = Integer.valueOf(p0);
        Object var7 = this.P0.floorKey(var6);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 26]
        }
        StringBuilder var11 = d.i("position : ", p0, ":");
        int var12 = this.getCount();
        StringBuilder var13 = var11.append(var12);
        String var14 = var11.toString();
        b.g(var14);
        return 0;
        Object var17 = this.P0.get(var12);
        return var17;
        return var12;
    }

    public j a0(j p0) {
        String var1 = p0.v();
        String var2 = h1.l(var1);
        int var3 = this.getCount();
        if (0 >= var3) {
            // jump to target [offset 67]
        }
        Object var7 = this.getItem(0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 56]
        }
        String var11 = var7.v();
        boolean var12 = var11.startsWith(var2);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 46]
        }
        String var16 = var7.r();
        boolean var17 = d0.Y(var16);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 36]
        }
        StringBuilder var21 = new StringBuilder();
        StringBuilder var22 = var21.append(var2);
        StringBuilder var23 = var21.append(".");
        StringBuilder var24 = var21.append(var16);
        String var25 = var21.toString();
        String var26 = var7.v();
        boolean var27 = var26.equals(var25);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 6]
        }
        return var7;
        return 0;
        throw 0;
    }

    public void addAll(Collection p0) {
        super.addAll(p0);
        if (this.A0 == null || this.A0 == 0) {
            // jump to target [offset 5]
        }
        this.P();
        return;
        throw this.A0;
    }

    public d b0() {
        return this.n0;
    }

    public boolean c0(String p0) {
        int var1 = this.getCount();
        if (0 >= var1) {
            // jump to target [offset 50]
        }
        Object var5 = this.getItem(0);
        String var6 = var5.v();
        Object var7 = this.getItem(0);
        i var8 = var7.G();
        boolean var9 = var8.O();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 12]
        }
        boolean var13 = var6.equalsIgnoreCase(p0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 14]
        }
        return 1;
        boolean var18 = var13.equals(p0);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
        throw p0;
    }

    public void clear() {
        super.clear();
        if (this.A0 == null || this.A0 == 0) {
            // jump to target [offset 5]
        }
        this.P();
        return;
        throw r1;
    }

    public View getView(int p0, View p1, ViewGroup p2) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 26]
        }
        LayoutInflater var4 = LayoutInflater.from(this.X);
        int var5 = this.Y();
        View var6 = var4.inflate(var5, p2, 0);
        a$c var7 = new a$c(this, var6, p2);
        var6.setTag(var7);
        Object var9 = var6.getTag();
        Object var10 = this.getItem(p0);
        var9.z(var10, p0);
        return var6;
        b var13 = c.h();
        b var14 = var13.f();
        b var15 = var14.d("!! INDEX OUT OF BOUND !!");
        b var16 = var15.l(p0);
        var16.h();
        return var6;
    }

    public boolean j0() {
        return this.Y;
    }

    public void k0() {
        int var1 = b.b(this.X, 2131100826);
        this.E0 = var1;
        int var3 = b.b(this.X, 2131100501);
        this.K0 = var3;
        int var5 = u.n(this.X);
        this.L0 = var5;
        return;
    }

    public void l0(boolean p0) {
        this.M0 = p0;
        return;
    }

    public void m0(long p0, long p1) {
        this.q0 = 1;
        this.r0 = 1;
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
        boolean var2 = this.f0(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 14]
        }
        Context var6 = this.getContext();
        int var7 = v.e(var6, 1);
        this.H0 = var7;
        Context var9 = this.getContext();
        int var10 = v.e(var9, 0);
        this.H0 = var10;
        this.notifyDataSetChanged();
        return;
    }

    public void u0(AdapterView$OnItemClickListener p0) {
        this.N0 = p0;
        return;
    }

    public void v0(boolean p0) {
        if (this.Y == p0) {
            // jump to target [offset 4]
        }
        this.Y = p0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 5]
        }
        this.notifyDataSetChanged();
        return;
    }

    public void w0(boolean p0, int p1) {
        this.A0 = p0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 8]
        }
        this.B0 = p1;
        this.P();
        return;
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
        if (var2 == null || var2 == 0) {
            // jump to target [offset 42]
        }
        Context var6 = this.getContext();
        a var7 = a.e(var6);
        boolean var8 = var7.m();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 5]
        }
        this.I0 = 0;
        return;
        i var14 = p0.d();
        int var15 = p0.b();
        boolean var16 = e.i(this.X, var14, var15, p1, 0);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 5]
        }
        this.I0 = 0;
        return;
        this.I0 = 1;
        return;
        this.I0 = 1;
        return;
    }

    public void z0(boolean p0) {
        if (this.A0 == null || this.A0 == 0) {
            // jump to target [offset 5]
        }
        this.Q0 = p0;
        return;
        this.Q0 = 0;
        return;
    }
}
