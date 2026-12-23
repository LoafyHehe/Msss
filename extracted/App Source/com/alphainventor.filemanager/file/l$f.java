// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 47]
        }
        super.close();
        this.Y = 1;
        boolean var6 = this.X.w();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 33]
        }
        boolean var10 = this.X.A0();
        boolean var11 = this.X.C0();
        e var12 = l.q0(this.Z);
        if (this.X == var12) {
            // jump to target [offset 13]
        }
        l$e var16 = l.r0(this.Z);
        var16.i(this.X);
        return;
    }
}
