// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.F (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;
import android.os.Handler;
import android.widget.EditText;

public final class F extends y {

    public boolean h;
    public Handler i;
    public D j;

    public F(Context p0, UnityPlayerForActivityOrService p1) {
        super(p0, p1);
        this.h = false;
        return;
    }

    public final void a() {
        if (this.h) {
            return;
        }
        FrameLayout var1 = this.b.getFrameLayout();
        var1.addView(this.c);
        var1.bringChildToFront(this.c);
        this.c.setVisibility(0);
        boolean var2 = this.c.requestFocus();
        D var3 = new D(this);
        this.j = var3;
        Looper var4 = Looper.getMainLooper();
        Handler var5 = new Handler(var4);
        this.i = var5;
        boolean var6 = var5.postDelayed(this.j, 400L);
        this.h = true;
        return;
    }

    public EditText createEditText(y p0) {
        E var1 = new E(this.a, p0);
        return var1;
    }

    public final void hide() {
        if (this.i != null) {
            if (this.j != null) {
                this.i.removeCallbacks(this.j);
            }
        }
        FrameLayout var1 = this.b.getFrameLayout();
        var1.removeView(this.c);
        this.h = false;
        this.invokeOnClose();
        return;
    }

    public final boolean isConsumeOutsideTouchesEnabled() {
        return false;
    }

    public final void setHideInputField(boolean p0) {
        this.d = p0;
        if (p0) {
            this.c.setVisibility(4);
        } else {
            this.c.setVisibility(0);
        }
        this.c.invalidate();
        this.c.requestLayout();
        return;
    }
}
