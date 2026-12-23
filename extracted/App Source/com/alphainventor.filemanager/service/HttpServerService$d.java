// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.HttpServerService$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

class HttpServerService$d implements Runnable {

    final HttpServerService q;

    public HttpServerService$d(HttpServerService p0) {
        this.q = p0;
        super();
        return;
    }

    public void run() {
        this.q.stopSelf();
        return;
    }
}
