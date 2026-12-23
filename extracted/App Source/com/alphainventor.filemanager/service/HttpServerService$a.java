// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.HttpServerService$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

class HttpServerService$a implements b$a {

    final HttpServerService a;

    public HttpServerService$a(HttpServerService p0) {
        this.a = p0;
        super();
        return;
    }

    public void a(int p0) {
        if (p0 == 0) {
            HttpServerService$e var1 = HttpServerService.b(this.a, HttpServerService$e.X);
            this.a.t();
        } else {
            HttpServerService$e var2 = HttpServerService.b(this.a, HttpServerService$e.Y);
            int var3 = HttpServerService.c(this.a);
            if (p0 > var3) {
                this.a.o();
            }
        }
        int var4 = HttpServerService.d(this.a, p0);
        return;
    }
}
