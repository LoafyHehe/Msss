// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 57]
        }
        boolean var4 = this.Y.Z(29);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        m0 var8 = this.Y.j0();
        Object var9 = l0.i(this.Y);
        m0$c var10 = var8.I();
        m0$c var11 = var10.G(1);
        m0$c var12 = var11.U(1, 0);
        m0 var13 = var12.F();
        var9.N(var13);
        PopupWindow var15 = g.b(this.Z.h);
        var15.dismiss();
        return;
    }
}
