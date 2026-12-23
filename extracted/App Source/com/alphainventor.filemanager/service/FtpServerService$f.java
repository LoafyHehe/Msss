// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.FtpServerService$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

class FtpServerService$f extends Thread {

    final FtpServerService q;

    private FtpServerService$f(FtpServerService p0) {
        this.q = p0;
        super();
        return;
    }

    public FtpServerService$f(FtpServerService p0, FtpServerService$a p1) {
        this(p0);
        return;
    }

    public void run() {
        ServerSocket var1 = FtpServerService.q(this.q);
        Socket var2 = var1.accept();
        boolean var3 = FtpServerService.c(this.q);
        String var4 = FtpServerService.d(this.q);
        List var5 = FtpServerService.e(this.q);
        int var6 = var5.size();
        if (var6 >= 30) {
        } else {
        }
        FtpServerService$b var7 = new FtpServerService$b(this.q, var2, var3, var4, false);
        FtpServerService.f(this.q, var7);
        var7.start();
        continue;
        var8.printStackTrace();
        return;
    }
}
