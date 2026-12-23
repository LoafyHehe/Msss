// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
import androidx.appcompat.app.d;
import androidx.appcompat.widget.MySpinner;
import androidx.appcompat.widget.Toolbar;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.AspectRatioFrameLayout;
import androidx.media3.ui.PlayerView;
import androidx.media3.ui.b;
import androidx.media3.ui.d;
import ax.c3.m0;
import ax.f3.j;
import ax.i.m;
import ax.j2.b0;
import ax.j2.d0;
import ax.j2.v;
import ax.n.e;
import ax.nf.x;
import ax.p7.m;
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
    private m C2;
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
    private d H2;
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
    m c3;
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
    private d n0;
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
        VideoPlayerActivity.m3 = 0;
        VideoPlayerActivity.n3 = 0;
        return;
    }

    public VideoPlayerActivity() {
        super();
        this.t1 = 0;
        this.y1 = 1065353216;
        this.A2 = -9223372036854775807L;
        this.P2 = 150L;
        Handler var6 = new Handler();
        this.U2 = var6;
        VideoPlayerActivity$p var8 = new VideoPlayerActivity$p(this, 1);
        this.c3 = var8;
        VideoPlayerActivity$b var10 = new VideoPlayerActivity$b(this);
        this.d3 = var10;
        VideoPlayerActivity$c var12 = new VideoPlayerActivity$c(this);
        this.e3 = var12;
        VideoPlayerActivity$d var14 = new VideoPlayerActivity$d(this);
        this.f3 = var14;
        VideoPlayerActivity$e var16 = new VideoPlayerActivity$e(this);
        this.g3 = var16;
        VideoPlayerActivity$f var18 = new VideoPlayerActivity$f(this);
        this.h3 = var18;
        VideoPlayerActivity$g var20 = new VideoPlayerActivity$g(this);
        this.i3 = var20;
        VideoPlayerActivity$h var22 = new VideoPlayerActivity$h(this);
        this.j3 = var22;
        return;
    }

    public static void A0(VideoPlayerActivity p0) {
        p0.M3();
        return;
    }

    public static int A1(VideoPlayerActivity p0) {
        p0.u1 = r1;
        return p0.u1;
    }

    private boolean A3() {
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        c0 var5 = this.f1.K();
        int var6 = var5.a();
        if (var6 == -1) {
            // jump to target [offset 18]
        }
        int var10 = var5.b();
        if (var10 == -1) {
            // jump to target [offset 12]
        }
        int var14 = this.X.getHeight();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void A4(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        this.I0.setVisibility(0);
        this.I0.setVisibility(8);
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 5]
        }
        return "";
        Uri var6 = this.U2();
        String var7 = var6.getPath();
        String var8 = x.h(var7);
        return var8;
    }

    private boolean B3() {
        return this.Y0;
    }

    private void B4(boolean p0) {
        View var1 = this.findViewById(2131362409);
        var1.setVisibility(0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 9]
        }
        var1.setImageResource(2131231129);
        var1.setImageResource(2131231128);
        var1.setVisibility(0);
        AlphaAnimation var9 = new AlphaAnimation(0, 1065353216);
        var9.setDuration(750L, 1065353216);
        DecelerateInterpolator var11 = new DecelerateInterpolator();
        var9.setInterpolator(var11);
        var1.startAnimation(var9);
        VideoPlayerActivity$q var14 = new VideoPlayerActivity$q(this, var1);
        var9.setAnimationListener(var14);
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
        if (this.H0 != null && this.H0 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.H0.c();
        return;
    }

    private boolean C3() {
        if (this.R2 < 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void C4(boolean p0, long p1) {
        boolean var1 = this.J0.removeCallbacks(this.f3);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 24]
        }
        StringBuilder var5 = new StringBuilder("+");
        String var6 = v.n(p1, r5);
        StringBuilder var7 = var5.append(var6);
        String var8 = var5.toString();
        this.J0.setText(var8);
        StringBuilder var10 = new StringBuilder("-");
        String var11 = v.n(var6, r5);
        StringBuilder var12 = var10.append(var11);
        String var13 = var10.toString();
        this.J0.setText(var13);
        boolean var15 = this.J0.postDelayed(this.f3, 1000L, "-");
        return;
    }

    public static int D0(VideoPlayerActivity p0, int p1) {
        int var1 = p0.V2(p1);
        return var1;
    }

    public static int D1(VideoPlayerActivity p0) {
        p0.v1 = r1;
        return p0.v1;
    }

    private void D2() {
        if (this.H2 == null || this.H2 == 0) {
            // jump to target [offset 8]
        }
        this.H2.dismiss();
        this.H2 = 0;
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
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 3]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        boolean var7 = this.f1.Z(11);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        long var11 = this.f1.q0();
        int var12 = n.c(this);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        long var16 = this.f1.getDuration();
        if (r10 >= 0) {
            // jump to target [offset 4]
        }
        if (r10 == null || r10 == 0) {
            // jump to target [offset 7]
        }
        if (-9223372036854775807L <= 0) {
            // jump to target [offset 3]
        }
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.f1.e(w.c);
        this.f1.s(var16, r5);
        this.f1.e(w.g);
        this.C4(p0, var12, r3);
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
        if (p2 == null || p2 == 0) {
            // jump to target [offset 11]
        }
        String var4 = v.n(p0, r4);
        this.J0.setText(var4);
        this.D1 = p0;
        if (this.E1 == p1) {
            // jump to target [offset 4]
        }
        this.E1 = p1;
        long var11 = System.currentTimeMillis();
        if (0 != null && 0 != 0) {
            // jump to target [offset 12]
        }
        if (this.J0 >= 0) {
            // jump to target [offset 3]
        }
        return;
        this.Z4(0);
        return;
    }

    private void F3(DialogInterface p0, int p1) {
        this.L2(1, 0);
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
        this.B1 = 0;
        this.J0.setText("");
        if (this.z1 != null && this.z1 != 0) {
            // jump to target [offset 7]
        }
        this.X.setUseController(1);
        if (this.A1 == null || this.A1 == 0) {
            // jump to target [offset 9]
        }
        if (this.f1 == null || this.f1 == 0) {
            // jump to target [offset 5]
        }
        this.f1.Q(1);
        this.Z4(0);
        this.C1 = 0L;
        this.D1 = 0L;
        this.X4();
        return;
    }

    private void G3(DialogInterface p0, int p1) {
        this.L2(0, 1);
        return;
    }

    private void G4() {
        FragmentManager var1 = this.getSupportFragmentManager();
        boolean var2 = var1.M();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return;
        if (this.f1 == null || this.f1 == 0) {
            // jump to target [offset 16]
        }
        boolean var10 = this.f1.m();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 10]
        }
        this.b3 = 1;
        this.f1.f();
        this.b3 = 0;
        h1 var17 = h1.l3();
        FragmentManager var18 = this.getSupportFragmentManager();
        v.e0(var18, var17, "settings", 1);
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
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 3]
        }
        this.B1 = 1;
        boolean var5 = this.X.I();
        this.z1 = var5;
        if (var5 != null && var5 != 0) {
            // jump to target [offset 12]
        }
        this.X.setUseController(0);
        this.X.setControllerAutoShow(0);
        boolean var12 = this.f1.m();
        this.A1 = var12;
        if (var12 == null || var12 == 0) {
            // jump to target [offset 7]
        }
        this.f1.Q(0);
        return;
    }

    private void H3(DialogInterface p0) {
        this.L2(0, 1);
        return;
    }

    private void H4() {
        this.I2();
        if (r4 != null && r4 != 0) {
            // jump to target [offset 8]
        }
        long var5 = SystemClock.elapsedRealtime();
        this.A2 = var5;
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
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.I4();
        this.D2();
        this.y2 = var1;
        this.z2 = 0L;
        this.B2 = 0;
        this.D2 = 0;
        this.E2 = 0;
        return;
    }

    private void I3(DialogInterface p0) {
        if (this.H2 != p0) {
            // jump to target [offset 5]
        }
        this.H2 = 0;
        return;
    }

    private void I4() {
        if (r4 == null || r4 == 0) {
            // jump to target [offset 22]
        }
        long var4 = SystemClock.elapsedRealtime();
        long var5 = Math.max(0L, r7, var4, r5);
        this.z2 = var5;
        this.A2 = -9223372036854775807L;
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
        this.R0.setTouchscreenBlocksFocus(0);
        View var2 = this.R0.getChildAt(0);
        if ((var2 instanceof AppCompatImageButton) == null || (var2 instanceof AppCompatImageButton) == 0) {
            // jump to target [offset 37]
        }
        CharSequence var6 = this.R0.getNavigationContentDescription();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 25]
        }
        CharSequence var10 = this.R0.getNavigationContentDescription();
        CharSequence var11 = var2.getContentDescription();
        boolean var12 = var10.equals(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 9]
        }
        var2.setId(16908332);
        return var2;
        b.e("not work anymore");
        return var2;
        b.e("not work anymore");
        return var2;
    }

    private static void J3(DialogInterface p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 16]
        }
        boolean var4 = p0.isShowing();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 10]
        }
        Button var8 = p0.i(-1);
        boolean var9 = var8.requestFocus();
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
        this.X.setUseController(0);
        this.finish();
        return;
    }

    private void K3(boolean p0) {
        boolean var1 = t.t0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 8]
        }
        this.setRequestedOrientation(14);
        return;
        this.setRequestedOrientation(-1);
        return;
        if (14 == null || 14 == 0) {
            // jump to target [offset 10]
        }
        int var15 = u.l(this);
        this.setRequestedOrientation(var15);
        return;
        this.setRequestedOrientation(-1);
        return;
    }

    private void K4() {
        boolean var1 = this.X.I();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        this.X.G();
        return;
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 9]
        }
        if (this.y2 == null || this.y2 == 0) {
            // jump to target [offset 5]
        }
        this.e4();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 17]
        }
        if (this.f1 == null || this.f1 == 0) {
            // jump to target [offset 13]
        }
        if (this.D2 == null || this.D2 == 0) {
            // jump to target [offset 9]
        }
        long var21 = this.D2.d();
        this.f1.s(var21, r1);
        this.D2 = 0;
        if (this.f1 == null || this.f1 == 0) {
            // jump to target [offset 7]
        }
        this.f1.Q(this.F2);
        return;
    }

    private void L3(boolean p0) {
        this.K2 = p0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 10]
        }
        this.X.setControllerShowTimeoutMs(3000);
        this.n4();
        this.K3(this.K2);
        this.X4();
        this.a5();
        this.U4();
        return;
    }

    private void L4() {
        this.m4(this.w1);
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 30]
        }
        b var5 = l.d("Invalid media path 3");
        StringBuilder var6 = new StringBuilder("path:");
        StringBuilder var7 = var6.append(p0);
        String var8 = var6.toString();
        b var9 = var5.g(var8);
        var9.h();
        return 0;
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var16 = h1.l(var9);
        String[] var17 = d0.q();
        if (0 >= "path:") {
            // jump to target [offset 44]
        }
        String var21 = d.s(var16, ".", var17[0]);
        Iterator var22 = var5.iterator();
        boolean var23 = var22.hasNext();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 23]
        }
        Object var27 = var22.next();
        String var28 = var27.v();
        boolean var29 = var21.equals(var28);
        if (var29 == null || var29 == 0) {
            // jump to target [offset -20]
        }
        String var33 = var27.s();
        return var33;
        return 0;
    }

    private void M3() {
        this.Q1 = 0;
        this.N0.setVisibility(4);
        this.s4(this.y1, 0);
        return;
    }

    private void M4() {
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 3]
        }
        boolean var4 = this.f1.u();
        this.f1.Q(r1);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 7]
        }
        this.X.G();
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
        if (var3 == null || var3 == 0) {
            // jump to target [offset 11]
        }
        String var7 = p0.getPath();
        Uri var8 = this.P2(var7);
        return var8;
        boolean var10 = var1.startsWith("content://media");
        if (var10 == null || var10 == 0) {
            // jump to target [offset 14]
        }
        String var14 = t0.a(this, var8);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 7]
        }
        Uri var18 = this.P2(var14);
        return var18;
        return 0;
        String var21 = var18.getScheme();
        boolean var22 = "content".equals(var21);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 24]
        }
        Uri var26 = this.O2(this, var18);
        StringBuilder var27 = new StringBuilder("subtitle uri : ");
        StringBuilder var28 = var27.append(var26);
        String var29 = var27.toString();
        VideoPlayerActivity.l3.fine(var29);
        return var26;
        boolean var32 = b.o(this, var26);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 96]
        }
        String var36 = var26.getPath();
        k var37 = b.C(var36);
        String var38 = var26.getPath();
        String var39 = h1.s(var38);
        k var40 = b.C(var39);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 74]
        }
        if (var37 == null || var37 == 0) {
            // jump to target [offset 72]
        }
        o0 var47 = var40.e();
        k var48 = z.e(var47);
        boolean var49 = var48.a();
        if (var49 == null || var49 == 0) {
            // jump to target [offset 58]
        }
        b var53 = b.k();
        String var54 = var40.toString();
        List var55 = var53.h(var54);
        if (var55 == null || var55 == 0) {
            // jump to target [offset 44]
        }
        String var59 = var37.f();
        String var60 = this.M2(var59, var55);
        if (var60 == null || var60 == 0) {
            // jump to target [offset 34]
        }
        Uri$Builder var64 = var26.buildUpon();
        String var65 = h1.R(var39, var60);
        Uri$Builder var66 = var64.path(var65);
        Uri var67 = var64.build();
        StringBuilder var68 = new StringBuilder("subtitle uri : ");
        StringBuilder var69 = var68.append(var67);
        String var70 = var68.toString();
        VideoPlayerActivity.l3.fine(var70);
        StringBuilder var72 = new StringBuilder("media uri : ");
        StringBuilder var73 = var72.append(var26);
        String var74 = var72.toString();
        VideoPlayerActivity.l3.fine(var74);
        return var67;
    }

    private void N3() {
        this.i3(1073741824);
        return;
    }

    private void N4() {
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 3]
        }
        return;
        int var5 = this.f1.p();
        int var6 = b0.a(var5, 3);
        this.f1.k(var6);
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
        if (var2 != null && var2 != 0) {
            // jump to target [offset 30]
        }
        b var6 = l.d("Invalid media path 2");
        StringBuilder var7 = new StringBuilder("path:");
        StringBuilder var8 = var7.append(var1);
        String var9 = var7.toString();
        b var10 = var6.g(var9);
        var10.h();
        return 0;
        String var13 = h1.l(var1);
        ContentResolver var14 = var10.getContentResolver();
        String[] var15 = d0.q();
        if (0 >= r3) {
            // jump to target [offset 35]
        }
        String var19 = d.s(var13, ".", var15[0]);
        Uri$Builder var20 = var9.buildUpon();
        Uri$Builder var21 = var20.path(var19);
        Uri var22 = var21.build();
        ParcelFileDescriptor var23 = var14.openFileDescriptor(var22, "r");
        var23.close();
        return var22;
        return 0;
    }

    private void O3() {
        this.i3(1056964608);
        return;
    }

    private void O4() {
        int var1 = this.X.getResizeMode();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 28]
        }
        if (var1 == 3) {
            // jump to target [offset 18]
        }
        if (var1 == 4) {
            // jump to target [offset 10]
        }
        b.f();
        this.X.setResizeMode(4);
        this.A0.setImageDrawable(this.a2);
        this.A0.setContentDescription(this.k2);
        boolean var15 = this.J0.removeCallbacks(this.f3);
        this.J0.setText(this.k2);
        boolean var17 = this.J0.postDelayed(this.f3, 1000L, this.X);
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 30]
        }
        b var5 = l.d("Invalid media path 1");
        StringBuilder var6 = new StringBuilder("path:");
        StringBuilder var7 = var6.append(p0);
        String var8 = var6.toString();
        b var9 = var5.g(var8);
        var9.h();
        return 0;
        String var12 = h1.l(var9);
        String[] var13 = d0.q();
        if (0 >= var6) {
            // jump to target [offset 29]
        }
        String var17 = d.s(var12, ".", var13[0]);
        File var18 = new File(var17);
        boolean var19 = var18.exists();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 7]
        }
        Uri var23 = Uri.fromFile(var18);
        return var23;
        return 0;
    }

    private void P3() {
        boolean var1 = n.i(this);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 6]
        }
        this.w2();
        return;
        boolean var7 = this.y3();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 187]
        }
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 4]
        }
        long var14 = this.f1.getDuration();
        if (r5 == null || r5 == 0) {
            // jump to target [offset 164]
        }
        if (r5 > 0) {
            // jump to target [offset 4]
        }
        long var21 = this.D2.d();
        if (r7 >= 0) {
            // jump to target [offset 9]
        }
        this.e4();
        this.L2(0, 0);
        return;
        if (r9 >= 0) {
            // jump to target [offset 120]
        }
        if (30000L <= 0) {
            // jump to target [offset 3]
        }
        if (this.H2 != null && this.H2 != 0) {
            // jump to target [offset 115]
        }
        boolean var37 = this.isFinishing();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 3]
        }
        d$a var41 = h.a(this);
        d$a var42 = var41.k(2131952571);
        String var43 = v.n(var21, r3);
        new Object[1][0] = var43;
        String var45 = this.getString(2131952570, new Object[1]);
        d$a var46 = var42.e(var45);
        e var47 = new e(this);
        d$a var48 = var46.setPositiveButton(17039379, var47);
        f var49 = new f(this);
        d$a var50 = var48.setNegativeButton(17039369, var49);
        g var51 = new g(this);
        d$a var52 = var50.h(var51);
        d var53 = var52.create();
        this.H2 = var53;
        var53.setCanceledOnTouchOutside(0);
        h var56 = new h(this);
        this.H2.setOnDismissListener(var56);
        Object var58 = new Object();
        this.H2.setOnShowListener(var58);
        this.H2.show();
        return;
        this.L2(0, 0);
        return;
        this.L2(0, 0);
        return;
    }

    private void P4() {
        this.m1 = this.m1;
        int var2 = this.R2();
        if (this.m1 == null || this.m1 == 0) {
            // jump to target [offset 31]
        }
        int var6 = this.l1.size();
        if (0 >= var6) {
            // jump to target [offset 37]
        }
        Object var10 = this.l1.get(0);
        int var11 = var10.intValue();
        if (var2 != var11) {
            // jump to target [offset 5]
        }
        this.o4(0);
        Object var16 = this.l1.get(var2);
        int var17 = var16.intValue();
        this.o4(var17);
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
        if (this.h1 != null && this.h1 != 0) {
            // jump to target [offset 6]
        }
        b.f();
        return 0;
        int var6 = this.R2();
        int var7 = this.V2(var6);
        if (var7 < 0) {
            // jump to target [offset 11]
        }
        if (var7 < r3) {
            // jump to target [offset 3]
        }
        return this.h1[var7];
        b.e("what case is this");
        return 0;
    }

    private void Q3() {
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 3]
        }
        int var4 = this.R2();
        int var5 = this.X2();
        if (var4 >= var5) {
            // jump to target [offset 5]
        }
        this.V3();
        return;
    }

    private void Q4() {
        if (this.u1 != 1) {
            // jump to target [offset 25]
        }
        VideoPlayerActivity.n3 = 1;
        if (this.t1 == null || this.t1 == 0) {
            // jump to target [offset 10]
        }
        VideoPlayerActivity.m3 = 1;
        this.X2.l();
        return;
        VideoPlayerActivity.m3 = 0;
        this.X2.k();
        return;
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
        if (this.r1 >= 0) {
            // jump to target [offset 7]
        }
        b.f();
        return 0;
        int var6 = this.X2();
        if (0 < var6) {
            // jump to target [offset 12]
        }
        b.f();
        int var11 = this.X2();
        return var11;
        return this.r1;
    }

    private void R3() {
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 3]
        }
        return;
        int var5 = this.R2();
        int var6 = this.X2();
        if (var5 >= var6) {
            // jump to target [offset 6]
        }
        this.V3();
        return;
        this.T3();
        return;
    }

    private void R4() {
        boolean var1 = this.n0.n0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 6]
        }
        this.b3();
        return;
        boolean var7 = this.s3();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 6]
        }
        this.x4();
        return;
        if (this.K2 == null || this.K2 == 0) {
            // jump to target [offset 6]
        }
        this.b3();
        return;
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
        if (this.i1 != null && this.i1 != 0) {
            // jump to target [offset 6]
        }
        b.f();
        return 0;
        int var6 = this.R2();
        int var7 = this.V2(var6);
        if (var7 < 0) {
            // jump to target [offset 11]
        }
        if (var7 < r3) {
            // jump to target [offset 3]
        }
        return this.i1[var7];
        b.e("what case is this");
        return 0;
    }

    private boolean S3(float p0, float p1, float p2) {
        boolean var1 = this.A3();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 6]
        }
        this.v2();
        return 0;
        c0 var7 = this.f1.K();
        float var8 = this.O0.getTranslationX();
        float var9 = this.O0.getTranslationY();
        int var10 = var7.a();
        int var11 = this.X.getHeight();
        if (var10 > var11) {
            // jump to target [offset 3]
        }
        float var15 = this.O0.getTranslationY();
        float var16 = this.o2(var10, var11, var15, p2);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 9]
        }
        this.O0.setTranslationY(var16);
        int var21 = var7.b();
        int var22 = this.X.getWidth();
        if (p0 > var22) {
            // jump to target [offset 3]
        }
        float var26 = this.O0.getTranslationX();
        float var27 = this.o2(p0, var22, var26, p1);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 8]
        }
        this.O0.setTranslationX(var27);
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private void S4() {
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 3]
        }
        return;
        boolean var5 = this.j3();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 17]
        }
        long var9 = System.currentTimeMillis();
        if (var5 <= 0) {
            // jump to target [offset 4]
        }
        this.T1 = 0;
        boolean var14 = this.x3();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 20]
        }
        boolean var18 = this.f1.u();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 19]
        }
        int var22 = this.f1.j();
        if (var22 != 4) {
            // jump to target [offset 3]
        }
        boolean var26 = 4.u();
        if (0 == null || 0 == 0) {
            // jump to target [offset 146]
        }
        boolean var30 = this.j3();
        if (var30 != null && var30 != 0) {
            // jump to target [offset 140]
        }
        boolean var34 = this.q3();
        if (var34 != null && var34 != 0) {
            // jump to target [offset 134]
        }
        boolean var38 = this.k3();
        if (var38 == null || var38 == 0) {
            // jump to target [offset 128]
        }
        boolean var42 = this.w3();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 4]
        }
        this.S0.setVisibility(0);
        boolean var47 = this.Z2();
        if (var47 == null || var47 == 0) {
            // jump to target [offset 8]
        }
        boolean var51 = this.l3();
        if (var51 == null || var51 == 0) {
            // jump to target [offset 5]
        }
        this.f4();
        boolean var56 = this.B3();
        if (var56 == null || var56 == 0) {
            // jump to target [offset 83]
        }
        if (r6 != null && r6 != 0) {
            // jump to target [offset 8]
        }
        long var63 = System.currentTimeMillis();
        this.V1 = var63;
        if (this.X0 == null || this.X0 == 0) {
            // jump to target [offset 54]
        }
        View var68 = this.W0.findViewById(2131362519);
        if (var68 == null || var68 == 0) {
            // jump to target [offset 43]
        }
        Resources var72 = this.getResources();
        DisplayMetrics var73 = var72.getDisplayMetrics();
        int var74 = v.f(this, var73.heightPixels);
        if (var74 > 360) {
            // jump to target [offset 10]
        }
        if (150 >= 60) {
            // jump to target [offset 4]
        }
        ViewGroup$LayoutParams var81 = var68.getLayoutParams();
        int var82 = v.e(this, 60);
        var81.height = var82;
        var68.setLayoutParams(var81);
        this.V0.setVisibility(8);
        this.U0.setVisibility(0);
        return;
        this.V0.setVisibility(0);
        this.U0.setVisibility(this.U0);
        return;
        this.S0.setVisibility(this.U0);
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
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        String var5 = m.i(var1);
        return var5;
        Uri var7 = this.S2();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var12 = 0.toString();
        return var12;
    }

    private void T3() {
        boolean var1 = this.E3();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        this.l5();
        this.i4();
        this.o4(0);
        int var8 = this.R2();
        this.U3(var8, 1);
        return;
    }

    private void T4() {
        if (this.v1 <= 1) {
            // jump to target [offset 7]
        }
        this.D0.setVisibility(0);
        return;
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
        if (this.j1 != null && this.j1 != 0) {
            // jump to target [offset 7]
        }
        b.f();
        return 0;
        int var6 = this.R2();
        int var7 = this.V2(var6);
        return this.j1[var7];
    }

    private void U3(int p0, boolean p1) {
        if (p0 < 0) {
            // jump to target [offset 34]
        }
        int var4 = this.X2();
        if (p0 < var4) {
            // jump to target [offset 3]
        }
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.X3(p1);
        this.r2();
        VideoPlayerActivity$u var14 = new VideoPlayerActivity$u(this, p0, p1);
        this.a3 = var14;
        o var16 = var14.i(new Void[0]);
        return;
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
        if (this.m1 == null || this.m1 == 0) {
            // jump to target [offset 14]
        }
        Object var4 = this.l1.get(p0);
        int var5 = var4.intValue();
        return var5;
    }

    private void V3() {
        int var1 = this.R2();
        int var2 = this.X2();
        if (var1 < var2) {
            // jump to target [offset 8]
        }
        b.e("bad index");
        return;
        boolean var8 = this.E3();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 5]
        }
        this.l5();
        this.i4();
        int var14 = this.R2();
        this.o4(var14);
        int var16 = this.R2();
        this.U3(var16, 1);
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
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var5 = p0.size();
        if (0 >= var5) {
            // jump to target [offset 38]
        }
        Object var9 = p0.get(0);
        if (0 >= var9.a) {
            // jump to target [offset 24]
        }
        s var13 = var9.b(0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 15]
        }
        if (var13.o == null || var13.o == 0) {
            // jump to target [offset 11]
        }
        boolean var20 = var13.o.startsWith(p1);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 5]
        }
        return var13.o;
        return 0;
    }

    private void W3() {
        int var1 = this.R2();
        if (var1 > 0) {
            // jump to target [offset 3]
        }
        return;
        boolean var6 = this.E3();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        this.l5();
        this.i4();
        int var12 = this.R2();
        this.o4(var12);
        int var14 = this.R2();
        this.U3(var14, 1);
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
        if (this.j1 != null && this.j1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        return 0;
    }

    private void X3(boolean p0) {
        this.I2();
        boolean var2 = n.i(this);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 8]
        }
        this.w2();
        this.E2 = 1;
        return;
        this.G2 = 0;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        if (this.G2 == null || this.G2 == 0) {
            // jump to target [offset 61]
        }
        if (this.E2 != null && this.E2 != 0) {
            // jump to target [offset 57]
        }
        boolean var19 = this.C3();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        this.E2 = 1;
        if (this.y2 != null && this.y2 != 0) {
            // jump to target [offset 3]
        }
        m$a var27 = this.C2.d(this.y2);
        this.D2 = var27;
        if (var27 == null || var27 == 0) {
            // jump to target [offset 3]
        }
        this.B2 = 0;
        if (var27 == null || var27 == 0) {
            // jump to target [offset 18]
        }
        if (this.G2 != null && this.G2 != 0) {
            // jump to target [offset 10]
        }
        boolean var39 = this.f1.u();
        this.F2 = var39;
        this.f1.Q(0);
        return;
        if (this.G2 == null || this.G2 == 0) {
            // jump to target [offset 9]
        }
        this.f1.Q(this.F2);
        return;
    }

    private void X4() {
        boolean var1 = this.s3();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 59]
        }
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
        if (this.K2 == null || this.K2 == 0) {
            // jump to target [offset 29]
        }
        this.p0.setVisibility(0);
        this.q0.setVisibility(8);
        this.r0.setVisibility(8);
        this.s0.setVisibility(8);
        this.o0.setVisibility(8);
        if (this.w1 == null || this.w1 == 0) {
            // jump to target [offset 76]
        }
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
        String var38 = this.getString(2131952259);
        this.C0.setContentDescription(var38);
        this.B0.setVisibility(0);
        this.p0.setVisibility(var38);
        this.q0.setVisibility(var38);
        this.r0.setVisibility(0);
        this.s0.setVisibility(0);
        this.y0.setVisibility(0);
        this.A0.setVisibility(0);
        this.u0.setVisibility(var38);
        this.v0.setVisibility(var38);
        this.o0.setVisibility(0);
        this.C0.setVisibility(0);
        this.C0.setImageResource(2131231146);
        String var52 = this.getString(2131952274);
        this.C0.setContentDescription(var52);
        this.B0.setVisibility(0);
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
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 3]
        }
        int var4 = this.f1.j();
        long var5 = this.f1.q0();
        int var6 = this.R2();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 22]
        }
        if (var4 == 4) {
            // jump to target [offset 9]
        }
        if (var4 <= 0) {
            // jump to target [offset 3]
        }
        int var16 = this.R2();
        if (var16 <= 0) {
            // jump to target [offset 5]
        }
        this.W3();
        return;
        this.f1.s(0L, r2);
        return;
    }

    private void Y4() {
        int var1 = this.X2();
        if (var1 <= 0) {
            // jump to target [offset 4]
        }
        int var5 = this.R2();
        if (var5 >= var1) {
            // jump to target [offset 3]
        }
        this.l4(0, this.x0);
        this.l4(1, this.w0);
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
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 3]
        }
        long var4 = this.f1.q0();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 13]
        }
        if (r4 >= 0) {
            // jump to target [offset 7]
        }
        if (this.E1 == null || this.E1 == 0) {
            // jump to target [offset 3]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 13]
        }
        if (p0 <= 0) {
            // jump to target [offset 7]
        }
        if (this.E1 != null && this.E1 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (this.E1 == null || this.E1 == 0) {
            // jump to target [offset 8]
        }
        this.f1.e(w.e);
        this.f1.e(w.f);
        this.f1.s(this.D1, r1);
        this.f1.e(w.g);
        long var31 = System.currentTimeMillis();
        this.C1 = var31;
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
        if (0 >= r0) {
            // jump to target [offset 38]
        }
        String var4 = p0[0].getScheme();
        boolean var5 = e0.Q(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 23]
        }
        String var9 = p0[0].getHost();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        String var14 = p0[0].getHost();
        boolean var15 = var14.startsWith(".");
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    private void a4() {
        return;
    }

    private void a5() {
        boolean var1 = this.n0.n0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 6]
        }
        this.q4(1);
        boolean var6 = this.s3();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 6]
        }
        this.q4(0);
        if (this.K2 == null || this.K2 == 0) {
            // jump to target [offset 6]
        }
        this.q4(1);
        this.q4(0);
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        var1.h();
        return;
    }

    private void b4() {
        if (this.g1 == null || this.g1 == 0) {
            // jump to target [offset 8]
        }
        this.g1.c();
        this.g1 = 0;
        return;
    }

    private void b5() {
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 17]
        }
        this.t0.setImageDrawable(this.c2);
        this.t0.setContentDescription(this.m2);
        return;
        int var7 = this.t0.p();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 39]
        }
        if (var7 == 1) {
            // jump to target [offset 21]
        }
        if (var7 == 2) {
            // jump to target [offset 3]
        }
        return;
        this.t0.setImageDrawable(this.e2);
        this.t0.setContentDescription(this.o2);
        return;
        this.t0.setImageDrawable(this.d2);
        this.t0.setContentDescription(this.n2);
        return;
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
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        var1.B("");
        var1.r(1);
        return;
    }

    private void c4() {
        this.r2();
        if (this.f1 == null || this.f1 == 0) {
            // jump to target [offset 21]
        }
        this.I4();
        this.h5();
        this.d5();
        this.f1.c();
        this.f1 = 0;
        this.W1 = 0;
        boolean var11 = t.g1();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        this.b4();
        return;
    }

    private void c5() {
        if (this.m1 == null || this.m1 == 0) {
            // jump to target [offset 15]
        }
        this.G0.setImageDrawable(this.i2);
        this.G0.setContentDescription(this.r2);
        return;
        this.r2.setImageDrawable(this.h2);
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
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        boolean var5 = a.r(this);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 7]
        }
        boolean var9 = a.m(this);
        if (0 != null && 0 != 0) {
            // jump to target [offset 5]
        }
        boolean var13 = a.n(this);
        return;
    }

    private void d5() {
        if (this.f1 == null || this.f1 == 0) {
            // jump to target [offset 30]
        }
        boolean var4 = this.f1.u();
        this.v2 = var4;
        int var6 = this.f1.M();
        this.w2 = var6;
        long var8 = this.f1.S();
        long var9 = Math.max(0L, r3, var8, r1);
        this.x2 = var9;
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
        int var4 = n.d(this);
        this.t4(var4);
        if (0 == null || 0 == 0) {
            // jump to target [offset 17]
        }
        this.s4(this.y1, 1);
        int var10 = d.d(this.y1);
        this.H0.setSelection(var10);
        this.e5();
        return;
    }

    private void e4() {
        if (this.y2 != null && this.y2 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.C2.k(this.y2);
        this.B2 = 0;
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
        Drawable var4 = a.c(this, 2131231227);
        this.a2 = var4;
        Drawable var6 = a.c(this, 2131231226);
        this.b2 = var6;
        Drawable var8 = a.c(this, 2131231254);
        this.f2 = var8;
        Drawable var10 = a.c(this, 2131231255);
        this.g2 = var10;
        Drawable var12 = a.c(this, 2131231026);
        this.c2 = var12;
        Drawable var14 = a.c(this, 2131231027);
        this.d2 = var14;
        Drawable var16 = a.c(this, 2131231025);
        this.e2 = var16;
        Drawable var18 = a.c(this, 2131231031);
        this.i2 = var18;
        Drawable var20 = a.c(this, 2131231030);
        this.h2 = var20;
        String var22 = var1.getString(2131952580);
        this.j2 = var22;
        String var24 = var1.getString(2131952582);
        this.k2 = var24;
        String var26 = var1.getString(2131952581);
        this.l2 = var26;
        String var28 = var1.getString(2131951994);
        this.m2 = var28;
        String var30 = var1.getString(2131951995);
        this.n2 = var30;
        String var32 = var1.getString(2131951993);
        this.o2 = var32;
        String var34 = var1.getString(2131951980);
        this.p2 = var34;
        String var36 = var1.getString(2131951979);
        this.q2 = var36;
        String var38 = var1.getString(2131952001);
        this.r2 = var38;
        String var40 = var1.getString(2131952000);
        this.s2 = var40;
        int var42 = var1.getInteger(2131427337);
        this.t2 = var42;
        int var44 = var1.getInteger(2131427336);
        this.u2 = var44;
        return;
    }

    private void f4() {
        if (this.Y0 == null || this.Y0 == 0) {
            // jump to target [offset 5]
        }
        this.u2();
        this.S1 = 1;
        boolean var6 = this.k3();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 38]
        }
        boolean var10 = this.m3();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 18]
        }
        this.T0.setBackgroundColor(0);
        VideoPlayerActivity$i var15 = new VideoPlayerActivity$i(this);
        View var16 = b.j(this, var15);
        this.W0 = var16;
        return;
        this.T0.setBackgroundColor(-1);
        VideoPlayerActivity$j var20 = new VideoPlayerActivity$j(this);
        b.k(this, var20);
        return;
    }

    private void f5() {
        this.l4(this.s1, this.E0);
        if (this.s1 == null || this.s1 == 0) {
            // jump to target [offset 63]
        }
        if (this.t1 == null || this.t1 == 0) {
            // jump to target [offset 29]
        }
        this.E0.setImageDrawable(this.g2);
        this.E0.setContentDescription(this.p2);
        this.E0.setVisibility(0);
        SubtitleView var11 = this.X.getSubtitleView();
        var11.setVisibility(0);
        return;
        this.E0.setImageDrawable(this.f2);
        this.E0.setContentDescription(this.q2);
        this.E0.setVisibility(0);
        SubtitleView var17 = this.X.getSubtitleView();
        var17.setVisibility(this.p2);
        return;
        this.E0.setImageDrawable(this.f2);
        this.E0.setContentDescription(this.q2);
        this.E0.setVisibility(this.p2);
        SubtitleView var23 = this.X.getSubtitleView();
        var23.setVisibility(this.p2);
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
        if (this.j1 == null || this.j1 == 0) {
            // jump to target [offset 4]
        }
        Intent var4 = this.getIntent();
        String var5 = var4.getAction();
        this.p1 = -1;
        this.q1 = -1;
        boolean var8 = "android.intent.action.VIEW".equals(var5);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 433]
        }
        Uri var12 = var4.getData();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 427]
        }
        e var16 = e.b();
        ArrayList var17 = var16.c();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 168]
        }
        int var21 = var17.size();
        this.i1 = new Uri[var21];
        int var23 = var17.size();
        this.j1 = new Uri[var23];
        int var25 = var17.size();
        this.h1 = new String[var25];
        int var27 = var17.size();
        this.k1 = new Uri[var27];
        ArrayList var29 = new ArrayList();
        this.l1 = var29;
        int var31 = var17.size();
        if (0 >= var31) {
            // jump to target [offset 12]
        }
        Integer var35 = Integer.valueOf(0);
        boolean var36 = this.l1.add(var35);
        Collections.shuffle(this.l1);
        int var38 = var17.size();
        if (0 >= var38) {
            // jump to target [offset 43]
        }
        Object var42 = var17.get(0);
        this.i1[0] = var42.b;
        Uri var44 = this.z2(var42.b);
        this.j1[0] = var44;
        this.h1[0] = var42.a;
        if (var42.c == null || var42.c == 0) {
            // jump to target [offset 10]
        }
        Uri var50 = this.z2(var42.c);
        this.k1[0] = var50;
        if (0 >= this.i1) {
            // jump to target [offset 130]
        }
        Object var55 = this.l1.get(0);
        int var56 = var55.intValue();
        if (this.i1[0] == null || this.i1[0] == 0) {
            // jump to target [offset 14]
        }
        Uri var60 = var4.getData();
        boolean var61 = this.i1[0].equals(var60);
        if (var61 == null || var61 == 0) {
            // jump to target [offset 4]
        }
        this.p1 = 0;
        if (this.i1[var56] == null || this.i1[var56] == 0) {
            // jump to target [offset 14]
        }
        Uri var69 = var4.getData();
        boolean var70 = this.i1[var56].equals(var69);
        if (var70 == null || var70 == 0) {
            // jump to target [offset 4]
        }
        this.q1 = 0;
        StringBuilder var75 = new StringBuilder("Video play : ");
        Uri var76 = var4.getData();
        StringBuilder var77 = var75.append(var76);
        String var78 = var75.toString();
        VideoPlayerActivity.l3.fine(var78);
        Uri var80 = var4.getData();
        new Uri[1][0] = var80;
        this.i1 = new Uri[1];
        Uri var83 = var4.getData();
        Uri var84 = this.z2(var83);
        new Uri[1][0] = var84;
        this.j1 = new Uri[1];
        String var87 = var4.getStringExtra("single_location_uri_string");
        this.h1 = var87;
        ArrayList var89 = new ArrayList();
        this.l1 = var89;
        Integer var91 = Integer.valueOf(0);
        boolean var92 = var89.add(var91);
        this.k1 = new Uri[1];
        boolean var94 = var4.getBooleanExtra("detect_subtitle", 1);
        this.n1 = var94;
        if (var94 == null || var94 == 0) {
            // jump to target [offset 9]
        }
        this.o1 = new boolean[this.j1];
        if (this.m1 == null || this.m1 == 0) {
            // jump to target [offset 14]
        }
        if (this.q1 != -1) {
            // jump to target [offset 6]
        }
        this.o4(0);
        this.o4(this.q1);
        if (this.p1 != -1) {
            // jump to target [offset 6]
        }
        this.o4(0);
        this.o4(this.p1);
        this.Q2 = 0;
        if (0 >= "detect_subtitle") {
            // jump to target [offset 46]
        }
        boolean var117 = b.o(this, this.j1[0]);
        if (var117 == null || var117 == 0) {
            // jump to target [offset 23]
        }
        // ... (61 additional opcodes)
    }

    private void g5() {
        Uri var1 = this.S2();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 6]
        }
        this.w4("");
        return;
        String var7 = var1.getScheme();
        boolean var8 = "file".equals(var7);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 41]
        }
        String var12 = var1.getScheme();
        boolean var13 = e0.Q(var12);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 31]
        }
        boolean var17 = MyFileProvider.D(var1);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 3]
        }
        String var21 = var1.getScheme();
        boolean var22 = "content".equals(var21);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 11]
        }
        b1 var26 = e0.B(this, var1);
        this.w4(var26.a);
        return;
        String var29 = var26.a.getPath();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 14]
        }
        String var33 = var26.a.getPath();
        String var34 = h1.h(var33);
        this.w4(var34);
        return;
        this.w4(var22);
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
        if (this.j1 == null || this.j1 == 0) {
            // jump to target [offset 233]
        }
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 229]
        }
        this.d3();
        boolean var11 = m.f();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        b.H0(2);
        a$b var16 = new a$b();
        j var17 = new j(this);
        d var18 = var17.p(1);
        boolean var19 = n.j(this);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 23]
        }
        String var23 = n.g(this);
        boolean var24 = TextUtils.isEmpty(var23);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 10]
        }
        boolean var28 = "default".equals(var23);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 7]
        }
        this.a1 = "";
        VideoPlayerActivity$t var33 = new VideoPlayerActivity$t(this, var16, "");
        this.W1 = var33;
        var33.m(this.X1);
        this.Y1 = 0;
        if (this.Q2 == null || this.Q2 == 0) {
            // jump to target [offset 23]
        }
        j$b var40 = new j$b();
        j$b var41 = var40.b(50000, 50000, 2000, 6000);
        j var42 = var41.a();
        j var43 = new j();
        ExoPlayer$b var44 = new ExoPlayer$b(this, var17);
        ExoPlayer$b var45 = var44.t(this.W1);
        ExoPlayer$b var46 = var44.p(var43);
        ExoPlayer$b var47 = var44.r(10000L, var43);
        ExoPlayer$b var48 = var44.s(10000L, var43);
        ExoPlayer var49 = var44.h();
        this.f1 = var49;
        var49.e(w.g);
        VideoPlayerActivity$w var52 = new VideoPlayerActivity$w(this, 0);
        this.f1.i0(var52);
        this.f1.Q(this.v2);
        a var55 = new a(this.W1);
        this.f1.a(var55);
        if (this.Q2 == null || this.Q2 == 0) {
            // jump to target [offset 6]
        }
        this.f1.b(2);
        this.f1.b(1);
        this.X.setPlayer(this.f1);
        this.X.G();
        this.a5();
        VideoPlayerActivity$r var65 = new VideoPlayerActivity$r(this);
        a var66 = new a(this, 1069547520, var65);
        ScaleGestureDetector var67 = new ScaleGestureDetector(this, this.g3);
        GestureDetector var68 = new GestureDetector(this, this.h3);
        VideoPlayerActivity$s var69 = new VideoPlayerActivity$s(this, var67, var68, var66);
        this.X.setOnTouchListener(var69);
        if (this.f1 == null || this.f1 == 0) {
            // jump to target [offset 34]
        }
        if (this.w2 == -1) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        this.f1.r(this.w2, this.x2, var69);
        this.e3();
        this.V4();
        this.Y4();
        int var84 = this.R2();
        this.U3(var84, 1);
        return;
    }

    private void h4() {
        if (this.k3 != null && this.k3 != 0) {
            // jump to target [offset 11]
        }
        VideoPlayerActivity$x var4 = new VideoPlayerActivity$x(this, this.U2);
        this.k3 = var4;
        var4.d();
        return;
    }

    private void h5() {
        if (this.W1 == null || this.W1 == 0) {
            // jump to target [offset 8]
        }
        j$e var4 = this.W1.K();
        this.X1 = var4;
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
        if (this.f1 == null || this.f1 == 0) {
            // jump to target [offset 189]
        }
        boolean var4 = this.f1.m();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 183]
        }
        this.Q1 = 1;
        this.N0.setVisibility(0);
        c0 var10 = this.f1.K();
        if (1056964608 != null && 1056964608 != 0) {
            // jump to target [offset 10]
        }
        this.N0.setText("0.5X▶▶");
        if (1073741824 != null && 1073741824 != 0) {
            // jump to target [offset 10]
        }
        this.N0.setText("2X▶▶");
        b.f();
        StringBuilder var20 = new StringBuilder();
        StringBuilder var21 = var20.append(p0);
        StringBuilder var22 = var20.append("X▶▶");
        String var23 = var20.toString();
        this.N0.setText(var23);
        int var25 = var10.a();
        if (var25 == -1) {
            // jump to target [offset 51]
        }
        int var29 = this.X.getHeight();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 43]
        }
        int var33 = this.X.getHeight();
        int var34 = var10.a();
        if (var33 <= var34) {
            // jump to target [offset 31]
        }
        int var38 = v.e(this, 10);
        int var39 = this.X.getHeight();
        int var40 = var10.a();
        int var41 = this.N0.getHeight();
        if (var39 >= 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 37]
        }
        a var48 = this.getSupportActionBar();
        if (var48 == null || var48 == 0) {
            // jump to target [offset 13]
        }
        boolean var52 = var48.j();
        if (var52 == null || var52 == 0) {
            // jump to target [offset 7]
        }
        int var56 = var48.f();
        if (0 <= 0) {
            // jump to target [offset 11]
        }
        int var60 = v.e(this, 25);
        int var61 = v.e(this, 5);
        ViewGroup$LayoutParams var62 = this.N0.getLayoutParams();
        var62.setMargins(0, 0, 0, 0);
        this.N0.setLayoutParams(var62);
        this.s4(p0, 0);
        return;
    }

    private void i4() {
        this.I4();
        boolean var2 = n.i(this);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 89]
        }
        boolean var6 = this.y3();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        if (this.f1 == null || this.f1 == 0) {
            // jump to target [offset 78]
        }
        if (this.y2 != null && this.y2 != 0) {
            // jump to target [offset 3]
        }
        long var16 = this.f1.getDuration();
        if (r2 == null || r2 == 0) {
            // jump to target [offset 60]
        }
        if (r2 > 0) {
            // jump to target [offset 3]
        }
        if (r4 >= 0) {
            // jump to target [offset 6]
        }
        this.e4();
        return;
        if (this.B2 != null && this.B2 != 0) {
            // jump to target [offset 11]
        }
        if (r8 >= 0) {
            // jump to target [offset 3]
        }
        long var34 = this.f1.S();
        long var35 = Math.max(0L, this.y2, var34, r3);
        if (var34 >= 0) {
            // jump to target [offset 6]
        }
        this.e4();
        return;
        this.C2.j(this.y2, var35, r5, var16, r7);
        return;
    }

    private void i5(Intent p0) {
        this.U2.removeCallbacks(this.d3);
        int var2 = p0.getIntExtra("slide_interval", -1);
        this.R2 = var2;
        boolean var4 = p0.getBooleanExtra("finish_after_play", 0);
        this.T2 = var4;
        this.S2 = 0;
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
        if (this.P1 <= 255) {
            // jump to target [offset 3]
        }
        if (this.P1 >= 0) {
            // jump to target [offset 4]
        }
        Window var7 = this.getWindow();
        WindowManager$LayoutParams var8 = var7.getAttributes();
        var8.screenBrightness = this.P1;
        Window var10 = this.getWindow();
        var10.setAttributes(var8);
        this.M0.setProgress(this.P1);
        return;
    }

    private void j5() {
        this.L1 = 0;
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
        this.O1 = 0;
        this.K0.setVisibility(8);
        return;
    }

    private boolean k3() {
        if (this.R1 == null || this.R1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void k4(int p0) {
        if (this.K1 != null && this.K1 != 0) {
            // jump to target [offset 15]
        }
        Object var4 = this.getSystemService("audio");
        this.K1 = var4;
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (this.N1 <= this.M1) {
            // jump to target [offset 3]
        }
        if (this.N1 >= 0) {
            // jump to target [offset 4]
        }
        var4.setStreamVolume(3, this.N1, 0);
        this.M0.setProgress(this.N1);
        return;
        d.d("video set volume exception", this.M0);
        return;
    }

    private void k5() {
        if (this.K1 != null && this.K1 != 0) {
            // jump to target [offset 15]
        }
        Object var4 = this.getSystemService("audio");
        this.K1 = var4;
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return;
        int var10 = var4.getStreamMaxVolume(3);
        this.M1 = var10;
        int var12 = this.K1.getStreamVolume(3);
        this.N1 = var12;
        this.L1 = 1;
        this.K0.setVisibility(0);
        this.L0.setImageResource(2131231215);
        Drawable var17 = i.b(this, 2131231577);
        this.M0.setProgressDrawable(var17);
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
        if (0 < 0) {
            // jump to target [offset 11]
        }
        if (1065353216 > 0) {
            // jump to target [offset 5]
        }
        this.P1 = var2.screenBrightness;
        this.P1 = 1056964608;
        this.M0.setMax(255);
        this.O1 = 1;
        this.K0.setVisibility(0);
        Drawable var14 = i.b(this, 2131231578);
        this.M0.setProgressDrawable(var14);
        this.L0.setImageResource(2131231214);
        return;
    }

    private boolean l3() {
        if (r4 == null || r4 == 0) {
            // jump to target [offset 18]
        }
        long var4 = System.currentTimeMillis();
        if (r4 <= 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        VideoPlayerActivity.l3.fine("ad is expired");
        return 0;
    }

    private void l4(boolean p0, View p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        return;
        p1.setEnabled(p0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        p1.setAlpha(this.u2);
        p1.setVisibility(0);
        return;
    }

    private void l5() {
        this.J1 = 0;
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
        if (this.R1 == 33) {
            // jump to target [offset 18]
        }
        if (this.R1 != 34) {
            // jump to target [offset 3]
        }
        if (this.R1 == 17) {
            // jump to target [offset 8]
        }
        if (this.R1 != 18) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        Random var15 = new Random();
        boolean var16 = var15.nextBoolean();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 6]
        }
        this.v2();
        return;
        this.H1 = this.H1;
        if (r2 >= 0) {
            // jump to target [offset 7]
        }
        this.H1 = 1065353216;
        if (r3 <= 0) {
            // jump to target [offset 6]
        }
        this.H1 = 1077936128;
        boolean var16 = Float.isNaN(1077936128);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 8]
        }
        this.H1 = 1065353216;
        this.v2();
        return;
        this.O0.setScaleX(this.H1);
        this.O0.setScaleY(this.H1);
        int var25 = this.X.getWidth();
        int var26 = this.X.getHeight();
        float var27 = this.O0.getTranslationX();
        float var28 = this.O0.getTranslationY();
        float var29 = this.p2(var27, var25, p1, p0);
        float var30 = this.p2(var28, var26, p2, p0);
        boolean var31 = this.S3(this.H1, var29, var30);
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
        if (p1 != null && p1 != 0) {
            // jump to target [offset 7]
        }
        v var6 = var1.a();
        return var6;
        String var8 = p1.getPath();
        String var9 = h1.f(var8);
        String var10 = d0.p(var9);
        v$k$a var11 = new v$k$a(p1);
        v$k$a var12 = var11.l(1);
        v$k$a var13 = var11.k(var10);
        v$k var14 = var11.i();
        List var15 = Collections.singletonList(var14);
        v$c var16 = var1.d(var15);
        v var17 = var1.a();
        return var17;
    }

    private static boolean n3(b0 p0) {
        if ((p0 instanceof s) == null || (p0 instanceof s) == 0) {
            // jump to target [offset 25]
        }
        if (p0.s0 == null || p0.s0 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        IOException var8 = p0.i();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 30]
        }
        if ((var8 instanceof b) == null || (var8 instanceof b) == 0) {
            // jump to target [offset 3]
        }
        return 1;
        Throwable var16 = var8.getCause();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 18]
        }
        Throwable var20 = var16.getCause();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 12]
        }
        if ((var20 instanceof b) == null || (var20 instanceof b) == 0) {
            // jump to target [offset 3]
        }
        return 1;
        Throwable var28 = var20.getCause();
        return 0;
    }

    private void n4() {
        int var1 = n.b(this);
        this.X.setControllerShowTimeoutMs(var1);
        return;
    }

    private void n5() {
        this.J1 = 1;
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
        if (r1 <= 0) {
            // jump to target [offset 4]
        }
        return p0;
        if (p1 >= 0) {
            // jump to target [offset 4]
        }
        return r0;
        return p2;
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
        return p0;
    }

    public static final boolean p3(int p0) {
        if (p0 == 23) {
            // jump to target [offset 12]
        }
        if (p0 == 66) {
            // jump to target [offset 8]
        }
        if (p0 == 160) {
            // jump to target [offset 4]
        }
        return 0;
        return 1;
    }

    private void p4() {
        if (this.j1 == null || this.j1 == 0) {
            // jump to target [offset 24]
        }
        Uri var4 = this.U2();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 18]
        }
        Intent var8 = new Intent();
        Uri var9 = this.S2();
        Intent var10 = var8.setData(var9);
        this.setResult(-1, var8);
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
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        this.S2 = 1;
        this.U2.removeCallbacks(this.d3);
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
        this.a3 = 0;
        this.Z = 0;
        if (this.a3 == null || this.a3 == 0) {
            // jump to target [offset 12]
        }
        boolean var6 = this.a3.e();
        this.Q0.setVisibility(8);
        return;
    }

    private boolean r3() {
        boolean var1 = this.q3();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 17]
        }
        boolean var5 = this.D3();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 11]
        }
        boolean var9 = this.o3();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 14]
        }
        boolean var5 = this.q3();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 8]
        }
        this.X.setControllerAutoShow(1);
        return;
    }

    private boolean s3() {
        int var1 = this.I0.getVisibility();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void s4(float p0, boolean p1) {
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 3]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 4]
        }
        this.y1 = p0;
        c0 var8 = this.f1.g();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 15]
        }
        c0 var12 = this.f1.g();
        if (var12.a != null && var12.a != 0) {
            // jump to target [offset 3]
        }
        return;
        if (1065353216 != null && 1065353216 != 0) {
            // jump to target [offset 8]
        }
        this.f1.d(c0.d);
        return;
        c0 var22 = new c0(c0.d);
        this.f1.d(var22);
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
        if (this.f1 != null && this.f1 != 0) {
            // jump to target [offset 3]
        }
        return;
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
        if (this.W0 == null || this.W0 == 0) {
            // jump to target [offset 5]
        }
        b.a(this.W0, this);
        this.W0 = 0;
        this.Y0 = 0;
        this.S1 = 0;
        this.T0.removeAllViews();
        return;
    }

    private boolean u3() {
        Uri var1 = this.U2();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Uri var6 = this.U2();
        String var7 = var6.getScheme();
        boolean var8 = "file".equals(var7);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 12]
        }
        boolean var12 = "content".equals(var7);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 6]
        }
        Object var9 = this.getSystemService("captioning");
        if (var9 == null || var9 == 0) {
            // jump to target [offset 17]
        }
        boolean var13 = var9.isEnabled();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 11]
        }
        CaptioningManager$CaptionStyle var17 = var9.getUserStyle();
        a var18 = a.a(var17);
        a var19 = new a(-1, 0, 0, 2, -16777216, Typeface.DEFAULT_BOLD);
        var1.setStyle(var19);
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
        this.G2 = 0;
        this.L2(0, 0);
        this.D2();
        if (this.G2 == null || this.G2 == 0) {
            // jump to target [offset 11]
        }
        if (this.f1 == null || this.f1 == 0) {
            // jump to target [offset 7]
        }
        this.f1.Q(this.F2);
        return;
    }

    private boolean w3() {
        boolean var1 = u.u(this);
        return var1;
    }

    private void w4(String p0) {
        a var1 = this.getSupportActionBar();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        var1.B(p0);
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
        this.v2 = 1;
        this.w2 = -1;
        this.x2 = -9223372036854775807L;
        return;
    }

    private boolean x3() {
        if (this.R1 == 2) {
            // jump to target [offset 13]
        }
        if (this.R1 == 18) {
            // jump to target [offset 9]
        }
        if (this.R1 != 34) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private void x4() {
        a var1 = this.getSupportActionBar();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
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
        this.T1 = 1;
        long var2 = System.currentTimeMillis();
        this.U1 = var2;
        this.u2();
        return;
    }

    private boolean y3() {
        if (this.D2 == null || this.D2 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void y4(String p0) {
        String var1 = j.b(this, p0);
        boolean var2 = a.w(this, p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 21]
        }
        Snackbar var6 = v.U(this.q, var1, -2);
        VideoPlayerActivity$a var7 = new VideoPlayerActivity$a(this);
        var6.j(2131951922, var7);
        this.P0 = var6;
        Snackbar var10 = v.U(2131951922, var7, 0);
        var10.l();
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
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        boolean var5 = MyFileProvider.B(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 51]
        }
        k var9 = MyFileProvider.e(p0);
        String var10 = var9.f();
        File var11 = new File(var10);
        o0 var12 = var9.e();
        String var13 = h1.w(var12, var10, Boolean.FALSE);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 21]
        }
        boolean var17 = h1.I("/Android", var13);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 13]
        }
        t var21 = s.R0(var11);
        boolean var22 = var21.U0();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 3]
        }
        Uri var26 = Uri.fromFile(var11);
        return var26;
        boolean var28 = MyFileProvider.A(var26);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 3]
        }
        return var26;
        boolean var33 = MyFileProvider.E(var26);
        return var26;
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
        j$f var4 = var1.f0(1);
        j$e var5 = var1.V();
        return var5;
    }

    public void J4() {
        this.Z3();
        return;
    }

    public void K(int p0) {
        this.a5();
        if (p0 != 8) {
            // jump to target [offset 10]
        }
        this.C2();
        this.X2.d();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 13]
        }
        if (this.P0 == null || this.P0 == 0) {
            // jump to target [offset 9]
        }
        this.P0.b(3);
        this.P0 = 0;
        return;
    }

    public String Y2() {
        if (this.I2 != null && this.I2 != 0) {
            // jump to target [offset 10]
        }
        String var4 = l0.w0(this, "CxFileExplorer");
        this.I2 = var4;
        return var4;
    }

    public void Z3() {
        if (this.X == null || this.X == 0) {
            // jump to target [offset 5]
        }
        this.X.R();
        this.c4();
        this.h3();
        return;
    }

    public void d4() {
        int var1 = this.R2();
        this.U3(var1, 1);
        return;
    }

    public boolean dispatchKeyEvent(KeyEvent p0) {
        int var1 = p0.getKeyCode();
        int var2 = p0.getAction();
        View var3 = this.getCurrentFocus();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 11]
        }
        if (var2 != 1) {
            // jump to target [offset 7]
        }
        if (this.Y2 != null && this.Y2 != 0) {
            // jump to target [offset 3]
        }
        if (var2 != null && var2 != 0) {
            // jump to target [offset 5]
        }
        this.Y2 = var1;
        if (var2 != 1) {
            // jump to target [offset 4]
        }
        this.Y2 = 0;
        if (this.Z2 != var1) {
            // jump to target [offset 7]
        }
        if (var2 != 1) {
            // jump to target [offset 5]
        }
        this.Z2 = 0;
        return 1;
        if (1 == null || 1 == 0) {
            // jump to target [offset 267]
        }
        if (var1 != 20) {
            // jump to target [offset 44]
        }
        if (var3 != this.X) {
            // jump to target [offset 17]
        }
        boolean var38 = this.n0.n0();
        if (var38 != null && var38 != 0) {
            // jump to target [offset 246]
        }
        this.n0.v0();
        boolean var43 = u.s(this.R0, var3);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 236]
        }
        if (var2 != null && var2 != 0) {
            // jump to target [offset 234]
        }
        boolean var50 = this.n0.n0();
        if (var50 == null || var50 == 0) {
            // jump to target [offset 221]
        }
        this.K4();
        if (var1 != 19) {
            // jump to target [offset 51]
        }
        if (var43 != this.X) {
            // jump to target [offset 24]
        }
        boolean var61 = this.n0.n0();
        if (var61 != null && var61 != 0) {
            // jump to target [offset 200]
        }
        View var65 = this.J2();
        this.n0.v0();
        boolean var67 = var65.requestFocus();
        boolean var68 = u.s(this.o0, this.n0);
        if (var68 == null || var68 == 0) {
            // jump to target [offset 183]
        }
        if (var2 != null && var2 != 0) {
            // jump to target [offset 181]
        }
        boolean var75 = this.n0.n0();
        if (var75 == null || var75 == 0) {
            // jump to target [offset 168]
        }
        this.K4();
        if (var1 != 21) {
            // jump to target [offset 19]
        }
        if (var68 != this.X) {
            // jump to target [offset 160]
        }
        boolean var86 = this.n0.n0();
        if (var86 != null && var86 != 0) {
            // jump to target [offset 152]
        }
        this.E2(0);
        if (var1 != 22) {
            // jump to target [offset 19]
        }
        if (var86 != this.X) {
            // jump to target [offset 139]
        }
        boolean var97 = this.n0.n0();
        if (var97 != null && var97 != 0) {
            // jump to target [offset 131]
        }
        this.E2(1);
        boolean var102 = VideoPlayerActivity.p3(var1);
        if (var102 == null || var102 == 0) {
            // jump to target [offset 10]
        }
        if (var97 != this.X) {
            // jump to target [offset 116]
        }
        this.M4();
        if (var1 == 85) {
            // jump to target [offset 77]
        }
        if (var1 != 62) {
            // jump to target [offset 3]
        }
        if (var1 != 126) {
            // jump to target [offset 33]
        }
        if (var97 != this.X) {
            // jump to target [offset 95]
        }
        // ... (52 additional opcodes)
    }

    public void e5() {
        int var1 = n.h(this);
        this.v4(var1, 1);
        return;
    }

    public void finish() {
        boolean var1 = this.C3();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 16]
        }
        if (this.S2 == null || this.S2 == 0) {
            // jump to target [offset 7]
        }
        this.setResult(0);
        this.setResult(-1);
        this.p4();
        super.finish();
        boolean var12 = this.t3();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 31]
        }
        if (this.S2 != null && this.S2 != 0) {
            // jump to target [offset 27]
        }
        boolean var19 = this.C3();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 12]
        }
        this.overridePendingTransition(2130772021, 2130772022);
        return;
        this.overridePendingTransition(2130772002, 2130772003);
        return;
    }

    public void g4() {
        boolean var1 = n.i(this);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.w2();
        return;
    }

    public d0 h() {
        return this.f1;
    }

    public d k() {
        return this.n0;
    }

    public void onConfigurationChanged(Configuration p0) {
        super.onConfigurationChanged(p0);
        this.S4();
        return;
    }

    public void onCreate(Bundle p0) {
        b.f(this, 1);
        super.onCreate(p0);
        boolean var3 = t.M0();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 30]
        }
        b var7 = c.h();
        b var8 = var7.f();
        b var9 = var8.d("VIDEO PLAYER NOT SUPPORTED");
        var9.h();
        Toast var11 = Toast.makeText(this, 2131951934, 1);
        var11.show();
        this.finish();
        return;
        m var15 = m.e(this);
        this.C2 = var15;
        Intent var17 = this.getIntent();
        this.i5(var17);
        this.overridePendingTransition(17432576, 17432577);
        f$a var20 = this.m2();
        this.d1 = var20;
        w0$b var22 = new w0$b(var20);
        this.e1 = var22;
        this.setContentView(2131558440);
        View var25 = this.findViewById(2131362811);
        this.q = var25;
        View var27 = this.findViewById(2131362109);
        this.c1 = var27;
        View var29 = this.findViewById(2131363058);
        this.R0 = var29;
        this.setSupportActionBar(var29);
        Resources var32 = this.getResources();
        Configuration var33 = var32.getConfiguration();
        if (var33.locale == null || var33.locale == 0) {
            // jump to target [offset 9]
        }
        String var37 = var33.locale.toLanguageTag();
        this.Z0 = var37;
        Locale var39 = Locale.getDefault();
        String var40 = var39.toLanguageTag();
        this.Z0 = var40;
        g var42 = new g(this, this);
        this.X2 = var42;
        View var44 = this.findViewById(2131362735);
        this.X = var44;
        View var46 = var44.getVideoSurfaceView();
        if ((var46 instanceof SurfaceView) == null || (var46 instanceof SurfaceView) == 0) {
            // jump to target [offset 22]
        }
        View var50 = this.X.getVideoSurfaceView();
        SurfaceHolder var51 = var50.getHolder();
        VideoPlayerActivity$k var52 = new VideoPlayerActivity$k(this);
        var51.addCallback(var52);
        this.X.setControllerVisibilityListener(this);
        VideoPlayerActivity$v var55 = new VideoPlayerActivity$v(this, 0);
        this.X.setErrorMessageProvider(var55);
        boolean var57 = this.X.requestFocus();
        View var58 = this.findViewById(2131362773);
        this.Q0 = var58;
        View var60 = this.findViewById(2131362224);
        this.O0 = var60;
        View var62 = this.findViewById(2131362225);
        this.n0 = var62;
        this.n4();
        this.X.setControllerAnimationEnabled(0);
        this.n0.setFitsSystemWindows(1);
        View var67 = this.findViewById(2131362174);
        this.J0 = var67;
        View var69 = this.findViewById(2131362172);
        this.K0 = var69;
        View var71 = this.findViewById(2131363107);
        this.L0 = var71;
        View var73 = this.findViewById(2131363106);
        this.M0 = var73;
        View var75 = this.findViewById(2131362031);
        this.N0 = var75;
        View var77 = this.findViewById(2131361994);
        this.o0 = var77;
        View var79 = this.findViewById(2131362073);
        this.p0 = var79;
        View var81 = this.findViewById(2131362074);
        this.q0 = var81;
        View var83 = this.findViewById(2131362075);
        this.r0 = var83;
        View var85 = this.findViewById(2131362077);
        this.s0 = var85;
        View var87 = this.findViewById(2131362090);
        this.v0 = var87;
        var87.setOnClickListener(this.i3);
        View var90 = this.findViewById(2131362092);
        this.u0 = var90;
        var90.setOnClickListener(this.i3);
        View var93 = this.findViewById(2131362095);
        this.t0 = var93;
        var93.setOnClickListener(this.i3);
        View var96 = this.findViewById(2131362093);
        this.w0 = var96;
        var96.setOnClickListener(this.i3);
        View var99 = this.findViewById(2131362094);
        this.x0 = var99;
        var99.setOnClickListener(this.i3);
        View var102 = this.findViewById(2131362091);
        this.y0 = var102;
        var102.setOnClickListener(this.i3);
        View var105 = this.findViewById(2131362102);
        this.z0 = var105;
        var105.setOnClickListener(this.i3);
        View var108 = this.findViewById(2131362097);
        this.B0 = var108;
        var108.setOnClickListener(this.i3);
        View var111 = this.findViewById(2131362096);
        this.A0 = var111;
        var111.setOnClickListener(this.i3);
        View var114 = this.findViewById(2131362101);
        this.C0 = var114;
        var114.setOnClickListener(this.i3);
        View var117 = this.findViewById(2131362099);
        this.H0 = var117;
        var117.setPromptId(2131952523);
        d var120 = new d(this);
        // ... (160 additional opcodes)
    }

    public boolean onCreateOptionsMenu(Menu p0) {
        MenuInflater var1 = this.getMenuInflater();
        var1.inflate(2131689514, p0);
        return 1;
    }

    public void onDestroy() {
        this.D2();
        this.a4();
        if (this.L2 == null || this.L2 == 0) {
            // jump to target [offset 16]
        }
        if (this.M2 == null || this.M2 == 0) {
            // jump to target [offset 12]
        }
        b var9 = b.i(this);
        var9.p(0, this.M2);
        if (this.W0 == null || this.W0 == 0) {
            // jump to target [offset 5]
        }
        this.u2();
        super.onDestroy();
        return;
    }

    public void onNewIntent(Intent p0) {
        super.onNewIntent(p0);
        this.i4();
        this.c4();
        this.a4();
        this.x2();
        this.j1 = 0;
        this.setIntent(p0);
        this.i5(p0);
        return;
    }
}
