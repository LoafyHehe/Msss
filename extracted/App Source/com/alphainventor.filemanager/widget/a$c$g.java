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
        if ((this.q instanceof FileListView) == null || (this.q instanceof FileListView) == 0) {
            // jump to target [offset 7]
        }
        this.q.a();
        float var5 = this.X.getX();
        int var6 = this.X.getWidth();
        float var7 = this.X.getY();
        int var8 = this.X.getHeight();
        x var9 = a.p(this.Y.T);
        int var10 = a$c.l(this.Y);
        View var11 = a$c.p(this.Y);
        var9.c(var10, var11, var5, var7);
        return 1;
    }
}
