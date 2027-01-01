// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.E (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;
import android.view.KeyEvent;
import android.widget.EditText;

public final class E extends EditText {

    public final y a;

    public E(Context p0, y p1) {
        this.a = p1;
        super(p0);
        return;
    }

    public final void onEditorAction(int p0) {
        if (p0 == 6) {
            String var1 = this.a.b();
            this.a.a(var1, false);
        }
        return;
    }

    public final boolean onKeyPreIme(int p0, KeyEvent p1) {
        if (p0 == 4) {
            int var1 = p1.getAction();
            if (var1 == 1) {
                String var2 = this.a.b();
                this.a.a(var2, false);
            }
            return true;
        }
        if (p0 == 84) {
            return true;
        }
        if (p0 == 66) {
            int var3 = p1.getAction();
            if (var3 == 0) {
                int var4 = this.getInputType();
                if ((var4 & 131072) == 0) {
                    String var5 = this.a.b();
                    this.a.a(var5, false);
                    return true;
                }
            }
        }
        boolean var6 = super.onKeyPreIme(p0, p1);
        return var6;
    }

    public void onSelectionChanged(int p0, int p1) {
        super.onSelectionChanged(p0, p1);
        this.a.b.reportSoftInputSelection(p0, (p1 - p0));
        return;
    }
}
