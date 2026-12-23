// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        this.q = 0;
        return;
    }

    public void a(boolean p0) {
        this.q = p0;
        return;
    }

    public void run() {
        FtpServerService.a(this.X);
        x var2 = FtpServerService.b(this.X);
        var2.a();
        FtpServerService.j(this.X);
        FtpServerService$e var5 = FtpServerService.k(this.X);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 15]
        }
        FtpServerService$e var9 = FtpServerService.k(this.X);
        var9.a();
        if (this.q != null && this.q != 0) {
            // jump to target [offset 109]
        }
        FtpServerService$f var14 = FtpServerService.l(this.X);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 33]
        }
        FtpServerService$f var18 = FtpServerService.l(this.X);
        boolean var19 = var18.isAlive();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 21]
        }
        FtpServerService$f var23 = FtpServerService.l(this.X);
        var23.join();
        var23.printStackTrace();
        FtpServerService$f var26 = FtpServerService.m(this.X, 0);
        FtpServerService$f var27 = FtpServerService.l(this.X);
        if (var27 != null && var27 != 0) {
            // jump to target [offset 21]
        }
        FtpServerService$f var31 = new FtpServerService$f(this.X, 0);
        FtpServerService$f var32 = FtpServerService.m(this.X, var31);
        FtpServerService$f var33 = FtpServerService.l(this.X);
        var33.start();
        Thread.sleep(1000L, 0);
        1000L.printStackTrace();
        FtpServerService$f var37 = FtpServerService.l(this.X);
        boolean var38 = var37.isAlive();
        if (var38 != null && var38 != 0) {
            // jump to target [offset -91]
        }
        WifiManager var42 = FtpServerService.n(this.X);
        int var43 = var42.getWifiState();
        if (var43 != 1) {
            // jump to target [offset -104]
        }
        this.X.stopSelf();
        FtpServerService$e var48 = FtpServerService.k(this.X);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 11]
        }
        FtpServerService$e var52 = FtpServerService.k(this.X);
        var52.c();
        FtpServerService.o(this.X);
        x var55 = FtpServerService.b(this.X);
        var55.c();
        FtpServerService.p(this.X);
        return;
        this.X.printStackTrace();
        this.X.stopSelf();
        FtpServerService$e var61 = FtpServerService.k(this.X);
        if (var61 == null || var61 == 0) {
            // jump to target [offset 11]
        }
        FtpServerService$e var65 = FtpServerService.k(this.X);
        var65.c();
        return;
    }
}
