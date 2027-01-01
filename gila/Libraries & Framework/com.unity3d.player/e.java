// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import java.util.Set;

public final class e implements Runnable {

    public final Set a;
    public final String b;
    public final int c;
    public final long d;
    public final long e;
    public final int f;
    public final int g;

    public e(Set p0, String p1, int p2, long p3, long p4, int p5, int p6) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        this.g = p6;
        return;
    }

    public final void run() {
        Iterator var1 = this.a.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            var3.onStatusUpdate(this.b, this.c, this.d, this.e, this.f, this.g);
            continue;
        }
        return;
    }
}
