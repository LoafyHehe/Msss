// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p0) {
            this.Z.x(this.X, this.Y);
            k var1 = z.d(i.P0, this.X);
            i var2 = var1.u();
            i$d var3 = new i$d(var2);
            o var4 = var3.i(new Long[0]);
            b var5 = b.k();
            o0 var6 = var1.T();
            String var7 = var1.V();
            var5.s(var6, var7);
            this.q.a(i.P0, this.X);
            return;
        }
        if ((p1 instanceof String)) {
        } else {
            continue;
        }
        String var8 = this.Y.d();
        int var9 = this.Y.h();
        String var10 = this.Y.k();
        this.q.c(i.P0, var8, var9, var10, p1);
        return;
    }
}
