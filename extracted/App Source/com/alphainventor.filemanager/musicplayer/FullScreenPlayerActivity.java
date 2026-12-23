// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.musicplayer.FullScreenPlayerActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.MySpinner;
import androidx.appcompat.widget.Toolbar;
import ax.c7.c;
import ax.n.e;
import ax.y6.w0;
import ax.y6.x1;
import java.io.File;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

public class FullScreenPlayerActivity extends e implements w0 {

    private static final String m1;
    private Drawable A0;
    private Drawable B0;
    private Drawable C0;
    private Drawable D0;
    private Drawable E0;
    private ImageView F0;
    private TextView G0;
    private MySpinner H0;
    private View I0;
    private ImageView J0;
    private TextView K0;
    private View L0;
    private View M0;
    private String N0;
    private String O0;
    private final a P0;
    private boolean Q0;
    private final Handler R0;
    private MediaBrowserCompat S0;
    private long T0;
    private long U0;
    private long V0;
    private boolean W0;
    private final c X;
    private int X0;
    private View Y;
    private boolean Y0;
    private ImageView Z;
    private float Z0;
    private boolean a1;
    private final Runnable b1;
    private final ScheduledExecutorService c1;
    private ScheduledFuture d1;
    private PlaybackStateCompat e1;
    private x1 f1;
    private File g1;
    private String h1;
    private boolean i1;
    private final MediaControllerCompat$a j1;
    private final MediaBrowserCompat$c k1;
    private final GestureDetector$SimpleOnGestureListener l1;
    private ImageView n0;
    private ImageView o0;
    private ImageView p0;
    private Toolbar q;
    private ImageView q0;
    private TextView r0;
    private TextView s0;
    private SeekBar t0;
    private TextView u0;
    private TextView v0;
    private TextView w0;
    private TextView x0;
    private ProgressBar y0;
    private View z0;

    static {
        String var1 = b.f(FullScreenPlayerActivity.class);
        FullScreenPlayerActivity.m1 = var1;
        return;
    }

    public FullScreenPlayerActivity() {
        super();
        FullScreenPlayerActivity$k var2 = new FullScreenPlayerActivity$k(this);
        this.X = var2;
        a var4 = new a();
        this.P0 = var4;
        Handler var6 = new Handler();
        this.R0 = var6;
        this.Z0 = 1065353216;
        FullScreenPlayerActivity$m var9 = new FullScreenPlayerActivity$m(this);
        this.b1 = var9;
        ScheduledExecutorService var11 = Executors.newSingleThreadScheduledExecutor();
        this.c1 = var11;
        FullScreenPlayerActivity$n var13 = new FullScreenPlayerActivity$n(this);
        this.j1 = var13;
        FullScreenPlayerActivity$o var15 = new FullScreenPlayerActivity$o(this);
        this.k1 = var15;
        FullScreenPlayerActivity$l var17 = new FullScreenPlayerActivity$l(this);
        this.l1 = var17;
        return;
    }

    public static void A0(FullScreenPlayerActivity p0, int p1) {
        p0.x1(p1);
        return;
    }

    public static void B0(FullScreenPlayerActivity p0, int p1) {
        p0.y1(p1);
        return;
    }

    private long C0(long p0) {
        if (r4 >= 0) {
            // jump to target [offset 3]
        }
        if (r4 >= 0) {
            // jump to target [offset 3]
        }
        return 0L;
        if (0L <= 0) {
            // jump to target [offset 3]
        }
        return 0L;
        return this.U0;
    }

    private boolean D0() {
        if (this.e1 == null || this.e1 == 0) {
            // jump to target [offset 27]
        }
        int var4 = this.e1.l();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        if (var4 == null || var4 == 0) {
            // jump to target [offset 12]
        }
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean E0() {
        boolean var1 = this.p0.isEnabled();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        int var5 = this.p0.getVisibility();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean F0() {
        boolean var1 = this.o0.isEnabled();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        int var5 = this.o0.getVisibility();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void G0(MediaSessionCompat$Token p0) {
        MediaControllerCompat var1 = new MediaControllerCompat(this, p0);
        MediaMetadataCompat var2 = var1.d();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 10]
        }
        if (this.g1 != null && this.g1 != 0) {
            // jump to target [offset 6]
        }
        this.finish();
        return;
        this.i1(var1);
        if (this.g1 == null || this.g1 == 0) {
            // jump to target [offset 5]
        }
        this.c1(this.g1);
        var1.k(this.j1);
        PlaybackStateCompat var17 = var1.e();
        this.t1(var17);
        float var19 = var17.i();
        this.Z0 = var19;
        this.z1();
        MediaMetadataCompat var22 = var1.d();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 11]
        }
        this.s1(var22);
        this.o1(var22);
        this.u1();
        Bundle var29 = var1.b();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 5]
        }
        this.w1(var29);
        int var34 = var1.g();
        this.x1(var34);
        int var36 = var1.i();
        this.y1(var36);
        this.v1();
        int var39 = var17.l();
        if (var39 == 3) {
            // jump to target [offset 11]
        }
        int var43 = var17.l();
        if (var43 != 6) {
            // jump to target [offset 3]
        }
        return;
        this.d1();
        return;
    }

    private void H0(MediaControllerCompat p0, boolean p1, boolean p2) {
        PlaybackStateCompat var1 = p0.e();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 111]
        }
        MediaControllerCompat$e var5 = p0.j();
        int var6 = var1.l();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 70]
        }
        if (var6 == 1) {
            // jump to target [offset 67]
        }
        if (var6 == 2) {
            // jump to target [offset 64]
        }
        if (var6 == 3) {
            // jump to target [offset 35]
        }
        if (var6 == 6) {
            // jump to target [offset 32]
        }
        if (var6 == 7) {
            // jump to target [offset 55]
        }
        if (var6 == 8) {
            // jump to target [offset 25]
        }
        int var28 = var1.l();
        Integer var29 = Integer.valueOf(var28);
        new Object[2][0] = "onClick with state ";
        new Object[2][1] = var29;
        b.a(FullScreenPlayerActivity.m1, new Object[2]);
        return;
        if (new Object[2] != null && new Object[2] != 0) {
            // jump to target [offset 51]
        }
        FullScreenPlayerActivity.m1.a();
        this.l1();
        a var39 = a.i();
        a$b var40 = var39.m("menu_music_player", "pause");
        a$b var41 = var40.c("loc", "fullscreen_player");
        var41.e();
        return;
        if ("pause" != null && "pause" != 0) {
            // jump to target [offset 25]
        }
        var41.b();
        this.d1();
        a var49 = a.i();
        a$b var50 = var49.m("menu_music_player", "play");
        a$b var51 = var50.c("loc", "fullscreen_player");
        var51.e();
        return;
    }

    public static void I(FullScreenPlayerActivity p0, String p1, Bitmap p2) {
        p0.V0(p1, p2);
        return;
    }

    public static boolean J(FullScreenPlayerActivity p0) {
        boolean var1 = p0.U0();
        return var1;
    }

    private void J0(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        boolean var4 = this.f1(10000L, r1);
        boolean var5 = this.f1(-10000L, r3);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 24]
        }
        StringBuilder var13 = new StringBuilder("+");
        String var14 = v.n(10000L, r1);
        StringBuilder var15 = var13.append(var14);
        String var16 = var13.toString();
        this.G0.setText(var16);
        StringBuilder var18 = new StringBuilder("-");
        String var19 = v.n(var14, r1);
        StringBuilder var20 = var18.append(var19);
        String var21 = var18.toString();
        this.G0.setText(var21);
        FullScreenPlayerActivity$j var23 = new FullScreenPlayerActivity$j(this);
        boolean var24 = this.G0.postDelayed(var23, 1000L, this.G0);
        return;
    }

    private void K0() {
        this.W0 = 0;
        this.G0.setText("");
        MediaControllerCompat var3 = this.N0();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 8]
        }
        this.e1(this.V0, "", 1);
        this.V0 = 0L;
        return;
    }

    public static void L(FullScreenPlayerActivity p0) {
        p0.v1();
        return;
    }

    private void L0(MediaDescriptionCompat p0) {
        String var1 = p0.f();
        if (this.Q0 == null || this.Q0 == 0) {
            // jump to target [offset 11]
        }
        boolean var5 = TextUtils.equals(var1, this.O0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        Uri var9 = p0.d();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 4]
        }
        Uri var13 = p0.d();
        String var14 = var13.toString();
        boolean var15 = TextUtils.equals(var1, this.O0);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 12]
        }
        boolean var19 = TextUtils.equals(var14, this.N0);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 4]
        }
        if (var14 != null && var14 != 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.P0.c();
        this.Q0 = 0;
        this.O0 = var1;
        this.N0 = var14;
        if (var14 != null && var14 != 0) {
            // jump to target [offset 21]
        }
        this.F0.setImageResource(2131231133);
        a var38 = new a(this, var1);
        this.P0.d(this, var1, 1, var38);
        return;
        a var41 = a.r();
        Bitmap var42 = var41.o(var38);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 6]
        }
        this.F0.setImageBitmap(var42);
        return;
        this.F0.setImageBitmap(0);
        Context var49 = this.getApplicationContext();
        String var50 = this.P0.f();
        FullScreenPlayerActivity$g var51 = new FullScreenPlayerActivity$g(this, var1);
        var41.m(var49, var38, var50, var51);
        return;
    }

    public static MediaBrowserCompat M(FullScreenPlayerActivity p0) {
        return p0.S0;
    }

    private long M0() {
        long var1 = this.e1.k();
        int var2 = this.e1.l();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 43]
        }
        int var6 = this.e1.l();
        if (var6 == 2) {
            // jump to target [offset 34]
        }
        int var10 = this.e1.l();
        if (var10 == 1) {
            // jump to target [offset 25]
        }
        long var14 = SystemClock.elapsedRealtime();
        long var15 = this.e1.f();
        float var16 = this.e1.i();
        return var1;
    }

    public static void N(FullScreenPlayerActivity p0, MediaSessionCompat$Token p1) {
        p0.G0(p1);
        return;
    }

    private MediaControllerCompat N0() {
        MediaControllerCompat var1 = MediaControllerCompat.c(this);
        return var1;
    }

    private void O0() {
        int var1 = v.e(this, 30);
        this.X0 = var1;
        FullScreenPlayerActivity$h var3 = new FullScreenPlayerActivity$h(this);
        a var4 = new a(this, 1065353216, var3);
        GestureDetector var5 = new GestureDetector(this, this.l1);
        FullScreenPlayerActivity$i var6 = new FullScreenPlayerActivity$i(this, var4, var5);
        this.F0.setOnTouchListener(var6);
        return;
    }

    public static MediaControllerCompat P(FullScreenPlayerActivity p0) {
        MediaControllerCompat var1 = p0.N0();
        return var1;
    }

    private void P0() {
        boolean var1 = f.a(this);
        this.a1 = var1;
        this.n1();
        FullScreenPlayerActivity$p var4 = new FullScreenPlayerActivity$p(this);
        this.Z.setOnClickListener(var4);
        FullScreenPlayerActivity$q var6 = new FullScreenPlayerActivity$q(this);
        this.n0.setOnClickListener(var6);
        FullScreenPlayerActivity$r var8 = new FullScreenPlayerActivity$r(this);
        this.p0.setOnClickListener(var8);
        FullScreenPlayerActivity$s var10 = new FullScreenPlayerActivity$s(this);
        this.o0.setOnClickListener(var10);
        FullScreenPlayerActivity$t var12 = new FullScreenPlayerActivity$t(this);
        this.q0.setOnClickListener(var12);
        FullScreenPlayerActivity$a var14 = new FullScreenPlayerActivity$a(this);
        this.L0.setOnClickListener(var14);
        FullScreenPlayerActivity$b var16 = new FullScreenPlayerActivity$b(this);
        this.M0.setOnClickListener(var16);
        FullScreenPlayerActivity$c var18 = new FullScreenPlayerActivity$c(this);
        this.t0.setOnSeekBarChangeListener(var18);
        FullScreenPlayerActivity$d var20 = new FullScreenPlayerActivity$d(this);
        this.J0.setOnClickListener(var20);
        d var22 = new d(this);
        this.H0.setAdapter(var22);
        FullScreenPlayerActivity$e var24 = new FullScreenPlayerActivity$e(this, var22);
        this.H0.setOnItemSelectedListener(var24);
        if (this.Z0 == null || this.Z0 == 0) {
            // jump to target [offset 5]
        }
        this.z1();
        return;
    }

    public static ImageView Q(FullScreenPlayerActivity p0) {
        return p0.Z;
    }

    private void Q0() {
        View var1 = this.findViewById(2131363058);
        this.q = var1;
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        this.setSupportActionBar(var1);
        return;
        d.u("Layout is required to include a Toolbar with id 'toolbar'");
        return;
    }

    public static ImageView R(FullScreenPlayerActivity p0) {
        return p0.n0;
    }

    private boolean R0() {
        return this.W0;
    }

    private static boolean S0(int p0) {
        if (p0 == 90) {
            // jump to target [offset 33]
        }
        if (p0 == 89) {
            // jump to target [offset 29]
        }
        if (p0 == 85) {
            // jump to target [offset 25]
        }
        if (p0 == 79) {
            // jump to target [offset 21]
        }
        if (p0 == 126) {
            // jump to target [offset 17]
        }
        if (p0 == 127) {
            // jump to target [offset 13]
        }
        if (p0 == 87) {
            // jump to target [offset 9]
        }
        if (p0 != 88) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static void T(FullScreenPlayerActivity p0, MediaControllerCompat p1, boolean p2, boolean p3) {
        p0.H0(p1, p2, p3);
        return;
    }

    private boolean T0() {
        return this.Y0;
    }

    public static boolean U(FullScreenPlayerActivity p0, long p1) {
        boolean var1 = p0.f1(p1, r2);
        return var1;
    }

    private boolean U0() {
        if (this.g1 == null || this.g1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static TextView V(FullScreenPlayerActivity p0) {
        return p0.r0;
    }

    private void V0(String p0, Bitmap p1) {
        boolean var1 = this.isFinishing();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 28]
        }
        boolean var5 = this.isDestroyed();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 22]
        }
        if (this.N0 != null && this.N0 != 0) {
            // jump to target [offset 18]
        }
        boolean var12 = TextUtils.equals(p0, this.O0);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 10]
        }
        this.Q0 = 1;
        this.F0.setImageBitmap(p1);
        return;
    }

    public static void W(FullScreenPlayerActivity p0, long p1, boolean p2) {
        p0.e1(p1, r2, p2);
        return;
    }

    private void W0() {
        this.Y0 = 0;
        this.j1(this.Z0, 0);
        this.K0.setVisibility(8);
        return;
    }

    public static void X(FullScreenPlayerActivity p0) {
        p0.l1();
        return;
    }

    private void X0(float p0) {
        MediaControllerCompat var1 = this.N0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        if (this.e1 == null || this.e1 == 0) {
            // jump to target [offset 74]
        }
        int var8 = this.e1.l();
        if (var8 != 3) {
            // jump to target [offset 67]
        }
        this.Y0 = 1;
        if (1056964608 != null && 1056964608 != 0) {
            // jump to target [offset 10]
        }
        this.K0.setText("0.5X▶▶");
        if (1073741824 != null && 1073741824 != 0) {
            // jump to target [offset 10]
        }
        this.K0.setText("2X▶▶");
        b.f();
        StringBuilder var22 = new StringBuilder();
        StringBuilder var23 = var22.append(p0);
        StringBuilder var24 = var22.append("X▶▶");
        String var25 = var22.toString();
        this.K0.setText(var25);
        this.j1(p0, 0);
        this.K0.setVisibility(0);
        return;
    }

    public static String Y() {
        return FullScreenPlayerActivity.m1;
    }

    private void Y0() {
        this.X0(1073741824);
        return;
    }

    public static void Z(FullScreenPlayerActivity p0) {
        p0.m1();
        return;
    }

    private void Z0() {
        this.X0(1056964608);
        return;
    }

    public static void a0(FullScreenPlayerActivity p0, float p1, boolean p2) {
        p0.j1(p1, p2);
        return;
    }

    public static Runnable b0(FullScreenPlayerActivity p0) {
        return p0.b1;
    }

    private void b1() {
        boolean var1 = this.R0.post(this.b1);
        return;
    }

    public static Handler c0(FullScreenPlayerActivity p0) {
        return p0.R0;
    }

    private void c1(File p0) {
        MediaControllerCompat var1 = this.N0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        Bundle var6 = new Bundle();
        var6.putString("PLAYLIST_ID", "temporary_playlist");
        MediaControllerCompat$e var8 = var1.j();
        Uri var9 = Uri.fromFile(p0);
        var8.c(var9, var6);
        return;
    }

    public static String d0(FullScreenPlayerActivity p0) {
        return p0.N0;
    }

    private void d1() {
        this.l1();
        boolean var2 = this.c1.isShutdown();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 21]
        }
        FullScreenPlayerActivity$f var6 = new FullScreenPlayerActivity$f(this);
        ScheduledFuture var7 = this.c1.scheduleAtFixedRate(var6, 100L, r4, 1000L, r6, TimeUnit.MILLISECONDS);
        this.d1 = var7;
        return;
    }

    public static String e0(FullScreenPlayerActivity p0) {
        return p0.O0;
    }

    private void e1(long p0, boolean p1) {
        MediaControllerCompat var1 = this.N0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 8]
        }
        this.t0.setProgress(var1);
        MediaControllerCompat var10 = this.N0();
        MediaControllerCompat$e var11 = var10.j();
        var11.e(p0, r3);
        this.h1(p0, r3);
        this.d1();
        return;
    }

    public static ImageView f0(FullScreenPlayerActivity p0) {
        return p0.F0;
    }

    private boolean f1(long p0) {
        MediaControllerCompat var1 = this.N0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = this.D0();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        long var11 = this.C0(p0, r6);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        this.e1(var11, r6, 1);
        return 1;
    }

    public static void g0(FullScreenPlayerActivity p0) {
        p0.Z0();
        return;
    }

    private void g1(boolean p0) {
        this.a1 = p0;
        f.b(this, p0);
        this.n1();
        this.invalidateOptionsMenu();
        return;
    }

    public static boolean h0(FullScreenPlayerActivity p0) {
        boolean var1 = p0.R0();
        return var1;
    }

    private void h1(long p0) {
        this.U0 = p0;
        return;
    }

    public static void i0(FullScreenPlayerActivity p0) {
        p0.K0();
        return;
    }

    private void i1(MediaControllerCompat p0) {
        MediaControllerCompat.m(this, p0);
        return;
    }

    public static void j0(FullScreenPlayerActivity p0, PlaybackStateCompat p1) {
        p0.t1(p1);
        return;
    }

    private void j1(float p0, boolean p1) {
        MediaControllerCompat var1 = this.N0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        MediaControllerCompat$e var5 = var1.j();
        var5.g(p0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 4]
        }
        this.Z0 = p0;
        return;
    }

    public static boolean k0(FullScreenPlayerActivity p0) {
        boolean var1 = p0.T0();
        return var1;
    }

    private void k1() {
        MediaControllerCompat var1 = this.N0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        MediaMetadataCompat var5 = var1.d();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        String var9 = var5.j("__SOURCE__");
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        Uri var13 = Uri.parse(var9);
        String var14 = var13.getPath();
        String var15 = x.h(var14);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        return;
        String var20 = h1.h(var14);
        w.n0(this, var20, var15, var13);
        a var22 = a.i();
        a$b var23 = var22.m("menu_music_player", "share");
        a$b var24 = var23.c("loc", "music_player");
        a$b var25 = var24.c("type", "file");
        var25.e();
        return;
    }

    public static void l0(FullScreenPlayerActivity p0) {
        p0.W0();
        return;
    }

    private void l1() {
        if (this.d1 == null || this.d1 == 0) {
            // jump to target [offset 6]
        }
        boolean var4 = this.d1.cancel(0);
        return;
    }

    public static TextView m0(FullScreenPlayerActivity p0) {
        return p0.G0;
    }

    private void m1() {
        this.g1(this.a1);
        return;
    }

    public static View n0(FullScreenPlayerActivity p0) {
        return p0.Y;
    }

    private void n1() {
        if (this.a1 == null || this.a1 == 0) {
            // jump to target [offset 27]
        }
        this.I0.setVisibility(0);
        this.J0.setImageResource(2131231122);
        String var6 = this.getString(2131952259);
        this.J0.setContentDescription(var6);
        return;
        var6.setVisibility(8);
        this.J0.setImageResource(2131231146);
        String var11 = this.getString(2131952274);
        this.J0.setContentDescription(var11);
        return;
    }

    public static void o0(FullScreenPlayerActivity p0, boolean p1) {
        p0.J0(p1);
        return;
    }

    private void o1(MediaMetadataCompat p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return;
        new Object[1][0] = "updateDuration called ";
        b.a(FullScreenPlayerActivity.m1, new Object[1]);
        long var7 = p0.f("android.media.metadata.DURATION");
        this.T0 = var7;
        this.h1(-1L, new Object[1]);
        this.t0.setMax(p0);
        String var11 = DateUtils.formatElapsedTime(new Object[1], "updateDuration called ");
        this.s0.setText(var11);
        return;
    }

    public static int p0(FullScreenPlayerActivity p0) {
        return p0.X0;
    }

    private void p1(Intent p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 15]
        }
        Parcelable var4 = p0.getParcelableExtra("com.example.android.uamp.CURRENT_MEDIA_DESCRIPTION");
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        this.r1(var4);
        return;
    }

    public static boolean q0(FullScreenPlayerActivity p0) {
        boolean var1 = p0.D0();
        return var1;
    }

    private void q1(int p0) {
        if (this.x0 != null && this.x0 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (p0 >= 400) {
            // jump to target [offset 20]
        }
        ViewGroup$LayoutParams var8 = this.x0.getLayoutParams();
        var8.addRule(2, 2131362078);
        this.x0.setLayoutParams(var8);
        return;
        ViewGroup$LayoutParams var12 = this.x0.getLayoutParams();
        var12.addRule(2, 2131361994);
        this.x0.setLayoutParams(var12);
        return;
    }

    public static long r0(FullScreenPlayerActivity p0) {
        return p0.U0;
    }

    private void r1(MediaDescriptionCompat p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return;
        new Object[1][0] = "updateMediaDescription called ";
        b.a(FullScreenPlayerActivity.m1, new Object[1]);
        CharSequence var7 = p0.b();
        this.u0.setText(var7);
        CharSequence var9 = p0.j();
        this.v0.setText(var9);
        CharSequence var11 = p0.i();
        this.w0.setText(var11);
        this.L0(p0);
        this.invalidateOptionsMenu();
        return;
    }

    public static long s0(FullScreenPlayerActivity p0) {
        return p0.T0;
    }

    private void s1(MediaMetadataCompat p0) {
        MediaDescriptionCompat var1 = h.b(p0);
        this.r1(var1);
        return;
    }

    public static boolean t0(FullScreenPlayerActivity p0, boolean p1) {
        p0.W0 = p1;
        return p1;
    }

    private void t1(PlaybackStateCompat p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.e1 = p0;
        int var6 = p0.l();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 248]
        }
        if (var6 == 1) {
            // jump to target [offset 245]
        }
        if (var6 == 2) {
            // jump to target [offset 202]
        }
        if (var6 == 3) {
            // jump to target [offset 156]
        }
        if (var6 == 6) {
            // jump to target [offset 114]
        }
        if (var6 == 7) {
            // jump to target [offset 29]
        }
        if (var6 == 8) {
            // jump to target [offset 107]
        }
        int var28 = p0.l();
        Integer var29 = Integer.valueOf(var28);
        new Object[2][0] = "Unhandled state ";
        new Object[2][1] = var29;
        b.a(FullScreenPlayerActivity.m1, new Object[2]);
        this.z0.setVisibility(0);
        this.q0.setVisibility(0);
        this.q0.setImageDrawable(this.B0);
        String var36 = this.getString(new Object[2]);
        this.q0.setContentDescription(var36);
        this.y0.setVisibility(4);
        boolean var39 = j.o(this);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 34]
        }
        StringBuilder var43 = new StringBuilder();
        String var44 = this.getString(2131951934);
        StringBuilder var45 = var43.append(var44);
        StringBuilder var46 = var43.append(" : ");
        CharSequence var47 = p0.d();
        StringBuilder var48 = var43.append(var47);
        String var49 = var43.toString();
        this.x0.setText(var49);
        this.x0.setText(var47);
        this.l1();
        this.q0.setVisibility(0);
        this.q0.setImageDrawable(this.A0);
        String var55 = this.getString(2131952521);
        this.q0.setContentDescription(var55);
        this.y0.setVisibility(0);
        this.x0.setText(2131952151);
        this.l1();
        this.q0.setVisibility(0);
        this.q0.setImageDrawable(this.A0);
        String var62 = this.getString(2131952521);
        this.q0.setContentDescription(var62);
        this.z0.setVisibility(0);
        this.y0.setVisibility(4);
        this.x0.setText(2131952151);
        this.d1();
        this.z0.setVisibility(0);
        this.q0.setVisibility(0);
        this.q0.setImageDrawable(this.B0);
        String var71 = this.getString(var62);
        this.q0.setContentDescription(var71);
        this.y0.setVisibility(4);
        this.x0.setText(2131952151);
        this.l1();
        this.z0.setVisibility(0);
        this.q0.setVisibility(0);
        this.q0.setImageDrawable(this.B0);
        String var79 = this.getString(var71);
        this.q0.setContentDescription(var79);
        this.y0.setVisibility(4);
        this.x0.setText(2131952151);
        this.l1();
        this.b1();
        long var85 = p0.b();
        if (3 != null && 3 != 0) {
            // jump to target [offset 4]
        }
        this.p0.setVisibility(0);
        long var90 = p0.b();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        this.o0.setVisibility(0);
        return;
    }

    public static void u0(FullScreenPlayerActivity p0, MediaMetadataCompat p1) {
        p0.s1(p1);
        return;
    }

    private void u1() {
        MediaControllerCompat var1 = this.N0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        Bundle var5 = var1.b();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 4]
        }
        int var9 = var5.getInt("file.manager.music.player.QUEUE_SIZE", 0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 4]
        }
        int var13 = 0.getInt("file.manager.music.player.QUEUE_POSITION", 0);
        if (var9 <= 1) {
            // jump to target [offset 4]
        }
        if (var1 == null || var1 == 0) {
            // jump to target [offset 18]
        }
        int var20 = var1.g();
        boolean var21 = d.f(var20);
        if (var21 != null && var21 != 0) {
            // jump to target [offset 8]
        }
        if (var13 <= 0) {
            // jump to target [offset 6]
        }
        if (var13 != var9) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        this.p0.setEnabled(1);
        if (1 == null || 1 == 0) {
            // jump to target [offset 5]
        }
        this.p0.setAlpha(1056964608);
        this.o0.setEnabled(0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        this.o0.setAlpha(1065353216);
        return;
    }

    public static long v0(FullScreenPlayerActivity p0, long p1) {
        p0.V0 = p1;
        return p1;
    }

    private void v1() {
        if (this.e1 != null && this.e1 != 0) {
            // jump to target [offset 3]
        }
        return;
        long var5 = this.M0();
        this.t0.setProgress(r3);
        this.h1(var5, r1);
        return;
    }

    public static void w0(FullScreenPlayerActivity p0) {
        p0.Y0();
        return;
    }

    private void w1(Bundle p0) {
        this.u1();
        a var2 = this.getSupportActionBar();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        int var10 = p0.getInt("file.manager.music.player.QUEUE_POSITION", -1);
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        int var14 = p0.getInt("file.manager.music.player.QUEUE_SIZE", -1);
        if (var10 <= 0) {
            // jump to target [offset 33]
        }
        if (var14 <= 0) {
            // jump to target [offset 31]
        }
        Resources var21 = this.getResources();
        Integer var22 = Integer.valueOf(var10);
        Integer var23 = Integer.valueOf(var14);
        new Object[2][0] = var22;
        new Object[2][1] = var23;
        String var26 = var21.getString(2131952518, new Object[2]);
        a var27 = this.getSupportActionBar();
        var27.z(0);
        this.A1();
        return;
    }

    public static void x0(FullScreenPlayerActivity p0, MediaMetadataCompat p1) {
        p0.o1(p1);
        return;
    }

    private void x1(int p0) {
        if (p0 != 1) {
            // jump to target [offset 15]
        }
        this.n0.setImageDrawable(this.D0);
        this.n0.setAlpha(1065353216);
        if (p0 != 2) {
            // jump to target [offset 15]
        }
        this.n0.setImageDrawable(this.C0);
        this.n0.setAlpha(1065353216);
        if (p0 != 3) {
            // jump to target [offset 13]
        }
        this.n0.setImageDrawable(this.E0);
        this.n0.setAlpha(1065353216);
        this.n0.setImageDrawable(this.C0);
        this.n0.setAlpha(1051931443);
        boolean var18 = t.a();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 57]
        }
        if (p0 != 1) {
            // jump to target [offset 15]
        }
        String var25 = this.getString(2131952561);
        this.n0.setStateDescription(var25);
        return;
        if (this.n0 != 2) {
            // jump to target [offset 15]
        }
        String var31 = this.getString(2131952557);
        this.n0.setStateDescription(var31);
        return;
        if (this.n0 != var31) {
            // jump to target [offset 13]
        }
        String var37 = this.getString(2131952559);
        this.n0.setStateDescription(var37);
        return;
        String var40 = this.getString(2131952558);
        this.n0.setStateDescription(var40);
        return;
    }

    public static void y0(FullScreenPlayerActivity p0) {
        p0.u1();
        return;
    }

    private void y1(int p0) {
        if (p0 != 1) {
            // jump to target [offset 8]
        }
        this.Z.setAlpha(1065353216);
        this.Z.setAlpha(1051931443);
        boolean var6 = t.a();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 27]
        }
        if (p0 != 1) {
            // jump to target [offset 13]
        }
        String var13 = this.getString(2131952627);
        this.Z.setStateDescription(var13);
        return;
        String var16 = this.getString(2131952626);
        this.Z.setStateDescription(var16);
        return;
    }

    public static void z0(FullScreenPlayerActivity p0, Bundle p1) {
        p0.w1(p1);
        return;
    }

    private void z1() {
        int var1 = d.d(this.Z0);
        this.H0.setSelection(var1);
        return;
    }

    public void A1() {
        a var1 = this.getSupportActionBar();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        a var5 = this.getSupportActionBar();
        String var6 = q1.p0(this);
        var5.B(var6);
        int var8 = this.q.getChildCount();
        if (0 >= var8) {
            // jump to target [offset 33]
        }
        View var12 = this.q.getChildAt(0);
        if ((var12 instanceof TextView) == null || (var12 instanceof TextView) == 0) {
            // jump to target [offset 20]
        }
        boolean var16 = this.U0();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 5]
        }
        var12.setOnClickListener(0);
        var12.setClickable(r3);
        return;
    }

    public boolean I0(int p0, KeyEvent p1) {
        boolean var1 = FullScreenPlayerActivity.S0(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        MediaControllerCompat var6 = this.N0();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        MediaControllerCompat$e var11 = var6.j();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p0 != 90) {
            // jump to target [offset 6]
        }
        this.J0(1);
        if (p0 != 89) {
            // jump to target [offset 6]
        }
        this.J0(0);
        int var24 = p1.getRepeatCount();
        if (var24 != null && var24 != 0) {
            // jump to target [offset 58]
        }
        if (p0 == 79) {
            // jump to target [offset 51]
        }
        if (p0 == 85) {
            // jump to target [offset 47]
        }
        if (p0 == 87) {
            // jump to target [offset 33]
        }
        if (p0 == 88) {
            // jump to target [offset 19]
        }
        if (p0 == 126) {
            // jump to target [offset 11]
        }
        if (p0 == 127) {
            // jump to target [offset 3]
        }
        this.H0(var6, 1, 0);
        this.H0(var6, 0, 1);
        boolean var48 = this.F0();
        if (var48 == null || var48 == 0) {
            // jump to target [offset 19]
        }
        var11.k();
        boolean var53 = this.E0();
        if (var53 == null || var53 == 0) {
            // jump to target [offset 9]
        }
        var11.j();
        this.H0(var6, 0, 0);
        return 1;
    }

    public void a1() {
        Intent var1 = this.getIntent();
        var1.removeExtra("extra_temp_file_path");
        Intent var3 = this.getIntent();
        var3.removeExtra("extra_temp_file_type");
        this.g1 = 0;
        this.h1 = 0;
        this.A1();
        this.invalidateOptionsMenu();
        return;
    }

    public void onConfigurationChanged(Configuration p0) {
        this.f1.v(p0);
        super.onConfigurationChanged(p0);
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        this.setContentView(2131558431);
        this.Q0();
        a var4 = this.getSupportActionBar();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 18]
        }
        a var8 = this.getSupportActionBar();
        var8.r(1);
        a var10 = this.getSupportActionBar();
        var10.B("");
        this.A1();
        View var13 = this.findViewById(2131362687);
        this.Y = var13;
        View var15 = this.findViewById(2131361915);
        this.F0 = var15;
        View var17 = this.findViewById(2131362174);
        this.G0 = var17;
        Drawable var19 = a.c(this, 2131231201);
        this.A0 = var19;
        Drawable var21 = a.c(this, 2131231209);
        this.B0 = var21;
        Drawable var23 = a.c(this, 2131231222);
        this.C0 = var23;
        Drawable var25 = a.c(this, 2131231223);
        this.D0 = var25;
        Drawable var27 = a.c(this, 2131231212);
        this.E0 = var27;
        View var29 = this.findViewById(2131362731);
        this.q0 = var29;
        View var31 = this.findViewById(2131362636);
        this.p0 = var31;
        View var33 = this.findViewById(2131362771);
        this.o0 = var33;
        View var35 = this.findViewById(2131362895);
        this.Z = var35;
        View var37 = this.findViewById(2131362793);
        this.n0 = var37;
        View var39 = this.findViewById(2131362946);
        this.r0 = var39;
        View var41 = this.findViewById(2131362199);
        this.s0 = var41;
        View var43 = this.findViewById(2131362839);
        this.t0 = var43;
        View var45 = this.findViewById(2131362466);
        this.u0 = var45;
        View var47 = this.findViewById(2131362467);
        this.v0 = var47;
        View var49 = this.findViewById(2131362468);
        this.w0 = var49;
        View var51 = this.findViewById(2131362469);
        this.x0 = var51;
        View var53 = this.findViewById(2131362804);
        this.L0 = var53;
        View var55 = this.findViewById(2131362281);
        this.M0 = var55;
        View var57 = this.findViewById(2131362774);
        this.y0 = var57;
        View var59 = this.findViewById(2131362078);
        this.z0 = var59;
        View var61 = this.findViewById(2131362099);
        this.H0 = var61;
        var61.setPromptId(2131952523);
        View var64 = this.findViewById(2131362072);
        this.I0 = var64;
        View var66 = this.findViewById(2131362101);
        this.J0 = var66;
        View var68 = this.findViewById(2131362031);
        this.K0 = var68;
        boolean var70 = t.Q();
        if (var70 != null && var70 != 0) {
            // jump to target [offset 8]
        }
        this.H0.setVisibility(4);
        this.O0();
        this.P0();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 9]
        }
        Intent var80 = this.getIntent();
        this.p1(var80);
        ComponentName var82 = new ComponentName(this, MusicService.class);
        MediaBrowserCompat var83 = new MediaBrowserCompat(this, var82, this.k1, 0);
        this.S0 = var83;
        x1 var85 = new x1(this);
        this.f1 = var85;
        var85.m(0);
        Intent var88 = this.getIntent();
        String var89 = var88.getStringExtra("extra_temp_file_path");
        Intent var90 = this.getIntent();
        String var91 = var90.getStringExtra("extra_temp_file_type");
        this.h1 = var91;
        if (var89 == null || var89 == 0) {
            // jump to target [offset 45]
        }
        File var96 = new File(var89);
        String var97 = var96.getName();
        q1.M1(this, var97);
        f var99 = f.k(this);
        boolean var100 = var96.exists();
        if (var100 == null || var100 == 0) {
            // jump to target [offset 11]
        }
        this.g1 = var96;
        this.A1();
        this.c1(var96);
        return;
        Toast var108 = Toast.makeText(this, 2131951941, 1);
        var108.show();
        this.finish();
        return;
    }

    public boolean onCreateOptionsMenu(Menu p0) {
        boolean var1 = super.onCreateOptionsMenu(p0);
        MenuInflater var2 = this.getMenuInflater();
        var2.inflate(2131689492, p0);
        if ((p0 instanceof f) == null || (p0 instanceof f) == 0) {
            // jump to target [offset 7]
        }
        p0.b0(1);
        return 1;
    }

    public void onDestroy() {
        this.P0.c();
        this.N0 = 0;
        this.O0 = 0;
        this.Q0 = 0;
        super.onDestroy();
        this.l1();
        this.c1.shutdown();
        if (this.g1 == null || this.g1 == 0) {
            // jump to target [offset 24]
        }
        MediaControllerCompat var11 = this.N0();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 9]
        }
        MediaControllerCompat$e var15 = var11.j();
        var15.m();
        if (this.i1 != null && this.i1 != 0) {
            // jump to target [offset 7]
        }
        boolean var20 = this.g1.delete();
        return;
    }

    public boolean onKeyDown(int p0, KeyEvent p1) {
        boolean var1 = this.I0(p0, p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 11]
        }
        boolean var5 = super.onKeyDown(p0, p1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public boolean onOptionsItemSelected(MenuItem p0) {
        int var1 = p0.getItemId();
        boolean var2 = super.onOptionsItemSelected(p0);
        return var2;
        this.k1();
        return 1;
        if (this.g1 == null || this.g1 == 0) {
            // jump to target [offset 17]
        }
        this.i1 = 1;
        Uri var10 = Uri.fromFile(this.g1);
        w.v0(this, var10, this.h1);
        this.finish();
        Toast var13 = Toast.makeText(this, 2131951934, 1);
        var13.show();
        return 1;
        q1.G1(this);
        return 1;
        Intent var18 = new Intent("android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL");
        int var19 = b.N();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 11]
        }
        int var23 = b.N();
        Intent var24 = var18.putExtra("android.media.extra.AUDIO_SESSION", var23);
        w.t0(this, var18, 1020);
        Toast var26 = Toast.makeText(this, 2131951934, 1);
        var26.show();
        return 1;
        this.finish();
        return 1;
    }

    public boolean onPrepareOptionsMenu(Menu p0) {
        MediaControllerCompat var1 = this.N0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        MediaMetadataCompat var5 = var1.d();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        String var9 = var5.j("__SOURCE__");
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        MenuItem var13 = p0.findItem(2131362549);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 24]
        }
        if (var1 == null || var1 == 0) {
            // jump to target [offset 19]
        }
        MediaMetadataCompat var20 = var1.d();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 13]
        }
        boolean var24 = this.U0();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 3]
        }
        MenuItem var28 = var13.setVisible(1);
        MenuItem var29 = var13.setVisible(0);
        MenuItem var30 = p0.findItem(2131362569);
        if (var30 == null || var30 == 0) {
            // jump to target [offset 28]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 23]
        }
        boolean var37 = this.U0();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 3]
        }
        boolean var41 = b.o(var9);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 6]
        }
        MenuItem var45 = var30.setVisible(1);
        MenuItem var46 = var30.setVisible(0);
        MenuItem var47 = var30.setVisible(0);
        MenuItem var48 = p0.findItem(2131362533);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 39]
        }
        Intent var52 = new Intent("android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL");
        if (0 != null && 0 != 0) {
            // jump to target [offset 27]
        }
        boolean var56 = this.U0();
        if (var56 == null || var56 == 0) {
            // jump to target [offset 3]
        }
        PackageManager var60 = this.getPackageManager();
        ComponentName var61 = var52.resolveActivity(var60);
        if (var61 == null || var61 == 0) {
            // jump to target [offset 6]
        }
        MenuItem var65 = var48.setVisible(1);
        MenuItem var66 = var48.setVisible(0);
        MenuItem var67 = var48.setVisible(0);
        MenuItem var68 = p0.findItem(2131362559);
        if (var68 == null || var68 == 0) {
            // jump to target [offset 21]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 6]
        }
        MenuItem var75 = var68.setVisible(0);
        boolean var76 = this.U0();
        if (var76 == null || var76 == 0) {
            // jump to target [offset 6]
        }
        MenuItem var80 = var68.setVisible(1);
        MenuItem var81 = var68.setVisible(0);
        boolean var82 = super.onPrepareOptionsMenu(p0);
        return var82;
    }

    public void onStart() {
        super.onStart();
        if (this.S0 == null || this.S0 == 0) {
            // jump to target [offset 52]
        }
        this.S0.a();
        b var6 = c.h();
        b var7 = var6.f();
        b var8 = var7.b("MEDIA BROWSER CONNECT IN FULL PLAYER");
        b var9 = var8.l(this.S0);
        StringBuilder var10 = new StringBuilder("connected:");
        boolean var11 = this.S0.d();
        StringBuilder var12 = var10.append(var11);
        String var13 = var10.toString();
        b var14 = var9.g(var13);
        var14.h();
        boolean var16 = t.R1();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 18]
        }
        Window var20 = this.getWindow();
        h.s(var20, -16777216);
        Window var22 = this.getWindow();
        h.r(var22, -16777216);
        return;
    }

    public void onStop() {
        super.onStop();
        if (this.S0 == null || this.S0 == 0) {
            // jump to target [offset 5]
        }
        this.S0.b();
        MediaControllerCompat var6 = this.N0();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 11]
        }
        MediaControllerCompat var10 = this.N0();
        var10.n(this.j1);
        return;
    }

    public void w(int p0, int p1) {
        this.q1(p1);
        return;
    }
}
