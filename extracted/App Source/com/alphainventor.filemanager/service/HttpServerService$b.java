// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        StringBuilder var4 = var2.append(var3);
        String var5 = var2.toString();
        var1.fine(var5);
        if (this.q.u0 == null || this.q.u0 == 0) {
            // jump to target [offset 51]
        }
        HttpServerService$e var10 = HttpServerService.a(this.q);
        if (var10 == HttpServerService$e.Y) {
            // jump to target [offset 43]
        }
        boolean var14 = HttpServerService.f(this.q);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 14]
        }
        boolean var18 = MusicService.I();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 8]
        }
        this.q.t();
        return;
        boolean var24 = HttpServerService.h();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 6]
        }
        this.q.w();
        return;
        HttpServerService.i(this.q);
        this.q.o();
        return;
        if (this.q.u0 == null || this.q.u0 == 0) {
            // jump to target [offset 43]
        }
        boolean var36 = HttpServerService.j(this.q);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 37]
        }
        boolean var40 = HttpServerService.f(this.q);
        if (var40 != null && var40 != 0) {
            // jump to target [offset 29]
        }
        boolean var44 = MusicService.G();
        if (var44 != null && var44 != 0) {
            // jump to target [offset 23]
        }
        boolean var48 = HttpServerService.h();
        if (var48 == null || var48 == 0) {
            // jump to target [offset 6]
        }
        this.q.w();
        return;
        HttpServerService.i(this.q);
        this.q.o();
        return;
        this.q.k();
        return;
    }
}
