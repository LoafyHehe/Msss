// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        a var1 = new a();
        this.w1 = var1;
        Looper var2 = Looper.getMainLooper();
        Handler var3 = new Handler(var2);
        this.F1 = var3;
        ScheduledExecutorService var4 = Executors.newSingleThreadScheduledExecutor();
        this.G1 = var4;
        PlaybackControlsFragment$b var5 = new PlaybackControlsFragment$b(this);
        this.L1 = var5;
        PlaybackControlsFragment$g var6 = new PlaybackControlsFragment$g(this);
        this.M1 = var6;
        PlaybackControlsFragment$h var7 = new PlaybackControlsFragment$h(this);
        this.N1 = var7;
        PlaybackControlsFragment$j var8 = new PlaybackControlsFragment$j(this);
        this.O1 = var8;
        return;
    }

    private void A3() {
        n var1 = this.h0();
        MediaControllerCompat var2 = var1.l0();
        if (var2 != null) {
            MediaControllerCompat$e var3 = var2.j();
            var3.a();
            this.J3();
        }
        a var4 = a.i();
        a$b var5 = var4.m("menu_music_player", "pause");
        a$b var6 = var5.c("loc", "playback_control");
        var6.e();
        return;
    }

    private void B3() {
        n var1 = this.h0();
        MediaControllerCompat var2 = var1.l0();
        if (var2 != null) {
            MediaControllerCompat$e var3 = var2.j();
            var3.b();
            this.C3();
        }
        a var4 = a.i();
        a$b var5 = var4.m("menu_music_player", "play");
        a$b var6 = var5.c("loc", "playback_control");
        var6.e();
        return;
    }

    private void C3() {
        this.J3();
        boolean var1 = this.G1.isShutdown();
        if (!var1) {
            PlaybackControlsFragment$a var2 = new PlaybackControlsFragment$a(this);
            ScheduledFuture var3 = this.G1.scheduleAtFixedRate(var2, 100L, r4, 1000L, r6, TimeUnit.MILLISECONDS);
            this.H1 = var3;
        }
        return;
    }

    private void D3(int p0) {
        MediaControllerCompat var1 = this.p3();
        if (var1 != null) {
            int var2 = this.z1.getVisibility();
            if (var2 != 0) {
            } else {
                MediaControllerCompat$e var3 = var1.j();
                var3.e(r3, r4);
                PlaybackStateCompat$d var4 = new PlaybackStateCompat$d(this.E1);
                int var5 = this.E1.l();
                float var6 = this.E1.i();
                long var7 = SystemClock.elapsedRealtime();
                PlaybackStateCompat$d var8 = var4.g(var5, r3, r4, var6, var7, r7);
                PlaybackStateCompat var9 = var8.a();
                this.E1 = var9;
                this.y1.setProgress(p0);
            }
        }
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
        u1 var3 = new u1(this);
        this.l1.addOnLayoutChangeListener(var3);
        v1 var4 = new v1(this);
        this.z1.setOnTouchListener(var4);
        PlaybackControlsFragment$i var5 = new PlaybackControlsFragment$i(this);
        this.z1.setOnSeekBarChangeListener(var5);
        return;
    }

    private void G3() {
        n var1 = this.h0();
        if ((var1 instanceof e)) {
            n var2 = this.h0();
            q1.H1(var2);
        }
        return;
    }

    private void I3() {
        n var1 = this.h0();
        if (var1 == null) {
            return;
        }
        n var2 = this.h0();
        Intent var3 = new Intent(var2, FullScreenPlayerActivity.class);
        Intent var4 = var3.setFlags(536870912);
        MediaControllerCompat var5 = var1.l0();
        if (var5 != null) {
            MediaMetadataCompat var6 = var5.d();
            if (var6 == null) {
            } else {
                MediaMetadataCompat var7 = var5.d();
                if (var7 != null) {
                    MediaDescriptionCompat var8 = var7.e();
                    Intent var9 = var3.putExtra("com.example.android.uamp.CURRENT_MEDIA_DESCRIPTION", var8);
                }
                this.H2(var3);
                a var10 = a.i();
                a$b var11 = var10.m("menu_music_player", "fullscreen");
                var11.e();
                return;
            }
        }
        this.G3();
        return;
    }

    private void J3() {
        if (this.H1 != null) {
            boolean var1 = this.H1.cancel(false);
        }
        return;
    }

    private void K3(MediaMetadataCompat p0) {
        if (p0 == null) {
            return;
        }
        new Object[1][0] = "updateDuration called ";
        b.a(PlaybackControlsFragment.P1, new Object[1]);
        long var1 = p0.f("android.media.metadata.DURATION");
        long var2 = Math.max(0L, 0, var1, new Object[1]);
        long var3 = Math.min(2147483647L, 0, var2, new Object[1]);
        this.y1.setMax(p0);
        this.z1.setMax(p0);
        this.M3();
        return;
    }

    private void L3() {
        if (this.E1 != null) {
            if (this.A1) {
            } else {
                long var1 = this.E1.k();
                int var2 = this.E1.l();
                if (var2 != 0) {
                    int var3 = this.E1.l();
                    if (var3 != 2) {
                        int var4 = this.E1.l();
                        if (var4 != 1) {
                            long var5 = SystemClock.elapsedRealtime();
                            long var6 = this.E1.f();
                            float var7 = this.E1.i();
                        }
                    }
                }
                int var8 = this.y1.getMax();
                long var9 = Math.max(0L, r5, var1, this.A1);
                long var10 = Math.min(var8, 1, var9, this.A1);
                this.y1.setProgress(this.A1);
                this.z1.setProgress(this.A1);
            }
        }
        return;
    }

    private void M3() {
        if (this.z1 == null) {
        } else {
            if (this.J1) {
                int var1 = this.z1.getPaddingLeft();
            } else {
            }
            ViewGroup$LayoutParams var2 = this.y1.getLayoutParams();
            int var3 = var2.getMarginStart();
            if (var3 == 0) {
                int var4 = var2.getMarginEnd();
                if (var4 == 0) { break; }
            }
            var2.setMarginStart(0);
            var2.setMarginEnd(0);
            this.y1.setLayoutParams(var2);
            if (this.J1) {
                if (this.K1) {
                    int var5 = this.y1.getMax();
                    if (var5 > 0) {
                        if (this.E1 != null) {
                            int var6 = this.E1.l();
                            if (var6 != 7) {
                                long var7 = this.E1.b();
                                if (this.E1 == null) { break; }
                            } else {
                            }
                        }
                    }
                }
            }
            if (0 != 0) {
            } else {
            }
            this.z1.setVisibility(8);
            if (0 != 0) {
            } else {
            }
            this.y1.setImportantForAccessibility(0);
            if (0 == 0) {
                this.B1 = true;
                this.A1 = false;
                ViewParent var8 = this.z1.getParent();
                var8.requestDisallowInterceptTouchEvent(false);
            }
        }
        return;
    }

    public static boolean N2(PlaybackControlsFragment p0, View p1, MotionEvent p2) {
        boolean var1 = p0.u3(p1, p2);
        return var1;
    }

    private void N3() {
        boolean var1 = this.r3();
        if (var1) {
            if (!this.K1) {
            } else {
            }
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
        if (this.l1 != null) {
            Context var1 = this.a();
            if (var1 == null) {
            } else {
                View var2 = this.l1.findViewById(2131362086);
                Context var3 = this.a();
                c var4 = c.h(var3);
                String var5 = var4.f();
                Context var6 = this.a();
                String var7 = q1.p0(var6);
                var2.setText(var7);
                int var8 = g.a(var5);
                var2.setCompoundDrawablesRelativeWithIntrinsicBounds(var8, 0, 0, 0);
                View var9 = this.l1.findViewById(2131362749);
                n var10 = this.h0();
                if (var10 == null) {
                } else {
                    n var11 = this.h0();
                    MediaControllerCompat var12 = MediaControllerCompat.c(var11);
                }
                if (var12 == null) {
                } else {
                    Bundle var13 = var12.b();
                }
                if (var13 == null) {
                } else {
                    int var14 = var13.getInt("file.manager.music.player.QUEUE_POSITION", 0);
                }
                if (var13 == null) {
                } else {
                    int var15 = var13.getInt("file.manager.music.player.QUEUE_SIZE", 0);
                }
                if (var14 > 0) {
                    if (var15 > 0) {
                        StringBuilder var16 = new StringBuilder();
                        var16.append(var14);
                        var16.append("/");
                        var16.append(var15);
                        String var17 = var16.toString();
                    } else {
                    }
                }
                var9.setText("");
            }
        }
        return;
    }

    public static void Q2(PlaybackControlsFragment p0) {
        p0.P3();
        return;
    }

    private void Q3() {
        n var1 = this.h0();
        if (var1 == null) {
            return;
        }
        n var2 = this.h0();
        MediaControllerCompat var3 = var2.l0();
        if (var3 != null) {
            MediaMetadataCompat var4 = var3.d();
            if (var4 != null) {
                MediaMetadataCompat var5 = var3.d();
                MediaDescriptionCompat var6 = var5.e();
                String var7 = var6.f();
                if (var7 != null) {
                    CharSequence var8 = var6.j();
                    if (var8 == null) {
                        this.t1.setVisibility(0);
                        return;
                    }
                }
            }
        }
        this.t1.setVisibility(8);
        return;
    }

    public static String R2() {
        return PlaybackControlsFragment.P1;
    }

    private void R3() {
        if (this.o1 != null) {
            Context var1 = this.a();
            if (var1 == null) {
            } else {
                boolean var2 = this.q3();
                if (!var2) {
                } else {
                }
                this.o1.setVisibility(8);
            }
        }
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
        if ((var1 instanceof c)) {
            n var2 = this.h0();
            MediaControllerCompat var3 = var2.l0();
            return var3;
        }
        return null;
    }

    private boolean q3() {
        n var1 = this.h0();
        if (!(var1 instanceof c)) {
            return false;
        }
        n var2 = this.h0();
        j var3 = var2.i0();
        if (var3 != null) {
            i var4 = var3.D3();
            if (var4 == i.I0) {
                return true;
            }
        }
        return false;
    }

    private void s3(String p0, Bitmap p1) {
        if (this.u1 == null) {
            boolean var1 = TextUtils.equals(p0, this.v1);
            if (var1) {
                this.x1 = true;
                this.s1.setImageBitmap(p1);
            }
        }
        return;
    }

    private void t3(View p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8) {
        int var1 = this.m1.getTop();
        int var2 = this.y1.getTop();
        int var3 = this.y1.getHeight();
        int var4 = this.z1.getHeight();
        this.z1.setY((((var3 - var4) / 1073741824) + var1));
        return;
    }

    private boolean u3(View p0, MotionEvent p1) {
        int var1 = p1.getActionMasked();
        if (var1 == 0) {
            this.B1 = false;
            ViewParent var2 = p0.getParent();
            var2.requestDisallowInterceptTouchEvent(true);
        } else {
            int var3 = p1.getActionMasked();
            if (var3 == 3) {
                this.B1 = true;
                ViewParent var4 = p0.getParent();
                var4.requestDisallowInterceptTouchEvent(false);
            } else {
                int var5 = p1.getActionMasked();
                if (var5 == 1) {
                    ViewParent var6 = p0.getParent();
                    var6.requestDisallowInterceptTouchEvent(false);
                }
            }
        }
        return false;
    }

    private void x3(MediaMetadataCompat p0) {
        new Object[2][0] = "onMetadataChanged ";
        new Object[2][1] = p0;
        b.a(PlaybackControlsFragment.P1, new Object[2]);
        n var1 = this.h0();
        if (var1 == null) {
            new Object[1][0] = "onMetadataChanged called when getActivity null,this should not happen if the callback was properly unregistered. Ignoring.";
            b.j(PlaybackControlsFragment.P1, new Object[1]);
            return;
        }
        if (p0 != null) {
        } else {
        }
        this.K1 = false;
        this.N3();
        if (p0 == null) {
            this.w1.c();
            this.v1 = null;
            this.x1 = false;
            this.u1 = null;
            this.J3();
            this.t1.setVisibility(8);
            this.n1.setImageResource(2131231209);
            String var2 = this.O0(2131952522);
            this.n1.setContentDescription(var2);
            this.p1.setText(2131952461);
            this.q1.setText("");
            this.r1.setText("");
            this.s1.setImageResource(2131231132);
            this.y1.setProgress(0);
            return;
        }
        if (this.E1 != null) {
            int var3 = this.E1.l();
            if (var3 == 0) {
                this.Q3();
            }
        }
        MediaDescriptionCompat var4 = h.b(p0);
        CharSequence var5 = var4.j();
        this.p1.setText(var5);
        boolean var6 = this.l1.isAccessibilityFocused();
        if (var6) {
            CharSequence var7 = var4.j();
            this.l1.announceForAccessibility(var7);
        }
        CharSequence var8 = var4.i();
        this.q1.setText(var8);
        this.K3(p0);
        this.L3();
        Uri var9 = var4.d();
        if (var9 != null) {
            Uri var10 = var4.d();
            String var11 = var10.toString();
        } else {
        }
        String var12 = var4.f();
        if (this.x1) {
            boolean var13 = TextUtils.equals(var12, this.v1);
            if (var13) {
            } else {
                boolean var14 = TextUtils.equals(null, this.u1);
                if (!var14) { break; }
                boolean var15 = TextUtils.equals(var12, this.v1);
                if (!var15) {
                } else {
                    return;
                }
            }
        }
        this.w1.c();
        this.x1 = false;
        this.v1 = var12;
        this.u1 = null;
        Bitmap var16 = var4.c();
        a var17 = a.r();
        if (var16 == null) {
            Bitmap var18 = var17.s(this.u1);
        }
        if (var18 != null) {
            this.s1.setImageBitmap(var18);
            return;
        }
        this.s1.setImageBitmap(null);
        if (0 == 0) {
            this.s1.setImageResource(2131231132);
            Context var19 = this.r2();
            w1 var20 = new w1(this, var12);
            this.w1.d(var19, var12, false, var20);
            return;
        }
        this.o3(var17, null, var12);
        return;
    }

    private void y3(PlaybackStateCompat p0, boolean p1) {
        new Object[2][0] = "onPlaybackStateChanged ";
        new Object[2][1] = p0;
        b.a(PlaybackControlsFragment.P1, new Object[2]);
        n var1 = this.h0();
        if (var1 == null) {
            new Object[1][0] = "onPlaybackStateChanged called when getActivity null,this should not happen if the callback was properly unregistered. Ignoring.";
            b.j(PlaybackControlsFragment.P1, new Object[1]);
            return;
        }
        if (p0 == null) {
            return;
        }
        this.E1 = p0;
        this.M3();
        this.P3();
        int var2 = p0.l();
        if (var2 != 0) {
            if (var2 != 1) {
                if (var2 != 2) {
                    if (var2 != 3) {
                        if (var2 != 6) {
                            if (var2 != 7) {
                                if (var2 == 8) { break; }
                                this.J3();
                                this.t1.setVisibility(8);
                            } else {
                                CharSequence var3 = p0.d();
                                new Object[2][0] = "error playbackstate: ";
                                new Object[2][1] = var3;
                                b.c(PlaybackControlsFragment.P1, new Object[2]);
                                if (p1) { break; }
                                Bundle var4 = p0.e();
                                if (var4 == null) { break; }
                                int var5 = var4.getInt("SUB_ERROR_CODE", 0);
                                if (var5 != 4005) { break; }
                                String var6 = var4.getString("SUB_ERROR_MSG");
                                if (var6 == null) { break; }
                                boolean var7 = a.q(var6);
                                if (!var7) { break; }
                                Intent var8 = new Intent("local.intent.action.SHOW_CODEC_DOWNLOAD");
                                Intent var9 = var8.putExtra("mimetype", var6);
                                g var10 = g.a();
                                var10.e(var8);
                                n var11 = this.h0();
                                if (var11 == null) { break; }
                                n var12 = this.h0();
                                View var13 = var12.findViewById(16908290);
                                if (0 == 0) { break; }
                                CharSequence var14 = p0.d();
                                Snackbar var15 = v.U(null, var14, 0);
                                var15.l();
                                n var16 = this.h0();
                                CharSequence var17 = p0.d();
                                Toast var18 = Toast.makeText(var16, var17, 1);
                                var18.show();
                                this.t1.setVisibility(8);
                                this.J3();
                                this.J3();
                                this.t1.setVisibility(0);
                                this.t1.setVisibility(8);
                                this.C3();
                            }
                        }
                    }
                    n var19 = this.h0();
                    Drawable var20 = a.c(var19, 2131231201);
                    this.n1.setImageDrawable(var20);
                    String var21 = this.O0(2131952521);
                    this.n1.setContentDescription(var21);
                    return;
                }
            }
            this.t1.setVisibility(8);
            this.z3();
            this.J3();
        } else {
            this.z3();
            this.Q3();
        }
        n var22 = this.h0();
        Drawable var23 = a.c(var22, 2131231209);
        this.n1.setImageDrawable(var23);
        String var24 = this.O0(2131952522);
        this.n1.setContentDescription(var24);
        return;
    }

    private void z3() {
        boolean var1 = this.F1.post(this.O1);
        return;
    }

    public void E3(boolean p0) {
        this.J1 = p0;
        View var1 = this.l1.findViewById(2131362745);
        if (p0) {
        } else {
        }
        var1.setVisibility(8);
        this.N3();
        return;
    }

    public void H3() {
        this.P3();
        this.x3(null);
        return;
    }

    public void L1() {
        super.L1();
        new Object[1][0] = "fragment.onStart";
        b.a(PlaybackControlsFragment.P1, new Object[1]);
        n var1 = this.h0();
        MediaControllerCompat var2 = var1.l0();
        this.v3(var2);
        return;
    }

    public void M1() {
        super.M1();
        new Object[1][0] = "fragment.onStop";
        b.a(PlaybackControlsFragment.P1, new Object[1]);
        this.B1 = true;
        this.A1 = false;
        ViewParent var1 = this.z1.getParent();
        var1.requestDisallowInterceptTouchEvent(false);
        n var2 = this.h0();
        MediaControllerCompat var3 = var2.l0();
        if (var3 != null) {
            this.w3(var3);
        }
        return;
    }

    public void O3(i p0) {
        if (this.l1 != null) {
            Context var1 = this.a();
            if (var1 == null) {
            } else {
                if (p0 != i.t0) {
                    if (p0 == i.I0) {
                    } else {
                    }
                }
                this.E3(true);
                this.P3();
            }
        }
        return;
    }

    public boolean r3() {
        return this.J1;
    }

    public View t1(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        View var1 = p0.inflate(2131558561, p1, false);
        this.l1 = var1;
        PlaybackControlsFragment$c var2 = new PlaybackControlsFragment$c(this);
        View var3 = var1.findViewById(2131362086);
        var3.setOnClickListener(var2);
        PlaybackControlsFragment$d var4 = new PlaybackControlsFragment$d(this);
        View var5 = var1.findViewById(2131362894);
        var5.setOnClickListener(var4);
        View var6 = var1.findViewById(2131362749);
        var6.setOnClickListener(var4);
        View var7 = var1.findViewById(2131363066);
        this.m1 = var7;
        View var8 = var1.findViewById(2131362731);
        this.n1 = var8;
        var8.setEnabled(true);
        this.n1.setOnClickListener(this.N1);
        View var9 = var1.findViewById(2131362969);
        this.o1 = var9;
        var9.setEnabled(true);
        this.o1.setOnClickListener(this.M1);
        this.R3();
        View var10 = var1.findViewById(2131363040);
        this.p1 = var10;
        var10.setSelected(true);
        View var11 = var1.findViewById(2131361904);
        this.q1 = var11;
        View var12 = var1.findViewById(2131362279);
        this.r1 = var12;
        View var13 = var1.findViewById(2131361877);
        this.s1 = var13;
        View var14 = var1.findViewById(2131362732);
        this.y1 = var14;
        View var15 = var1.findViewById(2131362733);
        this.z1 = var15;
        this.F3();
        View var16 = var1.findViewById(2131362773);
        this.t1 = var16;
        this.s1.setImageResource(2131231132);
        PlaybackControlsFragment$e var17 = new PlaybackControlsFragment$e(this);
        this.m1.setOnClickListener(var17);
        return var1;
    }

    public void u1() {
        super.u1();
        this.J3();
        this.G1.shutdown();
        return;
    }

    public void v3(MediaControllerCompat p0) {
        if (p0 == null) {
        } else {
        }
        Boolean var1 = Boolean.valueOf(false);
        new Object[2][0] = "onConnected, mediaController==null? ";
        new Object[2][1] = var1;
        b.a(PlaybackControlsFragment.P1, new Object[2]);
        if (p0 == null) {
            this.H3();
            return;
        }
        MediaMetadataCompat var2 = p0.d();
        this.x3(var2);
        PlaybackStateCompat var3 = p0.e();
        this.y3(var3, true);
        p0.k(this.L1);
        this.I1 = true;
        PlaybackStateCompat var4 = p0.e();
        this.L3();
        if (var4 != null) {
            int var5 = var4.l();
            if (var5 != 3) {
                int var6 = var4.l();
                if (var6 != 6) { break; }
            }
            this.C3();
        }
        return;
    }

    public void w1() {
        this.w1.c();
        this.u1 = null;
        this.v1 = null;
        this.x1 = false;
        super.w1();
        return;
    }

    public void w3(MediaControllerCompat p0) {
        if (p0 != null) {
            if (this.I1) {
                p0.n(this.L1);
                this.I1 = false;
            }
        }
        return;
    }
}
