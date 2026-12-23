// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.texteditor.s$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import android.text.Editable;
import android.text.TextWatcher;

class s$a implements TextWatcher {

    final s q;

    public s$a(s p0) {
        this.q = p0;
        super();
        return;
    }

    public void afterTextChanged(Editable p0) {
        s.h(this.q);
        return;
    }

    public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
        return;
    }

    public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
        return;
    }
}
