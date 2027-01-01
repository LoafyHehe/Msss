// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.A (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.view.View;

public final class A implements View$OnLayoutChangeListener {

    public final C a;
    public final C b;

    public A(C p0, C p1) {
        this.b = p0;
        this.a = p1;
        super();
        return;
    }

    public final void onLayoutChange(View p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8) {
        z var1 = new z(this);
        boolean var2 = this.b.c.post(var1);
        return;
    }
}
