// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.android.ex.photo.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.android.ex.photo;

import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import ax.v7.a;
import java.util.Map;
import java.util.Set;

public class f implements a$a, ViewPager$j, PhotoViewPager$c, a$a, e {

    public static int W0;
    public static int X0;
    private final Map A0;
    private final Set B0;
    private boolean C0;
    private boolean D0;
    protected boolean E0;
    protected float F0;
    protected String G0;
    protected String H0;
    private boolean I0;
    protected boolean J0;
    protected int K0;
    protected int L0;
    protected int M0;
    protected int N0;
    protected boolean O0;
    protected boolean P0;
    private final AccessibilityManager Q0;
    protected f$h R0;
    protected final Handler S0;
    private long T0;
    protected boolean U0;
    private final Runnable V0;
    private int X;
    private final View$OnSystemUiVisibilityChangeListener Y;
    private String Z;
    private String n0;
    private int o0;
    private int p0;
    private final f$g q;
    private String q0;
    private String[] r0;
    protected int s0;
    protected boolean t0;
    protected View u0;
    protected View v0;
    protected PhotoViewPager w0;
    protected ImageView x0;
    protected ax.u7.c y0;
    protected boolean z0;

    public f(f$g p0) {
        super();
        this.o0 = -1;
        this.s0 = -1;
        HashMap var1 = new HashMap();
        this.A0 = var1;
        HashSet var2 = new HashSet();
        this.B0 = var2;
        this.E0 = true;
        Handler var3 = new Handler();
        this.S0 = var3;
        f$b var4 = new f$b(this);
        this.V0 = var4;
        this.q = p0;
        f$a var5 = new f$a(this);
        this.Y = var5;
        Context var6 = p0.a();
        Object var7 = var6.getSystemService("accessibility");
        this.Q0 = var7;
        return;
    }

    public static f$g E(f p0) {
        return p0.q;
    }

    public static int F(f p0) {
        return p0.X;
    }

    public static void G(f p0, Drawable p1) {
        p0.W(p1);
        return;
    }

    public static void H(f p0) {
        p0.h0();
        return;
    }

    public static void I(f p0) {
        p0.t0();
        return;
    }

    private int J(int p0, int p1, int p2, float p3) {
        int var1 = Math.round(((p2 - (p3 * p2)) / 1073741824));
        int var2 = Math.round((((p3 * p2) - p1) / 1073741824));
        return ((p0 - var1) - var2);
    }

    private static final String Q(String p0) {
        if (p0 == null) {
        }
        return "";
    }

    private void V() {
        if (f.X0 == 0) {
            DisplayMetrics var1 = new DisplayMetrics();
            Context var2 = this.q.a();
            Object var3 = var2.getSystemService("window");
            Display var4 = var3.getDefaultDisplay();
            var4.getMetrics(var1);
            int var5 = b.b.ordinal();
            if (f$f.a[var5] != 1) {
                int var6 = Math.min(var1.heightPixels, var1.widthPixels);
                f.X0 = var6;
                return;
            }
            int var7 = Math.min(var1.heightPixels, var1.widthPixels);
            f.X0 = ((var7 * var7) / (var7 * var7));
        }
        return;
    }

    private void W(Drawable p0) {
        if (this.I0) {
            return;
        }
        this.x0.setImageDrawable(p0);
        if (p0 != null) {
            int var1 = this.u0.getMeasuredWidth();
            if (var1 == 0) {
                ViewTreeObserver var2 = this.u0.getViewTreeObserver();
                f$e var3 = new f$e(this, this.u0);
                var2.addOnGlobalLayoutListener(var3);
            } else {
                this.t0();
            }
        }
        a var4 = this.q.getSupportLoaderManager();
        ax.e2.c var5 = var4.c(100, null, this);
        return;
    }

    private void b0(Cursor p0) {
        Iterator var1 = this.B0.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            var3.K(p0);
            continue;
        } else {
            return;
        }
        throw var4;
    }

    private void h0() {
        this.q.finish();
        this.q.overridePendingTransition(0, 0);
        return;
    }

    private void q0() {
        boolean var1 = this.S0.postDelayed(this.V0, this.T0, r3);
        return;
    }

    private void t0() {
        int var1 = this.u0.getMeasuredWidth();
        int var2 = this.u0.getMeasuredHeight();
        this.x0.setVisibility(0);
        float var3 = Math.max((this.M0 / r4), (this.N0 / r5));
        int var4 = this.J(this.K0, this.M0, var1, var3);
        int var5 = this.J(this.L0, this.N0, var2, var3);
        this.v0.setAlpha(0);
        ViewPropertyAnimator var6 = this.v0.animate();
        ViewPropertyAnimator var7 = var6.alpha(1065353216);
        ViewPropertyAnimator var8 = var7.setDuration(250L, r8);
        var8.start();
        this.v0.setVisibility(0);
        this.x0.setScaleX(var3);
        this.x0.setScaleY(var3);
        this.x0.setTranslationX(var4);
        this.x0.setTranslationY(var5);
        f$c var9 = new f$c(this);
        ViewPropertyAnimator var10 = this.x0.animate();
        ViewPropertyAnimator var11 = var10.scaleX(1065353216);
        ViewPropertyAnimator var12 = var11.scaleY(1065353216);
        ViewPropertyAnimator var13 = var12.translationX(0);
        ViewPropertyAnimator var14 = var13.translationY(0);
        ViewPropertyAnimator var15 = var14.setDuration(250L, r8);
        ViewPropertyAnimator var16 = var15.withEndAction(var9);
        var15.start();
        return;
    }

    private void u0() {
        Intent var1 = this.q.getIntent();
        int var2 = this.u0.getMeasuredWidth();
        int var3 = this.u0.getMeasuredHeight();
        float var4 = Math.max((this.M0 / r3), (this.N0 / r4));
        int var5 = this.J(this.K0, this.M0, var2, var4);
        int var6 = this.J(this.L0, this.N0, var3, var4);
        ViewPropertyAnimator var7 = this.v0.animate();
        ViewPropertyAnimator var8 = var7.alpha(0);
        ViewPropertyAnimator var9 = var8.setDuration(250L, r6);
        var9.start();
        this.v0.setVisibility(0);
        f$d var10 = new f$d(this);
        int var11 = this.x0.getVisibility();
        if (var11 == 0) {
            ViewPropertyAnimator var12 = this.x0.animate();
            ViewPropertyAnimator var13 = var12.scaleX(var4);
            ViewPropertyAnimator var14 = var13.scaleY(var4);
            ViewPropertyAnimator var15 = var14.translationX(var5);
            ViewPropertyAnimator var16 = var15.translationY(var6);
            ViewPropertyAnimator var17 = var16.setDuration(250L, r6);
        } else {
            ViewPropertyAnimator var18 = this.w0.animate();
            ViewPropertyAnimator var19 = var18.scaleX(var4);
            ViewPropertyAnimator var20 = var19.scaleY(var4);
            ViewPropertyAnimator var21 = var20.translationX(var5);
            ViewPropertyAnimator var22 = var21.translationY(var6);
            ViewPropertyAnimator var23 = var22.setDuration(250L, r6);
        }
        boolean var24 = this.n0.equals(this.q0);
        if (!var24) {
            ViewPropertyAnimator var25 = var23.alpha(0);
        }
        ViewPropertyAnimator var26 = var23.withEndAction(var10);
        var23.start();
        return;
    }

    public void A(a p0, Cursor p1) {
        return;
    }

    public void A0(int p0) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.A0.get(var1);
        if (var2 != null) {
            var2.N();
        }
        Cursor var3 = this.P();
        this.p0 = p0;
        int var4 = var3.getColumnIndex("uri");
        String var5 = var3.getString(var4);
        this.q0 = var5;
        this.C0();
        boolean var6 = this.Q0.isEnabled();
        if (var6) {
            String var7 = this.R(p0);
            if (var7 != null) {
                e.a(this.u0, this.Q0, var7);
            }
        }
        this.K();
        this.q0();
        return;
    }

    public void B(int p0) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.A0.remove(var1);
        return;
    }

    public void B0(Cursor p0, boolean p1) {
        int var1 = p0.getCount();
        this.s0 = var1;
        if (this.q0 != null) {
            int var2 = p0.getColumnIndex("uri");
            Uri var3 = Uri.parse(this.q0);
            Uri$Builder var4 = var3.buildUpon();
            Uri$Builder var5 = var4.clearQuery();
            Uri var6 = var5.build();
            boolean var7 = p0.moveToPosition(-1);
            boolean var8 = p0.moveToNext();
            if (var8) {
                String var9 = p0.getString(var2);
                Uri var10 = Uri.parse(var9);
                Uri$Builder var11 = var10.buildUpon();
                Uri$Builder var12 = var11.clearQuery();
                Uri var13 = var12.build();
                if (var6 != null) {
                    boolean var14 = var6.equals(var13);
                    if (var14) {
                        this.p0 = 0;
                    } else {
                        continue;
                    }
                }
            }
        }
        if (!p1) {
            if (this.E0) {
                this.C0 = true;
                Cursor var15 = this.y0.C(null);
                return;
            }
        }
        this.t0 = false;
        Cursor var16 = this.y0.C(p0);
        a var17 = this.w0.getAdapter();
        if (var17 == null) {
            this.w0.setAdapter(this.y0);
        }
        this.b0(p0);
        if (this.p0 < 0) {
            this.p0 = 0;
        }
        if (this.o0 >= 0) {
            this.w0.N(this.o0, false);
            this.o0 = -1;
        } else {
            this.w0.N(0, false);
        }
        if (this.t0) {
            this.A0(this.p0);
        }
        return;
    }

    public ax.e2.c C(int p0, Bundle p1) {
        if (p0 == 100) {
            Context var1 = this.q.a();
            Uri var2 = Uri.parse(this.Z);
            ax.w7.c var3 = new ax.w7.c(var1, var2, this.r0);
            return var3;
        }
        return null;
    }

    public void C0() {
        throw 0;
    }

    public void D(int p0, e$b p1) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.A0.put(var1, p1);
        return;
    }

    public void D0() {
        return;
    }

    public void K() {
        this.S0.removeCallbacks(this.V0);
        return;
    }

    public ax.u7.c L(Context p0, FragmentManager p1, Cursor p2, float p3) {
        ax.u7.c var1 = new ax.u7.c(p0, p1, p2, p3, this.P0);
        return var1;
    }

    public View M(int p0) {
        View var1 = this.q.findViewById(p0);
        return var1;
    }

    public f$g N() {
        return this.q;
    }

    public e$b O() {
        Integer var1 = Integer.valueOf(this.p0);
        Object var2 = this.A0.get(var1);
        return var2;
    }

    public Cursor P() {
        if (this.w0 == null) {
            return null;
        }
        int var1 = this.w0.getCurrentItem();
        Cursor var2 = this.y0.x();
        if (var2 == null) {
            return null;
        }
        boolean var3 = var2.moveToPosition(var1);
        return var2;
    }

    public String R(int p0) {
        if (this.H0 != null) {
            Context var1 = this.q.a();
            Resources var2 = var1.getResources();
            new Object[2][0] = this.G0;
            new Object[2][1] = this.H0;
            String var3 = var2.getString(m.b, new Object[2]);
        }
        return var3;
    }

    public View S() {
        return this.u0;
    }

    public View$OnSystemUiVisibilityChangeListener T() {
        return this.Y;
    }

    public PhotoViewPager U() {
        return this.w0;
    }

    public boolean X() {
        return this.D0;
    }

    public boolean Y() {
        return this.I0;
    }

    public boolean Z() {
        return this.J0;
    }

    public PhotoViewPager$b a(float p0, float p1) {
        Collection var1 = this.A0.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            if (0 == 0) {
                boolean var5 = var4.j(p0, p1);
            }
            if (0 != 0) { continue; }
            boolean var6 = var4.v(p0, p1);
            continue;
        }
        if (0 != 0) {
            if (0 != 0) {
                return PhotoViewPager$b.Z;
            }
            return PhotoViewPager$b.X;
        }
        if (0 != 0) {
            return PhotoViewPager$b.Y;
        }
        return PhotoViewPager$b.q;
    }

    public boolean a0() {
        if (this.z0) {
            if (!this.O0) {
                return true;
            }
        }
        if (this.J0) {
            return true;
        }
        return false;
    }

    public void b(boolean p0) {
        this.U0 = p0;
        e$b var1 = this.O();
        if (var1 != null) {
            var1.b(p0);
        }
        return;
    }

    public boolean c() {
        if (this.q == null) {
            return false;
        }
        boolean var1 = this.q.c();
        return var1;
    }

    public boolean c0() {
        if (this.z0) {
            if (!this.O0) {
                this.m();
            } else {
                if (!this.J0) { break; }
                this.u0();
            }
        }
        return true;
        return false;
    }

    public void d(int p0) {
        if (this.q == null) {
            return;
        }
        this.q.d(p0);
        return;
    }

    public void d0(Bundle p0) {
        this.V();
        Context var1 = this.q.getApplicationContext();
        Object var2 = var1.getSystemService("activity");
        int var3 = var2.getMemoryClass();
        f.W0 = var3;
        Intent var4 = this.q.getIntent();
        boolean var5 = var4.hasExtra("photos_uri");
        if (var5) {
            String var6 = var4.getStringExtra("photos_uri");
            this.Z = var6;
        }
        boolean var7 = var4.getBooleanExtra("scale_up_animation", false);
        if (var7) {
            this.J0 = true;
            int var8 = var4.getIntExtra("start_x_extra", 0);
            this.K0 = var8;
            int var9 = var4.getIntExtra("start_y_extra", 0);
            this.L0 = var9;
            int var10 = var4.getIntExtra("start_width_extra", 0);
            this.M0 = var10;
            int var11 = var4.getIntExtra("start_height_extra", 0);
            this.N0 = var11;
        }
        boolean var12 = var4.getBooleanExtra("action_bar_hidden_initially", false);
        if (var12) {
            boolean var13 = e.c(this.Q0);
            if (!var13) {
            } else {
            }
        }
        this.O0 = false;
        boolean var14 = var4.getBooleanExtra("display_thumbs_fullscreen", false);
        this.P0 = var14;
        boolean var15 = var4.hasExtra("projection");
        if (var15) {
            String[] var16 = var4.getStringArrayExtra("projection");
            this.r0 = var16;
        } else {
            this.r0 = null;
        }
        float var17 = var4.getFloatExtra("max_scale", 1065353216);
        this.F0 = var17;
        this.q0 = null;
        this.p0 = -1;
        boolean var18 = var4.hasExtra("photo_index");
        if (var18) {
            int var19 = var4.getIntExtra("photo_index", -1);
            this.p0 = var19;
        }
        boolean var20 = var4.hasExtra("initial_photo_uri");
        if (var20) {
            String var21 = var4.getStringExtra("initial_photo_uri");
            this.n0 = var21;
            this.q0 = var21;
        }
        this.t0 = true;
        if (p0 != null) {
            String var22 = p0.getString("com.android.ex.PhotoViewFragment.INITIAL_URI");
            this.n0 = var22;
            String var23 = p0.getString("com.android.ex.PhotoViewFragment.CURRENT_URI");
            this.q0 = var23;
            int var24 = p0.getInt("com.android.ex.PhotoViewFragment.CURRENT_INDEX");
            this.p0 = var24;
            boolean var25 = p0.getBoolean("com.android.ex.PhotoViewFragment.FULLSCREEN", false);
            if (var25) {
                boolean var26 = e.c(this.Q0);
                if (!var26) {
                } else {
                }
            }
            this.z0 = false;
            String var27 = p0.getString("com.android.ex.PhotoViewFragment.ACTIONBARTITLE");
            this.G0 = var27;
            String var28 = p0.getString("com.android.ex.PhotoViewFragment.ACTIONBARSUBTITLE");
            this.H0 = var28;
            boolean var29 = p0.getBoolean("com.android.ex.PhotoViewFragment.SCALEANIMATIONFINISHED", false);
            this.I0 = var29;
        } else {
            this.z0 = this.O0;
        }
        this.q.setContentView(l.a);
        Context var30 = this.q.a();
        FragmentManager var31 = this.q.getSupportFragmentManager();
        ax.u7.c var32 = this.L(var30, var31, null, this.F0);
        this.y0 = var32;
        Resources var33 = this.q.getResources();
        View var34 = this.M(j.g);
        this.u0 = var34;
        View$OnSystemUiVisibilityChangeListener var35 = this.T();
        var34.setOnSystemUiVisibilityChangeListener(var35);
        View var36 = this.M(j.f);
        this.v0 = var36;
        View var37 = this.M(j.h);
        this.x0 = var37;
        View var38 = this.M(j.l);
        this.w0 = var38;
        var38.setAdapter(this.y0);
        this.w0.setOnPageChangeListener(this);
        this.w0.setOnInterceptTouchListener(this);
        int var39 = var33.getDimensionPixelSize(i.c);
        this.w0.setPageMargin(var39);
        f$h var40 = new f$h(this, 0);
        this.R0 = var40;
        if (this.J0) {
            if (this.I0) {
            } else {
                this.w0.setVisibility(8);
                Bundle var41 = new Bundle();
                var41.putString("image_uri", this.n0);
                a var42 = this.q.getSupportLoaderManager();
                ax.e2.c var43 = var42.c(2, var41, this.R0);
            }
        }
        a var44 = this.q.getSupportLoaderManager();
        ax.e2.c var45 = var44.c(100, null, this);
        this.v0.setVisibility(0);
        int var46 = var33.getInteger(k.a);
        this.T0 = k.a;
        a var47 = this.q.n();
        if (var47 != null) {
            var47.b(true);
            var47.d(this);
            var47.a();
            this.v0(var47);
        }
        if (!this.J0) {
            this.z0(this.z0);
        } else {
            this.z0(false);
        }
        this.q.q();
        return;
    }

    public void e(int p0) {
        this.p0 = p0;
        this.A0(p0);
        return;
    }

    public boolean e0(Menu p0) {
        return true;
    }

    public void f() {
        if (this.q == null) {
            return;
        }
        this.q.f();
        return;
    }

    public void f0() {
        this.D0 = true;
        return;
    }

    public void g0() {
        this.I0 = true;
        this.w0.setVisibility(0);
        this.z0(this.z0);
        return;
    }

    public e$b h(int p0) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.A0.get(var1);
        return var2;
    }

    public void i(int p0, float p1, int p2) {
        if (r2 < 0) {
            Integer var1 = Integer.valueOf((p2 + p0));
            Object var2 = this.A0.get(var1);
            if (var2 != null) {
                var2.Q();
            }
            Integer var3 = Integer.valueOf((p0 + p0));
            Object var4 = this.A0.get(var3);
            if (var4 != null) {
                var4.Q();
            }
        }
        return;
    }

    public void i0(ax.e2.c p0, Cursor p1) {
        int var1 = p0.k();
        if (var1 == 100) {
            if (p1 != null) {
                int var2 = p1.getCount();
                if (var2 == 0) {
                } else {
                    this.B0(p1, false);
                }
            }
            this.t0 = true;
            Cursor var3 = this.y0.C(null);
            this.D0();
        }
        return;
    }

    public void j(boolean p0) {
        if (!p0) {
            this.U0 = p0;
            Collection var1 = this.A0.values();
            ArrayList var2 = new ArrayList(var1);
            int var3 = var2.size();
            if (0 < var3) {
                Object var4 = var2.get(0);
                var4.b(false);
                continue;
            }
        }
        return;
    }

    public boolean j0(MenuItem p0) {
        int var1 = p0.getItemId();
        if (var1 != 16908332) {
            return false;
        }
        this.q.finish();
        return true;
    }

    public void k0() {
        this.E0 = true;
        return;
    }

    public ax.u7.c l() {
        return this.y0;
    }

    public boolean l0(Menu p0) {
        return true;
    }

    public void m() {
        this.w0((this.z0 ^ 1), true);
        return;
    }

    public void m0() {
        this.w0(this.z0, false);
        this.E0 = false;
        if (this.C0) {
            this.C0 = false;
            a var1 = this.q.getSupportLoaderManager();
            ax.e2.c var2 = var1.c(100, null, this);
        }
        return;
    }

    public void n(int p0) {
        return;
    }

    public void n0(Bundle p0) {
        p0.putString("com.android.ex.PhotoViewFragment.INITIAL_URI", this.n0);
        p0.putString("com.android.ex.PhotoViewFragment.CURRENT_URI", this.q0);
        p0.putInt("com.android.ex.PhotoViewFragment.CURRENT_INDEX", this.p0);
        p0.putBoolean("com.android.ex.PhotoViewFragment.FULLSCREEN", this.z0);
        p0.putString("com.android.ex.PhotoViewFragment.ACTIONBARTITLE", this.G0);
        p0.putString("com.android.ex.PhotoViewFragment.ACTIONBARSUBTITLE", this.H0);
        p0.putBoolean("com.android.ex.PhotoViewFragment.SCALEANIMATIONFINISHED", this.I0);
        return;
    }

    public void o(e$a p0) {
        boolean var1 = this.B0.remove(p0);
        return;
        throw var2;
    }

    public void o0() {
        return;
    }

    public void onMenuVisibilityChanged(boolean p0) {
        if (p0) {
            this.K();
            return;
        }
        this.q0();
        return;
    }

    public void p(Uri p0, boolean p1) {
        throw 0;
    }

    public void p0() {
        return;
    }

    public boolean q() {
        return this.z0;
    }

    public void r(a p0) {
        return;
    }

    public void r0() {
        if (!this.z0) {
            this.s0();
        }
        return;
    }

    public boolean s(Fragment p0) {
        if (this.w0 != null) {
            if (this.y0 != null) {
                int var1 = this.y0.e();
                if (var1 == 0) {
                } else {
                    if (!this.z0) {
                        int var2 = this.w0.getCurrentItem();
                        int var3 = this.y0.f(p0);
                        if (var2 != var3) {
                        } else {
                            return false;
                        }
                    }
                    return true;
                }
            }
        }
        return this.z0;
    }

    public void s0() {
        this.K();
        this.q0();
        return;
    }

    public void t(e$a p0) {
        boolean var1 = this.B0.add(p0);
        return;
        throw var2;
    }

    public boolean u(Fragment p0) {
        if (this.w0 != null) {
            if (this.y0 == null) {
            } else {
                int var1 = this.w0.getCurrentItem();
                int var2 = this.y0.f(p0);
                if (var1 == var2) {
                    return true;
                }
            }
        }
        return false;
    }

    public ax.e2.c v(int p0, Bundle p1, String p2) {
        if (p0 != 1) {
            if (p0 != 2) {
                if (p0 != 3) {
                    return null;
                }
            }
        }
        Context var1 = this.q.a();
        a var2 = new a(var1, null, p2);
        return var2;
    }

    public final void v0(a p0) {
        if (p0 == null) {
            return;
        }
        String var1 = f.Q(this.G0);
        p0.setTitle(var1);
        String var2 = f.Q(this.H0);
        p0.e(var2);
        return;
    }

    public void w(a p0, boolean p1) {
        int var1 = this.x0.getVisibility();
        if (var1 != 8) {
            String var2 = p0.b3();
            boolean var3 = TextUtils.equals(var2, this.q0);
            if (var3) {
                if (p1) {
                    this.x0.setVisibility(8);
                    this.w0.setVisibility(0);
                } else {
                    int var4 = Log.w("PhotoViewController", "Failed to load fragment image");
                    this.x0.setVisibility(8);
                    this.w0.setVisibility(0);
                }
                a var5 = this.q.getSupportLoaderManager();
                if (!var5.b.e) {
                    Looper var6 = Looper.getMainLooper();
                    Looper var7 = Looper.myLooper();
                    if (var6 == var7) {
                        Class var8 = var5.b.d.getClass();
                        Object var9 = u.a(var5.b.d, 2);
                        if (var9 == null) { break; }
                        ax.e2.c var10 = var9.k(true);
                        Class var11 = var5.b.d.getClass();
                        int var12 = a.a(var5.b.d.Z, 2, var5.b.d.X);
                        if (var12 < 0) { break; }
                        if (var5.b.d.Y[var12] == u.a) { break; }
                        var5.b.d.Y[var12] = u.a;
                        var5.b.d.q = true;
                        return;
                    }
                    d.u("destroyLoader must be called on the main thread");
                    return;
                }
                d.u("Called while creating a loader");
            }
        }
        return;
    }

    public void w0(boolean p0, boolean p1) {
        boolean var1 = e.c(this.Q0);
        if (var1) {
        }
        if (0 != this.z0) {
        } else {
        }
        this.z0 = false;
        if (0 != 0) {
            this.z0(true);
            this.K();
        } else {
            this.z0(false);
            if (0 != 0) {
                if (0 != 0) {
                    this.K();
                }
                this.q0();
            }
        }
        if (0 != 0) {
            Collection var2 = this.A0.values();
            Iterator var3 = var2.iterator();
            boolean var4 = var3.hasNext();
            if (var4) {
                Object var5 = var3.next();
                var5.L(this.z0);
                continue;
            }
        }
        this.q.s(this.z0);
        this.q.q();
        return;
    }

    public boolean x() {
        return this.U0;
    }

    public void x0(boolean p0) {
        if (p0) {
            boolean var1 = this.Z();
            if (var1) {
                boolean var2 = this.Y();
                if (!var2) { break; }
            }
        } else {
        }
        this.X = 1792;
        View var3 = this.S();
        var3.setSystemUiVisibility(1792);
        return;
    }

    public void y0(int p0) {
        this.o0 = p0;
        return;
    }

    public void z(ax.e2.c p0) {
        boolean var1 = this.X();
        if (!var1) {
            Cursor var2 = this.y0.C(null);
        }
        return;
    }

    public void z0(boolean p0) {
        this.x0(p0);
        return;
    }
}
