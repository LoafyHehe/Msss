// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.g$e$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.view.View;
import ax.c7.c;

class g$e$a extends c {

    final g$e Y;

    public g$e$a(g$e p0) {
        this.Y = p0;
        super();
        return;
    }

    public void a(View p0) {
        this.Y.h.l();
        g$h var2 = g.c(this.Y.h);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 14]
        }
        g$h var6 = g.c(this.Y.h);
        var6.a(0);
        PopupWindow var8 = g.b(this.Y.h);
        var8.dismiss();
        return;
    }
}
