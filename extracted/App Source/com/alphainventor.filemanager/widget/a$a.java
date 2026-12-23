// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;

class a$a extends View$DragShadowBuilder {

    final int a;
    final int b;
    final a c;

    public a$a(a p0, View p1, int p2, int p3) {
        this.a = p2;
        this.b = p3;
        this.c = p0;
        super(p1);
        return;
    }

    public void onDrawShadow(Canvas p0) {
        Context var1 = this.c.getContext();
        int var2 = var1.getColor(2131100498);
        p0.drawColor(var2);
        super.onDrawShadow(p0);
        return;
    }

    public void onProvideShadowMetrics(Point p0, Point p1) {
        View var1 = this.getView();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 20]
        }
        int var5 = var1.getWidth();
        int var6 = var1.getHeight();
        p0.set(var5, var6);
        p1.set(this.a, this.b);
        return;
    }
}
