// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.g$g$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.view.View;
import ax.c7.c;
import ax.j2.d0;

class g$g$a extends c {

    final d0 Y;
    final g$f Z;
    final g$g n0;

    public g$g$a(g$g p0, d0 p1, g$f p2) {
        this.Y = p1;
        this.Z = p2;
        this.n0 = p0;
        super();
        return;
    }

    public void a(View p0) {
        g.a(this.n0.g, this.Y, this.Z);
        this.n0.N(this.Z.c);
        PopupWindow var1 = g.b(this.n0.g);
        var1.dismiss();
        return;
    }
}
