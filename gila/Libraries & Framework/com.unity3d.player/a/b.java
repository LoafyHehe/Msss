// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.view.KeyEvent;
import android.view.View;

public final class b implements View$OnKeyListener {

    public b() {
        super();
        return;
    }

    public final boolean onKey(View p0, int p1, KeyEvent p2) {
        if (p1 == 4) {
            int var1 = p2.getAction();
            if (var1 == 1) {
                return true;
            }
        }
        return false;
    }
}
