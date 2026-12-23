// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.FtpServerService (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.IBinder;
import ax.q7.x;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.logging.Logger;

public class FtpServerService extends Service {

    private static final Logger x0;
    private static FtpServerService$d y0;
    private FtpServerService$e X;
    private ServerSocket Y;
    private FtpServerService$f Z;
    private x n0;
    private int o0;
    private String p0;
    private final IBinder q;
    private boolean q0;
    private WifiManager r0;
    private int s0;
    private String t0;
    private List u0;
    private HashSet v0;
    private HashMap w0;

    static {
        Logger var1 = j.a(FtpServerService.class);
        FtpServerService.x0 = var1;
        return;
    }

    public FtpServerService() {
        super();
        FtpServerService$c var1 = new FtpServerService$c(this);
        this.q = var1;
        ArrayList var2 = new ArrayList();
        this.u0 = var2;
        HashSet var3 = new HashSet();
        this.v0 = var3;
        HashMap var4 = new HashMap();
        this.w0 = var4;
        return;
    }

    private void A(FtpServerService$b p0) {
        boolean var1 = this.u0.remove(p0);
        int var2 = this.u0.size();
        if (var2 <= 0) {
            this.stopSelf();
        } else {
            return;
        }
        throw var3;
    }

    private void D() {
        ServerSocket var1 = new ServerSocket();
        this.Y = var1;
        var1.setReuseAddress(true);
        InetSocketAddress var2 = new InetSocketAddress(this.o0);
        this.Y.bind(var2);
        return;
    }

    private void E(Intent p0) {
        String var1 = p0.getStringExtra("extra_ip_address");
        this.t0 = var1;
        int var2 = p0.getIntExtra("extra_port_number", 0);
        this.o0 = var2;
        String var3 = p0.getStringExtra("extra_password");
        this.p0 = var3;
        if (FtpServerService.y0 == null) {
            FtpServerService$d var4 = new FtpServerService$d(this);
            FtpServerService.y0 = var4;
            var4.start();
        }
        return;
    }

    private void F() {
        if (this.X != null) {
            this.X.c();
        }
        FtpServerService.y0.a(true);
        if (FtpServerService.y0 != null) {
            FtpServerService.y0.interrupt();
            FtpServerService.y0.join(10000L, r2);
            var1.printStackTrace();
            boolean var2 = FtpServerService.y0.isAlive();
            if (!var2) {
                FtpServerService.y0 = null;
            }
        }
        this.t();
        return;
    }

    public static void a(FtpServerService p0) {
        p0.D();
        return;
    }

    public static x b(FtpServerService p0) {
        return p0.n0;
    }

    public static boolean c(FtpServerService p0) {
        return p0.q0;
    }

    public static String d(FtpServerService p0) {
        return p0.p0;
    }

    public static List e(FtpServerService p0) {
        return p0.u0;
    }

    public static void f(FtpServerService p0, FtpServerService$b p1) {
        p0.s(p1);
        return;
    }

    public static HashSet g(FtpServerService p0) {
        return p0.v0;
    }

    public static void h(FtpServerService p0, InetAddress p1) {
        p0.y(p1);
        return;
    }

    public static void i(FtpServerService p0, FtpServerService$b p1) {
        p0.A(p1);
        return;
    }

    public static void j(FtpServerService p0) {
        p0.r();
        return;
    }

    public static FtpServerService$e k(FtpServerService p0) {
        return p0.X;
    }

    public static FtpServerService$f l(FtpServerService p0) {
        return p0.Z;
    }

    public static FtpServerService$f m(FtpServerService p0, FtpServerService$f p1) {
        p0.Z = p1;
        return p1;
    }

    public static WifiManager n(FtpServerService p0) {
        return p0.r0;
    }

    public static void o(FtpServerService p0) {
        p0.z();
        return;
    }

    public static void p(FtpServerService p0) {
        p0.u();
        return;
    }

    public static ServerSocket q(FtpServerService p0) {
        return p0.Y;
    }

    private void r() {
        int var1 = w.a(this, 0L, r1, "FtpServerService");
        this.s0 = var1;
        return;
    }

    private void s(FtpServerService$b p0) {
        int var1 = this.u0.size();
        if (var1 == 0) {
            Intent var2 = new Intent(this, FtpServerService.class);
            ComponentName var3 = this.startService(var2);
        } else {
            boolean var5 = this.u0.add(p0);
            return;
        }
        throw var4;
    }

    private void t() {
        Iterator var1 = this.u0.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            if (var3 == null) { continue; }
            var3.a();
            continue;
        } else {
            return;
        }
        throw var4;
    }

    private void u() {
        if (this.Y != null) {
            this.Y.close();
            return;
            var1.printStackTrace();
        }
        return;
    }

    private Notification v() {
        String var1 = FtpServerService.w(this.t0, this.o0);
        f var2 = f.k(this);
        Notification var3 = var2.e(this, var1);
        return var3;
    }

    public static String w(String p0, int p1) {
        StringBuilder var1 = new StringBuilder("ftp://");
        var1.append(p0);
        var1.append(":");
        var1.append(p1);
        String var2 = var1.toString();
        return var2;
    }

    public static boolean x() {
        if (FtpServerService.y0 != null) {
            boolean var1 = FtpServerService.y0.isAlive();
            if (var1) {
                return true;
            }
        }
        return false;
    }

    private void y(InetAddress p0) {
        Object var1 = this.w0.get(p0);
        if (var1 == null) {
            Integer var2 = Integer.valueOf(1);
        } else {
            int var3 = var1.intValue();
            Integer var4 = Integer.valueOf((var3 + 1));
        }
        Object var5 = this.w0.put(p0, var4);
        int var6 = var4.intValue();
        if (var6 >= 10) {
            boolean var7 = this.v0.add(p0);
        }
        return;
    }

    private void z() {
        boolean var1 = w.d(this.s0);
        return;
    }

    public void B(FtpServerService$e p0) {
        this.X = p0;
        return;
    }

    public void C(boolean p0) {
        this.q0 = p0;
        return;
    }

    public IBinder onBind(Intent p0) {
        this.E(p0);
        Notification var1 = this.v();
        this.startForeground(301, var1);
        b var2 = c.i(this);
        b var3 = var2.f();
        b var4 = var3.b("Foreground not allowed : ftp server service");
        var4.h();
        return this.q;
    }

    public void onCreate() {
        super.onCreate();
        Context var1 = this.getApplicationContext();
        Object var2 = var1.getSystemService("wifi");
        this.r0 = var2;
        x var3 = new x(this, 3, "FTP_SERVER");
        this.n0 = var3;
        return;
    }

    public void onDestroy() {
        this.stopForeground(true);
        super.onDestroy();
        return;
    }

    public void onRebind(Intent p0) {
        this.E(p0);
        return;
    }

    public int onStartCommand(Intent p0, int p1, int p2) {
        return 2;
    }

    public boolean onUnbind(Intent p0) {
        this.F();
        return true;
    }
}
