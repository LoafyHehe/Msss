// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.TemporaryFilesActivity$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.view.View;
import ax.c7.c;

class TemporaryFilesActivity$a extends c {

    final TemporaryFilesActivity Y;

    public TemporaryFilesActivity$a(TemporaryFilesActivity p0) {
        this.Y = p0;
        super();
        return;
    }

    public void a(View p0) {
        OnBackPressedDispatcher var1 = this.Y.getOnBackPressedDispatcher();
        var1.c();
        return;
    }
}
