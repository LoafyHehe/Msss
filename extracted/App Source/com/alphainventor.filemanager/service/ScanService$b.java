// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        CountDownLatch var1 = new CountDownLatch(1);
        this.k = var1;
        CountDownLatch var2 = new CountDownLatch(1);
        this.l = var2;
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
        r0.b(this.i, var2, null);
        int var3 = r0.c(this.i, var2, false, null);
        ArrayList var4 = new ArrayList();
        int var5 = var2.size();
        if (0 < var5) {
            Object var6 = var2.get(0);
            if (var6.q) { continue; }
            if (!var6.u0) { continue; }
            ScanService$a var7 = new ScanService$a(var6.X, var6.Y, var6.Z);
            boolean var8 = var4.add(var7);
            continue;
        }
        int var9 = var4.size();
        if (var9 > 0) {
            ScanService$b$b var10 = new ScanService$b$b(this, var4);
            Context var11 = this.n.getApplicationContext();
            MediaScannerConnection var12 = new MediaScannerConnection(var11, var10);
            var10.b = var12;
            var12.connect();
            long var13 = SystemClock.uptimeMillis();
            this.m = var13;
            boolean var14 = t.R();
            if (var14) {
            } else {
            }
            boolean var15 = this.k.await(25L, r4, TimeUnit.SECONDS);
            if (var15) { break; }
            this.l.countDown();
        } else {
            this.l.countDown();
        }
        boolean var16 = this.l.await(300L, r4, TimeUnit.SECONDS);
        return null;
    }

    public void x(Void p0) {
        HashMap var1 = ScanService.a(this.n);
        Integer var2 = Integer.valueOf(this.j);
        Object var3 = var1.get(var2);
        if (var3 != null) {
            boolean var4 = var3.booleanValue();
            if (!var4) {
                this.n.stopSelf(this.j);
                return;
            }
        }
        Handler var5 = ScanService.b(this.n);
        ScanService$b$a var6 = new ScanService$b$a(this);
        boolean var7 = var5.postDelayed(var6, 1000L, r2);
        return;
    }
}
