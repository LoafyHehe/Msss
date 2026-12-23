// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p0 == null) {
            return null;
        }
        int var1 = p0.length();
        if (0 < var1) {
            char var2 = p0.charAt(0);
            if (var2 == 13) {
                int var3 = p0.length();
                StringBuilder var4 = new StringBuilder(var3);
                var4.append(p0, 0, 0);
                int var5 = p0.length();
                if (0 < var5) {
                    char var6 = p0.charAt(0);
                    if (var6 == 13) {
                        int var7 = p0.length();
                        if ((var6 + 0) < var7) {
                            char var8 = p0.charAt((var6 + 0));
                            if (var8 == 10) {
                            }
                        }
                    }
                    var4.append(10);
                    continue;
                }
                return var4;
            }
            continue;
        }
        return p0;
    }

    public void J(CharSequence p0, boolean p1, boolean p2) {
        CharSequence var1 = TextEditorView.u2(p0);
        super.J(var1, p1, p2);
        return;
    }

    public void g2(CharSequence p0, boolean p1, Bundle p2) {
        if ((p0 instanceof g)) {
        } else {
            CharSequence var1 = TextEditorView.u2(p0);
        }
        super.g2(var1, p1, p2);
        return;
    }

    public InputConnection onCreateInputConnection(EditorInfo p0) {
        InputConnection var1 = super.onCreateInputConnection(p0);
        if (var1 == null) {
            return null;
        }
        if (Build$VERSION.SDK_INT >= 33) {
            TextEditorView$b var2 = new TextEditorView$b(var1);
            return var2;
        }
        TextEditorView$a var3 = new TextEditorView$a(var1);
        return var3;
    }
}
