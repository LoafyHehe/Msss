// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.A (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import java.util.concurrent.Semaphore;

public final class A implements PixelCopy$OnPixelCopyFinishedListener {

    public final Semaphore a;
    public final B b;

    public A(B p0, Semaphore p1) {
        this.b = p0;
        this.a = p1;
        super();
        return;
    }

    public final void onPixelCopyFinished(int p0) {
        this.a.release();
        if (p0 == 0) {
            if ((this.b.b.a instanceof Activity)) {
                z var1 = new z(this);
                this.b.b.a.runOnUiThread(var1);
            }
        }
        return;
    }
}
