// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.widget.a$c$i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.view.View;
import ax.c7.c;

class a$c$i extends c {

    final a$c Y;

    public a$c$i(a$c p0) {
        this.Y = p0;
        super();
        return;
    }

    public void a(View p0) {
        boolean var1 = a.d(this.Y.T);
        if (var1) {
            x var2 = a.p(this.Y.T);
            int var3 = a$c.l(this.Y);
            var2.b(var3);
            return;
        }
        AdapterView$OnItemClickListener var4 = a.e(this.Y.T);
        View var5 = a$c.c(this.Y);
        int var6 = a$c.l(this.Y);
        int var7 = a$c.l(this.Y);
        var4.onItemClick(null, var5, var6, r4, r5);
        return;
    }
}
