// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (var1 == null || var1 == 0) {
            // jump to target [offset 18]
        }
        x var5 = a.p(this.Y.T);
        int var6 = a$c.l(this.Y);
        var5.b(var6);
        return;
        AdapterView$OnItemClickListener var9 = a.e(var6.T);
        View var10 = a$c.c(this.Y);
        int var11 = a$c.l(this.Y);
        int var12 = a$c.l(this.Y);
        var9.onItemClick(0, var10, var11, r4, r5);
        return;
    }
}
