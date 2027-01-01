// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.x (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.view.KeyEvent;
import android.widget.TextView;

public final class x implements TextView$OnEditorActionListener {

    public final y a;

    public x(y p0) {
        this.a = p0;
        super();
        return;
    }

    public final boolean onEditorAction(TextView p0, int p1, KeyEvent p2) {
        if (p1 == 6) {
            String var1 = this.a.b();
            this.a.a(var1, false);
        }
        return false;
    }
}
