// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.HttpServerService$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

class HttpServerService$b implements Runnable {

    final HttpServerService q;

    public HttpServerService$b(HttpServerService p0) {
        this.q = p0;
        super();
        return;
    }

    public void run() {
        Logger var1 = HttpServerService.e();
        StringBuilder var2 = new StringBuilder("Timeout http multimedia server! : ");
        HttpServerService$e var3 = HttpServerService.a(this.q);
        var2.append(var3);
        String var4 = var2.toString();
        var1.fine(var4);
        if (this.q.u0) {
            HttpServerService$e var5 = HttpServerService.a(this.q);
            if (var5 != HttpServerService$e.Y) {
                boolean var6 = HttpServerService.f(this.q);
                if (var6) {
                    boolean var7 = MusicService.I();
                    if (var7) {
                        this.q.t();
                        return;
                    }
                }
                boolean var8 = HttpServerService.h();
                if (var8) {
                    this.q.w();
                    return;
                }
                HttpServerService.i(this.q);
                this.q.o();
                return;
            }
        }
        if (this.q.u0) {
            boolean var9 = HttpServerService.j(this.q);
            if (var9) {
                boolean var10 = HttpServerService.f(this.q);
                if (!var10) {
                    boolean var11 = MusicService.G();
                    if (!var11) {
                        boolean var12 = HttpServerService.h();
                        if (var12) {
                            this.q.w();
                            return;
                        }
                        HttpServerService.i(this.q);
                        this.q.o();
                        return;
                    }
                }
            }
        }
        this.q.k();
        return;
    }
}
