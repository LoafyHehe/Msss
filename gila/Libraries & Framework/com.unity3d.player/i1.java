// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.i1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

public final class i1 {

    public final UnityPlayer a;
    public Context b;
    public s0 c;
    public final Semaphore d;
    public final ReentrantLock e;
    public VideoPlayer f;
    public int g;
    public boolean h;
    public boolean i;

    public i1(UnityPlayer p0) {
        super();
        this.a = null;
        this.b = null;
        Semaphore var1 = new Semaphore(0);
        this.d = var1;
        ReentrantLock var2 = new ReentrantLock();
        this.e = var2;
        this.f = null;
        this.g = 2;
        this.h = false;
        this.i = false;
        this.a = p0;
        return;
    }

    public void runOnUiThread(Runnable p0) {
        if ((this.b instanceof Activity)) {
            this.b.runOnUiThread(p0);
            return;
        }
        t.Log(5, "Not running from an Activity; Ignoring execution request...");
        return;
    }
}
