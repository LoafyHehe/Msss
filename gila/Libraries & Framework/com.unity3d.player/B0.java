// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.B0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class B0 extends UnityPlayer$b {

    public final boolean b;
    public final String c;
    public final int d;
    public final UnityPlayerForActivityOrService e;

    public B0(UnityPlayerForActivityOrService p0, boolean p1, String p2, int p3) {
        this.e = p0;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(p0);
        return;
    }

    public final void a() {
        if (this.b) {
            UnityPlayerForActivityOrService.-$$Nest$mnativeSoftInputCanceled(this.e);
        } else {
            if (this.c != null) {
                UnityPlayerForActivityOrService.-$$Nest$mnativeSetInputString(this.e, this.c);
            }
        }
        if (this.d == 1) {
            UnityPlayerForActivityOrService.-$$Nest$mnativeSoftInputClosed(this.e);
        }
        return;
    }
}
