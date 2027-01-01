// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class h implements Runnable {

    public final IAssetPackManagerStatusQueryCallback a;
    public final long b;
    public final String[] c;
    public final int[] d;
    public final int[] e;

    public h(IAssetPackManagerStatusQueryCallback p0, long p1, String[] p2, int[] p3, int[] p4) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        return;
    }

    public final void run() {
        this.a.onStatusResult(this.b, this.c, this.d, this.e);
        return;
    }
}
