// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.texteditor.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import android.view.KeyEvent;
import android.widget.TextView;

public final class n implements TextView$OnEditorActionListener {

    public final s a;

    public n(s p0) {
        super();
        this.a = p0;
        return;
    }

    public final boolean onEditorAction(TextView p0, int p1, KeyEvent p2) {
        boolean var1 = s.c(this.a, p0, p1, p2);
        return var1;
    }
}
