// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.l0$c$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.c7.k;
import ax.u6.o;

class l0$c$a implements c$a {

    final int X;
    final o Y;
    final l0$c Z;
    final k q;

    public l0$c$a(l0$c p0, k p1, int p2, o p3) {
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p0;
        super();
        return;
    }

    public void H() {
        this.q.b(i.S0);
        return;
    }

    public void W(boolean p0, Object p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 67]
        }
        this.Z.u(this.X, this.Y);
        k var5 = z.d(i.S0, this.X);
        boolean var6 = var5.a();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 36]
        }
        i var10 = var5.u();
        var10.T0(0);
        i var12 = var5.u();
        var12.s0();
        b var14 = b.k();
        o0 var15 = var5.T();
        String var16 = var5.V();
        var14.s(var15, var16);
        this.q.a(i.S0, this.X);
        return;
        if ((this.q instanceof Exception) == null || (this.q instanceof Exception) == 0) {
            // jump to target [offset 10]
        }
        String var23 = this.q.getMessage();
        String var24 = this.Y.d();
        int var25 = this.Y.h();
        String var26 = this.Y.k();
        this.q.c(i.S0, var24, var25, var26, var23);
        return;
    }
}
