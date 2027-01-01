// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.o0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public final class o0 implements Runnable {

    public final PermissionRequest a;
    public final String[] b;
    public final int[] c;

    public o0(PermissionRequest p0, String[] p1, int[] p2) {
        this.a = p0;
        this.b = p1;
        this.c = p2;
        super();
        return;
    }

    public final void run() {
        this.a.permissionResponse(this.b, this.c);
        return;
    }
}
