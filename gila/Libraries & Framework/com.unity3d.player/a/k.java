// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

public abstract class k {

    public static final int[] a;

    static {
        k.a = tmp;
        return;
    }

    public static int a(int p0) {
        if (p0 != 0) {
            return (p0 + -1);
        }
        throw 0;
    }

    public static int[] b(int p0) {
        System.arraycopy(k.a, 0, new int[p0], 0, p0);
        return new int[p0];
    }
}
