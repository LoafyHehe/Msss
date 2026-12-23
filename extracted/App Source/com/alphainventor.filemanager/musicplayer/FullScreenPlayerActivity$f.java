// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.musicplayer.FullScreenPlayerActivity$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

class FullScreenPlayerActivity$f implements Runnable {

    final FullScreenPlayerActivity q;

    public FullScreenPlayerActivity$f(FullScreenPlayerActivity p0) {
        this.q = p0;
        super();
        return;
    }

    public void run() {
        Handler var1 = FullScreenPlayerActivity.c0(this.q);
        Runnable var2 = FullScreenPlayerActivity.b0(this.q);
        boolean var3 = var1.post(var2);
        return;
    }
}
