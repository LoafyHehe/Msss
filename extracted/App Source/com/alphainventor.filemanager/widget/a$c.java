// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.a$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import ax.x6.c0;
import com.alphainventor.filemanager.file.j;

public class a$c {

    private c0 A;
    private String B;
    private String C;
    private boolean D;
    private boolean E;
    private boolean F;
    private int G;
    private int H;
    private long I;
    private a$d J;
    private f0$a K;
    private int L;
    private boolean M;
    private int N;
    private int O;
    private int P;
    private View Q;
    private CharSequence R;
    final Runnable S;
    final a T;
    private View a;
    private View b;
    private TextView c;
    private CheckBox d;
    private View e;
    private TextView f;
    private TextView g;
    private TextView h;
    private TextView i;
    private TextView j;
    private TextView k;
    private View l;
    private View m;
    private ImageView n;
    private ImageView o;
    private ImageView p;
    private ImageView q;
    private ImageView r;
    private ImageView s;
    private ProgressBar t;
    private View u;
    private View v;
    private boolean w;
    private boolean x;
    private String y;
    private long z;

    public a$c(a p0, View p1, ViewGroup p2) {
        this.T = p0;
        super();
        this.L = -1;
        this.M = 0;
        this.N = 0;
        a$c$a var6 = new a$c$a(this);
        this.S = var6;
        this.F(p1, p2);
        return;
    }

    private void A(j p0, int p1, boolean p2) {
        boolean var1 = a.q(this.T);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 34]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 26]
        }
        boolean var8 = d0.k2(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 9]
        }
        long var12 = p0.i();
        this.I = var12;
        a var14 = a.U(p0);
        long var15 = var14.G(p0);
        this.I = var15;
        long var17 = p0.i();
        this.I = var17;
        this.u(this.I, r3);
        if (this.D == null || this.D == 0) {
            // jump to target [offset 21]
        }
        Context var23 = this.T.getContext();
        String var24 = p0.H();
        String var25 = k.m(var24);
        c$a var26 = c.a(var23, var25);
        if (this.t == null || this.t == 0) {
            // jump to target [offset 68]
        }
        boolean var30 = a.r(this.T);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 55]
        }
        if (this.A != c0.Z) {
            // jump to target [offset 49]
        }
        m var37 = a.s(this.T);
        m$a var38 = var37.c(p0);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 37]
        }
        int var42 = var38.c();
        if (var42 <= 0) {
            // jump to target [offset 31]
        }
        this.t.setIndeterminate(0);
        int var47 = var38.c();
        this.t.setMax(var47);
        int var49 = var38.e();
        this.t.setProgress(var49);
        this.t.setVisibility(0);
        this.t.setVisibility(8);
        if (this.r == null || this.r == 0) {
            // jump to target [offset 5]
        }
        this.M(p0, p2, 0);
        if (this.s == null || this.s == 0) {
            // jump to target [offset 43]
        }
        if (p2 != null && p2 != 0) {
            // jump to target [offset 36]
        }
        boolean var63 = e0.U(p0);
        if (var63 != null && var63 != 0) {
            // jump to target [offset 30]
        }
        File var67 = p0.E();
        boolean var68 = e0.L(var67, p0);
        if (var68 == null || var68 == 0) {
            // jump to target [offset 14]
        }
        this.s.setImageResource(2131231232);
        this.s.setVisibility(0);
        this.s.setVisibility(8);
        this.s.setVisibility(8);
        if (0 == null || 0 == 0) {
            // jump to target [offset 19]
        }
        if (0 != c$a.q) {
            // jump to target [offset 3]
        }
        int var82 = a.u(this.T);
        this.g.setTextColor(var82);
        int var84 = a.t(this.T);
        this.g.setTextColor(var84);
        boolean var86 = e0.U(p0);
        if (var86 == null || var86 == 0) {
            // jump to target [offset 13]
        }
        boolean var90 = p0.N0();
        if (var90 != null && var90 != 0) {
            // jump to target [offset 4]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 14]
        }
        boolean var97 = a.v(this.T);
        int var98 = p0.k(var97);
        this.G = var98;
        boolean var100 = a.q(this.T);
        if (var100 == null || var100 == 0) {
            // jump to target [offset 31]
        }
        i var104 = p0.G();
        if (var104 != i.t1) {
            // jump to target [offset 23]
        }
        if (this.k == null || this.k == 0) {
            // jump to target [offset 17]
        }
        Context var111 = this.T.getContext();
        String var112 = e0.l(var111, this.I, r10);
        this.k.setText(var112);
        boolean var114 = a.q(this.T);
        if (var114 == null || var114 == 0) {
            // jump to target [offset 28]
        }
        boolean var118 = d0.k2(p0);
        if (var118 == null || var118 == 0) {
            // jump to target [offset 22]
        }
        // ... (273 additional opcodes)
    }

    private String C(j p0) {
        int var1 = a.c(this.T);
        if (var1 != 20) {
            // jump to target [offset 63]
        }
        boolean var5 = p0.isDirectory();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 57]
        }
        int var9 = p0.C();
        o0 var10 = a.r(var9);
        String var11 = p0.v();
        String var12 = h1.w(var10, var11, Boolean.TRUE);
        boolean var13 = b.Q(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 28]
        }
        String var17 = b.g(var12);
        Context var18 = this.T.getContext();
        b var19 = b.F(var18);
        c var20 = var19.x(var17);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 3]
        }
        return var17;
        String var25 = var20.s();
        return var25;
        String var27 = var25.s();
        return var27;
        int var29 = a.c(this.T);
        if (var29 != 12) {
            // jump to target [offset 50]
        }
        boolean var33 = var27.isDirectory();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 44]
        }
        if (this.G < 0) {
            // jump to target [offset 35]
        }
        Context var40 = this.T.getContext();
        String var41 = var27.s();
        Integer var42 = Integer.valueOf(this.G);
        new Object[2][0] = var41;
        new Object[2][1] = var42;
        String var45 = var40.getString(2131952244, new Object[2]);
        return var45;
        String var47 = var45.s();
        return var47;
        String var49 = var47.s();
        return var49;
    }

    private CharSequence E(j p0) {
        String var1 = this.C(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var6 = a.J(this.T);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 20]
        }
        String var10 = a.J(this.T);
        String var11 = 0.s();
        boolean var12 = var10.equals(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 4]
        }
        String var16 = a.K(this.T);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        String var20 = var1.toLowerCase();
        String var21 = var16.toLowerCase();
        int var22 = var20.indexOf(var21);
        if (var22 >= 0) {
            // jump to target [offset 3]
        }
        return var1;
        int var27 = a.L(this.T);
        if (var27 != null && var27 != 0) {
            // jump to target [offset 18]
        }
        Context var31 = this.T.getContext();
        int var32 = b.b(var31, 2131100795);
        int var33 = a.M(this.T, var32);
        SpannableString var34 = new SpannableString(var1);
        int var35 = var16.length();
        int var36 = a.L(this.T);
        BackgroundColorSpan var37 = new BackgroundColorSpan(var36);
        var34.setSpan(var37, var22, var35, 0);
        return var34;
    }

    private void F(View p0, ViewGroup p1) {
        View var1 = p0.findViewById(2131362382);
        this.b = var1;
        if (var1 == null || var1 == 0) {
            // jump to target [offset 24]
        }
        View var6 = p0.findViewById(2131362381);
        this.c = var6;
        View var8 = p0.findViewById(2131362380);
        this.d = var8;
        this.l = p0;
        View var11 = p0.findViewById(2131362447);
        this.v = var11;
        View var13 = p0.findViewById(2131362845);
        this.u = var13;
        View var15 = p0.findViewById(2131362084);
        this.e = var15;
        View var17 = p0.findViewById(2131362321);
        this.g = var17;
        View var19 = p0.findViewById(2131362402);
        this.m = var19;
        View var21 = p0.findViewById(2131362401);
        this.n = var21;
        View var23 = p0.findViewById(2131362492);
        this.o = var23;
        View var25 = p0.findViewById(2131362343);
        this.p = var25;
        View var27 = p0.findViewById(2131362889);
        this.q = var27;
        View var29 = p0.findViewById(2131362978);
        this.r = var29;
        View var31 = p0.findViewById(2131362477);
        this.s = var31;
        View var33 = p0.findViewById(2131362732);
        this.t = var33;
        if ((this.l instanceof ActivatableFrameLayout) == null || (this.l instanceof ActivatableFrameLayout) == 0) {
            // jump to target [offset 12]
        }
        a$c$b var38 = new a$c$b(this);
        this.l.setOnActivatedListener(var38);
        x var40 = a.p(this.T);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 225]
        }
        boolean var44 = a.z(this.T);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 36]
        }
        int var48 = a.c(this.T);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 26]
        }
        int var52 = a.c(this.T);
        if (var52 == 1) {
            // jump to target [offset 18]
        }
        int var56 = a.c(this.T);
        if (var56 == 20) {
            // jump to target [offset 10]
        }
        int var60 = a.c(this.T);
        if (var60 != 3) {
            // jump to target [offset 4]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 14]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 10]
        }
        a$c$c var70 = new a$c$c(this);
        this.d.setOnClickListener(var70);
        if (0 == null || 0 == 0) {
            // jump to target [offset 60]
        }
        View var75 = p0.findViewById(2131362975);
        if (var75 == null || var75 == 0) {
            // jump to target [offset 37]
        }
        View var79 = var75.inflate();
        a$c$d var80 = new a$c$d(this);
        var79.setOnClickListener(var80);
        a$c$e var82 = new a$c$e(this, p1, var79);
        var79.setOnLongClickListener(var82);
        Context var84 = a.N(this.T);
        boolean var85 = r.a(var84);
        if (var85 == null || var85 == 0) {
            // jump to target [offset 5]
        }
        var79.setImportantForAccessibility(2);
        View var90 = p0.findViewById(2131362203);
        if (var90 == null || var90 == 0) {
            // jump to target [offset 5]
        }
        var90.setVisibility(8);
        boolean var95 = a.O(this.T);
        if (var95 == null || var95 == 0) {
            // jump to target [offset 56]
        }
        int var99 = a.c(this.T);
        if (var99 == 10) {
            // jump to target [offset 48]
        }
        if (this.m == null || this.m == 0) {
            // jump to target [offset 3]
        }
        this.Q = this.n;
        CharSequence var107 = this.n.getContentDescription();
        this.R = var107;
        a$c$f var109 = new a$c$f(this);
        this.n.setOnClickListener(var109);
        a$c$g var111 = new a$c$g(this, p1, this.n);
        this.n.setOnLongClickListener(var111);
        Context var113 = a.N(this.T);
        boolean var114 = r.a(var113);
        if (var114 == null || var114 == 0) {
            // jump to target [offset 5]
        }
        this.n.setImportantForAccessibility(2);
        Context var119 = a.N(this.T);
        boolean var120 = r.a(var119);
        // ... (115 additional opcodes)
    }

    private boolean G() {
        if (this.L != 4) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void H(String p0) {
        if (this.f == null || this.f == 0) {
            // jump to target [offset 5]
        }
        this.f.setText(p0);
        return;
    }

    private void I(ImageView p0, boolean p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        p0.setAlpha(1065353216);
        return;
    }

    private void J(Resources p0, View p1, int p2, int p3) {
        boolean var1 = this.G();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        int var5 = p0.getDimensionPixelSize(p3);
        int var6 = var5.getDimensionPixelSize(p2);
        ViewGroup$LayoutParams var7 = p1.getLayoutParams();
        var7.height = var6;
        var7.width = var6;
        p1.setLayoutParams(var7);
        return;
    }

    private void K(Resources p0, View p1, int p2, int p3) {
        boolean var1 = this.G();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        int var5 = p0.getDimensionPixelSize(p3);
        int var6 = var5.getDimensionPixelSize(p2);
        ViewGroup$LayoutParams var7 = p1.getLayoutParams();
        var7.topMargin = var6;
        p1.setLayoutParams(var7);
        return;
    }

    private void L(j p0, boolean p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        f0$a var4 = f0.c(p0);
        f0$a var5 = f0.b(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 41]
        }
        if (var5.b == null || var5.b == 0) {
            // jump to target [offset 12]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 6]
        }
        this.P(var5.b);
        return;
        this.N(var5.b);
        return;
        if (var5.a == null || var5.a == 0) {
            // jump to target [offset 31]
        }
        this.K = var5;
        if (0 >= var5) {
            // jump to target [offset 25]
        }
        boolean var26 = this.Q(var5.a[0], p1);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 6]
        }
        this.K = 0;
        return;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 8]
        }
        this.P(2131231554);
        return;
    }

    private void M(j p0, boolean p1, c$a p2) {
        boolean var1 = a.m(this.T);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 29]
        }
        boolean var5 = p0.O0();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 15]
        }
        this.r.setImageResource(2131231234);
        this.r.setVisibility(0);
        this.r.setVisibility(8);
        this.r.setVisibility(8);
        if (this.M == null || this.M == 0) {
            // jump to target [offset 18]
        }
        this.r.setVisibility(0);
        this.r.setImageResource(this.N);
        this.r.setBackgroundResource(0);
        this.N.setBackgroundResource(2131230872);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 101]
        }
        int var23 = p2.ordinal();
        if (a$b.a[var23] == 1) {
            // jump to target [offset 84]
        }
        if (a$b.a[var23] == 2) {
            // jump to target [offset 46]
        }
        if (a$b.a[var23] == 3) {
            // jump to target [offset 3]
        }
        Context var33 = this.T.getContext();
        Drawable var34 = a.c(var33, 2131231145);
        Drawable var35 = a.d(var34);
        ColorStateList var36 = a.o();
        a$a.h(var35, var36);
        var34.start();
        this.r.setVisibility(0);
        this.r.setImageDrawable(var35);
        return;
        Context var42 = this.T.getContext();
        Drawable var43 = a.c(var42, 2131231142);
        Drawable var44 = a.d(var43);
        ColorStateList var45 = a.n();
        a$a.h(var44, var45);
        this.r.setVisibility(0);
        this.r.setImageDrawable(var44);
        return;
        if (var44 != null && var44 != 0) {
            // jump to target [offset 7]
        }
        this.r.setVisibility(8);
        return;
    }

    private void N(int p0) {
        this.p.setImageResource(p0);
        int var2 = a.k(this.T);
        ColorStateList var3 = ColorStateList.valueOf(var2);
        d.a(this.p, var3);
        int var5 = a.l(this.T);
        int var6 = a.l(this.T);
        int var7 = a.l(this.T);
        int var8 = a.l(this.T);
        this.p.setPadding(var5, var6, var7, var8);
        this.p.setVisibility(0);
        this.w = 1;
        return;
    }

    private void O(String p0) {
        Context var1 = a.N(this.T);
        b var2 = b.F(var1);
        c var3 = var2.x(p0);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 67]
        }
        this.p.setImageDrawable(0);
        d var8 = this.T.b0();
        var8.y(var3, this.p);
        d.a(this.p, 0);
        this.p.setVisibility(0);
        this.p.setBackgroundDrawable(0);
        int var13 = a.l(this.T);
        int var14 = a.l(this.T);
        int var15 = a.l(this.T);
        int var16 = a.l(this.T);
        this.p.setPadding(var13, var14, var15, var16);
        this.w = 1;
        return;
    }

    private void P(int p0) {
        this.p.setImageResource(p0);
        this.p.setBackgroundResource(2131230872);
        this.p.setVisibility(0);
        this.w = 1;
        return;
    }

    private boolean Q(String p0, boolean p1) {
        Context var1 = a.N(this.T);
        b var2 = b.F(var1);
        c var3 = var2.x(p0);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 65]
        }
        d var7 = this.T.b0();
        boolean var8 = var7.E(var3, this.p);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 50]
        }
        d.a(this.p, 0);
        this.p.setBackgroundDrawable(0);
        int var14 = a.l(this.T);
        int var15 = a.l(this.T);
        int var16 = a.l(this.T);
        int var17 = a.l(this.T);
        this.p.setPadding(var14, var15, var16, var17);
        this.p.setVisibility(0);
        this.w = 1;
        return 1;
        return 0;
        if (var14 == null || var14 == 0) {
            // jump to target [offset 9]
        }
        this.P(2131231554);
        return 1;
        return 0;
    }

    private void R() {
        if (this.Q != null && this.Q != 0) {
            // jump to target [offset 3]
        }
        return;
        boolean var5 = a.g(this.T);
        this.Q.setClickable(var5);
        this.Q.setLongClickable(var5);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 16]
        }
        Context var11 = a.N(this.T);
        String var12 = var11.getString(2131951749);
        this.Q.setContentDescription(this.R);
        return;
    }

    public static int a(a$c p0) {
        return p0.P;
    }

    public static int b(a$c p0, int p1) {
        p0.P = p1;
        return p1;
    }

    public static View c(a$c p0) {
        return p0.l;
    }

    public static View d(a$c p0) {
        return p0.u;
    }

    public static c0 e(a$c p0) {
        return p0.A;
    }

    public static boolean f(a$c p0, boolean p1) {
        p0.M = p1;
        return p1;
    }

    public static int g(a$c p0, int p1) {
        p0.N = p1;
        return p1;
    }

    public static ImageView h(a$c p0) {
        return p0.r;
    }

    public static String i(a$c p0) {
        return p0.B;
    }

    public static String j(a$c p0) {
        return p0.C;
    }

    public static ImageView k(a$c p0) {
        return p0.o;
    }

    public static int l(a$c p0) {
        return p0.H;
    }

    public static TextView m(a$c p0) {
        return p0.i;
    }

    public static void n(a$c p0, j p1) {
        p0.v(p1);
        return;
    }

    public static void o(a$c p0, j p1) {
        p0.x(p1);
        return;
    }

    public static View p(a$c p0) {
        return p0.v;
    }

    public static int q(a$c p0) {
        return p0.O;
    }

    public static int r(a$c p0, int p1) {
        p0.O = p1;
        return p1;
    }

    private void s() {
        int var1 = a.b(this.T);
        if (this.L == var1) {
            // jump to target [offset 175]
        }
        Resources var5 = this.l.getResources();
        int var6 = a.b(this.T);
        this.L = var6;
        int var8 = a.c(this.T);
        if (var8 != 2) {
            // jump to target [offset 27]
        }
        if (this.p == null || this.p == 0) {
            // jump to target [offset 148]
        }
        this.J(var5, this.p, 2131165411, 2131165410);
        this.K(var5, this.p, 2131165409, 2131165408);
        return;
        int var18 = a.c(this.T);
        if (var18 == 1) {
            // jump to target [offset 35]
        }
        int var22 = a.c(this.T);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 3]
        }
        int var26 = a.c(this.T);
        if (var26 != 10) {
            // jump to target [offset 99]
        }
        if (this.m == null || this.m == 0) {
            // jump to target [offset 95]
        }
        this.J(var5, this.m, 2131165430, 2131165429);
        return;
        if (this.m == null || this.m == 0) {
            // jump to target [offset 57]
        }
        this.J(var5, this.m, 2131165426, 2131165425);
        boolean var39 = this.G();
        if (var39 == null || var39 == 0) {
            // jump to target [offset 17]
        }
        int var43 = var5.getDimensionPixelSize(2131165427);
        float var44 = var5.getDimension(2131165418);
        int var45 = var5.getDimensionPixelSize(2131165428);
        float var46 = var5.getDimension(2131165419);
        this.v.setMinimumHeight(var45);
        this.g.setTextSize(0, var46);
        if (this.p == null || this.p == 0) {
            // jump to target [offset 22]
        }
        this.J(var5, this.p, 2131165423, 2131165422);
        this.K(var5, this.p, 2131165421, 2131165420);
        return;
    }

    private void u(long p0) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 115]
        }
        Drawable var4 = this.a.getBackground();
        Drawable var5 = var4.mutate();
        boolean var6 = a.G(this.T);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 81]
        }
        long var10 = a.H(this.T);
        if (this.T <= 0) {
            // jump to target [offset 24]
        }
        Drawable var14 = var5.getDrawable(0);
        Drawable var15 = var14.mutate();
        long var16 = a.H(this.T);
        boolean var17 = var15.setLevel(r5);
        Drawable var18 = var5.getDrawable(0);
        boolean var19 = var18.setLevel(0);
        long var20 = a.I(this.T);
        if (this.T <= 0) {
            // jump to target [offset 20]
        }
        Drawable var24 = var5.getDrawable(1);
        long var25 = a.I(this.T);
        boolean var26 = var24.setLevel(r14);
        return;
        Drawable var28 = var24.getDrawable(1);
        boolean var29 = var28.setLevel(0);
        return;
        Drawable var31 = var24.getDrawable(0);
        boolean var32 = var31.setLevel(0);
        Drawable var33 = var24.getDrawable(1);
        boolean var34 = var33.setLevel(0);
        return;
    }

    private void v(j p0) {
        boolean var1 = p0.isDirectory();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 79]
        }
        boolean var5 = a.v(this.T);
        int var6 = p0.k(var5);
        this.G = var6;
        Object var8 = this.n.getTag();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 59]
        }
        if (this.G != null && this.G != 0) {
            // jump to target [offset 41]
        }
        boolean var15 = e0.U(p0);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 35]
        }
        boolean var19 = p0.J0();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 12]
        }
        Drawable var23 = a.j(this.T, p0, 1, 1);
        this.n.setImageDrawable(var23);
        return;
        Drawable var26 = a.j(this.T, var23, 1, this.G);
        this.n.setImageDrawable(var26);
        return;
        Drawable var29 = a.j(this.T, var26, 1, this.G);
        this.n.setImageDrawable(var29);
        return;
    }

    private void w(j p0) {
        CharSequence var1 = this.E(p0);
        this.g.setText(var1);
        boolean var3 = a.F(this.T);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 11]
        }
        String var7 = this.C(p0);
        this.g.setContentDescription(var7);
        return;
    }

    private void x(j p0) {
        int var1 = a.c(this.T);
        if (var1 != 12) {
            // jump to target [offset 12]
        }
        boolean var5 = p0.isDirectory();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 161]
        }
        this.w(p0);
        return;
        if (this.k == null || this.k == 0) {
            // jump to target [offset 153]
        }
        boolean var14 = p0.isDirectory();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 132]
        }
        int var18 = a.c(this.T);
        if (var18 != 10) {
            // jump to target [offset 38]
        }
        if (this.G < 0) {
            // jump to target [offset 26]
        }
        StringBuilder var25 = new StringBuilder("(");
        String var26 = y5.l(var25, this.G, ")");
        SpannableString var27 = new SpannableString(var26);
        this.k.setText(var27);
        return;
        this.k.setText("");
        return;
        boolean var32 = a.q(this.T);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 60]
        }
        StringBuilder var36 = new StringBuilder();
        boolean var37 = a.v(this.T);
        String var38 = this.k.z(var37);
        StringBuilder var39 = var36.append(var38);
        Context var40 = this.T.getContext();
        String var41 = e0.l(var40, this.I, r4);
        StringBuilder var42 = new StringBuilder(" (");
        StringBuilder var43 = var42.append(var41);
        StringBuilder var44 = var42.append(")");
        String var45 = var42.toString();
        StringBuilder var46 = var36.append(var45);
        String var47 = var36.toString();
        this.k.setText(var47);
        return;
        boolean var50 = a.v(this.T);
        String var51 = var47.z(var50);
        this.k.setText(var51);
        return;
        boolean var54 = a.v(this.T);
        String var55 = var51.z(var54);
        this.k.setText(var55);
        return;
    }

    private void y(j p0, boolean p1, long p2, boolean p3) {
        this.x = p1;
        this.z = p2;
        c0 var3 = p0.x();
        this.A = var3;
        String var5 = p0.s();
        String var6 = h1.j(var5);
        this.B = var6;
        String var8 = p0.m();
        this.C = var8;
        String var10 = p0.H();
        this.y = var10;
        boolean var12 = d0.s(p0);
        this.D = var12;
        this.E = p3;
        this.o.setVisibility(8);
        this.K = 0;
        if (this.w == null || this.w == 0) {
            // jump to target [offset 22]
        }
        if (this.p == null || this.p == 0) {
            // jump to target [offset 18]
        }
        this.p.setVisibility(8);
        d var24 = this.T.b0();
        var24.k(this.p);
        this.w = 0;
        d var27 = this.T.b0();
        var27.k(this.n);
        if (this.J == null || this.J == 0) {
            // jump to target [offset 7]
        }
        boolean var32 = this.J.e();
        this.J = 0;
        this.n.setTag(0);
        this.I = 0L;
        this.M = 0;
        if ((this.g instanceof GridFilenameTextView) == null || (this.g instanceof GridFilenameTextView) == 0) {
            // jump to target [offset 15]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 8]
        }
        this.g.setUseFilenameEllipsize(0);
        this.g.setUseFilenameEllipsize(1);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 15]
        }
        d var48 = this.T.b0();
        boolean var49 = var48.F(p0, this.n, this.S);
        i var50 = a.h(var49);
        boolean var51 = i.g0(var50);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 30]
        }
        d var55 = this.T.b0();
        boolean var56 = var55.F(p0, this.n, this.S);
        if (this.p == null || this.p == 0) {
            // jump to target [offset 59]
        }
        boolean var60 = a.i(this.T);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 51]
        }
        this.L(p0, 1);
        i var65 = a.h(var60);
        if (var65 != i.t1) {
            // jump to target [offset 23]
        }
        boolean var69 = a.Y1(p0);
        if (var69 == null || var69 == 0) {
            // jump to target [offset 32]
        }
        d var73 = this.T.b0();
        boolean var74 = var73.F(p0, this.n, this.S);
        if (this.p == null || this.p == 0) {
            // jump to target [offset 13]
        }
        boolean var78 = a.i(this.T);
        if (var78 == null || var78 == 0) {
            // jump to target [offset 5]
        }
        this.L(p0, 0);
        this.G = -1;
        if (0 != null && 0 != 0) {
            // jump to target [offset 13]
        }
        Drawable var87 = a.j(this.T, p0, p1, -1);
        this.n.setImageDrawable(var87);
        boolean var89 = p0.g();
        if (var89 == null || var89 == 0) {
            // jump to target [offset 6]
        }
        this.q.setVisibility(0);
        this.q.setVisibility(4);
        if (this.g == null || this.g == 0) {
            // jump to target [offset 23]
        }
        boolean var98 = this.T.B0();
        if (var98 == null || var98 == 0) {
            // jump to target [offset 8]
        }
        this.g.setVisibility(0);
        this.F = 1;
        this.g.setVisibility(8);
        this.F = 0;
        boolean var106 = p0.isHidden();
        this.I(this.n, var106);
        return;
    }

    public String B() {
        return this.y;
    }

    public String D(j p0) {
        String var1 = h1.t(p0);
        boolean var2 = "/".equals(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return "/";
        String var7 = l.l(var1, "/");
        return var7;
    }

    public void t() {
        this.y = 0;
        return;
    }

    public void z(j p0, int p1) {
        this.H = p1;
        this.R();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.s();
        boolean var8 = p0.isDirectory();
        long var9 = p0.j();
        boolean var10 = p0.isHidden();
        if (this.y == null || this.y == 0) {
            // jump to target [offset 36]
        }
        String var14 = p0.H();
        boolean var15 = this.y.equals(var14);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 26]
        }
        if (this.x != var8) {
            // jump to target [offset 22]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 16]
        }
        if (this.E != var10) {
            // jump to target [offset 12]
        }
        boolean var28 = this.T.B0();
        if (this.F == var28) {
            // jump to target [offset 5]
        }
        this.y(p0, var8, var9, r4, var10);
        this.A(p0, p1, var8);
        return;
    }
}
