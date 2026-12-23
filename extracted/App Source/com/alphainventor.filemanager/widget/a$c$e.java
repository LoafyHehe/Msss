// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.a$c$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.view.View;
import android.view.ViewGroup;

class a$c$e implements View$OnLongClickListener {

    final View X;
    final a$c Y;
    final ViewGroup q;

    public a$c$e(a$c p0, ViewGroup p1, View p2) {
        this.q = p1;
        this.X = p2;
        this.Y = p0;
        super();
        return;
    }

    public boolean onLongClick(View p0) {
        if ((this.q instanceof q)) {
            this.q.a();
        }
        float var1 = this.X.getX();
        float var2 = this.X.getY();
        x var3 = a.p(this.Y.T);
        int var4 = a$c.l(this.Y);
        View var5 = a$c.p(this.Y);
        var3.c(var4, var5, ((int) var1), ((int) var2));
        return true;
    }
}
