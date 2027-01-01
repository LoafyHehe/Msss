// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.e1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class e1 implements Runnable {

    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final long g;
    public final i1 h;

    public e1(i1 p0, String p1, int p2, int p3, int p4, boolean p5, long p6, long p7) {
        this.h = p0;
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        super();
        return;
    }

    public final void run() {
        if (this.h.f != null) {
            t.Log(5, "Video already playing");
            this.h.g = 2;
            this.h.d.release();
            return;
        }
        d1 var1 = new d1(this);
        VideoPlayer var2 = new VideoPlayer(this.h.b, this.h.a, this.a, this.b, this.c, this.d, this.e, this.f, this.g, var1);
        this.h.f = var2;
        if (this.h.f != null) {
            FrameLayout var3 = this.h.a.getFrameLayout();
            var3.bringToFront();
            var3.addView(this.h.f);
        }
        return;
    }
}
