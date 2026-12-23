// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        HashMap var2 = new HashMap();
        this.X = var2;
        Handler var4 = new Handler();
        this.Y = var4;
        return;
    }

    public static HashMap a(ScanService p0) {
        return p0.X;
    }

    public static Handler b(ScanService p0) {
        return p0.Y;
    }

    public IBinder onBind(Intent p0) {
        return 0;
    }

    public void onCreate() {
        b.f(this, 1);
        super.onCreate();
        int var3 = w.a(this, 600000L, r1, "ScanService");
        this.q = var3;
        long var5 = System.currentTimeMillis();
        this.Z = var5;
        return;
    }

    public void onDestroy() {
        this.stopForeground(1);
        f var2 = f.k(this);
        var2.b(401);
        boolean var4 = w.d(this.q);
        super.onDestroy();
        return;
    }

    public int onStartCommand(Intent p0, int p1, int p2) {
        f var1 = f.k(this);
        Notification var2 = var1.h(this);
        this.startForeground(401, var2);
        if (p0 != null && p0 != 0) {
            // jump to target [offset 6]
        }
        this.stopSelf();
        return 2;
        Parcelable[] var9 = p0.getParcelableArrayExtra("PENDING_SCAN_ARRAY");
        if (var9 != null && var9 != 0) {
            // jump to target [offset 8]
        }
        this.stopSelf();
        return 2;
        Object[] var15 = Arrays.copyOf(var9, r1, d[].class);
        boolean var16 = p0.getBooleanExtra("HAS_FOLLOWING_LIST", 0);
        Integer var17 = Integer.valueOf(p2);
        Boolean var18 = Boolean.valueOf(var16);
        Object var19 = this.X.put(var17, var18);
        ScanService$b var20 = new ScanService$b(this, this, var15, p2);
        o var21 = var20.h(new Void[0]);
        return 3;
        b.e("pending scan array parcelable error");
        3.printStackTrace();
        this.stopSelf();
        return new Void[0];
    }

    public void onTimeout(int p0, int p1) {
        super.onTimeout(p0, p1);
        this.stopForeground(1);
        StringBuilder var3 = new StringBuilder("ScanServiceTimeout :");
        long var4 = System.currentTimeMillis();
        StringBuilder var5 = var3.append(var4, r1);
        String var6 = var3.toString();
        Exception var7 = new Exception(var6);
        d.d("Scan service timeout", var7);
        return;
    }
}
