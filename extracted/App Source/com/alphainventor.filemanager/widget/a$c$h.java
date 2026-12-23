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
        if (var1 == 0) {
            float var2 = p1.getX();
            int var3 = a$c.r(this.q, ((int) var2));
            float var4 = p1.getY();
            int var5 = a$c.b(this.q, ((int) var4));
        } else {
            int var6 = p1.getActionMasked();
            if (var6 == 1) {
                int var7 = a$c.r(this.q, 0);
                int var8 = a$c.b(this.q, 0);
            }
        }
        return false;
    }
}
