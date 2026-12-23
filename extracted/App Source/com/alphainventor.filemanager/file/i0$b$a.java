// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p0) {
            this.Z.t(this.X, this.Y);
            k var1 = z.d(i.R0, this.X);
            boolean var2 = var1.a();
            if (var2) {
                i var3 = var1.u();
                var3.H0(false);
                i var4 = var1.u();
                i0.o0(var4);
                b var5 = b.k();
                o0 var6 = var1.T();
                String var7 = var1.V();
                var5.s(var6, var7);
            }
            this.q.a(i.R0, this.X);
            return;
        }
        if ((p1 instanceof String)) {
        } else {
            continue;
        }
        String var8 = this.Y.d();
        int var9 = this.Y.h();
        String var10 = this.Y.k();
        this.q.c(i.R0, var8, var9, var10, p1);
        return;
    }
}
