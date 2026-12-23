// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.MySpinner;
import androidx.appcompat.widget.Toolbar;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.AspectRatioFrameLayout;
import androidx.media3.ui.PlayerView;
import androidx.media3.ui.b;
import ax.c3.m0;
import ax.f3.j;
import ax.j2.b0;
import ax.j2.d0;
import ax.j2.v;
import ax.n.e;
import ax.nf.x;
import ax.v2.u;
import ax.x6.o0;
import com.google.android.material.snackbar.Snackbar;
import java.util.List;
import java.util.logging.Logger;

public class VideoPlayerActivity extends e implements d$m, g$c {

    private static final Logger l3;
    private static boolean m3;
    private static boolean n3;
    private ImageButton A0;
    private boolean A1;
    private long A2;
    private View B0;
    private boolean B1;
    private boolean B2;
    private ImageView C0;
    private long C1;
    private ax.p7.m C2;
    private ImageButton D0;
    private long D1;
    private m$a D2;
    private ImageButton E0;
    private boolean E1;
    private boolean E2;
    private ImageButton F0;
    private int F1;
    private boolean F2;
    private ImageButton G0;
    private int G1;
    private boolean G2;
    private MySpinner H0;
    private float H1;
    private androidx.appcompat.app.d H2;
    private View I0;
    private boolean I1;
    private String I2;
    private TextView J0;
    private boolean J1;
    private int J2;
    private View K0;
    private AudioManager K1;
    private boolean K2;
    private ImageView L0;
    private boolean L1;
    private boolean L2;
    private ProgressBar M0;
    private int M1;
    private o0 M2;
    private TextView N0;
    private int N1;
    private boolean N2;
    private AspectRatioFrameLayout O0;
    private boolean O1;
    private Uri O2;
    private Snackbar P0;
    private float P1;
    private long P2;
    private View Q0;
    private boolean Q1;
    private boolean Q2;
    private Toolbar R0;
    private int R1;
    private int R2;
    private ViewGroup S0;
    private boolean S1;
    private boolean S2;
    private ViewGroup T0;
    private boolean T1;
    private boolean T2;
    private View U0;
    private long U1;
    private Handler U2;
    private View V0;
    private long V1;
    private int V2;
    private View W0;
    private j W1;
    private int W2;
    private PlayerView X;
    private boolean X0;
    private j$e X1;
    private g X2;
    private boolean Y;
    private boolean Y0;
    private x Y1;
    int Y2;
    private Runnable Z;
    private String Z0;
    private Drawable Z1;
    int Z2;
    private String a1;
    private Drawable a2;
    VideoPlayerActivity$u a3;
    private b b1;
    private Drawable b2;
    boolean b3;
    private TextView c1;
    private Drawable c2;
    ax.i.m c3;
    private f$a d1;
    private Drawable d2;
    Runnable d3;
    private m0 e1;
    private Drawable e2;
    g0$a e3;
    private ExoPlayer f1;
    private Drawable f2;
    Runnable f3;
    private u g1;
    private Drawable g2;
    private ScaleGestureDetector$SimpleOnScaleGestureListener g3;
    private String[] h1;
    private Drawable h2;
    private GestureDetector$SimpleOnGestureListener h3;
    private Uri[] i1;
    private Drawable i2;
    private View$OnClickListener i3;
    private Uri[] j1;
    private String j2;
    g$h j3;
    private Uri[] k1;
    private String k2;
    private VideoPlayerActivity$x k3;
    private List l1;
    private String l2;
    private boolean m1;
    private String m2;
    private androidx.media3.ui.d n0;
    private boolean n1;
    private String n2;
    private ViewGroup o0;
    private boolean[] o1;
    private String o2;
    private View p0;
    private int p1;
    private String p2;
    private View q;
    private View q0;
    private int q1;
    private String q2;
    private View r0;
    private int r1;
    private String r2;
    private View s0;
    private boolean s1;
    private String s2;
    private ImageButton t0;
    private boolean t1;
    private float t2;
    private View u0;
    private int u1;
    private float u2;
    private View v0;
    private int v1;
    private boolean v2;
    private View w0;
    private boolean w1;
    private int w2;
    private View x0;
    private int x1;
    private long x2;
    private View y0;
    private float y1;
    private String y2;
    private View z0;
    private boolean z1;
    private long z2;

    static {
        Logger var1 = Logger.getLogger("FileManager.VideoPlayer");
        VideoPlayerActivity.l3 = var1;
        VideoPlayerActivity.m3 = false;
        VideoPlayerActivity.n3 = false;
        return;
    }

    public VideoPlayerActivity() {
        super();
        this.t1 = false;
        this.y1 = 1065353216;
        this.A2 = -9223372036854775807L;
        this.P2 = 150L;
        Handler var1 = new Handler();
        this.U2 = var1;
        VideoPlayerActivity$p var2 = new VideoPlayerActivity$p(this, true);
        this.c3 = var2;
        VideoPlayerActivity$b var3 = new VideoPlayerActivity$b(this);
        this.d3 = var3;
        VideoPlayerActivity$c var4 = new VideoPlayerActivity$c(this);
        this.e3 = var4;
        VideoPlayerActivity$d var5 = new VideoPlayerActivity$d(this);
        this.f3 = var5;
        VideoPlayerActivity$e var6 = new VideoPlayerActivity$e(this);
        this.g3 = var6;
        VideoPlayerActivity$f var7 = new VideoPlayerActivity$f(this);
        this.h3 = var7;
        VideoPlayerActivity$g var8 = new VideoPlayerActivity$g(this);
        this.i3 = var8;
        VideoPlayerActivity$h var9 = new VideoPlayerActivity$h(this);
        this.j3 = var9;
        return;
    }

    public static void A0(VideoPlayerActivity p0) {
        p0.M3();
        return;
    }

    public static int A1(VideoPlayerActivity p0) {
        p0.u1 = (r1 + p0.u1);
        return p0.u1;
    }

    private boolean A3() {
        if (this.f1 == null) {
            return false;
        }
        c0 var1 = this.f1.K();
        int var2 = var1.a();
        if (var2 != -1) {
            int var3 = var1.b();
            if (var3 != -1) {
                int var4 = this.X.getHeight();
                if (var4 != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    private void A4(boolean p0) {
        if (p0) {
            this.I0.setVisibility(0);
        } else {
            this.I0.setVisibility(8);
        }
        this.U4();
        return;
    }

    public static View B0(VideoPlayerActivity p0) {
        return p0.Q0;
    }

    public static ExoPlayer B1(VideoPlayerActivity p0) {
        return p0.f1;
    }

    private String B2() {
        Uri var1 = this.U2();
        if (var1 == null) {
            return "";
        }
        Uri var2 = this.U2();
        String var3 = var2.getPath();
        String var4 = x.h(var3);
        return var4;
    }

    private boolean B3() {
        return this.Y0;
    }

    private void B4(boolean p0) {
        View var1 = this.findViewById(2131362409);
        var1.setVisibility(0);
        if (p0) {
            var1.setImageResource(2131231129);
        } else {
            var1.setImageResource(2131231128);
        }
        var1.setVisibility(0);
        AlphaAnimation var2 = new AlphaAnimation(0, 1065353216);
        var2.setDuration(750L, 1065353216);
        DecelerateInterpolator var3 = new DecelerateInterpolator();
        var2.setInterpolator(var3);
        var1.startAnimation(var2);
        VideoPlayerActivity$q var4 = new VideoPlayerActivity$q(this, var1);
        var2.setAnimationListener(var4);
        return;
    }

    public static void C0(VideoPlayerActivity p0, int p1) {
        p0.D4(p1);
        return;
    }

    public static int C1(VideoPlayerActivity p0, int p1) {
        p0.v1 = p1;
        return p1;
    }

    private void C2() {
        if (this.H0 == null) {
            return;
        }
        this.H0.c();
        return;
    }

    private boolean C3() {
        if (this.R2 >= 0) {
            return true;
        }
        return false;
    }

    private void C4(boolean p0, long p1) {
        boolean var1 = this.J0.removeCallbacks(this.f3);
        if (p0) {
            StringBuilder var2 = new StringBuilder("+");
            String var3 = v.n(p1, r5);
            var2.append(var3);
            String var4 = var2.toString();
            this.J0.setText(var4);
        } else {
            StringBuilder var5 = new StringBuilder("-");
            String var6 = v.n(p1, r5);
            var5.append(var6);
            String var7 = var5.toString();
            this.J0.setText(var7);
        }
        boolean var8 = this.J0.postDelayed(this.f3, 1000L, "-");
        return;
    }

    public static int D0(VideoPlayerActivity p0, int p1) {
        int var1 = p0.V2(p1);
        return var1;
    }

    public static int D1(VideoPlayerActivity p0) {
        p0.v1 = (r1 + p0.v1);
        return p0.v1;
    }

    private void D2() {
        if (this.H2 != null) {
            this.H2.dismiss();
            this.H2 = null;
        }
        return;
    }

    private boolean D3() {
        return this.L1;
    }

    private void D4(int p0) {
        Snackbar var1 = v.T(this.q, p0, 0);
        var1.l();
        return;
    }

    public static Uri[] E0(VideoPlayerActivity p0) {
        return p0.j1;
    }

    public static j E1(VideoPlayerActivity p0) {
        return p0.W1;
    }

    private void E2(boolean p0) {
        if (this.f1 == null) {
        } else {
            if (p0) {
            } else {
            }
            boolean var1 = this.f1.Z(11);
            if (!var1) {
            } else {
                long var2 = this.f1.q0();
                int var3 = n.c(this);
                if (p0) {
                } else {
                }
                long var4 = this.f1.getDuration();
                if (r10 < 0) {
                } else {
                    if (r10 != 0) {
                        if (-9223372036854775807L > 0) {
                        }
                    }
                }
                if (var4 != 0) { break; }
            }
        }
        return;
        this.f1.e(w.c);
        this.f1.s(var4, r5);
        this.f1.e(w.g);
        this.C4(p0, (var3 * 1000L), r3);
        return;
    }

    private boolean E3() {
        return this.J1;
    }

    private void E4(int p0) {
        String var1 = this.getString(p0);
        this.F4(var1);
        return;
    }

    public static Uri[] F0(VideoPlayerActivity p0) {
        return p0.k1;
    }

    public static String F1(VideoPlayerActivity p0, x p1, String p2) {
        String var1 = p0.W2(p1, p2);
        return var1;
    }

    private void F2(long p0, boolean p1, boolean p2) {
        if (p2) {
            String var1 = v.n(p0, r4);
            this.J0.setText(var1);
        }
        this.D1 = p0;
        if (this.E1 != p1) {
        } else {
        }
        this.E1 = p1;
        long var2 = System.currentTimeMillis();
        if (0 == 0) {
            if (this.J0 < 0) {
                return;
            }
        }
        this.Z4(false);
        return;
    }

    private void F3(DialogInterface p0, int p1) {
        this.L2(true, false);
        return;
    }

    private void F4(String p0) {
        Toast var1 = Toast.makeText(this, p0, 1);
        var1.show();
        return;
    }

    public static void G0(VideoPlayerActivity p0, float p1, boolean p2) {
        p0.s4(p1, p2);
        return;
    }

    public static String G1(VideoPlayerActivity p0) {
        String var1 = p0.B2();
        return var1;
    }

    private void G2() {
        this.B1 = false;
        this.J0.setText("");
        if (!this.z1) {
            this.X.setUseController(true);
        }
        if (this.A1) {
            if (this.f1 != null) {
                this.f1.Q(true);
            }
        }
        this.Z4(false);
        this.C1 = 0L;
        this.D1 = 0L;
        this.X4();
        return;
    }

    private void G3(DialogInterface p0, int p1) {
        this.L2(false, true);
        return;
    }

    private void G4() {
        FragmentManager var1 = this.getSupportFragmentManager();
        boolean var2 = var1.M();
        if (var2) {
            return;
        }
        if (this.f1 != null) {
            boolean var3 = this.f1.m();
            if (var3) {
                this.b3 = true;
                this.f1.f();
            } else {
                this.b3 = false;
            }
        }
        h1 var4 = h1.l3();
        FragmentManager var5 = this.getSupportFragmentManager();
        v.e0(var5, var4, "settings", true);
        return;
    }

    public static boolean H0(VideoPlayerActivity p0) {
        return p0.n1;
    }

    public static void H1(VideoPlayerActivity p0, String p1) {
        p0.y4(p1);
        return;
    }

    private void H2() {
        if (this.f1 == null) {
        } else {
            this.B1 = true;
            boolean var1 = this.X.I();
            this.z1 = var1;
            if (!var1) {
                this.X.setUseController(false);
                this.X.setControllerAutoShow(false);
            }
            boolean var2 = this.f1.m();
            this.A1 = var2;
            if (var2) {
                this.f1.Q(false);
            }
        }
        return;
    }

    private void H3(DialogInterface p0) {
        this.L2(false, true);
        return;
    }

    private void H4() {
        this.I2();
        if (r4 == 0) {
            long var1 = SystemClock.elapsedRealtime();
            this.A2 = var1;
        }
        return;
    }

    public static void I(VideoPlayerActivity p0, DialogInterface p1, int p2) {
        p0.F3(p1, p2);
        return;
    }

    public static boolean[] I0(VideoPlayerActivity p0) {
        return p0.o1;
    }

    public static boolean I1(VideoPlayerActivity p0, boolean p1) {
        p0.s1 = p1;
        return p1;
    }

    private void I2() {
        String var1 = this.T2();
        boolean var2 = TextUtils.equals(var1, this.y2);
        if (var2) {
            return;
        }
        this.I4();
        this.D2();
        this.y2 = var1;
        this.z2 = 0L;
        this.B2 = false;
        this.D2 = null;
        this.E2 = false;
        return;
    }

    private void I3(DialogInterface p0) {
        if (this.H2 == p0) {
            this.H2 = null;
        }
        return;
    }

    private void I4() {
        if (r4 != 0) {
            long var1 = SystemClock.elapsedRealtime();
            long var2 = Math.max(0L, r7, (var1 - this.A2), r5);
            this.z2 = (var2 + this.z2);
            this.A2 = -9223372036854775807L;
        }
        return;
    }

    public static void J(VideoPlayerActivity p0, DialogInterface p1) {
        p0.I3(p1);
        return;
    }

    public static Uri J0(VideoPlayerActivity p0, Uri p1) {
        Uri var1 = p0.N2(p1);
        return var1;
    }

    public static void J1(VideoPlayerActivity p0) {
        p0.f5();
        return;
    }

    private View J2() {
        this.R0.setTouchscreenBlocksFocus(false);
        View var1 = this.R0.getChildAt(0);
        if ((var1 instanceof AppCompatImageButton)) {
            CharSequence var2 = this.R0.getNavigationContentDescription();
            if (var2 != null) {
                CharSequence var3 = this.R0.getNavigationContentDescription();
                CharSequence var4 = var1.getContentDescription();
                boolean var5 = var3.equals(var4);
                if (var5) {
                    var1.setId(16908332);
                    return var1;
                }
            }
            b.e("not work anymore");
            return var1;
        }
        b.e("not work anymore");
        return var1;
    }

    private static void J3(DialogInterface p0) {
        if (p0 != null) {
            boolean var1 = p0.isShowing();
            if (var1) {
                Button var2 = p0.i(-1);
                boolean var3 = var2.requestFocus();
            }
        }
        return;
    }

    public static v K0(VideoPlayerActivity p0, Uri p1, Uri p2, String p3) {
        v var1 = p0.n2(p1, p2, p3);
        return var1;
    }

    public static void K1(VideoPlayerActivity p0) {
        p0.T4();
        return;
    }

    private void K2() {
        this.U2.removeCallbacks(this.d3);
        this.X.setUseController(false);
        this.finish();
        return;
    }

    private void K3(boolean p0) {
        boolean var1 = t.t0();
        if (var1) {
            if (p0) {
                this.setRequestedOrientation(14);
                return;
            }
            this.setRequestedOrientation(-1);
            return;
        }
        if (p0) {
            int var2 = u.l(this);
            this.setRequestedOrientation(var2);
            return;
        }
        this.setRequestedOrientation(-1);
        return;
    }

    private void K4() {
        boolean var1 = this.X.I();
        if (var1) {
            this.X.G();
            return;
        }
        this.X.X();
        this.s2();
        return;
    }

    public static void L(DialogInterface p0) {
        VideoPlayerActivity.J3(p0);
        return;
    }

    public static Uri L0(VideoPlayerActivity p0) {
        Uri var1 = p0.U2();
        return var1;
    }

    public static int L1(VideoPlayerActivity p0) {
        return p0.x1;
    }

    private void L2(boolean p0, boolean p1) {
        boolean var1 = this.y3();
        if (!var1) {
        } else {
            if (p1) {
                if (this.y2 != null) {
                    this.e4();
                }
            }
            if (p0) {
                if (this.f1 != null) {
                    if (this.D2 != null) {
                        long var2 = this.D2.d();
                        this.f1.s(var2, r1);
                    }
                }
            }
            this.D2 = null;
            if (this.f1 != null) {
                this.f1.Q(this.F2);
            }
        }
        return;
    }

    private void L3(boolean p0) {
        this.K2 = p0;
        if (p0) {
            this.X.setControllerShowTimeoutMs(3000);
        } else {
            this.n4();
        }
        this.K3(this.K2);
        this.X4();
        this.a5();
        this.U4();
        return;
    }

    private void L4() {
        this.m4((this.w1 ^ this.w1));
        return;
    }

    public static void M(VideoPlayerActivity p0, DialogInterface p1) {
        p0.H3(p1);
        return;
    }

    public static boolean M0(VideoPlayerActivity p0) {
        return p0.S2;
    }

    public static int M1(VideoPlayerActivity p0, int p1) {
        p0.x1 = p1;
        return p1;
    }

    private String M2(String p0, List p1) {
        boolean var1 = h1.C(p0);
        if (!var1) {
            b var2 = l.d("Invalid media path 3");
            StringBuilder var3 = new StringBuilder("path:");
            var3.append(p0);
            String var4 = var3.toString();
            b var5 = var2.g(var4);
            var5.h();
            return null;
        }
        if (p1 == null) {
            return null;
        }
        String var6 = h1.l(p0);
        String[] var7 = d0.q();
        if (0 < var7.length) {
            String var8 = ax.c4.d.s(var6, ".", var7[0]);
            Iterator var9 = p1.iterator();
            boolean var10 = var9.hasNext();
            if (var10) {
                Object var11 = var9.next();
                String var12 = var11.v();
                boolean var13 = var8.equals(var12);
                if (!var13) { continue; }
                String var14 = var11.s();
                return var14;
            }
            continue;
        }
        return null;
    }

    private void M3() {
        this.Q1 = false;
        this.N0.setVisibility(4);
        this.s4(this.y1, false);
        return;
    }

    private void M4() {
        if (this.f1 == null) {
        } else {
            boolean var1 = this.f1.u();
            this.f1.Q((r1 ^ var1));
            if (!var1) {
                this.X.G();
            }
        }
        return;
    }

    public static void N(VideoPlayerActivity p0, DialogInterface p1, int p2) {
        p0.G3(p1, p2);
        return;
    }

    public static void N0(VideoPlayerActivity p0) {
        p0.K2();
        return;
    }

    public static void N1(VideoPlayerActivity p0) {
        p0.R3();
        return;
    }

    private Uri N2(Uri p0) {
        String var1 = p0.toString();
        String var2 = p0.getScheme();
        boolean var3 = "file".equals(var2);
        if (var3) {
            String var4 = p0.getPath();
            Uri var5 = this.P2(var4);
            return var5;
        }
        boolean var6 = var1.startsWith("content://media");
        if (var6) {
            String var7 = t0.a(this, p0);
            if (var7 != null) {
                Uri var8 = this.P2(var7);
                return var8;
            }
            return null;
        }
        String var9 = p0.getScheme();
        boolean var10 = "content".equals(var9);
        if (var10) {
            Uri var11 = this.O2(this, p0);
            StringBuilder var12 = new StringBuilder("subtitle uri : ");
            var12.append(var11);
            String var13 = var12.toString();
            VideoPlayerActivity.l3.fine(var13);
            return var11;
        }
        boolean var14 = b.o(this, p0);
        if (var14) {
            String var15 = p0.getPath();
            k var16 = b.C(var15);
            String var17 = p0.getPath();
            String var18 = h1.s(var17);
            k var19 = b.C(var18);
            if (var19 != null) {
                if (var16 != null) {
                    o0 var20 = var19.e();
                    k var21 = z.e(var20);
                    boolean var22 = var21.a();
                    if (var22) {
                        b var23 = b.k();
                        String var24 = var19.toString();
                        List var25 = var23.h(var24);
                        if (var25 != null) {
                            String var26 = var16.f();
                            String var27 = this.M2(var26, var25);
                            if (var27 != null) {
                                Uri$Builder var28 = p0.buildUpon();
                                String var29 = h1.R(var18, var27);
                                Uri$Builder var30 = var28.path(var29);
                                Uri var31 = var28.build();
                                StringBuilder var32 = new StringBuilder("subtitle uri : ");
                                var32.append(var31);
                                String var33 = var32.toString();
                                VideoPlayerActivity.l3.fine(var33);
                            }
                        }
                    }
                }
            }
        }
        StringBuilder var34 = new StringBuilder("media uri : ");
        var34.append(p0);
        String var35 = var34.toString();
        VideoPlayerActivity.l3.fine(var35);
        return var31;
    }

    private void N3() {
        this.i3(1073741824);
        return;
    }

    private void N4() {
        if (this.f1 == null) {
            return;
        }
        int var1 = this.f1.p();
        int var2 = b0.a(var1, 3);
        this.f1.k(var2);
        this.b5();
        return;
    }

    public static Logger O0() {
        return VideoPlayerActivity.l3;
    }

    public static void O1(VideoPlayerActivity p0) {
        p0.n4();
        return;
    }

    private Uri O2(Context p0, Uri p1) {
        String var1 = p1.getPath();
        boolean var2 = h1.C(var1);
        if (!var2) {
            b var3 = l.d("Invalid media path 2");
            StringBuilder var4 = new StringBuilder("path:");
            var4.append(var1);
            String var5 = var4.toString();
            b var6 = var3.g(var5);
            var6.h();
            return null;
        }
        String var7 = h1.l(var1);
        ContentResolver var8 = p0.getContentResolver();
        String[] var9 = d0.q();
        if (0 < var9.length) {
            String var10 = ax.c4.d.s(var7, ".", var9[0]);
            Uri$Builder var11 = p1.buildUpon();
            Uri$Builder var12 = var11.path(var10);
            Uri var13 = var12.build();
            ParcelFileDescriptor var14 = var8.openFileDescriptor(var13, "r");
            var14.close();
            return var13;
            continue;
        }
        return null;
    }

    private void O3() {
        this.i3(1056964608);
        return;
    }

    private void O4() {
        int var1 = this.X.getResizeMode();
        if (var1 != 0) {
            if (var1 != 3) {
                if (var1 != 4) {
                    b.f();
                } else {
                }
            }
        }
        this.X.setResizeMode(3);
        this.A0.setImageDrawable(this.a2);
        this.A0.setContentDescription(this.k2);
        boolean var2 = this.J0.removeCallbacks(this.f3);
        this.J0.setText(this.k2);
        boolean var3 = this.J0.postDelayed(this.f3, 1000L, this.X);
        return;
    }

    public static boolean P(VideoPlayerActivity p0) {
        return p0.Y;
    }

    public static void P0(VideoPlayerActivity p0) {
        p0.i4();
        return;
    }

    public static void P1(VideoPlayerActivity p0) {
        p0.b5();
        return;
    }

    private Uri P2(String p0) {
        boolean var1 = h1.C(p0);
        if (!var1) {
            b var2 = l.d("Invalid media path 1");
            StringBuilder var3 = new StringBuilder("path:");
            var3.append(p0);
            String var4 = var3.toString();
            b var5 = var2.g(var4);
            var5.h();
            return null;
        }
        String var6 = h1.l(p0);
        String[] var7 = d0.q();
        if (0 < var7.length) {
            String var8 = ax.c4.d.s(var6, ".", var7[0]);
            File var9 = new File(var8);
            boolean var10 = var9.exists();
            if (var10) {
                Uri var11 = Uri.fromFile(var9);
                return var11;
            }
            continue;
        }
        return null;
    }

    private void P3() {
        boolean var1 = n.i(this);
        if (!var1) {
            this.w2();
            return;
        }
        boolean var2 = this.y3();
        if (var2) {
            if (this.f1 == null) {
            } else {
                long var3 = this.f1.getDuration();
                if (r5 != 0) {
                    if (r5 <= 0) {
                    } else {
                        long var4 = this.D2.d();
                        if (r7 < 0) {
                            this.e4();
                            this.L2(false, false);
                            return;
                        }
                        if (r9 < 0) {
                            if (30000L > 0) {
                            } else {
                                if (this.H2 != null) { break; }
                                boolean var5 = this.isFinishing();
                                if (!var5) { break; }
                                d$a var6 = h.a(this);
                                d$a var7 = var6.k(2131952571);
                                String var8 = v.n(var4, r3);
                                new Object[1][0] = var8;
                                String var9 = this.getString(2131952570, new Object[1]);
                                d$a var10 = var7.e(var9);
                                e var11 = new e(this);
                                d$a var12 = var10.setPositiveButton(17039379, var11);
                                f var13 = new f(this);
                                d$a var14 = var12.setNegativeButton(17039369, var13);
                                g var15 = new g(this);
                                d$a var16 = var14.h(var15);
                                androidx.appcompat.app.d var17 = var16.create();
                                this.H2 = var17;
                                var17.setCanceledOnTouchOutside(false);
                                h var18 = new h(this);
                                this.H2.setOnDismissListener(var18);
                                Object var19 = new Object();
                                this.H2.setOnShowListener(var19);
                                this.H2.show();
                                return;
                            }
                        }
                        this.L2(false, false);
                        return;
                    }
                }
                this.L2(false, false);
            }
        }
        return;
    }

    private void P4() {
        this.m1 = (this.m1 ^ this.m1);
        int var1 = this.R2();
        if (this.m1) {
            int var2 = this.l1.size();
            if (0 >= var2) { break; }
            Object var3 = this.l1.get(0);
            int var4 = var3.intValue();
            if (var1 == var4) {
                this.o4(0);
            }
            continue;
        }
        Object var5 = this.l1.get(var1);
        int var6 = var5.intValue();
        this.o4(var6);
        n.m(this, this.m1);
        this.c5();
        return;
    }

    public static boolean Q(VideoPlayerActivity p0, boolean p1) {
        p0.Y = p1;
        return p1;
    }

    public static void Q0(VideoPlayerActivity p0) {
        p0.y2();
        return;
    }

    public static void Q1(VideoPlayerActivity p0) {
        p0.H2();
        return;
    }

    private String Q2() {
        if (this.h1 == null) {
            b.f();
            return null;
        }
        int var1 = this.R2();
        int var2 = this.V2(var1);
        if (var2 >= 0) {
            if (var2 >= this.h1.length) {
            } else {
                return this.h1[var2];
            }
        }
        b.e("what case is this");
        return null;
    }

    private void Q3() {
        if (this.f1 == null) {
        } else {
            int var1 = this.R2();
            int var2 = this.X2();
            if (var1 < (var2 + var2)) {
                this.V3();
            }
        }
        return;
    }

    private void Q4() {
        if (this.u1 == 1) {
            VideoPlayerActivity.n3 = true;
            if (this.t1) {
                VideoPlayerActivity.m3 = true;
                this.X2.l();
                return;
            }
            VideoPlayerActivity.m3 = false;
            this.X2.k();
            return;
        }
        this.X2.o(this.E0, this.j3);
        return;
    }

    public static Runnable R(VideoPlayerActivity p0) {
        return p0.Z;
    }

    public static boolean R0(VideoPlayerActivity p0) {
        boolean var1 = p0.t3();
        return var1;
    }

    public static void R1(VideoPlayerActivity p0, long p1, boolean p2, boolean p3) {
        p0.F2(p1, r2, p2, p3);
        return;
    }

    private int R2() {
        if (this.r1 < 0) {
            b.f();
            return 0;
        }
        int var1 = this.X2();
        if (this.r1 >= var1) {
            b.f();
            int var2 = this.X2();
            return (var2 + var2);
        }
        return this.r1;
    }

    private void R3() {
        if (this.f1 == null) {
            return;
        }
        int var1 = this.R2();
        int var2 = this.X2();
        if (var1 < (var2 + var2)) {
            this.V3();
            return;
        }
        this.T3();
        return;
    }

    private void R4() {
        boolean var1 = this.n0.n0();
        if (!var1) {
            this.b3();
            return;
        }
        boolean var2 = this.s3();
        if (var2) {
            this.x4();
            return;
        }
        if (this.K2) {
            this.b3();
            return;
        }
        this.x4();
        return;
    }

    public static void S0(VideoPlayerActivity p0, boolean p1) {
        p0.A4(p1);
        return;
    }

    public static long S1(VideoPlayerActivity p0, long p1) {
        p0.D1 = p1;
        return p1;
    }

    private Uri S2() {
        if (this.i1 == null) {
            b.f();
            return null;
        }
        int var1 = this.R2();
        int var2 = this.V2(var1);
        if (var2 >= 0) {
            if (var2 >= this.i1.length) {
            } else {
                return this.i1[var2];
            }
        }
        b.e("what case is this");
        return null;
    }

    private boolean S3(float p0, float p1, float p2) {
        boolean var1 = this.A3();
        if (!var1) {
            this.v2();
            return false;
        }
        c0 var2 = this.f1.K();
        float var3 = this.O0.getTranslationX();
        float var4 = this.O0.getTranslationY();
        int var5 = var2.a();
        int var6 = this.X.getHeight();
        if ((var5 * p0) <= var6) {
        } else {
            float var7 = this.O0.getTranslationY();
            float var8 = this.o2((var5 * p0), var6, var7, p2);
            if (var4 != 0) {
                this.O0.setTranslationY(var8);
            } else {
            }
        }
        int var9 = var2.b();
        int var10 = this.X.getWidth();
        if (p0 <= var10) {
        } else {
            float var11 = this.O0.getTranslationX();
            float var12 = this.o2(p0, var10, var11, p1);
            if (p1 != 0) {
                this.O0.setTranslationX(var12);
            } else {
                if (0 == 0) { break; }
            }
        }
        return true;
        return false;
    }

    private void S4() {
        if (this.f1 == null) {
            return;
        }
        boolean var1 = this.j3();
        if (var1) {
            long var2 = System.currentTimeMillis();
            if (var1 > 0) {
                this.T1 = false;
            }
        }
        boolean var3 = this.x3();
        if (var3) {
            boolean var4 = this.f1.u();
            if (!var4) { break; }
            int var5 = this.f1.j();
            if (var5 == 4) {
            } else {
                boolean var6 = this.f1.u();
            }
        }
        if ((1 ^ var6) != 0) {
            boolean var7 = this.j3();
            if (!var7) {
                boolean var8 = this.q3();
                if (!var8) {
                    boolean var9 = this.k3();
                    if (var9) {
                        boolean var10 = this.w3();
                        if (var10) {
                        } else {
                            this.S0.setVisibility(0);
                            boolean var11 = this.Z2();
                            if (var11) {
                                boolean var12 = this.l3();
                                if (!var12) { break; }
                            }
                            this.f4();
                            boolean var13 = this.B3();
                            if (var13) {
                                if (r6 != 0) { break; }
                                long var14 = System.currentTimeMillis();
                                this.V1 = var14;
                                if (!this.X0) { break; }
                                View var15 = this.W0.findViewById(2131362519);
                                if (var15 == null) { break; }
                                Resources var16 = this.getResources();
                                DisplayMetrics var17 = var16.getDisplayMetrics();
                                int var18 = v.f(this, var17.heightPixels);
                                if (var18 > 360) { break; }
                                if ((150 - (360 - var18)) >= 60) { break; }
                                ViewGroup$LayoutParams var19 = var15.getLayoutParams();
                                int var20 = v.e(this, 60);
                                var19.height = var20;
                                var15.setLayoutParams(var19);
                                this.V0.setVisibility(8);
                                this.U0.setVisibility(0);
                                return;
                            }
                            this.V0.setVisibility(0);
                            this.U0.setVisibility(8);
                            return;
                        }
                    }
                }
            }
        }
        this.S0.setVisibility(8);
        return;
    }

    public static boolean T(VideoPlayerActivity p0) {
        boolean var1 = p0.s3();
        return var1;
    }

    public static void T0(VideoPlayerActivity p0) {
        p0.z4();
        return;
    }

    public static TextView T1(VideoPlayerActivity p0) {
        return p0.J0;
    }

    private String T2() {
        String var1 = this.Q2();
        if (var1 != null) {
            String var2 = ax.p7.m.i(var1);
            return var2;
        }
        Uri var3 = this.S2();
        if (var3 == null) {
            return null;
        }
        String var4 = var3.toString();
        return var4;
    }

    private void T3() {
        boolean var1 = this.E3();
        if (var1) {
            this.l5();
        }
        this.i4();
        this.o4(0);
        int var2 = this.R2();
        this.U3(var2, true);
        return;
    }

    private void T4() {
        if (this.v1 > 1) {
            this.D0.setVisibility(0);
            return;
        }
        this.D0.setVisibility(8);
        return;
    }

    public static void U(VideoPlayerActivity p0) {
        p0.k5();
        return;
    }

    public static void U0(VideoPlayerActivity p0) {
        p0.P3();
        return;
    }

    public static boolean U1(VideoPlayerActivity p0) {
        boolean var1 = p0.r3();
        return var1;
    }

    private Uri U2() {
        if (this.j1 == null) {
            b.f();
            return null;
        }
        int var1 = this.R2();
        int var2 = this.V2(var1);
        return this.j1[var2];
    }

    private void U3(int p0, boolean p1) {
        if (p0 >= 0) {
            int var1 = this.X2();
            if (p0 >= var1) {
            } else {
                if (this.f1 == null) {
                    return;
                }
                this.X3(p1);
                this.r2();
                VideoPlayerActivity$u var2 = new VideoPlayerActivity$u(this, p0, p1);
                this.a3 = var2;
                o var3 = var2.i(new Void[0]);
                return;
            }
        }
        b.f();
        return;
    }

    private void U4() {
        return;
    }

    public static int V(VideoPlayerActivity p0) {
        return p0.F1;
    }

    public static boolean V0(VideoPlayerActivity p0) {
        boolean var1 = p0.C3();
        return var1;
    }

    public static void V1(VideoPlayerActivity p0, float p1, float p2, float p3, float p4, float p5) {
        p0.m5(p1, p2, p3, p4, p5);
        return;
    }

    private int V2(int p0) {
        if (this.m1) {
            Object var1 = this.l1.get(p0);
            int var2 = var1.intValue();
        }
        return var2;
    }

    private void V3() {
        int var1 = this.R2();
        int var2 = this.X2();
        if (var1 >= var2) {
            b.e("bad index");
            return;
        }
        boolean var3 = this.E3();
        if (var3) {
            this.l5();
        }
        this.i4();
        int var4 = this.R2();
        this.o4((var4 + 1));
        int var5 = this.R2();
        this.U3(var5, true);
        return;
    }

    private void V4() {
        return;
    }

    public static Runnable W(VideoPlayerActivity p0, Runnable p1) {
        p0.Z = p1;
        return p1;
    }

    public static int W0(VideoPlayerActivity p0) {
        return p0.R2;
    }

    public static boolean W1(VideoPlayerActivity p0, boolean p1) {
        p0.I1 = p1;
        return p1;
    }

    private String W2(x p0, String p1) {
        if (p0 == null) {
            return null;
        }
        int var1 = p0.size();
        if (0 < var1) {
            Object var2 = p0.get(0);
            if (0 < var2.a) {
                s var3 = var2.b(0);
                if (var3 != null) {
                    if (var3.o != null) {
                        boolean var4 = var3.o.startsWith(p1);
                        if (var4) {
                            return var3.o;
                        }
                    }
                }
                continue;
            }
            continue;
        }
        return null;
    }

    private void W3() {
        int var1 = this.R2();
        if (var1 <= 0) {
            return;
        }
        boolean var2 = this.E3();
        if (var2) {
            this.l5();
        }
        this.i4();
        int var3 = this.R2();
        this.o4((var3 - 1));
        int var4 = this.R2();
        this.U3(var4, true);
        return;
    }

    private void W4() {
        return;
    }

    public static void X(VideoPlayerActivity p0, int p1) {
        p0.k4(p1);
        return;
    }

    public static Handler X0(VideoPlayerActivity p0) {
        return p0.U2;
    }

    public static void X1(VideoPlayerActivity p0) {
        p0.n5();
        return;
    }

    private int X2() {
        if (this.j1 == null) {
            return 0;
        }
        return this.j1.length;
    }

    private void X3(boolean p0) {
        this.I2();
        boolean var1 = n.i(this);
        if (!var1) {
            this.w2();
            this.E2 = true;
            return;
        }
        this.G2 = false;
        if (!p0) {
            if (!this.G2) { break; }
        }
        if (!this.E2) {
            boolean var2 = this.C3();
            if (var2) {
            } else {
                this.E2 = true;
                if (this.y2 == null) {
                } else {
                    m$a var3 = this.C2.d(this.y2);
                    this.D2 = var3;
                    if (var3 != null) {
                    } else {
                    }
                    this.B2 = false;
                    if (var3 != null) {
                        if (!this.G2) {
                            boolean var4 = this.f1.u();
                            this.F2 = var4;
                        }
                        this.f1.Q(false);
                        return;
                    }
                    if (this.G2) {
                        this.f1.Q(this.F2);
                    }
                }
            }
        }
        return;
    }

    private void X4() {
        boolean var1 = this.s3();
        if (var1) {
            this.p0.setVisibility(8);
            this.q0.setVisibility(8);
            this.r0.setVisibility(0);
            this.s0.setVisibility(0);
            this.y0.setVisibility(8);
            this.A0.setVisibility(8);
            this.u0.setVisibility(8);
            this.v0.setVisibility(8);
            this.o0.setVisibility(8);
            this.C0.setVisibility(8);
            this.B0.setVisibility(8);
        } else {
            if (this.K2) {
                this.p0.setVisibility(0);
                this.q0.setVisibility(8);
                this.r0.setVisibility(8);
                this.s0.setVisibility(8);
                this.o0.setVisibility(8);
            } else {
                if (this.w1) {
                    this.p0.setVisibility(8);
                    this.q0.setVisibility(0);
                    this.r0.setVisibility(0);
                    this.s0.setVisibility(0);
                    this.y0.setVisibility(0);
                    this.A0.setVisibility(0);
                    this.u0.setVisibility(8);
                    this.v0.setVisibility(8);
                    this.o0.setVisibility(0);
                    this.C0.setVisibility(0);
                    this.C0.setImageResource(2131231122);
                    String var2 = this.getString(2131952259);
                    this.C0.setContentDescription(var2);
                    this.B0.setVisibility(0);
                } else {
                    this.p0.setVisibility(8);
                    this.q0.setVisibility(8);
                    this.r0.setVisibility(0);
                    this.s0.setVisibility(0);
                    this.y0.setVisibility(0);
                    this.A0.setVisibility(0);
                    this.u0.setVisibility(8);
                    this.v0.setVisibility(8);
                    this.o0.setVisibility(0);
                    this.C0.setVisibility(0);
                    this.C0.setImageResource(2131231146);
                    String var3 = this.getString(2131952274);
                    this.C0.setContentDescription(var3);
                    this.B0.setVisibility(0);
                }
            }
        }
        this.R4();
        return;
    }

    public static void Y(VideoPlayerActivity p0, int p1) {
        p0.j4(p1);
        return;
    }

    public static boolean Y0(VideoPlayerActivity p0) {
        return p0.N2;
    }

    public static void Y1(VideoPlayerActivity p0) {
        p0.q2();
        return;
    }

    private void Y3() {
        if (this.f1 == null) {
        } else {
            int var1 = this.f1.j();
            long var2 = this.f1.q0();
            int var3 = this.R2();
            if (var3 == 0) { break; }
            if (var1 != 4) {
                if (var1 > 0) {
                } else {
                    int var4 = this.R2();
                    if (var4 > 0) {
                        this.W3();
                    }
                    return;
                }
            }
        }
        this.f1.s(0L, r2);
        return;
    }

    private void Y4() {
        int var1 = this.X2();
        if (var1 > 0) {
        } else {
        }
        int var2 = this.R2();
        if (var2 < (var1 - 1)) {
        }
        this.l4(false, this.x0);
        this.l4(true, this.w0);
        return;
    }

    public static void Z(VideoPlayerActivity p0) {
        p0.N3();
        return;
    }

    public static boolean Z0(VideoPlayerActivity p0, boolean p1) {
        p0.N2 = p1;
        return p1;
    }

    public static boolean Z1(VideoPlayerActivity p0) {
        return p0.K2;
    }

    private boolean Z2() {
        return this.S1;
    }

    private void Z4(boolean p0) {
        if (this.f1 == null) {
        } else {
            long var1 = this.f1.q0();
            if (!p0) {
                if (r4 < 0) {
                    if (this.E1) {
                    } else {
                        if (p0) { break; }
                        if (p0 <= 0) { break; }
                        if (this.E1) { break; }
                    }
                }
            }
        }
        return;
        if (this.E1) {
            this.f1.e(w.e);
        } else {
            this.f1.e(w.f);
        }
        this.f1.s(this.D1, r1);
        this.f1.e(w.g);
        long var2 = System.currentTimeMillis();
        this.C1 = var2;
        return;
    }

    public static void a0(VideoPlayerActivity p0, boolean p1) {
        p0.m4(p1);
        return;
    }

    public static Uri a1(VideoPlayerActivity p0) {
        return p0.O2;
    }

    public static void a2(VideoPlayerActivity p0, boolean p1) {
        p0.E2(p1);
        return;
    }

    private static boolean a3(Uri[] p0) {
        if (0 < p0.length) {
            String var1 = p0[0].getScheme();
            boolean var2 = e0.Q(var1);
            if (var2) {
                String var3 = p0[0].getHost();
                if (var3 == null) {
                    return true;
                }
                String var4 = p0[0].getHost();
                boolean var5 = var4.startsWith(".");
                if (var5) {
                    return true;
                }
            }
            continue;
        }
        return false;
    }

    private void a4() {
        return;
    }

    private void a5() {
        boolean var1 = this.n0.n0();
        if (!var1) {
            this.q4(true);
        } else {
            boolean var2 = this.s3();
            if (var2) {
                this.q4(false);
            } else {
                if (this.K2) {
                    this.q4(true);
                } else {
                    this.q4(false);
                }
            }
        }
        this.R4();
        return;
    }

    public static void b0(VideoPlayerActivity p0) {
        p0.N4();
        return;
    }

    public static Uri b1(VideoPlayerActivity p0, Uri p1) {
        p0.O2 = p1;
        return p1;
    }

    public static void b2(VideoPlayerActivity p0) {
        p0.M4();
        return;
    }

    private void b3() {
        a var1 = this.getSupportActionBar();
        if (var1 == null) {
            return;
        }
        var1.h();
        return;
    }

    private void b4() {
        if (this.g1 != null) {
            this.g1.c();
            this.g1 = null;
        }
        return;
    }

    private void b5() {
        if (this.f1 == null) {
            this.t0.setImageDrawable(this.c2);
            this.t0.setContentDescription(this.m2);
            return;
        }
        int var1 = this.f1.p();
        if (var1 != 0) {
            if (var1 != 1) {
                if (var1 != 2) {
                    return;
                }
                this.t0.setImageDrawable(this.e2);
                this.t0.setContentDescription(this.o2);
                return;
            }
            this.t0.setImageDrawable(this.d2);
            this.t0.setContentDescription(this.n2);
            return;
        }
        this.t0.setImageDrawable(this.c2);
        this.t0.setContentDescription(this.m2);
        return;
    }

    public static void c0(VideoPlayerActivity p0) {
        p0.Q3();
        return;
    }

    public static void c1(VideoPlayerActivity p0) {
        p0.g5();
        return;
    }

    public static void c2(VideoPlayerActivity p0) {
        p0.K4();
        return;
    }

    private void c3() {
        a var1 = this.getSupportActionBar();
        if (var1 != null) {
            var1.B("");
            var1.r(true);
        }
        return;
    }

    private void c4() {
        this.r2();
        if (this.f1 != null) {
            this.I4();
            this.h5();
            this.d5();
            this.f1.c();
            this.f1 = null;
            this.W1 = null;
        }
        boolean var1 = t.g1();
        if (var1) {
            this.b4();
        }
        return;
    }

    private void c5() {
        if (this.m1) {
            this.G0.setImageDrawable(this.i2);
            this.G0.setContentDescription(this.r2);
            return;
        }
        this.G0.setImageDrawable(this.h2);
        this.G0.setContentDescription(this.s2);
        return;
    }

    public static void d0(VideoPlayerActivity p0) {
        p0.Y3();
        return;
    }

    public static void d1(VideoPlayerActivity p0) {
        p0.S4();
        return;
    }

    public static boolean d2(VideoPlayerActivity p0) {
        boolean var1 = p0.z3();
        return var1;
    }

    private void d3() {
        boolean var1 = n.q(this);
        if (var1) {
            boolean var2 = a.r(this);
            if (var2) {
                boolean var3 = a.m(this);
            } else {
            }
        }
        if (0 == 0) {
            boolean var4 = a.n(this);
        }
        return;
    }

    private void d5() {
        if (this.f1 != null) {
            boolean var1 = this.f1.u();
            this.v2 = var1;
            int var2 = this.f1.M();
            this.w2 = var2;
            long var3 = this.f1.S();
            long var4 = Math.max(0L, r3, var3, r1);
            this.x2 = var4;
        }
        return;
    }

    public static void e0(VideoPlayerActivity p0) {
        p0.O4();
        return;
    }

    public static boolean e1(VideoPlayerActivity p0) {
        boolean var1 = p0.u3();
        return var1;
    }

    public static boolean e2(VideoPlayerActivity p0, float p1, float p2, float p3) {
        boolean var1 = p0.S3(p1, p2, p3);
        return var1;
    }

    private void e3() {
        boolean var1 = n.a(this);
        this.w1 = var1;
        this.X4();
        int var2 = n.d(this);
        this.t4(var2);
        if (0 != 0) {
            this.s4(this.y1, true);
            int var3 = d.d(this.y1);
            this.H0.setSelection(var3);
        }
        this.e5();
        return;
    }

    private void e4() {
        if (this.y2 == null) {
            return;
        }
        this.C2.k(this.y2);
        this.B2 = false;
        return;
    }

    public static PlayerView f0(VideoPlayerActivity p0) {
        return p0.X;
    }

    public static long f1(VideoPlayerActivity p0, long p1) {
        p0.P2 = p1;
        return p1;
    }

    public static int f2(VideoPlayerActivity p0) {
        return p0.G1;
    }

    private void f3() {
        Resources var1 = this.getResources();
        Drawable var2 = a.c(this, 2131231225);
        this.Z1 = var2;
        Drawable var3 = a.c(this, 2131231227);
        this.a2 = var3;
        Drawable var4 = a.c(this, 2131231226);
        this.b2 = var4;
        Drawable var5 = a.c(this, 2131231254);
        this.f2 = var5;
        Drawable var6 = a.c(this, 2131231255);
        this.g2 = var6;
        Drawable var7 = a.c(this, 2131231026);
        this.c2 = var7;
        Drawable var8 = a.c(this, 2131231027);
        this.d2 = var8;
        Drawable var9 = a.c(this, 2131231025);
        this.e2 = var9;
        Drawable var10 = a.c(this, 2131231031);
        this.i2 = var10;
        Drawable var11 = a.c(this, 2131231030);
        this.h2 = var11;
        String var12 = var1.getString(2131952580);
        this.j2 = var12;
        String var13 = var1.getString(2131952582);
        this.k2 = var13;
        String var14 = var1.getString(2131952581);
        this.l2 = var14;
        String var15 = var1.getString(2131951994);
        this.m2 = var15;
        String var16 = var1.getString(2131951995);
        this.n2 = var16;
        String var17 = var1.getString(2131951993);
        this.o2 = var17;
        String var18 = var1.getString(2131951980);
        this.p2 = var18;
        String var19 = var1.getString(2131951979);
        this.q2 = var19;
        String var20 = var1.getString(2131952001);
        this.r2 = var20;
        String var21 = var1.getString(2131952000);
        this.s2 = var21;
        int var22 = var1.getInteger(2131427337);
        this.t2 = (var22 / 1120403456);
        int var23 = var1.getInteger(2131427336);
        this.u2 = (var23 / 1120403456);
        return;
    }

    private void f4() {
        if (this.Y0) {
            this.u2();
        }
        this.S1 = true;
        boolean var1 = this.k3();
        if (var1) {
            boolean var2 = this.m3();
            if (var2) {
                this.T0.setBackgroundColor(0);
                VideoPlayerActivity$i var3 = new VideoPlayerActivity$i(this);
                View var4 = b.j(this, var3);
                this.W0 = var4;
                return;
            }
            this.T0.setBackgroundColor(-1);
            VideoPlayerActivity$j var5 = new VideoPlayerActivity$j(this);
            b.k(this, var5);
        }
        return;
    }

    private void f5() {
        this.l4(this.s1, this.E0);
        if (this.s1) {
            if (this.t1) {
                this.E0.setImageDrawable(this.g2);
                this.E0.setContentDescription(this.p2);
                this.E0.setVisibility(0);
                SubtitleView var1 = this.X.getSubtitleView();
                var1.setVisibility(0);
                return;
            }
            this.E0.setImageDrawable(this.f2);
            this.E0.setContentDescription(this.q2);
            this.E0.setVisibility(0);
            SubtitleView var2 = this.X.getSubtitleView();
            var2.setVisibility(8);
            return;
        }
        this.E0.setImageDrawable(this.f2);
        this.E0.setContentDescription(this.q2);
        this.E0.setVisibility(8);
        SubtitleView var3 = this.X.getSubtitleView();
        var3.setVisibility(8);
        return;
    }

    public static void g0(VideoPlayerActivity p0) {
        p0.Q4();
        return;
    }

    public static b g1(VideoPlayerActivity p0) {
        return p0.b1;
    }

    public static View g2(VideoPlayerActivity p0) {
        return p0.q;
    }

    private void g3() {
        if (this.j1 != null) {
        } else {
            Intent var1 = this.getIntent();
            String var2 = var1.getAction();
            this.p1 = -1;
            this.q1 = -1;
            boolean var3 = "android.intent.action.VIEW".equals(var2);
            if (!var3) { break; }
            Uri var4 = var1.getData();
            if (var4 == null) { break; }
            e var5 = e.b();
            ArrayList var6 = var5.c();
            if (var6 != null) {
                int var7 = var6.size();
                this.i1 = new Uri[var7];
                int var8 = var6.size();
                this.j1 = new Uri[var8];
                int var9 = var6.size();
                this.h1 = new String[var9];
                int var10 = var6.size();
                this.k1 = new Uri[var10];
                ArrayList var11 = new ArrayList();
                this.l1 = var11;
                int var12 = var6.size();
                if (0 < var12) {
                    Integer var13 = Integer.valueOf(0);
                    boolean var14 = this.l1.add(var13);
                    continue;
                }
                Collections.shuffle(this.l1);
                int var15 = var6.size();
                if (0 < var15) {
                    Object var16 = var6.get(0);
                    this.i1[0] = var16.b;
                    Uri var17 = this.z2(var16.b);
                    this.j1[0] = var17;
                    this.h1[0] = var16.a;
                    if (var16.c != null) {
                        Uri var18 = this.z2(var16.c);
                        this.k1[0] = var18;
                    }
                    continue;
                }
                if (0 >= this.i1.length) { break; }
                Object var19 = this.l1.get(0);
                int var20 = var19.intValue();
                if (this.i1[0] != null) {
                    Uri var21 = var1.getData();
                    boolean var22 = this.i1[0].equals(var21);
                    if (var22) {
                        this.p1 = 0;
                    }
                }
                if (this.i1[var20] != null) {
                    Uri var23 = var1.getData();
                    boolean var24 = this.i1[var20].equals(var23);
                    if (var24) {
                        this.q1 = 0;
                    }
                }
                continue;
            }
            StringBuilder var25 = new StringBuilder("Video play : ");
            Uri var26 = var1.getData();
            var25.append(var26);
            String var27 = var25.toString();
            VideoPlayerActivity.l3.fine(var27);
            Uri var28 = var1.getData();
            new Uri[1][0] = var28;
            this.i1 = new Uri[1];
            Uri var29 = var1.getData();
            Uri var30 = this.z2(var29);
            new Uri[1][0] = var30;
            this.j1 = new Uri[1];
            String var31 = var1.getStringExtra("single_location_uri_string");
            this.h1 = var31;
            ArrayList var32 = new ArrayList();
            this.l1 = var32;
            Integer var33 = Integer.valueOf(0);
            boolean var34 = var32.add(var33);
            this.k1 = new Uri[1];
            boolean var35 = var1.getBooleanExtra("detect_subtitle", true);
            this.n1 = var35;
            if (var35) {
                this.o1 = new boolean[this.j1.length];
            }
            if (this.m1) {
                if (this.q1 == -1) {
                    this.o4(0);
                } else {
                    this.o4(this.q1);
                    if (this.p1 == -1) {
                        this.o4(0);
                    } else {
                        this.o4(this.p1);
                    }
                }
            }
            this.Q2 = false;
            if (0 < this.j1.length) {
                boolean var36 = b.o(this, this.j1[0]);
                if (var36) {
                    this.Q2 = true;
                    this.L2 = true;
                    String var37 = this.j1[0].getPath();
                    k var38 = b.C(var37);
                    if (var38 == null) { break; }
                    o0 var39 = var38.e();
                    this.M2 = var39;
                } else {
                    String var40 = this.j1[0].getScheme();
                    boolean var41 = e0.Q(var40);
                    if (var41) {
                        this.Q2 = true;
                    }
                }
                continue;
            }
            if (this.L2) {
                if (this.M2 != null) {
                    b var42 = b.i(this);
                    var42.p(true, this.M2);
                }
            }
            if (0 < this.j1.length) {
                v var43 = v.b(this.j1[0]);
                new v[this.j1.length][0] = var43;
                continue;
            }
            boolean var44 = VideoPlayerActivity.a3(this.j1);
            if (var44) { break; }
            boolean var45 = l0.m(new v[this.j1.length]);
            if (!var45) {
            } else {
                boolean var46 = t.y0();
                if (var46) {
                    boolean var47 = ax.q7.m.c();
                    if (var47) {
                        return;
                    }
                }
                boolean var48 = l0.Z0(this, this.j1);
                return;
            }
        }
        this.E4(2131951934);
        return;
        this.E4(2131951934);
        this.finish();
        return;
    }

    private void g5() {
        Uri var1 = this.S2();
        if (var1 == null) {
            this.w4("");
            return;
        }
        String var2 = var1.getScheme();
        boolean var3 = "file".equals(var2);
        if (!var3) {
            String var4 = var1.getScheme();
            boolean var5 = e0.Q(var4);
            if (!var5) {
                boolean var6 = MyFileProvider.D(var1);
                if (var6) {
                } else {
                    String var7 = var1.getScheme();
                    boolean var8 = "content".equals(var7);
                    if (var8) {
                        b1 var9 = e0.B(this, var1);
                        this.w4(var9.a);
                    }
                    return;
                }
            }
        }
        String var10 = var1.getPath();
        if (var10 != null) {
            String var11 = var1.getPath();
            String var12 = h1.h(var11);
            this.w4(var12);
            return;
        }
        this.w4("");
        return;
    }

    public static void h0(VideoPlayerActivity p0) {
        p0.t2();
        return;
    }

    public static void h1(VideoPlayerActivity p0) {
        p0.C2();
        return;
    }

    public static int h2(VideoPlayerActivity p0) {
        return p0.V2;
    }

    private void h3() {
        boolean var1 = n.f(this);
        this.u4(var1);
        this.g3();
        if (this.j1 != null) {
            if (this.f1 == null) {
                this.d3();
                boolean var2 = ax.s6.m.f();
                if (var2) {
                    b.H0(2);
                }
                a$b var3 = new a$b();
                j var4 = new j(this);
                ax.s2.d var5 = var4.p(1);
                boolean var6 = n.j(this);
                if (var6) {
                    String var7 = n.g(this);
                    boolean var8 = TextUtils.isEmpty(var7);
                    if (!var8) {
                        boolean var9 = "default".equals(var7);
                        if (!var9) { break; }
                    }
                } else {
                }
                this.a1 = "";
                VideoPlayerActivity$t var10 = new VideoPlayerActivity$t(this, var3, "");
                this.W1 = var10;
                var10.m(this.X1);
                this.Y1 = null;
                if (this.Q2) {
                    j$b var11 = new j$b();
                    j$b var12 = var11.b(50000, 50000, 2000, 6000);
                    j var13 = var12.a();
                } else {
                    j var14 = new j();
                }
                ExoPlayer$b var15 = new ExoPlayer$b(this, var4);
                ExoPlayer$b var16 = var15.t(this.W1);
                ExoPlayer$b var17 = var15.p(var14);
                ExoPlayer$b var18 = var15.r(10000L, var14);
                ExoPlayer$b var19 = var15.s(10000L, var14);
                ExoPlayer var20 = var15.h();
                this.f1 = var20;
                var20.e(w.g);
                VideoPlayerActivity$w var21 = new VideoPlayerActivity$w(this, null);
                this.f1.i0(var21);
                this.f1.Q(this.v2);
                a var22 = new a(this.W1);
                this.f1.a(var22);
                if (this.Q2) {
                    this.f1.b(2);
                } else {
                    this.f1.b(1);
                }
                this.X.setPlayer(this.f1);
                this.X.G();
                this.a5();
                VideoPlayerActivity$r var23 = new VideoPlayerActivity$r(this);
                a var24 = new a(this, 1069547520, var23);
                ScaleGestureDetector var25 = new ScaleGestureDetector(this, this.g3);
                GestureDetector var26 = new GestureDetector(this, this.h3);
                VideoPlayerActivity$s var27 = new VideoPlayerActivity$s(this, var25, var26, var24);
                this.X.setOnTouchListener(var27);
            }
        }
        if (this.f1 != null) {
            if (this.w2 != -1) {
            } else {
            }
            if (0 != 0) {
                this.f1.r(this.w2, this.x2, var27);
            }
            this.e3();
            this.V4();
            this.Y4();
            int var28 = this.R2();
            this.U3(var28, (1 ^ 0));
        }
        return;
    }

    private void h4() {
        if (this.k3 == null) {
            VideoPlayerActivity$x var1 = new VideoPlayerActivity$x(this, this.U2);
            this.k3 = var1;
        }
        var1.d();
        return;
    }

    private void h5() {
        if (this.W1 != null) {
            j$e var1 = this.W1.K();
            this.X1 = var1;
        }
        return;
    }

    public static void i0(VideoPlayerActivity p0) {
        p0.h4();
        return;
    }

    public static void i1(VideoPlayerActivity p0) {
        p0.X4();
        return;
    }

    public static int i2(VideoPlayerActivity p0) {
        return p0.W2;
    }

    private void i3(float p0) {
        if (this.f1 != null) {
            boolean var1 = this.f1.m();
            if (var1) {
                this.Q1 = true;
                this.N0.setVisibility(0);
                c0 var2 = this.f1.K();
                if (1056964608 == 0) {
                    this.N0.setText("0.5X▶▶");
                } else {
                    if (1073741824 == 0) {
                        this.N0.setText("2X▶▶");
                    } else {
                        b.f();
                        StringBuilder var3 = new StringBuilder();
                        var3.append(p0);
                        var3.append("X▶▶");
                        String var4 = var3.toString();
                        this.N0.setText(var4);
                    }
                }
                int var5 = var2.a();
                if (var5 != -1) {
                    int var6 = this.X.getHeight();
                    if (var6 != 0) {
                        int var7 = this.X.getHeight();
                        int var8 = var2.a();
                        if (var7 > var8) {
                            int var9 = v.e(this, 10);
                            int var10 = this.X.getHeight();
                            int var11 = var2.a();
                            int var12 = this.N0.getHeight();
                            if (((((var10 - var11) / (var10 - var11)) - var12) - var9) >= 0) { break; }
                        }
                    }
                }
                if (0 == 0) {
                    a var13 = this.getSupportActionBar();
                    if (var13 != null) {
                        boolean var14 = var13.j();
                        if (var14) {
                            int var15 = var13.f();
                        } else {
                        }
                    }
                    if (0 > 0) {
                        int var16 = v.e(this, 25);
                    } else {
                        int var17 = v.e(this, 5);
                        continue;
                    }
                }
                ViewGroup$LayoutParams var18 = this.N0.getLayoutParams();
                var18.setMargins(0, 0, 0, 0);
                this.N0.setLayoutParams(var18);
                this.s4(p0, false);
            }
        }
        return;
    }

    private void i4() {
        this.I4();
        boolean var1 = n.i(this);
        if (var1) {
            boolean var2 = this.y3();
            if (var2) {
            } else {
                if (this.f1 != null) {
                    if (this.y2 == null) {
                    } else {
                        long var3 = this.f1.getDuration();
                        if (r2 != 0) {
                            if (r2 <= 0) {
                            } else {
                                if (r4 >= 0) { break; }
                                this.e4();
                                return;
                                if (this.B2) { break; }
                                if (r8 >= 0) { break; }
                                long var4 = this.f1.S();
                                long var5 = Math.max(0L, this.y2, var4, r3);
                                if (var4 >= 0) { break; }
                                this.e4();
                                return;
                                this.C2.j(this.y2, var5, r5, var3, r7);
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    private void i5(Intent p0) {
        this.U2.removeCallbacks(this.d3);
        int var1 = p0.getIntExtra("slide_interval", -1);
        this.R2 = var1;
        boolean var2 = p0.getBooleanExtra("finish_after_play", false);
        this.T2 = var2;
        this.S2 = false;
        return;
    }

    public static void j0(VideoPlayerActivity p0) {
        p0.L4();
        return;
    }

    public static void j1(VideoPlayerActivity p0) {
        p0.V4();
        return;
    }

    public static void j2(VideoPlayerActivity p0) {
        p0.l2();
        return;
    }

    private boolean j3() {
        return this.T1;
    }

    private void j4(int p0) {
        if (((this.P1 * 1132396544) + ((p0 * p0) / (p0 * p0))) > 255) {
        } else {
            if (((this.P1 * 1132396544) + ((p0 * p0) / (p0 * p0))) < 0) {
            } else {
            }
        }
        Window var1 = this.getWindow();
        WindowManager$LayoutParams var2 = var1.getAttributes();
        var2.screenBrightness = (((this.P1 * 1132396544) + ((p0 * p0) / (p0 * p0))) / 1132396544);
        Window var3 = this.getWindow();
        var3.setAttributes(var2);
        this.M0.setProgress(((this.P1 * 1132396544) + ((p0 * p0) / (p0 * p0))));
        return;
    }

    private void j5() {
        this.L1 = false;
        this.K0.setVisibility(8);
        return;
    }

    public static void k0(VideoPlayerActivity p0) {
        p0.P4();
        return;
    }

    public static void k1(VideoPlayerActivity p0) {
        p0.Y4();
        return;
    }

    private void k2() {
        this.O1 = false;
        this.K0.setVisibility(8);
        return;
    }

    private boolean k3() {
        if (this.R1 != 0) {
            return true;
        }
        return false;
    }

    private void k4(int p0) {
        if (this.K1 == null) {
            Object var1 = this.getSystemService("audio");
            this.K1 = var1;
            if (var1 == null) {
                return;
            }
        }
        if ((this.N1 + ((p0 * this.M1) / (p0 * this.M1))) > this.M1) {
        } else {
            if ((this.N1 + ((p0 * this.M1) / (p0 * this.M1))) < 0) {
            } else {
            }
        }
        this.K1.setStreamVolume(3, (this.N1 + ((p0 * this.M1) / (p0 * this.M1))), 0);
        this.M0.setProgress((this.N1 + ((p0 * this.M1) / (p0 * this.M1))));
        return;
        ax.l6.d.d("video set volume exception", var2);
        return;
    }

    private void k5() {
        if (this.K1 == null) {
            Object var1 = this.getSystemService("audio");
            this.K1 = var1;
            if (var1 == null) {
                return;
            }
        }
        int var2 = this.K1.getStreamMaxVolume(3);
        this.M1 = var2;
        int var3 = this.K1.getStreamVolume(3);
        this.N1 = var3;
        this.L1 = true;
        this.K0.setVisibility(0);
        this.L0.setImageResource(2131231215);
        Drawable var4 = i.b(this, 2131231577);
        this.M0.setProgressDrawable(var4);
        this.M0.setMax(this.M1);
        return;
    }

    public static boolean l0() {
        return VideoPlayerActivity.n3;
    }

    public static void l1(VideoPlayerActivity p0) {
        p0.W4();
        return;
    }

    private void l2() {
        Window var1 = this.getWindow();
        WindowManager$LayoutParams var2 = var1.getAttributes();
        if (0 >= 0) {
            if (1065353216 <= 0) {
                this.P1 = var2.screenBrightness;
            } else {
                this.P1 = 1056964608;
            }
        }
        this.M0.setMax(255);
        this.O1 = true;
        this.K0.setVisibility(0);
        Drawable var3 = i.b(this, 2131231578);
        this.M0.setProgressDrawable(var3);
        this.L0.setImageResource(2131231214);
        return;
    }

    private boolean l3() {
        if (r4 != 0) {
            long var1 = System.currentTimeMillis();
            if (r4 > 0) {
            } else {
            }
        }
        if (0 != 0) {
            VideoPlayerActivity.l3.fine("ad is expired");
        }
        return false;
    }

    private void l4(boolean p0, View p1) {
        if (p1 == null) {
            return;
        }
        p1.setEnabled(p0);
        if (p0) {
        } else {
        }
        p1.setAlpha(this.u2);
        p1.setVisibility(0);
        return;
    }

    private void l5() {
        this.J1 = false;
        this.H1 = 1065353216;
        this.v2();
        return;
    }

    public static boolean m0(boolean p0) {
        VideoPlayerActivity.n3 = p0;
        return p0;
    }

    public static void m1(VideoPlayerActivity p0) {
        p0.H4();
        return;
    }

    private f$a m2() {
        i$b var1 = new i$b(this);
        String var2 = this.Y2();
        i var3 = var1.a();
        l var4 = new l(this, var2, var3);
        return var4;
    }

    private boolean m3() {
        if (this.R1 != 33) {
            if (this.R1 == 34) {
            } else {
                if (this.R1 != 17) {
                    if (this.R1 == 18) {
                    } else {
                        return false;
                    }
                }
                return true;
            }
        }
        Random var1 = new Random();
        boolean var2 = var1.nextBoolean();
        if (var2) {
            return true;
        }
        return false;
    }

    private void m4(boolean p0) {
        this.w1 = p0;
        n.k(this, p0);
        this.X4();
        this.invalidateOptionsMenu();
        return;
    }

    private void m5(float p0, float p1, float p2, float p3, float p4) {
        boolean var1 = this.A3();
        if (!var1) {
            this.v2();
            return;
        }
        this.H1 = (this.H1 * p0);
        if (r2 < 0) {
            this.H1 = 1065353216;
        } else {
            if (r3 > 0) {
                this.H1 = 1077936128;
            }
        }
        boolean var2 = Float.isNaN(1077936128);
        if (var2) {
            this.H1 = 1065353216;
            this.v2();
            return;
        }
        this.O0.setScaleX(this.H1);
        this.O0.setScaleY(this.H1);
        int var3 = this.X.getWidth();
        int var4 = this.X.getHeight();
        float var5 = this.O0.getTranslationX();
        float var6 = this.O0.getTranslationY();
        float var7 = this.p2(var5, (var3 / 1073741824), p1, p0);
        float var8 = this.p2(var6, (var4 / 1073741824), p2, p0);
        boolean var9 = this.S3(this.H1, (var7 + p3), (var8 + p4));
        return;
    }

    public static boolean n0() {
        return VideoPlayerActivity.m3;
    }

    public static void n1(VideoPlayerActivity p0, boolean p1) {
        p0.r4(p1);
        return;
    }

    private v n2(Uri p0, Uri p1, String p2) {
        v$c var1 = new v$c();
        v$c var2 = var1.f(p0);
        if (p1 == null) {
            v var3 = var1.a();
            return var3;
        }
        String var4 = p1.getPath();
        String var5 = h1.f(var4);
        String var6 = d0.p(var5);
        v$k$a var7 = new v$k$a(p1);
        v$k$a var8 = var7.l(1);
        v$k$a var9 = var7.k(var6);
        v$k var10 = var7.i();
        List var11 = Collections.singletonList(var10);
        v$c var12 = var1.d(var11);
        v var13 = var1.a();
        return var13;
    }

    private static boolean n3(b0 p0) {
        if ((p0 instanceof s)) {
            if (p0.s0 != 0) {
                return false;
            }
            IOException var1 = p0.i();
            if (var1 == null) { break; }
            if ((var1 instanceof b)) {
                return true;
            }
            Throwable var2 = var1.getCause();
            continue;
        }
        if (p0 != null) {
            Throwable var3 = p0.getCause();
            if (var3 != null) {
                if ((var3 instanceof b)) {
                    return true;
                }
                Throwable var4 = var3.getCause();
                continue;
            }
        }
        return false;
    }

    private void n4() {
        int var1 = n.b(this);
        this.X.setControllerShowTimeoutMs((var1 * var1));
        return;
    }

    private void n5() {
        this.J1 = true;
        return;
    }

    public static boolean o0(boolean p0) {
        VideoPlayerActivity.m3 = p0;
        return p0;
    }

    public static int o1(VideoPlayerActivity p0) {
        return p0.J2;
    }

    private float o2(float p0, int p1, float p2, float p3) {
        if ((((p2 - p3) + (p1 / 1073741824)) - (p0 / 1073741824)) > 0) {
            return ((p0 / 1073741824) - (p1 / 1073741824));
        }
        if (p1 < 0) {
            return ((p1 / 1073741824) - (p0 / 1073741824));
        }
        return (p2 - p3);
    }

    private boolean o3() {
        return this.O1;
    }

    private void o4(int p0) {
        this.r1 = p0;
        this.Y4();
        return;
    }

    public static boolean p0(VideoPlayerActivity p0) {
        boolean var1 = p0.E3();
        return var1;
    }

    public static void p1(VideoPlayerActivity p0) {
        p0.s2();
        return;
    }

    private float p2(float p0, float p1, float p2, float p3) {
        return ((p0 - (p2 - ((p2 - (p0 + p1)) * p3))) + p1);
    }

    public static final boolean p3(int p0) {
        if (p0 != 23) {
            if (p0 != 66) {
                if (p0 != 160) {
                    return false;
                }
            }
        }
        return true;
    }

    private void p4() {
        if (this.j1 != null) {
            Uri var1 = this.U2();
            if (var1 != null) {
                Intent var2 = new Intent();
                Uri var3 = this.S2();
                Intent var4 = var2.setData(var3);
                this.setResult(-1, var2);
            }
        }
        return;
    }

    public static void q0(VideoPlayerActivity p0) {
        p0.O3();
        return;
    }

    public static void q1(VideoPlayerActivity p0) {
        p0.I4();
        return;
    }

    private void q2() {
        boolean var1 = this.t3();
        if (var1) {
            this.S2 = true;
            this.U2.removeCallbacks(this.d3);
        }
        return;
    }

    private boolean q3() {
        return this.B1;
    }

    public static float r0(VideoPlayerActivity p0) {
        return p0.H1;
    }

    public static boolean r1(b0 p0) {
        boolean var1 = VideoPlayerActivity.n3(p0);
        return var1;
    }

    private void r2() {
        this.a3 = null;
        this.Z = null;
        if (this.a3 != null) {
            boolean var1 = this.a3.e();
            this.Q0.setVisibility(8);
        }
        return;
    }

    private boolean r3() {
        boolean var1 = this.q3();
        if (!var1) {
            boolean var2 = this.D3();
            if (!var2) {
                boolean var3 = this.o3();
                if (var3) {
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    private void r4(boolean p0) {
        this.q.setKeepScreenOn(p0);
        return;
    }

    public static void s0(VideoPlayerActivity p0) {
        p0.l5();
        return;
    }

    public static void s1(VideoPlayerActivity p0) {
        p0.x2();
        return;
    }

    private void s2() {
        boolean var1 = this.X.getControllerAutoShow();
        if (!var1) {
            boolean var2 = this.q3();
            if (!var2) {
                this.X.setControllerAutoShow(true);
            }
        }
        return;
    }

    private boolean s3() {
        int var1 = this.I0.getVisibility();
        if (var1 == 0) {
            return true;
        }
        return false;
    }

    private void s4(float p0, boolean p1) {
        if (this.f1 == null) {
        } else {
            if (p1) {
                this.y1 = p0;
            }
            c0 var1 = this.f1.g();
            if (var1 == null) { break; }
            c0 var2 = this.f1.g();
            if (var2.a != 0) { break; }
        }
        return;
        if (1065353216 == 0) {
            this.f1.d(c0.d);
            return;
        }
        c0 var3 = new c0(p0);
        this.f1.d(var3);
        return;
    }

    public static boolean t0(VideoPlayerActivity p0) {
        boolean var1 = p0.q3();
        return var1;
    }

    public static void t1(VideoPlayerActivity p0) {
        p0.h3();
        return;
    }

    private void t2() {
        this.X2.n(this.E0);
        return;
    }

    private boolean t3() {
        return this.T2;
    }

    private void t4(int p0) {
        if (this.f1 == null) {
            return;
        }
        this.x1 = p0;
        this.f1.k(p0);
        this.b5();
        return;
    }

    public static void u0(VideoPlayerActivity p0) {
        p0.G2();
        return;
    }

    public static void u1(VideoPlayerActivity p0, boolean p1) {
        p0.L3(p1);
        return;
    }

    private void u2() {
        if (this.W0 != null) {
            b.a(this.W0, this);
        }
        this.W0 = null;
        this.Y0 = false;
        this.S1 = false;
        this.T0.removeAllViews();
        return;
    }

    private boolean u3() {
        Uri var1 = this.U2();
        if (var1 == null) {
            return false;
        }
        Uri var2 = this.U2();
        String var3 = var2.getScheme();
        boolean var4 = "file".equals(var3);
        if (!var4) {
            boolean var5 = "content".equals(var3);
            if (var5) {
            } else {
                return false;
            }
        }
        return true;
    }

    private void u4(boolean p0) {
        this.m1 = p0;
        this.c5();
        return;
    }

    public static boolean v0(VideoPlayerActivity p0) {
        boolean var1 = p0.D3();
        return var1;
    }

    public static g v1(VideoPlayerActivity p0) {
        return p0.X2;
    }

    private void v2() {
        this.O0.setScaleX(1065353216);
        this.O0.setScaleY(1065353216);
        this.O0.setTranslationX(0);
        this.O0.setTranslationY(0);
        return;
    }

    private boolean v3() {
        return this.Q1;
    }

    private void v4(int p0, boolean p1) {
        SubtitleView var1 = this.X.getSubtitleView();
        if (var1 == null) {
            return;
        }
        if (p1) {
        } else {
            continue;
        }
        Object var2 = this.getSystemService("captioning");
        if (var2 != null) {
            boolean var3 = var2.isEnabled();
            if (var3) {
                CaptioningManager$CaptionStyle var4 = var2.getUserStyle();
                a var5 = a.a(var4);
            } else {
                a var6 = new a(-1, 0, 0, 2, -16777216, Typeface.DEFAULT_BOLD);
            }
        }
        var1.setStyle(var6);
        var1.b(2, p0);
        return;
    }

    public static void w0(VideoPlayerActivity p0) {
        p0.j5();
        return;
    }

    public static x w1(VideoPlayerActivity p0) {
        return p0.Y1;
    }

    private void w2() {
        this.G2 = false;
        this.L2(false, false);
        this.D2();
        if (this.G2) {
            if (this.f1 != null) {
                this.f1.Q(this.F2);
            }
        }
        return;
    }

    private boolean w3() {
        boolean var1 = u.u(this);
        return var1;
    }

    private void w4(String p0) {
        a var1 = this.getSupportActionBar();
        if (var1 != null) {
            var1.B(p0);
        }
        return;
    }

    public static boolean x0(VideoPlayerActivity p0) {
        boolean var1 = p0.o3();
        return var1;
    }

    public static x x1(VideoPlayerActivity p0, x p1) {
        p0.Y1 = p1;
        return p1;
    }

    private void x2() {
        this.v2 = true;
        this.w2 = -1;
        this.x2 = -9223372036854775807L;
        return;
    }

    private boolean x3() {
        if (this.R1 != 2) {
            if (this.R1 != 18) {
                if (this.R1 == 34) {
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    private void x4() {
        a var1 = this.getSupportActionBar();
        if (var1 == null) {
            return;
        }
        var1.D();
        return;
    }

    public static void y0(VideoPlayerActivity p0) {
        p0.k2();
        return;
    }

    public static boolean y1(VideoPlayerActivity p0, boolean p1) {
        p0.t1 = p1;
        return p1;
    }

    private void y2() {
        this.T1 = true;
        long var1 = System.currentTimeMillis();
        this.U1 = var1;
        this.u2();
        return;
    }

    private boolean y3() {
        if (this.D2 != null) {
            return true;
        }
        return false;
    }

    private void y4(String p0) {
        String var1 = j.b(this, p0);
        boolean var2 = a.w(this, p0);
        if (var2) {
            Snackbar var3 = v.U(this.q, var1, -2);
            VideoPlayerActivity$a var4 = new VideoPlayerActivity$a(this);
            var3.j(2131951922, var4);
            this.P0 = var3;
        } else {
            Snackbar var5 = v.U(this.q, var1, 0);
        }
        var5.l();
        return;
    }

    public static boolean z0(VideoPlayerActivity p0) {
        boolean var1 = p0.v3();
        return var1;
    }

    public static int z1(VideoPlayerActivity p0, int p1) {
        p0.u1 = p1;
        return p1;
    }

    private Uri z2(Uri p0) {
        boolean var1 = MyFileProvider.C(p0);
        if (var1) {
        } else {
            boolean var2 = MyFileProvider.B(p0);
            if (var2) {
                k var3 = MyFileProvider.e(p0);
                String var4 = var3.f();
                File var5 = new File(var4);
                o0 var6 = var3.e();
                String var7 = h1.w(var6, var4, Boolean.FALSE);
                if (var7 != null) {
                    boolean var8 = h1.I("/Android", var7);
                    if (var8) {
                        t var9 = s.R0(var5);
                        boolean var10 = var9.U0();
                        if (var10) {
                        } else {
                            Uri var11 = Uri.fromFile(var5);
                            return var11;
                            boolean var12 = MyFileProvider.A(p0);
                            if (!var12) { break; }
                        }
                    }
                }
            }
        }
        return p0;
        boolean var13 = MyFileProvider.E(p0);
        return p0;
    }

    private boolean z3() {
        return this.I1;
    }

    private void z4() {
        return;
    }

    public j$e A2() {
        j$f var1 = new j$f(this);
        j$f var2 = var1.c0(this.Z0);
        j$f var3 = var1.a0(this.Z0);
        j$f var4 = var1.f0(true);
        j$e var5 = var1.V();
        return var5;
    }

    public void J4() {
        this.Z3();
        return;
    }

    public void K(int p0) {
        this.a5();
        if (p0 == 8) {
            this.C2();
            this.X2.d();
        }
        if (p0 == 0) {
            if (this.P0 != null) {
                this.P0.b(3);
                this.P0 = null;
            }
        }
        return;
    }

    public String Y2() {
        if (this.I2 == null) {
            String var1 = l0.w0(this, "CxFileExplorer");
            this.I2 = var1;
        }
        return var1;
    }

    public void Z3() {
        if (this.X != null) {
            this.X.R();
        }
        this.c4();
        this.h3();
        return;
    }

    public void d4() {
        int var1 = this.R2();
        this.U3(var1, true);
        return;
    }

    public boolean dispatchKeyEvent(KeyEvent p0) {
        int var1 = p0.getKeyCode();
        int var2 = p0.getAction();
        View var3 = this.getCurrentFocus();
        if (var2 != 0) {
            if (var2 == 1) {
                if (this.Y2 == 0) {
                } else {
                }
            }
        }
        if (var2 == 0) {
            this.Y2 = var1;
        } else {
            if (var2 == 1) {
                this.Y2 = 0;
            }
        }
        if (this.Z2 == var1) {
            if (var2 == 1) {
                this.Z2 = 0;
                return true;
            }
        }
        if (1 != 0) {
            if (var1 == 20) {
                if (var3 == this.X) {
                    boolean var4 = this.n0.n0();
                    if (var4) { break; }
                    this.n0.v0();
                } else {
                    boolean var5 = u.s(this.R0, var3);
                    if (!var5) { break; }
                    if (var2 != 0) { break; }
                    boolean var6 = this.n0.n0();
                    if (var6) {
                        this.K4();
                        if (var1 == 19) {
                            if (var3 == this.X) {
                                boolean var7 = this.n0.n0();
                                if (var7) { break; }
                                View var8 = this.J2();
                                this.n0.v0();
                                boolean var9 = var8.requestFocus();
                            } else {
                                boolean var10 = u.s(this.o0, var3);
                                if (!var10) { break; }
                                if (var2 != 0) { break; }
                                boolean var11 = this.n0.n0();
                                if (!var11) { break; }
                                this.K4();
                                if (var1 != 21) { break; }
                                if (var3 != this.X) { break; }
                                boolean var12 = this.n0.n0();
                                if (var12) { break; }
                                this.E2(false);
                                if (var1 != 22) { break; }
                                if (var3 != this.X) { break; }
                                boolean var13 = this.n0.n0();
                                if (var13) { break; }
                                this.E2(true);
                                boolean var14 = VideoPlayerActivity.p3(var1);
                                if (!var14) { break; }
                                if (var3 != this.X) { break; }
                                this.M4();
                                if (var1 == 85) { break; }
                                if (var1 != 62) { break; }
                                if (var1 != 126) { break; }
                                if (var3 != this.X) { break; }
                                boolean var15 = l0.x1(this.f1);
                                if (!var15) { break; }
                                this.X.setControllerAutoShow(false);
                                this.B4(true);
                                boolean var16 = l0.z0(this.f1);
                                this.X.setControllerAutoShow(true);
                                if (var1 != 127) { break; }
                                if (var3 != this.X) { break; }
                                boolean var17 = l0.x1(this.f1);
                                if (var17) { break; }
                                this.X.setControllerAutoShow(false);
                                this.B4(false);
                                boolean var18 = l0.y0(this.f1);
                                this.X.setControllerAutoShow(true);
                                if (var3 != this.X) { break; }
                                this.X.setControllerAutoShow(false);
                                boolean var19 = l0.x1(this.f1);
                                this.B4(var19);
                                boolean var20 = l0.A0(this.f1);
                                this.X.setControllerAutoShow(true);
                            }
                        }
                    }
                }
            }
            if (var2 == 0) {
                this.Z2 = var1;
            }
            return true;
        }
        boolean var21 = this.X.dispatchKeyEvent(p0);
        if (!var21) {
            boolean var22 = super.dispatchKeyEvent(p0);
            if (var22) {
            } else {
                return false;
            }
        }
        return true;
    }

    public void e5() {
        int var1 = n.h(this);
        this.v4(var1, true);
        return;
    }

    public void finish() {
        boolean var1 = this.C3();
        if (var1) {
            if (this.S2) {
                this.setResult(0);
            } else {
                this.setResult(-1);
                this.p4();
            }
        }
        super.finish();
        boolean var2 = this.t3();
        if (var2) {
            if (!this.S2) {
                boolean var3 = this.C3();
                if (var3) {
                    this.overridePendingTransition(2130772021, 2130772022);
                    return;
                }
                this.overridePendingTransition(2130772002, 2130772003);
            }
        }
        return;
    }

    public void g4() {
        boolean var1 = n.i(this);
        if (var1) {
            return;
        }
        this.w2();
        return;
    }

    public d0 h() {
        return this.f1;
    }

    public androidx.media3.ui.d k() {
        return this.n0;
    }

    public void onConfigurationChanged(Configuration p0) {
        super.onConfigurationChanged(p0);
        this.S4();
        return;
    }

    public void onCreate(Bundle p0) {
        b.f(this, true);
        super.onCreate(p0);
        boolean var1 = t.M0();
        if (!var1) {
            b var2 = c.h();
            b var3 = var2.f();
            b var4 = var3.d("VIDEO PLAYER NOT SUPPORTED");
            var4.h();
            Toast var5 = Toast.makeText(this, 2131951934, 1);
            var5.show();
            this.finish();
            return;
        }
        ax.p7.m var6 = ax.p7.m.e(this);
        this.C2 = var6;
        Intent var7 = this.getIntent();
        this.i5(var7);
        this.overridePendingTransition(17432576, 17432577);
        f$a var8 = this.m2();
        this.d1 = var8;
        w0$b var9 = new w0$b(var8);
        this.e1 = var9;
        this.setContentView(2131558440);
        View var10 = this.findViewById(2131362811);
        this.q = var10;
        View var11 = this.findViewById(2131362109);
        this.c1 = var11;
        View var12 = this.findViewById(2131363058);
        this.R0 = var12;
        this.setSupportActionBar(var12);
        Resources var13 = this.getResources();
        Configuration var14 = var13.getConfiguration();
        if (var14.locale != null) {
            String var15 = var14.locale.toLanguageTag();
            this.Z0 = var15;
        } else {
            Locale var16 = Locale.getDefault();
            String var17 = var16.toLanguageTag();
            this.Z0 = var17;
        }
        g var18 = new g(this, this);
        this.X2 = var18;
        View var19 = this.findViewById(2131362735);
        this.X = var19;
        View var20 = var19.getVideoSurfaceView();
        if ((var20 instanceof SurfaceView)) {
            View var21 = this.X.getVideoSurfaceView();
            SurfaceHolder var22 = var21.getHolder();
            VideoPlayerActivity$k var23 = new VideoPlayerActivity$k(this);
            var22.addCallback(var23);
        }
        this.X.setControllerVisibilityListener(this);
        VideoPlayerActivity$v var24 = new VideoPlayerActivity$v(this, null);
        this.X.setErrorMessageProvider(var24);
        boolean var25 = this.X.requestFocus();
        View var26 = this.findViewById(2131362773);
        this.Q0 = var26;
        View var27 = this.findViewById(2131362224);
        this.O0 = var27;
        View var28 = this.findViewById(2131362225);
        this.n0 = var28;
        this.n4();
        this.X.setControllerAnimationEnabled(false);
        this.n0.setFitsSystemWindows(true);
        View var29 = this.findViewById(2131362174);
        this.J0 = var29;
        View var30 = this.findViewById(2131362172);
        this.K0 = var30;
        View var31 = this.findViewById(2131363107);
        this.L0 = var31;
        View var32 = this.findViewById(2131363106);
        this.M0 = var32;
        View var33 = this.findViewById(2131362031);
        this.N0 = var33;
        View var34 = this.findViewById(2131361994);
        this.o0 = var34;
        View var35 = this.findViewById(2131362073);
        this.p0 = var35;
        View var36 = this.findViewById(2131362074);
        this.q0 = var36;
        View var37 = this.findViewById(2131362075);
        this.r0 = var37;
        View var38 = this.findViewById(2131362077);
        this.s0 = var38;
        View var39 = this.findViewById(2131362090);
        this.v0 = var39;
        var39.setOnClickListener(this.i3);
        View var40 = this.findViewById(2131362092);
        this.u0 = var40;
        var40.setOnClickListener(this.i3);
        View var41 = this.findViewById(2131362095);
        this.t0 = var41;
        var41.setOnClickListener(this.i3);
        View var42 = this.findViewById(2131362093);
        this.w0 = var42;
        var42.setOnClickListener(this.i3);
        View var43 = this.findViewById(2131362094);
        this.x0 = var43;
        var43.setOnClickListener(this.i3);
        View var44 = this.findViewById(2131362091);
        this.y0 = var44;
        var44.setOnClickListener(this.i3);
        View var45 = this.findViewById(2131362102);
        this.z0 = var45;
        var45.setOnClickListener(this.i3);
        View var46 = this.findViewById(2131362097);
        this.B0 = var46;
        var46.setOnClickListener(this.i3);
        View var47 = this.findViewById(2131362096);
        this.A0 = var47;
        var47.setOnClickListener(this.i3);
        View var48 = this.findViewById(2131362101);
        this.C0 = var48;
        var48.setOnClickListener(this.i3);
        View var49 = this.findViewById(2131362099);
        this.H0 = var49;
        var49.setPromptId(2131952523);
        d var50 = new d(this);
        this.H0.setAdapter(var50);
        VideoPlayerActivity$l var51 = new VideoPlayerActivity$l(this, var50);
        this.H0.setOnItemSelectedListener(var51);
        View var52 = this.findViewById(2131362089);
        this.D0 = var52;
        var52.setOnClickListener(this.i3);
        View var53 = this.findViewById(2131362100);
        this.E0 = var53;
        var53.setOnClickListener(this.i3);
        View var54 = this.findViewById(2131362098);
        this.G0 = var54;
        var54.setOnClickListener(this.i3);
        View var55 = this.findViewById(2131362246);
        this.F0 = var55;
        View var56 = this.findViewById(2131362201);
        this.I0 = var56;
        View var57 = this.findViewById(2131361874);
        this.S0 = var57;
        View var58 = this.findViewById(2131361873);
        this.T0 = var58;
        View var59 = this.findViewById(2131361872);
        this.U0 = var59;
        View var60 = this.findViewById(2131361875);
        this.V0 = var60;
        VideoPlayerActivity$m var61 = new VideoPlayerActivity$m(this);
        this.U0.setOnClickListener(var61);
        View var62 = this.X.findViewById(2131362250);
        this.b1 = var62;
        var62.a(this.e3);
        VideoPlayerActivity$n var63 = new VideoPlayerActivity$n(this);
        this.q.setOnSystemUiVisibilityChangeListener(var63);
        int var64 = v.e(this, 30);
        this.F1 = var64;
        int var65 = v.e(this, 35);
        this.G1 = var65;
        int var66 = a.b();
        this.R1 = var66;
        this.f3();
        this.c3();
        if (p0 != null) {
            Bundle var67 = p0.getBundle("track_selector_parameters");
            if (var67 != null) {
                j$e var68 = j$e.Q(var67);
                this.X1 = var68;
            }
            if (this.X1 == null) {
                j$e var69 = this.A2();
                this.X1 = var69;
            }
            boolean var70 = p0.getBoolean("auto_play");
            this.v2 = var70;
            int var71 = p0.getInt("window", -1);
            this.w2 = var71;
            long var72 = p0.getLong("position", -1L, var51);
            this.x2 = var72;
            float var73 = p0.getFloat("speed", 1065353216);
            this.y1 = var73;
            boolean var74 = p0.getBoolean("resume_decision_pending");
            this.G2 = var74;
            boolean var75 = p0.getBoolean("resume_play_when_ready", true);
            this.F2 = var75;
        } else {
            j$e var76 = this.A2();
            this.X1 = var76;
            this.x2();
        }
        OnBackPressedDispatcher var77 = this.getOnBackPressedDispatcher();
        var77.a(this, this.c3);
        int var78 = v.e(this, 40);
        this.V2 = var78;
        int var79 = v.e(this, 52);
        this.W2 = var79;
        FragmentManager var80 = this.getSupportFragmentManager();
        VideoPlayerActivity$o var81 = new VideoPlayerActivity$o(this);
        var80.Z("dialog_dismiss_request", this, var81);
        return;
        b var82 = c.h();
        b var83 = var82.f();
        b var84 = var83.d("VIDEO PLAYER BUILD SOURCE");
        var84.h();
        Toast var85 = Toast.makeText(this, var63, var81);
        var85.show();
        this.finish();
        return;
    }

    public boolean onCreateOptionsMenu(Menu p0) {
        MenuInflater var1 = this.getMenuInflater();
        var1.inflate(2131689514, p0);
        return true;
    }

    public void onDestroy() {
        this.D2();
        this.a4();
        if (this.L2) {
            if (this.M2 != null) {
                b var1 = b.i(this);
                var1.p(false, this.M2);
            }
        }
        if (this.W0 != null) {
            this.u2();
        }
        super.onDestroy();
        return;
    }

    public void onNewIntent(Intent p0) {
        super.onNewIntent(p0);
        this.i4();
        this.c4();
        this.a4();
        this.x2();
        this.j1 = null;
        this.setIntent(p0);
        this.i5(p0);
        return;
    }
}
