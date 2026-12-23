// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.g$b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.view.View;
import ax.c7.c;
import ax.j2.d0;

class g$b$a extends c {

    final d0 Y;
    final g$b Z;

    public g$b$a(g$b p0, d0 p1) {
        this.Y = p1;
        this.Z = p0;
        super();
        return;
    }

    public void a(View p0) {
        if (this.Y != null) {
            boolean var1 = this.Y.Z(29);
            if (!var1) {
            } else {
                m0 var2 = this.Y.j0();
                Object var3 = l0.i(this.Y);
                m0$c var4 = var2.I();
                m0$c var5 = var4.G(1);
                m0$c var6 = var5.U(1, false);
                m0 var7 = var6.F();
                var3.N(var7);
                PopupWindow var8 = g.b(this.Z.h);
                var8.dismiss();
            }
        }
        return;
    }
}
