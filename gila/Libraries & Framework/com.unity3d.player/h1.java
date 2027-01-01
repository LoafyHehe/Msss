// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.h1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class h1 implements Runnable {

    public final i1 a;

    public h1(i1 p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        if (this.a.f != null) {
            this.a.a.removeViewFromPlayer(this.a.f);
            this.a.i = false;
            this.a.f.destroyPlayer();
            this.a.f = null;
            if (this.a.c != null) {
                this.a.c.a();
            }
        }
        this.a.a.onResume();
        return;
    }
}
