// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.l$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.ts.e;
import ax.x6.l0;
import java.io.InputStream;

class l$f extends l0 {

    e X;
    boolean Y;
    final l Z;

    public l$f(l p0, e p1, InputStream p2) {
        this.Z = p0;
        super(p2);
        this.X = p1;
        return;
    }

    public void close() {
        if (!this.Y) {
            super.close();
            this.Y = true;
            boolean var1 = this.X.w();
            if (var1) {
                boolean var2 = this.X.A0();
                boolean var3 = this.X.C0();
                e var4 = l.q0(this.Z);
                if (this.X != var4) {
                    l$e var5 = l.r0(this.Z);
                    var5.i(this.X);
                }
            }
        }
        return;
    }
}
