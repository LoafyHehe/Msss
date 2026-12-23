// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.service.HttpServerService (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

import android.app.Notification;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import ax.l6.i;
import ax.q7.x;
import ax.u6.k;
import com.alphainventor.filemanager.file.j;
import java.util.Set;
import java.util.logging.Logger;

public class HttpServerService extends Service {

    private static final Logger w0;
    private static boolean x0;
    private static HttpServerService y0;
    private static boolean z0;
    private boolean X;
    private boolean Y;
    private Handler Z;
    private Set n0;
    private int o0;
    private boolean p0;
    private HttpServerService$e q;
    private long q0;
    private x r0;
    private b$a s0;
    Runnable t0;
    boolean u0;
    BroadcastReceiver v0;

    static {
        Logger var1 = j.a(HttpServerService.class);
        HttpServerService.w0 = var1;
        HttpServerService.x0 = 0;
        HttpServerService.y0 = 0;
        HttpServerService.z0 = 0;
        return;
    }

    public HttpServerService() {
        super();
        Looper var2 = Looper.getMainLooper();
        Handler var3 = new Handler(var2);
        this.Z = var3;
        b var5 = new b(0);
        this.n0 = var5;
        HttpServerService$a var7 = new HttpServerService$a(this);
        this.s0 = var7;
        HttpServerService$b var9 = new HttpServerService$b(this);
        this.t0 = var9;
        HttpServerService$c var11 = new HttpServerService$c(this);
        this.v0 = var11;
        return;
    }

    public static HttpServerService$e a(HttpServerService p0) {
        return p0.q;
    }

    public static HttpServerService$e b(HttpServerService p0, HttpServerService$e p1) {
        p0.q = p1;
        return p1;
    }

    public static int c(HttpServerService p0) {
        return p0.o0;
    }

    public static int d(HttpServerService p0, int p1) {
        p0.o0 = p1;
        return p1;
    }

    public static Logger e() {
        return HttpServerService.w0;
    }

    public static boolean f(HttpServerService p0) {
        return p0.X;
    }

    public static boolean g(HttpServerService p0, boolean p1) {
        p0.X = p1;
        return p1;
    }

    public static boolean h() {
        return HttpServerService.z0;
    }

    public static void i(HttpServerService p0) {
        p0.y();
        return;
    }

    public static boolean j(HttpServerService p0) {
        return p0.Y;
    }

    public static Uri l(int p0, k p1) {
        String var1 = b.F(p1);
        Uri var2 = HttpServerService.n(p0, var1);
        return var2;
    }

    public static Uri m(int p0, j p1) {
        String var1 = b.G(p1);
        Uri var2 = HttpServerService.n(p0, var1);
        return var2;
    }

    private static Uri n(int p0, String p1) {
        Uri$Builder var1 = new Uri$Builder();
        Uri$Builder var2 = var1.scheme("http");
        StringBuilder var3 = new StringBuilder("127.0.0.1:");
        StringBuilder var4 = var3.append(p0);
        String var5 = var3.toString();
        Uri$Builder var6 = var2.encodedAuthority(var5);
        Uri$Builder var7 = var6.path(p1);
        Uri var8 = var7.build();
        return var8;
    }

    private Notification p(Intent p0, boolean p1) {
        f var1 = f.k(this);
        Notification var2 = var1.f(this, p0, p1);
        return var2;
    }

    public static HttpServerService$e r() {
        if (HttpServerService.x0 == null || HttpServerService.x0 == 0) {
            // jump to target [offset 9]
        }
        HttpServerService$e var4 = HttpServerService.y0.q();
        return var4;
        return HttpServerService$e.q;
    }

    public static void s(Context p0, i p1, int p2, boolean p3, boolean p4, boolean p5, Intent p6) {
        Intent var1 = new Intent(p0, HttpServerService.class);
        Intent var2 = var1.putExtra("location", p1);
        Intent var3 = var1.putExtra("location_key", p2);
        Intent var4 = var1.putExtra("play_intent", p6);
        Intent var5 = var1.putExtra("music_playback", p3);
        Intent var6 = var1.putExtra("is_multimedia", p4);
        if (p5 != null && p5 != 0) {
            // jump to target [offset 9]
        }
        boolean var10 = v.W(p0);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        Intent var14 = var1.putExtra("need_foreground", 1);
        if (1 == null || 1 == 0) {
            // jump to target [offset 31]
        }
        v.g0(p0, var1, 1, 1);
        HttpServerService.z0 = 1;
        return;
        b var21 = c.i(p0);
        b var22 = var21.f();
        b var23 = var22.b("START HTTP SERVICE FOREGROUND");
        b var24 = var23.l(1);
        var24.h();
        return;
        ComponentName var27 = var24.startService(var1);
        return;
    }

    public static void x(Context p0) {
        HttpServerService$e var1 = HttpServerService.r();
        int var2 = var1.ordinal();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 45]
        }
        if (var2 == 1) {
            // jump to target [offset 14]
        }
        if (var2 == 2) {
            // jump to target [offset 3]
        }
        if (HttpServerService.y0 == null || HttpServerService.y0 == 0) {
            // jump to target [offset 41]
        }
        HttpServerService.y0.v();
        return;
        if (HttpServerService.y0 == null || HttpServerService.y0 == 0) {
            // jump to target [offset 18]
        }
        if (HttpServerService.y0.X == null || HttpServerService.y0.X == 0) {
            // jump to target [offset 14]
        }
        boolean var23 = MusicService.I();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 8]
        }
        HttpServerService.y0.t();
        return;
        if (HttpServerService.y0 == null || HttpServerService.y0 == 0) {
            // jump to target [offset 13]
        }
        HttpServerService.y0.t();
        return;
        if (HttpServerService.y0 == null || HttpServerService.y0 == 0) {
            // jump to target [offset 5]
        }
        HttpServerService.y0.v();
        return;
    }

    private void y() {
        if (r4 <= 0) {
            // jump to target [offset 30]
        }
        long var4 = SystemClock.uptimeMillis();
        if (r4 >= 0) {
            // jump to target [offset 13]
        }
        HttpServerService$d var8 = new HttpServerService$d(this);
        boolean var9 = this.Z.postDelayed(var8, 100L, r3);
        return;
        this.stopSelf();
        return;
        this.stopSelf();
        return;
    }

    public void k() {
        if (this.X != null && this.X != 0) {
            // jump to target [offset 24]
        }
        b var4 = b.h();
        boolean var5 = var4.m();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 14]
        }
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 21]
        }
        this.stopForeground(1);
        this.p0 = 0;
        return;
        if (this.X != null && this.X != 0) {
            // jump to target [offset 9]
        }
        b var18 = b.h();
        boolean var19 = var18.m();
        return;
    }

    public void o() {
        if (this.u0 == null || this.u0 == 0) {
            // jump to target [offset 22]
        }
        HttpServerService.w0.fine("Cancel timeout to stop multimedia server");
        this.Z.removeCallbacks(this.t0);
        this.u0 = 0;
        return;
        throw 0;
    }

    public IBinder onBind(Intent p0) {
        return 0;
    }

    public void onCreate() {
        super.onCreate();
        HttpServerService.w0.fine("Http server created");
        this.q = HttpServerService$e.q;
        this.u0 = 0;
        IntentFilter var5 = new IntentFilter("local.intent.action.LOCAL_PLAYBACK_STOP");
        a var6 = a.b(this);
        var6.c(var5, this.v0);
        x var8 = new x(this, 3, "HTTP_SERVER");
        this.r0 = var8;
        return;
    }

    public void onDestroy() {
        super.onDestroy();
        HttpServerService.x0 = 0;
        this.o();
        b var4 = b.i(this);
        var4.r(this.s0);
        Iterator var6 = this.n0.iterator();
        boolean var7 = var6.hasNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 16]
        }
        Object var11 = var6.next();
        b var12 = b.i(this);
        var12.s(var11);
        this.n0.clear();
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 8]
        }
        this.stopForeground(1);
        this.p0 = 0;
        HttpServerService.y0 = 0;
        a var21 = a.b(this);
        var21.e(this.v0);
        this.r0.c();
        HttpServerService.w0.fine("Http server stopped");
        return;
    }

    public int onStartCommand(Intent p0, int p1, int p2) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        Parcelable var4 = p0.getParcelableExtra("play_intent");
        boolean var5 = p0.getBooleanExtra("is_multimedia", 1);
        boolean var6 = p0.getBooleanExtra("need_foreground", 1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 39]
        }
        HttpServerService.z0 = 0;
        Notification var11 = this.p(var4, var5);
        this.startForeground(232, var11);
        long var13 = SystemClock.uptimeMillis();
        this.q0 = var13;
        this.p0 = 1;
        b var16 = c.i(this);
        b var17 = var16.f();
        b var18 = var17.b("Foreground not allowed : http server service");
        var18.h();
        HttpServerService.y0 = this;
        HttpServerService.x0 = 1;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 16]
        }
        b var25 = b.i(this);
        boolean var26 = var25.m();
        if (var26 != null && var26 != 0) {
            // jump to target [offset 5]
        }
        this.y();
        return 2;
        Serializable var32 = var26.getSerializableExtra("location");
        int var33 = var26.getIntExtra("location_key", 0);
        if (var32 != null && var32 != 0) {
            // jump to target [offset 63]
        }
        b var37 = c.i(this);
        b var38 = var37.f();
        b var39 = var38.b("HTTP SERVER NO LOCATION");
        b var40 = var39.j();
        StringBuilder var41 = new StringBuilder("op:");
        b var42 = b.i(this);
        boolean var43 = var42.m();
        StringBuilder var44 = var41.append(var43);
        String var45 = var41.toString();
        b var46 = var40.g(var45);
        var46.h();
        b var48 = b.i(this);
        boolean var49 = var48.m();
        if (var49 != null && var49 != 0) {
            // jump to target [offset 5]
        }
        this.y();
        return 2;
        k var55 = z.d(var43, var33);
        boolean var56 = var49.getBooleanExtra("music_playback", 0);
        if (var56 == null || var56 == 0) {
            // jump to target [offset 15]
        }
        this.X = var45;
        int var61 = this.n0.size();
        if (var61 != null && var61 != 0) {
            // jump to target [offset 7]
        }
        this.Y = var45;
        this.Y = 0;
        boolean var67 = this.n0.contains(var55);
        if (var67 != null && var67 != 0) {
            // jump to target [offset 15]
        }
        boolean var71 = this.n0.add(var55);
        b var72 = b.i(this);
        var72.g(var55);
        b var74 = b.i(this);
        var74.h();
        b var76 = b.i(this);
        var76.f(this.s0);
        this.o();
        this.q = HttpServerService$e.q;
        this.t();
        this.r0.a();
        return 2;
    }

    public void onTimeout(int p0, int p1) {
        super.onTimeout(p0, p1);
        this.stopForeground(1);
        Exception var3 = new Exception("HttpServerServiceTimeout");
        d.d("http server service timeout", var3);
        return;
    }

    public HttpServerService$e q() {
        return this.q;
    }

    public void t() {
        if (this.q != HttpServerService$e.q) {
            // jump to target [offset 39]
        }
        StringBuilder var4 = new StringBuilder("Start timeout to stop multimedia server : onstart : (music:");
        StringBuilder var5 = var4.append(this.X);
        StringBuilder var6 = var4.append(")");
        String var7 = var4.toString();
        HttpServerService.w0.fine(var7);
        boolean var9 = this.Z.postDelayed(this.t0, 180000L, r3);
        if (this.X == null || this.X == 0) {
            // jump to target [offset 30]
        }
        HttpServerService.w0.fine("Start timeout to stop multimedia server : music playback pause");
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 8]
        }
        boolean var17 = this.Z.postDelayed(this.t0, 600000L, 180000L);
        boolean var18 = this.Z.postDelayed(this.t0, 1800000L, 180000L);
        b var19 = b.h();
        boolean var20 = var19.m();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 19]
        }
        HttpServerService.w0.fine("Start timeout to stop multimedia server : foreground");
        boolean var25 = this.Z.postDelayed(this.t0, 3000L, this.Z);
        HttpServerService.w0.fine("Start timeout to stop multimedia server : background");
        boolean var27 = this.Z.postDelayed(this.t0, this.t0, 3000L);
        this.u0 = 1;
        return;
        throw 1;
    }

    public void u() {
        HttpServerService.w0.fine("Start timeout to stop multimedia server : music playback stop");
        boolean var2 = this.Z.postDelayed(this.t0, 3000L, r3);
        this.u0 = 1;
        return;
        throw 1;
    }

    public void v() {
        HttpServerService.w0.fine("Start timeout to stop multimedia server : onResume UI");
        boolean var2 = this.Z.postDelayed(this.t0, 3000L, r3);
        this.u0 = 1;
        return;
        throw 1;
    }

    public void w() {
        HttpServerService.w0.fine("Start timeout to stop multimedia server : wating foreground");
        boolean var2 = this.Z.postDelayed(this.t0, 30000L, r3);
        this.u0 = 1;
        return;
        throw 1;
    }
}
