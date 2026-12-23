// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.q1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.media.session.MediaControllerCompat;
import ax.bg.d;
import ax.n.e;
import ax.u6.k;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.k;
import com.alphainventor.filemanager.service.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

public final class q1 {

    private static final Executor a;
    private static final Executor b;
    private static final Executor c;
    private static final AtomicInteger d;
    private static final Handler e;
    private static int f;
    private static boolean g;
    private static boolean h;

    static {
        Executor var1 = t.g(o$e.n0);
        q1.a = var1;
        Executor var3 = t.f(o$e.o0);
        q1.b = var3;
        Executor var5 = t.g(o$e.Z);
        q1.c = var5;
        new AtomicInteger();
        q1.d = new AtomicInteger();
        Looper var9 = Looper.getMainLooper();
        new Handler(var9);
        q1.e = new Handler(var9);
        return;
    }

    public static void A(r p0) {
        q1.Q0(p0);
        return;
    }

    private static boolean A0(String p0) {
        boolean var1 = g.c(p0);
        return var1;
    }

    private static Uri A1(Context p0, w p1, x p2) {
        k var1 = p1.C(p2);
        o0 var2 = var1.e();
        k var3 = z.e(var2);
        var3.n0();
        boolean var5 = var3.a();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 39]
        }
        boolean var9 = var3.i(15000L, r4);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        o0 var13 = var1.e();
        String var14 = var13.f(p0);
        array[idx] = var14;
        String var16 = p0.getString(2131952340, new Object[1]);
        new IOException(var16);
        throw new IOException(var16);
        Thread var19 = Thread.currentThread();
        boolean var20 = var19.isInterrupted();
        if (var20 != null && var20 != 0) {
            // jump to target [offset 17]
        }
        Uri var24 = q1.l0(var16, 2131952340);
        new q0(var3, 0);
        boolean var26 = q1.e.postDelayed(new q0(var3, 0), 3000L, r2);
        return var24;
        new InterruptedIOException();
        throw new InterruptedIOException();
        new q0(var3, 0);
        boolean var31 = q1.e.postDelayed(new q0(var3, 0), 3000L, r2);
        throw new InterruptedIOException();
    }

    public static void B(e p0, String p1, Runnable p2) {
        q1.S0(p0, p1, p2);
        return;
    }

    private static void B0(e p0, List p1, List p2, k p3, List p4, String p5) {
        boolean var1 = p0.isFinishing();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 67]
        }
        boolean var5 = p0.isDestroyed();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 12]
        }
        boolean var12 = p2.isEmpty();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 6]
        }
        q1.m0(p0, p3, p1);
        return;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 6]
        }
        String var21 = p0.getString(2131952458);
        new r(p0, var21, 0);
        new q1$b(p1, p0, p3, new r(p0, var21, 0), p4);
        new r(p0, var21, 0).C0(p4, p5, new q1$b(p1, p0, p3, new r(p0, var21, 0), p4));
        new j(p0, p3, p1, 1);
        new r(p0, var21, 0).v0(2131952459, new j(p0, p3, p1, 1));
        new r(p0, var21, 0).show();
        return;
    }

    private static void B1(Runnable p0, q1$d p1) {
        q1.C1(q1.a, p0, p1);
        return;
    }

    public static void C(e p0, String p1, Runnable p2, String p3) {
        q1.W0(p0, p1, p2, p3);
        return;
    }

    private static void C0(e p0, k p1, List p2) {
        q1.m0(p0, p1, p2);
        return;
    }

    private static void C1(Executor p0, Runnable p1, q1$d p2) {
        new n1(p2, p1);
        p0.execute(new n1(p2, p1));
        return;
    }

    public static void D(List p0, e p1, k p2, String p3) {
        q1.D0(p0, p1, p2, p3);
        return;
    }

    private static void D0(List p0, e p1, k p2, String p3) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 8]
        }
        q1.e0(p1, p3, p2, Collections.EMPTY_LIST, 1);
        return;
        q1.F1(p1, p3, p2, Collections.EMPTY_LIST, 1);
        return;
    }

    private static void D1(e p0, String p1, String p2, List p3, String p4, Bundle p5, MediaControllerCompat p6, String p7, boolean p8) {
        Uri var1 = Uri.parse(p4);
        c var2 = c.h(p0);
        if (p8 != null && p8 != 0) {
            // jump to target [offset 9]
        }
        MediaControllerCompat var6 = MediaControllerCompat.c(p0);
        var2.l(var6);
        var2.n(p1, p2);
        if (p8 == null || p8 == 0) {
            // jump to target [offset 50]
        }
        if (p6 == null || p6 == 0) {
            // jump to target [offset 48]
        }
        boolean var15 = p4.equals(p7);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 42]
        }
        String var19 = q1.s0(p6);
        boolean var20 = Objects.equals(var19, p7);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 6]
        }
        q1.u1(p0, p1);
        return;
        a var26 = a.a();
        long var27 = var26.b(p3);
        p5.putLong("playlist_request", var27, p1);
        p5.putParcelable("playlist_current_uri", var1);
        MediaControllerCompat$e var30 = p6.j();
        var30.f("com.example.android.uamp.UPDATE_PLAYLIST", p5);
        return;
        a var33 = a.a();
        long var34 = var33.b(p3);
        p5.putLong("playlist_request", var34, p7);
        int var36 = p5.getInt("PLAY_RESUME_POSITION");
        var2.m(var20, var36);
        if ((var30 instanceof FullScreenPlayerActivity) == null || (var30 instanceof FullScreenPlayerActivity) == 0) {
            // jump to target [offset 8]
        }
        var30.a1();
        if ((var30 instanceof c) == null || (var30 instanceof c) == 0) {
            // jump to target [offset 8]
        }
        var30.I0(var1, p5);
        return;
        MediaControllerCompat var47 = MediaControllerCompat.c(var30);
        f.e(var47, var1, p5);
        return;
    }

    public static void E(e p0, k p1, List p2) {
        q1.C0(p0, p1, p2);
        return;
    }

    private static Uri E0(b p0, j p1) {
        int var1 = p0.l();
        Uri var2 = HttpServerService.m(var1, p1);
        return var2;
    }

    public static boolean E1(Context p0, j p1, String p2) {
        i var1 = p1.G();
        if (var1 == i.f1) {
            // jump to target [offset 33]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 12]
        }
        Uri var8 = Uri.parse(p2);
        boolean var9 = k.i(var8, i.f1);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 21]
        }
        boolean var13 = e0.U(p1);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 13]
        }
        String var17 = p1.v();
        boolean var18 = a.q(p0, var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static void F(int p0, e p1, String p2) {
        q1.J0(p0, p1, p2);
        return;
    }

    private static Uri F0(Context p0, w p1, x p2) {
        Uri var1 = q1.A1(p0, p1, p2);
        return var1;
    }

    private static void F1(e p0, String p1, k p2, List p3, boolean p4) {
        Runnable var1 = q1.k0(p0, 2131951952);
        new p0(p4, p0, p1, p2, p3);
        q1.B1(var1, new p0(p4, p0, p1, p2, p3));
        return;
    }

    public static void G(boolean p0, e p1, String p2, k p3, List p4) {
        q1.b1(p0, p1, p2, p3, p4);
        return;
    }

    private static void G0(r p0) {
        p0.x0(0);
        return;
    }

    public static void G1(e p0) {
        c var1 = c.h(p0);
        String var2 = var1.f();
        q1.J1(p0, var2);
        return;
    }

    public static void H(HashSet p0) {
        q1.M0(p0);
        return;
    }

    private static void H0(int p0, Runnable p1) {
        if (p0 != q1.f) {
            // jump to target [offset 5]
        }
        p1.run();
        return;
    }

    public static void H1(e p0) {
        q1.h0(p0, 0, 0);
        return;
    }

    public static void I(AtomicBoolean p0, boolean p1, w p2, String p3, ArrayList p4, e p5, r p6) {
        q1.x0(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    private static void I0(e p0, String p1, boolean p2, int p3, boolean p4, MediaControllerCompat p5, int p6, String p7, int p8) {
        w var1 = w.i(p0);
        List var2 = var1.y(p1);
        boolean var3 = var2.isEmpty();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 47]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 22]
        }
        boolean var10 = g.d(p1);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 16]
        }
        new d0(p3, p0, p1);
        boolean var15 = q1.e.post(new d0(p3, p0, p1));
        if (p4 == null || p4 == 0) {
            // jump to target [offset 12]
        }
        new e0(p3, p5, p0, p1);
        boolean var20 = q1.e.post(new e0(p3, p5, p0, p1));
        new f0(p3);
        boolean var22 = q1.e.post(new f0(p3));
        return;
        int var24 = Math.max(0, q1.e);
        if (q1.e < 0) {
            // jump to target [offset 4]
        }
        if (q1.e >= 0) {
            // jump to target [offset 59]
        }
        d var31 = d.b(new f0(p3));
        d$b var32 = var31.i(p1);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 5]
        }
        if (p7 == null || p7 == 0) {
            // jump to target [offset 5]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        String var42 = k.m(0);
        int var43 = var2.size();
        if (0 >= var43) {
            // jump to target [offset 25]
        }
        Object var47 = var2.get(0);
        String var48 = var47.f.toString();
        boolean var49 = var48.equals(var42);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 4]
        }
        new HashSet();
        q1$e var54 = q1.o0(new f0(p3), var1, var2, new e0(p3, p5, p0, p1), new HashSet());
        if (var54 != null && var54 != 0) {
            // jump to target [offset 21]
        }
        new g0(new HashSet(), 0);
        boolean var59 = q1.e.postDelayed(new g0(new HashSet(), 0), 3000L, r15);
        new f0(p3);
        boolean var61 = q1.e.post(new f0(p3));
        return;
        int var63 = var54.a.size();
        int var64 = Math.min(0, 3000L);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 10]
        }
        if (1 != null && 1 != 0) {
            // jump to target [offset 8]
        }
        if (p7 == null || p7 == 0) {
            // jump to target [offset 6]
        }
        Object var74 = var54.a.get(var64);
        String var75 = var74.a();
        new Bundle();
        new Bundle().putString("PLAYLIST_ID", p1);
        boolean var78 = q1$e.a(var54);
        new Bundle().putBoolean("PLAY_LOCAL_HTTP", var78);
        if (new e0(p3, p5, p0, p1) != null && new e0(p3, p5, p0, p1) != 0) {
            // jump to target [offset 28]
        }
        if (p4 == null || p4 == 0) {
            // jump to target [offset 24]
        }
        if (p5 == null || p5 == 0) {
            // jump to target [offset 22]
        }
        PlaybackStateCompat var89 = p5.e();
        if (var89 == null || var89 == 0) {
            // jump to target [offset 16]
        }
        PlaybackStateCompat var93 = p5.e();
        int var94 = var93.l();
        if (var94 == 3) {
            // jump to target [offset 5]
        }
        new Bundle().putBoolean("PLAY_PREPARE", 1);
        int var99 = Math.max(0, p8);
        if (p6 >= 0) {
            // jump to target [offset 5]
        }
        if (1 != null && 1 != 0) {
            // jump to target [offset 3]
        }
        Object var106 = var2.get(var64);
        if (var94 <= 0) {
            // jump to target [offset 8]
        }
        if (var94 < 0) {
            // jump to target [offset 3]
        }
        int var113 = Math.max(0, 0);
        new Bundle().putInt("PLAY_RESUME_POSITION", var113);
        int var115 = j.i(new f0(p3));
        new Bundle().putInt("PLAYER_ENGINE", var115);
        var1.w(p1);
        String var118 = var1.q(p1);
        new h0(p3, new f0(p3), new e0(p3, p5, p0, p1), p1, var118, var54.a, var75, new Bundle(), p5, p7, p4);
        boolean var120 = q1.e.post(new h0(p3, new f0(p3), new e0(p3, p5, p0, p1), p1, var118, var54.a, var75, new Bundle(), p5, p7, p4));
        // ... (21 additional opcodes)
    }

    private static void I1(e p0) {
        String var1 = q1.t1(p0, "temporary_playlist");
        new g0(p0, 1);
        new r(p0, var1, new g0(p0, 1));
        new r(p0, var1, new g0(p0, 1)).G0("temporary_playlist", Collections.EMPTY_LIST, 1);
        new r(p0, var1, new g0(p0, 1)).show();
        return;
    }

    public static void J(e p0, String p1, String p2, List p3) {
        q1.h1(p0, p1, p2, p3);
        return;
    }

    private static void J0(int p0, e p1, String p2) {
        if (p0 != q1.f) {
            // jump to target [offset 9]
        }
        d var4 = d.b(p1);
        var4.q(p2);
        return;
    }

    private static void J1(e p0, String p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 6]
        }
        q1.H1(p0);
        return;
        boolean var6 = "temporary_playlist".equals(p1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 6]
        }
        q1.I1(p0);
        return;
        Runnable var12 = q1.k0(p0, 2131951952);
        new y(p0, p1);
        q1.B1(var12, new y(p0, p1));
        return;
    }

    public static void K(AtomicBoolean p0, Runnable p1) {
        q1.v0(p0, p1);
        return;
    }

    private static void K0(int p0, MediaControllerCompat p1, e p2, String p3) {
        if (p0 != q1.f) {
            // jump to target [offset 14]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 12]
        }
        d var7 = d.b(p2);
        var7.q(p3);
        f.b(p1);
        return;
    }

    public static void K1(e p0, List p1, List p2, String p3, Consumer p4) {
        q1.g0();
        q1.h = 1;
        String var3 = w.h(p3);
        new b$b(var3, p3);
        new ArrayList(p2);
        new ArrayList(p1);
        Runnable var7 = q1.k0(p0, 2131951967);
        new l1(q1.f, var7);
        new m1(q1.f, p0, new b$b(var3, p3), new ArrayList(p1), new ArrayList(p2), var3, p4);
        q1.C1(q1.c, new l1(q1.f, var7), new m1(q1.f, p0, new b$b(var3, p3), new ArrayList(p1), new ArrayList(p2), var3, p4));
        return;
    }

    public static void L(k p0) {
        q1.Z0(p0);
        return;
    }

    private static void L0(int p0, e p1, boolean p2, String p3, String p4, List p5, String p6, Bundle p7, MediaControllerCompat p8, String p9, boolean p10) {
        if (p0 != q1.f) {
            // jump to target [offset 40]
        }
        boolean var4 = p1.isFinishing();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 34]
        }
        boolean var8 = p1.isDestroyed();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 28]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 15]
        }
        boolean var15 = f.a(p1);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 20]
        }
        boolean var19 = v.O(p1);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        q1.D1(p1, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static void L1(Context p0, j p1, String p2) {
        String var1 = p1.s();
        o0 var2 = p1.I();
        i var3 = var2.d();
        if (var3 == i.f1) {
            // jump to target [offset 16]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 14]
        }
        Uri var10 = Uri.parse(p2);
        k var11 = k.a(var10);
        o0 var12 = var11.e();
        i var13 = var12.d();
        if (var13 != i.f1) {
            // jump to target [offset 33]
        }
        k var17 = z.e(var12);
        i var18 = var17.u();
        if ((var18 instanceof b) == null || (var18 instanceof b) == 0) {
            // jump to target [offset 21]
        }
        i var22 = var17.u();
        String var23 = var22.c1();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 9]
        }
        boolean var27 = var23.isEmpty();
        if (var27 != null && var27 != 0) {
            // jump to target [offset 3]
        }
        q1.M1(p0, var23);
        return;
    }

    public static void M(w p0, String p1, ArrayList p2, b$b p3, ArrayList p4, int p5) {
        q1.n1(p0, p2, p5, p4, p1, p3);
        return;
    }

    private static void M0(Set p0) {
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 13]
        }
        Object var6 = var1.next();
        var6.k0(0);
        return;
    }

    public static void M1(Context p0, String p1) {
        q1.g0();
        c var2 = c.h(p0);
        if ((p0 instanceof e) == null || (p0 instanceof e) == 0) {
            // jump to target [offset 11]
        }
        MediaControllerCompat var6 = MediaControllerCompat.c(p0);
        var2.l(var6);
        var2.n("temporary_playlist", p1);
        return;
    }

    public static void N(e p0, k p1, List p2) {
        q1.d1(p0, p1, p2);
        return;
    }

    private static void N0(int p0) {
        if (p0 != q1.f) {
            // jump to target [offset 5]
        }
        q1.g = 0;
        return;
    }

    public static void O(e p0, k p1, List p2, String p3, String p4, List p5, boolean p6) {
        q1.c1(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    private static void O0(e p0, String p1, r p2) {
        w var1 = w.i(p0);
        int var2 = q1.d.get();
        List var3 = var1.y(p1);
        List var4 = q1.w1(p0, var1, p1, var3);
        int var5 = q1.d.get();
        if (var2 == var5) {
            // jump to target [offset 13]
        }
        new u0(p2);
        boolean var10 = q1.e.post(new u0(p2));
        return;
        if (var4 == var3) {
            // jump to target [offset 17]
        }
        b$b var15 = var1.l(new u0(p2));
        var1.G(new u0(p2), var4, var15);
        int var17 = q1.d.incrementAndGet();
        int var18 = q1.d.get();
        new v0(var1, var18, p2, new u0(p2), var4, var3);
        boolean var20 = q1.e.post(new v0(var1, var18, p2, new u0(p2), var4, var3));
        new u0(p2);
        boolean var22 = q1.e.post(new u0(p2));
        return;
        new u0(p2);
        boolean var25 = q1.e.post(new u0(p2));
        throw q1.e;
    }

    public static void P(e p0, int p1, r p2, String p3, List p4, List p5) {
        q1.P0(p0, p1, p2, p3, p4, p5);
        return;
    }

    private static void P0(e p0, int p1, r p2, String p3, List p4, List p5) {
        boolean var1 = p0.isFinishing();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 32]
        }
        boolean var5 = p0.isDestroyed();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 26]
        }
        int var9 = q1.d.get();
        if (p1 == var9) {
            // jump to target [offset 3]
        }
        boolean var13 = p2.isShowing();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 6]
        }
        p2.G0(p3, p4, 1);
        if (p4 == p5) {
            // jump to target [offset 5]
        }
        q1.u1(p0, p3);
        return;
    }

    public static void Q(e p0, Consumer p1, List p2, String p3) {
        q1.V0(p0, p1, p2, p3);
        return;
    }

    private static void Q0(r p0) {
        p0.E0(0);
        return;
    }

    public static void R(e p0, String p1, Runnable p2, String p3) {
        q1.X0(p0, p1, p3, p2);
        return;
    }

    private static void R0(e p0, String p1, Runnable p2) {
        w var1 = w.i(p0);
        var1.z(p1);
        boolean var3 = g.d(p1);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 7]
        }
        int var7 = q1.d.incrementAndGet();
        new g1(p0, p1, p2);
        boolean var9 = q1.e.post(new g1(p0, p1, p2));
        return;
    }

    public static void S(int p0, w p1, String p2, ArrayList p3, b$b p4) {
        q1.o1(p0, p1, p2, p3, p4);
        return;
    }

    private static void S0(e p0, String p1, Runnable p2) {
        c var1 = c.h(p0);
        d var2 = d.b(p0);
        var2.q(p1);
        String var4 = var1.f();
        boolean var5 = p1.equals(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        f.g(p0);
        boolean var10 = p0.isFinishing();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 21]
        }
        boolean var14 = p0.isDestroyed();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        p2.run();
        if ((p0 instanceof c) == null || (p0 instanceof c) == 0) {
            // jump to target [offset 7]
        }
        p0.W0();
        return;
    }

    public static void T(e p0, String p1, k p2, List p3, boolean p4, r p5, AtomicBoolean p6) {
        q1.e1(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    private static void T0(e p0, String p1, x p2, Consumer p3) {
        w var1 = w.i(p0);
        List var2 = var1.y(p1);
        new z0(p2);
        boolean var4 = Collection$-EL.removeIf(var2, new z0(p2));
        var1.F(p1, var2);
        new a1(p0, p3, var2, p1, 0);
        boolean var7 = q1.e.post(new a1(p0, p3, var2, p1, 0));
        return;
    }

    public static void U(e p0) {
        q1.f1(p0);
        return;
    }

    private static boolean U0(x p0, x p1) {
        boolean var1 = p1.f.equals(p0.f);
        return var1;
    }

    public static void V(e p0, List p1, List p2, k p3, ArrayList p4, String p5) {
        q1.B0(p0, p1, p2, p3, p4, p5);
        return;
    }

    private static void V0(e p0, Consumer p1, List p2, String p3) {
        boolean var1 = p0.isFinishing();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 15]
        }
        boolean var5 = p0.isDestroyed();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        p1.accept(p2);
        q1.u1(p0, p3);
        return;
    }

    public static void W(e p0, String p1) {
        q1.J1(p0, p1);
        return;
    }

    private static void W0(e p0, String p1, Runnable p2, String p3) {
        q1.g0();
        Runnable var2 = q1.k0(p0, 2131952376);
        new j1(p0, p1, p2, p3);
        q1.B1(var2, new j1(p0, p1, p2, p3));
        return;
    }

    public static void X(e p0, String p1, k p2, List p3, boolean p4) {
        q1.F1(p0, p1, p2, p3, p4);
        return;
    }

    private static void X0(e p0, String p1, String p2, Runnable p3) {
        w var1 = w.i(p0);
        var1.A(p1, p2);
        new k1(p0, p1, p3, p2);
        boolean var4 = q1.e.post(new k1(p0, p1, p3, p2));
        return;
    }

    public static void Y(e p0, k p1, List p2) {
        q1.h0(p0, p1, p2);
        return;
    }

    private static void Y0(e p0, String p1, String p2, Runnable p3) {
        c var1 = c.h(p0);
        var1.k(p1, p2);
        new Intent("com.example.android.uamp.RENAME_PLAYLIST");
        Intent var4 = new Intent("com.example.android.uamp.RENAME_PLAYLIST").putExtra("OLD_PLAYLIST_ID", p1);
        Intent var5 = new Intent("com.example.android.uamp.RENAME_PLAYLIST").putExtra("PLAYLIST_ID", p2);
        a var6 = a.b(p0);
        boolean var7 = var6.d(new Intent("com.example.android.uamp.RENAME_PLAYLIST"));
        if (var7 == null || var7 == 0) {
            // jump to target [offset 5]
        }
        var6.a();
        boolean var12 = p0.isFinishing();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 31]
        }
        boolean var16 = p0.isDestroyed();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        p3.run();
        if ((p0 instanceof c) == null || (p0 instanceof c) == 0) {
            // jump to target [offset 8]
        }
        p0.W0();
        return;
        if ((p0 instanceof FullScreenPlayerActivity) == null || (p0 instanceof FullScreenPlayerActivity) == 0) {
            // jump to target [offset 7]
        }
        p0.A1();
        return;
    }

    public static void Z(e p0, String p1, Runnable p2) {
        q1.z1(p0, p1, p2);
        return;
    }

    private static void Z0(k p0) {
        p0.k0(0);
        return;
    }

    public static void a(int p0, MediaControllerCompat p1, e p2, String p3) {
        q1.K0(p0, p1, p2, p3);
        return;
    }

    public static String a0(List p0, String p1) {
        String var1 = q1.u0(p0, p1);
        return var1;
    }

    private static void a1(q1$d p0, Runnable p1) {
        p0.run();
        return;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        boolean var6 = q1.e.post(p1);
        return;
    }

    public static void b(e p0) {
        q1.i1(p0);
        return;
    }

    public static void b0(e p0, String p1, String p2, Runnable p3) {
        q1.j0(p0, p1, p2, p3);
        return;
    }

    private static void b1(boolean p0, e p1, String p2, k p3, List p4) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 6]
        }
        w var4 = w.i(p1);
        List var5 = var4.y(p2);
        String var6 = q1.t1(p1, p2);
        new x0(p1, p3, p4, var6, p2, Collections.EMPTY_LIST, p0);
        boolean var8 = q1.e.post(new x0(p1, p3, p4, var6, p2, Collections.EMPTY_LIST, p0));
        return;
    }

    public static void c(int p0) {
        q1.N0(p0);
        return;
    }

    public static void c0(e p0, String p1, Runnable p2) {
        q1.x1(p0, p1, p2);
        return;
    }

    private static void c1(e p0, k p1, List p2, String p3, String p4, List p5, boolean p6) {
        boolean var1 = p0.isFinishing();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 42]
        }
        boolean var5 = p0.isDestroyed();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        new m(p0, p1, p2, 1);
        new r(p0, p3, new m(p0, p1, p2, 1));
        new r(p0, p3, new m(p0, p1, p2, 1)).G0(p4, p5, 0);
        new f1(p0, p4, p1, p2, p6, new r(p0, p3, new m(p0, p1, p2, 1)));
        new r(p0, p3, new m(p0, p1, p2, 1)).y0(new f1(p0, p4, p1, p2, p6, new r(p0, p3, new m(p0, p1, p2, 1))));
        new r(p0, p3, new m(p0, p1, p2, 1)).show();
        return;
    }

    public static void d(int p0, e p1, b$b p2, ArrayList p3, ArrayList p4, String p5, Consumer p6) {
        q1.l1(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static void d0(e p0, k p1, List p2) {
        new ArrayList(p2);
        q1.h0(p0, p1, new ArrayList(p2));
        return;
    }

    private static void d1(e p0, k p1, List p2) {
        q1.h0(p0, p1, p2);
        return;
    }

    public static void e(int p0, e p1, String p2, String p3, Consumer p4) {
        q1.p1(p0, p1, p2, p3, p4);
        return;
    }

    private static void e0(e p0, String p1, k p2, List p3, boolean p4) {
        new AtomicBoolean();
        q1.f0(p0, p1, p2, p3, p4, 0, new AtomicBoolean());
        return;
    }

    private static void e1(e p0, String p1, k p2, List p3, boolean p4, r p5, AtomicBoolean p6) {
        q1.f0(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static void f(e p0, String p1, x p2, Consumer p3) {
        q1.T0(p0, p1, p2, p3);
        return;
    }

    private static void f0(e p0, String p1, k p2, List p3, boolean p4, r p5, AtomicBoolean p6) {
        boolean var1 = g.c(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (p4 == null || p4 == 0) {
            // jump to target [offset 6]
        }
        Runnable var9 = q1.k0(p0, 2131951943);
        new d(p6, var9, 1);
        new w0(p0, p4, p1, p2, p3, p6, new d(p6, var9, 1), p5);
        q1.C1(q1.b, new d(p6, var9, 1), new w0(p0, p4, p1, p2, p3, p6, new d(p6, var9, 1), p5));
        return;
    }

    private static void f1(e p0) {
        q1.H1(p0);
        return;
    }

    public static void g(e p0, String p1, Runnable p2, String p3) {
        q1.Y0(p0, p1, p3, p2);
        return;
    }

    public static void g0() {
        q1.f = q1.f;
        q1.g = 0;
        q1.h = 0;
        return;
    }

    private static void g1(e p0, String p1) {
        w var1 = w.i(p0);
        List var2 = var1.y(p1);
        String var3 = q1.t1(p0, p1);
        new i0(p0, var3, p1, var2);
        boolean var5 = q1.e.post(new i0(p0, var3, p1, var2));
        return;
    }

    public static void h(r p0, String p1, e p2) {
        q1.j1(p2, p1, p0);
        return;
    }

    private static void h0(e p0, k p1, List p2) {
        w var1 = w.i(p0);
        c var2 = c.h(p0);
        String var3 = var2.f();
        MediaControllerCompat var4 = MediaControllerCompat.c(p0);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 19]
        }
        boolean var8 = "temporary_playlist".equals(var3);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 11]
        }
        boolean var12 = f.c(var4);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 5]
        }
        Runnable var16 = q1.k0(p0, 2131951952);
        new d1(var1, p2, 0, p0, p1, var3);
        q1.B1(var16, new d1(var1, p2, 0, p0, p1, var3));
        return;
    }

    private static void h1(e p0, String p1, String p2, List p3) {
        boolean var1 = p0.isFinishing();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 40]
        }
        boolean var5 = p0.isDestroyed();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        new k0(p0);
        new r(p0, p1, new k0(p0));
        new r(p0, p1, new k0(p0)).G0(p2, p3, 1);
        boolean var12 = g.d(p2);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 10]
        }
        new l0(new r(p0, p1, new k0(p0)), p2, p0);
        new r(p0, p1, new k0(p0)).D0(new l0(new r(p0, p1, new k0(p0)), p2, p0));
        new r(p0, p1, new k0(p0)).show();
        return;
    }

    public static void i(r p0) {
        q1.G0(p0);
        return;
    }

    private static List i0(Context p0, k p1, List p2, AtomicBoolean p3) {
        new ArrayList();
        Iterator var2 = p2.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 90]
        }
        Object var7 = var2.next();
        boolean var8 = p3.get();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        i var12 = var7.G();
        if (var12 == i.f1) {
            // jump to target [offset 62]
        }
        boolean var16 = var7.isDirectory();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 52]
        }
        p1.n0();
        List var21 = p1.f0(var7);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 34]
        }
        List var25 = e0.j(p0, p1, var7, var21);
        Iterator var26 = var25.iterator();
        boolean var27 = var26.hasNext();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 20]
        }
        Object var31 = var26.next();
        boolean var32 = var31.isDirectory();
        if (var32 != null && var32 != 0) {
            // jump to target [offset -16]
        }
        boolean var36 = new ArrayList().add(var31);
        p1.k0(0);
        p1.k0(0);
        throw p0;
        boolean var40 = new ArrayList().add(var26);
        e.g("Archive tracks cannot be saved");
        return 0;
        return new ArrayList();
    }

    private static void i1(e p0) {
        q1.H1(p0);
        return;
    }

    public static void j(e p0, String p1, Runnable p2) {
        q1.R0(p0, p1, p2);
        return;
    }

    private static void j0(e p0, String p1, String p2, Runnable p3) {
        array[idx] = p2;
        String var2 = p0.getString(2131951792, new Object[1]);
        p var3 = p.p3(2131952303, var2, 17039370, 17039360);
        new q1$c(p0, p1, p3);
        var3.s3(new q1$c(p0, p1, p3));
        FragmentManager var6 = p0.getSupportFragmentManager();
        v.e0(var6, var3, "remove_playlist", 1);
        return;
    }

    private static void j1(e p0, String p1, r p2) {
        q1.v1(p0, p1, p2);
        return;
    }

    public static void k(e p0, String p1) {
        q1.g1(p0, p1);
        return;
    }

    private static Runnable k0(e p0, int p1) {
        new q1$a(p0, p1);
        return new q1$a(p0, p1);
    }

    private static void k1(int p0, Runnable p1) {
        if (p0 != q1.f) {
            // jump to target [offset 5]
        }
        p1.run();
        return;
    }

    public static Uri l(b p0, j p1) {
        Uri var1 = q1.E0(p0, p1);
        return var1;
    }

    private static Uri l0(Context p0, k p1) {
        i var1 = p1.c();
        int var2 = p1.d();
        HttpServerService.s(p0, var1, var2, 1, 1, 0, 0);
        b var4 = b.i(p0);
        boolean var5 = var4.c(p1);
        int var6 = var4.l();
        Uri var7 = HttpServerService.l(var6, p1);
        return var7;
    }

    private static void l1(int p0, e p1, b$b p2, ArrayList p3, ArrayList p4, String p5, Consumer p6) {
        if (p0 == q1.f) {
            // jump to target [offset 13]
        }
        new a0(p0);
        boolean var5 = q1.e.post(new a0(p0));
        return;
        w var7 = w.i(q1.e);
        String var8 = var7.D(new a0(p0));
        int var9 = q1.d.incrementAndGet();
        new b0(var7, var8, p3, new a0(p0), p4, var9);
        q1.a.execute(new b0(var7, var8, p3, new a0(p0), p4, var9));
        new c0(p0, q1.e, var8, p5, p6);
        boolean var13 = q1.e.post(new c0(p0, q1.e, var8, p5, p6));
        new a0(p0);
        boolean var15 = q1.e.post(new a0(p0));
        return;
        new a0(q1.e);
        boolean var18 = q1.e.post(new a0(q1.e));
        throw q1.e;
    }

    public static void m(w p0, String p1, ArrayList p2, b$b p3, ArrayList p4, int p5) {
        q1.m1(p0, p1, p2, p3, p4, p5);
        return;
    }

    private static void m0(e p0, k p1, List p2) {
        FragmentManager var1 = p0.getSupportFragmentManager();
        boolean var2 = var1.M();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return;
        new r0(p0, p1, p2);
        s0 var8 = s0.p3(new r0(p0, p1, p2));
        FragmentManager var9 = p0.getSupportFragmentManager();
        v.e0(var9, var8, "new_playlist", 1);
        return;
    }

    private static void m1(w p0, String p1, ArrayList p2, b$b p3, ArrayList p4, int p5) {
        p0.G(p1, p2, p3);
        new n0(p0, p1, p4, p3, p2, p5);
        q1.b.execute(new n0(p0, p1, p4, p3, p2, p5));
        return;
        q1.b.printStackTrace();
        return;
    }

    public static void n(e p0, String p1, boolean p2, int p3, boolean p4, MediaControllerCompat p5, int p6, String p7, int p8) {
        q1.I0(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static q1$e n0(Context p0, List p1, List p2) {
        b var1 = b.i(p0);
        new q1$e();
        new ArrayList();
        int var4 = p1.size();
        if (0 >= var4) {
            // jump to target [offset 51]
        }
        Object var8 = p1.get(0);
        Object var9 = p2.get(0);
        boolean var10 = e0.d(var8);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 12]
        }
        Uri var14 = w.H(var8, 1);
        new e(var9, var14);
        boolean var16 = new ArrayList().add(var14);
        new o1(var1, var14);
        new e(var9, new o1(var1, var14));
        boolean var19 = new q1$e().a.add(new e(var9, new o1(var1, var14)));
        boolean var20 = new ArrayList().isEmpty();
        boolean var21 = q1$e.b(new q1$e(), var20);
        boolean var22 = q1$e.a(new q1$e());
        if (var22 == null || var22 == 0) {
            // jump to target [offset 33]
        }
        Object var26 = new ArrayList().get(0);
        i var27 = var26.G();
        Object var28 = new ArrayList().get(0);
        int var29 = var28.C();
        HttpServerService.s(p0, var27, var29, 1, 1, 0, 0);
        var1.b(new ArrayList());
        return new q1$e();
    }

    private static void n1(w p0, ArrayList p1, int p2, ArrayList p3, String p4, b$b p5) {
        new ArrayList();
        j0$b var2 = p0.x();
        int var3 = p1.size();
        if (0 >= var3) {
            // jump to target [offset 38]
        }
        int var7 = q1.d.get();
        if (p2 == var7) {
            // jump to target [offset 3]
        }
        return;
        Object var12 = p1.get(0);
        x var13 = p0.e(var12, 1, var2);
        boolean var14 = new ArrayList().add(var13);
        Object var15 = p3.get(0);
        boolean var16 = new ArrayList().add(var15);
        new o0(p2, p0, p4, new ArrayList(), p5);
        q1.a.execute(new o0(p2, p0, p4, new ArrayList(), p5));
        return;
    }

    public static void o(w p0, List p1, boolean p2, e p3, k p4, String p5) {
        q1.z0(p0, p1, p2, p3, p4, p5);
        return;
    }

    private static q1$e o0(e p0, w p1, List p2, boolean p3, Set p4) {
        new q1$e();
        Context var2 = p0.getApplicationContext();
        Iterator var3 = p2.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 92]
        }
        Object var8 = var3.next();
        if (p3 == null || p3 == 0) {
            // jump to target [offset 10]
        }
        boolean var12 = v.O(p0);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        i var17 = var8.f.c();
        boolean var18 = i.b0(var17);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 21]
        }
        new m0(var2, p1, var8);
        new e(var8, new m0(var2, p1, var8));
        boolean var24 = new q1$e().a.add(new e(var8, new m0(var2, p1, var8)));
        boolean var25 = q1$e.b(new q1$e(), 1);
        o0 var26 = var8.f.e();
        k var27 = z.e(var26);
        boolean var28 = p4.add(var27);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 5]
        }
        var27.n0();
        String var33 = var8.f.f();
        j var34 = var27.A(var33);
        Uri var35 = w.H(var34, 1);
        new e(var8, var35);
        boolean var37 = new q1$e().a.add(new e(var8, var35));
        return new q1$e();
    }

    private static void o1(int p0, w p1, String p2, ArrayList p3, b$b p4) {
        int var1 = q1.d.get();
        if (p0 == var1) {
            // jump to target [offset 3]
        }
        return;
        p1.G(p2, p3, p4);
        return;
        p0.printStackTrace();
        return;
    }

    public static boolean p(x p0, x p1) {
        boolean var1 = q1.U0(p0, p1);
        return var1;
    }

    public static String p0(Context p0) {
        c var1 = c.h(p0);
        String var2 = var1.f();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 10]
        }
        String var6 = p0.getString(2131952461);
        return var6;
        String var8 = 2131952461.g();
        String var9 = q1.q0(var8);
        return var9;
    }

    private static void p1(int p0, e p1, String p2, String p3, Consumer p4) {
        if (p0 != q1.f) {
            // jump to target [offset 48]
        }
        boolean var4 = p1.isFinishing();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 42]
        }
        boolean var8 = p1.isDestroyed();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        q1.h = 0;
        c var13 = c.h(p1);
        boolean var14 = var13.i(p2);
        if (var14 != null && var14 != 0) {
            // jump to target [offset 9]
        }
        MediaControllerCompat var18 = MediaControllerCompat.c(p1);
        var13.l(var18);
        d var20 = d.b(p1);
        var20.q(p2);
        var13.n(p2, p3);
        p4.accept(p2);
        return;
    }

    public static void q(r p0, String p1, e p2) {
        q1.O0(p2, p1, p0);
        return;
    }

    private static String q0(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 10]
        }
        boolean var4 = p0.isEmpty();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return p0;
        return "-";
    }

    private static void q1(int p0) {
        if (p0 != q1.f) {
            // jump to target [offset 5]
        }
        q1.h = 0;
        return;
    }

    public static void r(e p0, r p1, String p2, AtomicBoolean p3) {
        q1.y0(p0, p1, p2, p3);
        return;
    }

    private static void r0(r p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 12]
        }
        new h1(p0);
        boolean var5 = q1.e.post(new h1(p0));
        return;
    }

    public static void r1(e p0, String p1, int p2, int p3, boolean p4) {
        q1.s1(p0, p1, p2, p3, p4, 0);
        return;
    }

    public static void s(int p0, Runnable p1) {
        q1.H0(p0, p1);
        return;
    }

    private static String s0(MediaControllerCompat p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        MediaMetadataCompat var4 = 0.d();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        MediaDescriptionCompat var9 = var4.e();
        String var10 = var9.f();
        return var10;
    }

    private static void s1(e p0, String p1, int p2, int p3, boolean p4, boolean p5) {
        MediaControllerCompat var1 = MediaControllerCompat.c(p0);
        String var2 = q1.s0(var1);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 17]
        }
        if (q1.g != null && q1.g != 0) {
            // jump to target [offset 12]
        }
        if (q1.h != null && q1.h != 0) {
            // jump to target [offset 8]
        }
        boolean var12 = f.a(p0);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 3]
        }
        return;
        q1.f = r4;
        q1.g = p4;
        q1.h = 0;
        if (p4 != null && p4 != 0) {
            // jump to target [offset 13]
        }
        if (p5 == null || p5 == 0) {
            // jump to target [offset 3]
        }
        Runnable var26 = q1.k0(p0, 2131951967);
        if (0 != null && 0 != 0) {
            // jump to target [offset 4]
        }
        new j0(r4, 0);
        new t0(p0, p1, p4, r4, p5, var1, p2, var2, p3);
        q1.B1(0, new t0(p0, p1, p4, r4, p5, var1, p2, var2, p3));
        return;
    }

    public static void t(int p0) {
        q1.q1(p0);
        return;
    }

    private static k t0(j p0) {
        String var1 = p0.H();
        Uri var2 = Uri.parse(var1);
        k var3 = k.a(var2);
        k var4 = k.l(var3);
        return var4;
    }

    public static String t1(Context p0, String p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 10]
        }
        String var4 = p0.getString(2131952461);
        return var4;
        boolean var6 = "temporary_playlist".equals(2131952461);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 19]
        }
        c var10 = c.h(var4);
        boolean var11 = var10.j();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 7]
        }
        String var15 = var10.g();
        w var16 = w.i(0);
        String var17 = var16.q(var11);
        String var18 = q1.q0(var17);
        return var18;
    }

    public static void u(int p0, Runnable p1) {
        q1.k1(p0, p1);
        return;
    }

    private static String u0(List p0, String p1) {
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 19]
        }
        Object var6 = var1.next();
        boolean var7 = var6.a.equals(p1);
        if (var7 == null || var7 == 0) {
            // jump to target [offset -18]
        }
        return var6.b;
        return p1;
    }

    private static void u1(e p0, String p1) {
        boolean var1 = p0.isFinishing();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 48]
        }
        boolean var5 = p0.isDestroyed();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 42]
        }
        if (q1.h == null || q1.h == 0) {
            // jump to target [offset 3]
        }
        MediaControllerCompat var12 = MediaControllerCompat.c(p0);
        c var13 = c.h(p0);
        String var14 = var13.f();
        boolean var15 = p1.equals(var14);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 19]
        }
        if (var12 == null || var12 == 0) {
            // jump to target [offset 17]
        }
        MediaMetadataCompat var22 = var12.d();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 11]
        }
        q1.s1(p0, p1, -1, 0, 0, 1);
        return;
    }

    public static boolean v(String p0) {
        boolean var1 = q1.A0(p0);
        return var1;
    }

    private static void v0(AtomicBoolean p0, Runnable p1) {
        boolean var1 = p0.get();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 5]
        }
        p1.run();
        return;
    }

    private static void v1(e p0, String p1, r p2) {
        Runnable var1 = q1.k0(p0, 2131951934);
        new s0(p2, p1, p0);
        q1.B1(var1, new s0(p2, p1, p0));
        return;
    }

    public static void w(q1$d p0, Runnable p1) {
        q1.a1(p0, p1);
        return;
    }

    private static void w0(e p0, boolean p1, String p2, k p3, List p4, AtomicBoolean p5, Runnable p6, r p7) {
        w var1 = w.i(p0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 25]
        }
        File var5 = var1.n(p2);
        boolean var6 = var5.exists();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        new IOException("Playlist already exists");
        throw new IOException("Playlist already exists");
        new ArrayList();
        new HashSet();
        j0$b var14 = var1.x();
        List var15 = q1.i0(var6, p3, p4, p5);
        Iterator var16 = var15.iterator();
        boolean var17 = var16.hasNext();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 43]
        }
        Object var21 = var16.next();
        boolean var22 = p5.get();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 6]
        }
        q1.r0(p7);
        return;
        boolean var28 = d0.u(var21);
        if (var28 == null || var28 == 0) {
            // jump to target [offset -26]
        }
        k var32 = q1.t0(var21);
        boolean var33 = new HashSet().add(var32);
        if (var33 == null || var33 == 0) {
            // jump to target [offset -36]
        }
        x var37 = var1.e(var21, 1, var14);
        boolean var38 = new ArrayList().add(var37);
        new e1(p5, "Playlist already exists", var1, p2, new ArrayList(), var6, p7);
        q1.B1(p6, new e1(p5, "Playlist already exists", var1, p2, new ArrayList(), var6, p7));
        return;
        q1.r0(p7);
        throw new e1(p5, "Playlist already exists", var1, p2, new ArrayList(), var6, p7);
    }

    private static List w1(Context p0, w p1, String p2, List p3) {
        String var1 = p1.j(p2);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return p3;
        Uri var6 = Uri.parse(var1);
        k var7 = k.a(var6);
        o0 var8 = var7.e();
        k var9 = z.e(var8);
        var9.n0();
        boolean var11 = var9.a();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 22]
        }
        boolean var15 = var9.i(15000L, r3);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        new IOException("Cannot connect to playlist folder");
        throw new IOException("Cannot connect to playlist folder");
        String var21 = var7.f();
        j var22 = var9.A(var21);
        boolean var23 = var22.h();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 139]
        }
        boolean var27 = var22.isDirectory();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 133]
        }
        List var31 = var9.f0(var22);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 119]
        }
        List var35 = e0.j(new IOException("Cannot connect to playlist folder"), var9, var22, var31);
        ArrayList var36 = d0.d(var35);
        new HashMap();
        Iterator var38 = p3.iterator();
        boolean var39 = var38.hasNext();
        if (var39 == null || var39 == 0) {
            // jump to target [offset 14]
        }
        Object var43 = var38.next();
        Object var44 = new HashMap().put(var43.f, var43);
        new ArrayList();
        int var46 = var36.size();
        int var47 = p3.size();
        if (var46 == var47) {
            // jump to target [offset 4]
        }
        j0$b var51 = "Cannot connect to playlist folder".x();
        int var52 = var36.size();
        if (0 >= var52) {
            // jump to target [offset 47]
        }
        Object var56 = var36.get(0);
        k var57 = q1.t0(var56);
        Object var58 = new HashMap().get(var57);
        if (var58 != null && var58 != 0) {
            // jump to target [offset 6]
        }
        x var62 = "Cannot connect to playlist folder".e(var56, 1, var51);
        int var63 = new ArrayList().size();
        int var64 = p3.size();
        if (var63 >= var64) {
            // jump to target [offset 8]
        }
        Object var68 = p3.get(var63);
        if (var62 == var68) {
            // jump to target [offset 3]
        }
        boolean var72 = new ArrayList().add(var62);
        if (1 == null || 1 == 0) {
            // jump to target [offset 3]
        }
        var9.k0(0);
        return new ArrayList();
        new IOException("Cannot read playlist folder");
        throw new IOException("Cannot read playlist folder");
        new IOException("Playlist folder is unavailable");
        throw new IOException("Playlist folder is unavailable");
        var9.k0(0);
        throw new IOException("Playlist folder is unavailable");
    }

    public static void x(int p0, e p1, boolean p2, String p3, String p4, List p5, String p6, Bundle p7, MediaControllerCompat p8, String p9, boolean p10) {
        q1.L0(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    private static void x0(AtomicBoolean p0, boolean p1, w p2, String p3, List p4, e p5, r p6) {
        boolean var1 = p0.get();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        q1.r0(p6);
        return;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 23]
        }
        File var10 = p2.n(p3);
        boolean var11 = var10.exists();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        new IOException("Playlist already exists");
        throw new IOException("Playlist already exists");
        if ("Playlist already exists" == null || "Playlist already exists" == 0) {
            // jump to target [offset 8]
        }
        new ArrayList();
        List var21 = p2.y(p3);
        new HashSet();
        Iterator var23 = var21.iterator();
        boolean var24 = var23.hasNext();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 14]
        }
        Object var28 = var23.next();
        boolean var29 = new HashSet().add(var28.f);
        Iterator var30 = p4.iterator();
        boolean var31 = var30.hasNext();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 20]
        }
        Object var35 = var30.next();
        boolean var36 = new HashSet().add(var35.f);
        if (var36 == null || var36 == 0) {
            // jump to target [offset -18]
        }
        boolean var40 = var21.add(var35);
        p2.F(p3, var21);
        new i1(p5, p6, p3, new IOException("Playlist already exists"));
        boolean var43 = q1.e.post(new i1(p5, p6, p3, new IOException("Playlist already exists")));
        q1.r0(p6);
        return;
        q1.r0(p6);
        throw new IOException("Playlist already exists");
    }

    private static void x1(e p0, String p1, Runnable p2) {
        boolean var1 = "temporary_playlist".equals(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        Runnable var6 = q1.k0(p0, 2131952350);
        new b1(p0, p1, p2);
        q1.B1(var6, new b1(p0, p1, p2));
        return;
    }

    public static Uri y(Context p0, w p1, x p2) {
        Uri var1 = q1.F0(p0, p1, p2);
        return var1;
    }

    private static void y0(e p0, r p1, String p2, AtomicBoolean p3) {
        boolean var1 = p0.isFinishing();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 25]
        }
        boolean var5 = p0.isDestroyed();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 19]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        p1.dismiss();
        q1.u1(p0, p2);
        boolean var14 = p3.get();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 5]
        }
        q1.J1(p0, p2);
        return;
    }

    public static void y1(e p0, String p1, x p2, Consumer p3) {
        boolean var1 = g.c(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        Runnable var6 = q1.k0(p0, 2131951943);
        new y0(p0, p1, p2, p3);
        q1.B1(var6, new y0(p0, p1, p2, p3));
        return;
    }

    public static void z(e p0, boolean p1, String p2, k p3, List p4, AtomicBoolean p5, d p6, r p7) {
        q1.w0(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    private static void z0(w p0, List p1, boolean p2, e p3, k p4, String p5) {
        List var1 = p0.v();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 10]
        }
        new Object();
        boolean var6 = Collection$-EL.removeIf(var1, new Object());
        if (p2 == null || p2 == 0) {
            // jump to target [offset 8]
        }
        var1.add(0, "temporary_playlist");
        new ArrayList();
        Iterator var12 = var1.iterator();
        boolean var13 = var12.hasNext();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 21]
        }
        Object var17 = var12.next();
        String var18 = q1.t1(p3, var17);
        new g(var17, var18);
        boolean var20 = new ArrayList().add(new g(var17, var18));
        new z(p3, p1, var1, p4, new ArrayList(), p5);
        boolean var22 = q1.e.post(new z(p3, p1, var1, p4, new ArrayList(), p5));
        return;
    }

    private static void z1(e p0, String p1, Runnable p2) {
        boolean var1 = g.c(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 32]
        }
        FragmentManager var5 = p0.getSupportFragmentManager();
        boolean var6 = var5.M();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        new c1(p0, p1, p2);
        s0 var11 = s0.t3(p1, new c1(p0, p1, p2));
        FragmentManager var12 = p0.getSupportFragmentManager();
        v.e0(var12, var11, "rename_playlist", 1);
        return;
    }
}
