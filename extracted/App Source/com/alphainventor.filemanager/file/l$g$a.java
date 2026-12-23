// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.l$g$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.c7.k;
import ax.u6.o;

class l$g$a implements c$a {

    final int X;
    final o Y;
    final l$g Z;
    final k q;

    public l$g$a(l$g p0, k p1, int p2, o p3) {
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p0;
        super();
        return;
    }

    public void H() {
        this.q.b(i.P0);
        return;
    }

    public void W(boolean p0, Object p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 57]
        }
        this.Z.x(this.X, this.Y);
        k var5 = z.d(i.P0, this.X);
        i var6 = var5.u();
        i$d var7 = new i$d(var6);
        o var8 = var7.i(new Long[0]);
        b var9 = b.k();
        o0 var10 = var5.T();
        String var11 = var5.V();
        var9.s(var10, var11);
        this.q.a(i.P0, this.X);
        return;
        if ((this.q instanceof String) == null || (this.q instanceof String) == 0) {
            // jump to target [offset 6]
        }
        String var18 = this.Y.d();
        int var19 = this.Y.h();
        String var20 = this.Y.k();
        this.q.c(i.P0, var18, var19, var20, this.q);
        return;
    }
}
