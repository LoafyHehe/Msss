// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.musicplayer.PlaybackControlsFragment (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import ax.l6.i;
import ax.la.a;
import com.alphainventor.filemanager.widget.TouchExclusionSeekBar;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

public class PlaybackControlsFragment extends Fragment {

    private static final String P1;
    private boolean A1;
    private boolean B1;
    private String C1;
    private String D1;
    private PlaybackStateCompat E1;
    private final Handler F1;
    private final ScheduledExecutorService G1;
    private ScheduledFuture H1;
    private boolean I1;
    private boolean J1;
    private boolean K1;
    private final MediaControllerCompat$a L1;
    private final View$OnClickListener M1;
    private final View$OnClickListener N1;
    private final Runnable O1;
    private View l1;
    private View m1;
    private ImageButton n1;
    private ImageButton o1;
    private TextView p1;
    private TextView q1;
    private TextView r1;
    private ImageView s1;
    private View t1;
    private String u1;
    private String v1;
    private final a w1;
    private boolean x1;
    private ProgressBar y1;
    private TouchExclusionSeekBar z1;

    static {
        String var1 = b.f(PlaybackControlsFragment.class);
        PlaybackControlsFragment.P1 = var1;
        return;
    }

    public PlaybackControlsFragment() {
        super();
        a var2 = new a();
        this.w1 = var2;
        Looper var4 = Looper.getMainLooper();
        Handler var5 = new Handler(var4);
        this.F1 = var5;
        ScheduledExecutorService var7 = Executors.newSingleThreadScheduledExecutor();
        this.G1 = var7;
        PlaybackControlsFragment$b var9 = new PlaybackControlsFragment$b(this);
        this.L1 = var9;
        PlaybackControlsFragment$g var11 = new PlaybackControlsFragment$g(this);
        this.M1 = var11;
        PlaybackControlsFragment$h var13 = new PlaybackControlsFragment$h(this);
        this.N1 = var13;
        PlaybackControlsFragment$j var15 = new PlaybackControlsFragment$j(this);
        this.O1 = var15;
        return;
    }

    private void A3() {
        n var1 = this.h0();
        MediaControllerCompat var2 = var1.l0();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 12]
        }
        MediaControllerCompat$e var6 = var2.j();
        var6.a();
        this.J3();
        a var9 = a.i();
        a$b var10 = var9.m("menu_music_player", "pause");
        a$b var11 = var10.c("loc", "playback_control");
        var11.e();
        return;
    }

    private void B3() {
        n var1 = this.h0();
        MediaControllerCompat var2 = var1.l0();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 12]
        }
        MediaControllerCompat$e var6 = var2.j();
        var6.b();
        this.C3();
        a var9 = a.i();
        a$b var10 = var9.m("menu_music_player", "play");
        a$b var11 = var10.c("loc", "playback_control");
        var11.e();
        return;
    }

    private void C3() {
        this.J3();
        boolean var2 = this.G1.isShutdown();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 21]
        }
        PlaybackControlsFragment$a var6 = new PlaybackControlsFragment$a(this);
        ScheduledFuture var7 = this.G1.scheduleAtFixedRate(var6, 100L, r4, 1000L, r6, TimeUnit.MILLISECONDS);
        this.H1 = var7;
        return;
    }

    private void D3(int p0) {
        MediaControllerCompat var1 = this.p3();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 57]
        }
        int var5 = this.z1.getVisibility();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        MediaControllerCompat$e var9 = var1.j();
        var9.e(r3, r4);
        PlaybackStateCompat$d var11 = new PlaybackStateCompat$d(this.E1);
        int var12 = this.E1.l();
        float var13 = this.E1.i();
        long var14 = SystemClock.elapsedRealtime();
        PlaybackStateCompat$d var15 = var11.g(var12, r3, r4, var13, var14, r7);
        PlaybackStateCompat var16 = var15.a();
        this.E1 = var16;
        this.y1.setProgress(p0);
        return;
    }

    private void F3() {
        View var1 = this.l1.findViewById(2131362894);
        View var2 = this.l1.findViewById(2131362749);
        new View[4][0] = var1;
        new View[4][1] = var2;
        new View[4][2] = this.n1;
        new View[4][3] = this.o1;
        this.z1.setExcludedViews(new View[4]);
        u1 var8 = new u1(this);
        this.l1.addOnLayoutChangeListener(var8);
        v1 var10 = new v1(this);
        this.z1.setOnTouchListener(var10);
        PlaybackControlsFragment$i var12 = new PlaybackControlsFragment$i(this);
        this.z1.setOnSeekBarChangeListener(var12);
        return;
    }

    private void G3() {
        n var1 = this.h0();
        if ((var1 instanceof e) == null || (var1 instanceof e) == 0) {
            // jump to target [offset 11]
        }
        n var5 = this.h0();
        q1.H1(var5);
        return;
    }

    private void I3() {
        n var1 = this.h0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        n var6 = this.h0();
        Intent var7 = new Intent(var6, FullScreenPlayerActivity.class);
        Intent var8 = var7.setFlags(536870912);
        MediaControllerCompat var9 = var1.l0();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 43]
        }
        MediaMetadataCompat var13 = var9.d();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        MediaMetadataCompat var17 = var9.d();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 11]
        }
        MediaDescriptionCompat var21 = var17.e();
        Intent var22 = var7.putExtra("com.example.android.uamp.CURRENT_MEDIA_DESCRIPTION", var21);
        this.H2(var7);
        a var24 = a.i();
        a$b var25 = var24.m("menu_music_player", "fullscreen");
        var25.e();
        return;
        this.G3();
        return;
    }

    private void J3() {
        if (this.H1 == null || this.H1 == 0) {
            // jump to target [offset 6]
        }
        boolean var4 = this.H1.cancel(0);
        return;
    }

    private void K3(MediaMetadataCompat p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return;
        new Object[1][0] = "updateDuration called ";
        b.a(PlaybackControlsFragment.P1, new Object[1]);
        long var7 = p0.f("android.media.metadata.DURATION");
        long var8 = Math.max(0L, 0, var7, new Object[1]);
        long var9 = Math.min(2147483647L, 0, var8, new Object[1]);
        this.y1.setMax(p0);
        this.z1.setMax(p0);
        this.M3();
        return;
    }

    private void L3() {
        if (this.E1 == null || this.E1 == 0) {
            // jump to target [offset 89]
        }
        if (this.A1 == null || this.A1 == 0) {
            // jump to target [offset 3]
        }
        long var7 = this.E1.k();
        int var8 = this.E1.l();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 44]
        }
        int var12 = this.E1.l();
        if (var12 == 2) {
            // jump to target [offset 35]
        }
        int var16 = this.E1.l();
        if (var16 == 1) {
            // jump to target [offset 26]
        }
        long var20 = SystemClock.elapsedRealtime();
        long var21 = this.E1.f();
        float var22 = this.E1.i();
        int var23 = this.y1.getMax();
        long var24 = Math.max(0L, r5, var7, this.A1);
        long var25 = Math.min(var23, 1, var24, this.A1);
        this.y1.setProgress(this.A1);
        this.z1.setProgress(this.A1);
        return;
    }

    private void M3() {
        if (this.z1 != null && this.z1 != 0) {
            // jump to target [offset 4]
        }
        if (this.J1 == null || this.J1 == 0) {
            // jump to target [offset 7]
        }
        int var7 = this.z1.getPaddingLeft();
        ViewGroup$LayoutParams var8 = this.y1.getLayoutParams();
        int var9 = var8.getMarginStart();
        if (var9 != 0) {
            // jump to target [offset 8]
        }
        int var13 = var8.getMarginEnd();
        if (var13 == 0) {
            // jump to target [offset 13]
        }
        var8.setMarginStart(0);
        var8.setMarginEnd(0);
        this.y1.setLayoutParams(var8);
        if (this.J1 == null || this.J1 == 0) {
            // jump to target [offset 42]
        }
        if (this.K1 == null || this.K1 == 0) {
            // jump to target [offset 38]
        }
        int var26 = this.y1.getMax();
        if (var26 <= 0) {
            // jump to target [offset 30]
        }
        if (this.E1 == null || this.E1 == 0) {
            // jump to target [offset 26]
        }
        int var33 = this.E1.l();
        if (var33 == 7) {
            // jump to target [offset 19]
        }
        long var37 = this.E1.b();
        if (this.E1 == null || this.E1 == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        this.z1.setVisibility(8);
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        this.y1.setImportantForAccessibility(0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 15]
        }
        this.B1 = 1;
        this.A1 = 0;
        ViewParent var54 = this.z1.getParent();
        var54.requestDisallowInterceptTouchEvent(0);
        return;
    }

    public static boolean N2(PlaybackControlsFragment p0, View p1, MotionEvent p2) {
        boolean var1 = p0.u3(p1, p2);
        return var1;
    }

    private void N3() {
        boolean var1 = this.r3();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        if (this.K1 != null && this.K1 != 0) {
            // jump to target [offset 5]
        }
        this.m1.setVisibility(0);
        this.M3();
        return;
    }

    public static void O2(PlaybackControlsFragment p0, String p1, Bitmap p2) {
        p0.s3(p1, p2);
        return;
    }

    public static void P2(PlaybackControlsFragment p0, View p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9) {
        p0.t3(p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    private void P3() {
        this.R3();
        if (this.l1 == null || this.l1 == 0) {
            // jump to target [offset 136]
        }
        Context var5 = this.a();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 4]
        }
        View var9 = this.l1.findViewById(2131362086);
        Context var10 = this.a();
        c var11 = c.h(var10);
        String var12 = var11.f();
        Context var13 = this.a();
        String var14 = q1.p0(var13);
        var9.setText(var14);
        int var16 = g.a(var12);
        var9.setCompoundDrawablesRelativeWithIntrinsicBounds(var16, 0, 0, 0);
        View var18 = this.l1.findViewById(2131362749);
        n var19 = this.h0();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 4]
        }
        n var23 = this.h0();
        MediaControllerCompat var24 = MediaControllerCompat.c(var23);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 3]
        }
        Bundle var28 = var24.b();
        if (var28 != null && var28 != 0) {
            // jump to target [offset 4]
        }
        int var32 = var28.getInt("file.manager.music.player.QUEUE_POSITION", 0);
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        int var36 = var28.getInt("file.manager.music.player.QUEUE_SIZE", 0);
        if (var32 <= 0) {
            // jump to target [offset 25]
        }
        if (var36 <= 0) {
            // jump to target [offset 23]
        }
        StringBuilder var43 = new StringBuilder();
        StringBuilder var44 = var43.append(var32);
        StringBuilder var45 = var43.append("/");
        StringBuilder var46 = var43.append(var36);
        String var47 = var43.toString();
        var18.setText("");
        return;
    }

    public static void Q2(PlaybackControlsFragment p0) {
        p0.P3();
        return;
    }

    private void Q3() {
        n var1 = this.h0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        n var6 = this.h0();
        MediaControllerCompat var7 = var6.l0();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 35]
        }
        MediaMetadataCompat var11 = var7.d();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 29]
        }
        MediaMetadataCompat var15 = var7.d();
        MediaDescriptionCompat var16 = var15.e();
        String var17 = var16.f();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 15]
        }
        CharSequence var21 = var16.j();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 9]
        }
        this.t1.setVisibility(0);
        return;
        this.t1.setVisibility(8);
        return;
    }

    public static String R2() {
        return PlaybackControlsFragment.P1;
    }

    private void R3() {
        if (this.o1 == null || this.o1 == 0) {
            // jump to target [offset 24]
        }
        Context var4 = this.a();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        boolean var8 = this.q3();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 4]
        }
        this.o1.setVisibility(8);
        return;
    }

    public static void S2(PlaybackControlsFragment p0) {
        p0.A3();
        return;
    }

    public static ProgressBar T2(PlaybackControlsFragment p0) {
        return p0.y1;
    }

    public static boolean U2(PlaybackControlsFragment p0) {
        return p0.A1;
    }

    public static boolean V2(PlaybackControlsFragment p0, boolean p1) {
        p0.A1 = p1;
        return p1;
    }

    public static void W2(PlaybackControlsFragment p0, int p1) {
        p0.D3(p1);
        return;
    }

    public static MediaControllerCompat X2(PlaybackControlsFragment p0) {
        MediaControllerCompat var1 = p0.p3();
        return var1;
    }

    public static String Y2(PlaybackControlsFragment p0) {
        return p0.C1;
    }

    public static String Z2(PlaybackControlsFragment p0, String p1) {
        p0.C1 = p1;
        return p1;
    }

    public static String a3(PlaybackControlsFragment p0) {
        return p0.D1;
    }

    public static String b3(PlaybackControlsFragment p0, String p1) {
        p0.D1 = p1;
        return p1;
    }

    public static boolean c3(PlaybackControlsFragment p0) {
        return p0.B1;
    }

    public static void d3(PlaybackControlsFragment p0) {
        p0.L3();
        return;
    }

    public static Runnable e3(PlaybackControlsFragment p0) {
        return p0.O1;
    }

    public static void f3(PlaybackControlsFragment p0, PlaybackStateCompat p1, boolean p2) {
        p0.y3(p1, p2);
        return;
    }

    public static Handler g3(PlaybackControlsFragment p0) {
        return p0.F1;
    }

    public static void h3(PlaybackControlsFragment p0, MediaMetadataCompat p1) {
        p0.x3(p1);
        return;
    }

    public static void i3(PlaybackControlsFragment p0) {
        p0.G3();
        return;
    }

    public static void j3(PlaybackControlsFragment p0) {
        p0.I3();
        return;
    }

    public static String k3(PlaybackControlsFragment p0) {
        return p0.u1;
    }

    public static String l3(PlaybackControlsFragment p0) {
        return p0.v1;
    }

    public static ImageView m3(PlaybackControlsFragment p0) {
        return p0.s1;
    }

    public static void n3(PlaybackControlsFragment p0) {
        p0.B3();
        return;
    }

    private void o3(a p0, String p1, String p2) {
        Context var1 = this.a();
        Context var2 = var1.getApplicationContext();
        PlaybackControlsFragment$f var3 = new PlaybackControlsFragment$f(this, p2);
        p0.m(var2, p1, p2, var3);
        return;
    }

    private MediaControllerCompat p3() {
        n var1 = this.h0();
        if ((var1 instanceof c) == null || (var1 instanceof c) == 0) {
            // jump to target [offset 13]
        }
        n var5 = this.h0();
        MediaControllerCompat var6 = var5.l0();
        return var6;
        return 0;
    }

    private boolean q3() {
        n var1 = this.h0();
        if ((var1 instanceof c) != null && (var1 instanceof c) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        n var6 = this.h0();
        j var7 = var6.i0();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 12]
        }
        i var11 = var7.D3();
        if (var11 != i.I0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void s3(String p0, Bitmap p1) {
        if (this.u1 != null && this.u1 != 0) {
            // jump to target [offset 18]
        }
        boolean var4 = TextUtils.equals(p0, this.v1);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 10]
        }
        this.x1 = 1;
        this.s1.setImageBitmap(p1);
        return;
    }

    private void t3(View p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8) {
        int var1 = this.m1.getTop();
        int var2 = this.y1.getTop();
        int var3 = this.y1.getHeight();
        int var4 = this.z1.getHeight();
        this.z1.setY(var3);
        return;
    }

    private boolean u3(View p0, MotionEvent p1) {
        int var1 = p1.getActionMasked();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 12]
        }
        this.B1 = 0;
        ViewParent var6 = p0.getParent();
        var6.requestDisallowInterceptTouchEvent(1);
        int var8 = p1.getActionMasked();
        if (var8 != 3) {
            // jump to target [offset 12]
        }
        this.B1 = 1;
        ViewParent var13 = var6.getParent();
        var13.requestDisallowInterceptTouchEvent(0);
        int var15 = p1.getActionMasked();
        if (var15 != 1) {
            // jump to target [offset 9]
        }
        ViewParent var19 = var13.getParent();
        var19.requestDisallowInterceptTouchEvent(0);
        return 0;
    }

    private void x3(MediaMetadataCompat p0) {
        new Object[2][0] = "onMetadataChanged ";
        new Object[2][1] = p0;
        b.a(PlaybackControlsFragment.P1, new Object[2]);
        n var4 = this.h0();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 12]
        }
        new Object[1][0] = "onMetadataChanged called when getActivity null,this should not happen if the callback was properly unregistered. Ignoring.";
        b.j(PlaybackControlsFragment.P1, new Object[1]);
        return;
        if (new Object[1] == null || new Object[1] == 0) {
            // jump to target [offset 3]
        }
        this.K1 = 0;
        this.N3();
        if (new Object[1] != null && new Object[1] != 0) {
            // jump to target [offset 74]
        }
        this.w1.c();
        this.v1 = 0;
        this.x1 = 0;
        this.u1 = 0;
        this.J3();
        this.t1.setVisibility(8);
        this.n1.setImageResource(2131231209);
        String var26 = this.O0(2131952522);
        this.n1.setContentDescription(var26);
        this.p1.setText(2131952461);
        this.q1.setText("");
        this.r1.setText("");
        this.s1.setImageResource(2131231132);
        this.y1.setProgress(0);
        return;
        if (this.E1 == null || this.E1 == 0) {
            // jump to target [offset 11]
        }
        int var37 = this.E1.l();
        if (var37 != null && var37 != 0) {
            // jump to target [offset 5]
        }
        this.Q3();
        MediaDescriptionCompat var42 = h.b(this.y1);
        CharSequence var43 = var42.j();
        this.p1.setText(var43);
        boolean var45 = this.l1.isAccessibilityFocused();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 11]
        }
        CharSequence var49 = var42.j();
        this.l1.announceForAccessibility(var49);
        CharSequence var51 = var42.i();
        this.q1.setText(var51);
        this.K3(this.y1);
        this.L3();
        Uri var55 = var42.d();
        if (var55 == null || var55 == 0) {
            // jump to target [offset 11]
        }
        Uri var59 = var42.d();
        String var60 = var59.toString();
        String var61 = var42.f();
        if (this.x1 == null || this.x1 == 0) {
            // jump to target [offset 11]
        }
        boolean var65 = TextUtils.equals(var61, this.v1);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 3]
        }
        boolean var69 = TextUtils.equals("", this.u1);
        if (var69 == null || var69 == 0) {
            // jump to target [offset 12]
        }
        boolean var73 = TextUtils.equals(var61, this.v1);
        if (var73 != null && var73 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.w1.c();
        this.x1 = 0;
        this.v1 = var61;
        this.u1 = "";
        Bitmap var82 = var42.c();
        a var83 = a.r();
        if (var82 != null && var82 != 0) {
            // jump to target [offset 8]
        }
        Bitmap var87 = var83.s(this.u1);
        if (var87 == null || var87 == 0) {
            // jump to target [offset 6]
        }
        this.s1.setImageBitmap(var87);
        return;
        this.s1.setImageBitmap("");
        if ("" != null && "" != 0) {
            // jump to target [offset 22]
        }
        this.s1.setImageResource(2131231132);
        Context var98 = this.r2();
        w1 var99 = new w1(this, var61);
        this.w1.d(var98, var61, 0, var99);
        return;
        this.o3(var83, this.w1, var61);
        return;
    }

    private void y3(PlaybackStateCompat p0, boolean p1) {
        new Object[2][0] = "onPlaybackStateChanged ";
        new Object[2][1] = p0;
        b.a(PlaybackControlsFragment.P1, new Object[2]);
        n var4 = this.h0();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 12]
        }
        new Object[1][0] = "onPlaybackStateChanged called when getActivity null,this should not happen if the callback was properly unregistered. Ignoring.";
        b.j(PlaybackControlsFragment.P1, new Object[1]);
        return;
        if (new Object[1] != null && new Object[1] != 0) {
            // jump to target [offset 3]
        }
        return;
        this.E1 = new Object[1];
        this.M3();
        this.P3();
        int var18 = new Object[1].l();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 211]
        }
        if (var18 == 1) {
            // jump to target [offset 195]
        }
        if (var18 == 2) {
            // jump to target [offset 193]
        }
        if (var18 == 3) {
            // jump to target [offset 153]
        }
        if (var18 == 6) {
            // jump to target [offset 141]
        }
        if (var18 == 7) {
            // jump to target [offset 14]
        }
        if (var18 == 8) {
            // jump to target [offset 136]
        }
        this.J3();
        this.t1.setVisibility(8);
        CharSequence var42 = this.t1.d();
        new Object[2][0] = "error playbackstate: ";
        new Object[2][1] = var42;
        b.c(PlaybackControlsFragment.P1, new Object[2]);
        if ("onPlaybackStateChanged called when getActivity null,this should not happen if the callback was properly unregistered. Ignoring." != null && "onPlaybackStateChanged called when getActivity null,this should not happen if the callback was properly unregistered. Ignoring." != 0) {
            // jump to target [offset 100]
        }
        Bundle var49 = this.t1.e();
        if (var49 == null || var49 == 0) {
            // jump to target [offset 46]
        }
        int var53 = var49.getInt("SUB_ERROR_CODE", 0);
        if (var53 != 4005) {
            // jump to target [offset 36]
        }
        String var57 = var49.getString("SUB_ERROR_MSG");
        if (var57 == null || var57 == 0) {
            // jump to target [offset 28]
        }
        boolean var61 = a.q(var57);
        if (var61 == null || var61 == 0) {
            // jump to target [offset 22]
        }
        Intent var65 = new Intent("local.intent.action.SHOW_CODEC_DOWNLOAD");
        Intent var66 = var65.putExtra("mimetype", var57);
        g var67 = g.a();
        var67.e(var65);
        n var69 = this.h0();
        if (var69 == null || var69 == 0) {
            // jump to target [offset 14]
        }
        n var73 = this.h0();
        View var74 = var73.findViewById(16908290);
        if (0 == null || 0 == 0) {
            // jump to target [offset 14]
        }
        CharSequence var78 = var65.d();
        Snackbar var79 = v.U(0, var78, 0);
        var79.l();
        n var81 = this.h0();
        CharSequence var82 = var79.d();
        Toast var83 = Toast.makeText(var81, var82, 1);
        var83.show();
        this.t1.setVisibility(8);
        this.J3();
        this.J3();
        this.t1.setVisibility(0);
        this.t1.setVisibility(8);
        this.C3();
        n var91 = this.h0();
        Drawable var92 = a.c(var91, 2131231201);
        this.n1.setImageDrawable(var92);
        String var94 = this.O0(2131952521);
        this.n1.setContentDescription(var94);
        return;
        this.t1.setVisibility(8);
        this.z3();
        this.J3();
        this.z3();
        this.Q3();
        n var102 = this.h0();
        Drawable var103 = a.c(var102, 2131231209);
        this.n1.setImageDrawable(var103);
        String var105 = this.O0(2131952522);
        this.n1.setContentDescription(var105);
        return;
    }

    private void z3() {
        boolean var1 = this.F1.post(this.O1);
        return;
    }

    public void E3(boolean p0) {
        this.J1 = p0;
        View var2 = this.l1.findViewById(2131362745);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        var2.setVisibility(8);
        this.N3();
        return;
    }

    public void H3() {
        this.P3();
        this.x3(0);
        return;
    }

    public void L1() {
        super.L1();
        new Object[1][0] = "fragment.onStart";
        b.a(PlaybackControlsFragment.P1, new Object[1]);
        n var4 = this.h0();
        MediaControllerCompat var5 = var4.l0();
        this.v3(var5);
        return;
    }

    public void M1() {
        super.M1();
        new Object[1][0] = "fragment.onStop";
        b.a(PlaybackControlsFragment.P1, new Object[1]);
        this.B1 = 1;
        this.A1 = 0;
        ViewParent var6 = this.z1.getParent();
        var6.requestDisallowInterceptTouchEvent(0);
        n var8 = this.h0();
        MediaControllerCompat var9 = var8.l0();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 5]
        }
        this.w3(var9);
        return;
    }

    public void O3(i p0) {
        if (this.l1 == null || this.l1 == 0) {
            // jump to target [offset 27]
        }
        Context var4 = this.a();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        if (p0 == i.t0) {
            // jump to target [offset 9]
        }
        if (p0 != i.I0) {
            // jump to target [offset 3]
        }
        this.E3(1);
        this.P3();
        return;
    }

    public boolean r3() {
        return this.J1;
    }

    public View t1(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        View var1 = p0.inflate(2131558561, p1, 0);
        this.l1 = var1;
        PlaybackControlsFragment$c var3 = new PlaybackControlsFragment$c(this);
        View var4 = var1.findViewById(2131362086);
        var4.setOnClickListener(var3);
        PlaybackControlsFragment$d var6 = new PlaybackControlsFragment$d(this);
        View var7 = var1.findViewById(2131362894);
        var7.setOnClickListener(var6);
        View var9 = var1.findViewById(2131362749);
        var9.setOnClickListener(var6);
        View var11 = var1.findViewById(2131363066);
        this.m1 = var11;
        View var13 = var1.findViewById(2131362731);
        this.n1 = var13;
        var13.setEnabled(1);
        this.n1.setOnClickListener(this.N1);
        View var17 = var1.findViewById(2131362969);
        this.o1 = var17;
        var17.setEnabled(1);
        this.o1.setOnClickListener(this.M1);
        this.R3();
        View var22 = var1.findViewById(2131363040);
        this.p1 = var22;
        var22.setSelected(1);
        View var25 = var1.findViewById(2131361904);
        this.q1 = var25;
        View var27 = var1.findViewById(2131362279);
        this.r1 = var27;
        View var29 = var1.findViewById(2131361877);
        this.s1 = var29;
        View var31 = var1.findViewById(2131362732);
        this.y1 = var31;
        View var33 = var1.findViewById(2131362733);
        this.z1 = var33;
        this.F3();
        View var36 = var1.findViewById(2131362773);
        this.t1 = var36;
        this.s1.setImageResource(2131231132);
        PlaybackControlsFragment$e var39 = new PlaybackControlsFragment$e(this);
        this.m1.setOnClickListener(var39);
        return var1;
    }

    public void u1() {
        super.u1();
        this.J3();
        this.G1.shutdown();
        return;
    }

    public void v3(MediaControllerCompat p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        Boolean var4 = Boolean.valueOf(0);
        new Object[2][0] = "onConnected, mediaController==null? ";
        new Object[2][1] = var4;
        b.a(PlaybackControlsFragment.P1, new Object[2]);
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        this.H3();
        return;
        MediaMetadataCompat var13 = p0.d();
        this.x3(var13);
        PlaybackStateCompat var15 = p0.e();
        this.y3(var15, 1);
        p0.k(this.L1);
        this.I1 = 1;
        PlaybackStateCompat var19 = p0.e();
        this.L3();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 19]
        }
        int var24 = var19.l();
        if (var24 == 3) {
            // jump to target [offset 9]
        }
        int var28 = var19.l();
        if (var28 != 6) {
            // jump to target [offset 5]
        }
        this.C3();
        return;
    }

    public void w1() {
        this.w1.c();
        this.u1 = 0;
        this.v1 = 0;
        this.x1 = 0;
        super.w1();
        return;
    }

    public void w3(MediaControllerCompat p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        if (this.I1 == null || this.I1 == 0) {
            // jump to target [offset 10]
        }
        p0.n(this.L1);
        this.I1 = 0;
        return;
    }
}
