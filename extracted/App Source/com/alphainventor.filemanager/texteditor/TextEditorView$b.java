// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.texteditor.TextEditorView$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import android.view.inputmethod.InputConnection;
import android.view.inputmethod.TextAttribute;

final class TextEditorView$b extends TextEditorView$a {

    public TextEditorView$b(InputConnection p0) {
        super(p0);
        return;
    }

    public boolean setComposingText(CharSequence p0, int p1, TextAttribute p2) {
        CharSequence var1 = TextEditorView.u2(p0);
        boolean var2 = super.setComposingText(var1, p1, p2);
        return var2;
    }
}
