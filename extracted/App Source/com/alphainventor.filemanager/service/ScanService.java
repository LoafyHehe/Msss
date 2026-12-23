// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.ScanService (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import java.util.HashMap;
import java.util.logging.Logger;

public class ScanService extends Service {

    private static final Logger n0;
    private HashMap X;
    private Handler Y;
    private long Z;
    private int q;

    static {
        Logger var1 = j.a(ScanService.class);
        ScanService.n0 = var1;
        return;
    }

    public ScanService() {
        super();
        HashMap var1 = new HashMap();
        this.X = var1;
        Handler var2 = new Handler();
        this.Y = var2;
        return;
    }

    public static HashMap a(ScanService p0) {
        return p0.X;
    }

    public static Handler b(ScanService p0) {
        return p0.Y;
    }

    public IBinder onBind(Intent p0) {
        return null;
    }

    public void onCreate() {
        b.f(this, true);
        super.onCreate();
        int var1 = w.a(this, 600000L, r1, "ScanService");
        this.q = var1;
        long var2 = System.currentTimeMillis();
        this.Z = var2;
        return;
    }

    public void onDestroy() {
        this.stopForeground(true);
        f var1 = f.k(this);
        var1.b(401);
        boolean var2 = w.d(this.q);
        super.onDestroy();
        return;
    }

    public int onStartCommand(Intent p0, int p1, int p2) {
        f var1 = f.k(this);
        Notification var2 = var1.h(this);
        this.startForeground(401, var2);
        if (p0 == null) {
            this.stopSelf();
            return 2;
        }
        Parcelable[] var3 = p0.getParcelableArrayExtra("PENDING_SCAN_ARRAY");
        if (var3 == null) {
            this.stopSelf();
            return 2;
        } else {
            Object[] var5 = Arrays.copyOf(var3, var3.length, d[].class);
            boolean var6 = p0.getBooleanExtra("HAS_FOLLOWING_LIST", false);
            Integer var7 = Integer.valueOf(p2);
            Boolean var8 = Boolean.valueOf(var6);
            Object var9 = this.X.put(var7, var8);
            ScanService$b var10 = new ScanService$b(this, this, var5, p2);
            o var11 = var10.h(new Void[0]);
            return 3;
        }
        b.e("pending scan array parcelable error");
        var4.printStackTrace();
        this.stopSelf();
        return 2;
    }

    public void onTimeout(int p0, int p1) {
        super.onTimeout(p0, p1);
        this.stopForeground(1);
        StringBuilder var1 = new StringBuilder("ScanServiceTimeout :");
        long var2 = System.currentTimeMillis();
        var1.append((var2 - this.Z), r1);
        String var3 = var1.toString();
        Exception var4 = new Exception(var3);
        d.d("Scan service timeout", var4);
        return;
    }
}
