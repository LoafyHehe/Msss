// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.t0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class t0 implements Runnable {

    public final UnityPlayer a;

    public t0(UnityPlayer p0) {
        this.a = p0;
        super();
        return;
    }

    public final void run() {
        boolean var1 = UnityPlayer.-$$Nest$mnativeIsAutorotationOn(this.a);
        if (var1) {
            if (this.a.mActivity != null) {
                int var2 = UnityPlayer.-$$Nest$fgetmInitialScreenOrientation(this.a);
                this.a.mActivity.setRequestedOrientation(var2);
            }
        }
        return;
    }
}
