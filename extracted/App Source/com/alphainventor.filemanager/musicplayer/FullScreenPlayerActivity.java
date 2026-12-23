// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        FullScreenPlayerActivity$k var1 = new FullScreenPlayerActivity$k(this);
        this.X = var1;
        a var2 = new a();
        this.P0 = var2;
        Handler var3 = new Handler();
        this.R0 = var3;
        this.Z0 = 1065353216;
        FullScreenPlayerActivity$m var4 = new FullScreenPlayerActivity$m(this);
        this.b1 = var4;
        ScheduledExecutorService var5 = Executors.newSingleThreadScheduledExecutor();
        this.c1 = var5;
        FullScreenPlayerActivity$n var6 = new FullScreenPlayerActivity$n(this);
        this.j1 = var6;
        FullScreenPlayerActivity$o var7 = new FullScreenPlayerActivity$o(this);
        this.k1 = var7;
        FullScreenPlayerActivity$l var8 = new FullScreenPlayerActivity$l(this);
        this.l1 = var8;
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
        if (r4 < 0) {
        }
        if (r4 < 0) {
            return 0L;
        }
        if (0L > 0) {
            return 0L;
        }
        return (this.U0 + p0);
    }

    private boolean D0() {
        if (this.e1 != null) {
            int var1 = this.e1.l();
            if (var1 == 0) {
            } else {
                if (var1 != 0) {
                    if (var1 != 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean E0() {
        boolean var1 = this.p0.isEnabled();
        if (var1) {
            int var2 = this.p0.getVisibility();
            if (var2 == 0) {
                return true;
            }
        }
        return false;
    }

    private boolean F0() {
        boolean var1 = this.o0.isEnabled();
        if (var1) {
            int var2 = this.o0.getVisibility();
            if (var2 == 0) {
                return true;
            }
        }
        return false;
    }

    private void G0(MediaSessionCompat$Token p0) {
        MediaControllerCompat var1 = new MediaControllerCompat(this, p0);
        MediaMetadataCompat var2 = var1.d();
        if (var2 == null) {
            if (this.g1 == null) {
                this.finish();
                return;
            }
        }
        this.i1(var1);
        if (this.g1 != null) {
            this.c1(this.g1);
        }
        var1.k(this.j1);
        PlaybackStateCompat var3 = var1.e();
        this.t1(var3);
        float var4 = var3.i();
        this.Z0 = var4;
        this.z1();
        MediaMetadataCompat var5 = var1.d();
        if (var5 != null) {
            this.s1(var5);
            this.o1(var5);
            this.u1();
        }
        Bundle var6 = var1.b();
        if (var6 != null) {
            this.w1(var6);
        }
        int var7 = var1.g();
        this.x1(var7);
        int var8 = var1.i();
        this.y1(var8);
        this.v1();
        int var9 = var3.l();
        if (var9 != 3) {
            int var10 = var3.l();
            if (var10 == 6) {
            } else {
                return;
            }
        }
        this.d1();
        return;
    }

    private void H0(MediaControllerCompat p0, boolean p1, boolean p2) {
        PlaybackStateCompat var1 = p0.e();
        if (var1 != null) {
            MediaControllerCompat$e var2 = p0.j();
            int var3 = var1.l();
            if (var3 != 0) {
                if (var3 != 1) {
                    if (var3 != 2) {
                        if (var3 != 3) {
                            if (var3 != 6) {
                                if (var3 == 7) { break; }
                                if (var3 == 8) { break; }
                                int var4 = var1.l();
                                Integer var5 = Integer.valueOf(var4);
                                new Object[2][0] = "onClick with state ";
                                new Object[2][1] = var5;
                                b.a(FullScreenPlayerActivity.m1, new Object[2]);
                                return;
                            }
                        }
                        if (p2) { break; }
                        var2.a();
                        this.l1();
                        a var6 = a.i();
                        a$b var7 = var6.m("menu_music_player", "pause");
                        a$b var8 = var7.c("loc", "fullscreen_player");
                        var8.e();
                        return;
                    }
                }
            }
            if (!p1) {
                var2.b();
                this.d1();
                a var9 = a.i();
                a$b var10 = var9.m("menu_music_player", "play");
                a$b var11 = var10.c("loc", "fullscreen_player");
                var11.e();
            }
        }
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
        if (p0) {
            boolean var1 = this.f1(10000L, r1);
        } else {
            boolean var2 = this.f1(-10000L, r3);
        }
        if (!var2) {
            return;
        }
        if (p0) {
            StringBuilder var3 = new StringBuilder("+");
            String var4 = v.n(10000L, r1);
            var3.append(var4);
            String var5 = var3.toString();
            this.G0.setText(var5);
        } else {
            StringBuilder var6 = new StringBuilder("-");
            String var7 = v.n(10000L, r1);
            var6.append(var7);
            String var8 = var6.toString();
            this.G0.setText(var8);
        }
        FullScreenPlayerActivity$j var9 = new FullScreenPlayerActivity$j(this);
        boolean var10 = this.G0.postDelayed(var9, 1000L, this.G0);
        return;
    }

    private void K0() {
        this.W0 = false;
        this.G0.setText("");
        MediaControllerCompat var1 = this.N0();
        if (var1 != null) {
            this.e1(this.V0, "", 1);
        }
        this.V0 = 0L;
        return;
    }

    public static void L(FullScreenPlayerActivity p0) {
        p0.v1();
        return;
    }

    private void L0(MediaDescriptionCompat p0) {
        String var1 = p0.f();
        if (this.Q0) {
            boolean var2 = TextUtils.equals(var1, this.O0);
            if (var2) {
            } else {
                Uri var3 = p0.d();
                if (var3 == null) {
                } else {
                    Uri var4 = p0.d();
                    String var5 = var4.toString();
                }
                boolean var6 = TextUtils.equals(var1, this.O0);
                if (var6) {
                    boolean var7 = TextUtils.equals(var5, this.N0);
                    if (var7) {
                    } else {
                    }
                }
                if (var5 != null) { break; }
                if (0 == 0) { break; }
            }
        }
        return;
        this.P0.c();
        this.Q0 = false;
        this.O0 = var1;
        this.N0 = var5;
        if (var5 == null) {
            this.F0.setImageResource(2131231133);
            a var8 = new a(this, var1);
            this.P0.d(this, var1, true, var8);
            return;
        }
        a var9 = a.r();
        Bitmap var10 = var9.o(var5);
        if (var10 != null) {
            this.F0.setImageBitmap(var10);
            return;
        }
        this.F0.setImageBitmap(null);
        Context var11 = this.getApplicationContext();
        String var12 = p0.f();
        FullScreenPlayerActivity$g var13 = new FullScreenPlayerActivity$g(this, var1);
        var9.m(var11, var5, var12, var13);
        return;
    }

    public static MediaBrowserCompat M(FullScreenPlayerActivity p0) {
        return p0.S0;
    }

    private long M0() {
        long var1 = this.e1.k();
        int var2 = this.e1.l();
        if (var2 != 0) {
            int var3 = this.e1.l();
            if (var3 != 2) {
                int var4 = this.e1.l();
                if (var4 != 1) {
                    long var5 = SystemClock.elapsedRealtime();
                    long var6 = this.e1.f();
                    float var7 = this.e1.i();
                }
            }
        }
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
        FullScreenPlayerActivity$h var2 = new FullScreenPlayerActivity$h(this);
        a var3 = new a(this, 1065353216, var2);
        GestureDetector var4 = new GestureDetector(this, this.l1);
        FullScreenPlayerActivity$i var5 = new FullScreenPlayerActivity$i(this, var3, var4);
        this.F0.setOnTouchListener(var5);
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
        FullScreenPlayerActivity$p var2 = new FullScreenPlayerActivity$p(this);
        this.Z.setOnClickListener(var2);
        FullScreenPlayerActivity$q var3 = new FullScreenPlayerActivity$q(this);
        this.n0.setOnClickListener(var3);
        FullScreenPlayerActivity$r var4 = new FullScreenPlayerActivity$r(this);
        this.p0.setOnClickListener(var4);
        FullScreenPlayerActivity$s var5 = new FullScreenPlayerActivity$s(this);
        this.o0.setOnClickListener(var5);
        FullScreenPlayerActivity$t var6 = new FullScreenPlayerActivity$t(this);
        this.q0.setOnClickListener(var6);
        FullScreenPlayerActivity$a var7 = new FullScreenPlayerActivity$a(this);
        this.L0.setOnClickListener(var7);
        FullScreenPlayerActivity$b var8 = new FullScreenPlayerActivity$b(this);
        this.M0.setOnClickListener(var8);
        FullScreenPlayerActivity$c var9 = new FullScreenPlayerActivity$c(this);
        this.t0.setOnSeekBarChangeListener(var9);
        FullScreenPlayerActivity$d var10 = new FullScreenPlayerActivity$d(this);
        this.J0.setOnClickListener(var10);
        d var11 = new d(this);
        this.H0.setAdapter(var11);
        FullScreenPlayerActivity$e var12 = new FullScreenPlayerActivity$e(this, var11);
        this.H0.setOnItemSelectedListener(var12);
        if (this.Z0 != 0) {
            this.z1();
        }
        return;
    }

    public static ImageView Q(FullScreenPlayerActivity p0) {
        return p0.Z;
    }

    private void Q0() {
        View var1 = this.findViewById(2131363058);
        this.q = var1;
        if (var1 != null) {
            this.setSupportActionBar(var1);
            return;
        }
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
        if (p0 != 90) {
            if (p0 != 89) {
                if (p0 != 85) {
                    if (p0 != 79) {
                        if (p0 != 126) {
                            if (p0 != 127) {
                                if (p0 == 87) { break; }
                                if (p0 != 88) { break; }
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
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
        if (this.g1 != null) {
            return true;
        }
        return false;
    }

    public static TextView V(FullScreenPlayerActivity p0) {
        return p0.r0;
    }

    private void V0(String p0, Bitmap p1) {
        boolean var1 = this.isFinishing();
        if (!var1) {
            boolean var2 = this.isDestroyed();
            if (!var2) {
                if (this.N0 == null) {
                    boolean var3 = TextUtils.equals(p0, this.O0);
                    if (var3) {
                        this.Q0 = true;
                        this.F0.setImageBitmap(p1);
                    }
                }
            }
        }
        return;
    }

    public static void W(FullScreenPlayerActivity p0, long p1, boolean p2) {
        p0.e1(p1, r2, p2);
        return;
    }

    private void W0() {
        this.Y0 = false;
        this.j1(this.Z0, false);
        this.K0.setVisibility(8);
        return;
    }

    public static void X(FullScreenPlayerActivity p0) {
        p0.l1();
        return;
    }

    private void X0(float p0) {
        MediaControllerCompat var1 = this.N0();
        if (var1 == null) {
        } else {
            if (this.e1 != null) {
                int var2 = this.e1.l();
                if (var2 == 3) {
                    this.Y0 = true;
                    if (1056964608 == 0) {
                        this.K0.setText("0.5X▶▶");
                    } else {
                        if (1073741824 == 0) {
                            this.K0.setText("2X▶▶");
                        } else {
                            b.f();
                            StringBuilder var3 = new StringBuilder();
                            var3.append(p0);
                            var3.append("X▶▶");
                            String var4 = var3.toString();
                            this.K0.setText(var4);
                        }
                    }
                    this.j1(p0, false);
                    this.K0.setVisibility(0);
                }
            }
        }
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
        if (var1 == null) {
            return;
        }
        Bundle var2 = new Bundle();
        var2.putString("PLAYLIST_ID", "temporary_playlist");
        MediaControllerCompat$e var3 = var1.j();
        Uri var4 = Uri.fromFile(p0);
        var3.c(var4, var2);
        return;
    }

    public static String d0(FullScreenPlayerActivity p0) {
        return p0.N0;
    }

    private void d1() {
        this.l1();
        boolean var1 = this.c1.isShutdown();
        if (!var1) {
            FullScreenPlayerActivity$f var2 = new FullScreenPlayerActivity$f(this);
            ScheduledFuture var3 = this.c1.scheduleAtFixedRate(var2, 100L, r4, 1000L, r6, TimeUnit.MILLISECONDS);
            this.d1 = var3;
        }
        return;
    }

    public static String e0(FullScreenPlayerActivity p0) {
        return p0.O0;
    }

    private void e1(long p0, boolean p1) {
        MediaControllerCompat var1 = this.N0();
        if (var1 == null) {
            return;
        }
        if (p1) {
            this.t0.setProgress(var1);
        }
        MediaControllerCompat var2 = this.N0();
        MediaControllerCompat$e var3 = var2.j();
        var3.e(p0, r3);
        this.h1(p0, r3);
        this.d1();
        return;
    }

    public static ImageView f0(FullScreenPlayerActivity p0) {
        return p0.F0;
    }

    private boolean f1(long p0) {
        MediaControllerCompat var1 = this.N0();
        if (var1 == null) {
            return false;
        }
        boolean var2 = this.D0();
        if (!var2) {
            return false;
        }
        long var3 = this.C0(p0, r6);
        if (!var2) {
            return false;
        }
        this.e1(var3, r6, 1);
        return true;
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
        if (var1 == null) {
        } else {
            MediaControllerCompat$e var2 = var1.j();
            var2.g(p0);
            if (p1) {
                this.Z0 = p0;
            }
        }
        return;
    }

    public static boolean k0(FullScreenPlayerActivity p0) {
        boolean var1 = p0.T0();
        return var1;
    }

    private void k1() {
        MediaControllerCompat var1 = this.N0();
        if (var1 == null) {
        } else {
            MediaMetadataCompat var2 = var1.d();
            if (var2 == null) {
            } else {
                String var3 = var2.j("__SOURCE__");
                if (var3 == null) {
                } else {
                    Uri var4 = Uri.parse(var3);
                    String var5 = var4.getPath();
                    String var6 = x.h(var5);
                    if (var6 != null) { break; }
                }
            }
        }
        return;
        String var7 = h1.h(var5);
        w.n0(this, var7, var6, var4);
        a var8 = a.i();
        a$b var9 = var8.m("menu_music_player", "share");
        a$b var10 = var9.c("loc", "music_player");
        a$b var11 = var10.c("type", "file");
        var11.e();
        return;
    }

    public static void l0(FullScreenPlayerActivity p0) {
        p0.W0();
        return;
    }

    private void l1() {
        if (this.d1 != null) {
            boolean var1 = this.d1.cancel(false);
        }
        return;
    }

    public static TextView m0(FullScreenPlayerActivity p0) {
        return p0.G0;
    }

    private void m1() {
        this.g1((this.a1 ^ this.a1));
        return;
    }

    public static View n0(FullScreenPlayerActivity p0) {
        return p0.Y;
    }

    private void n1() {
        if (this.a1) {
            this.I0.setVisibility(0);
            this.J0.setImageResource(2131231122);
            String var1 = this.getString(2131952259);
            this.J0.setContentDescription(var1);
            return;
        }
        this.I0.setVisibility(8);
        this.J0.setImageResource(2131231146);
        String var2 = this.getString(2131952274);
        this.J0.setContentDescription(var2);
        return;
    }

    public static void o0(FullScreenPlayerActivity p0, boolean p1) {
        p0.J0(p1);
        return;
    }

    private void o1(MediaMetadataCompat p0) {
        if (p0 == null) {
            return;
        }
        new Object[1][0] = "updateDuration called ";
        b.a(FullScreenPlayerActivity.m1, new Object[1]);
        long var1 = p0.f("android.media.metadata.DURATION");
        this.T0 = var1;
        this.h1(-1L, new Object[1]);
        this.t0.setMax(p0);
        String var2 = DateUtils.formatElapsedTime(new Object[1], "updateDuration called ");
        this.s0.setText(var2);
        return;
    }

    public static int p0(FullScreenPlayerActivity p0) {
        return p0.X0;
    }

    private void p1(Intent p0) {
        if (p0 != null) {
            Parcelable var1 = p0.getParcelableExtra("com.example.android.uamp.CURRENT_MEDIA_DESCRIPTION");
            if (var1 != null) {
                this.r1(var1);
            }
        }
        return;
    }

    public static boolean q0(FullScreenPlayerActivity p0) {
        boolean var1 = p0.D0();
        return var1;
    }

    private void q1(int p0) {
        if (this.x0 == null) {
            return;
        }
        if (p0 < 400) {
            ViewGroup$LayoutParams var1 = this.x0.getLayoutParams();
            var1.addRule(2, 2131362078);
            this.x0.setLayoutParams(var1);
            return;
        }
        ViewGroup$LayoutParams var2 = this.x0.getLayoutParams();
        var2.addRule(2, 2131361994);
        this.x0.setLayoutParams(var2);
        return;
    }

    public static long r0(FullScreenPlayerActivity p0) {
        return p0.U0;
    }

    private void r1(MediaDescriptionCompat p0) {
        if (p0 == null) {
            return;
        }
        new Object[1][0] = "updateMediaDescription called ";
        b.a(FullScreenPlayerActivity.m1, new Object[1]);
        CharSequence var1 = p0.b();
        this.u0.setText(var1);
        CharSequence var2 = p0.j();
        this.v0.setText(var2);
        CharSequence var3 = p0.i();
        this.w0.setText(var3);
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
        if (p0 == null) {
            return;
        }
        this.e1 = p0;
        int var1 = p0.l();
        if (var1 != 0) {
            if (var1 != 1) {
                if (var1 != 2) {
                    if (var1 != 3) {
                        if (var1 != 6) {
                            if (var1 != 7) {
                                if (var1 == 8) { break; }
                                int var2 = p0.l();
                                Integer var3 = Integer.valueOf(var2);
                                new Object[2][0] = "Unhandled state ";
                                new Object[2][1] = var3;
                                b.a(FullScreenPlayerActivity.m1, new Object[2]);
                            } else {
                                this.z0.setVisibility(0);
                                this.q0.setVisibility(0);
                                this.q0.setImageDrawable(this.B0);
                                String var4 = this.getString(2131952522);
                                this.q0.setContentDescription(var4);
                                this.y0.setVisibility(4);
                                boolean var5 = j.o(this);
                                if (!var5) { break; }
                                StringBuilder var6 = new StringBuilder();
                                String var7 = this.getString(2131951934);
                                var6.append(var7);
                                var6.append(" : ");
                                CharSequence var8 = p0.d();
                                var6.append(var8);
                                String var9 = var6.toString();
                                this.x0.setText(var9);
                                this.x0.setText(2131951934);
                                this.l1();
                                this.q0.setVisibility(0);
                                this.q0.setImageDrawable(this.A0);
                                String var10 = this.getString(2131952521);
                                this.q0.setContentDescription(var10);
                                this.y0.setVisibility(0);
                                this.x0.setText(2131952151);
                                this.l1();
                                this.q0.setVisibility(0);
                                this.q0.setImageDrawable(this.A0);
                                String var11 = this.getString(2131952521);
                                this.q0.setContentDescription(var11);
                                this.z0.setVisibility(0);
                                this.y0.setVisibility(4);
                                this.x0.setText("");
                                this.d1();
                                this.z0.setVisibility(0);
                                this.q0.setVisibility(0);
                                this.q0.setImageDrawable(this.B0);
                                String var12 = this.getString(2131952522);
                                this.q0.setContentDescription(var12);
                                this.y0.setVisibility(4);
                                this.x0.setText("");
                                this.l1();
                                this.z0.setVisibility(0);
                                this.q0.setVisibility(0);
                                this.q0.setImageDrawable(this.B0);
                                String var13 = this.getString(2131952522);
                                this.q0.setContentDescription(var13);
                                this.y0.setVisibility(4);
                                this.x0.setText("");
                                this.l1();
                                this.b1();
                            }
                        }
                    }
                }
            }
        }
        long var14 = p0.b();
        if (r7 == 0) {
        } else {
        }
        this.p0.setVisibility(0);
        long var15 = p0.b();
        if (p0 == null) {
        } else {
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
        if (var1 == null) {
        } else {
            Bundle var2 = var1.b();
        }
        if (var2 == null) {
        } else {
            int var3 = var2.getInt("file.manager.music.player.QUEUE_SIZE", 0);
        }
        if (var2 == null) {
        } else {
            int var4 = var2.getInt("file.manager.music.player.QUEUE_POSITION", 0);
        }
        if (var3 > 1) {
        } else {
        }
        if (var1 != null) {
            int var5 = var1.g();
            boolean var6 = d.f(var5);
            if (!var6) {
                if (var4 > 0) {
                    if (var4 == var3) {
                    } else {
                    }
                }
            }
        }
        if (0 != 0) {
            if (0 == 0) {
            }
        }
        this.p0.setEnabled(true);
        if (1 != 0) {
        } else {
        }
        this.p0.setAlpha(1056964608);
        this.o0.setEnabled(false);
        if (0 != 0) {
        }
        this.o0.setAlpha(1065353216);
        return;
    }

    public static long v0(FullScreenPlayerActivity p0, long p1) {
        p0.V0 = p1;
        return p1;
    }

    private void v1() {
        if (this.e1 == null) {
            return;
        }
        long var1 = this.M0();
        this.t0.setProgress(r3);
        this.h1(var1, r1);
        return;
    }

    public static void w0(FullScreenPlayerActivity p0) {
        p0.Y0();
        return;
    }

    private void w1(Bundle p0) {
        this.u1();
        a var1 = this.getSupportActionBar();
        if (var1 == null) {
            return;
        }
        if (p0 == null) {
        } else {
            int var2 = p0.getInt("file.manager.music.player.QUEUE_POSITION", -1);
        }
        if (p0 == null) {
        } else {
            int var3 = p0.getInt("file.manager.music.player.QUEUE_SIZE", -1);
        }
        if (var2 > 0) {
            if (var3 > 0) {
                Resources var4 = this.getResources();
                Integer var5 = Integer.valueOf(var2);
                Integer var6 = Integer.valueOf(var3);
                new Object[2][0] = var5;
                new Object[2][1] = var6;
                String var7 = var4.getString(2131952518, new Object[2]);
            } else {
            }
        }
        a var8 = this.getSupportActionBar();
        var8.z(null);
        this.A1();
        return;
    }

    public static void x0(FullScreenPlayerActivity p0, MediaMetadataCompat p1) {
        p0.o1(p1);
        return;
    }

    private void x1(int p0) {
        if (p0 == 1) {
            this.n0.setImageDrawable(this.D0);
            this.n0.setAlpha(1065353216);
        } else {
            if (p0 == 2) {
                this.n0.setImageDrawable(this.C0);
                this.n0.setAlpha(1065353216);
            } else {
                if (p0 == 3) {
                    this.n0.setImageDrawable(this.E0);
                    this.n0.setAlpha(1065353216);
                } else {
                    this.n0.setImageDrawable(this.C0);
                    this.n0.setAlpha(1051931443);
                }
            }
        }
        boolean var1 = t.a();
        if (var1) {
            if (p0 == 1) {
                String var2 = this.getString(2131952561);
                this.n0.setStateDescription(var2);
                return;
            }
            if (p0 == 2) {
                String var3 = this.getString(2131952557);
                this.n0.setStateDescription(var3);
                return;
            }
            if (p0 == 3) {
                String var4 = this.getString(2131952559);
                this.n0.setStateDescription(var4);
                return;
            }
            String var5 = this.getString(2131952558);
            this.n0.setStateDescription(var5);
        }
        return;
    }

    public static void y0(FullScreenPlayerActivity p0) {
        p0.u1();
        return;
    }

    private void y1(int p0) {
        if (p0 == 1) {
            this.Z.setAlpha(1065353216);
        } else {
            this.Z.setAlpha(1051931443);
        }
        boolean var1 = t.a();
        if (var1) {
            if (p0 == 1) {
                String var2 = this.getString(2131952627);
                this.Z.setStateDescription(var2);
                return;
            }
            String var3 = this.getString(2131952626);
            this.Z.setStateDescription(var3);
        }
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
        if (var1 == null) {
        } else {
            a var2 = this.getSupportActionBar();
            String var3 = q1.p0(this);
            var2.B(var3);
            int var4 = this.q.getChildCount();
            if (0 < var4) {
                View var5 = this.q.getChildAt(0);
                if ((var5 instanceof TextView)) {
                    boolean var6 = this.U0();
                    if (!var6) {
                    } else {
                    }
                    var5.setOnClickListener(null);
                    var5.setClickable((r3 ^ var6));
                }
                continue;
            }
        }
        return;
    }

    public boolean I0(int p0, KeyEvent p1) {
        boolean var1 = FullScreenPlayerActivity.S0(p0);
        if (!var1) {
            return false;
        }
        MediaControllerCompat var2 = this.N0();
        if (var2 == null) {
            return false;
        }
        MediaControllerCompat$e var3 = var2.j();
        if (var3 == null) {
            return false;
        }
        if (p0 == 90) {
            this.J0(true);
        } else {
            if (p0 == 89) {
                this.J0(false);
            } else {
                int var4 = p1.getRepeatCount();
                if (var4 == 0) {
                    if (p0 != 79) {
                        if (p0 != 85) {
                            if (p0 != 87) {
                                if (p0 == 88) { break; }
                                if (p0 == 126) { break; }
                                if (p0 == 127) { break; }
                                this.H0(var2, true, false);
                                this.H0(var2, false, true);
                                boolean var5 = this.F0();
                                if (!var5) { break; }
                                var3.k();
                            } else {
                                boolean var6 = this.E0();
                                if (!var6) { break; }
                                var3.j();
                                this.H0(var2, false, false);
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public void a1() {
        Intent var1 = this.getIntent();
        var1.removeExtra("extra_temp_file_path");
        Intent var2 = this.getIntent();
        var2.removeExtra("extra_temp_file_type");
        this.g1 = null;
        this.h1 = null;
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
        a var1 = this.getSupportActionBar();
        if (var1 != null) {
            a var2 = this.getSupportActionBar();
            var2.r(true);
            a var3 = this.getSupportActionBar();
            var3.B("");
        }
        this.A1();
        View var4 = this.findViewById(2131362687);
        this.Y = var4;
        View var5 = this.findViewById(2131361915);
        this.F0 = var5;
        View var6 = this.findViewById(2131362174);
        this.G0 = var6;
        Drawable var7 = a.c(this, 2131231201);
        this.A0 = var7;
        Drawable var8 = a.c(this, 2131231209);
        this.B0 = var8;
        Drawable var9 = a.c(this, 2131231222);
        this.C0 = var9;
        Drawable var10 = a.c(this, 2131231223);
        this.D0 = var10;
        Drawable var11 = a.c(this, 2131231212);
        this.E0 = var11;
        View var12 = this.findViewById(2131362731);
        this.q0 = var12;
        View var13 = this.findViewById(2131362636);
        this.p0 = var13;
        View var14 = this.findViewById(2131362771);
        this.o0 = var14;
        View var15 = this.findViewById(2131362895);
        this.Z = var15;
        View var16 = this.findViewById(2131362793);
        this.n0 = var16;
        View var17 = this.findViewById(2131362946);
        this.r0 = var17;
        View var18 = this.findViewById(2131362199);
        this.s0 = var18;
        View var19 = this.findViewById(2131362839);
        this.t0 = var19;
        View var20 = this.findViewById(2131362466);
        this.u0 = var20;
        View var21 = this.findViewById(2131362467);
        this.v0 = var21;
        View var22 = this.findViewById(2131362468);
        this.w0 = var22;
        View var23 = this.findViewById(2131362469);
        this.x0 = var23;
        View var24 = this.findViewById(2131362804);
        this.L0 = var24;
        View var25 = this.findViewById(2131362281);
        this.M0 = var25;
        View var26 = this.findViewById(2131362774);
        this.y0 = var26;
        View var27 = this.findViewById(2131362078);
        this.z0 = var27;
        View var28 = this.findViewById(2131362099);
        this.H0 = var28;
        var28.setPromptId(2131952523);
        View var29 = this.findViewById(2131362072);
        this.I0 = var29;
        View var30 = this.findViewById(2131362101);
        this.J0 = var30;
        View var31 = this.findViewById(2131362031);
        this.K0 = var31;
        boolean var32 = t.Q();
        if (!var32) {
            this.H0.setVisibility(4);
        }
        this.O0();
        this.P0();
        if (p0 == null) {
            Intent var33 = this.getIntent();
            this.p1(var33);
        }
        ComponentName var34 = new ComponentName(this, MusicService.class);
        MediaBrowserCompat var35 = new MediaBrowserCompat(this, var34, this.k1, null);
        this.S0 = var35;
        x1 var36 = new x1(this);
        this.f1 = var36;
        var36.m(null);
        Intent var37 = this.getIntent();
        String var38 = var37.getStringExtra("extra_temp_file_path");
        Intent var39 = this.getIntent();
        String var40 = var39.getStringExtra("extra_temp_file_type");
        this.h1 = var40;
        if (var38 != null) {
            File var41 = new File(var38);
            String var42 = var41.getName();
            q1.M1(this, var42);
            f var43 = f.k(this);
            boolean var44 = var41.exists();
            if (var44) {
                this.g1 = var41;
                this.A1();
                this.c1(var41);
                return;
            }
            Toast var45 = Toast.makeText(this, 2131951941, 1);
            var45.show();
            this.finish();
        }
        return;
    }

    public boolean onCreateOptionsMenu(Menu p0) {
        boolean var1 = super.onCreateOptionsMenu(p0);
        MenuInflater var2 = this.getMenuInflater();
        var2.inflate(2131689492, p0);
        if ((p0 instanceof f)) {
            p0.b0(true);
        }
        return true;
    }

    public void onDestroy() {
        this.P0.c();
        this.N0 = null;
        this.O0 = null;
        this.Q0 = false;
        super.onDestroy();
        this.l1();
        this.c1.shutdown();
        if (this.g1 != null) {
            MediaControllerCompat var1 = this.N0();
            if (var1 != null) {
                MediaControllerCompat$e var2 = var1.j();
                var2.m();
            }
            if (!this.i1) {
                boolean var3 = this.g1.delete();
            }
        }
        return;
    }

    public boolean onKeyDown(int p0, KeyEvent p1) {
        boolean var1 = this.I0(p0, p1);
        if (!var1) {
            boolean var2 = super.onKeyDown(p0, p1);
            if (var2) {
            } else {
                return false;
            }
        }
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem p0) {
        int var1 = p0.getItemId();
        switch (var1) { /* cases omitted */ }
        boolean var2 = super.onOptionsItemSelected(p0);
        return var2;
        this.k1();
        return true;
        if (this.g1 != null) {
            this.i1 = true;
            Uri var3 = Uri.fromFile(this.g1);
            w.v0(this, var3, this.h1);
            this.finish();
        } else {
            Toast var4 = Toast.makeText(this, 2131951934, 1);
            var4.show();
        }
        return true;
        q1.G1(this);
        return true;
        Intent var5 = new Intent("android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL");
        int var6 = b.N();
        if (var6 != 0) {
            int var7 = b.N();
            Intent var8 = var5.putExtra("android.media.extra.AUDIO_SESSION", var7);
        }
        w.t0(this, var5, 1020);
        Toast var9 = Toast.makeText(this, 2131951934, 1);
        var9.show();
        return true;
        this.finish();
        return true;
    }

    public boolean onPrepareOptionsMenu(Menu p0) {
        MediaControllerCompat var1 = this.N0();
        if (var1 == null) {
        } else {
            MediaMetadataCompat var2 = var1.d();
            if (var2 == null) {
                continue;
            }
            String var3 = var2.j("__SOURCE__");
            if (var3 == null) {
                continue;
            }
        }
        MenuItem var4 = p0.findItem(2131362549);
        if (var4 != null) {
            if (var1 != null) {
                MediaMetadataCompat var5 = var1.d();
                if (var5 != null) {
                    boolean var6 = this.U0();
                    if (var6) {
                    } else {
                        MenuItem var7 = var4.setVisible(true);
                    }
                }
            }
            MenuItem var8 = var4.setVisible(false);
        }
        MenuItem var9 = p0.findItem(2131362569);
        if (var9 != null) {
            if (0 == 0) {
                boolean var10 = this.U0();
                if (var10) {
                } else {
                    boolean var11 = b.o(var3);
                    if (var11) {
                        MenuItem var12 = var9.setVisible(true);
                    } else {
                        MenuItem var13 = var9.setVisible(false);
                        MenuItem var14 = var9.setVisible(false);
                    }
                }
            }
        }
        MenuItem var15 = p0.findItem(2131362533);
        if (var15 != null) {
            Intent var16 = new Intent("android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL");
            if (0 == 0) {
                boolean var17 = this.U0();
                if (var17) {
                } else {
                    PackageManager var18 = this.getPackageManager();
                    ComponentName var19 = var16.resolveActivity(var18);
                    if (var19 != null) {
                        MenuItem var20 = var15.setVisible(true);
                    } else {
                        MenuItem var21 = var15.setVisible(false);
                        MenuItem var22 = var15.setVisible(false);
                    }
                }
            }
        }
        MenuItem var23 = p0.findItem(2131362559);
        if (var23 != null) {
            if (0 != 0) {
                MenuItem var24 = var23.setVisible(false);
            } else {
                boolean var25 = this.U0();
                if (var25) {
                    MenuItem var26 = var23.setVisible(true);
                } else {
                    MenuItem var27 = var23.setVisible(false);
                }
            }
        }
        boolean var28 = super.onPrepareOptionsMenu(p0);
        return var28;
    }

    public void onStart() {
        super.onStart();
        if (this.S0 != null) {
            this.S0.a();
            b var2 = c.h();
            b var3 = var2.f();
            b var4 = var3.b("MEDIA BROWSER CONNECT IN FULL PLAYER");
            b var5 = var4.l(var1);
            StringBuilder var6 = new StringBuilder("connected:");
            boolean var7 = this.S0.d();
            var6.append(var7);
            String var8 = var6.toString();
            b var9 = var5.g(var8);
            var9.h();
        }
        boolean var10 = t.R1();
        if (var10) {
            Window var11 = this.getWindow();
            h.s(var11, -16777216);
            Window var12 = this.getWindow();
            h.r(var12, -16777216);
        }
        return;
    }

    public void onStop() {
        super.onStop();
        if (this.S0 != null) {
            this.S0.b();
        }
        MediaControllerCompat var1 = this.N0();
        if (var1 != null) {
            MediaControllerCompat var2 = this.N0();
            var2.n(this.j1);
        }
        return;
    }

    public void w(int p0, int p1) {
        this.q1(p1);
        return;
    }
}
