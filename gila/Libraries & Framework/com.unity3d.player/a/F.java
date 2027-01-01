// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.F (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import com.unity3d.player.ISoftInputListener;
import com.unity3d.player.P0;
import com.unity3d.player.S0;

public final class F implements r {

    public S0 a;
    public ISoftInputListener b;

    public F() {
        super();
        this.b = null;
        return;
    }

    public final void a() {
        return;
    }

    public final void a(P0 p0) {
        return;
    }

    public final void a(S0 p0) {
        this.a = p0;
        return;
    }

    public final void a(String p0, int p1, boolean p2, boolean p3, boolean p4, boolean p5, String p6, int p7, boolean p8, boolean p9) {
        if (this.b != null) {
            this.b.show(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
            return;
        }
        t.Log(6, "Soft input listener is not set, cannot setup soft input");
        return;
    }

    public final void hide() {
        if (this.b != null) {
            this.b.hide();
            if (this.a != null) {
                this.a.a.a = true;
                if (this.a.a.b) {
                    this.a.a.c.release();
                }
            }
            return;
        }
        t.Log(6, "Soft input listener is not set, cannot hide soft input");
        return;
    }

    public final boolean isConsumeOutsideTouchesEnabled() {
        return false;
    }

    public final void setCharacterLimit(int p0) {
        if (this.b != null) {
            this.b.setCharacterLimit(p0);
            return;
        }
        t.Log(6, "Soft input listener is not set, cannot set soft input character limit");
        return;
    }

    public final void setHideInputField(boolean p0) {
        if (this.b != null) {
            this.b.setHideInputField(p0);
            return;
        }
        t.Log(6, "Soft input listener is not set, cannot set soft input field hidden");
        return;
    }

    public final void setSelection(int p0, int p1) {
        if (this.b != null) {
            this.b.setSelection(p0, p1);
            return;
        }
        t.Log(6, "Soft input listener is not set, cannot set soft input selection");
        return;
    }

    public final void setText(String p0) {
        if (this.b != null) {
            this.b.setText(p0);
            return;
        }
        t.Log(6, "Soft input listener is not set, cannot set soft input text");
        return;
    }
}
