// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.b1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class b1 implements Runnable {

    public final VideoPlayer a;
    public boolean b;

    public b1(VideoPlayer p0) {
        super();
        this.a = p0;
        this.b = false;
        return;
    }

    public final void run() {
        Thread.sleep(5000L);
        Thread var1 = Thread.currentThread();
        var1.interrupt();
        if (!this.b) {
            boolean var2 = VideoPlayer.-$$Nest$sfgetLOG();
            if (var2) {
                VideoPlayer.-$$Nest$smLog("Stopping the video player due to timeout.");
            }
            this.a.cancelOnPrepare();
        }
        return;
    }
}
