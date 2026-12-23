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
        if ((this.q instanceof q) == null || (this.q instanceof q) == 0) {
            // jump to target [offset 7]
        }
        this.q.a();
        float var5 = this.X.getX();
        float var6 = this.X.getY();
        x var7 = a.p(this.Y.T);
        int var8 = a$c.l(this.Y);
        View var9 = a$c.p(this.Y);
        var7.c(var8, var9, var5, var6);
        return 1;
    }
}
