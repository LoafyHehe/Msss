// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.PermissionRequest (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public class PermissionRequest {

    static final int DENIED = 2;
    static final int DENIED_DONT_ASK_AGAIN = 3;
    static final int GRANTED = 1;
    private IPermissionRequestCallbacks mCallbacks;
    private String[] mPermissionNames;

    public PermissionRequest(String[] p0, IPermissionRequestCallbacks p1) {
        super();
        this.mPermissionNames = p0;
        this.mCallbacks = p1;
        return;
    }

    String[] getPermissionNames() {
        return this.mPermissionNames;
    }

    void permissionResponse(String[] p0, int[] p1) {
        if (this.mCallbacks == null) {
            return;
        }
        this.mCallbacks.onPermissionResult(p0, p1);
        return;
    }
}
