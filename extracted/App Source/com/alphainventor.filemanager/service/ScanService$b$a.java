// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.ScanService$b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

class ScanService$b$a implements Runnable {

    final ScanService$b q;

    public ScanService$b$a(ScanService$b p0) {
        this.q = p0;
        super();
        return;
    }

    public void run() {
        this.q.n.stopSelf(this.q.j);
        return;
    }
}
