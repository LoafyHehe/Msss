// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.c1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class c1 implements Runnable {

    public final d1 a;

    public c1(d1 p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        if (this.a.a.h.f != null) {
            this.a.a.h.a.removeViewFromPlayer(this.a.a.h.f);
            this.a.a.h.i = false;
            this.a.a.h.f.destroyPlayer();
            this.a.a.h.f = null;
            if (this.a.a.h.c != null) {
                this.a.a.h.c.a();
            }
        }
        this.a.a.h.a.onResume();
        return;
    }
}
