// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        HttpServerService.x0 = false;
        HttpServerService.y0 = null;
        HttpServerService.z0 = false;
        return;
    }

    public HttpServerService() {
        super();
        Looper var1 = Looper.getMainLooper();
        Handler var2 = new Handler(var1);
        this.Z = var2;
        b var3 = new b(0);
        this.n0 = var3;
        HttpServerService$a var4 = new HttpServerService$a(this);
        this.s0 = var4;
        HttpServerService$b var5 = new HttpServerService$b(this);
        this.t0 = var5;
        HttpServerService$c var6 = new HttpServerService$c(this);
        this.v0 = var6;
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
        var3.append(p0);
        String var4 = var3.toString();
        Uri$Builder var5 = var2.encodedAuthority(var4);
        Uri$Builder var6 = var5.path(p1);
        Uri var7 = var6.build();
        return var7;
    }

    private Notification p(Intent p0, boolean p1) {
        f var1 = f.k(this);
        Notification var2 = var1.f(this, p0, p1);
        return var2;
    }

    public static HttpServerService$e r() {
        if (HttpServerService.x0) {
            HttpServerService$e var1 = HttpServerService.y0.q();
            return var1;
        }
        return HttpServerService$e.q;
    }

    public static void s(Context p0, i p1, int p2, boolean p3, boolean p4, boolean p5, Intent p6) {
        Intent var1 = new Intent(p0, HttpServerService.class);
        Intent var2 = var1.putExtra("location", p1);
        Intent var3 = var1.putExtra("location_key", p2);
        Intent var4 = var1.putExtra("play_intent", p6);
        Intent var5 = var1.putExtra("music_playback", p3);
        Intent var6 = var1.putExtra("is_multimedia", p4);
        if (!p5) {
            boolean var7 = v.W(p0);
            if (var7) {
            }
        }
        Intent var8 = var1.putExtra("need_foreground", true);
        if (1 != 0) {
            v.g0(p0, var1, true, true);
            HttpServerService.z0 = true;
            return;
            b var10 = c.i(p0);
            b var11 = var10.f();
            b var12 = var11.b("START HTTP SERVICE FOREGROUND");
            b var13 = var12.l(var9);
            var13.h();
            return;
        }
        ComponentName var14 = p0.startService(var1);
        return;
    }

    public static void x(Context p0) {
        HttpServerService$e var1 = HttpServerService.r();
        int var2 = var1.ordinal();
        if (var2 != 0) {
            if (var2 != 1) {
                if (var2 != 2) {
                } else {
                    if (HttpServerService.y0 != null) {
                        HttpServerService.y0.v();
                        return;
                        if (HttpServerService.y0 != null) {
                            if (HttpServerService.y0.X) {
                                boolean var3 = MusicService.I();
                                if (!var3) { break; }
                                HttpServerService.y0.t();
                                return;
                            }
                        }
                        if (HttpServerService.y0 != null) {
                            HttpServerService.y0.t();
                            return;
                            if (HttpServerService.y0 != null) {
                                HttpServerService.y0.v();
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    private void y() {
        if (r4 > 0) {
            long var1 = SystemClock.uptimeMillis();
            if (r4 < 0) {
                HttpServerService$d var2 = new HttpServerService$d(this);
                boolean var3 = this.Z.postDelayed(var2, 100L, r3);
                return;
            }
            this.stopSelf();
            return;
        }
        this.stopSelf();
        return;
    }

    public void k() {
        if (!this.X) {
            b var1 = b.h();
            boolean var2 = var1.m();
            if (var2) {
                if (!this.p0) { break; }
                this.stopForeground(true);
                this.p0 = false;
                return;
            }
        }
        if (!this.X) {
            b var3 = b.h();
            boolean var4 = var3.m();
        }
        return;
    }

    public void o() {
        if (this.u0) {
            HttpServerService.w0.fine("Cancel timeout to stop multimedia server");
            this.Z.removeCallbacks(this.t0);
            this.u0 = false;
        } else {
            return;
        }
        throw var1;
    }

    public IBinder onBind(Intent p0) {
        return null;
    }

    public void onCreate() {
        super.onCreate();
        HttpServerService.w0.fine("Http server created");
        this.q = HttpServerService$e.q;
        this.u0 = false;
        IntentFilter var1 = new IntentFilter("local.intent.action.LOCAL_PLAYBACK_STOP");
        a var2 = a.b(this);
        var2.c(var1, this.v0);
        x var3 = new x(this, 3, "HTTP_SERVER");
        this.r0 = var3;
        return;
    }

    public void onDestroy() {
        super.onDestroy();
        HttpServerService.x0 = false;
        this.o();
        b var1 = b.i(this);
        var1.r(this.s0);
        Iterator var2 = this.n0.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            b var5 = b.i(this);
            var5.s(var4);
            continue;
        }
        this.n0.clear();
        if (this.p0) {
            this.stopForeground(true);
            this.p0 = false;
        }
        HttpServerService.y0 = null;
        a var6 = a.b(this);
        var6.e(this.v0);
        this.r0.c();
        HttpServerService.w0.fine("Http server stopped");
        return;
    }

    public int onStartCommand(Intent p0, int p1, int p2) {
        if (p0 == null) {
        } else {
            Parcelable var1 = p0.getParcelableExtra("play_intent");
            boolean var2 = p0.getBooleanExtra("is_multimedia", true);
            boolean var3 = p0.getBooleanExtra("need_foreground", true);
        }
        if (var3) {
            HttpServerService.z0 = false;
            Notification var4 = this.p(var1, var2);
            this.startForeground(232, var4);
            long var5 = SystemClock.uptimeMillis();
            this.q0 = var5;
            this.p0 = true;
            b var6 = c.i(this);
            b var7 = var6.f();
            b var8 = var7.b("Foreground not allowed : http server service");
            var8.h();
        }
        HttpServerService.y0 = this;
        HttpServerService.x0 = true;
        if (p0 == null) {
            b var9 = b.i(this);
            boolean var10 = var9.m();
            if (!var10) {
                this.y();
            }
            return 2;
        }
        Serializable var11 = p0.getSerializableExtra("location");
        int var12 = p0.getIntExtra("location_key", 0);
        if (var11 == null) {
            b var13 = c.i(this);
            b var14 = var13.f();
            b var15 = var14.b("HTTP SERVER NO LOCATION");
            b var16 = var15.j();
            StringBuilder var17 = new StringBuilder("op:");
            b var18 = b.i(this);
            boolean var19 = var18.m();
            var17.append(var19);
            String var20 = var17.toString();
            b var21 = var16.g(var20);
            var21.h();
            b var22 = b.i(this);
            boolean var23 = var22.m();
            if (!var23) {
                this.y();
            }
            return 2;
        }
        k var24 = z.d(var11, var12);
        boolean var25 = p0.getBooleanExtra("music_playback", false);
        if (var25) {
            this.X = true;
            int var26 = this.n0.size();
            if (var26 != 0) { break; }
            this.Y = true;
        } else {
            this.Y = false;
        }
        boolean var27 = this.n0.contains(var24);
        if (!var27) {
            boolean var28 = this.n0.add(var24);
            b var29 = b.i(this);
            var29.g(var24);
        } else {
            b var30 = b.i(this);
            var30.h();
        }
        b var31 = b.i(this);
        var31.f(this.s0);
        this.o();
        this.q = HttpServerService$e.q;
        this.t();
        this.r0.a();
        return 2;
    }

    public void onTimeout(int p0, int p1) {
        super.onTimeout(p0, p1);
        this.stopForeground(1);
        Exception var1 = new Exception("HttpServerServiceTimeout");
        d.d("http server service timeout", var1);
        return;
    }

    public HttpServerService$e q() {
        return this.q;
    }

    public void t() {
        if (this.q == HttpServerService$e.q) {
            StringBuilder var1 = new StringBuilder("Start timeout to stop multimedia server : onstart : (music:");
            var1.append(this.X);
            var1.append(")");
            String var2 = var1.toString();
            HttpServerService.w0.fine(var2);
            boolean var3 = this.Z.postDelayed(this.t0, 180000L, r3);
        } else {
            if (this.X) {
                HttpServerService.w0.fine("Start timeout to stop multimedia server : music playback pause");
                if (this.p0) {
                    boolean var5 = this.Z.postDelayed(this.t0, 600000L, HttpServerService$e.q);
                } else {
                    boolean var6 = this.Z.postDelayed(this.t0, 1800000L, HttpServerService$e.q);
                    b var7 = b.h();
                    boolean var8 = var7.m();
                    if (var8) {
                        HttpServerService.w0.fine("Start timeout to stop multimedia server : foreground");
                        boolean var9 = this.Z.postDelayed(this.t0, 3000L, r3);
                    } else {
                        HttpServerService.w0.fine("Start timeout to stop multimedia server : background");
                        boolean var10 = this.Z.postDelayed(this.t0, 600000L, HttpServerService$e.q);
                    }
                }
            }
            this.u0 = true;
            return;
        }
        throw var4;
    }

    public void u() {
        HttpServerService.w0.fine("Start timeout to stop multimedia server : music playback stop");
        boolean var1 = this.Z.postDelayed(this.t0, 3000L, r3);
        this.u0 = true;
        return;
        throw var2;
    }

    public void v() {
        HttpServerService.w0.fine("Start timeout to stop multimedia server : onResume UI");
        boolean var1 = this.Z.postDelayed(this.t0, 3000L, r3);
        this.u0 = true;
        return;
        throw var2;
    }

    public void w() {
        HttpServerService.w0.fine("Start timeout to stop multimedia server : wating foreground");
        boolean var1 = this.Z.postDelayed(this.t0, 30000L, r3);
        this.u0 = true;
        return;
        throw var2;
    }
}
