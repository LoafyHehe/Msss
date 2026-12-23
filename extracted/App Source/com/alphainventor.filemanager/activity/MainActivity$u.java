// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.MainActivity$u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.view.KeyEvent;
import android.view.View;

class MainActivity$u implements View$OnKeyListener {

    final MainActivity q;

    public MainActivity$u(MainActivity p0) {
        this.q = p0;
        super();
        return;
    }

    public boolean onKey(View p0, int p1, KeyEvent p2) {
        if (p1 != 22) {
            // jump to target [offset 43]
        }
        int var4 = p2.getAction();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 37]
        }
        ListView var8 = MainActivity.h1(this.q);
        var8.setItemsCanFocus(1);
        ListView var10 = MainActivity.h1(this.q);
        View var11 = var10.getSelectedView();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 14]
        }
        View var15 = var11.findViewById(2131362045);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 5]
        }
        boolean var19 = var15.requestFocus();
        return 1;
        return 0;
    }
}
