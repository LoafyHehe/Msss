// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.a$c$g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.view.View;
import android.view.ViewGroup;

class a$c$g implements View$OnLongClickListener {

    final View X;
    final a$c Y;
    final ViewGroup q;

    public a$c$g(a$c p0, ViewGroup p1, View p2) {
        this.q = p1;
        this.X = p2;
        this.Y = p0;
        super();
        return;
    }

    public boolean onLongClick(View p0) {
        if ((this.q instanceof FileListView)) {
            this.q.a();
        }
        float var1 = this.X.getX();
        int var2 = this.X.getWidth();
        float var3 = this.X.getY();
        int var4 = this.X.getHeight();
        x var5 = a.p(this.Y.T);
        int var6 = a$c.l(this.Y);
        View var7 = a$c.p(this.Y);
        var5.c(var6, var7, ((int) ((((float) var2) / 1073741824) + var1)), ((int) ((((float) var4) / 1073741824) + var3)));
        return true;
    }
}
