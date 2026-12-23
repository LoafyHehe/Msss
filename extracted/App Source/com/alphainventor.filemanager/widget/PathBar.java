// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        this.H0 = false;
        this.L0 = true;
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
        if (this.G0 == 2) {
            View var3 = var2.inflate(2131558672, this.o0, false);
        } else {
            View var4 = var2.inflate(2131558671, this.o0, false);
        }
        View var5 = var4.findViewById(2131361987);
        var5.setText(p0);
        if (p2) {
        } else {
        }
        var5.setTextColor(this.K0);
        PathBar$g var6 = new PathBar$g(this, p1);
        var5.setOnClickListener(var6);
        this.o0.addView(var4);
        return;
    }

    private void j() {
        if (this.q0 != null) {
            this.q0.setVisibility(8);
        }
        if (this.r0 != null) {
            this.r0.setVisibility(8);
        }
        return;
    }

    private boolean l(String p0) {
        String var1 = this.E0.e();
        if (var1 == null) {
            i var2 = this.E0.d();
            if (var2 != i.D0) {
                b var3 = c.q("ISROOT!! ROOTPATH NULL");
                String var4 = this.E0.toString();
                b var5 = var3.g(var4);
                var5.h();
            }
            return false;
        }
        String var6 = this.E0.e();
        boolean var7 = var6.equals(p0);
        return var7;
    }

    private void m() {
        if (this.z0 != null) {
            boolean var1 = this.l(this.C0);
            if (var1) {
                i var2 = this.E0.d();
                boolean var3 = i.r0(var2);
                if (var3) {
                    this.z0.setVisibility(0);
                    return;
                }
            }
            this.z0.setVisibility(8);
        }
        return;
    }

    private void n() {
        i var1 = this.E0.d();
        boolean var2 = i.L(var1);
        if (var2) {
            boolean var3 = this.l(this.C0);
            if (var3) {
                if (this.I0 == null) {
                    if (this.L0) {
                        if (this.M0 != null) {
                            this.u0.setVisibility(0);
                            return;
                        }
                    }
                }
            }
            this.u0.setVisibility(8);
            return;
        }
        i var4 = this.E0.d();
        if (var4 == i.N0) {
            this.u0.setVisibility(0);
            boolean var5 = s.b();
            if (var5) {
                this.v0.setText(2131952271);
                Context var6 = this.u0.getContext();
                String var7 = var6.getString(2131952271);
                this.u0.setContentDescription(var7);
            } else {
                this.v0.setText(2131952258);
                Context var8 = this.u0.getContext();
                String var9 = var8.getString(2131952258);
                this.u0.setContentDescription(var9);
            }
            this.w0.setVisibility(8);
            return;
        }
        i var10 = this.E0.d();
        boolean var11 = i.q0(var10);
        if (var11) {
            boolean var12 = this.l(this.C0);
            if (var12) {
                if (this.M0 != null) {
                    if (this.M0 != null) {
                        this.y0.setVisibility(0);
                        return;
                    }
                }
            }
            this.y0.setVisibility(8);
            return;
        }
        i var13 = this.E0.d();
        if (i.R0 == var13) {
            if (this.M0 != null) {
                if (this.M0 != null) {
                    boolean var14 = i0.G0(this.C0);
                    if (var14) {
                        this.y0.setVisibility(0);
                        return;
                    }
                }
            }
            this.y0.setVisibility(8);
        }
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
        boolean var1 = l.b();
        if (var1) {
            this.t0.setVisibility(8);
            return;
        }
        if (p1) {
            this.t0.setVisibility(0);
            return;
        }
        this.t0.setVisibility(8);
        return;
    }

    private void q() {
        Context var1 = this.getContext();
        Drawable var2 = b.j(var1, i.t0, true);
        this.q0.setCompoundDrawables(var2, null, null, null);
        this.q0.setCompoundDrawablePadding(0);
        this.q0.setVisibility(0);
        Context var3 = this.getContext();
        String var4 = var3.getString(2131952170);
        this.q0.setContentDescription(var4);
        if (this.G0 != 2) {
            if (this.G0 != 3) { break; }
        }
        this.r0.setVisibility(0);
        PathBar$f var5 = new PathBar$f(this);
        this.q0.setOnClickListener(var5);
        return;
    }

    private void r() {
        Context var1 = this.getContext();
        Drawable var2 = b.j(var1, this.I0, true);
        this.q0.setCompoundDrawables(var2, null, null, null);
        this.q0.setCompoundDrawablePadding(0);
        Context var3 = this.getContext();
        String var4 = this.I0.E(var3);
        this.q0.setContentDescription(var4);
        this.q0.setVisibility(0);
        if (this.G0 != 2) {
            if (this.G0 != 3) { break; }
        }
        this.r0.setVisibility(0);
        PathBar$e var5 = new PathBar$e(this);
        this.q0.setOnClickListener(var5);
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
        int var2 = b.k(var1, null);
        if (var2 > 0) {
            Context var3 = this.getContext();
            i var4 = this.E0.d();
            Drawable var5 = b.j(var3, var4, p0);
            this.s0.setCompoundDrawables(var5, null, null, null);
            if (p0) {
                if (this.A0 != null) {
                    boolean var6 = "".equals(this.A0);
                    if (var6) {
                    } else {
                        this.s0.setCompoundDrawablePadding(0);
                    }
                }
                this.s0.setCompoundDrawablePadding(0);
            } else {
                this.s0.setText("");
                this.s0.setCompoundDrawablePadding(0);
                this.s0.setText(this.A0);
                if (p0) {
                } else {
                }
                this.s0.setTextColor(this.K0);
                this.s0.setCompoundDrawablePadding(0);
            }
        }
        Context var7 = this.getContext();
        String var8 = var7.getString(2131952142);
        this.s0.setContentDescription(var8);
        return;
    }

    public int getParentButtonId() {
        return 2131362396;
    }

    public void h(String p0) {
        Looper var1 = Looper.getMainLooper();
        Thread var2 = var1.getThread();
        Thread var3 = Thread.currentThread();
        if (var2 != var3) {
            b var4 = c.h();
            b var5 = var4.d("CD!!!");
            b var6 = var5.j();
            String var7 = this.E0.toString();
            b var8 = var6.g(var7);
            var8.h();
        }
        if (p0 == null) {
        } else {
            this.o0.removeAllViews();
            this.o0.addView(this.p0);
            String var9 = this.E0.e();
            if (var9 != null) { break; }
        }
        return;
        String var10 = h1.w(this.E0, p0, Boolean.TRUE);
        if (var10 == null) {
            b var11 = c.h();
            b var12 = var11.d("PTHBNU!!");
            b var13 = var12.j();
            StringBuilder var14 = new StringBuilder();
            String var15 = this.E0.toString();
            var14.append(var15);
            var14.append(":");
            String var16 = this.E0.e();
            var14.append(var16);
            String var17 = var14.toString();
            b var18 = var13.g(var17);
            var18.h();
            return;
        }
        String[] var19 = var10.split(File.separator);
        if (var19.length > 0) {
            if (this.D0) {
                this.g(var19[(var19.length - 1)], p0, true);
            } else {
                String var20 = this.E0.e();
                StringBuilder var21 = new StringBuilder(var20);
                if (0 < var19.length) {
                    int var22 = var19[0].length();
                    if (var22 == 0) {
                    } else {
                        String var23 = var21.toString();
                        boolean var24 = var23.endsWith("/");
                        if (var24) {
                            var21.append(var19[0]);
                            String var25 = var21.toString();
                        } else {
                            String var26 = d.e(var21, File.separator, var19[0]);
                        }
                        if (0 == (var19.length - 1)) {
                        } else {
                        }
                        this.g(var19[0], var26, false);
                    }
                    continue;
                }
            }
        }
        if (this.D0) {
            String var27 = this.E0.e();
        } else {
            String var28 = h1.s(p0);
        }
        this.C0 = p0;
        boolean var29 = this.l(p0);
        if (var29) {
            boolean var30 = l.K();
            if (var30) {
                this.p(p0, true);
            } else {
                this.p(p0, false);
            }
            this.t(true);
        } else {
            this.p(var28, true);
            this.t(false);
        }
        this.n();
        this.m();
        PathBar$d var31 = new PathBar$d(this);
        boolean var32 = this.post(var31);
        return;
    }

    public void i() {
        this.M0 = null;
        this.n();
        return;
    }

    public void k(Context p0) {
        LayoutInflater var1 = LayoutInflater.from(p0);
        View var2 = var1.inflate(2131558670, this, false);
        this.q = var2;
        this.addView(var2);
        int var3 = b.b(p0, 2131100753);
        this.J0 = var3;
        int var4 = b.b(p0, 2131100752);
        this.K0 = var4;
        View var5 = this.q.findViewById(2131362827);
        this.n0 = var5;
        View var6 = var5.findViewById(2131362066);
        this.o0 = var6;
        int var7 = l.k();
        this.F0 = var7;
        int var8 = l.o(var7);
        this.G0 = var8;
        if (var8 == 2) {
            View var9 = var1.inflate(2131558674, this.o0, false);
            this.p0 = var9;
        } else {
            View var10 = var1.inflate(2131558673, this.o0, false);
            this.p0 = var10;
        }
        View var11 = var10.findViewById(2131362396);
        this.q0 = var11;
        View var12 = this.p0.findViewById(2131362810);
        this.r0 = var12;
        this.q();
        View var13 = this.p0.findViewById(2131362809);
        this.s0 = var13;
        PathBar$a var14 = new PathBar$a(this);
        var13.setOnClickListener(var14);
        this.o0.addView(this.p0);
        this.n0.setHorizontalScrollBarEnabled(false);
        this.n0.setHorizontalFadingEdgeEnabled(true);
        View var15 = this.q.findViewById(2131361989);
        this.u0 = var15;
        PathBar$b var16 = new PathBar$b(this);
        var15.setOnClickListener(var16);
        View var17 = this.q.findViewById(2131361990);
        this.v0 = var17;
        View var18 = this.q.findViewById(2131362728);
        this.w0 = var18;
        this.o(p0, this.u0);
        View var19 = this.q.findViewById(2131362972);
        this.y0 = var19;
        View var20 = this.q.findViewById(2131361993);
        this.t0 = var20;
        PathBar$c var21 = new PathBar$c(this);
        var20.setOnClickListener(var21);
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
        if (0 < var1) {
            View var2 = this.o0.getChildAt(0);
            if ((var2 instanceof ViewGroup)) {
                View var3 = var2.findViewById(2131361987);
                if (var3 != null) {
                    var3.setEnabled(p0);
                }
            }
            continue;
        }
        this.q0.setEnabled(p0);
        this.s0.setEnabled(p0);
        this.n0.setEnabled(p0);
        if (p0) {
            this.n();
        } else {
            this.u0.setVisibility(8);
        }
        this.u0.setEnabled(p0);
        if (this.z0 != null) {
            if (p0) {
                this.m();
            } else {
                this.z0.setVisibility(8);
            }
            this.z0.setEnabled(p0);
        }
        return;
    }

    public void setIsArchiveFile(boolean p0) {
        this.H0 = p0;
        if (p0) {
            this.j();
        }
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
        if (p0 != null) {
            this.r();
            return;
        }
        this.q();
        return;
    }

    public void setPathBarListener(PathBar$h p0) {
        this.x0 = p0;
        return;
    }

    public void setRootInfo(String p0) {
        this.A0 = p0;
        this.t(true);
        return;
    }

    public void setRootTitle(String p0) {
        this.A0 = p0;
        return;
    }

    public void setStorageSpace(s1 p0) {
        if (p0 == null) {
            return;
        }
        this.M0 = p0;
        i var1 = this.E0.d();
        boolean var2 = i.L(var1);
        if (var2) {
            if (var2) {
            } else {
            }
            this.setAnalyzeButtonProgress(-1082130432);
        } else {
            if (var2) {
                Context var3 = this.getContext();
                String var4 = e0.p(var3, this.M0.b, r2, this.M0.a, r4, e0$a.Y);
                this.y0.setText(var4);
            } else {
                this.y0.setText("");
            }
        }
        this.n();
        return;
    }
}
