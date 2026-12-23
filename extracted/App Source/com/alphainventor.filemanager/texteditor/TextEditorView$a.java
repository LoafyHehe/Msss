// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.texteditor.TextEditorView$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;

class TextEditorView$a extends InputConnectionWrapper {

    public TextEditorView$a(InputConnection p0) {
        super(p0, false);
        return;
    }

    public boolean setComposingText(CharSequence p0, int p1) {
        CharSequence var1 = TextEditorView.u2(p0);
        boolean var2 = super.setComposingText(var1, p1);
        return var2;
    }
}
