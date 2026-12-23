// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.PathBar (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import ax.l6.i;
import ax.x6.o0;
import ax.x6.s1;

public class PathBar extends FrameLayout {

    private String A0;
    private String B0;
    private String C0;
    private boolean D0;
    private o0 E0;
    private int F0;
    private int G0;
    private boolean H0;
    private i I0;
    private int J0;
    private int K0;
    private boolean L0;
    private s1 M0;
    private HorizontalScrollView n0;
    private LinearLayout o0;
    private ViewGroup p0;
    private RelativeLayout q;
    private TextView q0;
    private View r0;
    private TextView s0;
    private View t0;
    private View u0;
    private TextView v0;
    private PieProgress w0;
    private PathBar$h x0;
    private TextView y0;
    private View z0;

    public PathBar(Context p0, AttributeSet p1) {
        super(p0, p1);
        this.G0 = 0;
        this.H0 = 0;
        this.L0 = 1;
        this.k(p0);
        return;
    }

    public static o0 a(PathBar p0) {
        return p0.E0;
    }

    public static PathBar$h b(PathBar p0) {
        return p0.x0;
    }

    public static String c(PathBar p0) {
        return p0.C0;
    }

    public static boolean d(PathBar p0, String p1) {
        boolean var1 = p0.l(p1);
        return var1;
    }

    public static String e(PathBar p0) {
        return p0.B0;
    }

    public static HorizontalScrollView f(PathBar p0) {
        return p0.n0;
    }

    private void g(String p0, String p1, boolean p2) {
        Context var1 = this.getContext();
        Object var2 = var1.getSystemService("layout_inflater");
        if (this.G0 != 2) {
            // jump to target [offset 12]
        }
        View var6 = var2.inflate(2131558672, this.o0, 0);
        View var7 = var6.inflate(2131558671, this.o0, 0);
        View var8 = var7.findViewById(2131361987);
        var8.setText(p0);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 5]
        }
        var8.setTextColor(this.K0);
        PathBar$g var14 = new PathBar$g(this, p1);
        var8.setOnClickListener(var14);
        this.o0.addView(var7);
        return;
    }

    private void j() {
        if (this.q0 == null || this.q0 == 0) {
            // jump to target [offset 5]
        }
        this.q0.setVisibility(8);
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 5]
        }
        this.r0.setVisibility(8);
        return;
    }

    private boolean l(String p0) {
        String var1 = this.E0.e();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 31]
        }
        i var5 = this.E0.d();
        if (var5 == i.D0) {
            // jump to target [offset 21]
        }
        b var9 = c.q("ISROOT!! ROOTPATH NULL");
        String var10 = this.E0.toString();
        b var11 = var9.g(var10);
        var11.h();
        return 0;
        String var14 = this.E0.e();
        boolean var15 = var14.equals(0);
        return var15;
    }

    private void m() {
        if (this.z0 == null || this.z0 == 0) {
            // jump to target [offset 36]
        }
        boolean var4 = this.l(this.C0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 21]
        }
        i var8 = this.E0.d();
        boolean var9 = i.r0(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 9]
        }
        this.z0.setVisibility(0);
        return;
        this.z0.setVisibility(8);
        return;
    }

    private void n() {
        i var1 = this.E0.d();
        boolean var2 = i.L(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 34]
        }
        boolean var6 = this.l(this.C0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 20]
        }
        if (this.I0 != null && this.I0 != 0) {
            // jump to target [offset 16]
        }
        if (this.L0 == null || this.L0 == 0) {
            // jump to target [offset 12]
        }
        if (this.M0 == null || this.M0 == 0) {
            // jump to target [offset 8]
        }
        this.u0.setVisibility(0);
        return;
        this.u0.setVisibility(8);
        return;
        i var23 = this.E0.d();
        if (var23 != i.N0) {
            // jump to target [offset 60]
        }
        this.u0.setVisibility(0);
        boolean var28 = s.b();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 22]
        }
        this.v0.setText(2131952271);
        Context var33 = this.u0.getContext();
        String var34 = var33.getString(2131952271);
        this.u0.setContentDescription(var34);
        this.u0.setText(2131952258);
        Context var37 = this.u0.getContext();
        String var38 = var37.getString(2131952258);
        this.u0.setContentDescription(var38);
        this.w0.setVisibility(8);
        return;
        i var42 = this.E0.d();
        boolean var43 = i.q0(var42);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 32]
        }
        boolean var47 = this.l(this.C0);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 18]
        }
        if (this.M0 == null || this.M0 == 0) {
            // jump to target [offset 14]
        }
        if (this.M0 == null || this.M0 == 0) {
            // jump to target [offset 8]
        }
        this.y0.setVisibility(this.u0);
        return;
        this.y0.setVisibility(8);
        return;
        i var61 = this.E0.d();
        if (i.R0 != var61) {
            // jump to target [offset 31]
        }
        if (this.M0 == null || this.M0 == 0) {
            // jump to target [offset 22]
        }
        if (this.M0 == null || this.M0 == 0) {
            // jump to target [offset 16]
        }
        boolean var71 = i0.G0(this.C0);
        if (var71 == null || var71 == 0) {
            // jump to target [offset 8]
        }
        this.y0.setVisibility(this.u0);
        return;
        this.y0.setVisibility(8);
        return;
    }

    private void o(Context p0, View p1) {
        int var1 = p1.getPaddingLeft();
        int var2 = p1.getPaddingRight();
        int var3 = p1.getPaddingTop();
        int var4 = p1.getPaddingBottom();
        Drawable var5 = a.c(p0, 2131230890);
        p1.setBackgroundDrawable(var5);
        p1.setPadding(var1, var3, var2, var4);
        return;
    }

    private void p(String p0, boolean p1) {
        this.B0 = p0;
        boolean var2 = l.b();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 8]
        }
        this.t0.setVisibility(8);
        return;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        this.t0.setVisibility(0);
        return;
        this.t0.setVisibility(8);
        return;
    }

    private void q() {
        Context var1 = this.getContext();
        Drawable var2 = b.j(var1, i.t0, 1);
        this.q0.setCompoundDrawables(var2, 0, 0, 0);
        this.q0.setCompoundDrawablePadding(0);
        this.q0.setVisibility(0);
        Context var6 = this.getContext();
        String var7 = var6.getString(2131952170);
        this.q0.setContentDescription(var7);
        if (this.G0 == 2) {
            // jump to target [offset 5]
        }
        if (this.G0 != 3) {
            // jump to target [offset 7]
        }
        this.r0.setVisibility(0);
        PathBar$f var16 = new PathBar$f(this);
        this.q0.setOnClickListener(var16);
        return;
    }

    private void r() {
        Context var1 = this.getContext();
        Drawable var2 = b.j(var1, this.I0, 1);
        this.q0.setCompoundDrawables(var2, 0, 0, 0);
        this.q0.setCompoundDrawablePadding(0);
        Context var5 = this.getContext();
        String var6 = this.I0.E(var5);
        this.q0.setContentDescription(var6);
        this.q0.setVisibility(0);
        if (this.G0 == 2) {
            // jump to target [offset 5]
        }
        if (this.G0 != 3) {
            // jump to target [offset 7]
        }
        this.r0.setVisibility(0);
        PathBar$e var16 = new PathBar$e(this);
        this.q0.setOnClickListener(var16);
        return;
    }

    private void setAnalyzeButtonProgress(float p0) {
        String var1 = v.Q(p0);
        this.v0.setText(var1);
        this.w0.setProgressPercent(p0);
        return;
    }

    private void t(boolean p0) {
        i var1 = this.E0.d();
        int var2 = b.k(var1, 0);
        if (var2 <= 0) {
            // jump to target [offset 59]
        }
        Context var6 = this.getContext();
        i var7 = this.E0.d();
        Drawable var8 = b.j(var6, var7, p0);
        this.s0.setCompoundDrawables(var8, 0, 0, 0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 25]
        }
        if (this.A0 == null || this.A0 == 0) {
            // jump to target [offset 15]
        }
        boolean var16 = "".equals(this.A0);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        this.s0.setCompoundDrawablePadding(0);
        this.s0.setCompoundDrawablePadding(0);
        this.s0.setText("");
        this.s0.setCompoundDrawablePadding(0);
        this.s0.setText(this.A0);
        if (this.s0 == null || this.s0 == 0) {
            // jump to target [offset 5]
        }
        this.s0.setTextColor(this.K0);
        this.s0.setCompoundDrawablePadding(0);
        Context var30 = this.getContext();
        String var31 = var30.getString(2131952142);
        this.s0.setContentDescription(var31);
        return;
    }

    public int getParentButtonId() {
        return 2131362396;
    }

    public void h(String p0) {
        Looper var1 = Looper.getMainLooper();
        Thread var2 = var1.getThread();
        Thread var3 = Thread.currentThread();
        if (var2 == var3) {
            // jump to target [offset 29]
        }
        b var7 = c.h();
        b var8 = var7.d("CD!!!");
        b var9 = var8.j();
        String var10 = this.E0.toString();
        b var11 = var9.g(var10);
        var11.h();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        this.o0.removeAllViews();
        this.o0.addView(this.p0);
        String var18 = this.E0.e();
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        return;
        String var23 = h1.w(this.E0, p0, Boolean.TRUE);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 56]
        }
        b var27 = c.h();
        b var28 = var27.d("PTHBNU!!");
        b var29 = var28.j();
        StringBuilder var30 = new StringBuilder();
        String var31 = this.E0.toString();
        StringBuilder var32 = var30.append(var31);
        StringBuilder var33 = var30.append(":");
        String var34 = this.E0.e();
        StringBuilder var35 = var30.append(var34);
        String var36 = var30.toString();
        b var37 = var29.g(var36);
        var37.h();
        return;
        String[] var40 = var36.split(File.separator);
        if (File.separator <= 0) {
            // jump to target [offset 14]
        }
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 10]
        }
        this.g(var40[this.D0], var37, 1);
        String var48 = this.E0.e();
        StringBuilder var49 = new StringBuilder(var48);
        if (0 >= r5) {
            // jump to target [offset 50]
        }
        int var53 = var40[this.D0][0].length();
        if (var53 != null && var53 != 0) {
            // jump to target [offset 3]
        }
        String var57 = var49.toString();
        boolean var58 = var57.endsWith("/");
        if (var58 == null || var58 == 0) {
            // jump to target [offset 10]
        }
        StringBuilder var62 = var49.append(var40[this.D0][0]);
        String var63 = var49.toString();
        String var64 = d.e(var49, File.separator, var40[this.D0][0]);
        if (0 != "/") {
            // jump to target [offset 4]
        }
        this.g(var40[this.D0][0], var64, 0);
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 9]
        }
        String var72 = this.E0.e();
        String var73 = h1.s(var37);
        this.C0 = var37;
        boolean var75 = this.l(var37);
        if (var75 == null || var75 == 0) {
            // jump to target [offset 19]
        }
        boolean var79 = l.K();
        if (var79 == null || var79 == 0) {
            // jump to target [offset 6]
        }
        this.p(var37, 1);
        this.p(var37, 0);
        this.t(1);
        this.p(var79, 1);
        this.t(0);
        this.n();
        this.m();
        PathBar$d var90 = new PathBar$d(this);
        boolean var91 = this.post(var90);
        return;
    }

    public void i() {
        this.M0 = 0;
        this.n();
        return;
    }

    public void k(Context p0) {
        LayoutInflater var1 = LayoutInflater.from(p0);
        View var2 = var1.inflate(2131558670, this, 0);
        this.q = var2;
        this.addView(var2);
        int var5 = b.b(p0, 2131100753);
        this.J0 = var5;
        int var7 = b.b(p0, 2131100752);
        this.K0 = var7;
        View var9 = this.q.findViewById(2131362827);
        this.n0 = var9;
        View var11 = var9.findViewById(2131362066);
        this.o0 = var11;
        int var13 = l.k();
        this.F0 = var13;
        int var15 = l.o(var13);
        this.G0 = var15;
        if (var15 != 2) {
            // jump to target [offset 14]
        }
        View var20 = var1.inflate(2131558674, this.o0, 0);
        this.p0 = var20;
        View var22 = var20.inflate(2131558673, this.o0, 0);
        this.p0 = var22;
        View var24 = var22.findViewById(2131362396);
        this.q0 = var24;
        View var26 = this.p0.findViewById(2131362810);
        this.r0 = var26;
        this.q();
        View var29 = this.p0.findViewById(2131362809);
        this.s0 = var29;
        PathBar$a var31 = new PathBar$a(this);
        var29.setOnClickListener(var31);
        this.o0.addView(this.p0);
        this.n0.setHorizontalScrollBarEnabled(0);
        this.n0.setHorizontalFadingEdgeEnabled(1);
        View var36 = this.q.findViewById(2131361989);
        this.u0 = var36;
        PathBar$b var38 = new PathBar$b(this);
        var36.setOnClickListener(var38);
        View var40 = this.q.findViewById(2131361990);
        this.v0 = var40;
        View var42 = this.q.findViewById(2131362728);
        this.w0 = var42;
        this.o(p0, this.u0);
        View var45 = this.q.findViewById(2131362972);
        this.y0 = var45;
        View var47 = this.q.findViewById(2131361993);
        this.t0 = var47;
        PathBar$c var49 = new PathBar$c(this);
        var47.setOnClickListener(var49);
        this.B0 = "/";
        return;
    }

    public void s(boolean p0) {
        this.L0 = p0;
        this.n();
        return;
    }

    public void setActionButtonEnabled(boolean p0) {
        int var1 = this.o0.getChildCount();
        if (0 >= var1) {
            // jump to target [offset 29]
        }
        View var5 = this.o0.getChildAt(0);
        if ((var5 instanceof ViewGroup) == null || (var5 instanceof ViewGroup) == 0) {
            // jump to target [offset 16]
        }
        View var9 = var5.findViewById(2131361987);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 5]
        }
        var9.setEnabled(p0);
        this.q0.setEnabled(p0);
        this.s0.setEnabled(p0);
        this.n0.setEnabled(p0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 6]
        }
        this.n();
        this.u0.setVisibility(8);
        this.u0.setEnabled(p0);
        if (this.z0 == null || this.z0 == 0) {
            // jump to target [offset 16]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 6]
        }
        this.m();
        this.z0.setVisibility(8);
        this.z0.setEnabled(p0);
        return;
    }

    public void setIsArchiveFile(boolean p0) {
        this.H0 = p0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        this.j();
        return;
    }

    public void setIsTwoDepth(boolean p0) {
        this.D0 = p0;
        return;
    }

    public void setLocationUnit(o0 p0) {
        this.E0 = p0;
        return;
    }

    public void setParentLocation(i p0) {
        this.I0 = p0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 6]
        }
        this.r();
        return;
        this.q();
        return;
    }

    public void setPathBarListener(PathBar$h p0) {
        this.x0 = p0;
        return;
    }

    public void setRootInfo(String p0) {
        this.A0 = p0;
        this.t(1);
        return;
    }

    public void setRootTitle(String p0) {
        this.A0 = p0;
        return;
    }

    public void setStorageSpace(s1 p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.M0 = p0;
        i var6 = this.E0.d();
        boolean var7 = i.L(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 25]
        }
        if (var7 == null || var7 == 0) {
            // jump to target [offset 13]
        }
        this.setAnalyzeButtonProgress(-1082130432);
        if (-1082130432 == null || -1082130432 == 0) {
            // jump to target [offset 24]
        }
        Context var18 = this.getContext();
        String var19 = e0.p(var18, this.M0.b, r2, this.M0.a, r4, e0$a.Y);
        this.y0.setText(var19);
        this.y0.setText("");
        this.n();
        return;
    }
}
