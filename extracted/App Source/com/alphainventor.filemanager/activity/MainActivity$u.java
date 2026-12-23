// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p1 == 22) {
            int var1 = p2.getAction();
            if (var1 == 0) {
                ListView var2 = MainActivity.h1(this.q);
                var2.setItemsCanFocus(true);
                ListView var3 = MainActivity.h1(this.q);
                View var4 = var3.getSelectedView();
                if (var4 != null) {
                    View var5 = var4.findViewById(2131362045);
                    if (var5 != null) {
                        boolean var6 = var5.requestFocus();
                    }
                }
                return true;
            }
        }
        return false;
    }
}
