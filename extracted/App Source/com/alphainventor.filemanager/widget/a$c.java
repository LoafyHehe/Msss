// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        this.M = false;
        this.N = 0;
        a$c$a var1 = new a$c$a(this);
        this.S = var1;
        this.F(p1, p2);
        return;
    }

    private void A(j p0, int p1, boolean p2) {
        boolean var1 = a.q(this.T);
        if (var1) {
            if (p2) {
                boolean var2 = d0.k2(p0);
                if (var2) {
                    long var3 = p0.i();
                    this.I = var3;
                } else {
                    a var4 = a.U(p0);
                    long var5 = var4.G(p0);
                    this.I = var5;
                    long var6 = p0.i();
                    this.I = var6;
                }
            }
        }
        this.u(this.I, r3);
        if (this.D) {
            Context var7 = this.T.getContext();
            String var8 = p0.H();
            String var9 = k.m(var8);
            c$a var10 = c.a(var7, var9);
        } else {
        }
        if (this.t != null) {
            boolean var11 = a.r(this.T);
            if (var11) {
                if (this.A == c0.Z) {
                    m var12 = a.s(this.T);
                    m$a var13 = var12.c(p0);
                    if (var13 != null) {
                        int var14 = var13.c();
                        if (var14 > 0) {
                            this.t.setIndeterminate(false);
                            int var15 = var13.c();
                            this.t.setMax(var15);
                            int var16 = var13.e();
                            this.t.setProgress(var16);
                            this.t.setVisibility(0);
                        } else {
                            this.t.setVisibility(8);
                        }
                    }
                }
            }
        }
        if (this.r != null) {
            this.M(p0, p2, null);
        }
        if (this.s != null) {
            if (!p2) {
                boolean var17 = e0.U(p0);
                if (!var17) {
                    File var18 = p0.E();
                    boolean var19 = e0.L(var18, p0);
                    if (var19) {
                        this.s.setImageResource(2131231232);
                        this.s.setVisibility(0);
                    } else {
                        this.s.setVisibility(8);
                        this.s.setVisibility(8);
                    }
                }
            }
        }
        if (0 != 0) {
            if (0 == c$a.q) {
            } else {
                int var20 = a.u(this.T);
                this.g.setTextColor(var20);
            }
        }
        int var21 = a.t(this.T);
        this.g.setTextColor(var21);
        boolean var22 = e0.U(p0);
        if (var22) {
            boolean var23 = p0.N0();
            if (!var23) {
            } else {
                if (p2) {
                    boolean var24 = a.v(this.T);
                    int var25 = p0.k(var24);
                    this.G = var25;
                }
            }
        }
        boolean var26 = a.q(this.T);
        if (var26) {
            i var27 = p0.G();
            if (var27 == i.t1) {
                if (this.k != null) {
                    Context var28 = this.T.getContext();
                    String var29 = e0.l(var28, this.I, r10);
                    this.k.setText(var29);
                }
            } else {
                boolean var30 = a.q(this.T);
                if (var30) {
                    boolean var31 = d0.k2(p0);
                    if (var31) {
                        if (this.k == null) { continue; }
                        Context var32 = this.T.getContext();
                        String var33 = e0.l(var32, this.I, r10);
                        this.k.setText(var33);
                        continue;
                    }
                }
                if (0 == 0) {
                    this.v(p0);
                    this.x(p0);
                }
            }
        }
        this.w(p0);
        if (this.e != null) {
            boolean var34 = a.w(this.T, p0);
            if (var34) {
                this.e.setVisibility(0);
            } else {
                this.e.setVisibility(8);
            }
        }
        if (this.b != null) {
            boolean var35 = a.x(this.T);
            if (var35) {
                TreeMap var36 = a.y(this.T);
                Integer var37 = Integer.valueOf(p1);
                Object var38 = var36.get(var37);
                if (var38 != null) {
                    String var39 = var38.b();
                    if (var39 != null) {
                        this.b.setVisibility(0);
                        String var40 = var38.b();
                        this.c.setText(var40);
                    } else {
                        this.b.setVisibility(8);
                    }
                }
                boolean var41 = a.A(this.T);
                if (var41) {
                    if (var38 != null) {
                        boolean var42 = var38.e();
                        if (var42) {
                            this.d.setChecked(true);
                        } else {
                            this.d.setChecked(false);
                            this.b.setVisibility(8);
                        }
                    }
                }
            }
            boolean var43 = a.d(this.T);
            if (var43) {
                boolean var44 = a.A(this.T);
                if (var44) {
                    this.d.setVisibility(0);
                } else {
                    this.d.setVisibility(8);
                }
            }
        }
        if ((p0 instanceof r)) {
            boolean var45 = p0.r1();
            if (var45) {
                this.j.setText(2131952132);
                this.j.setVisibility(0);
            } else {
                this.j.setVisibility(8);
            }
        }
        boolean var46 = a.f(this.T);
        if (var46) {
            String var47 = this.D(p0);
            this.H(var47);
        }
        int var48 = a.c(this.T);
        if (var48 != 0) {
            if (var48 != 1) {
                if (var48 != 3) {
                    if (var48 != 10) {
                        if (var48 != 20) {
                        } else {
                            this.h.setVisibility(8);
                            if (p2) {
                                this.k.setVisibility(0);
                            } else {
                                this.k.setVisibility(4);
                                int var49 = a.C(this.T);
                                String var50 = p0.y(var49);
                                this.h.setText(var50);
                                String var51 = this.D(p0);
                                this.H(var51);
                                boolean var52 = a.B(this.T);
                                if (!var52) { break; }
                                if (!(p0 instanceof t)) { break; }
                                int var53 = a.C(this.T);
                                String var54 = p0.x0(var53);
                                this.h.setText(var54);
                                int var55 = a.C(this.T);
                                String var56 = p0.y(var55);
                                this.h.setText(var56);
                                this.i.setText("");
                                this.h.setText("");
                            }
                        }
                    }
                }
            }
        }
        boolean var57 = this.T.j0();
        if (!var57) {
            Object var58 = this.n.getTag();
            if (var58 != null) {
                Object var59 = this.n.getTag();
                String var60 = p0.H();
                boolean var61 = var59.equals(var60);
                if (var61) { break; }
            }
            if (p2) {
                k var62 = a.D(this.T);
            }
        }
        // ... (90 additional opcodes)
    }

    private String C(j p0) {
        int var1 = a.c(this.T);
        if (var1 == 20) {
            boolean var2 = p0.isDirectory();
            if (var2) {
                int var3 = p0.C();
                o0 var4 = a.r(var3);
                String var5 = p0.v();
                String var6 = h1.w(var4, var5, Boolean.TRUE);
                boolean var7 = b.Q(var6);
                if (var7) {
                    String var8 = b.g(var6);
                    Context var9 = this.T.getContext();
                    b var10 = b.F(var9);
                    c var11 = var10.x(var8);
                    if (var11 == null) {
                        return var8;
                    }
                    String var12 = var11.s();
                    return var12;
                }
                String var13 = p0.s();
                return var13;
            }
        }
        int var14 = a.c(this.T);
        if (var14 == 12) {
            boolean var15 = p0.isDirectory();
            if (var15) {
                if (this.G >= 0) {
                    Context var16 = this.T.getContext();
                    String var17 = p0.s();
                    Integer var18 = Integer.valueOf(this.G);
                    new Object[2][0] = var17;
                    new Object[2][1] = var18;
                    String var19 = var16.getString(2131952244, new Object[2]);
                    return var19;
                }
                String var20 = p0.s();
                return var20;
            }
        }
        String var21 = p0.s();
        return var21;
    }

    private CharSequence E(j p0) {
        String var1 = this.C(p0);
        if (var1 == null) {
            return null;
        }
        String var2 = a.J(this.T);
        if (var2 != null) {
            String var3 = a.J(this.T);
            String var4 = p0.s();
            boolean var5 = var3.equals(var4);
            if (var5) {
            } else {
                String var6 = a.K(this.T);
            }
        }
        if (var6 == null) {
        } else {
            String var7 = var1.toLowerCase();
            String var8 = var6.toLowerCase();
            int var9 = var7.indexOf(var8);
            if (var9 >= 0) { break; }
        }
        return var1;
        int var10 = a.L(this.T);
        if (var10 == 0) {
            Context var11 = this.T.getContext();
            int var12 = b.b(var11, 2131100795);
            int var13 = a.M(this.T, var12);
        }
        SpannableString var14 = new SpannableString(var1);
        int var15 = var6.length();
        int var16 = a.L(this.T);
        BackgroundColorSpan var17 = new BackgroundColorSpan(var16);
        var14.setSpan(var17, var9, (var15 + var9), 0);
        return var14;
    }

    private void F(View p0, ViewGroup p1) {
        View var1 = p0.findViewById(2131362382);
        this.b = var1;
        if (var1 != null) {
            View var2 = p0.findViewById(2131362381);
            this.c = var2;
            View var3 = p0.findViewById(2131362380);
            this.d = var3;
        }
        this.l = p0;
        View var4 = p0.findViewById(2131362447);
        this.v = var4;
        View var5 = p0.findViewById(2131362845);
        this.u = var5;
        View var6 = p0.findViewById(2131362084);
        this.e = var6;
        View var7 = p0.findViewById(2131362321);
        this.g = var7;
        View var8 = p0.findViewById(2131362402);
        this.m = var8;
        View var9 = p0.findViewById(2131362401);
        this.n = var9;
        View var10 = p0.findViewById(2131362492);
        this.o = var10;
        View var11 = p0.findViewById(2131362343);
        this.p = var11;
        View var12 = p0.findViewById(2131362889);
        this.q = var12;
        View var13 = p0.findViewById(2131362978);
        this.r = var13;
        View var14 = p0.findViewById(2131362477);
        this.s = var14;
        View var15 = p0.findViewById(2131362732);
        this.t = var15;
        if ((this.l instanceof ActivatableFrameLayout)) {
            a$c$b var16 = new a$c$b(this);
            this.l.setOnActivatedListener(var16);
        }
        x var17 = a.p(this.T);
        if (var17 != null) {
            boolean var18 = a.z(this.T);
            if (var18) {
                int var19 = a.c(this.T);
                if (var19 != 0) {
                    int var20 = a.c(this.T);
                    if (var20 != 1) {
                        int var21 = a.c(this.T);
                        if (var21 != 20) {
                            int var22 = a.c(this.T);
                            if (var22 != 3) { break; }
                        }
                    }
                }
            } else {
            }
            if (this.b != null) {
                if (this.d != null) {
                    a$c$c var23 = new a$c$c(this);
                    this.d.setOnClickListener(var23);
                }
            }
            if (0 != 0) {
                View var24 = p0.findViewById(2131362975);
                if (var24 != null) {
                    View var25 = var24.inflate();
                    a$c$d var26 = new a$c$d(this);
                    var25.setOnClickListener(var26);
                    a$c$e var27 = new a$c$e(this, p1, var25);
                    var25.setOnLongClickListener(var27);
                    Context var28 = a.N(this.T);
                    boolean var29 = r.a(var28);
                    if (var29) {
                        var25.setImportantForAccessibility(2);
                    }
                }
                View var30 = p0.findViewById(2131362203);
                if (var30 != null) {
                    var30.setVisibility(8);
                }
            }
            boolean var31 = a.O(this.T);
            if (var31) {
                int var32 = a.c(this.T);
                if (var32 != 10) {
                    if (this.m != null) {
                    } else {
                    }
                    this.Q = this.n;
                    CharSequence var33 = this.n.getContentDescription();
                    this.R = var33;
                    a$c$f var34 = new a$c$f(this);
                    this.n.setOnClickListener(var34);
                    a$c$g var35 = new a$c$g(this, p1, this.n);
                    this.n.setOnLongClickListener(var35);
                    Context var36 = a.N(this.T);
                    boolean var37 = r.a(var36);
                    if (var37) {
                        this.n.setImportantForAccessibility(2);
                    }
                }
            }
            Context var38 = a.N(this.T);
            boolean var39 = r.a(var38);
            if (!var39) {
                a$c$h var40 = new a$c$h(this);
                this.v.setOnTouchListener(var40);
                a$c$i var41 = new a$c$i(this);
                this.v.setOnClickListener(var41);
                a$c$j var42 = new a$c$j(this, p1);
                this.v.setOnLongClickListener(var42);
            }
        }
        int var43 = a.c(this.T);
        if (var43 != 0) {
            if (var43 != 1) {
                if (var43 != 3) {
                    if (var43 != 10) {
                        if (var43 != 12) {
                            if (var43 != 16) {
                                if (var43 == 20) { break; }
                            } else {
                                this.g.setMinLines(2);
                                this.g.setMaxLines(2);
                                this.g.setMinLines(1);
                                this.g.setMaxLines(1);
                                View var44 = p0.findViewById(2131361916);
                                this.a = var44;
                                View var45 = p0.findViewById(2131362319);
                                this.k = var45;
                                View var46 = p0.findViewById(2131361916);
                                this.a = var46;
                                View var47 = p0.findViewById(2131362283);
                                this.h = var47;
                                View var48 = p0.findViewById(2131362284);
                                this.i = var48;
                                View var49 = p0.findViewById(2131362319);
                                this.k = var49;
                                View var50 = p0.findViewById(2131362292);
                                this.f = var50;
                                View var51 = p0.findViewById(2131361916);
                                this.a = var51;
                                View var52 = p0.findViewById(2131362283);
                                this.h = var52;
                                View var53 = p0.findViewById(2131362284);
                                this.i = var53;
                                View var54 = p0.findViewById(2131362288);
                                this.j = var54;
                                View var55 = p0.findViewById(2131362319);
                                this.k = var55;
                                View var56 = p0.findViewById(2131362292);
                                this.f = var56;
                            }
                        }
                    }
                }
            }
        }
        if (this.f != null) {
            boolean var57 = a.f(this.T);
            if (var57) {
                this.f.setVisibility(0);
            } else {
                this.f.setVisibility(8);
            }
        }
        if (this.i != null) {
            int var58 = a.c(this.T);
            if (var58 == 1) {
                this.i.setVisibility(0);
                return;
            }
            this.i.setVisibility(8);
        }
        return;
    }

    private boolean G() {
        if (this.L == 4) {
            return true;
        }
        return false;
    }

    private void H(String p0) {
        if (this.f != null) {
            this.f.setText(p0);
        }
        return;
    }

    private void I(ImageView p0, boolean p1) {
        if (p1) {
        } else {
        }
        p0.setAlpha(1065353216);
        return;
    }

    private void J(Resources p0, View p1, int p2, int p3) {
        boolean var1 = this.G();
        if (var1) {
            int var2 = p0.getDimensionPixelSize(p3);
        } else {
            int var3 = p0.getDimensionPixelSize(p2);
        }
        ViewGroup$LayoutParams var4 = p1.getLayoutParams();
        var4.height = var3;
        var4.width = var3;
        p1.setLayoutParams(var4);
        return;
    }

    private void K(Resources p0, View p1, int p2, int p3) {
        boolean var1 = this.G();
        if (var1) {
            int var2 = p0.getDimensionPixelSize(p3);
        } else {
            int var3 = p0.getDimensionPixelSize(p2);
        }
        ViewGroup$LayoutParams var4 = p1.getLayoutParams();
        var4.topMargin = var3;
        p1.setLayoutParams(var4);
        return;
    }

    private void L(j p0, boolean p1) {
        if (p1) {
            f0$a var1 = f0.c(p0);
        } else {
            f0$a var2 = f0.b(p0);
        }
        if (var2 != null) {
            if (var2.b != 0) {
                if (p1) {
                    this.P(var2.b);
                    return;
                }
                this.N(var2.b);
                return;
            }
            if (var2.a == null) { break; }
            this.K = var2;
            if (0 >= var2.a.length) { break; }
            boolean var3 = this.Q(var2.a[0], p1);
            if (var3) {
                this.K = null;
                return;
            }
            continue;
        }
        if (p1) {
            this.P(2131231554);
        }
        return;
    }

    private void M(j p0, boolean p1, c$a p2) {
        boolean var1 = a.m(this.T);
        if (var1) {
            boolean var2 = p0.O0();
            if (var2) {
                this.r.setImageResource(2131231234);
                this.r.setVisibility(0);
            } else {
                this.r.setVisibility(8);
                this.r.setVisibility(8);
            }
        }
        if (this.M) {
            this.r.setVisibility(0);
            this.r.setImageResource(this.N);
            this.r.setBackgroundResource(0);
        } else {
            this.r.setBackgroundResource(2131230872);
        }
        if (p2 != null) {
            int var3 = p2.ordinal();
            if (a$b.a[var3] != 1) {
                if (a$b.a[var3] != 2) {
                    if (a$b.a[var3] != 3) {
                    } else {
                        Context var4 = this.T.getContext();
                        Drawable var5 = a.c(var4, 2131231145);
                        Drawable var6 = a.d(var5);
                        ColorStateList var7 = a.o();
                        a$a.h(var6, var7);
                        var5.start();
                        this.r.setVisibility(0);
                        this.r.setImageDrawable(var6);
                        return;
                        Context var8 = this.T.getContext();
                        Drawable var9 = a.c(var8, 2131231142);
                        Drawable var10 = a.d(var9);
                        ColorStateList var11 = a.n();
                        a$a.h(var10, var11);
                        this.r.setVisibility(0);
                        this.r.setImageDrawable(var10);
                        return;
                        if (0 == 0) {
                            this.r.setVisibility(8);
                        }
                    }
                }
            }
        }
        return;
    }

    private void N(int p0) {
        this.p.setImageResource(p0);
        int var1 = a.k(this.T);
        ColorStateList var2 = ColorStateList.valueOf(var1);
        d.a(this.p, var2);
        int var3 = a.l(this.T);
        int var4 = a.l(this.T);
        int var5 = a.l(this.T);
        int var6 = a.l(this.T);
        this.p.setPadding(var3, var4, var5, var6);
        this.p.setVisibility(0);
        this.w = true;
        return;
    }

    private void O(String p0) {
        Context var1 = a.N(this.T);
        b var2 = b.F(var1);
        c var3 = var2.x(p0);
        if (var3 != null) {
            this.p.setImageDrawable(null);
            d var4 = this.T.b0();
            var4.y(var3, this.p);
            d.a(this.p, null);
            this.p.setVisibility(0);
            this.p.setBackgroundDrawable(null);
            int var5 = a.l(this.T);
            int var6 = a.l(this.T);
            int var7 = a.l(this.T);
            int var8 = a.l(this.T);
            this.p.setPadding(var5, var6, var7, var8);
            this.w = true;
        }
        return;
    }

    private void P(int p0) {
        this.p.setImageResource(p0);
        this.p.setBackgroundResource(2131230872);
        this.p.setVisibility(0);
        this.w = true;
        return;
    }

    private boolean Q(String p0, boolean p1) {
        Context var1 = a.N(this.T);
        b var2 = b.F(var1);
        c var3 = var2.x(p0);
        if (var3 != null) {
            d var4 = this.T.b0();
            boolean var5 = var4.E(var3, this.p);
            if (var5) {
                d.a(this.p, null);
                this.p.setBackgroundDrawable(null);
                int var6 = a.l(this.T);
                int var7 = a.l(this.T);
                int var8 = a.l(this.T);
                int var9 = a.l(this.T);
                this.p.setPadding(var6, var7, var8, var9);
                this.p.setVisibility(0);
                this.w = true;
                return true;
            }
            return false;
        }
        if (p1) {
            this.P(2131231554);
            return true;
        }
        return false;
    }

    private void R() {
        if (this.Q == null) {
            return;
        }
        boolean var1 = a.g(this.T);
        this.Q.setClickable(var1);
        this.Q.setLongClickable(var1);
        if (var1) {
            Context var2 = a.N(this.T);
            String var3 = var2.getString(2131951749);
        } else {
        }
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
        if (this.L != var1) {
            Resources var2 = this.l.getResources();
            int var3 = a.b(this.T);
            this.L = var3;
            int var4 = a.c(this.T);
            if (var4 == 2) {
                if (this.p == null) { break; }
                this.J(var2, this.p, 2131165411, 2131165410);
                this.K(var2, this.p, 2131165409, 2131165408);
                return;
            }
            int var5 = a.c(this.T);
            if (var5 != 1) {
                int var6 = a.c(this.T);
                if (var6 == 0) {
                } else {
                    int var7 = a.c(this.T);
                    if (var7 != 10) { break; }
                    if (this.m == null) { break; }
                    this.J(var2, this.m, 2131165430, 2131165429);
                    return;
                }
            }
            if (this.m != null) {
                this.J(var2, this.m, 2131165426, 2131165425);
                boolean var8 = this.G();
                if (var8) {
                    int var9 = var2.getDimensionPixelSize(2131165427);
                    float var10 = var2.getDimension(2131165418);
                } else {
                    int var11 = var2.getDimensionPixelSize(2131165428);
                    float var12 = var2.getDimension(2131165419);
                }
                this.v.setMinimumHeight(var11);
                this.g.setTextSize(0, var12);
            }
            if (this.p != null) {
                this.J(var2, this.p, 2131165423, 2131165422);
                this.K(var2, this.p, 2131165421, 2131165420);
            }
        }
        return;
    }

    private void u(long p0) {
        if (this.a != null) {
            Drawable var1 = this.a.getBackground();
            Drawable var2 = var1.mutate();
            boolean var3 = a.G(this.T);
            if (var3) {
                long var4 = a.H(this.T);
                if (this.T > 0) {
                    Drawable var5 = var2.getDrawable(0);
                    Drawable var6 = var5.mutate();
                    long var7 = a.H(this.T);
                    boolean var8 = var6.setLevel(r5);
                } else {
                    Drawable var9 = var2.getDrawable(0);
                    boolean var10 = var9.setLevel(0);
                }
                long var11 = a.I(this.T);
                if (this.T > 0) {
                    Drawable var12 = var2.getDrawable(1);
                    long var13 = a.I(this.T);
                    boolean var14 = var12.setLevel(r14);
                    return;
                }
                Drawable var15 = var2.getDrawable(1);
                boolean var16 = var15.setLevel(0);
                return;
            }
            Drawable var17 = var2.getDrawable(0);
            boolean var18 = var17.setLevel(0);
            Drawable var19 = var2.getDrawable(1);
            boolean var20 = var19.setLevel(0);
        }
        return;
    }

    private void v(j p0) {
        boolean var1 = p0.isDirectory();
        if (var1) {
            boolean var2 = a.v(this.T);
            int var3 = p0.k(var2);
            this.G = var3;
            Object var4 = this.n.getTag();
            if (var4 == null) {
                if (this.G == 0) {
                    boolean var5 = e0.U(p0);
                    if (var5) {
                        boolean var6 = p0.J0();
                        if (var6) {
                            Drawable var7 = a.j(this.T, p0, true, 1);
                            this.n.setImageDrawable(var7);
                            return;
                        }
                        Drawable var8 = a.j(this.T, p0, true, this.G);
                        this.n.setImageDrawable(var8);
                        return;
                    }
                }
                Drawable var9 = a.j(this.T, p0, true, this.G);
                this.n.setImageDrawable(var9);
            }
        }
        return;
    }

    private void w(j p0) {
        CharSequence var1 = this.E(p0);
        this.g.setText(var1);
        boolean var2 = a.F(this.T);
        if (var2) {
            String var3 = this.C(p0);
            this.g.setContentDescription(var3);
        }
        return;
    }

    private void x(j p0) {
        int var1 = a.c(this.T);
        if (var1 == 12) {
            boolean var2 = p0.isDirectory();
            if (!var2) { break; }
            this.w(p0);
            return;
        }
        if (this.k != null) {
            boolean var3 = p0.isDirectory();
            if (var3) {
                int var4 = a.c(this.T);
                if (var4 == 10) {
                    if (this.G >= 0) {
                        StringBuilder var5 = new StringBuilder("(");
                        String var6 = y5.l(var5, this.G, ")");
                        SpannableString var7 = new SpannableString(var6);
                        this.k.setText(var7);
                        return;
                    }
                    this.k.setText("");
                    return;
                }
                boolean var8 = a.q(this.T);
                if (var8) {
                    StringBuilder var9 = new StringBuilder();
                    boolean var10 = a.v(this.T);
                    String var11 = p0.z(var10);
                    var9.append(var11);
                    Context var12 = this.T.getContext();
                    String var13 = e0.l(var12, this.I, r4);
                    StringBuilder var14 = new StringBuilder(" (");
                    var14.append(var13);
                    var14.append(")");
                    String var15 = var14.toString();
                    var9.append(var15);
                    String var16 = var9.toString();
                    this.k.setText(var16);
                    return;
                }
                boolean var17 = a.v(this.T);
                String var18 = p0.z(var17);
                this.k.setText(var18);
                return;
            }
            boolean var19 = a.v(this.T);
            String var20 = p0.z(var19);
            this.k.setText(var20);
        }
        return;
    }

    private void y(j p0, boolean p1, long p2, boolean p3) {
        this.x = p1;
        this.z = p2;
        c0 var1 = p0.x();
        this.A = var1;
        String var2 = p0.s();
        String var3 = h1.j(var2);
        this.B = var3;
        String var4 = p0.m();
        this.C = var4;
        String var5 = p0.H();
        this.y = var5;
        boolean var6 = d0.s(p0);
        this.D = var6;
        this.E = p3;
        this.o.setVisibility(8);
        this.K = null;
        if (this.w) {
            if (this.p != null) {
                this.p.setVisibility(8);
                d var7 = this.T.b0();
                var7.k(this.p);
                this.w = false;
            }
        }
        d var8 = this.T.b0();
        var8.k(this.n);
        if (this.J != null) {
            boolean var9 = this.J.e();
            this.J = null;
        }
        this.n.setTag(null);
        this.I = 0L;
        this.M = false;
        if ((this.g instanceof GridFilenameTextView)) {
            if (p1) {
                this.g.setUseFilenameEllipsize(false);
            } else {
                this.g.setUseFilenameEllipsize(true);
            }
        }
        if (!p1) {
            d var10 = this.T.b0();
            boolean var11 = var10.F(p0, this.n, this.S);
        } else {
            i var12 = a.h(this.T);
            boolean var13 = i.g0(var12);
            if (var13) {
                d var14 = this.T.b0();
                boolean var15 = var14.F(p0, this.n, this.S);
                if (this.p == null) { break; }
                boolean var16 = a.i(this.T);
                if (!var16) { break; }
                this.L(p0, true);
            } else {
                i var17 = a.h(this.T);
                if (var17 == i.t1) {
                    boolean var18 = a.Y1(p0);
                    if (!var18) { break; }
                    d var19 = this.T.b0();
                    boolean var20 = var19.F(p0, this.n, this.S);
                } else {
                    if (this.p != null) {
                        boolean var21 = a.i(this.T);
                        if (var21) {
                            this.L(p0, false);
                        }
                    }
                }
            }
        }
        this.G = -1;
        if (0 == 0) {
            Drawable var22 = a.j(this.T, p0, p1, -1);
            this.n.setImageDrawable(var22);
        }
        boolean var23 = p0.g();
        if (var23) {
            this.q.setVisibility(0);
        } else {
            this.q.setVisibility(4);
        }
        if (this.g != null) {
            boolean var24 = this.T.B0();
            if (var24) {
                this.g.setVisibility(0);
                this.F = true;
            } else {
                this.g.setVisibility(8);
                this.F = false;
            }
        }
        boolean var25 = p0.isHidden();
        this.I(this.n, var25);
        return;
    }

    public String B() {
        return this.y;
    }

    public String D(j p0) {
        String var1 = h1.t(p0);
        boolean var2 = "/".equals(var1);
        if (var2) {
            return "/";
        }
        String var3 = l.l(var1, "/");
        return var3;
    }

    public void t() {
        this.y = null;
        return;
    }

    public void z(j p0, int p1) {
        this.H = p1;
        this.R();
        if (p0 == null) {
            return;
        }
        this.s();
        boolean var1 = p0.isDirectory();
        long var2 = p0.j();
        boolean var3 = p0.isHidden();
        if (this.y != null) {
            String var4 = p0.H();
            boolean var5 = this.y.equals(var4);
            if (var5) {
                if (this.x == var1) {
                    if (r6 == 0) {
                        if (this.E == var3) {
                            boolean var6 = this.T.B0();
                            if (this.F == var6) { break; }
                        }
                    }
                }
            }
        }
        this.y(p0, var1, var2, r4, var3);
        this.A(p0, p1, var1);
        return;
    }
}
