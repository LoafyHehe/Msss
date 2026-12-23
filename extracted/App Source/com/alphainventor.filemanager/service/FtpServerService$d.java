// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.FtpServerService$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

class FtpServerService$d extends Thread {

    final FtpServerService X;
    private boolean q;

    public FtpServerService$d(FtpServerService p0) {
        this.X = p0;
        super();
        this.q = false;
        return;
    }

    public void a(boolean p0) {
        this.q = p0;
        return;
    }

    public void run() {
        FtpServerService.a(this.X);
        x var1 = FtpServerService.b(this.X);
        var1.a();
        FtpServerService.j(this.X);
        FtpServerService$e var2 = FtpServerService.k(this.X);
        if (var2 != null) {
            FtpServerService$e var3 = FtpServerService.k(this.X);
            var3.a();
        } else {
            if (!this.q) {
                FtpServerService$f var5 = FtpServerService.l(this.X);
                if (var5 != null) {
                    FtpServerService$f var6 = FtpServerService.l(this.X);
                    boolean var7 = var6.isAlive();
                    if (!var7) {
                        FtpServerService$f var8 = FtpServerService.l(this.X);
                        var8.join();
                        var9.printStackTrace();
                        FtpServerService$f var10 = FtpServerService.m(this.X, null);
                    }
                }
                FtpServerService$f var11 = FtpServerService.l(this.X);
                if (var11 == null) {
                    FtpServerService$f var12 = new FtpServerService$f(this.X, null);
                    FtpServerService$f var13 = FtpServerService.m(this.X, var12);
                    FtpServerService$f var14 = FtpServerService.l(this.X);
                    var14.start();
                }
                Thread.sleep(1000L, 0);
                var15.printStackTrace();
                FtpServerService$f var16 = FtpServerService.l(this.X);
                boolean var17 = var16.isAlive();
                if (var17) { continue; }
                WifiManager var18 = FtpServerService.n(this.X);
                int var19 = var18.getWifiState();
                if (var19 != 1) { continue; }
                this.X.stopSelf();
            }
            FtpServerService$e var20 = FtpServerService.k(this.X);
            if (var20 != null) {
                FtpServerService$e var21 = FtpServerService.k(this.X);
                var21.c();
            }
            FtpServerService.o(this.X);
            x var22 = FtpServerService.b(this.X);
            var22.c();
            FtpServerService.p(this.X);
            return;
        }
        var4.printStackTrace();
        this.X.stopSelf();
        FtpServerService$e var23 = FtpServerService.k(this.X);
        if (var23 != null) {
            FtpServerService$e var24 = FtpServerService.k(this.X);
            var24.c();
        }
        return;
    }
}
