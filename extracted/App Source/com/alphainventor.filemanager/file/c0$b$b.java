// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.c0$b$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;

class c0$b$b implements Runnable {

    final Activity X;
    final c$a Y;
    final int Z;
    final c0$b n0;
    final boolean q;

    public c0$b$b(c0$b p0, boolean p1, Activity p2, c$a p3, int p4) {
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        this.n0 = p0;
        super();
        return;
    }

    public void run() {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 36]
        }
        if (this.X == null || this.X == 0) {
            // jump to target [offset 24]
        }
        boolean var7 = this.X.isFinishing();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 18]
        }
        c0$d var11 = c0.A0(this.X);
        var11.C(this.X, this.Y, this.Z);
        return;
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 13]
        }
        this.Y.W(this.Y, this.X);
        return;
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 5]
        }
        this.Y.W(this.Y, this.X);
        return;
    }
}
