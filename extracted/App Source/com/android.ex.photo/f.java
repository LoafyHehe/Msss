// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
import ax.e2.c;
import ax.u7.c;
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
    protected c y0;
    protected boolean z0;

    public f(f$g p0) {
        super();
        this.o0 = -1;
        this.s0 = -1;
        HashMap var4 = new HashMap();
        this.A0 = var4;
        HashSet var6 = new HashSet();
        this.B0 = var6;
        this.E0 = 1;
        Handler var9 = new Handler();
        this.S0 = var9;
        f$b var11 = new f$b(this);
        this.V0 = var11;
        this.q = p0;
        f$a var14 = new f$a(this);
        this.Y = var14;
        Context var16 = p0.a();
        Object var17 = var16.getSystemService("accessibility");
        this.Q0 = var17;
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
        int var1 = Math.round(p2);
        int var2 = Math.round(p3);
        return p0;
    }

    private static final String Q(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return "";
    }

    private void V() {
        if (f.X0 != null && f.X0 != 0) {
            // jump to target [offset 64]
        }
        DisplayMetrics var4 = new DisplayMetrics();
        Context var5 = this.q.a();
        Object var6 = var5.getSystemService("window");
        Display var7 = var6.getDefaultDisplay();
        var7.getMetrics(var4);
        int var9 = b.b.ordinal();
        if (f$f.a[var9] == 1) {
            // jump to target [offset 11]
        }
        int var13 = Math.min(var4.heightPixels, var4.widthPixels);
        f.X0 = var13;
        return;
        int var16 = Math.min(var4.heightPixels, var13.widthPixels);
        f.X0 = var16;
        return;
    }

    private void W(Drawable p0) {
        if (this.I0 == null || this.I0 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.x0.setImageDrawable(p0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 28]
        }
        int var9 = this.u0.getMeasuredWidth();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 17]
        }
        ViewTreeObserver var13 = this.u0.getViewTreeObserver();
        f$e var14 = new f$e(this, this.u0);
        var13.addOnGlobalLayoutListener(var14);
        this.t0();
        a var17 = this.q.getSupportLoaderManager();
        c var18 = var17.c(100, 0, this);
        return;
    }

    private void b0(Cursor p0) {
        Iterator var1 = this.B0.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 14]
        }
        Object var6 = var1.next();
        var6.K(p0);
        return;
        throw p0;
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
        float var4 = Math.max(this.M0, this.N0);
        int var5 = this.J(this.K0, this.M0, var1, var4);
        int var6 = this.J(this.L0, this.N0, var2, var4);
        this.v0.setAlpha(0);
        ViewPropertyAnimator var8 = this.v0.animate();
        ViewPropertyAnimator var9 = var8.alpha(1065353216);
        ViewPropertyAnimator var10 = var9.setDuration(250L, r8);
        var10.start();
        this.v0.setVisibility(0);
        this.x0.setScaleX(var4);
        this.x0.setScaleY(var4);
        this.x0.setTranslationX(var5);
        this.x0.setTranslationY(var6);
        f$c var17 = new f$c(this);
        ViewPropertyAnimator var18 = this.x0.animate();
        ViewPropertyAnimator var19 = var18.scaleX(1065353216);
        ViewPropertyAnimator var20 = var19.scaleY(1065353216);
        ViewPropertyAnimator var21 = var20.translationX(0);
        ViewPropertyAnimator var22 = var21.translationY(0);
        ViewPropertyAnimator var23 = var22.setDuration(250L, r8);
        ViewPropertyAnimator var24 = var23.withEndAction(var17);
        var23.start();
        return;
    }

    private void u0() {
        Intent var1 = this.q.getIntent();
        int var2 = this.u0.getMeasuredWidth();
        int var3 = this.u0.getMeasuredHeight();
        float var4 = Math.max(this.M0, this.N0);
        int var5 = this.J(this.K0, this.M0, var2, var4);
        int var6 = this.J(this.L0, this.N0, var3, var4);
        ViewPropertyAnimator var7 = this.v0.animate();
        ViewPropertyAnimator var8 = var7.alpha(0);
        ViewPropertyAnimator var9 = var8.setDuration(250L, r6);
        var9.start();
        this.v0.setVisibility(0);
        f$d var12 = new f$d(this);
        int var13 = this.x0.getVisibility();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 31]
        }
        ViewPropertyAnimator var17 = this.x0.animate();
        ViewPropertyAnimator var18 = var17.scaleX(var4);
        ViewPropertyAnimator var19 = var18.scaleY(var4);
        ViewPropertyAnimator var20 = var19.translationX(var5);
        ViewPropertyAnimator var21 = var20.translationY(var6);
        ViewPropertyAnimator var22 = var21.setDuration(250L, r6);
        ViewPropertyAnimator var23 = this.w0.animate();
        ViewPropertyAnimator var24 = var23.scaleX(var19);
        ViewPropertyAnimator var25 = var24.scaleY(var19);
        ViewPropertyAnimator var26 = var25.translationX(var22);
        ViewPropertyAnimator var27 = var26.translationY(var6);
        ViewPropertyAnimator var28 = var27.setDuration(250L, r6);
        boolean var29 = this.n0.equals(this.q0);
        if (var29 != null && var29 != 0) {
            // jump to target [offset 5]
        }
        ViewPropertyAnimator var33 = var28.alpha(0);
        ViewPropertyAnimator var34 = var28.withEndAction(var12);
        var28.start();
        return;
    }

    public void A(a p0, Cursor p1) {
        return;
    }

    public void A0(int p0) {
        Integer var1 = Integer.valueOf(p0);
        Object var2 = this.A0.get(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        var2.N();
        Cursor var7 = this.P();
        this.p0 = p0;
        int var9 = var7.getColumnIndex("uri");
        String var10 = var7.getString(var9);
        this.q0 = var10;
        this.C0();
        boolean var13 = this.Q0.isEnabled();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 15]
        }
        String var17 = this.R(p0);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 9]
        }
        e.a(this.u0, this.Q0, var17);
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
        if (this.q0 == null || this.q0 == 0) {
            // jump to target [offset 70]
        }
        int var6 = p0.getColumnIndex("uri");
        Uri var7 = Uri.parse(this.q0);
        Uri$Builder var8 = var7.buildUpon();
        Uri$Builder var9 = var8.clearQuery();
        Uri var10 = var9.build();
        boolean var11 = p0.moveToPosition(-1);
        boolean var12 = p0.moveToNext();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 36]
        }
        String var16 = p0.getString(var6);
        Uri var17 = Uri.parse(var16);
        Uri$Builder var18 = var17.buildUpon();
        Uri$Builder var19 = var18.clearQuery();
        Uri var20 = var19.build();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 11]
        }
        boolean var24 = var10.equals(var20);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 5]
        }
        this.p0 = 0;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 16]
        }
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 12]
        }
        this.C0 = 1;
        Cursor var36 = this.y0.C(0);
        return;
        this.t0 = 0;
        Cursor var39 = this.y0.C(this.y0);
        a var40 = this.w0.getAdapter();
        if (var40 != null && var40 != 0) {
            // jump to target [offset 9]
        }
        this.w0.setAdapter(this.y0);
        this.b0(this.y0);
        if (this.p0 >= 0) {
            // jump to target [offset 5]
        }
        this.p0 = 0;
        if (this.o0 < 0) {
            // jump to target [offset 8]
        }
        this.w0.N(this.o0, 0);
        this.o0 = -1;
        this.w0.N(0, 0);
        if (this.t0 == null || this.t0 == 0) {
            // jump to target [offset 7]
        }
        this.A0(this.p0);
        return;
    }

    public c C(int p0, Bundle p1) {
        if (p0 != 100) {
            // jump to target [offset 22]
        }
        Context var4 = this.q.a();
        Uri var5 = Uri.parse(this.Z);
        c var6 = new c(var4, var5, this.r0);
        return var6;
        return 0;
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

    public c L(Context p0, FragmentManager p1, Cursor p2, float p3) {
        c var1 = new c(p0, p1, p2, p3, this.P0);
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
        if (this.w0 != null && this.w0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var5 = this.w0.getCurrentItem();
        Cursor var6 = this.y0.x();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var11 = var6.moveToPosition(var5);
        return var6;
    }

    public String R(int p0) {
        if (this.H0 == null || this.H0 == 0) {
            // jump to target [offset 31]
        }
        Context var4 = this.q.a();
        Resources var5 = var4.getResources();
        new Object[2][0] = this.G0;
        new Object[2][1] = this.H0;
        String var8 = var5.getString(m.b, new Object[2]);
        return var8;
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
        if (var3 == null || var3 == 0) {
            // jump to target [offset 21]
        }
        Object var7 = var2.next();
        if (0 != null && 0 != 0) {
            // jump to target [offset 6]
        }
        boolean var11 = var7.j(p0, p1);
        if (0 != null && 0 != 0) {
            // jump to target [offset -18]
        }
        boolean var15 = var7.v(p0, p1);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 10]
        }
        if (var15 == null || var15 == 0) {
            // jump to target [offset 5]
        }
        return PhotoViewPager$b.Z;
        return PhotoViewPager$b.X;
        if (var15 == null || var15 == 0) {
            // jump to target [offset 5]
        }
        return PhotoViewPager$b.Y;
        return PhotoViewPager$b.q;
    }

    public boolean a0() {
        if (this.z0 == null || this.z0 == 0) {
            // jump to target [offset 7]
        }
        if (this.O0 != null && this.O0 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public void b(boolean p0) {
        this.U0 = p0;
        e$b var2 = this.O();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        var2.b(p0);
        return;
    }

    public boolean c() {
        if (this.q != null && this.q != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var5 = 0.c();
        return var5;
    }

    public boolean c0() {
        if (this.z0 == null || this.z0 == 0) {
            // jump to target [offset 10]
        }
        if (this.O0 != null && this.O0 != 0) {
            // jump to target [offset 6]
        }
        this.m();
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 7]
        }
        this.u0();
        return 1;
        return 0;
    }

    public void d(int p0) {
        if (this.q != null && this.q != 0) {
            // jump to target [offset 3]
        }
        return;
        this.q.d(p0);
        return;
    }

    public void d0(Bundle p0) {
        this.V();
        Context var2 = this.q.getApplicationContext();
        Object var3 = var2.getSystemService("activity");
        int var4 = var3.getMemoryClass();
        f.W0 = var4;
        Intent var6 = this.q.getIntent();
        boolean var7 = var6.hasExtra("photos_uri");
        if (var7 == null || var7 == 0) {
            // jump to target [offset 8]
        }
        String var11 = var6.getStringExtra("photos_uri");
        this.Z = var11;
        boolean var13 = var6.getBooleanExtra("scale_up_animation", 0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 36]
        }
        this.J0 = 1;
        int var18 = var6.getIntExtra("start_x_extra", 0);
        this.K0 = var18;
        int var20 = var6.getIntExtra("start_y_extra", 0);
        this.L0 = var20;
        int var22 = var6.getIntExtra("start_width_extra", 0);
        this.M0 = var22;
        int var24 = var6.getIntExtra("start_height_extra", 0);
        this.N0 = var24;
        boolean var26 = var6.getBooleanExtra("action_bar_hidden_initially", 0);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 12]
        }
        boolean var30 = e.c(this.Q0);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 4]
        }
        this.O0 = 0;
        boolean var35 = var6.getBooleanExtra("display_thumbs_fullscreen", 0);
        this.P0 = var35;
        boolean var37 = var6.hasExtra("projection");
        if (var37 == null || var37 == 0) {
            // jump to target [offset 9]
        }
        String[] var41 = var6.getStringArrayExtra("projection");
        this.r0 = var41;
        this.r0 = 0;
        float var44 = var6.getFloatExtra("max_scale", 1065353216);
        this.F0 = var44;
        this.q0 = 0;
        this.p0 = -1;
        boolean var48 = var6.hasExtra("photo_index");
        if (var48 == null || var48 == 0) {
            // jump to target [offset 8]
        }
        int var52 = var6.getIntExtra("photo_index", -1);
        this.p0 = var52;
        boolean var54 = var6.hasExtra("initial_photo_uri");
        if (var54 == null || var54 == 0) {
            // jump to target [offset 10]
        }
        String var58 = var6.getStringExtra("initial_photo_uri");
        this.n0 = var58;
        this.q0 = var58;
        this.t0 = 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 72]
        }
        String var65 = p0.getString("com.android.ex.PhotoViewFragment.INITIAL_URI");
        this.n0 = var65;
        String var67 = p0.getString("com.android.ex.PhotoViewFragment.CURRENT_URI");
        this.q0 = var67;
        int var69 = p0.getInt("com.android.ex.PhotoViewFragment.CURRENT_INDEX");
        this.p0 = var69;
        boolean var71 = p0.getBoolean("com.android.ex.PhotoViewFragment.FULLSCREEN", 0);
        if (var71 == null || var71 == 0) {
            // jump to target [offset 12]
        }
        boolean var75 = e.c(this.Q0);
        if (var75 != null && var75 != 0) {
            // jump to target [offset 4]
        }
        this.z0 = 0;
        String var80 = p0.getString("com.android.ex.PhotoViewFragment.ACTIONBARTITLE");
        this.G0 = var80;
        String var82 = p0.getString("com.android.ex.PhotoViewFragment.ACTIONBARSUBTITLE");
        this.H0 = var82;
        boolean var84 = p0.getBoolean("com.android.ex.PhotoViewFragment.SCALEANIMATIONFINISHED", 0);
        this.I0 = var84;
        this.z0 = this.O0;
        this.q.setContentView(l.a);
        Context var88 = this.q.a();
        FragmentManager var89 = this.q.getSupportFragmentManager();
        c var90 = this.L(var88, var89, 0, this.F0);
        this.y0 = var90;
        Resources var92 = this.q.getResources();
        View var93 = this.M(j.g);
        this.u0 = var93;
        View$OnSystemUiVisibilityChangeListener var95 = this.T();
        var93.setOnSystemUiVisibilityChangeListener(var95);
        View var97 = this.M(j.f);
        this.v0 = var97;
        View var99 = this.M(j.h);
        this.x0 = var99;
        View var101 = this.M(j.l);
        this.w0 = var101;
        var101.setAdapter(this.y0);
        this.w0.setOnPageChangeListener(this);
        this.w0.setOnInterceptTouchListener(this);
        int var106 = var92.getDimensionPixelSize(i.c);
        this.w0.setPageMargin(var106);
        f$h var108 = new f$h(this, 0);
        this.R0 = var108;
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 39]
        }
        if (this.I0 == null || this.I0 == 0) {
            // jump to target [offset 3]
        }
        this.w0.setVisibility(8);
        Bundle var117 = new Bundle();
        var117.putString("image_uri", this.n0);
        a var119 = this.q.getSupportLoaderManager();
        c var120 = var119.c(2, var117, this.R0);
        // ... (30 additional opcodes)
    }

    public void e(int p0) {
        this.p0 = p0;
        this.A0(p0);
        return;
    }

    public boolean e0(Menu p0) {
        return 1;
    }

    public void f() {
        if (this.q != null && this.q != 0) {
            // jump to target [offset 3]
        }
        return;
        this.q.f();
        return;
    }

    public void f0() {
        this.D0 = 1;
        return;
    }

    public void g0() {
        this.I0 = 1;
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
        if (r2 >= 0) {
            // jump to target [offset 40]
        }
        Integer var4 = Integer.valueOf(p2);
        Object var5 = this.A0.get(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        var5.Q();
        Integer var10 = Integer.valueOf(p0);
        Object var11 = this.A0.get(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        var11.Q();
        return;
    }

    public void i0(c p0, Cursor p1) {
        int var1 = p0.k();
        if (var1 != 100) {
            // jump to target [offset 28]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 14]
        }
        int var8 = p1.getCount();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        this.B0(p1, 0);
        this.t0 = 1;
        Cursor var14 = this.y0.C(0);
        this.D0();
        return;
    }

    public void j(boolean p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 35]
        }
        this.U0 = p0;
        Collection var5 = this.A0.values();
        ArrayList var6 = new ArrayList(var5);
        int var7 = var6.size();
        if (0 >= var7) {
            // jump to target [offset 14]
        }
        Object var11 = var6.get(0);
        var11.b(0);
        return;
    }

    public boolean j0(MenuItem p0) {
        int var1 = p0.getItemId();
        if (var1 == 16908332) {
            // jump to target [offset 4]
        }
        return 0;
        this.q.finish();
        return 1;
    }

    public void k0() {
        this.E0 = 1;
        return;
    }

    public c l() {
        return this.y0;
    }

    public boolean l0(Menu p0) {
        return 1;
    }

    public void m() {
        this.w0(this.z0, 1);
        return;
    }

    public void m0() {
        this.w0(this.z0, 0);
        this.E0 = 0;
        if (this.C0 == null || this.C0 == 0) {
            // jump to target [offset 16]
        }
        this.C0 = 0;
        a var7 = this.q.getSupportLoaderManager();
        c var8 = var7.c(100, 0, this);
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
        throw p0;
    }

    public void o0() {
        return;
    }

    public void onMenuVisibilityChanged(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 6]
        }
        this.K();
        return;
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
        if (this.z0 != null && this.z0 != 0) {
            // jump to target [offset 5]
        }
        this.s0();
        return;
    }

    public boolean s(Fragment p0) {
        if (this.w0 == null || this.w0 == 0) {
            // jump to target [offset 36]
        }
        if (this.y0 == null || this.y0 == 0) {
            // jump to target [offset 32]
        }
        int var7 = this.y0.e();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        if (this.z0 != null && this.z0 != 0) {
            // jump to target [offset 19]
        }
        int var14 = this.w0.getCurrentItem();
        int var15 = this.y0.f(p0);
        if (var14 == var15) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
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
        throw p0;
    }

    public boolean u(Fragment p0) {
        if (this.w0 == null || this.w0 == 0) {
            // jump to target [offset 21]
        }
        if (this.y0 != null && this.y0 != 0) {
            // jump to target [offset 3]
        }
        int var7 = this.w0.getCurrentItem();
        int var8 = this.y0.f(p0);
        if (var7 != var8) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public c v(int p0, Bundle p1, String p2) {
        if (p0 == 1) {
            // jump to target [offset 9]
        }
        if (p0 == 2) {
            // jump to target [offset 6]
        }
        if (p0 == 3) {
            // jump to target [offset 3]
        }
        return 0;
        Context var11 = this.q.a();
        a var12 = new a(var11, 0, p2);
        return var12;
    }

    public final void v0(a p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return;
        String var5 = f.Q(this.G0);
        p0.setTitle(var5);
        String var7 = f.Q(this.H0);
        p0.e(var7);
        return;
    }

    public void w(a p0, boolean p1) {
        int var1 = this.x0.getVisibility();
        if (var1 == 8) {
            // jump to target [offset 124]
        }
        String var5 = p0.b3();
        boolean var6 = TextUtils.equals(var5, this.q0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 112]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 13]
        }
        this.x0.setVisibility(8);
        this.w0.setVisibility(0);
        int var15 = Log.w("PhotoViewController", "Failed to load fragment image");
        this.x0.setVisibility(8);
        this.w0.setVisibility(0);
        a var18 = this.q.getSupportLoaderManager();
        if (var18.b.e != null && var18.b.e != 0) {
            // jump to target [offset 60]
        }
        Looper var22 = Looper.getMainLooper();
        Looper var23 = Looper.myLooper();
        if (var22 != var23) {
            // jump to target [offset 44]
        }
        Class var27 = var18.b.d.getClass();
        Object var28 = u.a(var18.b.d, 2);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 43]
        }
        c var32 = var28.k(1);
        Class var33 = var18.b.d.getClass();
        int var34 = a.a(var18.b.d.Z, 2, var18.b.d.X);
        if (var34 < 0) {
            // jump to target [offset 26]
        }
        if (var18.b.d.Y[var34] == u.a) {
            // jump to target [offset 18]
        }
        var18.b.d.Y[var34] = u.a;
        var18.b.d.q = 1;
        return;
        d.u("destroyLoader must be called on the main thread");
        return;
        d.u("Called while creating a loader");
        return;
    }

    public void w0(boolean p0, boolean p1) {
        boolean var1 = e.c(this.Q0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        if (0 == this.z0) {
            // jump to target [offset 4]
        }
        this.z0 = 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        this.z0(1);
        this.K();
        this.z0(0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 10]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        this.K();
        this.q0();
        if (0 == null || 0 == 0) {
            // jump to target [offset 30]
        }
        Collection var26 = this.A0.values();
        Iterator var27 = var26.iterator();
        boolean var28 = var27.hasNext();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 14]
        }
        Object var32 = var27.next();
        var32.L(this.z0);
        this.q.s(this.z0);
        this.q.q();
        return;
    }

    public boolean x() {
        return this.U0;
    }

    public void x0(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 17]
        }
        boolean var4 = this.Z();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 8]
        }
        boolean var8 = this.Y();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 5]
        }
        this.X = 1792;
        View var13 = this.S();
        var13.setSystemUiVisibility(1792);
        return;
    }

    public void y0(int p0) {
        this.o0 = p0;
        return;
    }

    public void z(c p0) {
        boolean var1 = this.X();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 8]
        }
        Cursor var5 = this.y0.C(0);
        return;
    }

    public void z0(boolean p0) {
        this.x0(p0);
        return;
    }
}
