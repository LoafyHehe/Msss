// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.c0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class c0 implements Runnable {

    public final float a;
    public final UnityPlayer b;

    public c0(UnityPlayer p0, float p1) {
        this.b = p0;
        this.a = p1;
        super();
        return;
    }

    public final void run() {
        WindowManager$LayoutParams var1 = this.b.m_Window.getAttributes();
        var1.screenBrightness = this.a;
        this.b.m_Window.setAttributes(var1);
        return;
    }
}
