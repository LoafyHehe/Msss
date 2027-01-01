// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityCoreAssetPacksStatusCallbacks (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

class UnityCoreAssetPacksStatusCallbacks implements IAssetPackManagerDownloadStatusCallback, IAssetPackManagerStatusQueryCallback {

    public UnityCoreAssetPacksStatusCallbacks() {
        super();
        return;
    }

    private final void nativeStatusQueryResult(String p0, int p1, int p2) /* native */;

    public void onStatusResult(long p0, String[] p1, int[] p2, int[] p3) {
        if (0 < p2.length) {
            this.nativeStatusQueryResult(p1[0], p2[0], p3[0]);
            continue;
        }
        return;
    }

    public void onStatusUpdate(String p0, int p1, long p2, long p3, int p4, int p5) {
        this.nativeStatusQueryResult(p0, p1, p5);
        return;
    }
}
