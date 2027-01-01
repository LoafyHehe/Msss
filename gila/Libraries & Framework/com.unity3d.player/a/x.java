// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.x (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

public class x {

    public w a;
    public final Runnable b;
    public boolean c;

    public x(Runnable p0) {
        super();
        this.a = null;
        this.c = true;
        this.b = p0;
        return;
    }

    public void registerOnBackPressedCallback() {
        if (this.a != null) {
            return;
        }
        w var1 = new w(this.b);
        this.a = var1;
        return;
    }

    public void unregisterOnBackPressedCallback() {
        this.a = null;
        return;
    }
}
