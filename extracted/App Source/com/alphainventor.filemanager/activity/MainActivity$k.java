// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.MainActivity$k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import ax.l6.i;

class MainActivity$k implements Runnable {

    final int X;
    final MainActivity Y;
    final i q;

    public MainActivity$k(MainActivity p0, i p1, int p2) {
        this.q = p1;
        this.X = p2;
        this.Y = p0;
        super();
        return;
    }

    public void run() {
        d var1 = this.Y.O1();
        boolean var2 = var1.s(this.q, this.X);
        e var3 = MainActivity.Z0(this.Y);
        l var4 = MainActivity.f1(this.Y);
        var4.h(this.q, this.X);
        this.Y.v2();
        return;
    }
}
