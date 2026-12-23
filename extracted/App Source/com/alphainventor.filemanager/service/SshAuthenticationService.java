// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        Looper var2 = Looper.getMainLooper();
        Handler var3 = new Handler(var2);
        this.q = var3;
        HashSet var5 = new HashSet();
        this.X = var5;
        g var7 = new g(this, 1);
        this.Y = var7;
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
        if (var3 == null || var3 == 0) {
            // jump to target [offset 17]
        }
        Object var7 = var2.next();
        boolean var8 = SshAuthenticationService.Z.remove(var7);
        var7.d();
        this.X.clear();
        this.stopForeground(1);
        this.stopSelf();
        return;
    }

    public static void c(e p0) {
        boolean var1 = SshAuthenticationService.Z.remove(p0);
        if (SshAuthenticationService.n0 == null || SshAuthenticationService.n0 == 0) {
            // jump to target [offset 18]
        }
        boolean var5 = SshAuthenticationService.n0.X.remove(p0);
        boolean var6 = SshAuthenticationService.Z.isEmpty();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 7]
        }
        SshAuthenticationService.n0.stopSelf();
        return;
    }

    public static void d(Context p0, e p1) {
        boolean var1 = p1.m();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 44]
        }
        boolean var5 = SshAuthenticationService.Z.add(p1);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        Context var9 = p0.getApplicationContext();
        Intent var10 = new Intent(p0, SshAuthenticationService.class);
        b.f(var9, var10);
        return;
        int var13 = Log.e("SshAuthentication", "Cannot start SSH authentication service", p0);
        boolean var14 = SshAuthenticationService.Z.remove(p1);
        p1.d();
        return;
    }

    public IBinder onBind(Intent p0) {
        return 0;
    }

    public void onDestroy() {
        this.q.removeCallbacks(this.Y);
        if (SshAuthenticationService.n0 != this) {
            // jump to target [offset 5]
        }
        SshAuthenticationService.n0 = 0;
        this.b();
        super.onDestroy();
        return;
    }

    public int onStartCommand(Intent p0, int p1, int p2) {
        SshAuthenticationService.n0 = this;
        boolean var2 = this.X.addAll(SshAuthenticationService.Z);
        f var3 = f.k(this);
        Intent var4 = w.D(this, 0);
        String var5 = this.getString(2131952191);
        o var6 = new o(this, "service");
        var6.u.icon = 2131231194;
        CharSequence var8 = o.b(var5);
        var6.e = var8;
        new Object[1][0] = var5;
        String var11 = this.getString(2131951878, new Object[1]);
        CharSequence var12 = o.b(var11);
        var6.f = var12;
        PendingIntent var14 = k.a(this, 233, var4, 0, 0);
        var6.g = var14;
        var6.e(2, 1);
        var6.e(8, 1);
        var6.s = 0;
        Notification var19 = var6.a();
        this.startForeground(233, var19);
        this.q.removeCallbacks(this.Y);
        boolean var22 = this.q.postDelayed(this.Y, 170000L, 1);
        int var23 = Log.e("SshAuthentication", "Cannot promote SSH authentication service", this.q);
        this.b();
        boolean var25 = SshAuthenticationService.Z.isEmpty();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 5]
        }
        this.stopSelf(p2);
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
