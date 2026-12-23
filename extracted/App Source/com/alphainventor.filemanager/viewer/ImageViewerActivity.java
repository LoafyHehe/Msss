// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
import ax.t7.d0;
import ax.x6.l;
import ax.x6.o0;
import ax.y6.h0;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.k;
import com.android.ex.photo.b;
import com.android.ex.photo.f;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;

public class ImageViewerActivity extends com.alphainventor.filemanager.activity.a implements f$g, ax.m6.a {

    public static int e1 = 36102;
    public static String f1 = "IMAGE_INFO_KEY";
    private boolean A0;
    private i B0;
    private int C0;
    k D0;
    int E0;
    ax.t7.e F0;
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
        HashMap var1 = new HashMap();
        this.v0 = var1;
        HashMap var2 = new HashMap();
        this.N0 = var2;
        LinkedHashSet var3 = new LinkedHashSet();
        this.P0 = var3;
        this.R0 = true;
        ImageViewerActivity$i var4 = new ImageViewerActivity$i(this);
        this.b1 = var4;
        ImageViewerActivity$j var5 = new ImageViewerActivity$j(this);
        this.c1 = var5;
        ImageViewerActivity$l var6 = new ImageViewerActivity$l(this, true);
        this.d1 = var6;
        return;
    }

    private void A0() {
        if (this.O0 == null) {
            return;
        }
        if ((this.O0 instanceof l)) {
            o0 var1 = this.O0.I();
            k var2 = z.e(var1);
            String var3 = this.O0.v();
            j var4 = var2.A(var3);
            long var5 = var4.j();
            if (r4 != 0) {
                f var6 = this.j();
                var6.l1();
            }
        }
        this.O0 = null;
        this.S0 = 0L;
        return;
    }

    private void C1() {
        if (this.s0 != null) {
            PhotoViewPager var1 = this.s0.U();
            if (var1 != null) {
                this.a1 = true;
                PhotoViewPager var2 = this.s0.U();
                boolean var3 = var2.postDelayed(this.c1, 400L, r3);
                return;
            }
        }
        this.a1 = false;
        return;
    }

    private void D0(j p0) {
        ArrayList var1 = new ArrayList();
        boolean var2 = var1.add(p0);
        this.E0(var1);
        return;
    }

    private void D1() {
        if (this.Q0) {
            return;
        }
        if (this.z0) {
        } else {
        }
        this.L0.setNavigationIcon(2131231119);
        this.Q0 = true;
        this.u0.p();
        boolean var1 = this.s0.q();
        if (var1) {
            this.s0.m();
        }
        this.s0.K();
        this.u0();
        this.E1();
        return;
    }

    private void E0(List p0) {
        boolean var1 = p0.isEmpty();
        if (var1) {
            return;
        }
        a$b var2 = l.e("menu_image_viewer", "delete", "loc", "image_viewer");
        int var3 = p0.size();
        if (var3 > 1) {
        } else {
        }
        a$b var4 = var2.c("type", "file");
        var4.e();
        ArrayList var5 = new ArrayList(p0);
        ArrayList var6 = new ArrayList();
        int var7 = var5.size();
        if (0 < var7) {
            Object var8 = var5.get(0);
            int var9 = this.x0.indexOf(var8);
            Integer var10 = Integer.valueOf(var9);
            boolean var11 = var6.add(var10);
            if (var9 < 0) { continue; }
            int var12 = Math.min(2147483647, var9);
            continue;
        }
        if (2147483647 == 2147483647) {
        }
        boolean var13 = e0.a(var5);
        if (var13) {
            boolean var14 = this.w0();
            if (var14) {
            } else {
            }
        }
        f var15 = this.j();
        var15.K();
        ImageViewerActivity$q var16 = new ImageViewerActivity$q(this, var5, 0, var6);
        ImageViewerActivity$a var17 = new ImageViewerActivity$a(this);
        n.n(this.D0, var5, 0, false, this, false, var16, var17);
        return;
    }

    private void E1() {
        this.F0.C();
        Context var1 = this.L0.getContext();
        Animation var2 = AnimationUtils.loadAnimation(var1, 2130772023);
        this.L0.setAnimation(var2);
        var2.start();
        return;
    }

    private void F0(List p0, j$q p1) {
        q var1 = q.m();
        ImageViewerActivity$g var2 = new ImageViewerActivity$g(this, p1);
        var1.l(this.D0, p0, true, var2);
        this.g(var1, true);
        return;
        Toast var3 = Toast.makeText(this, 2131951934, 0);
        var3.show();
        return;
    }

    private void F1(j p0) {
        f var1 = this.j();
        if (var1 != null) {
            f var2 = this.j();
            PhotoViewPager var3 = var2.U();
            if (var3 == null) {
            } else {
                f var4 = this.j();
                boolean var5 = var4.q();
                if (!var5) {
                    f var6 = this.j();
                    var6.m();
                }
                this.u0.D();
            }
        }
        return;
    }

    private void G0(j p0, j$q p1) {
        ArrayList var1 = new ArrayList();
        boolean var2 = var1.add(p0);
        q var3 = q.m();
        ImageViewerActivity$c var4 = new ImageViewerActivity$c(this, p1);
        var3.l(this.D0, var1, true, var4);
        this.g(var3, true);
        return;
        Toast var5 = Toast.makeText(this, 2131951934, 0);
        var5.show();
        return;
    }

    private boolean G1(j p0) {
        boolean var1 = e0.M(p0);
        if (var1) {
            return true;
        }
        boolean var2 = t.X0();
        if (var2) {
            boolean var3 = d0.R(p0);
            if (var3) {
                return true;
            }
        }
        boolean var4 = t.q0();
        return false;
    }

    private boolean H0(o0 p0) {
        String var1 = p0.e();
        boolean var2 = this.v0.containsKey(var1);
        if (var2) {
            Object var3 = this.v0.get(var1);
            boolean var4 = var3.booleanValue();
            return var4;
        }
        boolean var5 = e0.y(p0);
        Boolean var6 = Boolean.valueOf(var5);
        Object var7 = this.v0.put(var1, var6);
        return var5;
    }

    private void H1() {
        b var1 = this.Q0();
        String var2 = var1.X0();
        if (var2 != null) {
            j var3 = this.L0(var2);
            if (var3 == null) {
            } else {
                if (!this.Q0) {
                    this.D1();
                }
                boolean var4 = this.P0.contains(var2);
                if (var4) {
                    boolean var5 = this.P0.remove(var2);
                } else {
                    if (this.z0) {
                        if (!this.A0) {
                            this.P0.clear();
                        }
                    }
                    boolean var6 = this.P0.add(var2);
                }
                boolean var7 = this.P0.isEmpty();
                if (var7) {
                    if (!this.z0) {
                        this.N0();
                        return;
                    }
                }
                this.j1();
            }
        }
        return;
    }

    private void I0(j p0) {
        boolean var1 = e0.M(p0);
        if (var1) {
            Intent var2 = w.e(this, p0, false);
            w.r0(this, var2);
            return;
            String var3 = this.getString(2131952470);
            this.A1(var3, -1);
        }
        return;
    }

    private void J0() {
        if (this.K0 != null) {
            int var1 = this.K0.getVisibility();
            if (var1 != 0) {
            } else {
                this.x0();
                ViewPropertyAnimator var2 = this.K0.animate();
                ViewPropertyAnimator var3 = var2.alpha(0);
                ViewPropertyAnimator var4 = var3.setDuration(200L, r2);
                ImageViewerActivity$m var5 = new ImageViewerActivity$m(this);
                ViewPropertyAnimator var6 = var4.withEndAction(var5);
                var6.start();
            }
        }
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
        if (p0 == null) {
            return null;
        }
        Iterator var1 = this.x0.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            String var4 = var3.H();
            boolean var5 = p0.equals(var4);
            if (!var5) { continue; }
            return var3;
        }
        return null;
    }

    private void N0() {
        if (!this.Q0) {
            return;
        }
        this.L0.setNavigationIcon(2131230781);
        this.Q0 = false;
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
        if (p0 == 20) {
            View var1 = this.F0.k();
        } else {
            View var2 = this.M0();
        }
        if (var2 != null) {
            boolean var3 = this.W0();
            if (!var3) {
                f var4 = this.j();
                var4.s0();
            } else {
                f var5 = this.j();
                var5.m();
            }
            boolean var6 = var2.requestFocus();
        }
        return;
    }

    private ImageViewerActivity$s P0(Intent p0) {
        ComponentName var1 = p0.getComponent();
        boolean var2 = this.N0.containsKey(var1);
        if (var2) {
            Object var3 = this.N0.get(var1);
            return var3;
        }
        PackageManager var4 = this.getPackageManager();
        List var5 = var4.queryIntentActivities(p0, 65536);
        if (var5 != null) {
            int var6 = var5.size();
            if (var6 > 0) {
                Object var7 = var5.get(0);
                CharSequence var8 = var7.activityInfo.loadLabel(var4);
                Drawable var9 = h.n(var4, var7, 0);
                if (var9 != null) {
                    int var10 = v.e(this, ax.t7.e.n);
                    Bitmap var11 = u.f(var9, var10, var10);
                    Resources var12 = this.getResources();
                    BitmapDrawable var13 = new BitmapDrawable(var12, var11);
                }
                ImageViewerActivity$s var14 = new ImageViewerActivity$s(var8, var13);
                Object var15 = this.N0.put(var1, var14);
                return var14;
            }
        }
        return null;
    }

    private List R0() {
        ArrayList var1 = new ArrayList();
        if (this.x0 == null) {
        } else {
            Iterator var2 = this.x0.iterator();
            boolean var3 = var2.hasNext();
            if (var3) {
                Object var4 = var2.next();
                String var5 = var4.H();
                boolean var6 = this.P0.contains(var5);
                if (!var6) { continue; }
                boolean var7 = var1.add(var4);
                continue;
            }
        }
        return var1;
    }

    private void S0() {
        Drawable var1 = i.b(this, 2131230900);
        this.X0 = var1;
        if (var1 != null) {
            var1.setTint(-1);
        }
        Drawable var2 = i.b(this, 2131230899);
        this.Y0 = var2;
        if (var2 != null) {
            var2.setTint(-1);
        }
        return;
    }

    private boolean T0(ViewGroup p0, View p1) {
        boolean var1 = u.s(p0, p1);
        return var1;
    }

    private boolean U0() {
        b var1 = this.Q0();
        String var2 = var1.X0();
        if (var2 != null) {
            boolean var3 = this.P0.contains(var2);
            if (var3) {
                return true;
            }
        }
        return false;
    }

    private boolean V0(String p0) {
        boolean var1 = "webp".equals(p0);
        if (!var1) {
            boolean var2 = "png".equals(p0);
            if (!var2) {
                boolean var3 = "jpg".equals(p0);
                if (!var3) {
                    boolean var4 = "jpeg".equals(p0);
                    if (var4) {
                    } else {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private boolean W0() {
        int var1 = this.F0.l();
        if (var1 != 0) {
            return true;
        }
        return false;
    }

    public static b Y(ImageViewerActivity p0) {
        return p0.s0;
    }

    private boolean Y0() {
        if (this.U0 != null) {
            return true;
        }
        return false;
    }

    public static void Z(ImageViewerActivity p0) {
        p0.J0();
        return;
    }

    private void Z0(j p0) {
        boolean var1 = e0.M(p0);
        if (var1) {
        } else {
            boolean var2 = d0.R(p0);
            if (!var2) { continue; }
        }
        Intent var3 = b.Y0(this, p0, false, true);
        if (var3 != null) {
            boolean var4 = w.U(var3);
            if (var4) {
                String var5 = p0.H();
                Uri var6 = Uri.parse(var5);
                f var7 = this.j();
                var7.p(var6, true);
                return;
            }
        }
        if (var3 != null) {
            if (1 == 0) {
                w.r0(this, var3);
                this.v1(p0);
                return;
                continue;
                continue;
                Toast var11 = Toast.makeText(this, 2131951934, 1);
                var11.show();
                b var12 = c.h();
                b var13 = var12.f();
                b var14 = var13.b("ImageViewer openDefault 1");
                b var15 = var14.l(var8);
                var15.h();
            } else {
                b var16 = b.i(this);
                boolean var17 = var16.d(p0);
                Context var18 = this.getApplicationContext();
                i var19 = this.D0.S();
                int var20 = this.D0.y();
                HttpServerService.s(var18, var19, var20, false, true, false, null);
                w.r0(this, var3);
                return;
                continue;
                continue;
                Toast var24 = Toast.makeText(this, 2131951934, 1);
                var24.show();
                b var25 = c.h();
                b var26 = var25.f();
                b var27 = var26.b("ImageViewer openDefault 2");
                b var28 = var27.l(var21);
                var28.h();
            }
        }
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
        HttpServerService.s(var4, var5, var6, false, true, false, null);
        Fragment var7 = this.l();
        x0.V3(var7, c$a.Y, var1, p1, p2, p3, p4);
        return;
    }

    public static boolean c0(ImageViewerActivity p0, int p1) {
        boolean var1 = p0.e1(p1);
        return var1;
    }

    private void c1(j p0) {
        boolean var1 = this.isFinishing();
        if (var1) {
            return;
        }
        String var2 = p0.m();
        boolean var3 = y.a(this, p0, var2, false);
        if (var3) {
            boolean var4 = e0.M(p0);
            if (var4) {
                this.a1(p0, var2, var2, true, true);
                return;
            }
            boolean var5 = d0.R(p0);
            if (var5) {
                this.b1(p0, var2, var2, true, true);
                return;
            }
            b.f();
            return;
        }
        Toast var6 = Toast.makeText(this, 2131952470, 1);
        var6.show();
        return;
    }

    public static j d0(ImageViewerActivity p0, String p1) {
        j var1 = p0.L0(p1);
        return var1;
    }

    private void d1() {
        if (this.a1) {
        } else {
            boolean var1 = this.u0.x();
            if (var1) {
                boolean var2 = this.u0.w();
                if (var2) {
                } else {
                    b var3 = this.Q0();
                    String var4 = var3.X0();
                    if (var4 == null) {
                    } else {
                        j var5 = this.L0(var4);
                        if (var5 == null) {
                        } else {
                            boolean var6 = d0.Q(var5);
                            Uri var7 = Uri.parse(var4);
                            boolean var8 = x0.L3(this, var7);
                            if (var6) {
                                c0 var9 = var5.x();
                                if (var9 != c0.Z) { break; }
                                boolean var10 = d0.I(var5, var8);
                                if (!var10) { break; }
                                this.u0.y();
                                boolean var11 = this.u0.s();
                                if (!var11) { break; }
                                int var12 = this.u0.r();
                                boolean var13 = e0.M(var5);
                                if (!var13) { break; }
                                Intent var14 = y.i(this, var5, var12, false);
                                this.startActivityForResult(var14, ImageViewerActivity.e1);
                                return;
                                Toast var18 = Toast.makeText(this, 2131951934, 1);
                                var18.show();
                                b var19 = c.h();
                                b var20 = var19.f();
                                b var21 = var20.b("PVI:");
                                b var22 = var21.l(var15);
                                var22.h();
                                return;
                                f var23 = this.j();
                                boolean var24 = var23.h1(var5, var12, ImageViewerActivity.e1);
                                if (var24) { break; }
                                this.u0.p();
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public static ImageViewerActivity$s e0(ImageViewerActivity p0, Intent p1) {
        ImageViewerActivity$s var1 = p0.P0(p1);
        return var1;
    }

    private boolean e1(int p0) {
        if (this.z0) {
            return false;
        }
        if (this.Q0) {
            boolean var1 = this.g1(p0);
            return var1;
        }
        boolean var2 = this.f1(p0);
        return var2;
    }

    public static boolean f0(ImageViewerActivity p0, boolean p1) {
        p0.Z0 = p1;
        return p1;
    }

    private boolean f1(int p0) {
        f var1 = this.j();
        var1.s0();
        b var2 = this.Q0();
        String var3 = var2.X0();
        if (var3 == null) {
            return false;
        }
        j var4 = this.L0(var3);
        if (var4 == null) {
            return false;
        }
        switch (p0) { /* cases omitted */ }
        boolean var5 = s.I1(this, var4, false);
        if (var5) {
            o0 var6 = var4.s0();
            String var7 = var4.D0();
            this.U(3, var6, var7, false, true);
            return true;
        }
        switch (p0) { /* cases omitted */ }
        return false;
        this.F1(var4);
        return true;
        this.w1(var4);
        return true;
        this.s1(var4);
        return true;
        this.r1();
        return true;
        this.p1(var4);
        return true;
        this.c1(var4);
        return true;
        this.Z0(var4);
        return true;
        this.z1(var4);
        return true;
        this.I0(var4);
        return true;
        this.D0(var4);
        return true;
    }

    public static void g0(ImageViewerActivity p0, List p1) {
        p0.y1(p1);
        return;
    }

    private boolean g1(int p0) {
        List var1 = this.R0();
        boolean var2 = var1.isEmpty();
        if (var2) {
            this.N0();
            return true;
        }
        switch (p0) { /* cases omitted */ }
        return false;
        this.N0();
        this.x1(var1);
        return true;
        Iterator var3 = var1.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            boolean var6 = s.I1(this, var5, false);
            if (!var6) { continue; }
            o0 var7 = var5.s0();
            String var8 = var5.D0();
            this.U(3, var7, var8, false, true);
            return true;
        }
        this.N0();
        this.E0(var1);
        return true;
        this.o1();
        return true;
        this.K0(var1, true);
        return true;
        this.K0(var1, false);
        return true;
    }

    public static boolean h0(ImageViewerActivity p0, j p1) {
        boolean var1 = p0.q1(p1);
        return var1;
    }

    private void h1() {
        if (!this.z0) {
            if (this.Q0) {
                if (this.x0 == null) {
                } else {
                    HashSet var1 = new HashSet();
                    Iterator var2 = this.x0.iterator();
                    boolean var3 = var2.hasNext();
                    if (var3) {
                        Object var4 = var2.next();
                        String var5 = var4.H();
                        boolean var6 = var1.add(var5);
                        continue;
                    }
                    boolean var7 = this.P0.retainAll(var1);
                    this.j1();
                }
            }
        }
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
        if (!this.Q0) {
            return;
        }
        List var1 = this.R0();
        boolean var2 = var1.isEmpty();
        if (var2) {
            if (!this.z0) {
                this.N0();
                return;
            }
        }
        int var3 = var1.size();
        ax.n.a var4 = this.getSupportActionBar();
        if (var4 != null) {
            ax.n.a var5 = this.getSupportActionBar();
            Resources var6 = this.getResources();
            Integer var7 = Integer.valueOf(var3);
            new Object[1][0] = var7;
            String var8 = var6.getQuantityString(2131820560, var3, new Object[1]);
            var5.B(var8);
            ax.n.a var9 = this.getSupportActionBar();
            b var10 = this.Q0();
            String var11 = var10.W0();
            var9.z(var11);
        }
        if (!this.z0) {
            boolean var12 = this.v0(var1);
            this.F0.q(2131361934, var12);
            this.F0.q(2131362528, var12);
        }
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
        this.I0 = false;
        if (this.J0 != null) {
            if (this.H0) {
                f var1 = this.j();
                if (var1 != null) {
                    f var2 = this.j();
                    boolean var3 = var2.q();
                    if (var3) {
                        if (!this.Q0) {
                            f var4 = this.j();
                            boolean var5 = var4.x();
                            if (!var5) {
                                boolean var6 = this.J0.postDelayed(this.b1, 1500L, r3);
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public static boolean n0(ImageViewerActivity p0) {
        return p0.R0;
    }

    private void n1() {
        f var1 = this.j();
        if (var1 != null) {
            f var2 = this.j();
            PhotoViewPager var3 = var2.U();
            if (var3 == null) {
            } else {
                f var4 = this.j();
                boolean var5 = var4.q();
                if (!var5) {
                    f var6 = this.j();
                    var6.m();
                }
                this.u0.z();
            }
        }
        return;
    }

    public static void o0(ImageViewerActivity p0) {
        p0.d1();
        return;
    }

    private void o1() {
        if (this.B0 == null) {
            return;
        }
        StringBuilder var1 = new StringBuilder();
        String var2 = this.B0.A();
        var1.append(var2);
        var1.append(this.C0);
        String var3 = var1.toString();
        c var4 = c.b();
        var4.e(var3, this.P0);
        Intent var5 = new Intent();
        Intent var6 = var5.putExtra("selected_files_key", var3);
        this.setResult(-1, var5);
        this.finish();
        return;
    }

    public static void p0(ImageViewerActivity p0) {
        p0.z0();
        return;
    }

    private void p1(j p0) {
        if (!(p0 instanceof t)) {
            if (p0 == null) {
            } else {
                StringBuilder var1 = new StringBuilder("loc:");
                i var2 = p0.G();
                String var3 = var2.A();
                var1.append(var3);
                String var4 = var1.toString();
            }
            b.g(var4);
            return;
        }
        i var5 = this.D0.u();
        if (!(var5 instanceof s)) {
            b.f();
            return;
        }
        o0 var6 = p0.s0();
        if (var6 != null) {
            String var7 = var6.e();
            if (var7 == null) {
            } else {
                ImageViewerActivity$t var8 = new ImageViewerActivity$t(this, p0);
                o var9 = var8.i(new Void[0]);
            }
        }
        return;
    }

    public static void q0(ImageViewerActivity p0) {
        p0.C1();
        return;
    }

    private boolean q1(j p0) {
        o0 var1 = p0.s0();
        if (var1 != null) {
            String var2 = var1.e();
            if (var2 == null) {
            } else {
                boolean var3 = this.H0(var1);
                if (!var3) {
                    return false;
                }
                long var4 = p0.j();
                i var5 = this.D0.u();
                ParcelFileDescriptor var6 = var5.Y0(p0);
                if (var6 == null) {
                    if (var6 != null) {
                        var6.close();
                    }
                    return false;
                }
                FileDescriptor var7 = var6.getFileDescriptor();
                ax.u1.a var8 = new ax.u1.a(var7);
                int var9 = var8.l("Orientation", 1);
                if (var9 == 0) {
                    var8.g0();
                } else {
                    var8.i0(-90);
                    var8.j0();
                    boolean var12 = var5.d(p0, var4, var2);
                    var5.U1(p0);
                    String var13 = this.D0.F(p0);
                    d.H(this, var13);
                    var6.close();
                    return true;
                    return false;
                }
            }
        }
        var11.printStackTrace();
        if (var6 != null) {
            var6.close();
        }
        return false;
        if (var6 != null) {
            var6.close();
        }
        throw var10;
    }

    public static boolean r0(ImageViewerActivity p0, boolean p1) {
        p0.T0 = p1;
        return p1;
    }

    private void r1() {
        boolean var1 = this.Y0();
        if (var1) {
            this.W0 = true;
            File var2 = new File(this.U0);
            Uri var3 = Uri.fromFile(var2);
            w.v0(this, var3, this.V0);
            this.finish();
            return;
        }
        b.f();
        Toast var4 = Toast.makeText(this, 2131951934, 1);
        var4.show();
        return;
    }

    public static boolean s0(ImageViewerActivity p0) {
        return p0.z0;
    }

    private void s1(j p0) {
        ax.l6.a var1 = ax.l6.a.i();
        a$b var2 = var1.m("menu_image_viewer", "set_as");
        var2.e();
        boolean var3 = e0.M(p0);
        if (var3) {
            ax.n.e var4 = this.u();
            w.i0(var4, p0);
            return;
        }
        File var5 = p0.Q();
        boolean var6 = e0.L(var5, p0);
        if (var6) {
            t var7 = t.b();
            var7.e(var5);
            ax.n.e var8 = this.u();
            String var9 = p0.m();
            w.j0(var8, var9, var5);
            return;
        }
        ImageViewerActivity$d var10 = new ImageViewerActivity$d(this, p0, var5);
        this.G0(p0, var10);
        return;
    }

    public static void t0(ImageViewerActivity p0) {
        p0.o1();
        return;
    }

    private void t1(boolean p0) {
        if (p0) {
            int var1 = this.K0.getVisibility();
            if (var1 != 0) {
                this.K0.setAlpha(0);
                this.K0.setVisibility(0);
                ViewPropertyAnimator var2 = this.K0.animate();
                ViewPropertyAnimator var3 = var2.alpha(1065353216);
                ViewPropertyAnimator var4 = var3.setDuration(200L, r1);
                var4.start();
            }
            return;
        }
        this.x0();
        this.K0.setVisibility(8);
        return;
    }

    private void u0() {
        ImageViewerActivity$n var1 = new ImageViewerActivity$n(this, 400L, r2);
        if (this.F0 == null) {
            ax.n.e var2 = this.u();
            View var3 = this.findViewById(2131361938);
            ax.t7.e var4 = new ax.t7.e(var2, var3, null);
            this.F0 = var4;
        } else {
            this.F0.f();
        }
        if (this.z0) {
            this.L0.setBackgroundResource(2131230875);
            View var5 = this.findViewById(2131361938);
            var5.setVisibility(8);
            return;
        }
        if (this.Q0) {
            this.L0.setBackgroundResource(2131230875);
            this.F0.o(2131230846);
            View var6 = this.F0.d(2131362569, 2131952318, 2131231239, var1);
            View var7 = this.F0.d(2131361932, 2131952262, 2131231125, var1);
            View var8 = this.F0.d(2131361934, 2131952285, 2131231155, var1);
            View var9 = this.F0.d(2131362528, 2131952266, 2131231134, var1);
            View var10 = this.F0.d(2131361941, 2131952294, 2131231157, var1);
            return;
        }
        this.L0.setBackgroundResource(2131099685);
        this.F0.o(2131099685);
        boolean var11 = this.Y0();
        if (var11) {
            View var12 = this.F0.d(2131362559, 2131952310, 2131231231, var1);
            View var13 = this.F0.d(2131362538, 2131952280, 2131231168, var1);
            View var14 = this.F0.d(2131362567, 2131952599, 2131231096, var1);
            return;
        }
        View var15 = this.F0.d(2131362569, 2131952318, 2131231239, var1);
        View var16 = this.F0.d(2131362558, 2131952309, 2131231230, var1);
        View var17 = this.F0.d(2131362528, 2131952266, 2131231134, var1);
        View var18 = this.F0.d(2131362538, 2131952280, 2131231168, var1);
        View var19 = this.F0.e();
        this.F0.m(2131689493);
        ImageViewerActivity$o var20 = new ImageViewerActivity$o(this);
        this.F0.p(var20);
        ImageViewerActivity$p var21 = new ImageViewerActivity$p(this);
        this.F0.z(var21);
        return;
    }

    private boolean v0(List p0) {
        boolean var1 = p0.isEmpty();
        if (var1) {
            return false;
        }
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            boolean var5 = this.D0.e0(var4);
            if (var5) { continue; }
            return false;
        }
        return true;
    }

    private void v1(j p0) {
        this.O0 = p0;
        long var1 = p0.j();
        this.S0 = var1;
        return;
    }

    private boolean w0() {
        if (this.w0 == null) {
            return false;
        }
        i var1 = this.w0.G();
        boolean var2 = i.h(var1);
        return var2;
    }

    private void w1(j p0) {
        ArrayList var1 = new ArrayList();
        boolean var2 = var1.add(p0);
        this.x1(var1);
        return;
    }

    private void x0() {
        if (this.K0 != null) {
            ViewPropertyAnimator var1 = this.K0.animate();
            ViewPropertyAnimator var2 = var1.withEndAction(null);
            ViewPropertyAnimator var3 = this.K0.animate();
            var3.cancel();
            this.K0.setAlpha(1065353216);
        }
        return;
    }

    private void x1(List p0) {
        boolean var1 = p0.isEmpty();
        if (var1) {
            return;
        }
        a$b var2 = l.e("menu_image_viewer", "share", "loc", "image_viewer");
        int var3 = p0.size();
        if (var3 > 1) {
        } else {
        }
        a$b var4 = var2.c("type", "file");
        var4.e();
        int var5 = p0.size();
        if (var5 == 1) {
            Object var6 = p0.get(0);
            boolean var7 = e0.M(var6);
            if (var7) {
                ax.n.e var8 = this.u();
                w.l0(var8, var6);
                return;
            }
            File var9 = var6.Q();
            boolean var10 = e0.L(var9, var6);
            if (var10) {
                t var11 = t.b();
                var11.e(var9);
                ax.n.e var12 = this.u();
                String var13 = var6.m();
                w.m0(var12, var13, var9);
                return;
            }
            ImageViewerActivity$e var14 = new ImageViewerActivity$e(this, var6, var9);
            this.G0(var6, var14);
            return;
        }
        boolean var15 = e0.a(p0);
        if (var15) {
            ax.n.e var16 = this.u();
            w.q0(var16, p0);
            return;
        }
        ArrayList var17 = new ArrayList();
        Iterator var18 = p0.iterator();
        boolean var19 = var18.hasNext();
        if (var19) {
            Object var20 = var18.next();
            File var21 = var20.Q();
            boolean var22 = e0.L(var21, var20);
            if (!var22) {
                boolean var23 = var17.add(var20);
                continue;
            }
            t var24 = t.b();
            var24.e(var21);
            continue;
        }
        boolean var25 = var17.isEmpty();
        if (var25) {
            this.y1(p0);
            return;
        }
        ImageViewerActivity$f var26 = new ImageViewerActivity$f(this, p0);
        this.F0(var17, var26);
        return;
    }

    private void y0() {
        if (this.J0 != null) {
            boolean var1 = this.J0.removeCallbacks(this.b1);
        }
        return;
    }

    private void y1(List p0) {
        ArrayList var1 = new ArrayList();
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            File var5 = var4.Q();
            k var6 = z.f(var5);
            String var7 = var5.getAbsolutePath();
            j var8 = var6.A(var7);
            boolean var9 = var8.h();
            if (!var9) { continue; }
            boolean var10 = var1.add(var8);
            continue;
            continue;
        }
        int var11 = var1.size();
        int var12 = p0.size();
        if (var11 == var12) {
            ax.n.e var13 = this.u();
            w.q0(var13, var1);
        } else {
            boolean var14 = var1.isEmpty();
            if (!var14) {
                Toast var15 = Toast.makeText(this, 2131951934, 1);
                var15.show();
            } else {
                Toast var16 = Toast.makeText(this, 2131951942, 1);
                var16.show();
            }
        }
        return;
    }

    private void z0() {
        this.a1 = false;
        if (this.s0 != null) {
            PhotoViewPager var1 = this.s0.U();
            if (var1 != null) {
                PhotoViewPager var2 = this.s0.U();
                boolean var3 = var2.removeCallbacks(this.c1);
            }
        }
        return;
    }

    private void z1(j p0) {
        f var1 = this.j();
        var1.b(true);
        f var2 = this.j();
        boolean var3 = var2.q();
        if (!var3) {
            f var4 = this.j();
            var4.m();
        }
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
        Snackbar var2 = v.P(this.G0, p2, 0, 2131952323, false, var1);
        var2.l();
        return;
    }

    public b C0() {
        Intent var1 = this.getIntent();
        String var2 = var1.getStringExtra(ImageViewerActivity.f1);
        c var3 = c.b();
        c$a var4 = var3.a(var2);
        if (var4 != null) {
            this.x0 = var4.b;
            this.E0 = var4.c;
            this.w0 = var4.a;
        }
        Intent var5 = this.getIntent();
        Intent var6 = var5.putExtra("photo_index", this.E0);
        b var7 = new b(this, this.x0, this.D0);
        return var7;
    }

    public View M0() {
        View var1 = this.findViewById(2131363058);
        var1.setTouchscreenBlocksFocus(false);
        View var2 = var1.getChildAt(0);
        if ((var2 instanceof AppCompatImageButton)) {
            CharSequence var3 = var1.getNavigationContentDescription();
            if (var3 != null) {
                CharSequence var4 = var1.getNavigationContentDescription();
                CharSequence var5 = var2.getContentDescription();
                boolean var6 = var4.equals(var5);
                if (var6) {
                    var2.setId(16908332);
                    return var2;
                }
            }
            b.e("not work anymore");
            return var2;
        }
        b.e("not work anymore");
        return var2;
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
        if (p0 == 1) {
            this.z0();
            this.u0.p();
        }
        return;
    }

    public void e(int p0) {
        if (this.Q0) {
            this.j1();
        }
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
        if (this.Q0) {
            this.j1();
            return;
        }
        b var1 = this.Q0();
        String var2 = var1.X0();
        if (var2 == null) {
        } else {
            j var3 = this.L0(var2);
            if (var3 == null) {
            } else {
                c0 var4 = var3.x();
                if (var4 == c0.Z) {
                    boolean var5 = this.G1(var3);
                    if (!var5) {
                        this.F0.v(2131362538, false);
                    } else {
                        this.F0.v(2131362538, true);
                    }
                }
                boolean var6 = this.Y0();
                if (!var6) {
                    boolean var7 = this.D0.e0(var3);
                    if (var7) {
                        this.F0.q(2131362528, true);
                    } else {
                        this.F0.q(2131362528, false);
                    }
                    boolean var8 = t.H1();
                    if (var8) {
                        if ((var3 instanceof t)) {
                            c0 var9 = var3.x();
                            if (var9 == c0.n0) {
                                String var10 = var3.r();
                                boolean var11 = this.V0(var10);
                                if (!var11) { break; }
                                o0 var12 = var3.s0();
                                boolean var13 = this.H0(var12);
                                if (!var13) { break; }
                            } else {
                            }
                        }
                    }
                    this.F0.v(2131362558, false);
                }
            }
        }
        return;
    }

    public void i1() {
        f var1 = this.j();
        if (var1 == null) {
            return;
        }
        if (!this.Q0) {
            f var2 = this.j();
            boolean var3 = var2.x();
            if (!var3) {
                if (this.H0) {
                    f var4 = this.j();
                    boolean var5 = var4.q();
                    if (var5) {
                        if (this.I0) { break; }
                    }
                } else {
                }
            }
        }
        this.t1(false);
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
        if (var2 != null) {
            FragmentManager var3 = this.getSupportFragmentManager();
            Class var4 = var3.getClass();
            androidx.fragment.app.a var5 = new androidx.fragment.app.a(var3);
            androidx.fragment.app.a var6 = var5.f(var2);
            int var7 = var5.i(true);
        }
        return;
    }

    public com.android.ex.photo.a n() {
        if (this.t0 == null) {
            View var1 = this.findViewById(2131363058);
            this.L0 = var1;
            this.setSupportActionBar(var1);
            ax.n.a var2 = this.getSupportActionBar();
            b var3 = new b(var2);
            this.t0 = var3;
        }
        return var3;
    }

    public void onActivityResult(int p0, int p1, Intent p2) {
        super.onActivityResult(p0, p1, p2);
        this.s0.f1(p0, p1, p2);
        if (p0 == ImageViewerActivity.e1) {
            if (p1 == -1) {
                this.n1();
                return;
            }
            if (p1 == 0) {
                this.u0.p();
                boolean var1 = this.s0.q();
                if (var1) {
                    this.s0.m();
                }
            }
        }
        return;
    }

    public void onConfigurationChanged(Configuration p0) {
        super.onConfigurationChanged(p0);
        f var1 = this.j();
        PhotoViewPager var2 = var1.U();
        if (var2 != null) {
            int var3 = var2.getCurrentItem();
            ax.s5.a var4 = var2.getAdapter();
            var2.setAdapter(var4);
            var2.setCurrentItem(var3);
        }
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        FragmentManager var1 = this.getSupportFragmentManager();
        Fragment var2 = var1.C("headless_fragment");
        this.M0 = var2;
        if (var2 == null) {
            h0 var3 = h0.N2("ImageViewerActivity");
            this.M0 = var3;
            FragmentManager var4 = this.getSupportFragmentManager();
            Class var5 = var4.getClass();
            androidx.fragment.app.a var6 = new androidx.fragment.app.a(var4);
            var6.e(0, this.M0, "headless_fragment", 1);
            int var7 = var6.i(false);
        }
        this.S0();
        Intent var8 = this.getIntent();
        boolean var9 = var8.getBooleanExtra("selection_preview", false);
        this.z0 = var9;
        Intent var10 = this.getIntent();
        boolean var11 = var10.getBooleanExtra("preview_multi_select", false);
        this.A0 = var11;
        if (!this.z0) {
            Intent var12 = this.getIntent();
            boolean var13 = var12.getBooleanExtra("enable_selection", false);
            if (var13) {
            } else {
            }
        }
        this.y0 = true;
        if (this.z0) {
            c var14 = c.b();
            Intent var15 = this.getIntent();
            String var16 = var15.getStringExtra("selected_files_key");
            LinkedHashSet var17 = var14.c(var16);
            if (var17 != null) {
                boolean var18 = this.P0.addAll(var17);
            }
        }
        Intent var19 = this.getIntent();
        Serializable var20 = var19.getSerializableExtra("location");
        this.B0 = var20;
        Intent var21 = this.getIntent();
        int var22 = var21.getIntExtra("location_key", 0);
        this.C0 = var22;
        if (this.B0 == null) {
            StringBuilder var23 = new StringBuilder("");
            Intent var24 = this.getIntent();
            Bundle var25 = var24.getExtras();
            if (var25 == null) {
            }
            var23.append(true);
            var23.append(",key:");
            var23.append(this.C0);
            String var26 = var23.toString();
            b var27 = c.h();
            b var28 = var27.d("ImageViewer no location");
            b var29 = var28.g(var26);
            var29.h();
            Toast var30 = Toast.makeText(this, 2131951934, 1);
            var30.show();
            this.finish();
            return;
        }
        Intent var31 = this.getIntent();
        String var32 = var31.getStringExtra("extra_temp_file_path");
        this.U0 = var32;
        Intent var33 = this.getIntent();
        String var34 = var33.getStringExtra("extra_temp_file_type");
        this.V0 = var34;
        k var35 = z.d(this.B0, this.C0);
        this.D0 = var35;
        var35.n0();
        b var36 = this.C0();
        this.s0 = var36;
        var36.d0(p0);
        View var37 = this.findViewById(2131362912);
        PhotoViewPager var38 = this.s0.U();
        ImageViewerActivity$k var39 = new ImageViewerActivity$k(this);
        d0 var40 = new d0(var37, var38, var39);
        this.u0 = var40;
        if (this.x0 != null) {
            int var41 = this.x0.size();
            if (var41 == 0) {
            } else {
                boolean var42 = this.D0.a();
                if (!var42) {
                    i var43 = this.D0.u();
                    if ((var43 instanceof b)) {
                        i var44 = this.D0.u();
                        boolean var45 = var44.m1();
                        if (!var45) {
                            b var46 = l.d("IMAGEVIEWER NOT CONNECTED OPERATOR ARCHIVE");
                            StringBuilder var47 = new StringBuilder("location:");
                            String var48 = this.B0.A();
                            var47.append(var48);
                            var47.append(",");
                            var47.append(this.C0);
                            var47.append(",");
                            if (p0 != null) {
                            }
                            var47.append(true);
                            String var49 = var47.toString();
                            b var50 = var46.g(var49);
                            var50.h();
                            Toast var51 = Toast.makeText(this, 2131951934, 1);
                            var51.show();
                            this.finish();
                            return;
                        }
                    }
                    b var52 = l.d("IMAGEVIEWER NOT CONNECTED OPERATOR");
                    StringBuilder var53 = new StringBuilder("location:");
                    String var54 = this.B0.A();
                    var53.append(var54);
                    String var55 = var53.toString();
                    b var56 = var52.g(var55);
                    var56.h();
                }
                View var57 = this.findViewById(2131362914);
                this.G0 = var57;
                View var58 = this.findViewById(2131361977);
                this.J0 = var58;
                View var59 = this.findViewById(2131361994);
                this.K0 = var59;
                View var60 = this.findViewById(2131363058);
                this.L0 = var60;
                this.u0();
                if (this.z0) {
                    this.D1();
                    this.j1();
                } else {
                    if (this.Q0) {
                        this.h1();
                    }
                }
                OnBackPressedDispatcher var61 = this.getOnBackPressedDispatcher();
                var61.a(this, this.d1);
                return;
            }
        }
        this.finish();
        return;
    }

    public boolean onCreateOptionsMenu(Menu p0) {
        if (this.y0) {
            MenuInflater var1 = this.getMenuInflater();
            var1.inflate(2131689494, p0);
        }
        if (this.z0) {
            return true;
        }
        if (this.s0 != null) {
            boolean var2 = this.s0.e0(p0);
            if (var2) { break; }
        }
        boolean var3 = super.onCreateOptionsMenu(p0);
        if (var3) {
            return true;
        }
        return false;
    }

    public void onDestroy() {
        this.z0();
        if (this.s0 != null) {
            this.s0.f0();
        }
        if (this.D0 != null) {
            this.D0.k0(false);
        }
        super.onDestroy();
        if (!this.Z0) {
            boolean var1 = this.Y0();
            if (!var1) { break; }
            if (this.W0) { break; }
        }
        this.B0();
        return;
    }

    public boolean onKeyDown(int p0, KeyEvent p1) {
        boolean var1 = this.u0.u();
        if (var1) {
            boolean var2 = super.onKeyDown(p0, p1);
            return var2;
        }
        this.u0.p();
        boolean var3 = p1.isMetaPressed();
        if (!var3) {
            boolean var4 = p1.isShiftPressed();
            if (!var4) {
                boolean var5 = p1.isAltPressed();
                if (var5) {
                } else {
                    if (p0 != 112) {
                        switch (p0) { /* cases omitted */ }
                        boolean var6 = super.onKeyDown(p0, p1);
                        boolean var7 = this.W0();
                        if (!var7) {
                            View var8 = this.getCurrentFocus();
                            if (var8 != null) {
                                View var9 = this.findViewById(2131361938);
                                boolean var10 = this.T0(this.L0, var8);
                                if (var10) { break; }
                                boolean var11 = this.T0(var9, var8);
                                if (!var11) { break; }
                                f var12 = this.j();
                                var12.s0();
                            }
                        }
                        return var6;
                        f var13 = this.j();
                        boolean var14 = var13.q();
                        if (var14) {
                            this.O0(var6);
                            return var10;
                        }
                        View var15 = this.getCurrentFocus();
                        if (var15 != null) {
                            View var16 = this.findViewById(var9);
                            boolean var17 = this.T0(this.L0, var15);
                            if (var17) {
                                if (var6 != 20) { break; }
                                f var18 = this.j();
                                var18.m();
                                return var10;
                            }
                            boolean var19 = this.T0(var16, var15);
                            if (var19) {
                                if (var6 != 19) { break; }
                                f var20 = this.j();
                                var20.m();
                                return var10;
                                boolean var21 = super.onKeyDown(p0, p1);
                                return var21;
                            }
                            this.O0(var6);
                            return var10;
                        }
                        this.O0(var6);
                        return var10;
                    }
                    boolean var22 = this.e1(2131362528);
                    return true;
                }
            }
        }
        boolean var23 = super.onKeyDown(p0, p1);
        return var23;
    }

    public boolean onOptionsItemSelected(MenuItem p0) {
        int var1 = p0.getItemId();
        if (var1 == 16908332) {
            if (this.z0) {
                this.o1();
                return true;
            }
        }
        int var2 = p0.getItemId();
        if (var2 == 16908332) {
            if (this.Q0) {
                this.N0();
                return true;
            }
        }
        int var3 = p0.getItemId();
        if (var3 == 2131362563) {
            this.H1();
            return true;
        }
        boolean var4 = this.s0.j0(p0);
        if (!var4) {
            boolean var5 = super.onOptionsItemSelected(p0);
            if (var5) {
            } else {
                int var6 = p0.getItemId();
                boolean var7 = this.e1(var6);
                return var7;
            }
        }
        return true;
    }

    public void onPause() {
        this.s0.k0();
        super.onPause();
        return;
    }

    public boolean onPrepareOptionsMenu(Menu p0) {
        MenuItem var1 = p0.findItem(2131362563);
        if (var1 != null) {
            MenuItem var2 = var1.setVisible(this.y0);
            boolean var3 = this.U0();
            if (var3) {
            } else {
            }
            MenuItem var4 = var1.setIcon(this.Y0);
        }
        if (this.z0) {
            return true;
        }
        if (this.s0 != null) {
            boolean var5 = this.s0.l0(p0);
            if (var5) { break; }
        }
        boolean var6 = super.onPrepareOptionsMenu(p0);
        if (var6) {
            return true;
        }
        return false;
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
        this.R0 = false;
        this.s0.o0();
        boolean var1 = t.R1();
        if (var1) {
            Window var2 = this.getWindow();
            h.s(var2, -1157627904);
            Window var3 = this.getWindow();
            h.r(var3, -1157627904);
        }
        return;
    }

    public void onStop() {
        this.y0();
        this.x0();
        this.s0.p0();
        this.R0 = true;
        boolean var1 = this.u0.w();
        if (!var1) {
            this.u0.p();
        }
        super.onStop();
        return;
    }

    public boolean p() {
        if (!this.z0) {
            boolean var1 = this.X0();
            if (!var1) {
                return true;
            }
        }
        return false;
    }

    public void q() {
        if (this.s0 == null) {
        } else {
            if (!this.T0) {
                if (!this.z0) {
                    if (!this.Q0) {
                        boolean var1 = this.s0.a0();
                        if (var1) {
                        } else {
                        }
                    }
                }
                this.d1.j(true);
            }
        }
        return;
    }

    public void s(boolean p0) {
        ax.n.a var1 = this.getSupportActionBar();
        if (var1 != null) {
            if (this.F0 == null) {
            } else {
                if (p0) {
                    ax.n.a var2 = this.getSupportActionBar();
                    var2.h();
                    this.F0.A(8);
                    this.m1();
                } else {
                    this.y0();
                    this.x0();
                    this.I0 = false;
                    ax.n.a var3 = this.getSupportActionBar();
                    var3.D();
                    if (this.z0) {
                    } else {
                    }
                    this.F0.A(0);
                    if (!this.z0) {
                        this.F0.C();
                    }
                    f var4 = this.j();
                    if (var4 != null) {
                        f var5 = this.j();
                        boolean var6 = var5.x();
                        if (var6) {
                            f var7 = this.j();
                            var7.b(false);
                        }
                    }
                    this.u0.p();
                }
                this.i1();
                return;
            }
        }
        b.f();
        return;
    }

    public boolean t() {
        boolean var1 = this.u0.v();
        return var1;
    }

    public ax.n.e u() {
        return this;
    }

    public void u1(boolean p0) {
        if (this.J0 != null) {
            if (this.K0 != null) {
                f var1 = this.j();
                if (var1 == null) {
                } else {
                    this.y0();
                    this.x0();
                    this.H0 = p0;
                    this.I0 = false;
                    if (p0) {
                    } else {
                    }
                    this.J0.setVisibility(8);
                    if (p0) {
                        this.m1();
                    }
                    this.i1();
                }
            }
        }
        return;
    }
}
