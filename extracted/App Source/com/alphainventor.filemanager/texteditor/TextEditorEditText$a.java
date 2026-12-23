// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p0 == 1) {
            if (p1 == 0) {
                int var1 = this.a.getSelectionStart();
                if (var1 == 0) {
                    int var2 = this.a.getSelectionEnd();
                    if (var2 == 0) {
                        KeyEvent var3 = new KeyEvent(0, 67);
                        boolean var4 = this.sendKeyEvent(var3);
                        if (var4) {
                            KeyEvent var5 = new KeyEvent(1, 67);
                            boolean var6 = this.sendKeyEvent(var5);
                            if (var6) {
                                return true;
                            }
                        }
                        return false;
                    }
                }
            }
        }
        if (p0 == 0) {
            if (p1 == 1) {
                int var7 = this.a.getSelectionStart();
                int var8 = this.a.length();
                if (var7 == var8) {
                    int var9 = this.a.getSelectionEnd();
                    int var10 = this.a.length();
                    if (var9 == var10) {
                        KeyEvent var11 = new KeyEvent(0, 112);
                        boolean var12 = this.sendKeyEvent(var11);
                        if (var12) {
                            KeyEvent var13 = new KeyEvent(1, 112);
                            boolean var14 = this.sendKeyEvent(var13);
                            if (var14) {
                                return true;
                            }
                        }
                        return false;
                    }
                }
            }
        }
        boolean var15 = super.deleteSurroundingText(p0, p1);
        return var15;
    }
}
