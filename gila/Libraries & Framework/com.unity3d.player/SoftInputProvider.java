// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.SoftInputProvider (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

abstract class SoftInputProvider {

    public static int a() {
        int var1 = SoftInputProvider.nativeGetSoftInputType();
        int[] var2 = k.b(4);
        if (0 < var2.length) {
            if (var2[0] != 1) {
                if (var2[0] != 2) {
                    if (var2[0] == 3) { break; }
                    if (var2[0] != 4) {
                        throw 0;
                    }
                }
            }
            if (-1 == var1) {
                return var2[0];
            }
            continue;
        }
        return 1;
    }

    private static final int nativeGetSoftInputType() /* native */;
}
