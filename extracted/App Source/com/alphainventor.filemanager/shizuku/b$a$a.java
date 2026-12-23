// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.shizuku.b$a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.shizuku;

class b$a$a implements Runnable {

    final b$a X;
    final Runnable q;

    public b$a$a(b$a p0, Runnable p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public void run() {
        Process.setThreadPriority(2);
        this.q.run();
        return;
    }
}
