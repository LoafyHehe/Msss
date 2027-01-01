// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.os.Handler;
import java.util.concurrent.CountDownLatch;

public final class a0 extends Thread {

    public final UnityPlayerForActivityOrService a;
    public final CountDownLatch b;
    public Handler c;
    public boolean d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;

    public a0(UnityPlayerForActivityOrService p0) {
        super();
        CountDownLatch var1 = new CountDownLatch(1);
        this.b = var1;
        this.d = false;
        this.e = false;
        this.f = 2;
        this.g = 0;
        this.j = 5;
        this.a = p0;
        return;
    }

    public final void run() {
        this.setName("UnityMain");
        Looper.prepare();
        Looper var1 = Looper.myLooper();
        Y var2 = new Y(this);
        Handler var3 = new Handler(var1, var2);
        this.c = var3;
        this.b.countDown();
        Looper.loop();
        return;
    }
}
