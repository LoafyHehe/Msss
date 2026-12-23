// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.texteditor.TextEditorEditText$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;

class TextEditorEditText$a extends InputConnectionWrapper {

    final TextEditorEditText a;

    public TextEditorEditText$a(TextEditorEditText p0, InputConnection p1, boolean p2) {
        this.a = p0;
        super(p1, p2);
        return;
    }

    public boolean deleteSurroundingText(int p0, int p1) {
        if (p0 != 1) {
            // jump to target [offset 46]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 44]
        }
        int var7 = this.a.getSelectionStart();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 36]
        }
        int var11 = this.a.getSelectionEnd();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 28]
        }
        KeyEvent var15 = new KeyEvent(0, 67);
        boolean var16 = this.sendKeyEvent(var15);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 14]
        }
        KeyEvent var20 = new KeyEvent(1, 67);
        boolean var21 = this.sendKeyEvent(var20);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        if (var21 != null && var21 != 0) {
            // jump to target [offset 58]
        }
        if (67 != 1) {
            // jump to target [offset 56]
        }
        int var33 = this.a.getSelectionStart();
        int var34 = this.a.length();
        if (var33 != var34) {
            // jump to target [offset 42]
        }
        int var38 = this.a.getSelectionEnd();
        int var39 = this.a.length();
        if (var38 != var39) {
            // jump to target [offset 28]
        }
        KeyEvent var43 = new KeyEvent(0, 112);
        boolean var44 = this.sendKeyEvent(var43);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 14]
        }
        KeyEvent var48 = new KeyEvent(1, 112);
        boolean var49 = this.sendKeyEvent(var48);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        boolean var55 = super.deleteSurroundingText(var49, 112);
        return var55;
    }
}
