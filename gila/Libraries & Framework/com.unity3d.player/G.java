// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.G (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;
import android.view.KeyEvent;
import android.widget.EditText;
import com.unity3d.player.a.J;

public final class G extends EditText {

    public final y a;
    public final J b;

    public G(J p0, Context p1, y p2) {
        this.b = p0;
        this.a = p2;
        super(p1);
        return;
    }

    public final boolean onKeyPreIme(int p0, KeyEvent p1) {
        if (p0 == 4) {
            int var1 = p1.getAction();
            if (var1 == 1) {
                if (this.b.h.e != null) {
                    if (this.b.h.e.a != null) {
                        if (this.b.h.e.a.a != null) {
                            this.b.h.e.a.a.run();
                        }
                    }
                }
            }
            return true;
        }
        if (p0 == 84) {
            return true;
        }
        if (p0 == 66) {
            int var2 = p1.getAction();
            if (var2 == 0) {
                int var3 = this.getInputType();
                if ((var3 & 131072) == 0) {
                    String var4 = this.a.b();
                    this.a.a(var4, false);
                    return true;
                }
            }
        }
        if (p0 == 111) {
            int var5 = p1.getAction();
            if (var5 == 0) {
                String var6 = this.a.b();
                this.a.a(var6, true);
                return true;
            }
        }
        boolean var7 = super.onKeyPreIme(p0, p1);
        return var7;
    }

    public void onSelectionChanged(int p0, int p1) {
        super.onSelectionChanged(p0, p1);
        this.a.b.reportSoftInputSelection(p0, (p1 - p0));
        return;
    }

    public final void onWindowFocusChanged(boolean p0) {
        super.onWindowFocusChanged(p0);
        if (p0) {
            boolean var1 = this.requestFocus();
            this.a.c();
        }
        return;
    }
}
