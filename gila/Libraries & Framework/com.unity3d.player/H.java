// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.H (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import java.util.concurrent.Semaphore;

public final class H implements Runnable {

    public final Semaphore a;
    public final UnityAccessibilityDelegate b;

    public H(UnityAccessibilityDelegate p0, Semaphore p1) {
        this.b = p0;
        this.a = p1;
        super();
        return;
    }

    public final void run() {
        AccessibilityManager var1 = UnityAccessibilityDelegate.-$$Nest$fgetc(this.b);
        if (var1 != null) {
            T var2 = new T(this.b);
            UnityAccessibilityDelegate.-$$Nest$fputd(this.b, var2);
        }
        CaptioningManager var3 = UnityAccessibilityDelegate.-$$Nest$fgete(this.b);
        if (var3 != null) {
            V var4 = new V(this.b);
            UnityAccessibilityDelegate.-$$Nest$fputf(this.b, var4);
        }
        this.a.release();
        return;
        this.a.a.release();
        throw var5;
    }
}
