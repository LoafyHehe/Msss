// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.SshAuthenticationService (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import ax.e7.e;
import java.util.HashSet;

public final class SshAuthenticationService extends Service {

    private static final HashSet Z;
    private static SshAuthenticationService n0;
    private final HashSet X;
    private final Runnable Y;
    private final Handler q;

    static {
        HashSet var1 = new HashSet();
        SshAuthenticationService.Z = var1;
        return;
    }

    public SshAuthenticationService() {
        super();
        Looper var1 = Looper.getMainLooper();
        Handler var2 = new Handler(var1);
        this.q = var2;
        HashSet var3 = new HashSet();
        this.X = var3;
        g var4 = new g(this, 1);
        this.Y = var4;
        return;
    }

    public static void a(SshAuthenticationService p0) {
        p0.b();
        return;
    }

    private void b() {
        HashSet var1 = new HashSet(this.X);
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            boolean var5 = SshAuthenticationService.Z.remove(var4);
            var4.d();
            continue;
        }
        this.X.clear();
        this.stopForeground(true);
        this.stopSelf();
        return;
    }

    public static void c(e p0) {
        boolean var1 = SshAuthenticationService.Z.remove(p0);
        if (SshAuthenticationService.n0 != null) {
            boolean var2 = SshAuthenticationService.n0.X.remove(p0);
            boolean var3 = SshAuthenticationService.Z.isEmpty();
            if (var3) {
                SshAuthenticationService.n0.stopSelf();
            }
        }
        return;
    }

    public static void d(Context p0, e p1) {
        boolean var1 = p1.m();
        if (!var1) {
            boolean var2 = SshAuthenticationService.Z.add(p1);
            if (!var2) {
            } else {
                Context var3 = p0.getApplicationContext();
                Intent var4 = new Intent(p0, SshAuthenticationService.class);
                b.f(var3, var4);
                return;
                int var7 = Log.e("SshAuthentication", "Cannot start SSH authentication service", var5);
                boolean var8 = SshAuthenticationService.Z.remove(p1);
                p1.d();
            }
        }
        return;
    }

    public IBinder onBind(Intent p0) {
        return null;
    }

    public void onDestroy() {
        this.q.removeCallbacks(this.Y);
        if (SshAuthenticationService.n0 == this) {
            SshAuthenticationService.n0 = null;
        }
        this.b();
        super.onDestroy();
        return;
    }

    public int onStartCommand(Intent p0, int p1, int p2) {
        SshAuthenticationService.n0 = this;
        boolean var1 = this.X.addAll(SshAuthenticationService.Z);
        f var2 = f.k(this);
        Intent var3 = w.D(this, false);
        String var4 = this.getString(2131952191);
        o var5 = new o(this, "service");
        var5.u.icon = 2131231194;
        CharSequence var6 = o.b(var4);
        var5.e = var6;
        new Object[1][0] = var4;
        String var7 = this.getString(2131951878, new Object[1]);
        CharSequence var8 = o.b(var7);
        var5.f = var8;
        PendingIntent var9 = k.a(this, 233, var3, 0, false);
        var5.g = var9;
        var5.e(2, true);
        var5.e(8, true);
        var5.s = 0;
        Notification var10 = var5.a();
        this.startForeground(233, var10);
        this.q.removeCallbacks(this.Y);
        boolean var11 = this.q.postDelayed(this.Y, 170000L, 1);
        int var14 = Log.e("SshAuthentication", "Cannot promote SSH authentication service", var12);
        this.b();
        boolean var15 = SshAuthenticationService.Z.isEmpty();
        if (var15) {
            this.stopSelf(p2);
        }
        return 2;
    }

    public void onTimeout(int p0) {
        this.b();
        return;
    }

    public void onTimeout(int p0, int p1) {
        this.b();
        return;
    }
}
