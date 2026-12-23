// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p0) {
            this.Z.u(this.X, this.Y);
            k var1 = z.d(i.S0, this.X);
            boolean var2 = var1.a();
            if (var2) {
                i var3 = var1.u();
                var3.T0(false);
                i var4 = var1.u();
                var4.s0();
                b var5 = b.k();
                o0 var6 = var1.T();
                String var7 = var1.V();
                var5.s(var6, var7);
            }
            this.q.a(i.S0, this.X);
            return;
        }
        if ((p1 instanceof Exception)) {
            String var8 = p1.getMessage();
        } else {
            continue;
        }
        String var9 = this.Y.d();
        int var10 = this.Y.h();
        String var11 = this.Y.k();
        this.q.c(i.S0, var9, var10, var11, var8);
        return;
    }
}
