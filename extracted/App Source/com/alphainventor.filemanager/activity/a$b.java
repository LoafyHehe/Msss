// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.view.View;

class a$b implements View$OnAttachStateChangeListener {

    final a X;
    final View q;

    public a$b(a p0, View p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public void onViewAttachedToWindow(View p0) {
        a.I(this.X, this.q);
        boolean var1 = a.J(true);
        return;
    }

    public void onViewDetachedFromWindow(View p0) {
        return;
    }
}
