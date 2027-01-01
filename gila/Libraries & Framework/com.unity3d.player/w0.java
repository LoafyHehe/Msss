// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.w0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class w0 implements IPermissionRequestCallbacks {

    public final long a;
    public final UnityPlayer b;

    public w0(long p0, UnityPlayer p1) {
        this.b = p1;
        super();
        this.a = p0;
        return;
    }

    public final void onPermissionResult(String[] p0, int[] p1) {
        if (p1.length != 0) {
            if (p1.length != 1) {
                t.Log(6, "Only a single permission request is supported");
                return;
            }
            if (p1[0] == 1) {
            }
        }
        if (Long.compare(this.a, 0L) == 0) {
            return;
        }
        v0 var1 = new v0(this, true);
        UnityPlayer.-$$Nest$minvokeOnMainThread(this.b, var1);
        return;
    }
}
