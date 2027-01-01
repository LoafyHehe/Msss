// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.m0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class m0 implements Runnable {

    public final UnityPlayer a;

    public m0(UnityPlayer p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        long var1 = SystemClock.uptimeMillis();
        KeyEvent var2 = new KeyEvent(var1, var1, 0, 4, 1, 0, -1, 0, 0, 257);
        KeyEvent var3 = new KeyEvent(var1, (1L + var1), 1, 4, 1, 0, -1, 0, 0, 257);
        Activity var4 = this.a.getActivity();
        boolean var5 = var4.dispatchKeyEvent(var2);
        Activity var6 = this.a.getActivity();
        boolean var7 = var6.dispatchKeyEvent(var3);
        return;
    }
}
