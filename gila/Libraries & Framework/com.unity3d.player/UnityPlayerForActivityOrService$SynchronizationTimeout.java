// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.UnityPlayerForActivityOrService$SynchronizationTimeout (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public enum UnityPlayerForActivityOrService$SynchronizationTimeout {

    private static final UnityPlayerForActivityOrService$SynchronizationTimeout[] $VALUES;
    public static UnityPlayerForActivityOrService$SynchronizationTimeout Destroy;
    public static UnityPlayerForActivityOrService$SynchronizationTimeout Pause;
    public static UnityPlayerForActivityOrService$SynchronizationTimeout SurfaceDetach;
    private int m_TimeoutMilliseconds;
    final int value;

    private static UnityPlayerForActivityOrService$SynchronizationTimeout[] $values() {
        return tmp;
    }

    static {
        UnityPlayerForActivityOrService$SynchronizationTimeout var1 = new UnityPlayerForActivityOrService$SynchronizationTimeout("Pause", 0, 0);
        UnityPlayerForActivityOrService$SynchronizationTimeout.Pause = var1;
        UnityPlayerForActivityOrService$SynchronizationTimeout var2 = new UnityPlayerForActivityOrService$SynchronizationTimeout("SurfaceDetach", 1, 1);
        UnityPlayerForActivityOrService$SynchronizationTimeout.SurfaceDetach = var2;
        UnityPlayerForActivityOrService$SynchronizationTimeout var3 = new UnityPlayerForActivityOrService$SynchronizationTimeout("Destroy", 2, 2);
        UnityPlayerForActivityOrService$SynchronizationTimeout.Destroy = var3;
        UnityPlayerForActivityOrService$SynchronizationTimeout[] var4 = UnityPlayerForActivityOrService$SynchronizationTimeout.$values();
        UnityPlayerForActivityOrService$SynchronizationTimeout.$VALUES = var4;
        return;
    }

    private UnityPlayerForActivityOrService$SynchronizationTimeout(String p0, int p1, int p2) {
        super(p0, p1);
        this.value = p2;
        this.m_TimeoutMilliseconds = 2000;
        return;
    }

    public static void setTimeoutForAll(int p0) {
        Object[] var1 = UnityPlayerForActivityOrService$SynchronizationTimeout.class.getEnumConstants();
        if (0 < var1.length) {
            var1[0].setTimeout(p0);
            continue;
        }
        return;
    }

    public static UnityPlayerForActivityOrService$SynchronizationTimeout valueOf(String p0) {
        Enum var1 = Enum.valueOf(UnityPlayerForActivityOrService$SynchronizationTimeout.class, p0);
        return var1;
    }

    public static UnityPlayerForActivityOrService$SynchronizationTimeout[] values() {
        Object var1 = UnityPlayerForActivityOrService$SynchronizationTimeout.$VALUES.clone();
        return var1;
    }

    public int getTimeout() {
        return this.m_TimeoutMilliseconds;
    }

    public void setTimeout(int p0) {
        this.m_TimeoutMilliseconds = p0;
        return;
    }
}
