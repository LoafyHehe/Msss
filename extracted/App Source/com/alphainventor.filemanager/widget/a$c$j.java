// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if ((this.q instanceof q)) {
            this.q.a();
        }
        x var1 = a.p(this.X.T);
        int var2 = a$c.l(this.X);
        View var3 = a$c.p(this.X);
        int var4 = a$c.q(this.X);
        int var5 = a$c.a(this.X);
        var1.c(var2, var3, var4, var5);
        return true;
    }
}
