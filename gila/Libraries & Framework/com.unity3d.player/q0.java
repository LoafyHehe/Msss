// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.q0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class q0 implements Runnable {

    public final boolean a;
    public final UnityPlayer b;

    public q0(UnityPlayer p0, boolean p1) {
        this.b = p0;
        this.a = p1;
        super();
        return;
    }

    public final void run() {
        if (this.b.m_RunWithoutFocus != this.a) {
            this.b.m_RunWithoutFocus = this.a;
            boolean var1 = UnityPlayer.-$$Nest$mshouldRunWithoutFocus(this.b);
            if (!var1) {
                if (!this.b.mState.a) {
                    if (!this.b.mState.c) {
                        this.b.setupUnityToBePaused();
                    }
                }
            }
        }
        return;
    }
}
