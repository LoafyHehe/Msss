// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.widget.a$c$h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.widget;

import android.view.MotionEvent;
import android.view.View;

class a$c$h implements View$OnTouchListener {

    final a$c q;

    public a$c$h(a$c p0) {
        this.q = p0;
        super();
        return;
    }

    public boolean onTouch(View p0, MotionEvent p1) {
        int var1 = p1.getActionMasked();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 23]
        }
        float var5 = p1.getX();
        int var6 = a$c.r(this.q, var5);
        float var7 = p1.getY();
        int var8 = a$c.b(this.q, var7);
        int var9 = var7.getActionMasked();
        if (var9 != 1) {
            // jump to target [offset 12]
        }
        int var13 = a$c.r(this.q, 0);
        int var14 = a$c.b(this.q, 0);
        return 0;
    }
}
