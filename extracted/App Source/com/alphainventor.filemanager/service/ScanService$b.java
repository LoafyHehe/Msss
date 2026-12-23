// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.service.ScanService$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

import android.content.Context;
import ax.k7.d;
import ax.q7.o;
import java.util.concurrent.CountDownLatch;

class ScanService$b extends o {

    d[] h;
    Context i;
    int j;
    final CountDownLatch k;
    final CountDownLatch l;
    long m;
    final ScanService n;

    public ScanService$b(ScanService p0, Context p1, d[] p2, int p3) {
        this.n = p0;
        super(o$e.r0);
        CountDownLatch var3 = new CountDownLatch(1);
        this.k = var3;
        CountDownLatch var5 = new CountDownLatch(1);
        this.l = var5;
        this.i = p1;
        this.h = p2;
        this.j = p3;
        return;
    }

    public Object g(Object[] p0) {
        Void var1 = this.w(p0);
        return var1;
    }

    public void q(Object p0) {
        this.x(p0);
        return;
    }

    public Void w(Void[] p0) {
        List var1 = Arrays.asList(this.h);
        ArrayList var2 = new ArrayList(var1);
        r0.b(this.i, var2, 0);
        int var4 = r0.c(this.i, var2, 0, 0);
        ArrayList var5 = new ArrayList();
        int var6 = var2.size();
        if (0 >= var6) {
            // jump to target [offset 33]
        }
        Object var10 = var2.get(0);
        if (var10.q != null && var10.q != 0) {
            // jump to target [offset -12]
        }
        if (var10.u0 == null || var10.u0 == 0) {
            // jump to target [offset -16]
        }
        ScanService$a var17 = new ScanService$a(var10.X, var10.Y, var10.Z);
        boolean var18 = var5.add(var17);
        int var19 = var5.size();
        if (var19 <= 0) {
            // jump to target [offset 54]
        }
        ScanService$b$b var23 = new ScanService$b$b(this, var5);
        Context var24 = this.n.getApplicationContext();
        MediaScannerConnection var25 = new MediaScannerConnection(var24, var23);
        var23.b = var25;
        var25.connect();
        long var28 = SystemClock.uptimeMillis();
        this.m = var28;
        boolean var30 = t.R();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 5]
        }
        boolean var34 = this.k.await(25L, var10.Z, TimeUnit.SECONDS);
        if (var34 != null && var34 != 0) {
            // jump to target [offset 13]
        }
        this.l.countDown();
        this.l.countDown();
        boolean var40 = this.l.await(300L, var10.Z, TimeUnit.SECONDS);
        return 0;
    }

    public void x(Void p0) {
        HashMap var1 = ScanService.a(this.n);
        Integer var2 = Integer.valueOf(this.j);
        Object var3 = var1.get(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 16]
        }
        boolean var7 = var3.booleanValue();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 10]
        }
        this.n.stopSelf(this.j);
        return;
        Handler var13 = ScanService.b(this.n);
        ScanService$b$a var14 = new ScanService$b$a(this);
        boolean var15 = var13.postDelayed(var14, 1000L, r2);
        return;
    }
}
