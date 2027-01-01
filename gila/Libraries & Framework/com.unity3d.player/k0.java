// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.k0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class k0 implements Runnable {

    public k0() {
        super();
        return;
    }

    public final void run() {
        if (c.b != null) {
            if (c.c != null) {
                ViewParent var1 = c.b.getParent();
                if (var1 != null) {
                    var1.removeView(c.b);
                    var1.removeView(c.c);
                }
                c.b = null;
                c.c = null;
            }
            c.d = -1;
        }
        return;
        StringBuilder var3 = new StringBuilder("Exception when hiding Activity Indicator ");
        var3.append(var2);
        String var4 = var3.toString();
        t.Log(6, var4);
        return;
    }
}
