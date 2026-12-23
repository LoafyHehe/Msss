// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.i0$b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.c7.k;
import ax.u6.o;

class i0$b$a implements c$a {

    final int X;
    final o Y;
    final i0$b Z;
    final k q;

    public i0$b$a(i0$b p0, k p1, int p2, o p3) {
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p0;
        super();
        return;
    }

    public void H() {
        this.q.b(i.R0);
        return;
    }

    public void W(boolean p0, Object p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 67]
        }
        this.Z.t(this.X, this.Y);
        k var5 = z.d(i.R0, this.X);
        boolean var6 = var5.a();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 36]
        }
        i var10 = var5.u();
        var10.H0(0);
        i var12 = var5.u();
        i0.o0(var12);
        b var14 = b.k();
        o0 var15 = var5.T();
        String var16 = var5.V();
        var14.s(var15, var16);
        this.q.a(i.R0, this.X);
        return;
        if ((this.q instanceof String) == null || (this.q instanceof String) == 0) {
            // jump to target [offset 6]
        }
        String var23 = this.Y.d();
        int var24 = this.Y.h();
        String var25 = this.Y.k();
        this.q.c(i.R0, var23, var24, var25, this.q);
        return;
    }
}
