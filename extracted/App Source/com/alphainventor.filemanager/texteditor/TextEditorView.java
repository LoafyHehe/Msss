// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.texteditor.TextEditorView (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import ax.eo.b;

public class TextEditorView extends b {

    public TextEditorView(Context p0, AttributeSet p1) {
        super(p0, p1);
        return;
    }

    public static CharSequence u2(CharSequence p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        int var5 = 0.length();
        if (0 >= var5) {
            // jump to target [offset 63]
        }
        char var9 = 0.charAt(0);
        if (var9 != 13) {
            // jump to target [offset 52]
        }
        int var13 = 0.length();
        StringBuilder var14 = new StringBuilder(var13);
        StringBuilder var15 = var14.append(0, 0, 0);
        int var16 = 0.length();
        if (0 >= var16) {
            // jump to target [offset 33]
        }
        char var20 = 0.charAt(0);
        if (var20 != 13) {
            // jump to target [offset 21]
        }
        int var24 = 0.length();
        if (var20 >= var24) {
            // jump to target [offset 9]
        }
        char var28 = 0.charAt(var20);
        if (var28 != 10) {
            // jump to target [offset 3]
        }
        StringBuilder var32 = var14.append(10);
        return var14;
        return 0;
    }

    public void J(CharSequence p0, boolean p1, boolean p2) {
        CharSequence var1 = TextEditorView.u2(p0);
        super.J(var1, p1, p2);
        return;
    }

    public void g2(CharSequence p0, boolean p1, Bundle p2) {
        if ((p0 instanceof g) == null || (p0 instanceof g) == 0) {
            // jump to target [offset 3]
        }
        CharSequence var4 = TextEditorView.u2(p0);
        super.g2(var4, p1, p2);
        return;
    }

    public InputConnection onCreateInputConnection(EditorInfo p0) {
        InputConnection var1 = super.onCreateInputConnection(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        if (Build$VERSION.SDK_INT < 33) {
            // jump to target [offset 8]
        }
        TextEditorView$b var9 = new TextEditorView$b(0);
        return var9;
        TextEditorView$a var11 = new TextEditorView$a(0);
        return var11;
    }
}
