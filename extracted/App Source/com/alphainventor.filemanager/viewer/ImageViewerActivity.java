// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.ImageViewerActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import ax.i.m;
import ax.l6.i;
import ax.m6.a;
import ax.n.e;
import ax.t7.d0;
import ax.t7.e;
import ax.x6.l;
import ax.x6.o0;
import ax.y6.h0;
import com.alphainventor.filemanager.activity.a;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.k;
import com.android.ex.photo.a;
import com.android.ex.photo.b;
import com.android.ex.photo.f;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;

public class ImageViewerActivity extends a implements f$g, a {

    public static int e1 = 36102;
    public static String f1 = "IMAGE_INFO_KEY";
    private boolean A0;
    private i B0;
    private int C0;
    k D0;
    int E0;
    e F0;
    View G0;
    boolean H0;
    boolean I0;
    View J0;
    View K0;
    Toolbar L0;
    h0 M0;
    private HashMap N0;
    private j O0;
    private final LinkedHashSet P0;
    private boolean Q0;
    private boolean R0;
    private long S0;
    private boolean T0;
    private String U0;
    private String V0;
    private boolean W0;
    private Drawable X0;
    private Drawable Y0;
    private boolean Z0;
    private boolean a1;
    private final Runnable b1;
    private final Runnable c1;
    m d1;
    private b s0;
    private b t0;
    private d0 u0;
    private final HashMap v0;
    private j w0;
    List x0;
    private boolean y0;
    private boolean z0;

    public ImageViewerActivity() {
        super();
        HashMap var2 = new HashMap();
        this.v0 = var2;
        HashMap var4 = new HashMap();
        this.N0 = var4;
        LinkedHashSet var6 = new LinkedHashSet();
        this.P0 = var6;
        this.R0 = 1;
        ImageViewerActivity$i var9 = new ImageViewerActivity$i(this);
        this.b1 = var9;
        ImageViewerActivity$j var11 = new ImageViewerActivity$j(this);
        this.c1 = var11;
        ImageViewerActivity$l var13 = new ImageViewerActivity$l(this, 1);
        this.d1 = var13;
        return;
    }

    private void A0() {
        if (this.O0 != null && this.O0 != 0) {
            // jump to target [offset 3]
        }
        return;
        if ((this.O0 instanceof l) == null || (this.O0 instanceof l) == 0) {
            // jump to target [offset 39]
        }
        o0 var8 = this.O0.I();
        k var9 = z.e(var8);
        String var10 = this.O0.v();
        j var11 = var9.A(var10);
        long var12 = var11.j();
        if (r4 == null || r4 == 0) {
            // jump to target [offset 11]
        }
        f var16 = this.j();
        var16.l1();
        this.O0 = 0;
        this.S0 = 0L;
        return;
    }

    private void C1() {
        if (this.s0 == null || this.s0 == 0) {
            // jump to target [offset 25]
        }
        PhotoViewPager var4 = this.s0.U();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 19]
        }
        this.a1 = 1;
        PhotoViewPager var9 = this.s0.U();
        boolean var10 = var9.postDelayed(this.c1, 400L, r3);
        return;
        this.a1 = 0;
        return;
    }

    private void D0(j p0) {
        ArrayList var1 = new ArrayList();
        boolean var2 = var1.add(p0);
        this.E0(var1);
        return;
    }

    private void D1() {
        if (this.Q0 == null || this.Q0 == 0) {
            // jump to target [offset 3]
        }
        return;
        if (this.z0 == null || this.z0 == 0) {
            // jump to target [offset 6]
        }
        this.L0.setNavigationIcon(2131231119);
        this.Q0 = 1;
        this.u0.p();
        boolean var11 = this.s0.q();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 7]
        }
        this.s0.m();
        this.s0.K();
        this.u0();
        this.E1();
        return;
    }

    private void E0(List p0) {
        boolean var1 = p0.isEmpty();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        a$b var6 = l.e("menu_image_viewer", "delete", "loc", "image_viewer");
        int var7 = p0.size();
        if (var7 <= 1) {
            // jump to target [offset 5]
        }
        a$b var11 = var6.c("type", "file");
        var11.e();
        ArrayList var13 = new ArrayList(p0);
        ArrayList var14 = new ArrayList();
        int var15 = var13.size();
        if (0 >= var15) {
            // jump to target [offset 30]
        }
        Object var19 = var13.get(0);
        int var20 = this.x0.indexOf(var19);
        Integer var21 = Integer.valueOf(var20);
        boolean var22 = var14.add(var21);
        if (var20 < 0) {
            // jump to target [offset -23]
        }
        int var26 = Math.min(2147483647, var20);
        if (var26 != 2147483647) {
            // jump to target [offset 3]
        }
        boolean var30 = e0.a(var13);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 10]
        }
        boolean var34 = this.w0();
        if (var34 == null || var34 == 0) {
            // jump to target [offset 4]
        }
        f var38 = this.j();
        var38.K();
        ImageViewerActivity$q var40 = new ImageViewerActivity$q(this, var13, 0, var14);
        ImageViewerActivity$a var41 = new ImageViewerActivity$a(this);
        n.n(this.D0, var13, 0, 0, this, 0, var40, var41);
        return;
    }

    private void E1() {
        this.F0.C();
        Context var2 = this.L0.getContext();
        Animation var3 = AnimationUtils.loadAnimation(var2, 2130772023);
        this.L0.setAnimation(var3);
        var3.start();
        return;
    }

    private void F0(List p0, j$q p1) {
        q var1 = q.m();
        ImageViewerActivity$g var2 = new ImageViewerActivity$g(this, p1);
        var1.l(this.D0, p0, 1, var2);
        this.g(var1, 1);
        return;
        Toast var6 = Toast.makeText(this, 2131951934, 0);
        var6.show();
        return;
    }

    private void F1(j p0) {
        f var1 = this.j();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 35]
        }
        f var5 = this.j();
        PhotoViewPager var6 = var5.U();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        f var10 = this.j();
        boolean var11 = var10.q();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 9]
        }
        f var15 = this.j();
        var15.m();
        this.u0.D();
        return;
    }

    private void G0(j p0, j$q p1) {
        ArrayList var1 = new ArrayList();
        boolean var2 = var1.add(p0);
        q var3 = q.m();
        ImageViewerActivity$c var4 = new ImageViewerActivity$c(this, p1);
        var3.l(this.D0, var1, 1, var4);
        this.g(var3, 1);
        return;
        Toast var8 = Toast.makeText(this, 2131951934, 0);
        var8.show();
        return;
    }

    private boolean G1(j p0) {
        boolean var1 = e0.M(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var6 = t.X0();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 9]
        }
        boolean var10 = d0.R(p0);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var15 = t.q0();
        return 0;
    }

    private boolean H0(o0 p0) {
        String var1 = p0.e();
        boolean var2 = this.v0.containsKey(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 15]
        }
        Object var6 = this.v0.get(var1);
        boolean var7 = var6.booleanValue();
        return var7;
        boolean var9 = e0.y(var7);
        Boolean var10 = Boolean.valueOf(var9);
        Object var11 = this.v0.put(var1, var10);
        return var9;
    }

    private void H1() {
        b var1 = this.Q0();
        String var2 = var1.X0();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 67]
        }
        j var6 = this.L0(var2);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        if (this.Q0 != null && this.Q0 != 0) {
            // jump to target [offset 5]
        }
        this.D1();
        boolean var14 = this.P0.contains(var2);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 8]
        }
        boolean var18 = this.P0.remove(var2);
        if (this.z0 == null || this.z0 == 0) {
            // jump to target [offset 11]
        }
        if (this.A0 != null && this.A0 != 0) {
            // jump to target [offset 7]
        }
        this.P0.clear();
        boolean var26 = this.P0.add(var2);
        boolean var27 = this.P0.isEmpty();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 10]
        }
        if (this.z0 != null && this.z0 != 0) {
            // jump to target [offset 6]
        }
        this.N0();
        return;
        this.j1();
        return;
    }

    private void I0(j p0) {
        boolean var1 = e0.M(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 24]
        }
        Intent var5 = w.e(this, p0, 0);
        w.r0(this, var5);
        return;
        String var8 = this.getString(2131952470);
        this.A1(var8, -1);
        return;
    }

    private void J0() {
        if (this.K0 == null || this.K0 == 0) {
            // jump to target [offset 41]
        }
        int var4 = this.K0.getVisibility();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        this.x0();
        ViewPropertyAnimator var9 = this.K0.animate();
        ViewPropertyAnimator var10 = var9.alpha(0);
        ViewPropertyAnimator var11 = var10.setDuration(200L, r2);
        ImageViewerActivity$m var12 = new ImageViewerActivity$m(this);
        ViewPropertyAnimator var13 = var11.withEndAction(var12);
        var13.start();
        return;
    }

    private void K0(List p0, boolean p1) {
        c var1 = c.r();
        ArrayList var2 = new ArrayList(p0);
        var1.n(this.D0, this.w0, var2, p1);
        this.N0();
        this.finish();
        return;
    }

    private j L0(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Iterator var5 = this.x0.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 19]
        }
        Object var10 = var5.next();
        String var11 = var10.H();
        boolean var12 = p0.equals(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset -20]
        }
        return var10;
        return 0;
    }

    private void N0() {
        if (this.Q0 != null && this.Q0 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.L0.setNavigationIcon(2131230781);
        this.Q0 = 0;
        this.P0.clear();
        this.u0();
        this.i();
        this.invalidateOptionsMenu();
        this.s0.C0();
        this.s0.r0();
        this.i1();
        this.q();
        this.E1();
        return;
    }

    private void O0(int p0) {
        if (p0 != 20) {
            // jump to target [offset 9]
        }
        View var4 = this.F0.k();
        View var5 = this.M0();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 26]
        }
        boolean var9 = this.W0();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 10]
        }
        f var13 = this.j();
        var13.s0();
        f var15 = this.j();
        var15.m();
        boolean var17 = var5.requestFocus();
        return;
    }

    private ImageViewerActivity$s P0(Intent p0) {
        ComponentName var1 = p0.getComponent();
        boolean var2 = this.N0.containsKey(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 11]
        }
        Object var6 = this.N0.get(var1);
        return var6;
        PackageManager var8 = this.getPackageManager();
        List var9 = var8.queryIntentActivities(var6, 65536);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 58]
        }
        int var13 = var9.size();
        if (var13 <= 0) {
            // jump to target [offset 52]
        }
        Object var17 = var9.get(0);
        CharSequence var18 = var17.activityInfo.loadLabel(var8);
        Drawable var19 = h.n(var8, var17, 0);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 22]
        }
        int var23 = v.e(this, e.n);
        Bitmap var24 = u.f(var19, var23, var23);
        Resources var25 = this.getResources();
        BitmapDrawable var26 = new BitmapDrawable(var25, var24);
        ImageViewerActivity$s var27 = new ImageViewerActivity$s(var18, var26);
        Object var28 = this.N0.put(var1, var27);
        return var27;
        return 0;
    }

    private List R0() {
        ArrayList var1 = new ArrayList();
        if (this.x0 != null && this.x0 != 0) {
            // jump to target [offset 3]
        }
        Iterator var5 = this.x0.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 24]
        }
        Object var10 = var5.next();
        String var11 = var10.H();
        boolean var12 = this.P0.contains(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset -22]
        }
        boolean var16 = var1.add(var10);
        return var1;
    }

    private void S0() {
        Drawable var1 = i.b(this, 2131230900);
        this.X0 = var1;
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        var1.setTint(-1);
        Drawable var7 = i.b(this, 2131230899);
        this.Y0 = var7;
        if (var7 == null || var7 == 0) {
            // jump to target [offset 5]
        }
        var7.setTint(-1);
        return;
    }

    private boolean T0(ViewGroup p0, View p1) {
        boolean var1 = u.s(p0, p1);
        return var1;
    }

    private boolean U0() {
        b var1 = this.Q0();
        String var2 = var1.X0();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 12]
        }
        boolean var6 = this.P0.contains(var2);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean V0(String p0) {
        boolean var1 = "webp".equals(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 29]
        }
        boolean var5 = "png".equals(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 21]
        }
        boolean var9 = "jpg".equals(p0);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 13]
        }
        boolean var13 = "jpeg".equals(p0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private boolean W0() {
        int var1 = this.F0.l();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static b Y(ImageViewerActivity p0) {
        return p0.s0;
    }

    private boolean Y0() {
        if (this.U0 == null || this.U0 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static void Z(ImageViewerActivity p0) {
        p0.J0();
        return;
    }

    private void Z0(j p0) {
        boolean var1 = e0.M(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        boolean var5 = d0.R(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset -6]
        }
        Intent var9 = b.Y0(this, p0, 0, 1);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 24]
        }
        boolean var13 = w.U(var9);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 18]
        }
        String var17 = p0.H();
        Uri var18 = Uri.parse(var17);
        f var19 = this.j();
        var19.p(var18, 1);
        return;
        if (var9 == null || var9 == 0) {
            // jump to target [offset 119]
        }
        if (var19 != null && var19 != 0) {
            // jump to target [offset 45]
        }
        w.r0(this, var9);
        this.v1(var18);
        return;
        Toast var31 = Toast.makeText(this, 2131951934, 1);
        var31.show();
        b var33 = c.h();
        b var34 = var33.f();
        b var35 = var34.b("ImageViewer openDefault 1");
        b var36 = var35.l(var19);
        var36.h();
        b var38 = b.i(this);
        boolean var39 = var38.d(var36);
        Context var40 = this.getApplicationContext();
        i var41 = this.D0.S();
        int var42 = this.D0.y();
        HttpServerService.s(var40, var41, var42, 0, 1, 0, 0);
        w.r0(this, "ImageViewer openDefault 1");
        return;
        Toast var46 = Toast.makeText(this, 2131951934, 1);
        var46.show();
        b var48 = c.h();
        b var49 = var48.f();
        b var50 = var49.b("ImageViewer openDefault 2");
        b var51 = var50.l(var38);
        var51.h();
        return;
    }

    public static boolean a0(ImageViewerActivity p0) {
        return p0.Q0;
    }

    private void a1(l p0, String p1, String p2, boolean p3, boolean p4) {
        Uri var1 = x0.H3(p0);
        Fragment var2 = this.l();
        x0.V3(var2, c$a.Y, var1, p1, p2, p3, p4);
        this.v1(p0);
        return;
    }

    public static void b0(ImageViewerActivity p0) {
        p0.N0();
        return;
    }

    private void b1(j p0, String p1, String p2, boolean p3, boolean p4) {
        Uri var1 = b.Z0(this, p0);
        b var2 = b.i(this);
        boolean var3 = var2.d(p0);
        Context var4 = this.getApplicationContext();
        i var5 = this.D0.S();
        int var6 = this.D0.y();
        HttpServerService.s(var4, var5, var6, 0, 1, 0, 0);
        Fragment var8 = this.l();
        x0.V3(var8, c$a.Y, var1, p1, p2, p3, p4);
        return;
    }

    public static boolean c0(ImageViewerActivity p0, int p1) {
        boolean var1 = p0.e1(p1);
        return var1;
    }

    private void c1(j p0) {
        boolean var1 = this.isFinishing();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        String var6 = p0.m();
        boolean var7 = y.a(this, p0, var6, 0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 38]
        }
        boolean var11 = e0.M(p0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 13]
        }
        this.a1(p0, var6, var6, 1, 1);
        return;
        boolean var17 = d0.R(p0);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 11]
        }
        this.b1(p0, var6, var6, 1, 1);
        return;
        b.f();
        return;
        Toast var25 = Toast.makeText(this, 2131952470, 1);
        var25.show();
        return;
    }

    public static j d0(ImageViewerActivity p0, String p1) {
        j var1 = p0.L0(p1);
        return var1;
    }

    private void d1() {
        if (this.a1 == null || this.a1 == 0) {
            // jump to target [offset 4]
        }
        boolean var4 = this.u0.x();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 157]
        }
        boolean var8 = this.u0.w();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 4]
        }
        b var12 = this.Q0();
        String var13 = var12.X0();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 4]
        }
        j var17 = this.L0(var13);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 4]
        }
        boolean var21 = d0.Q(var17);
        Uri var22 = Uri.parse(var13);
        boolean var23 = x0.L3(this, var22);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 113]
        }
        c0 var27 = var17.x();
        if (var27 != c0.Z) {
            // jump to target [offset 105]
        }
        boolean var31 = d0.I(var17, var23);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 99]
        }
        this.u0.y();
        boolean var36 = this.u0.s();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 4]
        }
        int var40 = this.u0.r();
        boolean var41 = e0.M(var17);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 52]
        }
        Intent var45 = y.i(this, var17, var40, 0);
        this.startActivityForResult(var45, ImageViewerActivity.e1);
        return;
        Toast var48 = Toast.makeText(this, 2131951934, 1);
        var48.show();
        b var50 = c.h();
        b var51 = var50.f();
        b var52 = var51.b("PVI:");
        b var53 = var52.l(var45);
        var53.h();
        return;
        f var56 = this.j();
        boolean var57 = var56.h1(var52, var53, ImageViewerActivity.e1);
        if (var57 != null && var57 != 0) {
            // jump to target [offset 7]
        }
        this.u0.p();
        return;
    }

    public static ImageViewerActivity$s e0(ImageViewerActivity p0, Intent p1) {
        ImageViewerActivity$s var1 = p0.P0(p1);
        return var1;
    }

    private boolean e1(int p0) {
        if (this.z0 == null || this.z0 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        if (this.Q0 == null || this.Q0 == 0) {
            // jump to target [offset 7]
        }
        boolean var8 = this.g1(0);
        return var8;
        boolean var10 = this.f1(var8);
        return var10;
    }

    public static boolean f0(ImageViewerActivity p0, boolean p1) {
        p0.Z0 = p1;
        return p1;
    }

    private boolean f1(int p0) {
        f var1 = this.j();
        var1.s0();
        b var3 = this.Q0();
        String var4 = var3.X0();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        j var9 = this.L0(var4);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var14 = s.I1(this, var9, 0);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 20]
        }
        o0 var18 = var9.s0();
        String var19 = var9.D0();
        this.U(3, var18, var19, 0, 1);
        return 1;
        return 0;
        this.F1(var9);
        return 1;
        this.w1(var9);
        return 1;
        this.s1(var9);
        return 1;
        this.r1();
        return 1;
        this.p1(var9);
        return 1;
        this.c1(var9);
        return 1;
        this.Z0(var9);
        return 1;
        this.z1(var9);
        return 1;
        this.I0(var9);
        return 1;
        this.D0(var9);
        return 1;
    }

    public static void g0(ImageViewerActivity p0, List p1) {
        p0.y1(p1);
        return;
    }

    private boolean g1(int p0) {
        List var1 = this.R0();
        boolean var2 = var1.isEmpty();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 6]
        }
        this.N0();
        return 1;
        return 0;
        this.N0();
        this.x1(var1);
        return 1;
        Iterator var12 = var1.iterator();
        boolean var13 = var12.hasNext();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 32]
        }
        Object var17 = var12.next();
        boolean var18 = s.I1(this, var17, 0);
        if (var18 == null || var18 == 0) {
            // jump to target [offset -16]
        }
        o0 var22 = var17.s0();
        String var23 = var17.D0();
        this.U(3, var22, var23, 0, 1);
        return 1;
        this.N0();
        this.E0(var1);
        return 1;
        this.o1();
        return 1;
        this.K0(var1, 1);
        return 1;
        this.K0(var1, 0);
        return 1;
    }

    public static boolean h0(ImageViewerActivity p0, j p1) {
        boolean var1 = p0.q1(p1);
        return var1;
    }

    private void h1() {
        if (this.z0 != null && this.z0 != 0) {
            // jump to target [offset 50]
        }
        if (this.Q0 == null || this.Q0 == 0) {
            // jump to target [offset 46]
        }
        if (this.x0 != null && this.x0 != 0) {
            // jump to target [offset 3]
        }
        HashSet var10 = new HashSet();
        Iterator var11 = this.x0.iterator();
        boolean var12 = var11.hasNext();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 16]
        }
        Object var16 = var11.next();
        String var17 = var16.H();
        boolean var18 = var10.add(var17);
        boolean var19 = this.P0.retainAll(var10);
        this.j1();
        return;
    }

    public static boolean i0(ImageViewerActivity p0) {
        boolean var1 = p0.Y0();
        return var1;
    }

    public static boolean j0(ImageViewerActivity p0) {
        return p0.W0;
    }

    private void j1() {
        if (this.Q0 != null && this.Q0 != 0) {
            // jump to target [offset 3]
        }
        return;
        List var5 = this.R0();
        boolean var6 = var5.isEmpty();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 10]
        }
        if (this.z0 != null && this.z0 != 0) {
            // jump to target [offset 6]
        }
        this.N0();
        return;
        int var15 = var5.size();
        a var16 = this.getSupportActionBar();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 45]
        }
        a var20 = this.getSupportActionBar();
        Resources var21 = this.getResources();
        Integer var22 = Integer.valueOf(var15);
        new Object[1][0] = var22;
        String var24 = var21.getQuantityString(2131820560, var15, new Object[1]);
        var20.B(var24);
        a var26 = this.getSupportActionBar();
        b var27 = this.Q0();
        String var28 = var27.W0();
        var26.z(var28);
        if (this.z0 != null && this.z0 != 0) {
            // jump to target [offset 22]
        }
        boolean var33 = this.v0(var5);
        this.F0.q(2131361934, var33);
        this.F0.q(2131362528, var33);
        this.s0.K();
        this.invalidateOptionsMenu();
        this.i1();
        this.q();
        return;
    }

    public static boolean k0(ImageViewerActivity p0) {
        return p0.a1;
    }

    public static String l0(ImageViewerActivity p0) {
        return p0.U0;
    }

    public static boolean m0(ImageViewerActivity p0, boolean p1) {
        p0.a1 = p1;
        return p1;
    }

    private void m1() {
        this.y0();
        this.x0();
        this.I0 = 0;
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 45]
        }
        if (this.H0 == null || this.H0 == 0) {
            // jump to target [offset 41]
        }
        f var10 = this.j();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 35]
        }
        f var14 = this.j();
        boolean var15 = var14.q();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 25]
        }
        if (this.Q0 != null && this.Q0 != 0) {
            // jump to target [offset 21]
        }
        f var22 = this.j();
        boolean var23 = var22.x();
        if (var23 != null && var23 != 0) {
            // jump to target [offset 11]
        }
        boolean var27 = this.J0.postDelayed(this.b1, 1500L, r3);
        return;
    }

    public static boolean n0(ImageViewerActivity p0) {
        return p0.R0;
    }

    private void n1() {
        f var1 = this.j();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 35]
        }
        f var5 = this.j();
        PhotoViewPager var6 = var5.U();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        f var10 = this.j();
        boolean var11 = var10.q();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 9]
        }
        f var15 = this.j();
        var15.m();
        this.u0.z();
        return;
    }

    public static void o0(ImageViewerActivity p0) {
        p0.d1();
        return;
    }

    private void o1() {
        if (this.B0 != null && this.B0 != 0) {
            // jump to target [offset 3]
        }
        return;
        StringBuilder var5 = new StringBuilder();
        String var6 = this.B0.A();
        StringBuilder var7 = var5.append(var6);
        StringBuilder var8 = var5.append(this.C0);
        String var9 = var5.toString();
        c var10 = c.b();
        var10.e(var9, this.P0);
        Intent var12 = new Intent();
        Intent var13 = var12.putExtra("selected_files_key", var9);
        this.setResult(-1, var12);
        this.finish();
        return;
    }

    public static void p0(ImageViewerActivity p0) {
        p0.z0();
        return;
    }

    private void p1(j p0) {
        if ((p0 instanceof t) != null && (p0 instanceof t) != 0) {
            // jump to target [offset 33]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 5]
        }
        StringBuilder var7 = new StringBuilder("loc:");
        i var8 = "loc:null".G();
        String var9 = var8.A();
        StringBuilder var10 = var7.append(var9);
        String var11 = var7.toString();
        b.g(var11);
        return;
        i var14 = this.D0.u();
        if ((var14 instanceof s) != null && (var14 instanceof s) != 0) {
            // jump to target [offset 6]
        }
        b.f();
        return;
        o0 var20 = var11.s0();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 20]
        }
        String var24 = var20.e();
        if (var24 != null && var24 != 0) {
            // jump to target [offset 3]
        }
        ImageViewerActivity$t var28 = new ImageViewerActivity$t(this, var11);
        o var29 = var28.i(new Void[0]);
        return;
    }

    public static void q0(ImageViewerActivity p0) {
        p0.C1();
        return;
    }

    private boolean q1(j p0) {
        o0 var1 = p0.s0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 96]
        }
        String var5 = var1.e();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        boolean var9 = this.H0(var1);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        long var14 = p0.j();
        i var15 = this.D0.u();
        ParcelFileDescriptor var16 = var15.Y0(p0);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 8]
        }
        if (var16 == null || var16 == 0) {
            // jump to target [offset 5]
        }
        var16.close();
        return 0;
        FileDescriptor var25 = var16.getFileDescriptor();
        a var26 = new a(var25);
        int var27 = var26.l("Orientation", 1);
        if (var27 != null && var27 != 0) {
            // jump to target [offset 10]
        }
        var26.g0();
        var26.i0(-90);
        var26.j0();
        boolean var34 = var15.d(p0, var14, var5);
        var15.U1(p0);
        String var36 = this.D0.F(p0);
        d.H(this, var36);
        var16.close();
        return 1;
        return 0;
        var36.printStackTrace();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 5]
        }
        var16.close();
        return 0;
        if (var16 == null || var16 == 0) {
            // jump to target [offset 5]
        }
        var16.close();
        throw var36;
    }

    public static boolean r0(ImageViewerActivity p0, boolean p1) {
        p0.T0 = p1;
        return p1;
    }

    private void r1() {
        boolean var1 = this.Y0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 24]
        }
        this.W0 = 1;
        File var6 = new File(this.U0);
        Uri var7 = Uri.fromFile(var6);
        w.v0(this, var7, this.V0);
        this.finish();
        return;
        b.f();
        Toast var12 = Toast.makeText(this, 2131951934, this.V0);
        var12.show();
        return;
    }

    public static boolean s0(ImageViewerActivity p0) {
        return p0.z0;
    }

    private void s1(j p0) {
        a var1 = a.i();
        a$b var2 = var1.m("menu_image_viewer", "set_as");
        var2.e();
        boolean var4 = e0.M(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 12]
        }
        e var8 = this.u();
        w.i0(var8, p0);
        return;
        File var11 = p0.Q();
        boolean var12 = e0.L(var11, p0);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 21]
        }
        t var16 = t.b();
        var16.e(var11);
        e var18 = this.u();
        String var19 = p0.m();
        w.j0(var18, var19, var11);
        return;
        ImageViewerActivity$d var22 = new ImageViewerActivity$d(this, var19, var11);
        this.G0(var19, var22);
        return;
    }

    public static void t0(ImageViewerActivity p0) {
        p0.o1();
        return;
    }

    private void t1(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 44]
        }
        int var4 = this.K0.getVisibility();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 35]
        }
        this.K0.setAlpha(0);
        this.K0.setVisibility(0);
        ViewPropertyAnimator var10 = this.K0.animate();
        ViewPropertyAnimator var11 = var10.alpha(1065353216);
        ViewPropertyAnimator var12 = var11.setDuration(200L, r1);
        var12.start();
        return;
        this.x0();
        this.K0.setVisibility(8);
        return;
    }

    private void u0() {
        ImageViewerActivity$n var1 = new ImageViewerActivity$n(this, 400L, r2);
        if (this.F0 != null && this.F0 != 0) {
            // jump to target [offset 19]
        }
        e var5 = this.u();
        View var6 = this.findViewById(2131361938);
        e var7 = new e(var5, var6, 0);
        this.F0 = var7;
        var7.f();
        if (this.z0 == null || this.z0 == 0) {
            // jump to target [offset 17]
        }
        this.L0.setBackgroundResource(2131230875);
        View var14 = this.findViewById(2131361938);
        var14.setVisibility(8);
        return;
        if (this.Q0 == null || this.Q0 == 0) {
            // jump to target [offset 66]
        }
        this.L0.setBackgroundResource(2131230875);
        this.F0.o(2131230846);
        View var22 = this.F0.d(2131362569, 2131952318, 2131231239, var14);
        View var23 = this.F0.d(2131361932, 2131952262, 2131231125, var14);
        View var24 = this.F0.d(2131361934, 2131952285, 2131231155, var14);
        View var25 = this.F0.d(2131362528, 2131952266, 2131231134, var14);
        View var26 = this.F0.d(2131361941, 2131952294, 2131231157, var14);
        return;
        2131952294.setBackgroundResource(2131099685);
        this.F0.o(2131099685);
        boolean var30 = this.Y0();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 34]
        }
        View var34 = this.F0.d(2131362559, 2131952310, 2131231231, var14);
        View var35 = this.F0.d(2131362538, 2131952280, 2131231168, var14);
        View var36 = this.F0.d(2131362567, 2131952599, 2131231096, var14);
        return;
        View var38 = 2131952599.d(2131362569, 2131952318, 2131361934, var14);
        View var39 = this.F0.d(2131362558, 2131952309, 2131231230, var14);
        View var40 = this.F0.d(2131362528, 2131362559, 2131362567, var14);
        View var41 = this.F0.d(2131362538, 2131952280, 2131231096, var14);
        View var42 = this.F0.e();
        this.F0.m(2131689493);
        ImageViewerActivity$o var44 = new ImageViewerActivity$o(this);
        this.F0.p(var44);
        ImageViewerActivity$p var46 = new ImageViewerActivity$p(this);
        this.F0.z(var46);
        return;
    }

    private boolean v0(List p0) {
        boolean var1 = p0.isEmpty();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        Iterator var6 = p0.iterator();
        boolean var7 = var6.hasNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 17]
        }
        Object var11 = var6.next();
        boolean var12 = this.D0.e0(var11);
        if (var12 != null && var12 != 0) {
            // jump to target [offset -18]
        }
        return 0;
        return 1;
    }

    private void v1(j p0) {
        this.O0 = p0;
        long var2 = p0.j();
        this.S0 = var2;
        return;
    }

    private boolean w0() {
        if (this.w0 != null && this.w0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        i var5 = 0.G();
        boolean var6 = i.h(var5);
        return var6;
    }

    private void w1(j p0) {
        ArrayList var1 = new ArrayList();
        boolean var2 = var1.add(p0);
        this.x1(var1);
        return;
    }

    private void x0() {
        if (this.K0 == null || this.K0 == 0) {
            // jump to target [offset 26]
        }
        ViewPropertyAnimator var4 = this.K0.animate();
        ViewPropertyAnimator var5 = var4.withEndAction(0);
        ViewPropertyAnimator var6 = this.K0.animate();
        var6.cancel();
        this.K0.setAlpha(1065353216);
        return;
    }

    private void x1(List p0) {
        boolean var1 = p0.isEmpty();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        a$b var6 = l.e("menu_image_viewer", "share", "loc", "image_viewer");
        int var7 = p0.size();
        if (var7 <= 1) {
            // jump to target [offset 5]
        }
        a$b var11 = var6.c("type", "file");
        var11.e();
        int var13 = p0.size();
        if (var13 != 1) {
            // jump to target [offset 63]
        }
        Object var17 = p0.get(0);
        boolean var18 = e0.M(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 12]
        }
        e var22 = this.u();
        w.l0(var22, var17);
        return;
        File var25 = var17.Q();
        boolean var26 = e0.L(var25, var17);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 21]
        }
        t var30 = t.b();
        var30.e(var25);
        e var32 = this.u();
        String var33 = var17.m();
        w.m0(var32, var33, var25);
        return;
        ImageViewerActivity$e var36 = new ImageViewerActivity$e(this, var33, var25);
        this.G0(var33, var36);
        return;
        boolean var39 = e0.a(var33);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 10]
        }
        e var43 = this.u();
        w.q0(var43, var33);
        return;
        ArrayList var46 = new ArrayList();
        Iterator var47 = var33.iterator();
        boolean var48 = var47.hasNext();
        if (var48 == null || var48 == 0) {
            // jump to target [offset 30]
        }
        Object var52 = var47.next();
        File var53 = var52.Q();
        boolean var54 = e0.L(var53, var52);
        if (var54 != null && var54 != 0) {
            // jump to target [offset 6]
        }
        boolean var58 = var46.add(var52);
        t var59 = t.b();
        var59.e(var53);
        boolean var61 = var46.isEmpty();
        if (var61 == null || var61 == 0) {
            // jump to target [offset 6]
        }
        this.y1(var33);
        return;
        ImageViewerActivity$f var67 = new ImageViewerActivity$f(this, var33);
        this.F0(var46, var67);
        return;
    }

    private void y0() {
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 7]
        }
        boolean var4 = this.J0.removeCallbacks(this.b1);
        return;
    }

    private void y1(List p0) {
        ArrayList var1 = new ArrayList();
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 36]
        }
        Object var7 = var2.next();
        File var8 = var7.Q();
        k var9 = z.f(var8);
        String var10 = var8.getAbsolutePath();
        j var11 = var9.A(var10);
        boolean var12 = var11.h();
        if (var12 == null || var12 == 0) {
            // jump to target [offset -32]
        }
        boolean var16 = var1.add(var11);
        int var17 = var1.size();
        int var18 = p0.size();
        if (var17 != var18) {
            // jump to target [offset 10]
        }
        e var22 = this.u();
        w.q0(var22, var1);
        boolean var24 = var1.isEmpty();
        if (var24 != null && var24 != 0) {
            // jump to target [offset 13]
        }
        Toast var28 = Toast.makeText(this, 2131951934, 1);
        var28.show();
        Toast var30 = Toast.makeText(this, 2131951942, 1);
        var30.show();
        return;
    }

    private void z0() {
        this.a1 = 0;
        if (this.s0 == null || this.s0 == 0) {
            // jump to target [offset 19]
        }
        PhotoViewPager var5 = this.s0.U();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 13]
        }
        PhotoViewPager var9 = this.s0.U();
        boolean var10 = var9.removeCallbacks(this.c1);
        return;
    }

    private void z1(j p0) {
        f var1 = this.j();
        var1.b(1);
        f var3 = this.j();
        boolean var4 = var3.q();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 9]
        }
        f var8 = this.j();
        var8.m();
        return;
    }

    public void A1(CharSequence p0, int p1) {
        Snackbar var1 = v.U(this.G0, p0, p1);
        var1.l();
        return;
    }

    public void B0() {
        ImageViewerActivity$r var1 = new ImageViewerActivity$r(this);
        o var2 = var1.i(new Void[0]);
        return;
    }

    public void B1(List p0, List p1, CharSequence p2, List p3) {
        ImageViewerActivity$b var1 = new ImageViewerActivity$b(this, p3, p0, p1);
        Snackbar var2 = v.P(this.G0, p2, 0, 2131952323, 0, var1);
        var2.l();
        return;
    }

    public b C0() {
        Intent var1 = this.getIntent();
        String var2 = var1.getStringExtra(ImageViewerActivity.f1);
        c var3 = c.b();
        c$a var4 = var3.a(var2);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 14]
        }
        this.x0 = var4.b;
        this.E0 = var4.c;
        this.w0 = var4.a;
        Intent var11 = this.getIntent();
        Intent var12 = var11.putExtra("photo_index", this.E0);
        b var13 = new b(this, this.x0, this.D0);
        return var13;
    }

    public View M0() {
        View var1 = this.findViewById(2131363058);
        var1.setTouchscreenBlocksFocus(0);
        View var3 = var1.getChildAt(0);
        if ((var3 instanceof AppCompatImageButton) == null || (var3 instanceof AppCompatImageButton) == 0) {
            // jump to target [offset 33]
        }
        CharSequence var7 = var1.getNavigationContentDescription();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 23]
        }
        CharSequence var11 = var1.getNavigationContentDescription();
        CharSequence var12 = var3.getContentDescription();
        boolean var13 = var11.equals(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 9]
        }
        var3.setId(16908332);
        return var3;
        b.e("not work anymore");
        return var3;
        b.e("not work anymore");
        return var3;
    }

    public b Q0() {
        return this.s0;
    }

    public boolean X0() {
        return this.Q0;
    }

    public boolean c() {
        boolean var1 = this.u0.u();
        return var1;
    }

    public void d(int p0) {
        if (p0 != 1) {
            // jump to target [offset 10]
        }
        this.z0();
        this.u0.p();
        return;
    }

    public void e(int p0) {
        if (this.Q0 == null || this.Q0 == 0) {
            // jump to target [offset 5]
        }
        this.j1();
        return;
    }

    public void f() {
        this.u0.q();
        return;
    }

    public View findViewById(int p0) {
        g var1 = this.getDelegate();
        View var2 = var1.f(p0);
        return var2;
    }

    public void i() {
        if (this.Q0 == null || this.Q0 == 0) {
            // jump to target [offset 6]
        }
        this.j1();
        return;
        b var6 = this.Q0();
        String var7 = var6.X0();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        j var11 = this.L0(var7);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        c0 var15 = var11.x();
        if (var15 != c0.Z) {
            // jump to target [offset 14]
        }
        boolean var19 = this.G1(var11);
        if (var19 != null && var19 != 0) {
            // jump to target [offset 8]
        }
        this.F0.v(2131362538, 0);
        this.F0.v(2131362538, 1);
        boolean var25 = this.Y0();
        if (var25 != null && var25 != 0) {
            // jump to target [offset 72]
        }
        boolean var29 = this.D0.e0(var11);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 6]
        }
        this.F0.q(2131362528, 1);
        this.F0.q(2131362528, 0);
        boolean var35 = t.H1();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 37]
        }
        if ((var11 instanceof t) == null || (var11 instanceof t) == 0) {
            // jump to target [offset 33]
        }
        c0 var42 = var11.x();
        if (var42 != c0.n0) {
            // jump to target [offset 25]
        }
        String var46 = var11.r();
        boolean var47 = this.V0(var46);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 15]
        }
        o0 var51 = var11.s0();
        boolean var52 = this.H0(var51);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 3]
        }
        this.F0.v(2131362558, 0);
        return;
    }

    public void i1() {
        f var1 = this.j();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (this.Q0 != null && this.Q0 != 0) {
            // jump to target [offset 32]
        }
        f var9 = this.j();
        boolean var10 = var9.x();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 22]
        }
        if (this.H0 == null || this.H0 == 0) {
            // jump to target [offset 18]
        }
        f var17 = this.j();
        boolean var18 = var17.q();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 6]
        }
        if (this.I0 != null && this.I0 != 0) {
            // jump to target [offset 4]
        }
        this.t1(0);
        return;
    }

    public f j() {
        return this.s0;
    }

    public void k1() {
        this.l1();
        this.h1();
        return;
    }

    public Fragment l() {
        return this.M0;
    }

    public void l1() {
        FragmentManager var1 = this.getSupportFragmentManager();
        Fragment var2 = var1.C("dialog");
        if (var2 == null || var2 == 0) {
            // jump to target [offset 21]
        }
        FragmentManager var6 = this.getSupportFragmentManager();
        Class var7 = var6.getClass();
        a var8 = new a(var6);
        a var9 = var8.f(var2);
        int var10 = var8.i(1);
        return;
    }

    public a n() {
        if (this.t0 != null && this.t0 != 0) {
            // jump to target [offset 27]
        }
        View var4 = this.findViewById(2131363058);
        this.L0 = var4;
        this.setSupportActionBar(var4);
        a var7 = this.getSupportActionBar();
        b var8 = new b(var7);
        this.t0 = var8;
        return var8;
    }

    public void onActivityResult(int p0, int p1, Intent p2) {
        super.onActivityResult(p0, p1, p2);
        this.s0.f1(p0, p1, p2);
        if (p0 != ImageViewerActivity.e1) {
            // jump to target [offset 29]
        }
        if (p1 != -1) {
            // jump to target [offset 6]
        }
        this.n1();
        return;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 20]
        }
        this.u0.p();
        boolean var15 = this.s0.q();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 7]
        }
        this.s0.m();
        return;
    }

    public void onConfigurationChanged(Configuration p0) {
        super.onConfigurationChanged(p0);
        f var2 = this.j();
        PhotoViewPager var3 = var2.U();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 16]
        }
        int var7 = var3.getCurrentItem();
        a var8 = var3.getAdapter();
        var3.setAdapter(var8);
        var3.setCurrentItem(var7);
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        FragmentManager var2 = this.getSupportFragmentManager();
        Fragment var3 = var2.C("headless_fragment");
        this.M0 = var3;
        if (var3 != null && var3 != 0) {
            // jump to target [offset 30]
        }
        h0 var8 = h0.N2("ImageViewerActivity");
        this.M0 = var8;
        FragmentManager var10 = this.getSupportFragmentManager();
        Class var11 = var10.getClass();
        a var12 = new a(var10);
        var12.e(0, this.M0, "headless_fragment", 1);
        int var14 = var12.i(0);
        this.S0();
        Intent var16 = this.getIntent();
        boolean var17 = var16.getBooleanExtra("selection_preview", 0);
        this.z0 = var17;
        Intent var19 = this.getIntent();
        boolean var20 = var19.getBooleanExtra("preview_multi_select", 0);
        this.A0 = var20;
        if (this.z0 != null && this.z0 != 0) {
            // jump to target [offset 17]
        }
        Intent var25 = this.getIntent();
        boolean var26 = var25.getBooleanExtra("enable_selection", 0);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 3]
        }
        this.y0 = 1;
        if (this.z0 == null || this.z0 == 0) {
            // jump to target [offset 27]
        }
        c var34 = c.b();
        Intent var35 = this.getIntent();
        String var36 = var35.getStringExtra("selected_files_key");
        LinkedHashSet var37 = var34.c(var36);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 7]
        }
        boolean var41 = this.P0.addAll(var37);
        Intent var42 = this.getIntent();
        Serializable var43 = var42.getSerializableExtra("location");
        this.B0 = var43;
        Intent var45 = this.getIntent();
        int var46 = var45.getIntExtra("location_key", 0);
        this.C0 = var46;
        if (this.B0 != null && this.B0 != 0) {
            // jump to target [offset 65]
        }
        StringBuilder var51 = new StringBuilder("");
        Intent var52 = this.getIntent();
        Bundle var53 = var52.getExtras();
        if (var53 != null && var53 != 0) {
            // jump to target [offset 3]
        }
        StringBuilder var57 = var51.append(1);
        StringBuilder var58 = var51.append(",key:");
        StringBuilder var59 = var51.append(this.C0);
        String var60 = var51.toString();
        b var61 = c.h();
        b var62 = var61.d("ImageViewer no location");
        b var63 = var62.g(var60);
        var63.h();
        Toast var65 = Toast.makeText(this, 2131951934, 1);
        var65.show();
        this.finish();
        return;
        Intent var69 = this.getIntent();
        String var70 = var69.getStringExtra("extra_temp_file_path");
        this.U0 = var70;
        Intent var72 = this.getIntent();
        String var73 = var72.getStringExtra("extra_temp_file_type");
        this.V0 = var73;
        k var75 = z.d(this.B0, this.C0);
        this.D0 = var75;
        var75.n0();
        b var78 = this.C0();
        this.s0 = var78;
        var78.d0(var65);
        View var81 = this.findViewById(2131362912);
        PhotoViewPager var82 = this.s0.U();
        ImageViewerActivity$k var83 = new ImageViewerActivity$k(this);
        d0 var84 = new d0(var81, var82, var83);
        this.u0 = var84;
        if (this.x0 == null || this.x0 == 0) {
            // jump to target [offset 205]
        }
        int var89 = this.x0.size();
        if (var89 != null && var89 != 0) {
            // jump to target [offset 4]
        }
        boolean var93 = this.D0.a();
        if (var93 != null && var93 != 0) {
            // jump to target [offset 120]
        }
        i var97 = this.D0.u();
        if ((var97 instanceof b) == null || (var97 instanceof b) == 0) {
            // jump to target [offset 77]
        }
        i var101 = this.D0.u();
        boolean var102 = var101.m1();
        if (var102 != null && var102 != 0) {
            // jump to target [offset 63]
        }
        b var106 = l.d("IMAGEVIEWER NOT CONNECTED OPERATOR ARCHIVE");
        StringBuilder var107 = new StringBuilder("location:");
        String var108 = this.B0.A();
        StringBuilder var109 = var107.append(var108);
        StringBuilder var110 = var107.append(",");
        StringBuilder var111 = var107.append(this.C0);
        StringBuilder var112 = var107.append(",");
        if (var65 == null || var65 == 0) {
            // jump to target [offset 3]
        }
        StringBuilder var116 = var107.append(1);
        String var117 = var107.toString();
        b var118 = var106.g(var117);
        var118.h();
        Toast var120 = Toast.makeText(this, 2131951934, 1);
        // ... (51 additional opcodes)
    }

    public boolean onCreateOptionsMenu(Menu p0) {
        if (this.y0 == null || this.y0 == 0) {
            // jump to target [offset 12]
        }
        MenuInflater var4 = this.getMenuInflater();
        var4.inflate(2131689494, p0);
        if (this.z0 == null || this.z0 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (this.s0 == null || this.s0 == 0) {
            // jump to target [offset 8]
        }
        boolean var13 = this.s0.e0(p0);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 8]
        }
        boolean var17 = super.onCreateOptionsMenu(p0);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public void onDestroy() {
        this.z0();
        if (this.s0 == null || this.s0 == 0) {
            // jump to target [offset 5]
        }
        this.s0.f0();
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 6]
        }
        this.D0.k0(0);
        super.onDestroy();
        if (this.Z0 != null && this.Z0 != 0) {
            // jump to target [offset 12]
        }
        boolean var14 = this.Y0();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 9]
        }
        if (this.W0 != null && this.W0 != 0) {
            // jump to target [offset 5]
        }
        this.B0();
        return;
    }

    public boolean onKeyDown(int p0, KeyEvent p1) {
        boolean var1 = this.u0.u();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        boolean var5 = super.onKeyDown(p0, p1);
        return var5;
        this.u0.p();
        boolean var8 = p1.isMetaPressed();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 156]
        }
        boolean var12 = p1.isShiftPressed();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 150]
        }
        boolean var16 = p1.isAltPressed();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 4]
        }
        if (var5 == 112) {
            // jump to target [offset 130]
        }
        boolean var23 = super.onKeyDown(var5, p1);
        boolean var24 = this.W0();
        if (var24 != null && var24 != 0) {
            // jump to target [offset 35]
        }
        View var28 = this.getCurrentFocus();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 29]
        }
        View var32 = this.findViewById(2131361938);
        boolean var33 = this.T0(this.L0, var28);
        if (var33 != null && var33 != 0) {
            // jump to target [offset 8]
        }
        boolean var37 = this.T0(var32, var28);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 9]
        }
        f var41 = this.j();
        var41.s0();
        return var23;
        f var44 = this.j();
        boolean var45 = var44.q();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 6]
        }
        this.O0(var23);
        return var33;
        View var51 = this.getCurrentFocus();
        if (var51 == null || var51 == 0) {
            // jump to target [offset 55]
        }
        View var55 = this.findViewById(var32);
        boolean var56 = this.T0(this.L0, var51);
        if (var56 == null || var56 == 0) {
            // jump to target [offset 14]
        }
        if (var23 != 20) {
            // jump to target [offset 28]
        }
        f var63 = this.j();
        var63.m();
        return var33;
        boolean var66 = this.T0(20, var51);
        if (var66 == null || var66 == 0) {
            // jump to target [offset 19]
        }
        if (var63 != 19) {
            // jump to target [offset 10]
        }
        f var73 = this.j();
        var73.m();
        return var33;
        boolean var76 = super.onKeyDown(var73, var41);
        return var76;
        this.O0(var76);
        return var33;
        this.O0(var76);
        return var33;
        boolean var82 = this.e1(2131362528);
        return var33;
        boolean var84 = super.onKeyDown(2131362528, var41);
        return var84;
    }

    public boolean onOptionsItemSelected(MenuItem p0) {
        int var1 = p0.getItemId();
        if (var1 != 16908332) {
            // jump to target [offset 10]
        }
        if (this.z0 == null || this.z0 == 0) {
            // jump to target [offset 6]
        }
        this.o1();
        return 1;
        int var10 = p0.getItemId();
        if (var10 != 16908332) {
            // jump to target [offset 10]
        }
        if (this.Q0 == null || this.Q0 == 0) {
            // jump to target [offset 6]
        }
        this.N0();
        return 1;
        int var19 = p0.getItemId();
        if (var19 != 2131362563) {
            // jump to target [offset 6]
        }
        this.H1();
        return 1;
        boolean var25 = this.s0.j0(p0);
        if (var25 != null && var25 != 0) {
            // jump to target [offset 18]
        }
        boolean var29 = super.onOptionsItemSelected(p0);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 3]
        }
        int var33 = p0.getItemId();
        boolean var34 = this.e1(var33);
        return var34;
        return 1;
    }

    public void onPause() {
        this.s0.k0();
        super.onPause();
        return;
    }

    public boolean onPrepareOptionsMenu(Menu p0) {
        MenuItem var1 = p0.findItem(2131362563);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 21]
        }
        MenuItem var5 = var1.setVisible(this.y0);
        boolean var6 = this.U0();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        MenuItem var10 = var1.setIcon(this.Y0);
        if (this.z0 == null || this.z0 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (this.s0 == null || this.s0 == 0) {
            // jump to target [offset 8]
        }
        boolean var18 = this.s0.l0(p0);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 8]
        }
        boolean var22 = super.onPrepareOptionsMenu(p0);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public void onResume() {
        super.onResume();
        this.s0.m0();
        this.A0();
        return;
    }

    public void onSaveInstanceState(Bundle p0) {
        super.onSaveInstanceState(p0);
        this.s0.n0(p0);
        return;
    }

    public void onStart() {
        super.onStart();
        this.R0 = 0;
        this.s0.o0();
        boolean var4 = t.R1();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 18]
        }
        Window var8 = this.getWindow();
        h.s(var8, -1157627904);
        Window var10 = this.getWindow();
        h.r(var10, -1157627904);
        return;
    }

    public void onStop() {
        this.y0();
        this.x0();
        this.s0.p0();
        this.R0 = 1;
        boolean var5 = this.u0.w();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 7]
        }
        this.u0.p();
        super.onStop();
        return;
    }

    public boolean p() {
        if (this.z0 != null && this.z0 != 0) {
            // jump to target [offset 10]
        }
        boolean var4 = this.X0();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void q() {
        if (this.s0 != null && this.s0 != 0) {
            // jump to target [offset 3]
        }
        if (this.T0 != null && this.T0 != 0) {
            // jump to target [offset 25]
        }
        if (this.z0 != null && this.z0 != 0) {
            // jump to target [offset 15]
        }
        if (this.Q0 != null && this.Q0 != 0) {
            // jump to target [offset 11]
        }
        boolean var13 = this.s0.a0();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        this.d1.j(1);
        return;
    }

    public void s(boolean p0) {
        a var1 = this.getSupportActionBar();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 95]
        }
        if (this.F0 != null && this.F0 != 0) {
            // jump to target [offset 3]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 18]
        }
        a var11 = this.getSupportActionBar();
        var11.h();
        this.F0.A(8);
        this.m1();
        this.y0();
        this.x0();
        this.I0 = 0;
        a var18 = this.getSupportActionBar();
        var18.D();
        if (this.z0 == null || this.z0 == 0) {
            // jump to target [offset 3]
        }
        this.F0.A(0);
        if (this.z0 != null && this.z0 != 0) {
            // jump to target [offset 7]
        }
        this.F0.C();
        f var28 = this.j();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 19]
        }
        f var32 = this.j();
        boolean var33 = var32.x();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 9]
        }
        f var37 = this.j();
        var37.b(0);
        this.u0.p();
        this.i1();
        return;
        b.f();
        return;
    }

    public boolean t() {
        boolean var1 = this.u0.v();
        return var1;
    }

    public e u() {
        return this;
    }

    public void u1(boolean p0) {
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 42]
        }
        if (this.K0 == null || this.K0 == 0) {
            // jump to target [offset 38]
        }
        f var7 = this.j();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        this.y0();
        this.x0();
        this.H0 = p0;
        this.I0 = 0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        this.J0.setVisibility(8);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        this.m1();
        this.i1();
        return;
    }
}
