// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.texteditor.TextEditorEditText (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import ax.u.k;

public class TextEditorEditText extends k {

    public TextEditorEditText(Context p0, AttributeSet p1) {
        super(p0, p1);
        return;
    }

    public int getAutofillType() {
        return 0;
    }

    public InputConnection onCreateInputConnection(EditorInfo p0) {
        InputConnection var1 = super.onCreateInputConnection(p0);
        TextEditorEditText$a var2 = new TextEditorEditText$a(this, var1, true);
        return var2;
    }
}
