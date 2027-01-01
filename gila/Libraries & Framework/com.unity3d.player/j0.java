// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.j0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class j0 implements Runnable {

    public final int a;
    public final UnityPlayer b;

    public j0(UnityPlayer p0, int p1) {
        this.b = p0;
        this.a = p1;
        super();
        return;
    }

    public final void run() {
        FrameLayout var1 = this.b.getFrameLayout();
        c.a(this.b.mActivity, var1, this.a);
        return;
        StringBuilder var3 = new StringBuilder("Exception when opening Activity Indicator ");
        var3.append(var2);
        String var4 = var3.toString();
        t.Log(6, var4);
        return;
    }
}
