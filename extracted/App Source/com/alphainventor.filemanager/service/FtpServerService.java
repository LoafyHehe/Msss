// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        FtpServerService$c var2 = new FtpServerService$c(this);
        this.q = var2;
        ArrayList var4 = new ArrayList();
        this.u0 = var4;
        HashSet var6 = new HashSet();
        this.v0 = var6;
        HashMap var8 = new HashMap();
        this.w0 = var8;
        return;
    }

    private void A(FtpServerService$b p0) {
        boolean var1 = this.u0.remove(p0);
        int var2 = this.u0.size();
        if (var2 > 0) {
            // jump to target [offset 8]
        }
        this.stopSelf();
        return;
        throw var2;
    }

    private void D() {
        ServerSocket var1 = new ServerSocket();
        this.Y = var1;
        var1.setReuseAddress(1);
        InetSocketAddress var4 = new InetSocketAddress(this.o0);
        this.Y.bind(var4);
        return;
    }

    private void E(Intent p0) {
        String var1 = p0.getStringExtra("extra_ip_address");
        this.t0 = var1;
        int var3 = p0.getIntExtra("extra_port_number", 0);
        this.o0 = var3;
        String var5 = p0.getStringExtra("extra_password");
        this.p0 = var5;
        if (FtpServerService.y0 != null && FtpServerService.y0 != 0) {
            // jump to target [offset 12]
        }
        FtpServerService$d var10 = new FtpServerService$d(this);
        FtpServerService.y0 = var10;
        var10.start();
        return;
    }

    private void F() {
        if (this.X == null || this.X == 0) {
            // jump to target [offset 5]
        }
        this.X.c();
        FtpServerService.y0.a(1);
        if (FtpServerService.y0 == null || FtpServerService.y0 == 0) {
            // jump to target [offset 28]
        }
        FtpServerService.y0.interrupt();
        FtpServerService.y0.join(10000L, r2);
        FtpServerService.y0.printStackTrace();
        boolean var12 = FtpServerService.y0.isAlive();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 5]
        }
        FtpServerService.y0 = 0;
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 15]
        }
        Intent var5 = new Intent(this, FtpServerService.class);
        ComponentName var6 = this.startService(var5);
        boolean var7 = this.u0.add(p0);
        return;
        throw p0;
    }

    private void t() {
        Iterator var1 = this.u0.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 16]
        }
        Object var6 = var1.next();
        if (var6 == null || var6 == 0) {
            // jump to target [offset -12]
        }
        var6.a();
        return;
        throw var1;
    }

    private void u() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 10]
        }
        this.Y.close();
        return;
        this.Y.printStackTrace();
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
        StringBuilder var2 = var1.append(p0);
        StringBuilder var3 = var1.append(":");
        StringBuilder var4 = var1.append(p1);
        String var5 = var1.toString();
        return var5;
    }

    public static boolean x() {
        if (FtpServerService.y0 == null || FtpServerService.y0 == 0) {
            // jump to target [offset 10]
        }
        boolean var4 = FtpServerService.y0.isAlive();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void y(InetAddress p0) {
        Object var1 = this.w0.get(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        Integer var5 = Integer.valueOf(1);
        int var6 = var5.intValue();
        Integer var7 = Integer.valueOf(var6);
        Object var8 = this.w0.put(p0, var7);
        int var9 = var7.intValue();
        if (var9 < 10) {
            // jump to target [offset 7]
        }
        boolean var13 = this.v0.add(p0);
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
        Notification var2 = this.v();
        this.startForeground(301, var2);
        b var4 = c.i(this);
        b var5 = var4.f();
        b var6 = var5.b("Foreground not allowed : ftp server service");
        var6.h();
        return this.q;
    }

    public void onCreate() {
        super.onCreate();
        Context var2 = this.getApplicationContext();
        Object var3 = var2.getSystemService("wifi");
        this.r0 = var3;
        x var5 = new x(this, 3, "FTP_SERVER");
        this.n0 = var5;
        return;
    }

    public void onDestroy() {
        this.stopForeground(1);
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
        return 1;
    }
}
