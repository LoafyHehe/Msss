// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.w (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class w implements Runnable {

    public final long a;
    public final long b;

    public w(long p0, long p1) {
        super();
        this.a = p0;
        this.b = p1;
        return;
    }

    public final void run() {
        boolean var1 = ReflectionHelper.beginProxyCall(this.a);
        if (!var1) {
            return;
        }
        ReflectionHelper.-$$Nest$smnativeProxyFinalize(this.b);
        ReflectionHelper.endProxyCall();
        return;
        ReflectionHelper.endProxyCall();
        throw var2;
    }
}
