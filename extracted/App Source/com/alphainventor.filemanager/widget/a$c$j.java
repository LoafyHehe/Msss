// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.a$c$j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.view.View;
import android.view.ViewGroup;

class a$c$j implements View$OnLongClickListener {

    final a$c X;
    final ViewGroup q;

    public a$c$j(a$c p0, ViewGroup p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public boolean onLongClick(View p0) {
        if ((this.q instanceof q) == null || (this.q instanceof q) == 0) {
            // jump to target [offset 7]
        }
        this.q.a();
        x var5 = a.p(this.X.T);
        int var6 = a$c.l(this.X);
        View var7 = a$c.p(this.X);
        int var8 = a$c.q(this.X);
        int var9 = a$c.a(this.X);
        var5.c(var6, var7, var8, var9);
        return 1;
    }
}
